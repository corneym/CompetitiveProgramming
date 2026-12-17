# Competitive Programming

My UVa Online Judge solutions and work in progress. Each program is self-contained. The number after `P` is the UVa problem number.

## Java

UVa uses OpenJDK 1.8.0. Both Maven and the submission script target Java 8. Use a JDK whose `javac --help` lists 8 as a supported `--release` value. From `uva/java`, run `mvn clean verify` for accepted solutions. To compile the development folder separately, run `mvn -Pdevelopment clean compile`. Clean when switching folders. The WA, TLE and Hold folders preserve earlier work outside the default build.

Run `bash prepare.sh AC/P00100.java` to create a new submission file under `target/submissions`. The script keeps the original source intact, adds a package-private Main entry point and compiles in an isolated directory. Check [the judge rules](https://onlinejudge.org/index.php?id=15&option=com_content&task=view) and test with sample input before submitting. A local compile cannot confirm acceptance or the compiler version on the judge.

## C++

Each UVaCpp source has its own main function. From `uva/cpp`, run GNU `make` with a C++11 compiler and a shell that supports `mkdir -p`. Executables go in `build` under their respective status directories. Select C++11 when submitting to UVa. The Makefile enables `ONLINE_JUDGE` locally as well.

## Initial problem index

The original folders supply the verdicts. AC means accepted, WA means wrong answer, and TLE means time limit exceeded. Hold and Development are local categories. The C++ version of 585 passed local tests but has no recorded judge verdict.

| UVa | Java | C++ |
|---:|---|---|
| [100](https://onlinejudge.org/external/1/100.pdf) | [AC](uva/java/AC/P00100.java) | [AC](uva/cpp/AC/P00100.cpp) |
| [170](https://onlinejudge.org/external/1/170.pdf) | [AC](uva/java/AC/P00170.java) | — |
| [184](https://onlinejudge.org/external/1/184.pdf) | [AC](uva/java/AC/P00184.java) | — |
| [190](https://onlinejudge.org/external/1/190.pdf) | [AC](uva/java/AC/P00190.java) | — |
| [272](https://onlinejudge.org/external/2/272.pdf) | [AC](uva/java/AC/P00272.java) | — |
| [356](https://onlinejudge.org/external/3/356.pdf) | [AC](uva/java/AC/P00356.java) | — |
| [377](https://onlinejudge.org/external/3/377.pdf) | [AC](uva/java/AC/P00377.java) | — |
| [378](https://onlinejudge.org/external/3/378.pdf) | [AC](uva/java/AC/P00378.java) | — |
| [397](https://onlinejudge.org/external/3/397.pdf) | [Hold](uva/java/Hold/P00397.java) | — |
| [401](https://onlinejudge.org/external/4/401.pdf) | [AC](uva/java/AC/P00401.java) | — |
| [501](https://onlinejudge.org/external/5/501.pdf) | [Development](uva/java/Development/P00501.java) | — |
| [516](https://onlinejudge.org/external/5/516.pdf) | [AC](uva/java/AC/P00516.java) | — |
| [524](https://onlinejudge.org/external/5/524.pdf) | [Development](uva/java/Development/P00524.java) | — |
| [534](https://onlinejudge.org/external/5/534.pdf) | [AC](uva/java/AC/P00534.java) | — |
| [537](https://onlinejudge.org/external/5/537.pdf) | [AC](uva/java/AC/P00537.java) | — |
| [585](https://onlinejudge.org/external/5/585.pdf) | [Development](uva/java/Development/P00585.java) / [WA](uva/java/WA/P00585.java) | [Development](uva/cpp/Development/P00585.cpp) |
| [587](https://onlinejudge.org/external/5/587.pdf) | [AC](uva/java/AC/P00587.java) | — |
| [599](https://onlinejudge.org/external/5/599.pdf) | [TLE](uva/java/TLE/P00599.java) | — |
| [619](https://onlinejudge.org/external/6/619.pdf) | [AC](uva/java/AC/P00619.java) | — |
| [860](https://onlinejudge.org/external/8/860.pdf) | [WA](uva/java/WA/P00860.java) | — |
| [884](https://onlinejudge.org/external/8/884.pdf) | [AC](uva/java/AC/P00884.java) | — |
| [948](https://onlinejudge.org/external/9/948.pdf) | [AC](uva/java/AC/P00948.java) | — |
| [962](https://onlinejudge.org/external/9/962.pdf) | [Development](uva/java/Development/P00962.java) | — |
| [974](https://onlinejudge.org/external/9/974.pdf) | [Development](uva/java/Development/P00974.java) | — |
| [978](https://onlinejudge.org/external/9/978.pdf) | [AC](uva/java/AC/P00978.java) | — |
| [1124](https://onlinejudge.org/external/11/1124.pdf) | [AC](uva/java/AC/P01124.java) | — |
| [1203](https://onlinejudge.org/external/12/1203.pdf) | [AC](uva/java/AC/P01203.java) | — |
| [1449](https://onlinejudge.org/external/14/1449.pdf) | [AC](uva/java/AC/P01449.java) | — |
| [1471](https://onlinejudge.org/external/14/1471.pdf) | [Development](uva/java/Development/P01471.java) | — |
| [1585](https://onlinejudge.org/external/15/1585.pdf) | [AC](uva/java/AC/P01585.java) | — |
| [1595](https://onlinejudge.org/external/15/1595.pdf) | [AC](uva/java/AC/P01595.java) | — |
| [1644](https://onlinejudge.org/external/16/1644.pdf) | [AC](uva/java/AC/P01644.java) | — |
| [1709](https://onlinejudge.org/external/17/1709.pdf) | [AC](uva/java/AC/P01709.java) | — |
| [10056](https://onlinejudge.org/external/100/10056.pdf) | [AC](uva/java/AC/P10056.java) | — |
| [10074](https://onlinejudge.org/external/100/10074.pdf) | [AC](uva/java/AC/P10074.java) | — |
| [10090](https://onlinejudge.org/external/100/10090.pdf) | [Development](uva/java/Development/P10090.java) | — |
| [10142](https://onlinejudge.org/external/101/10142.pdf) | [Hold](uva/java/Hold/P10142.java) | — |
| [10200](https://onlinejudge.org/external/102/10200.pdf) | [AC](uva/java/AC/P10200.java) | — |
| [10229](https://onlinejudge.org/external/102/10229.pdf) | [Development](uva/java/Development/P10229.java) | — |
| [10279](https://onlinejudge.org/external/102/10279.pdf) | [AC](uva/java/AC/P10279.java) | — |
| [10286](https://onlinejudge.org/external/102/10286.pdf) | [AC](uva/java/AC/P10286.java) | — |
| [10360](https://onlinejudge.org/external/103/10360.pdf) | [AC](uva/java/AC/P10360.java) | — |
| [10450](https://onlinejudge.org/external/104/10450.pdf) | [AC](uva/java/AC/P10450.java) | — |
| [10491](https://onlinejudge.org/external/104/10491.pdf) | [AC](uva/java/AC/P10491.java) | — |
| [10533](https://onlinejudge.org/external/105/10533.pdf) | [Development](uva/java/Development/P10533.java) | — |
| [10550](https://onlinejudge.org/external/105/10550.pdf) | [AC](uva/java/AC/P10550.java) | — |
| [10678](https://onlinejudge.org/external/106/10678.pdf) | [AC](uva/java/AC/P10678.java) | — |
| [10689](https://onlinejudge.org/external/106/10689.pdf) | [Development](uva/java/Development/P10689.java) | — |
| [10699](https://onlinejudge.org/external/106/10699.pdf) | [AC](uva/java/AC/P10699.java) | — |
| [10717](https://onlinejudge.org/external/107/10717.pdf) | [Development](uva/java/Development/P10717.java) | — |
| [10810](https://onlinejudge.org/external/108/10810.pdf) | [AC](uva/java/AC/P10810.java) | — |
| [10851](https://onlinejudge.org/external/108/10851.pdf) | [AC](uva/java/AC/P10851.java) | — |
| [10862](https://onlinejudge.org/external/108/10862.pdf) | [AC](uva/java/AC/P10862.java) | — |
| [10887](https://onlinejudge.org/external/108/10887.pdf) | [AC](uva/java/AC/P10887.java) | — |
| [10905](https://onlinejudge.org/external/109/10905.pdf) | [Hold](uva/java/Hold/P10905.java) | — |
| [10986](https://onlinejudge.org/external/109/10986.pdf) | [AC](uva/java/AC/P10986.java) | — |
| [11063](https://onlinejudge.org/external/110/11063.pdf) | [Development](uva/java/Development/P11063.java) | — |
| [11231](https://onlinejudge.org/external/112/11231.pdf) | [AC](uva/java/AC/P11231.java) | — |
| [11428](https://onlinejudge.org/external/114/11428.pdf) | [AC](uva/java/AC/P11428.java) | — |
| [11466](https://onlinejudge.org/external/114/11466.pdf) | [AC](uva/java/AC/P11466.java) | — |
| [11495](https://onlinejudge.org/external/114/11495.pdf) | [AC](uva/java/AC/P11495.java) | — |
| [11572](https://onlinejudge.org/external/115/11572.pdf) | [AC](uva/java/AC/P11572.java) | — |
| [11777](https://onlinejudge.org/external/117/11777.pdf) | [AC](uva/java/AC/P11777.java) | — |
| [11849](https://onlinejudge.org/external/118/11849.pdf) | [AC](uva/java/AC/P11849.java) | — |
| [11878](https://onlinejudge.org/external/118/11878.pdf) | [AC](uva/java/AC/P11878.java) | — |
| [11933](https://onlinejudge.org/external/119/11933.pdf) | [AC](uva/java/AC/P11933.java) | — |
| [11995](https://onlinejudge.org/external/119/11995.pdf) | [AC](uva/java/AC/P11995.java) | — |
| [12004](https://onlinejudge.org/external/120/12004.pdf) | [AC](uva/java/AC/P12004.java) | — |
| [12043](https://onlinejudge.org/external/120/12043.pdf) | [AC](uva/java/AC/P12043.java) | — |
| [12136](https://onlinejudge.org/external/121/12136.pdf) | [AC](uva/java/AC/P12136.java) | — |
| [12148](https://onlinejudge.org/external/121/12148.pdf) | [AC](uva/java/AC/P12148.java) | — |
| [12150](https://onlinejudge.org/external/121/12150.pdf) | [AC](uva/java/AC/P12150.java) | — |
| [12160](https://onlinejudge.org/external/121/12160.pdf) | [AC](uva/java/AC/P12160.java) | — |
| [12356](https://onlinejudge.org/external/123/12356.pdf) | [TLE](uva/java/TLE/P12356.java) | — |
| [12364](https://onlinejudge.org/external/123/12364.pdf) | [AC](uva/java/AC/P12364.java) | — |
| [12592](https://onlinejudge.org/external/125/12592.pdf) | [AC](uva/java/AC/P12592.java) | — |
| [12626](https://onlinejudge.org/external/126/12626.pdf) | [AC](uva/java/AC/P12626.java) | — |
| [12643](https://onlinejudge.org/external/126/12643.pdf) | [AC](uva/java/AC/P12643.java) | — |
| [12650](https://onlinejudge.org/external/126/12650.pdf) | [AC](uva/java/AC/P12650.java) | — |
| [12658](https://onlinejudge.org/external/126/12658.pdf) | [AC](uva/java/AC/P12658.java) | — |
| [12854](https://onlinejudge.org/external/128/12854.pdf) | [AC](uva/java/AC/P12854.java) | — |
| [12896](https://onlinejudge.org/external/128/12896.pdf) | [AC](uva/java/AC/P12896.java) | — |
| [12917](https://onlinejudge.org/external/129/12917.pdf) | [AC](uva/java/AC/P12917.java) | — |
| [12959](https://onlinejudge.org/external/129/12959.pdf) | [AC](uva/java/AC/P12959.java) | — |
| [12996](https://onlinejudge.org/external/129/12996.pdf) | [AC](uva/java/AC/P12996.java) | — |
| [13012](https://onlinejudge.org/external/130/13012.pdf) | [AC](uva/java/AC/P13012.java) | — |
| [13025](https://onlinejudge.org/external/130/13025.pdf) | [AC](uva/java/AC/P13025.java) | — |
| [13026](https://onlinejudge.org/external/130/13026.pdf) | [AC](uva/java/AC/P13026.java) | — |
| [13148](https://onlinejudge.org/external/131/13148.pdf) | [AC](uva/java/AC/P13148.java) | — |
| [13181](https://onlinejudge.org/external/131/13181.pdf) | [AC](uva/java/AC/P13181.java) | — |
| [13190](https://onlinejudge.org/external/131/13190.pdf) | [AC](uva/java/AC/P13190.java) | — |
