package br.com.homescholling.usecase;

import com.tngtech.archunit.core.importer.ImportOption;
import com.tngtech.archunit.junit.AnalyzeClasses;
import com.tngtech.archunit.junit.ArchTest;
import com.tngtech.archunit.lang.ArchRule;
import org.springframework.web.bind.annotation.RestController;

//import jakarta.persistence.Entity;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.classes;
import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noClasses;
import static com.tngtech.archunit.library.dependencies.SlicesRuleDefinition.slices;

@AnalyzeClasses(
        packages = "br.com.homescholling",
        importOptions = ImportOption.DoNotIncludeTests.class)
public class HexagonalArchTest {
    @ArchTest
    static final ArchRule dominioNaoDependeDeAplicacaoNemeAdaptadores =
            noClasses().that().resideInAPackage("..domain..")
                    .should().dependOnClassesThat()
                    .resideInAnyPackage("..application..", "..adapter..")
                    .allowEmptyShould(true);

    @ArchTest
    static final ArchRule dominioNaoDependeDeFrameworks =
            noClasses().that().resideInAPackage("..domain..")
                    .should().dependOnClassesThat()
                    .resideInAnyPackage(
                            "org.springframework..",
                            "jakarta.persistence..",
                            "com.fasterxml.jackson..",
                            "jakarta.validation..")
                    .allowEmptyShould(true);


    @ArchTest
    static final ArchRule aplicacaoNaoDependeDeAdaptadores =
            noClasses().that().resideInAPackage("..application..")
                    .should().dependOnClassesThat().resideInAPackage("..adapter..")
                    .allowEmptyShould(true);

    @ArchTest
    static final ArchRule portasDeEntradaSaoInterfaces =
            classes().that().resideInAPackage("..application.port.in..")
                    .should().beInterfaces()
                    .allowEmptyShould(true);

    @ArchTest
    static final ArchRule portasDeSaidaSaoInterfaces =
            classes().that().resideInAPackage("..application.port.out..")
                    .should().beInterfaces()
                    .allowEmptyShould(true);

    @ArchTest
    static final ArchRule servicosDeAplicacaoEstaoEmService =
            classes().that().resideInAPackage("..application.service..")
                    .should().beAnnotatedWith(Service.class)
                    .orShould().haveSimpleNameEndingWith("Service")
                    .allowEmptyShould(true);


    @ArchTest
    static final ArchRule adaptadoresDeEntradaNaoDependemDeSaida =
            noClasses().that().resideInAPackage("..adapter.in..")
                    .should().dependOnClassesThat().resideInAPackage("..adapter.out..")
                    .allowEmptyShould(true);

    @ArchTest
    static final ArchRule adaptadoresDeSaidaNaoDependemDeEntrada =
            noClasses().that().resideInAPackage("..adapter.out..")
                    .should().dependOnClassesThat().resideInAPackage("..adapter.in..")
                    .allowEmptyShould(true);

    @ArchTest
    static final ArchRule controllersEstaoEmAdapterIn =
            classes().that().areAnnotatedWith(RestController.class)
                    .should().resideInAPackage("..adapter.in..")
                    .allowEmptyShould(true);

//    @ArchTest
//    static final ArchRule entidadesJpaEstaoEmAdapterOut =
//            classes().that().areAnnotatedWith(Entity.class)
//                    .should().resideInAPackage("..adapter.out..")
//                    .allowEmptyShould(true);

    @ArchTest
    static final ArchRule componentesDeInfraEstaoEmAdapterOuConfig =
            classes().that().areAnnotatedWith(Component.class)
                    .and().resideInAPackage("..br.com.homescholling..")
                    .should().resideInAnyPackage("..adapter..", "..config..", "..application.service..")
                    .allowEmptyShould(true);


    @ArchTest
    static final ArchRule modulosNaoTemCiclos =
            slices().matching("br.com.homescholling.(*)..")
                    .should().beFreeOfCycles();


    @ArchTest
    static final ArchRule enumerationsNaoDependemDeEntities =
            noClasses().that().resideInAPackage("..enumeration..")
                    .should().dependOnClassesThat().resideInAPackage("..entity..")
                    .allowEmptyShould(true);
}
