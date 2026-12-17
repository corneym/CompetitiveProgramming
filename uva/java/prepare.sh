#!/usr/bin/env bash
# Example from the Java project directory: bash prepare.sh AC/P00100.java
set -eu
[[ $# == 1 ]] || { echo "Usage: bash prepare.sh AC/P00100.java" >&2; exit 1; }
src=$1
base=${src##*/}
name=${base%.java}
[[ -f "$src" && "$base" == "$name.java" && "$name" =~ ^P[0-9]{5}$ ]] || { echo "Expected a file named P followed by five digits and .java." >&2; exit 1; }
if grep -Eq '^[[:space:]]*package[[:space:]]' "$src"; then
    echo "Use a package-free source file." >&2
    exit 1
fi
root=$(cd "$(dirname "$0")" && pwd)
mkdir -p "$root/target/submissions"
work=$(mktemp -d "$root/target/submissions/$name.XXXXXXXX")
# Keep constructor calls and references intact. Only the top-level modifier changes.
awk -v cls="$name" '
    $1 == "public" && $2 == "class" && ($3 == cls || $3 == cls "{") {
        sub(/public[[:space:]]+/, "")
        count++
    }
    { print }
    END { if (count != 1) exit 1 }
' "$src" > "$work/Main.java" || { echo "Check the declaration of $name." >&2; exit 1; }
cat >> "$work/Main.java" <<JAVA

class Main {
    public static void main(String[] args) throws Exception {
        $name.main(args);
    }
}
JAVA
compiler=javac
if [[ -n "${JAVA_HOME:-}" ]]; then
    jdk=$JAVA_HOME
    if command -v cygpath >/dev/null; then jdk=$(cygpath -u "$jdk"); fi
    if [[ -x "$jdk/bin/javac" || -x "$jdk/bin/javac.exe" ]]; then compiler=$jdk/bin/javac; fi
fi
(cd "$work" && "$compiler" --release 8 -Xlint:-options -proc:none -encoding UTF-8 -classpath . -sourcepath . Main.java)
echo "Compiled standalone submission at $work/Main.java"
