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

class Rule150AvskrivningerTest : BehaviorSpec({
    include(
        validationRuleNoContextTest(
            sut = Rule150Avskrivninger(),
            expectedSeverity = Severity.ERROR,
            ForAllRowItem(
                "isOsloBydel = false, isBevilgningDriftRegnskap = true, funksjon matches #1, art matches, belop matches",
                kostraRecordInTest("420400", "0A", "1", "100 ", "590", "0"),
                expectedErrorMessage = "Korrigér i fila slik at den inneholder avskrivninger (0), føres på tjenestefunksjon og art 590.",
            ),
            ForAllRowItem(
                "isOsloBydel = false, isBevilgningDriftRegnskap = true, funksjon matches #2, art matches, belop matches",
                kostraRecordInTest("420400", "0A", "1", "799 ", "590", "0"),
                expectedErrorMessage = "Korrigér i fila slik at den inneholder avskrivninger (0), føres på tjenestefunksjon og art 590.",
            ),
            ForAllRowItem(
                "isOsloBydel = false, isBevilgningDriftRegnskap = true #2, funksjon matches #2, art matches, belop matches",
                kostraRecordInTest("420400", "0I", "3", "799 ", "590", "0"),
                expectedErrorMessage = "Korrigér i fila slik at den inneholder avskrivninger (0), føres på tjenestefunksjon og art 590.",
                expectedSeverity = Severity.INFO
            ),
            ForAllRowItem(
                "isOsloBydel = true, isBevilgningDriftRegnskap = true, funksjon matches, art matches, belop matches",
                kostraRecordInTest("030101", "0A", "1", "100 ", "590", "0"),
                expectedSeverity = Severity.INFO
            ),
            ForAllRowItem(
                "isOsloBydel = false, isBevilgningDriftRegnskap = false, funksjon matches, art matches, belop matches",
                kostraRecordInTest("420400", "0A", "0", "100 ", "590", "0"),
            ),
            ForAllRowItem(
                "isOsloBydel = false, isBevilgningDriftRegnskap = true, funksjon mismatch #1, art matches, belop matches",
                kostraRecordInTest("420400", "0A", "1", "099 ", "590", "0"),
            ),
            ForAllRowItem(
                "isOsloBydel = false, isBevilgningDriftRegnskap = true, funksjon mismatch #2, art matches, belop matches",
                kostraRecordInTest("420400", "0A", "1", "800 ", "590", "0"),
            ),
            ForAllRowItem(
                "isOsloBydel = false, isBevilgningDriftRegnskap = true, funksjon matches, art mismatch, belop matches",
                kostraRecordInTest("420400", "0A", "1", "100 ", "591", "0"),
            ),
            ForAllRowItem(
                "isOsloBydel = false, isBevilgningDriftRegnskap = true, funksjon matches, art matches, belop mismatch",
                kostraRecordInTest("420400", "0A", "1", "100 ", "590", "1"),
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
            belop: String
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
