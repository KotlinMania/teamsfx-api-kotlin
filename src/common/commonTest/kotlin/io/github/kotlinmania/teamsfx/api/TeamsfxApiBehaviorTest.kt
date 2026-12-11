package io.github.kotlinmania.teamsfx.api

import io.github.kotlinmania.teamsfx.api.error.SystemError as RawSystemError
import io.github.kotlinmania.teamsfx.api.error.UserError as RawUserError
import io.github.kotlinmania.tsruntime.Value
import io.github.kotlinmania.tsruntime.err as rawErr
import io.github.kotlinmania.tsruntime.getValue
import io.github.kotlinmania.tsruntime.ok as rawOk
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertIs
import kotlin.test.assertTrue

class TeamsfxApiBehaviorTest {
    @Test
    fun userErrorAndSystemErrorPreserveSourceNameMessageAndLinks() {
        val rawUser =
            RawUserError.new(
                listOf(
                    Value.Str("AgentiaInstaller"),
                    Value.Str("TokenRefused"),
                    Value.Str("The sign-in was refused a token"),
                    Value.Str("Sign-in refused"),
                ),
            )
        assertEquals("AgentiaInstaller", getValue(rawUser, Value.Str("source")).toJsString())
        assertEquals("TokenRefused", getValue(rawUser, Value.Str("name")).toJsString())
        assertEquals("The sign-in was refused a token", getValue(rawUser, Value.Str("message")).toJsString())
        assertEquals("Sign-in refused", getValue(rawUser, Value.Str("displayMessage")).toJsString())

        val typedUser = UserError.create("AgentiaInstaller", "TokenRefused", "Refused", helpLink = "https://aka.ms/help")
        assertEquals("AgentiaInstaller", typedUser.source)
        assertEquals("TokenRefused", typedUser.name)
        assertEquals("Refused", typedUser.message)
        assertEquals("https://aka.ms/help", typedUser.helpLink)

        val rawSys =
            RawSystemError.new(
                listOf(
                    Value.Str("Core"),
                    Value.Str("InternalFailure"),
                    Value.Str("Unexpected error"),
                ),
            )
        assertEquals("Core", getValue(rawSys, Value.Str("source")).toJsString())
        assertEquals("Unexpected error", getValue(rawSys, Value.Str("message")).toJsString())

        val typedSys = SystemError.create("Core", "InternalFailure", "Unexpected error", issueLink = "https://github.com/issue")
        assertEquals("https://github.com/issue", typedSys.issueLink)
    }

    @Test
    fun fxResultOkErrAndRawRoundTrip() {
        val okRes: FxResult<String, FxError> = ok("token-123")
        assertTrue(okRes.isOk())
        assertFalse(okRes.isErr())
        assertEquals("token-123", assertIs<FxResult.Ok<String>>(okRes).value)

        val errRes: FxResult<String, FxError> = err(UserError.create("Src", "BadInput", "Invalid field"))
        assertFalse(errRes.isOk())
        assertTrue(errRes.isErr())
        assertEquals("BadInput", assertIs<FxResult.Err<FxError>>(errRes).error.name)

        val fromRawOk = fxResultFromRaw(rawOk(Value.Str("hello"))) { it.toJsString() }
        assertEquals("hello", assertIs<FxResult.Ok<String>>(fromRawOk).value)

        val fromRawErr =
            fxResultFromRaw(rawErr(UserError.create("Installer", "Denied", "No access").toRawValue())) { it.toJsString() }
        val mappedErr = assertIs<FxResult.Err<FxError>>(fromRawErr).error
        assertEquals("Installer", mappedErr.source)
        assertEquals("No access", mappedErr.message)
    }
}
