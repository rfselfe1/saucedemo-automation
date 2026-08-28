# Java Selenium Framework

## Run
```bash
mvn clean test
```
Overrides: `-Dbrowser=firefox -Dheadless=true -DreportType=allure` or `SAUCE_BROWSER`, `SAUCE_PASSWORD`, etc.
Reports are below `target/`. Generate Allure HTML with `allure serve target/allure-results`.
