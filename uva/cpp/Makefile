# GNU Make. Each program has its own entry point.
CXX ?= g++
CPPFLAGS += -DONLINE_JUDGE
CXXFLAGS ?= -std=c++11 -O2 -Wall -Wextra
EXE :=
ifeq ($(OS),Windows_NT)
EXE := .exe
endif
sources := $(wildcard AC/*.cpp Development/*.cpp)
programs := $(patsubst %.cpp,build/%$(EXE),$(sources))

.PHONY: all
all: $(programs)

build/%$(EXE): %.cpp Makefile
	mkdir -p "$(@D)"
	$(CXX) $(CPPFLAGS) $(CXXFLAGS) "$<" $(LDFLAGS) $(LDLIBS) -o "$@"
