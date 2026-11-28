package no.ssb.kostra.validation.rule.sosial.extensions

import io.kotest.core.spec.style.BehaviorSpec
import io.kotest.matchers.nulls.shouldNotBeNull
import io.kotest.matchers.shouldBe
import no.ssb.kostra.area.sosial.sosialhjelp.SosialhjelpColumnNames
import no.ssb.kostra.area.sosial.sosialhjelp.SosialhjelpFieldDefinitions.fieldDefinitions
import no.ssb.kostra.program.extension.byColumnName
import no.ssb.kostra.testutil.RandomUtils
import no.ssb.kostra.validation.rule.RuleTestData
import no.ssb.kostra.validation.rule.sosial.sosialhjelp.SosialhjelpTestUtils

class KostraRecordSosialExtensionsTest : BehaviorSpec({
    data class VarighetCase(
        val description: String,
        val setStmndRangeValues: Boolean,
        val expectedResult: Boolean
    )

    data class AgeInYearsCase(
        val description: String,
        val fnr: String,
        val expectedResult: Int
    )

    data class FnrCase(
        val description: String,
        val fnr: String,
        val expectedResult: Boolean
    )

    data class StatsEntriesCase(
        val description: String,
        val stmndRange: IntRange,
        val setStmndRangeValues: Boolean,
        val expectedResult: String
    )

    Given("KostraRecordSosialExtensions#hasVarighet") {
        listOf(
            VarighetCase("Has varighet", true, true),
            VarighetCase("Has not varighet", false, false),
        ).forEach { (description, setStmndRangeValues, expectedResult) ->
            When(description) {
                val sut =
                    kostraRecordInTest(setStmndRangeValues = setStmndRangeValues)

                Then("result should be as expected") {
                    sut.first().hasVarighet() shouldBe expectedResult
                }
            }
        }
    }

    Given("KostraRecordSosialExtensions#hasNotVarighet") {
        listOf(
            VarighetCase("Has varighet", true, false),
            VarighetCase("Has not varighet", false, true),
        ).forEach { (description, setStmndRangeValues, expectedResult) ->
            When(description) {
                val sut =
                    kostraRecordInTest(setStmndRangeValues = setStmndRangeValues)

                Then("result should be as expected") {
                    sut.first().hasNotVarighet() shouldBe expectedResult
                }
            }
        }
    }

    Given("KostraRecordSosialExtensions#ageInYears") {
        listOf(
            AgeInYearsCase(
                "Has FNR where age is 30",
                RandomUtils.generateRandomSsn(
                    30,
                    RuleTestData.argumentsInTest.aargang.toInt()
                ),
                30
            ),
            AgeInYearsCase(
                "Has invalid FNR, returned age is set to -1",
                "DDMMYYAAGKK",
                -1
            ),
        ).forEach { (description, fnr, expectedResult) ->
            When(description) {
                val sut = kostraRecordInTest(fnr = fnr)

                Then("result should be as expected") {
                    sut.first()
                        .ageInYears(RuleTestData.argumentsInTest) shouldBe expectedResult
                }
            }
        }
    }

    Given("KostraRecordSosialExtensions#hasFnr") {
        listOf(
            FnrCase(
                "Has FNR where age is 30",
                RandomUtils.generateRandomSsn(
                    30,
                    RuleTestData.argumentsInTest.aargang.toInt()
                ),
                true
            ),
            FnrCase(
                "Has invalid FNR, invalid character string",
                "DDMMYYAAGKK",
                false
            ),
            FnrCase(
                "Has invalid FNR, datepart = OK, controlpart = invalid",
                "01012312345",
                false
            ),
        ).forEach { (description, fnr, expectedResult) ->
            When(description) {
                val sut = kostraRecordInTest(fnr = fnr)

                Then("result should be as expected") {
                    sut.first()
                        .hasFnr(RuleTestData.argumentsInTest.aargang.toInt()) shouldBe expectedResult
                }
            }
        }
    }

    Given("KostraRecordSosialExtensions#varighetAsStatsEntries") {
        listOf(
            StatsEntriesCase("Has varighet, 1 month", 1..1, true, "1 måned"),
            StatsEntriesCase(
                "Has varighet, 2 months",
                1..2,
                true,
                "2 - 3 måneder"
            ),
            StatsEntriesCase(
                "Has varighet, 4 months",
                1..4,
                true,
                "4 - 6 måneder"
            ),
            StatsEntriesCase(
                "Has varighet, 7 months",
                1..7,
                true,
                "7 - 9 måneder"
            ),
            StatsEntriesCase(
                "Has varighet, 10 months",
                1..10,
                true,
                "10 - 11 måneder"
            ),
            StatsEntriesCase(
                "Has varighet, 12 months",
                1..12,
                true,
                "12 måneder"
            ),
            StatsEntriesCase("Has no varighet", 1..12, false, "Uoppgitt"),

            ).forEach { (description, stmndRange, setStmndRangeValues, expectedResult) ->
            When(description) {
                val sut = kostraRecordInTest(
                    stmndRange = stmndRange,
                    setStmndRangeValues = setStmndRangeValues
                )
                val result = sut.varighetAsStatsEntries()

                Then("result should be as expected") {
                    result.shouldNotBeNull()
                    result.first().id shouldBe expectedResult
                }
            }
        }
    }
}) {
    companion object {
        fun kostraRecordInTest(
            fnr: String = RandomUtils.generateRandomSsn(
                30,
                RuleTestData.argumentsInTest.aargang.toInt()
            ),
            stmndRange: IntRange = 1..1,
            setStmndRangeValues: Boolean = false
        ) = SosialhjelpTestUtils.sosialKostraRecordInTest(
            mapOf(
                SosialhjelpColumnNames.PERSON_FODSELSNR_COL_NAME to fnr
            ).plus(
                stmndRange.map {
                    with(fieldDefinitions.byColumnName("STMND_$it")) {
                        "STMND_$it" to if (setStmndRangeValues) codeList.first().code else " ".repeat(
                            size
                        )
                    }
                }
            )
        )
    }
}