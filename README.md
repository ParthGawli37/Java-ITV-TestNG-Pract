# TestNG and Selenium practice

Java practice project that shows the main TestNG features with real browser tests.

| Class | What it shows |
|---|---|
| `district.DistrictTest` | Choosing a city on a ticket site, with hard and soft assertions |
| `district.RetryAnalyzer`, `RetryListener` | Running a failed test again automatically |
| `orange.AppLogin` | Login with a name and password from `testng.xml`, run twice with `invocationCount` |
| `orange.Login` | Priorities, groups, dependent tests and setup methods (the test steps only print a line) |
| `orange.Generic` | Steps before and after the whole suite |
| `utils.DataProviderUtils` | A data provider |

## Try the demo

You need **Java 17 or newer** and **Google Chrome**. Maven downloads itself on the first run.

```bash
git clone https://github.com/ParthGawli37/Java-ITV-TestNG-Pract.git
cd Java-ITV-TestNG-Pract
./mvnw test          # Windows: mvnw.cmd test
```

Chrome opens a few times and 7 tests run in under a minute. The report is `target/surefire-reports/index.html`.

| What to run | Command |
|---|---|
| The demo | `./mvnw test` |
| Without showing the browser | `./mvnw test -Dheadless=true` |
| On the live District and OrangeHRM demo sites | `./mvnw test -Dsite=live` |

In Eclipse, import it with **File > Import > Existing Maven Projects**, then right-click `testng.xml` and run it.

## Built to keep working

- The tests run against small practice pages bundled in `resources/demo-site`, so they do not break when a
  public website changes or is down.
- The Maven version and every library version are fixed, so a later run uses the same code as today.
- Selenium finds the matching browser driver by itself. No driver or jar path is stored in the project.
- A GitHub Actions workflow runs the demo on every change and once a month.

If a future Chrome is too new for the Selenium version used here, raise the `selenium-java` version in `pom.xml`.

Author: Parth Gawli
