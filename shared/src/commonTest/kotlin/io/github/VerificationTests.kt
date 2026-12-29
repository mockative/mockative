package io.github

import io.mockative.MixedArgumentMatcherException
import io.mockative.coVerify
import io.mockative.eq
import io.mockative.mock
import io.mockative.of
import io.mockative.verify
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertFailsWith

class VerificationTests {
    private val list = mock(of<MutableList<String>>())

    @Test
    fun failedVerificationDoesNotAffectNextVerification() {
        assertFailsWith<MixedArgumentMatcherException> {
            verify { list.add(eq(0), "item") }
        }

        verify { list.add(0, "item") }.wasNotInvoked()
    }

    @Test
    fun failedCoVerificationDoesNotAffectNextVerification() = runTest {
        assertFailsWith<MixedArgumentMatcherException> {
            coVerify { list.add(eq(0), "item") }
        }

        coVerify { list.add(0, "item") }.wasNotInvoked()
    }
}
