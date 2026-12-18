# ShopFlow – SDET Git/GitHub/Jenkins Practice Project

A small Selenium + Java + TestNG + Maven Page Object Model project for practising a realistic team workflow.

## Application under test
https://www.saucedemo.com/

Demo credentials:
- Username: `standard_user`
- Password: `secret_sauce`

This is a public demo application. Do not use real credentials or sensitive data.

## Requirements
- JDK 17+
- Maven 3.8+
- Chrome browser
- Git

Selenium 4.27 includes Selenium Manager, which normally resolves the matching browser driver automatically.

## Run locally
```bash
mvn clean test
```

The suite runs using `testng.xml`. Surefire/TestNG XML reports are written to:
`target/surefire-reports/`

## Project structure
```text
src
 ├── main/java
 │    ├── base/       Browser setup and teardown
 │    └── pages/      Page Object classes
 └── test/java
      └── tests/      TestNG test classes
```

## Git workflow to practise
1. Create a GitHub repository named `shopflow-ui-automation`.
2. Initialise Git in this project folder: `git init`
3. Check files: `git status`
4. Stage files: `git add .`
5. Commit: `git commit -m "Initial ShopFlow automation project"`
6. Add your GitHub remote and push your branch.
7. Create a feature branch: `git switch -c feature/cart-tests`
8. Make a small change, run tests, commit and push the branch.
9. Open a Pull Request on GitHub and review the diff.
10. Merge the PR after review.

Do not commit `target/`, IDE metadata, passwords, tokens or other secrets.

## Jenkins practice
- Install/configure JDK 17 and Maven in Jenkins tool configuration using names `JDK17` and `Maven3`, or adjust the names in `Jenkinsfile`.
- Create a Pipeline job.
- Select **Pipeline script from SCM**, Git, and provide your repository URL and branch.
- Jenkins checks out the repository and runs `mvn -B clean test`.
- The `post` section publishes JUnit-compatible Surefire XML reports.

For a Linux Jenkins agent the pipeline uses `sh`. On a Windows-only agent, replace it with:
`bat 'mvn -B clean test'`

## Suggested practice sequence
Git basics → branches → Pull Request → merge conflict → Jenkins Freestyle job → Jenkins Pipeline → webhook trigger → investigate a failed build.
