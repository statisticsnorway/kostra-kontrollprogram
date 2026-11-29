package no.ssb.kostra.validation.rule.regnskap

import io.kotest.core.spec.style.BehaviorSpec
import no.ssb.kostra.area.regnskap.RegnskapConstants.FIELD_ART
import no.ssb.kostra.area.regnskap.RegnskapConstants.FIELD_BELOP
import no.ssb.kostra.area.regnskap.RegnskapConstants.FIELD_FUNKSJON
import no.ssb.kostra.area.regnskap.RegnskapConstants.FIELD_KONTOKLASSE
import no.ssb.kostra.area.regnskap.RegnskapConstants.TITLE_ART
import no.ssb.kostra.area.regnskap.RegnskapConstants.TITLE_FUNKSJON
import no.ssb.kostra.area.regnskap.RegnskapConstants.TITLE_KONTOKLASSE
import no.ssb.kostra.area.regnskap.RegnskapFieldDefinitions.fieldDefinitions
import no.ssb.kostra.program.extension.toKostraRecord
import no.ssb.kostra.validation.report.Severity
import no.ssb.kostra.validation.rule.ForAllRowItem
import no.ssb.kostra.validation.rule.KostraTestFactory.validationRuleNoContextTest


class Rule015DuplicatesTest : BehaviorSpec({
    include(
        validationRuleNoContextTest(
            sut = Rule015Duplicates(
                listOf(FIELD_KONTOKLASSE, FIELD_FUNKSJON, FIELD_ART)
                        to listOf(TITLE_KONTOKLASSE, TITLE_FUNKSJON, TITLE_ART)
            ),
            expectedSeverity = Severity.WARNING,
            ForAllRowItem(
                "No duplicates",
                listOf(
                    mapOf(
                        FIELD_KONTOKLASSE to "1",
                        FIELD_FUNKSJON to "100 ",
                        FIELD_ART to "710",
                        FIELD_BELOP to "1"
                    ).toKostraRecord(1, fieldDefinitions),
                    mapOf(
                        FIELD_KONTOKLASSE to "0",
                        FIELD_FUNKSJON to "200 ",
                        FIELD_ART to "610",
                        FIELD_BELOP to "2"
                    ).toKostraRecord(2, fieldDefinitions)
                )
            ),
            ForAllRowItem(
                "Has duplicates",
                listOf(
                    mapOf(
                        FIELD_KONTOKLASSE to "1",
                        FIELD_FUNKSJON to "100 ",
                        FIELD_ART to "710",
                        FIELD_BELOP to "1"
                    ).toKostraRecord(1, fieldDefinitions),
                    mapOf(
                        FIELD_KONTOKLASSE to "1",
                        FIELD_FUNKSJON to "100 ",
                        FIELD_ART to "710",
                        FIELD_BELOP to "2"
                    ).toKostraRecord(2, fieldDefinitions),
                ),
                expectedErrorMessage =
                    "Det er oppgitt flere beløp på samme kombinasjon av " +
                            "(Kontoklasse = '1' * Funksjon = '100' * Art = '710') med beløpene [1, 2].<br/> " +
                            "Hvis dette er riktig, kan du sende inn filen, og beløpene summeres hos SSB. " +
                            "Dersom dette er feil må recordene korrigeres før innsending til SSB."
            ),
        )
    )
})