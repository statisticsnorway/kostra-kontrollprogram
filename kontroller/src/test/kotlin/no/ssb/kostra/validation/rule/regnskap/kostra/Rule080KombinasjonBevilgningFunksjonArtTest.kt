package no.ssb.kostra.validation.rule.regnskap.kostra

import io.kotest.core.spec.style.BehaviorSpec
import no.ssb.kostra.area.regnskap.RegnskapConstants.FIELD_ART
import no.ssb.kostra.area.regnskap.RegnskapConstants.FIELD_BELOP
import no.ssb.kostra.area.regnskap.RegnskapConstants.FIELD_FUNKSJON
import no.ssb.kostra.area.regnskap.RegnskapConstants.FIELD_SKJEMA
import no.ssb.kostra.area.regnskap.RegnskapFieldDefinitions.fieldDefinitions
import no.ssb.kostra.program.extension.toKostraRecord
import no.ssb.kostra.validation.report.Severity
import no.ssb.kostra.validation.rule.ForAllRowItem
import no.ssb.kostra.validation.rule.KostraTestFactory.validationRuleNoContextTest

class Rule080KombinasjonBevilgningFunksjonArtTest : BehaviorSpec({
    include(
        validationRuleNoContextTest(
            sut = Rule080KombinasjonBevilgningFunksjonArt(),
            expectedSeverity = Severity.ERROR,
            ForAllRowItem(
                "matches isBevilgningRegnskap, art, funksjon, belop",
                kostraRecordInTest("0A", "100 ", "800", "1"),
                expectedErrorMessage = "Art 800 er kun tillat brukt i kombinasjon med funksjon 840."
            ),
            ForAllRowItem(
                "does not match isBevilgningRegnskap",
                kostraRecordInTest("0X", "100 ", "800", "1"),
            ),
            ForAllRowItem(
                "does not match art",
                kostraRecordInTest("0A", "100 ", "801", "1"),
            ),
            ForAllRowItem(
                "does not match funksjon",
                kostraRecordInTest("0A", "840 ", "800", "1"),
            ),
            ForAllRowItem(
                "does not match belop",
                kostraRecordInTest("0A", "100 ", "800", "0"),
            )
        ),

        )
}) {
    companion object {
        private fun kostraRecordInTest(
            skjema: String,
            funksjon: String,
            art: String,
            belop: String,
        ) = listOf(
            mapOf(
                FIELD_SKJEMA to skjema,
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
