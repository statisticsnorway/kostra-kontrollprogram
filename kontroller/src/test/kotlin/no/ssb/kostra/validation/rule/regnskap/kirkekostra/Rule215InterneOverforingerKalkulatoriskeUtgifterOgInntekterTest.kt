package no.ssb.kostra.validation.rule.regnskap.kirkekostra

import io.kotest.core.spec.style.BehaviorSpec
import no.ssb.kostra.area.regnskap.RegnskapConstants.FIELD_ART
import no.ssb.kostra.area.regnskap.RegnskapConstants.FIELD_BELOP
import no.ssb.kostra.area.regnskap.RegnskapConstants.FIELD_FUNKSJON
import no.ssb.kostra.area.regnskap.RegnskapConstants.FIELD_SKJEMA
import no.ssb.kostra.validation.report.Severity
import no.ssb.kostra.validation.rule.ForAllRowItem
import no.ssb.kostra.validation.rule.KostraTestFactory.validationRuleNoContextTest
import no.ssb.kostra.validation.rule.regnskap.RegnskapTestUtils

class Rule215InterneOverforingerKalkulatoriskeUtgifterOgInntekterTest :
    BehaviorSpec({
        include(
            validationRuleNoContextTest(
                sut = Rule215InterneOverforingerKalkulatoriskeUtgifterOgInntekter(),
                expectedSeverity = Severity.ERROR,
                ForAllRowItem(
                    "feil regnskap, ikke BevilgningRegnskap",
                    listOf(
                        kostraRecordInTest("0X", "41", "100", 0),
                        kostraRecordInTest("0X", "45", "780", -1000)
                    )
                ),
                ForAllRowItem(
                    "riktig regnskap, men feil funksjon, under",
                    listOf(
                        kostraRecordInTest("0F", "40", "100", 0),
                        kostraRecordInTest("0F", "40", "780", -1000)
                    )
                ),
                ForAllRowItem(
                    "riktig regnskap, men feil funksjon, over",
                    listOf(
                        kostraRecordInTest("0F", "46", "100", 0),
                        kostraRecordInTest("0F", "46", "780", -1000)
                    )
                ),
                ForAllRowItem(
                    "riktig funksjon, men feil art",
                    listOf(
                        kostraRecordInTest("0F", "41", "100", 0),
                        kostraRecordInTest("0F", "45", "710", -1000)
                    )
                ),
                ForAllRowItem(
                    "riktig funksjon, men feil art",
                    listOf(
                        kostraRecordInTest("0F", "41", "100", 0),
                        kostraRecordInTest("0F", "45", "710", -1000)
                    )
                ),
                ForAllRowItem(
                    "riktig regnskap, funksjon og art, men sum er utenfor interval på -30",
                    listOf(
                        kostraRecordInTest("0F", "41", "390", 0),
                        kostraRecordInTest("0F", "45", "790", -1000)
                    ),
                    expectedErrorMessage = "Korrigér i fila slik at differansen (1000) mellom " +
                            "kalkulatoriske utgifter (0) og inntekter " +
                            "(-1000) ved kommunal tjenesteytelse stemmer overens " +
                            "(margin på +/- 30')"
                ),
                ForAllRowItem(
                    "riktig regnskap, funksjon og art, men sum er utenfor interval på +30",
                    listOf(
                        kostraRecordInTest("0F", "41", "390", 1000),
                        kostraRecordInTest("0F", "45", "790", 0)
                    ),
                    expectedErrorMessage = "Korrigér i fila slik at differansen (1000) mellom " +
                            "kalkulatoriske utgifter (0) og inntekter " +
                            "(-1000) ved kommunal tjenesteytelse stemmer overens " +
                            "(margin på +/- 30')"
                ),
                ForAllRowItem(
                    "alt riktig, differanse = 0",
                    listOf(
                        kostraRecordInTest("0F", "41", "390", 1000),
                        kostraRecordInTest("0F", "45", "790", -1000)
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
            belop: Int,
        ) = RegnskapTestUtils.regnskapRecordInTest(
            mapOf(
                FIELD_SKJEMA to skjema,
                FIELD_FUNKSJON to funksjon,
                FIELD_ART to art,
                FIELD_BELOP to belop.toString()
            )
        )
    }
}
