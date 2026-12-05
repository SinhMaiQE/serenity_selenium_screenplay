# Serenity Screenplay Framework

UI acceptance-test framework for [SauceDemo](https://www.saucedemo.com/) built with
**Serenity BDD + Selenium + Cucumber** using the **Screenplay pattern**, organised in
clean-architecture layers and running scenarios in parallel.

---

## Table of Contents

1. [Tech Stack](#tech-stack)
2. [Architecture](#architecture)
3. [Project Structure](#project-structure)
4. [How to Run Tests](#how-to-run-tests)
5. [Add a New Feature, Step by Step](#add-a-new-feature-step-by-step)
6. [Environment Configuration](#environment-configuration)
7. [Test Tags Strategy](#test-tags-strategy)
8. [CI](#ci)
9. [Reports](#reports)

---

## Tech Stack

| Tool | Version | Purpose |
|------|---------|---------|
| Java | 17+ | Language |
| Maven (wrapper) | 3.9.9 | Build (`./mvnw`, no global install needed) |
| Serenity BDD | 4.1.17 | Screenplay, orchestration, reporting |
| Selenium | 4.25.0 (aligned via `selenium-bom`) | Browser automation |
| Cucumber | 7.17.0 on JUnit 5 Platform | Gherkin, parallel execution |
| ArchUnit | 1.3.0 | Enforces the architecture rules |
| Logback | 1.5 | Logging (`logback-test.xml`) |

---

## Architecture

```
┌────────────────────────────────────────────────────────────────────┐
│ glue (src/test)        Cucumber steps, hooks, parameter types        │
│   speaks only in Tasks / Questions / domain types: no locators       │
└──────────────┬─────────────────────────────────────────────────────┘
               ▼
┌────────────────────────────────────────────────────────────────────┐
│ screenplay (src/main)  one package per business feature             │
│   login · inventory · cart · checkout   (independent slices)        │
│   navigation · core                      (shared by all slices)     │
│   each slice = Page targets + Tasks + Questions                     │
└──────────────┬─────────────────────────────────────────────────────┘
               ▼
┌────────────────────────────────────────────────────────────────────┐
│ infrastructure         config loading, credentials adapter          │
└──────────────┬─────────────────────────────────────────────────────┘
               ▼
┌────────────────────────────────────────────────────────────────────┐
│ domain                 pure Java: models + ports (no Serenity/Selenium) │
└────────────────────────────────────────────────────────────────────┘
```

The rules are **enforced** by [CleanArchitectureTest](src/test/java/com/saucedemo/architecture/CleanArchitectureTest.java)
(runs with `./mvnw test`, no browser):

| Rule | Why |
|------|-----|
| `domain` depends only on `java.*` | Business types stay testable and framework-free |
| `infrastructure` never depends on `screenplay` | Config/secrets don't know about UI |
| `*Page` / `HeaderBar` targets are used only inside `screenplay` | Steps talk in tasks/questions, so a locator change touches one file |
| Feature slices (`login`, `inventory`, `cart`, `checkout`) don't depend on each other | Features grow independently; shared code goes to `core` / `navigation` |
| Glue never touches `org.openqa.selenium` or `Target` | No WebDriver code leaks into step definitions |

---

## Project Structure

```
src/main/java/com/saucedemo
├── domain
│   ├── model        UserRole, UserCredentials, Product, SortOption, CustomerInformation
│   └── port         CredentialsProvider (interface)
├── infrastructure
│   ├── config       EnvironmentConfig (loader), TestEnvironment (typed accessors)
│   └── credentials  ConfiguredCredentialsProvider (env var → config)
└── screenplay
    ├── core         BaseTask, BaseQuestion, UiWaits
    ├── navigation   OpenTheApplication, OpenTheCart, HeaderBar, CartBadge, CurrentPath, CurrentPageTitle
    ├── login        LoginPage, Login, LoginErrorMessage
    ├── inventory    InventoryPage, AddToCart, SortProducts, DisplayedProducts, IsOnInventoryPage
    ├── cart         CartPage, RemoveFromCart, ProceedToCheckout, CartContents
    └── checkout     CheckoutPage, ProvideCustomerInformation, FinishOrder, OrderConfirmation, CheckoutErrorMessage

src/test/java/com/saucedemo
├── CucumberTestSuite.java          JUnit 5 suite (run by failsafe)
├── architecture/CleanArchitectureTest.java
└── glue
    ├── hooks        ScreenplayStageHooks (stage + actor per scenario, @actor:Name tag)
    ├── parameters   ParameterTypes ({role}, {sortOption}, CustomerInformation table)
    └── steps        LoginSteps, InventorySteps, CartSteps, CheckoutSteps

src/test/resources
├── config/{dev,stg}.properties
├── features/authentication/login.feature
├── features/shopping/{inventory,cart,checkout}.feature
├── junit-platform.properties       glue, plugins, parallelism
└── logback-test.xml
```

---

## How to Run Tests

### Prerequisites
- Java 17+
- Chrome (or Firefox / Edge). Drivers are downloaded automatically by Selenium Manager.
- Credentials as environment variables (see [Environment Configuration](#environment-configuration)).

### Commands

```bash
./mvnw test                       # architecture rules only (seconds, no browser)
./mvnw clean verify               # architecture rules + all acceptance scenarios + Serenity report
```

| Option | Default | Example |
|--------|---------|---------|
| `-Denv` | `dev` | `-Denv=stg` |
| `-Dbrowser` | `chrome` | `-Dbrowser=firefox` / `edge` |
| `-Dheadless` | `false` | `-Dheadless=true` |
| `-Dparallelism` | `4` | `-Dparallelism=8` (parallel scenarios / browsers) |
| `-Dcucumber.filter.tags` | all | `-Dcucumber.filter.tags="@smoke and not @negative"` |
| `-D<config key>` | from file | `-Dbase.url=https://other-host/` |

```bash
# Full CI-style run
./mvnw clean verify -Denv=stg -Dbrowser=chrome -Dheadless=true -Dparallelism=6 -Dcucumber.filter.tags="@smoke"
```

Windows: use `mvnw.cmd` instead of `./mvnw`.

Acceptance tests run in the `integration-test` phase (maven-failsafe). The Serenity report is
aggregated **before** the build fails, so you always get a report.

---

## Add a New Feature, Step by Step

Example: *"user can open a product's details page"*.

### 1. Domain (only if a new business concept is needed)
Plain Java records/enums in `domain/model`. No Selenium or Serenity imports: the build fails if you add one.

### 2. Screenplay slice: targets, tasks, questions
Create (or reuse) a package per business feature, e.g. `screenplay/product`:

```java
// ProductDetailsPage.java: locators only
public final class ProductDetailsPage {
    public static final Target NAME = Target.the("product name").locatedBy(".inventory_details_name");
    private ProductDetailsPage() {}
}
```

```java
// OpenProductDetails.java: a Task
public class OpenProductDetails extends BaseTask {
    private final String product;
    public OpenProductDetails(String product) { this.product = product; }

    public static Performable of(String product) {
        return instrumented(OpenProductDetails.class, product);
    }

    @Override
    @Step("{0} opens the details of #product")
    public <T extends Actor> void performAs(T actor) {
        Target link = Target.the("link to {0}").locatedBy("//div[normalize-space()='{0}']").of(product);
        actor.attemptsTo(UiWaits.untilClickable(link), Click.on(link));
    }
}
```

```java
// DisplayedProductName.java: a Question (read-only)
public class DisplayedProductName extends BaseQuestion<String> {
    public static Question<String> value() { return new DisplayedProductName(); }
    @Override public String answeredBy(Actor actor) { return Text.of(ProductDetailsPage.NAME).answeredBy(actor); }
}
```

Rules:
- Tasks extend `BaseTask`, expose a static factory, and use `instrumented(...)` + `@Step` so they appear in the report.
- Questions extend `BaseQuestion<T>` and never change state.
- A slice must not import another slice. Shared things go to `screenplay/core` or `screenplay/navigation`.
- Always wait with `UiWaits`, never `Thread.sleep`.

### 3. Feature file
Put it under `src/test/resources/features/<area>/`, and tag it with the feature tag and `@smoke` / `@regression`.

```gherkin
@product
Feature: Product details
  Background:
    Given user is logged in as "STANDARD"

  @smoke @regression
  Scenario: Open product details
    When user opens the details of "Sauce Labs Backpack"
    Then the product name should be "Sauce Labs Backpack"
```

### 4. Step definitions
One class per feature in `glue/steps`. Steps only compose tasks and questions:

```java
public class ProductSteps {
    @When("user opens the details of {string}")
    public void opens(String product) {
        theActorInTheSpotlight().attemptsTo(OpenProductDetails.of(product));
    }

    @Then("the product name should be {string}")
    public void nameShouldBe(String expected) {
        theActorInTheSpotlight().should(seeThat(DisplayedProductName.value(), equalTo(expected)));
    }
}
```

Need state across steps? Store it in the actor (`actor.remember(...)` / `actor.recall(...)`), never in
static fields, so parallel scenarios stay isolated (see `CartSteps`).

### 5. Verify
```bash
./mvnw test                                                  # architecture still clean
./mvnw verify -Dcucumber.filter.tags="@product"             # new scenarios pass
```

---

## Environment Configuration

Files: `src/test/resources/config/<env>.properties`. Lookup order for every key:
**`-D` system property → properties file**. Credentials additionally check an OS env var first.

| Key | Description | Example |
|-----|-------------|---------|
| `base.url` | Entry URL | `https://www.saucedemo.com/` |
| `timeout` | Explicit wait timeout (s) | `12` |
| `expected.title` | Title after login | `Swag Labs` |
| `expected.path` | Path after login | `/inventory.html` |
| `credentials.<role>.username` / `.password` | Credentials; env override `TEST_<ROLE>_USERNAME` / `TEST_<ROLE>_PASSWORD` | `(set via env)` |

Roles: `STANDARD`, `LOCKED_OUT`, `PROBLEM`, `PERFORMANCE_GLITCH`, `INVALID`. In feature files they are case-insensitive and accept dashes or spaces (`locked-out`).

Code reads config only through `TestEnvironment` (typed) and the `CredentialsProvider` port.

```powershell
# Windows PowerShell
$env:TEST_STANDARD_USERNAME = "standard_user";   $env:TEST_STANDARD_PASSWORD = "secret_sauce"
$env:TEST_LOCKED_OUT_USERNAME = "locked_out_user"; $env:TEST_LOCKED_OUT_PASSWORD = "secret_sauce"
$env:TEST_INVALID_USERNAME = "invalid_user";      $env:TEST_INVALID_PASSWORD = "bad_password"
./mvnw.cmd clean verify
```

Adding an environment: copy `dev.properties` to `<name>.properties` and run with `-Denv=<name>`.

---

## Test Tags Strategy

| Tag | Use |
|-----|-----|
| `@smoke` | Critical happy paths, every commit |
| `@regression` | Full suite before release |
| `@login` `@inventory` `@cart` `@checkout` | Feature area (set at `Feature` level) |
| `@negative` | Expected errors / validation |
| `@actor:Name` | Name the scenario's actor in the report |
| `@serial` | Run the scenario alone (not in parallel with others) |
| `@wip` | Work in progress, excluded in CI |

---

## CI

[.github/workflows/ci.yml](.github/workflows/ci.yml):
1. **Architecture rules**: `./mvnw test`.
2. **Acceptance** on Chrome and Firefox (matrix), headless, 4 parallel scenarios; the Serenity report is uploaded as an artifact.
   Credentials come from repository secrets `TEST_<ROLE>_USERNAME` / `TEST_<ROLE>_PASSWORD`.
   A manual run (`workflow_dispatch`) accepts a tag expression and environment.

---

## Reports

- Serenity: `target/site/serenity/index.html`
- Cucumber HTML: `target/cucumber-reports/cucumber.html`
