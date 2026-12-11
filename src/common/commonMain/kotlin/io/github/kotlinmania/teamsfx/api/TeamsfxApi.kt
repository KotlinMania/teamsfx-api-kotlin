package io.github.kotlinmania.teamsfx.api

import io.github.kotlinmania.teamsfx.api.error.SystemError as RawSystemError
import io.github.kotlinmania.teamsfx.api.error.UserError as RawUserError
import io.github.kotlinmania.tsruntime.Value
import io.github.kotlinmania.tsruntime.getValue
import io.github.kotlinmania.tsruntime.isTrue
import io.github.kotlinmania.tsruntime.makeTsObject
import io.github.kotlinmania.tsruntime.setValue

/**
 * Strongly-typed result union matching `@microsoft/teamsfx-api` (`neverthrow.Result<T, E>`).
 * Uses `sealed class` for Swift Export compatibility.
 */
public sealed class FxResult<out T, out E> {
    public abstract fun isOk(): Boolean

    public abstract fun isErr(): Boolean

    public data class Ok<out T>(
        public val value: T,
    ) : FxResult<T, Nothing>() {
        override fun isOk(): Boolean = true

        override fun isErr(): Boolean = false
    }

    public data class Err<out E>(
        public val error: E,
    ) : FxResult<Nothing, E>() {
        override fun isOk(): Boolean = false

        override fun isErr(): Boolean = true
    }
}

public fun <T> ok(value: T): FxResult<T, Nothing> = FxResult.Ok(value)

public fun <E> err(error: E): FxResult<Nothing, E> = FxResult.Err(error)

/**
 * Strongly-typed base error matching `@microsoft/teamsfx-api`'s `FxError`.
 */
public open class FxError(
    public val source: String,
    public val name: String,
    override val message: String,
    public val displayMessage: String? = null,
    public val innerError: Throwable? = null,
    public val categories: List<String> = emptyList(),
    public val telemetryProperties: Map<String, String> = emptyMap(),
) : RuntimeException(message, innerError) {
    public open fun toRawValue(): Value {
        val m = Value.mapNew()
        setValue(m, Value.Str("source"), Value.Str(source))
        setValue(m, Value.Str("name"), Value.Str(name))
        setValue(m, Value.Str("message"), Value.Str(message))
        if (displayMessage != null) {
            setValue(m, Value.Str("displayMessage"), Value.Str(displayMessage))
        }
        return m
    }
}

/**
 * Strongly-typed user-recoverable error backed by the transpiled `UserError` engine.
 */
public class UserError private constructor(
    public val rawValue: Value,
    source: String,
    name: String,
    message: String,
    displayMessage: String?,
    public val helpLink: String?,
    innerError: Throwable?,
) : FxError(
        source = source,
        name = name,
        message = message,
        displayMessage = displayMessage,
        innerError = innerError,
    ) {
    override fun toRawValue(): Value = rawValue

    public companion object {
        public fun create(
            source: String,
            name: String,
            message: String,
            displayMessage: String? = null,
            helpLink: String? = null,
            innerError: Throwable? = null,
        ): UserError {
            val raw =
                RawUserError.new(
                    listOf(
                        Value.Str(source),
                        Value.Str(name),
                        Value.Str(message),
                        if (displayMessage != null) Value.Str(displayMessage) else Value.Null,
                    ),
                )
            if (helpLink != null) {
                setValue(raw, Value.Str("helpLink"), Value.Str(helpLink))
            }
            return fromRawValue(raw, innerError)
        }

        public fun fromRawValue(
            raw: Value,
            innerError: Throwable? = null,
        ): UserError {
            val source = getValue(raw, Value.Str("source")).let { if (it is Value.Null) "unknown" else it.toJsString() }
            val name = getValue(raw, Value.Str("name")).let { if (it is Value.Null) "UserError" else it.toJsString() }
            val message = getValue(raw, Value.Str("message")).let { if (it is Value.Null) "" else it.toJsString() }
            val displayMessage = getValue(raw, Value.Str("displayMessage")).let { if (it is Value.Null) null else it.toJsString() }
            val helpLink = getValue(raw, Value.Str("helpLink")).let { if (it is Value.Null) null else it.toJsString() }
            return UserError(
                rawValue = raw,
                source = source,
                name = name,
                message = message,
                displayMessage = displayMessage,
                helpLink = helpLink,
                innerError = innerError,
            )
        }
    }
}

/**
 * Strongly-typed system error backed by the transpiled `SystemError` engine.
 */
