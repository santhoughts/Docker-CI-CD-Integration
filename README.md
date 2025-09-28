DemoBlaze Automation Framework (POM + TestNG + WebDriverManager)
==============================================================

How to use:
1. Unzip and import as an Existing Maven Project in Eclipse or IntelliJ.
2. Run tests via TestNG (testng.xml) or `mvn test`.

Notes:
- Uses WebDriverManager to auto-manage chromedriver.
- Config in com.demoblaze.utils.Config (base.url). Update if needed.
- Tests use dynamic test data generator for unique usernames.
- Tests are grouped in classes; extend and refine assertions as needed.
