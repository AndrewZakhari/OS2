#!/usr/bin/env python3
"""Generate a larger, deterministic test dataset for Project #6.

OWNER: Andrew. Usage:
    python tools/generate_submissions.py [target-directory]

Default target: src/test/resources/testdata/large/submissions

The dataset has 12 algorithm families x 13 variants = 156 submissions. Variants
of the same family differ only in identifier names, comments, whitespace, method
order and (sometimes) one extra helper method -- exactly the transformations the
PDF says must not hide copying. Different families are genuinely different code.
"""

from pathlib import Path
import sys

# Each method body uses placeholders V, I, R, A, B that are renamed per variant.
TEMPLATES = {
    "sum": [
        ("sum", """    public static int sum(int[] {V}) {{
        int {R} = 0;
        for (int {I} = 0; {I} < {V}.length; {I}++) {{
            {R} = {R} + {V}[{I}];
        }}
        return {R};
    }}"""),
    ],
    "maxmin": [
        ("max", """    public static int max(int[] {V}) {{
        int {R} = {V}[0];
        for (int {I} = 1; {I} < {V}.length; {I}++) {{
            if ({V}[{I}] > {R}) {{
                {R} = {V}[{I}];
            }}
        }}
        return {R};
    }}"""),
        ("min", """    public static int min(int[] {V}) {{
        int {R} = {V}[0];
        for (int {I} = 1; {I} < {V}.length; {I}++) {{
            if ({V}[{I}] < {R}) {{
                {R} = {V}[{I}];
            }}
        }}
        return {R};
    }}"""),
    ],
    "factorial": [
        ("factorial", """    public static long factorial(int {A}) {{
        long {R} = 1;
        for (int {I} = 2; {I} <= {A}; {I}++) {{
            {R} = {R} * {I};
        }}
        return {R};
    }}"""),
    ],
    "gcd": [
        ("gcd", """    public static int gcd(int {A}, int {B}) {{
        while ({B} != 0) {{
            int {R} = {A} % {B};
            {A} = {B};
            {B} = {R};
        }}
        return {A};
    }}"""),
    ],
    "bubble": [
        ("bubbleSort", """    public static void bubbleSort(int[] {V}) {{
        for (int {I} = 0; {I} < {V}.length; {I}++) {{
            for (int {R} = 0; {R} < {V}.length - 1; {R}++) {{
                if ({V}[{R}] > {V}[{R} + 1]) {{
                    int {A} = {V}[{R}];
                    {V}[{R}] = {V}[{R} + 1];
                    {V}[{R} + 1] = {A};
                }}
            }}
        }}
    }}"""),
    ],
    "binarysearch": [
        ("binarySearch", """    public static int binarySearch(int[] {V}, int {A}) {{
        int {I} = 0;
        int {R} = {V}.length - 1;
        while ({I} <= {R}) {{
            int {B} = ({I} + {R}) / 2;
            if ({V}[{B}] == {A}) return {B};
            if ({V}[{B}] < {A}) {{
                {I} = {B} + 1;
            }} else {{
                {R} = {B} - 1;
            }}
        }}
        return -1;
    }}"""),
    ],
    "fibonacci": [
        ("fib", """    public static long fib(int {A}) {{
        long {R} = 0;
        long {B} = 1;
        for (int {I} = 0; {I} < {A}; {I}++) {{
            long {V} = {R} + {B};
            {R} = {B};
            {B} = {V};
        }}
        return {R};
    }}"""),
    ],
    "palindrome": [
        ("isPalindrome", """    public static boolean isPalindrome(String {V}) {{
        int {I} = 0;
        int {R} = {V}.length() - 1;
        while ({I} < {R}) {{
            if ({V}.charAt({I}) != {V}.charAt({R})) return false;
            {I}++;
            {R}--;
        }}
        return true;
    }}"""),
    ],
    "reverse": [
        ("reverse", """    public static String reverse(String {V}) {{
        String {R} = "";
        for (int {I} = {V}.length() - 1; {I} >= 0; {I}--) {{
            {R} = {R} + {V}.charAt({I});
        }}
        return {R};
    }}"""),
    ],
    "prime": [
        ("isPrime", """    public static boolean isPrime(int {A}) {{
        if ({A} < 2) return false;
        for (int {I} = 2; {I} * {I} <= {A}; {I}++) {{
            if ({A} % {I} == 0) return false;
        }}
        return true;
    }}"""),
    ],
    "vowelcount": [
        ("countVowels", """    public static int countVowels(String {V}) {{
        int {R} = 0;
        for (int {I} = 0; {I} < {V}.length(); {I}++) {{
            char {A} = {V}.charAt({I});
            if ({A} == 'a' || {A} == 'e' || {A} == 'i'
                    || {A} == 'o' || {A} == 'u') {{
                {R}++;
            }}
        }}
        return {R};
    }}"""),
    ],
    "matrixsum": [
        ("matrixSum", """    public static int matrixSum(int[][] {V}) {{
        int {R} = 0;
        for (int {I} = 0; {I} < {V}.length; {I}++) {{
            for (int {A} = 0; {A} < {V}[{I}].length; {A}++) {{
                {R} = {R} + {V}[{I}][{A}];
            }}
        }}
        return {R};
    }}"""),
    ],
}

V_NAMES = ["values", "data", "items", "numbers", "array", "input", "sequence",
           "elements", "source", "collection", "tokens", "buffer", "valuesList"]
I_NAMES = ["i", "index", "pos", "cursor", "k", "j", "counter", "ptr", "offset",
           "step", "idx", "slot", "scan"]
R_NAMES = ["total", "result", "sum", "accumulator", "answer", "output", "value",
           "found", "count", "best", "current", "aggregated", "finalValue"]
A_NAMES = ["left", "first", "key", "target", "candidate", "item", "aValue",
           "leftSide", "a", "start", "bound", "leftValue", "tempA"]
B_NAMES = ["right", "second", "middle", "pivot", "bValue", "rightSide", "b",
           "end", "mid", "rightValue", "other", "tempB", "limit"]

VARIANTS = 13


def names(variant):
    return {
        "V": V_NAMES[variant], "I": I_NAMES[variant], "R": R_NAMES[variant],
        "A": A_NAMES[variant], "B": B_NAMES[variant],
    }


def source_for(family, methods, variant):
    substitution = names(variant)
    rendered = [body.format(**substitution) for _, body in methods]
    if variant % 4 == 0:
        rendered.reverse()
    if variant % 5 == 0:
        rendered.append("    public static int normalize(int {A}) {{\n"
                        "        return {A};\n"
                        "    }}".format(**substitution))
    header = "// Variant {} of the {} solution (renamed identifiers)\n".format(variant, family)
    if variant % 3 == 0:
        header += "// Comments added by this submission.\n"
    return header + "public class Solution {\n" + "\n\n".join(rendered) + "\n}\n"


def main():
    target = Path(sys.argv[1]) if len(sys.argv) > 1 else Path(
        "src/test/resources/testdata/large/submissions")
    target.mkdir(parents=True, exist_ok=True)
    number = 0
    for family, methods in TEMPLATES.items():
        for variant in range(VARIANTS):
            number += 1
            team = target / "Team{:03d}".format(number)
            team.mkdir(parents=True, exist_ok=True)
            (team / "Solution.java").write_text(
                source_for(family, methods, variant), encoding="utf-8")
    print("Generated {} submissions in {}".format(number, target))


if __name__ == "__main__":
    main()
