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
import no.ssb.kostra.validation.rule.KostraTestFactory.validationRuleNoArgsTest
import no.ssb.kostra.validation.rule.regnskap.kostra.Rule075KombinasjonBevilgningFunksjonArt.Companion.REQUIRED_FUNCTION
import no.ssb.kostra.validation.rule.regnskap.kostra.Rule075KombinasjonBevilgningFunksjonArt.Companion.qualifyingArtCodes

class Rule075KombinasjonBevilgningFunksjonArtTest :
    BehaviorSpec({
        include(
            validationRuleNoArgsTest(
                sut = Rule075KombinasjonBevilgningFunksjonArt(),
                expectedSeverity = Severity.ERROR,
                ForAllRowItem(
                    "bevilgningregnskap = true, art, funksjon, belop matcher, art = ${qualifyingArtCodes.first()}",
                    kostraRecordInTest(
                        "0A",
                        "100 ",
                        qualifyingArtCodes.first(),
                        "100"
                    ),
                    expectedErrorMessage = "Artene 870, 871, 872, 873, 876, 878, 879 er kun tillat brukt i kombinasjon med funksjon 800.",
                ),
                ForAllRowItem(
                    "bevilgningregnskap = false",
                    kostraRecordInTest(
                        "0X",
                        "100 ",
                        qualifyingArtCodes.first(),
                        "100"
                    ),
                ),
                ForAllRowItem(
                    "bevilgningregnskap = true, art mismatch",
                    kostraRecordInTest(
                        "0A",
                        "100 ",
                        "877",
                        "100"
                    )
                ),
                ForAllRowItem(
                    "bevilgningregnskap = true, art match, funksjon mismatch",
                    kostraRecordInTest(
                        "0A",
                        REQUIRED_FUNCTION,
                        "870",
                        "1"
                    )
                ),
            )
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
