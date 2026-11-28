package no.ssb.kostra.validation.rule.regnskap.kostra

import io.kotest.core.spec.style.BehaviorSpec
import no.ssb.kostra.area.regnskap.RegnskapConstants.FIELD_ART
import no.ssb.kostra.area.regnskap.RegnskapConstants.FIELD_BELOP
import no.ssb.kostra.area.regnskap.RegnskapConstants.FIELD_FUNKSJON
import no.ssb.kostra.area.regnskap.RegnskapConstants.FIELD_KONTOKLASSE
import no.ssb.kostra.area.regnskap.RegnskapConstants.FIELD_REGION
import no.ssb.kostra.area.regnskap.RegnskapConstants.FIELD_SKJEMA
import no.ssb.kostra.area.regnskap.RegnskapFieldDefinitions.fieldDefinitions
import no.ssb.kostra.program.extension.toKostraRecord
import no.ssb.kostra.validation.report.Severity
import no.ssb.kostra.validation.rule.ForAllRowItem
import no.ssb.kostra.validation.rule.KostraTestFactory.validationRuleNoContextTest

class Rule145AvskrivningerMotpostAvskrivningerTest : BehaviorSpec({
    include(
        validationRuleNoContextTest(
            sut = Rule145AvskrivningerMotpostAvskrivninger(),
            expectedSeverity = Severity.ERROR,
            ForAllRowItem(
                "all conditions match, Severity.ERROR",
                kostraRecordInTest("420400", "0A", "1", "860", "990", "0"),
                expectedErrorMessage = "Korrigér i fila slik at den inneholder motpost avskrivninger (0), føres på funksjon 860 og art 990."
            ),
            ForAllRowItem(
                "all conditions match, Severity.INFO",
                kostraRecordInTest("420400", "0K", "3", "860", "990", "0"),
                expectedErrorMessage = "Korrigér i fila slik at den inneholder motpost avskrivninger (0), føres på funksjon 860 og art 990.",
                expectedSeverity = Severity.INFO
            ),
            ForAllRowItem(
                "isOsloBydel = true",
                kostraRecordInTest("030101", "0A", "1", "860", "990", "0"),
            ),
            ForAllRowItem(
                "isBevilgningDriftRegnskap = false",
                kostraRecordInTest("420400", "0A", "0", "860", "990", "0"),
            ),
            ForAllRowItem(
                "funksjon != 860",
                kostraRecordInTest("420400", "0A", "1", "861", "990", "0"),
            ),
            ForAllRowItem(
                "art != 990",
                kostraRecordInTest("420400", "0A", "1", "860", "991", "0"),
            ),
            ForAllRowItem(
                "belop != 0",
                kostraRecordInTest("420400", "0A", "1", "860", "990", "1"),
            )
        )
    )
}) {
    companion object {
        private fun kostraRecordInTest(
            region: String,
            skjema: String,
            kontoklasse: String,
            funksjon: String,
            art: String,
            belop: String,
        ) = listOf(
            mapOf(
                FIELD_REGION to region,
                FIELD_SKJEMA to skjema,
                FIELD_KONTOKLASSE to kontoklasse,
                FIELD_FUNKSJON to funksjon,
                FIELD_ART to art,
                FIELD_BELOP to belop,
            ).toKostraRecord(
                lineNumber = 1,
                fieldDefinitions = fieldDefinitions
            )
        )
    }
}