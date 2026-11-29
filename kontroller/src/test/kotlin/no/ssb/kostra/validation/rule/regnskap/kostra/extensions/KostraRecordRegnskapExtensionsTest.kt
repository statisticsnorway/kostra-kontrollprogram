package no.ssb.kostra.validation.rule.regnskap.kostra.extensions

import io.kotest.core.spec.style.BehaviorSpec
import io.kotest.matchers.equals.shouldBeEqual
import io.kotest.matchers.shouldBe
import no.ssb.kostra.area.regnskap.RegnskapConstants.FIELD_ART
import no.ssb.kostra.area.regnskap.RegnskapConstants.FIELD_FUNKSJON_KAPITTEL
import no.ssb.kostra.area.regnskap.RegnskapConstants.FIELD_KONTOKLASSE
import no.ssb.kostra.area.regnskap.RegnskapConstants.FIELD_REGION
import no.ssb.kostra.area.regnskap.RegnskapConstants.FIELD_SKJEMA
import no.ssb.kostra.area.regnskap.RegnskapFieldDefinitions.fieldDefinitions
import no.ssb.kostra.program.extension.toKostraRecord


class KostraRecordRegnskapExtensionsTest : BehaviorSpec({
    data class OneArgCase(val arg1: String, val expectedResult: Boolean)
    data class TwoArgsCase(val arg1: String, val arg2: String, val expectedResult: Boolean)


    Given("isBevilgningRegnskap()") {
        listOf(
            OneArgCase("0A", true),
            OneArgCase("0C", true),
            OneArgCase("0I", true),
            OneArgCase("0K", true),
            OneArgCase("0M", true),
            OneArgCase("0P", true),
            OneArgCase("0F", true),
            OneArgCase("0X", false),
            OneArgCase("0B", false),
            OneArgCase("0D", false),
            OneArgCase("0J", false),
            OneArgCase("0L", false),
            OneArgCase("0N", false),
            OneArgCase("0Q", false),
            OneArgCase("0G", false),
            OneArgCase("0Y", false)
        ).forEach { (skjema, expectedResult) ->
            val kostraRecord = mapOf(FIELD_SKJEMA to skjema).toKostraRecord(1, fieldDefinitions)

            Then("For $skjema expected result should be equal to $expectedResult") {
                kostraRecord.isBevilgningRegnskap().shouldBeEqual(expectedResult)
            }
        }
    }

    Given("isBevilgningDriftRegnskap()") {
        listOf(
            TwoArgsCase("0A", "0", false),
            TwoArgsCase("0A", "1", true),
            TwoArgsCase("0C", "0", false),
            TwoArgsCase("0C", "1", true),
            TwoArgsCase("0I", "3", true),
            TwoArgsCase("0I", "4", false),
            TwoArgsCase("0K", "3", true),
            TwoArgsCase("0K", "4", false),
            TwoArgsCase("0M", "3", true),
            TwoArgsCase("0M", "4", false),
            TwoArgsCase("0P", "3", true),
            TwoArgsCase("0P", "4", false),
            TwoArgsCase("0F", "3", true),
            TwoArgsCase("0F", "4", false),
            TwoArgsCase("0X", " ", false),
            TwoArgsCase("0B", "2", false),
            TwoArgsCase("0D", "2", false),
            TwoArgsCase("0J", "5", false),
            TwoArgsCase("0L", "5", false),
            TwoArgsCase("0N", "5", false),
            TwoArgsCase("0Q", "5", false),
            TwoArgsCase("0G", "5", false),
            TwoArgsCase("0Y", " ", false)
        ).forEach { (skjema, kontoklasse, expectedResult) ->
            val kostraRecord = mapOf(
                FIELD_SKJEMA to skjema,
                FIELD_KONTOKLASSE to kontoklasse
            ).toKostraRecord(1, fieldDefinitions)

            Then("For skjema $skjema, kontoklasse $kontoklasse expected result should be equal to $expectedResult") {
                kostraRecord.isBevilgningDriftRegnskap().shouldBeEqual(expectedResult)
            }
        }
    }

    Given("isBevilgningInvesteringRegnskap()") {
        listOf(
            TwoArgsCase("0A", "0", true),
            TwoArgsCase("0A", "1", false),
            TwoArgsCase("0C", "0", true),
            TwoArgsCase("0C", "1", false),
            TwoArgsCase("0I", "3", false),
            TwoArgsCase("0I", "4", true),
            TwoArgsCase("0K", "3", false),
            TwoArgsCase("0K", "4", true),
            TwoArgsCase("0M", "3", false),
            TwoArgsCase("0M", "4", true),
            TwoArgsCase("0P", "3", false),
            TwoArgsCase("0P", "4", true),
            TwoArgsCase("0F", "3", false),
            TwoArgsCase("0F", "4", true),
            TwoArgsCase("0X", " ", false),
            TwoArgsCase("0B", "2", false),
            TwoArgsCase("0D", "2", false),
            TwoArgsCase("0J", "5", false),
            TwoArgsCase("0L", "5", false),
            TwoArgsCase("0N", "5", false),
            TwoArgsCase("0Q", "5", false),
            TwoArgsCase("0G", "5", false),
            TwoArgsCase("0Y", " ", false)
        ).forEach { (skjema, kontoklasse, expectedResult) ->
            val kostraRecord = mapOf(
                FIELD_SKJEMA to skjema,
                FIELD_KONTOKLASSE to kontoklasse
            ).toKostraRecord(1, fieldDefinitions)

            Then("For skjema $skjema, kontoklasse $kontoklasse expected result should be equal to $expectedResult") {
                kostraRecord.isBevilgningInvesteringRegnskap().shouldBeEqual(expectedResult)
            }
        }
    }

    Given("isBalanseRegnskap()") {
        listOf(
            OneArgCase("0A", false),
            OneArgCase("0C", false),
            OneArgCase("0I", false),
            OneArgCase("0K", false),
            OneArgCase("0M", false),
            OneArgCase("0P", false),
            OneArgCase("0F", false),
            OneArgCase("0X", false),
            OneArgCase("0B", true),
            OneArgCase("0D", true),
            OneArgCase("0J", true),
            OneArgCase("0L", true),
            OneArgCase("0N", true),
            OneArgCase("0Q", true),
            OneArgCase("0G", true),
            OneArgCase("0Y", true)
        ).forEach { (skjema, expectedResult) ->
            val kostraRecord = mapOf(FIELD_SKJEMA to skjema).toKostraRecord(1, fieldDefinitions)

            Then("$skjema expected result should be equal to $expectedResult") {
                kostraRecord.isBalanseRegnskap().shouldBeEqual(expectedResult)
            }
        }
    }

    Given("isResultatRegnskap()") {
        listOf(
            OneArgCase("0A", false),
            OneArgCase("0C", false),
            OneArgCase("0I", false),
            OneArgCase("0K", false),
            OneArgCase("0M", false),
            OneArgCase("0P", false),
            OneArgCase("0F", false),
            OneArgCase("0X", true),
            OneArgCase("0B", false),
            OneArgCase("0D", false),
            OneArgCase("0J", false),
            OneArgCase("0L", false),
            OneArgCase("0N", false),
            OneArgCase("0Q", false),
            OneArgCase("0G", false),
            OneArgCase("0Y", false)
        ).forEach { (skjema, expectedResult) ->
            val kostraRecord = mapOf(FIELD_SKJEMA to skjema).toKostraRecord(1, fieldDefinitions)

            Then("$skjema expected result should be equal to $expectedResult") {
                kostraRecord.isResultatRegnskap().shouldBeEqual(expectedResult)
            }
        }
    }

    Given("isRegional()") {
        listOf(
            OneArgCase("0A", true),
            OneArgCase("0C", true),
            OneArgCase("0I", false),
            OneArgCase("0K", false),
            OneArgCase("0M", true),
            OneArgCase("0P", true),
            OneArgCase("0F", false),
            OneArgCase("0X", false),
            OneArgCase("0B", false),
            OneArgCase("0D", false),
            OneArgCase("0J", false),
            OneArgCase("0L", false),
            OneArgCase("0N", false),
            OneArgCase("0Q", false),
            OneArgCase("0G", false),
            OneArgCase("0Y", false)
        ).forEach { (skjema, expectedResult) ->
            val kostraRecord = mapOf(FIELD_SKJEMA to skjema).toKostraRecord(1, fieldDefinitions)

            Then("$skjema expected result should be equal to $expectedResult") {
                kostraRecord.isRegional().shouldBeEqual(expectedResult)
            }
        }
    }

    Given("isInntekt()") {
        listOf(
            OneArgCase("599", false),
            OneArgCase("1000", false), // not space for 4 chars in code, but needed for coverage
            OneArgCase("600", true),
            OneArgCase("999", true)
        ).forEach { (art, expectedResult) ->
            val kostraRecord = mapOf(FIELD_ART to art).toKostraRecord(1, fieldDefinitions)

            Then("$art, expected result should be equal to $expectedResult") {
                kostraRecord.isInntekt().shouldBe(expectedResult)
            }
        }
    }

    Given("isUtgift") {
        listOf(
            OneArgCase("009", false),
            OneArgCase("600", false),
            OneArgCase("010", true),
            OneArgCase("599", true)
        ).forEach { (art, expectedResult) ->
            val kostraRecord = mapOf(FIELD_ART to art).toKostraRecord(1, fieldDefinitions)

            Then("$art, expected result should be equal to $expectedResult") {
                kostraRecord.isUtgift().shouldBe(expectedResult)
            }
        }
    }

    Given("isAktiva") {
        listOf(
            OneArgCase("09  ", false),
            OneArgCase("10  ", true),
            OneArgCase("29  ", true),
            OneArgCase("30  ", false)
        ).forEach { (kapittel, expectedResult) ->
            val kostraRecord = mapOf(FIELD_FUNKSJON_KAPITTEL to kapittel).toKostraRecord(1, fieldDefinitions)

            Then("$kapittel, expected result should be equal to $expectedResult") {
                kostraRecord.isAktiva().shouldBe(expectedResult)
            }
        }
    }

    Given("isPassiva") {
        listOf(
            OneArgCase("30  ", false),
            OneArgCase("31  ", true),
            OneArgCase("5999", true),
            OneArgCase("6000", false)
        ).forEach { (kapittel, expectedResult) ->
            val kostraRecord = mapOf(FIELD_FUNKSJON_KAPITTEL to kapittel).toKostraRecord(1, fieldDefinitions)

            Then("$kapittel, expected result should be equal to $expectedResult") {
                kostraRecord.isPassiva().shouldBe(expectedResult)
            }
        }
    }

    Given("isOsloInternRegnskap") {
        listOf(
            TwoArgsCase("402200", "0A", false),
            TwoArgsCase("402200", "0M", false),
            TwoArgsCase("030100", "0A", true),
            TwoArgsCase("030100", "0M", true),
            TwoArgsCase("030100", "0X", false)
        ).forEach { (region, skjema, expectedResult) ->
            val kostraRecord = mapOf(
                FIELD_SKJEMA to skjema,
                FIELD_REGION to region
            ).toKostraRecord(1, fieldDefinitions)

            Then("$region $skjema, expected result should be equal to $expectedResult") {
                kostraRecord.isOsloInternRegnskap().shouldBe(expectedResult)
            }
        }
    }

    Given("isOslo()") {
        listOf(
            OneArgCase("030100", true),
            OneArgCase("030101", false),
            OneArgCase("420400", false),
            OneArgCase("030000", false),
        ).forEach { (region, expectedResult) ->
            val kostraRecord = mapOf(FIELD_REGION to region).toKostraRecord(1, fieldDefinitions)

            Then("$region expected result should be equal to $expectedResult") {
                kostraRecord.isOslo().shouldBeEqual(expectedResult)
            }
        }
    }

    Given("isOsloBydel()") {
        listOf(
            OneArgCase("030101", true),
            OneArgCase("030100", false),
            OneArgCase("030000", false),
            OneArgCase("420400", false),
        ).forEach { (region, expectedResult) ->
            val sut = mapOf(FIELD_REGION to region).toKostraRecord(1, fieldDefinitions)

            When("isOsloBydel $region, expect $expectedResult") {
                sut.isOsloBydel().shouldBe(expectedResult)
            }
        }
    }
})
