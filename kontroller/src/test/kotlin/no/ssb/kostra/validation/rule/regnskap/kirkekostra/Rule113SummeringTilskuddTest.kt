package no.ssb.kostra.validation.rule.regnskap.kirkekostra

import io.kotest.core.spec.style.BehaviorSpec
import no.ssb.kostra.area.regnskap.RegnskapConstants.FIELD_ART
import no.ssb.kostra.area.regnskap.RegnskapConstants.FIELD_BELOP
import no.ssb.kostra.area.regnskap.RegnskapConstants.FIELD_KONTOKLASSE
import no.ssb.kostra.area.regnskap.RegnskapConstants.FIELD_SKJEMA
import no.ssb.kostra.area.sosial.kvalifisering.KvalifiseringFieldDefinitions
import no.ssb.kostra.program.extension.toKostraRecord
import no.ssb.kostra.validation.report.Severity
import no.ssb.kostra.validation.rule.ForAllRowItem
import no.ssb.kostra.validation.rule.KostraTestFactory.validationRuleNoContextTest

class Rule113SummeringTilskuddTest : BehaviorSpec({
    include(
        validationRuleNoContextTest(
            sut = Rule113SummeringTilskudd(),
            expectedSeverity = Severity.ERROR,
            ForAllRowItem(
                "art mismatch",
                kostraRecordInTest("0F", "3", "590", "0"),
                expectedErrorMessage = "Korrigér slik at fila inneholder tilskudd (0) fra kommunen"
            ),
            ForAllRowItem(
                "belop = 0",
                kostraRecordInTest("0F", "3", "830", "0"),
                expectedErrorMessage = "Korrigér slik at fila inneholder tilskudd (0) fra kommunen"
            ),
            ForAllRowItem(
                "belop OK",
                kostraRecordInTest("0F", "3", "830", "-1"),
            ),
            ForAllRowItem(
                "skjema mismatch",
                kostraRecordInTest("42", "3", "830", "0"),
            ),
        )
    )
}) {
    companion object {
        private fun kostraRecordInTest(
            skjema: String,
            kontoklasse: String,
            art: String,
            belop: String,
        ) =
            listOf(
                mapOf(
                    FIELD_SKJEMA to skjema,
                    FIELD_KONTOKLASSE to kontoklasse,
                    FIELD_ART to art,
                    FIELD_BELOP to belop

                ).toKostraRecord(
                    lineNumber = 1,
                    fieldDefinitions = KvalifiseringFieldDefinitions.fieldDefinitions
                )
            )
    }
}
