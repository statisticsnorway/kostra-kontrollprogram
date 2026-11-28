package no.ssb.kostra.validation.rule.regnskap

import io.kotest.core.spec.style.BehaviorSpec
import io.kotest.matchers.nulls.shouldBeNull
import io.kotest.matchers.nulls.shouldNotBeNull
import no.ssb.kostra.area.regnskap.RegnskapConstants.FIELD_ART
import no.ssb.kostra.area.regnskap.RegnskapConstants.FIELD_BELOP
import no.ssb.kostra.area.regnskap.RegnskapConstants.FIELD_FUNKSJON
import no.ssb.kostra.area.regnskap.RegnskapConstants.FIELD_SKJEMA
import no.ssb.kostra.area.regnskap.RegnskapFieldDefinitions.fieldDefinitions
import no.ssb.kostra.program.FieldDefinition
import no.ssb.kostra.program.KostraRecord
import no.ssb.kostra.program.extension.toKostraRecord
import no.ssb.kostra.validation.report.Severity
import no.ssb.kostra.validation.rule.ForAllRowItem
import no.ssb.kostra.validation.rule.KostraTestFactory.validationRuleNoContextTest
import no.ssb.kostra.validation.rule.RuleTestData.argumentsInTest
import no.ssb.kostra.validation.rule.regnskap.kostra.Rule080KombinasjonBevilgningFunksjonArt
import no.ssb.kostra.validation.rule.regnskap.kostra.Rule080KombinasjonBevilgningFunksjonArtTest

class Rule014BelopTest : BehaviorSpec({
    include(
        validationRuleNoContextTest(
            sut = Rule014Belop(),
            expectedSeverity = Severity.ERROR,
            ForAllRowItem(
                "'  1'",
                kostraRecordInTest("  1"),
            ),
            ForAllRowItem(
                "' -1'",
                kostraRecordInTest(" -1"),
            ),
            ForAllRowItem(
                "'999'",
                kostraRecordInTest("999"),
            ),
            ForAllRowItem(
                "'   '",
                kostraRecordInTest("   "),
                expectedErrorMessage = "Fant ugyldig beløp '   '. Korrigér beløp"
            ),
            ForAllRowItem(
                "'XXX'",
                kostraRecordInTest("XXX"),
                expectedErrorMessage = "Fant ugyldig beløp 'XXX'. Korrigér beløp"
            ),
            ForAllRowItem(
                "'-1 '",
                kostraRecordInTest("-1 "),
                expectedErrorMessage = "Fant ugyldig beløp '-1 '. Korrigér beløp"
            ),
            ForAllRowItem(
                "'1  '",
                kostraRecordInTest("1  "),
                expectedErrorMessage = "Fant ugyldig beløp '1  '. Korrigér beløp"
            ),
            ForAllRowItem(
                "'\\t-1'",
                kostraRecordInTest("\t-1"),
                expectedErrorMessage = "Fant ugyldig beløp '\t-1'. Korrigér beløp"
            ),
            ForAllRowItem(
                "'\\t\\t\\t'",
                kostraRecordInTest("\t\t\t"),
                expectedErrorMessage = "Fant ugyldig beløp '\t\t\t'. Korrigér beløp"
            ),
        )
    )
}) {
    companion object {
        private fun kostraRecordInTest(
            belop: String,
        ) = listOf(
            mapOf(
                FIELD_BELOP to belop,
            ).toKostraRecord(
                lineNumber = 1,
                fieldDefinitions = fieldDefinitions
            )
        )
    }
}
