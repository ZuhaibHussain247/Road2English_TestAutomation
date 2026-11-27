# Investigation and verification report — 27 November 2026

Sources: https://zuhaibhussain247.github.io/Road2English/ ; https://github.com/zuhaibhussain247/Road2English (main); https://raw.githubusercontent.com/ZuhaibHussain247/Road2English/main/app.js ; https://raw.githubusercontent.com/ZuhaibHussain247/Road2English/main/index.html . Commit SHA not captured; deployed JS parity not verified.

## Coverage
| Area | Scenarios | Priority |
|---|---:|---|
| Setup, topic guard, pool and counts | 6 | High |
| Quiz, feedback, navigation, exit | 8 | High |
| Results and scoring boundary | 3 | High |
| Timer and candidate exam policy | 2 | High |

19 total scenario instances; 18 default, 1 opt-in candidate. Execution: 0 passed, 0 failed, 0 executed; 19 not run. Java 21 and Chromium available; Maven and chromedriver not found on PATH; direct network DNS failed. No Maven compilation, dependency resolution, Cucumber dry run or live browser execution. Static checks are not runtime evidence.

## Potential defects (source-derived, not browser reproduced)
* D01 High, pending requirement confirmation: app.js 181–186 and 388–392 expose check-answer in both modes. Reproduce by starting exam, selecting required answers and clicking Check answer. Conventional exam expectation: feedback only after submission. Candidate scenario included.
* D02 High, pending requirement confirmation: app.js 300–313 stops timer at zero; 204 explicitly invites remaining answers; 372–392 does not gate answers on time. Reproduce by waiting for expiry and answering. Conventional expectation: exam stops accepting changes and scores completed answers. Not automated due to runtime and requirement uncertainty.
* D03 Low, source discrepancy: app.js 56 rounds displayed reduced-pool exam duration to whole minutes, while 300 rounds actual duration to seconds. With 20 questions, home says 38 minutes while countdown begins at 37:30. Confirm in browser before filing as defect.

No confirmed browser defects. The app intentionally prevents incomplete submissions; strict timed-exam semantics require owner confirmation. Further coverage: keyboard navigation, timer expiry, reduced pool timer, mobile layouts, accessibility, cross-browser compatibility and independent content accuracy. No external links are clicked. No repository changes or pushes.

## Autonomous decisions
Prioritised scoring and submission guard over visual checks, chose Chrome and sequential isolated sessions, used read-only bank oracle for randomised answers, excluded candidate policy from baseline. Dependency versions selected without runtime compatibility verification.
