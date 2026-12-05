package com.saucedemo.architecture;

import com.tngtech.archunit.core.domain.JavaClasses;
import com.tngtech.archunit.core.importer.ClassFileImporter;
import com.tngtech.archunit.core.importer.ImportOption;
import net.serenitybdd.screenplay.Question;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static com.tngtech.archunit.base.DescribedPredicate.alwaysTrue;
import static com.tngtech.archunit.core.domain.JavaClass.Predicates.resideInAnyPackage;
import static com.tngtech.archunit.core.domain.JavaClass.Predicates.simpleName;
import static com.tngtech.archunit.core.domain.JavaClass.Predicates.simpleNameEndingWith;
import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.classes;
import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noClasses;
import static com.tngtech.archunit.library.dependencies.SlicesRuleDefinition.slices;

/**
 * Guards the layer boundaries so the framework stays clean as it grows.
 * Runs in seconds with {@code mvn test} (no browser).
 *
 * <pre>
 *   glue (Cucumber steps)  ──►  screenplay  ──►  infrastructure  ──►  domain
 *            └───────────────────────┴────────────────┴────────────────►  domain
 * </pre>
 */
class CleanArchitectureTest {

    private static final String ROOT = "com.saucedemo";

    private static JavaClasses classes;

    @BeforeAll
    static void importClasses() {
        classes = new ClassFileImporter()
                .withImportOption(ImportOption.Predefined.DO_NOT_INCLUDE_TESTS)
                .importPackages(ROOT);
    }

    @Test
    void domainIsPureJava() {
        classes().that().resideInAPackage("..domain..")
                .should().onlyDependOnClassesThat()
                .resideInAnyPackage("..domain..", "java..")
                .because("the domain must not know about Serenity, Selenium or config sources")
                .check(classes);
    }

    @Test
    void infrastructureDoesNotDependOnScreenplay() {
        noClasses().that().resideInAPackage("..infrastructure..")
                .should().dependOnClassesThat().resideInAPackage("..screenplay..")
                .check(classes);
    }

    @Test
    void pageTargetsAreOnlyUsedInsideScreenplay() {
        JavaClasses mainAndTest = new ClassFileImporter().importPackages(ROOT);
        classes().that().resideInAPackage("..screenplay..")
                .and(simpleNameEndingWith("Page").or(simpleName("HeaderBar")))
                .and().doNotImplement(Question.class)
                .should().onlyBeAccessed().byClassesThat().resideInAPackage("..screenplay..")
                .because("steps should talk in tasks and questions, not locators")
                .check(mainAndTest);
    }

    @Test
    void featureSlicesAreIndependent() {
        slices().matching(ROOT + ".screenplay.(*)..")
                .should().notDependOnEachOther()
                .ignoreDependency(alwaysTrue(),
                        resideInAnyPackage(ROOT + ".screenplay.core..", ROOT + ".screenplay.navigation.."))
                .because("login, inventory, cart and checkout must evolve independently; "
                        + "shared code belongs in screenplay.core or screenplay.navigation")
                .check(classes);
    }

    @Test
    void stepDefinitionsDoNotUseLocatorsOrWebDriverDirectly() {
        JavaClasses glue = new ClassFileImporter()
                .withImportOption(ImportOption.Predefined.ONLY_INCLUDE_TESTS)
                .importPackages(ROOT + ".glue");
        noClasses().should().dependOnClassesThat()
                .resideInAnyPackage("org.openqa.selenium..", "net.serenitybdd.screenplay.targets..")
                .because("glue code must go through Screenplay tasks and questions")
                .check(glue);
    }
}
