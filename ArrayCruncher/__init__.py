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
def test2():
    """getMean() on [-2, 5, 5, 3, 2, 2] is 3"""
    check50.run("java ArrayCruncherTester").stdout("Calling getMean\(\) on normal\.\.\.PASSED").exit()

