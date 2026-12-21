package br.com.homescholling.arch;

import com.tngtech.archunit.core.importer.ImportOption;
import com.tngtech.archunit.junit.AnalyzeClasses;
import com.tngtech.archunit.junit.ArchTest;
import com.tngtech.archunit.lang.ArchRule;
import jakarta.persistence.Entity;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RestController;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.classes;
import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noClasses;
import static com.tngtech.archunit.library.dependencies.SlicesRuleDefinition.slices;

@AnalyzeClasses(
        packages = "br.com.homescholling",
        importOptions = ImportOption.DoNotIncludeTests.class)
public class HexagonalArchTest {
    @ArchTest
    static final ArchRule domainDoesNotDependOnApplicationOrAdapters =
            noClasses().that().resideInAPackage("..usecase..model..")
                    .should().dependOnClassesThat()
                    .resideInAnyPackage("..usecase..service..", "..usecase..adapter..")
                    .allowEmptyShould(true);

    @ArchTest
    static final ArchRule domainDoesNotDependOnFrameworks =
            noClasses().that().resideInAPackage("..usecase..model..")
                    .should().dependOnClassesThat()
                    .resideInAnyPackage(
                            "org.springframework..",
                            "jakarta.persistence..",
                            "com.fasterxml.jackson..",
                            "jakarta.validation..")
                    .allowEmptyShould(true);


    @ArchTest
    static final ArchRule applicationDoesNotDependOnAdapters =
            noClasses().that().resideInAPackage("..usecase..service..")
                    .should().dependOnClassesThat().resideInAPackage("..adapter..")
                    .allowEmptyShould(true);

    @ArchTest
    static final ArchRule inputPortsAreInterfaces =
            classes().that().resideInAPackage("..usecase..port.in..")
                    .should().beInterfaces()
                    .allowEmptyShould(true);

    @ArchTest
    static final ArchRule outputPortsAreInterfaces =
            classes().that().resideInAPackage("..usecase..port.out..")
                    .should().beInterfaces()
                    .allowEmptyShould(true);

    @ArchTest
    static final ArchRule applicationServicesAreInServicePackage =
            classes().that().resideInAPackage("..usecase..service..")
                    .should().beAnnotatedWith(Service.class)
                    .orShould().haveSimpleNameEndingWith("Service")
                    .allowEmptyShould(true);


    @ArchTest
    static final ArchRule inputAdaptersDoNotDependOnOutputAdapters =
            noClasses().that().resideInAPackage("..adapter.external..")
                    .should().dependOnClassesThat().resideInAPackage("..adapter.driven..")
                    .allowEmptyShould(true);

    @ArchTest
    static final ArchRule outputAdaptersDoNotDependOnInputAdapters =
            noClasses().that().resideInAPackage("..adapter.driven..")
                    .should().dependOnClassesThat().resideInAPackage("..adapter.external..")
                    .allowEmptyShould(true);

    @ArchTest
    static final ArchRule controllersAreInAdapterExternal =
            classes().that().areAnnotatedWith(RestController.class)
                    .should().resideInAPackage("..adapter.external..")
                    .allowEmptyShould(true);

    @ArchTest
    static final ArchRule jpaEntitiesAreInEntityPackage =
            classes().that().areAnnotatedWith(Entity.class)
                    .should().resideInAPackage("..usecase..entity..")
                    .allowEmptyShould(true);

    @ArchTest
    static final ArchRule infrastructureComponentsAreInAdapterOrConfig =
            classes().that().areAnnotatedWith(Component.class)
                    .and().resideInAPackage("..br.com.homescholling..")
                    .should().resideInAnyPackage("..adapter..", "..config..", "..usecase..service..", "..usecase..converter..")
                    .allowEmptyShould(true);


    @ArchTest
    static final ArchRule modulesHaveNoCycles =
            slices().matching("br.com.homescholling.usecase.(*).(*)..")
                    .should().beFreeOfCycles()
                    .allowEmptyShould(true);


    @ArchTest
    static final ArchRule enumerationsDoNotDependOnEntities =
            noClasses().that().resideInAPackage("..enumeration..")
                    .should().dependOnClassesThat().resideInAPackage("..entity..")
                    .allowEmptyShould(true);
}