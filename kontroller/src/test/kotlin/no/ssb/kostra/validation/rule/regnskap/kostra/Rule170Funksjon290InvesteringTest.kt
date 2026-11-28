package no.ssb.kostra.validation.rule.regnskap.kostra

import io.kotest.core.spec.style.BehaviorSpec
import no.ssb.kostra.area.regnskap.RegnskapConstants.FIELD_ART
import no.ssb.kostra.area.regnskap.RegnskapConstants.FIELD_BELOP
import no.ssb.kostra.area.regnskap.RegnskapConstants.FIELD_FUNKSJON
import no.ssb.kostra.area.regnskap.RegnskapConstants.FIELD_KONTOKLASSE
import no.ssb.kostra.area.regnskap.RegnskapConstants.FIELD_REGION
import no.ssb.kostra.area.regnskap.RegnskapConstants.FIELD_SKJEMA
import no.ssb.kostra.area.regnskap.RegnskapFieldDefinitions.fieldDefinitions
import no.ssb.kostra.program.extension.asList
import no.ssb.kostra.program.extension.toKostraRecord
import no.ssb.kostra.validation.report.Severity
import no.ssb.kostra.validation.rule.ForAllRowItem
import no.ssb.kostra.validation.rule.KostraTestFactory.validationRuleNoContextTest

class Rule170Funksjon290InvesteringTest : BehaviorSpec({
    include(
        validationRuleNoContextTest(
            sut = Rule170Funksjon290Investering(),
            expectedSeverity = Severity.ERROR,

            ForAllRowItem(
                "matches !it.isOsloBydel, isKommuneRegnskap, isBevilgningInvesteringRegnskap, funksjon, funksjon290Investering",
                kostraRecordInTest("420400", "0A", "0", "290 ", "010", "31"),
                expectedErrorMessage = "Korrigér i fila slik at differanse (31) på funksjon 290 interkommunale samarbeid går i 0 i investeringsregnskapet . (margin på +/- 30')"
            ),
            ForAllRowItem(
                "matches !it.isOsloBydel, isKommuneRegnskap, isBevilgningInvesteringRegnskap, funksjon, negative funksjon290Investering",
                kostraRecordInTest("420400", "0A", "0", "290 ", "010", "-31"),
                expectedErrorMessage = "Korrigér i fila slik at differanse (-31) på funksjon 290 interkommunale samarbeid går i 0 i investeringsregnskapet . (margin på +/- 30')"
            ),
            ForAllRowItem(
                "does not match !it.isOsloBydel",
                kostraRecordInTest("030101", "0A", "0", "290 ", "010", "31"),
            ),
            ForAllRowItem(
                "does not match isKommuneRegnskap",
                kostraRecordInTest("420400", "0X", "0", "290 ", "010", "31"),
            ),
            ForAllRowItem(
                "does not match isBevilgningInvesteringRegnskap",
                kostraRecordInTest("420400", "0A", "1", "290 ", "010", "31"),
            ),
            ForAllRowItem(
                "does not match funksjon",
                kostraRecordInTest("420400", "0A", "0", "291 ", "010", "31"),
            ),
            ForAllRowItem(
                "does not match funksjon290Investering +30",
                kostraRecordInTest("420400", "0A", "0", "290 ", "010", "30"),
            ),
            ForAllRowItem(
                "does not match funksjon290Investering -30",
                kostraRecordInTest("420400", "0A", "0", "290 ", "010", "-30"),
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
        ) =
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
            ).asList()
    }
}