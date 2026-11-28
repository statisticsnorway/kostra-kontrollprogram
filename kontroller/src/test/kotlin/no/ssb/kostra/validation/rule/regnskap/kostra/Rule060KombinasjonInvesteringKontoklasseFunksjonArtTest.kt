package no.ssb.kostra.validation.rule.regnskap.kostra

import io.kotest.core.spec.style.BehaviorSpec
import no.ssb.kostra.area.regnskap.RegnskapConstants.FIELD_ART
import no.ssb.kostra.area.regnskap.RegnskapConstants.FIELD_BELOP
import no.ssb.kostra.area.regnskap.RegnskapConstants.FIELD_FUNKSJON
import no.ssb.kostra.area.regnskap.RegnskapConstants.FIELD_KONTOKLASSE
import no.ssb.kostra.area.regnskap.RegnskapConstants.FIELD_SKJEMA
import no.ssb.kostra.area.regnskap.RegnskapFieldDefinitions.fieldDefinitions
import no.ssb.kostra.program.extension.toKostraRecord
import no.ssb.kostra.validation.report.Severity
import no.ssb.kostra.validation.rule.ForAllRowItem
import no.ssb.kostra.validation.rule.KostraTestFactory.validationRuleNoContextTest

class Rule060KombinasjonInvesteringKontoklasseFunksjonArtTest : BehaviorSpec({
    include(
        validationRuleNoContextTest(
            sut = Rule060KombinasjonInvesteringKontoklasseFunksjonArt(),
            expectedSeverity = Severity.ERROR,
            ForAllRowItem(
                "isBevilgningInvesteringRegnskap = true, art, funksjon, belop matches",
                kostraRecordInTest("0A", "0", "100 ", "729", "1"),
                expectedErrorMessage = "Korrigér til riktig kombinasjon av kontoklasse, funksjon og art. " +
                        "Art 729 er kun gyldig i kombinasjon med funksjon 841 i investeringsregnskapet."
            ),
            ForAllRowItem(
                "isBevilgningInvesteringRegnskap = false",
                kostraRecordInTest("0A", "1", "100 ", "729", "1"),
            ),
            ForAllRowItem(
                "art mismatch",
                kostraRecordInTest("0A", "0", "100 ", "728", "1"),
            ),
            ForAllRowItem(
                "funksjon mismatch",
                kostraRecordInTest("0A", "0", "841 ", "729", "1"),
            ),
            ForAllRowItem(
                "belop mismatch",
                kostraRecordInTest("0A", "0", "100 ", "729", "0"),
            )
        )
    )
}) {
    companion object {
        private fun kostraRecordInTest(
            skjema: String,
            kontoklasse: String,
            funksjon: String,
            art: String,
            belop: String,
        ) = listOf(
            mapOf(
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