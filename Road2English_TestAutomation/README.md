# Road2English Test Automation

## Run in IntelliJ IDEA
1. Extract the ZIP and open this folder as a Maven project (pom.xml).
2. Select JDK 17 or 21, install Chrome, and ensure Maven and dependency downloads are available. Selenium Manager normally resolves the matching driver; offline users must provide a compatible driver on PATH.
3. In the terminal run `mvn clean test`. Alternatively run RunTest using the JUnit runner after importing Maven dependencies.
4. For visible browser execution: `mvn test -Dheadless=false`.
5. Smoke only: `mvn test "-Dcucumber.filter.tags=@smoke"`.
6. Candidate defect only: `mvn test "-Dcucumber.filter.tags=@candidate"`.
7. Reports: target/cucumber.html, target/cucumber.json, target/cucumber.xml and target/surefire-reports. Failures attach screenshots to Cucumber reports.

Default target is the public website. Override only with an authorised instance using `-DbaseUrl=https://...`. One browser per scenario, sequential execution, explicit waits, no writes to the application repository. The candidate policy test is excluded by default until the owner confirms intended behaviour. The suite uses Java 17-compatible source and pinned dependency versions; compatibility was not executed here.

## Design
Home, Quiz and Results page objects encapsulate UI operations; Steps owns assertions and scenario lifecycle. Stable IDs and data attributes come from source inspection. Fresh element lookup handles full DOM replacement. Tests use a full pool to locate single/multiple-answer examples without assuming shuffled order. Scoring tests read the public question bank as a read-only oracle and select through the UI; they do not independently validate historical facts or mutate application state.

See TEST_REPORT.md for coverage, findings and execution limitations. No original source copied or modified.