public class SystemError private constructor(
    public val rawValue: Value,
    source: String,
    name: String,
    message: String,
    displayMessage: String?,
    public val issueLink: String?,
    innerError: Throwable?,
) : FxError(
        source = source,
        name = name,
        message = message,
        displayMessage = displayMessage,
        innerError = innerError,
    ) {
    override fun toRawValue(): Value = rawValue

    public companion object {
        public fun create(
            source: String,
            name: String,
            message: String,
            displayMessage: String? = null,
            issueLink: String? = null,
            innerError: Throwable? = null,
        ): SystemError {
            val raw =
                RawSystemError.new(
                    listOf(
                        Value.Str(source),
                        Value.Str(name),
                        Value.Str(message),
                        if (displayMessage != null) Value.Str(displayMessage) else Value.Null,
                    ),
                )
            if (issueLink != null) {
                setValue(raw, Value.Str("issueLink"), Value.Str(issueLink))
            }
            return fromRawValue(raw, innerError)
        }

        public fun fromRawValue(
            raw: Value,
            innerError: Throwable? = null,
        ): SystemError {
            val source = getValue(raw, Value.Str("source")).let { if (it is Value.Null) "unknown" else it.toJsString() }
            val name = getValue(raw, Value.Str("name")).let { if (it is Value.Null) "SystemError" else it.toJsString() }
            val message = getValue(raw, Value.Str("message")).let { if (it is Value.Null) "" else it.toJsString() }
            val displayMessage = getValue(raw, Value.Str("displayMessage")).let { if (it is Value.Null) null else it.toJsString() }
            val issueLink = getValue(raw, Value.Str("issueLink")).let { if (it is Value.Null) null else it.toJsString() }
            return SystemError(
                rawValue = raw,
                source = source,
                name = name,
                message = message,
                displayMessage = displayMessage,
                issueLink = issueLink,
                innerError = innerError,
            )
        }
    }
}

/**
 * Strongly-typed logger contract matching `@microsoft/teamsfx-api`'s `LogProvider`.
 */
public interface LogProvider {
    public fun verbose(message: String) {}

    public fun debug(message: String) {}

    public fun info(message: String) {}

    public fun warning(message: String) {}

    public fun error(message: String) {}

    public fun toRawValue(): Value =
        makeTsObject(
            ref = this,
            invokeFn = { m, a ->
                val msg = getValue(a, Value.Int(0L)).toJsString()
                when (m.toJsString()) {
                    "verbose" -> {
                        verbose(msg)
                        Value.Bool(true)
                    }
                    "debug" -> {
                        debug(msg)
                        Value.Bool(true)
                    }
                    "info" -> {
                        info(msg)
                        Value.Bool(true)
                    }
                    "warning" -> {
                        warning(msg)
                        Value.Bool(true)
                    }
                    "error" -> {
                        error(msg)
                        Value.Bool(true)
                    }
                    "log" -> {
                        info(getValue(a, Value.Int(1L)).toJsString())
                        Value.Bool(true)
                    }
                    "getLogFilePath" -> Value.Str("")
                    else -> Value.Null
                }
            },
            getFn = { _ -> Value.Null },
            setFn = { _, _ -> },
        )
}

/**
 * Strongly-typed telemetry contract matching `@microsoft/teamsfx-api`'s `TelemetryReporter`.
 */
public interface TelemetryReporter {
    public fun sendTelemetryEvent(
        eventName: String,
        properties: Map<String, String> = emptyMap(),
    ) {}

    public fun sendTelemetryErrorEvent(
        eventName: String,
        properties: Map<String, String> = emptyMap(),
    ) {}

    public fun toRawValue(): Value =
        makeTsObject(
            ref = this,
            invokeFn = { m, a ->
                val name = getValue(a, Value.Int(0L)).toJsString()
                val propsVal = getValue(a, Value.Int(1L))
                val props =
                    if (propsVal is Value.Map) {
                        propsVal.entries.mapValues { it.value.toJsString() }
                    } else {
                        emptyMap()
                    }
                when (m.toJsString()) {
                    "sendTelemetryEvent" -> {
                        sendTelemetryEvent(name, props)
                        Value.Null
                    }
                    "sendTelemetryErrorEvent", "sendTelemetryException" -> {
                        sendTelemetryErrorEvent(name, props)
                        Value.Null
                    }
                    else -> Value.Null
                }
            },
            getFn = { _ -> Value.Null },
            setFn = { _, _ -> },
        )
}

/**
 * Helper to convert a transpiled `neverthrow` `Value` (`isOk()`/`isErr()`) into a typed [FxResult].
 */
public fun <T> fxResultFromRaw(
    raw: Value,
    valueMapper: (Value) -> T,
): FxResult<T, FxError> {
    val okFlag = isTrue(io.github.kotlinmania.tsruntime.invokeMethod(raw, "isOk", emptyList()))
    return if (okFlag) {
        FxResult.Ok(valueMapper(getValue(raw, Value.Str("value"))))
    } else {
        val errVal = getValue(raw, Value.Str("error"))
        val issueLink = getValue(errVal, Value.Str("issueLink"))
        val mapped =
            if (issueLink !is Value.Null) {
                SystemError.fromRawValue(errVal)
            } else {
                UserError.fromRawValue(errVal)
            }
        FxResult.Err(mapped)
    }
}
