package no.ssb.kostra.validation.rule.regnskap.kostra

import io.kotest.core.spec.style.BehaviorSpec
import no.ssb.kostra.area.regnskap.RegnskapConstants.FIELD_ART
import no.ssb.kostra.area.regnskap.RegnskapConstants.FIELD_BELOP
import no.ssb.kostra.area.regnskap.RegnskapConstants.FIELD_KONTOKLASSE
import no.ssb.kostra.area.regnskap.RegnskapConstants.FIELD_SKJEMA
import no.ssb.kostra.area.regnskap.RegnskapFieldDefinitions.fieldDefinitions
import no.ssb.kostra.program.extension.asList
import no.ssb.kostra.program.extension.toKostraRecord
import no.ssb.kostra.validation.report.Severity
import no.ssb.kostra.validation.rule.ForAllRowItem
import no.ssb.kostra.validation.rule.KostraTestFactory.validationRuleNoContextTest

class Rule025KombinasjonDriftKontoklasseArtTest : BehaviorSpec({
    include(
        validationRuleNoContextTest(
            sut = Rule025KombinasjonDriftKontoklasseArt(
                invalidDriftArtList = listOf("280")
            ),
            expectedSeverity = Severity.ERROR,
            ForAllRowItem(
                "feil regnskapstype, balanseregnskap",
                kostraRecordInTest("0B", "2", "100", 0),
            ),
            ForAllRowItem(
                "feil kontoklasse, investering",
                kostraRecordInTest("0A", "0", "100", 0),
            ),
            ForAllRowItem(
                "feil art, gyldig art i driftsregnskapet",
                kostraRecordInTest("0A", "1", "100", 0),
            ),
            ForAllRowItem(
                "Skal feilses, art 280 er ugyldig i driftsregnskapet",
                kostraRecordInTest("0A", "1", "280", 1),
                expectedErrorMessage = "Korrigér ugyldig art '280' i driftsregnskapet til en gyldig art i driftsregnskapet eller overfør posteringen til investeringsregnskapet."
            ),
        )
    )
}) {
    companion object {

        private fun kostraRecordInTest(
            skjema: String,
            kontoklasse: String,
            art: String,
            belop: Int,
        ) =
            mapOf(
                FIELD_SKJEMA to skjema,
                FIELD_KONTOKLASSE to kontoklasse,
                FIELD_ART to art,
                FIELD_BELOP to belop.toString()
            ).toKostraRecord(
                lineNumber = 1,
                fieldDefinitions = fieldDefinitions
            ).asList()
    }
}
