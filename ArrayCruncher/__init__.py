import check50

@check50.check()
def exists():
    """ArrayCruncher.java exists."""
    check50.exists("ArrayCruncher.java")
    check50.include("ArrayCruncherTester.java")

@check50.check(exists)
def compiles():
    """ArrayCruncher.java compiles"""
    check50.run("javac *.java").exit(0)

@check50.check(compiles)
def mean():
    """getMean() on [-2, 5, 5, 3, 2, 2] is 3"""
    check50.run("java ArrayCruncherTester").stdout("Calling getMean\(\) on normal\.\.\.PASSED").exit()

@check50.check(compiles)
def max_normal():
    """getMaximum() on [-2, 5, 5, 3, 2, 2] is 3"""
    check50.run("java ArrayCruncherTester").stdout("Calling getMaximum\(\) on normal\.\.\.PASSED").exit()

@check50.check(compiles)
def max_tricky():
    """getMaximum() on [-10, -12, 2147483647, 1000000000, 13, 1] is 2147483647"""
    check50.run("java ArrayCruncherTester").stdout("Calling getMaximum\(\) on tricky\.\.\.PASSED").exit()

@check50.check(compiles)
def count_odds():
    """countOdds() on [-2, 5, 5, 3, 2, 2] is 3"""
    check50.run("java ArrayCruncherTester").stdout("Calling countOdds\(\) on normal\.\.\.PASSED").exit()

@check50.check(compiles)
def detect_perfect_squares_normal():
    """detectPerfectSquares() on [-2, 5, 5, 3, 2, 2] is false"""
    check50.run("java ArrayCruncherTester").stdout("Calling detectPerfectSquares\(\) on normal\.\.\.PASSED").exit()

@check50.check(compiles)
def detect_perfect_squares_tricky():
    """detectPerfectSquares() on [-10, -12, 2147483647, 1000000000, 13, 1] is true"""
    check50.run("java ArrayCruncherTester").stdout("Calling detectPerfectSquares\(\) on tricky\.\.\.PASSED").exit()
    
@check50.check(compiles)
def reverse():
    """reverse() on [-2, 5, 5, 3, 2, 2] is [2, 2, 3, 5, 5, -2]"""
    check50.run("java ArrayCruncherTester").stdout("Calling reverse\(\) on normal\.\.\.PASSED").exit()

@check50.check(compiles)
def second_largest_normal():
    """getSecondLargest() on [-2, 5, 5, 3, 2, 2] is 5"""
    check50.run("java ArrayCruncherTester").stdout("Calling getSecondLargest\(\) on normal\.\.\.PASSED").exit()

@check50.check(compiles)
def second_largest_tricky():
    """getSecondLargest() on [-10, -12, 2147483647, 1000000000, 13, 1] is 1000000000"""
    check50.run("java ArrayCruncherTester").stdout("Calling getSecondLargest\(\) on tricky\.\.\.PASSED").exit()
