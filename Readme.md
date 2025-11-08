


# Technologies

* JDK-21
* [Maven](https://maven.apache.org/) as a build tool.
* [TestNG](https://testng.org/) as a unit test framework.
* [SHAFT_ENGINE](https://github.com/MohabMohie/SHAFT_ENGINE) which is a Test Automation Engine that provides a unified high-level interface to any of the underlying test automation frameworks.
* [Appium ](https://appium.io/) for GUI testing.
* [Allure Report Framework](https://docs.qameta.io/allure/) for generating test execution report.



# Run the Test

Prerequisites:
- jdk-21 and maven should be installed
- emulator or real device connected
- rename auth.example.json to auth.json and include your own credentials. i have putten a valid one you can use


### Run the Test locally

* Run the following command for all test cases except permissions
```
mvn clean test -DexcludedGroups=permissions
```

* Run the following command for permission test cases
```
mvn clean test -Dgroups=permissions -Dmobile_autoGrantPermissions=false
```
* The report will be generated automatically after running the test and will be in the allure-report folder