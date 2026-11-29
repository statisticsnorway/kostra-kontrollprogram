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

class Rule165AvskrivningerMotpostAvskrivningerAndreFunksjonerTest :
    BehaviorSpec({
        include(
            validationRuleNoContextTest(
                sut = Rule165AvskrivningerMotpostAvskrivningerAndreFunksjoner(),
                expectedSeverity = Severity.ERROR,
                ForAllRowItem(
                    "matches it.isNotOsloBydel(), isBevilgningDriftRegnskap, funksjon, art, belop",
                    listOf(
                        kostraRecordInTest(
                            "420400",
                            "0A",
                            "1",
                            "100 ",
                            "990",
                            "1"
                        )
                    ),
                    expectedErrorMessage = "Korrigér i fila slik at motpost avskrivninger (1) kun er ført på funksjon 860, art 990 og ikke på funksjonene ([100])"
                ),
                ForAllRowItem(
                    "does not match it.isNotOsloBydel()",
                    listOf(
                        kostraRecordInTest(
                            "030101",
                            "0A",
                            "1",
                            "100 ",
                            "990",
                            "1"
                        )
                    ),
                ),
                ForAllRowItem(
                    "does not match isBevilgningDriftRegnskap",
                    listOf(
                        kostraRecordInTest(
                            "420400",
                            "0A",
                            "0",
                            "100 ",
                            "990",
                            "1"
                        )
                    ),
                ),
                ForAllRowItem(
                    "does not match funksjon",
                    listOf(
                        kostraRecordInTest(
                            "420400",
                            "0A",
                            "1",
                            "860 ",
                            "990",
                            "1"
                        )
                    ),
                ),
                ForAllRowItem(
                    "does not match art",
                    listOf(
                        kostraRecordInTest(
                            "420400",
                            "0A",
                            "1",
                            "100 ",
                            "991",
                            "1"
                        )
                    ),
                ),
                ForAllRowItem(
                    "does not match belop",
                    listOf(
                        kostraRecordInTest(
                            "420400",
                            "0A",
                            "1",
                            "100 ",
                            "990",
                            "0"
                        )
                    ),
                ),
                ForAllRowItem(
                    "sum belop = 0",
                    listOf(
                        kostraRecordInTest(
                            "420400",
                            "0A",
                            "1",
                            "100 ",
                            "990",
                            "-1"
                        ),
                        kostraRecordInTest(
                            "420400",
                            "0A",
                            "1",
                            "100 ",
                            "990",
                            "1"
                        ),
                    ),
                ),
                ForAllRowItem(
                    "sum belop = -1",
                    listOf(
                        kostraRecordInTest(
                            "420400",
                            "0A",
                            "1",
                            "100 ",
                            "990",
                            "-2"
                        ),
                        kostraRecordInTest(
                            "420400",
                            "0A",
                            "1",
                            "100 ",
                            "990",
                            "1"
                        ),
                    ),
                    expectedErrorMessage = "Korrigér i fila slik at motpost avskrivninger (-1) kun er ført på funksjon 860, art 990 og ikke på funksjonene ([100])",
                ),
                ForAllRowItem(
                    "sum belop = 1",
                    listOf(
                        kostraRecordInTest(
                            "420400",
                            "0A",
                            "1",
                            "100 ",
                            "990",
                            "-1"
                        ),
                        kostraRecordInTest(
                            "420400",
                            "0A",
                            "1",
                            "100 ",
                            "990",
                            "2"
                        ),
                    ),
                    expectedErrorMessage = "Korrigér i fila slik at motpost avskrivninger (1) kun er ført på funksjon 860, art 990 og ikke på funksjonene ([100])",
                ),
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
            )
    }
}
