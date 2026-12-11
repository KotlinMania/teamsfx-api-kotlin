// port-lint: source error.rs
package io.github.kotlinmania.teamsfx.api.error

import io.github.kotlinmania.rustlang.alloc.alloc.Global
import io.github.kotlinmania.rustlang.alloc.string.RustAllocString
import io.github.kotlinmania.rustlang.alloc.vec.Vec
import io.github.kotlinmania.rustlang.core.clone.clone
import io.github.kotlinmania.tsruntime.*
import io.github.kotlinmania.tsruntime.AbortController
import io.github.kotlinmania.tsruntime.AbortError
import io.github.kotlinmania.tsruntime.Buffer
import io.github.kotlinmania.tsruntime.Date
import io.github.kotlinmania.tsruntime.Error
import io.github.kotlinmania.tsruntime.Headers
import io.github.kotlinmania.tsruntime.JSON
import io.github.kotlinmania.tsruntime.Math
import io.github.kotlinmania.tsruntime.Number
import io.github.kotlinmania.tsruntime.Object
import io.github.kotlinmania.tsruntime.Promise
import io.github.kotlinmania.tsruntime.ServiceClient
import io.github.kotlinmania.tsruntime.URLSearchParams
import io.github.kotlinmania.tsruntime.Value
import io.github.kotlinmania.tsruntime.WeakMap
import io.github.kotlinmania.tsruntime.WeakSet
import io.github.kotlinmania.tsruntime.X509Certificate

// Copyright (c) Microsoft Corporation.
// Licensed under the MIT license.
public open class FxError internal constructor(
    public var innerError: Value,
    public var source: RustAllocString,
    public var timestamp: JsDate,
    public var userData: Value,
    categoriesCtorArg: Vec<RustAllocString, Global>?,
    public var telemetryProperties: MutableMap<RustAllocString, RustAllocString>?,
    public var recommendedOperation: RustAllocString?,
    public var skipProcessInTelemetry: Boolean?,
) {
    public var categories: Vec<RustAllocString, Global>? = categoriesCtorArg
        internal set

    public open fun clone(): FxError = FxError(innerError, source, timestamp, userData, categories, telemetryProperties, recommendedOperation, skipProcessInTelemetry)

    override fun toString(): String = "FxError(innerError=$innerError, source=$source, timestamp=$timestamp, userData=$userData, categories=$categories, telemetryProperties=$telemetryProperties, recommendedOperation=$recommendedOperation, skipProcessInTelemetry=$skipProcessInTelemetry)"

    public companion object {
        public operator fun invoke(
            innerError: Value,
            source: RustAllocString,
            timestamp: JsDate,
            userData: Value,
            categories: Vec<RustAllocString, Global>?,
            telemetryProperties: MutableMap<RustAllocString, RustAllocString>?,
            recommendedOperation: RustAllocString?,
            skipProcessInTelemetry: Boolean?,
        ): FxError = FxError(
            innerError = innerError,
            source = source,
            timestamp = timestamp,
            userData = userData,
            categoriesCtorArg = categories,
            telemetryProperties = telemetryProperties,
            recommendedOperation = recommendedOperation,
            skipProcessInTelemetry = skipProcessInTelemetry,
        )
    }
}

public open class ErrorOptionBase internal constructor(
    public var source: RustAllocString?,
    public var name: RustAllocString?,
    public var message: RustAllocString?,
    public var error: JsError?,
    public var userData: Value,
    public var displayMessage: RustAllocString?,
    categoriesCtorArg: Vec<RustAllocString, Global>?,
    public var telemetryProperties: MutableMap<RustAllocString, RustAllocString>?,
    public var skipProcessInTelemetry: Boolean?,
) {
    public var categories: Vec<RustAllocString, Global>? = categoriesCtorArg
        internal set

    public open fun clone(): ErrorOptionBase = ErrorOptionBase(source, name, message, error, userData, displayMessage, categories, telemetryProperties, skipProcessInTelemetry)

    override fun toString(): String = "ErrorOptionBase(source=$source, name=$name, message=$message, error=$error, userData=$userData, displayMessage=$displayMessage, categories=$categories, telemetryProperties=$telemetryProperties, skipProcessInTelemetry=$skipProcessInTelemetry)"

    public companion object {
        public operator fun invoke(
            source: RustAllocString?,
            name: RustAllocString?,
            message: RustAllocString?,
            error: JsError?,
            userData: Value,
            displayMessage: RustAllocString?,
            categories: Vec<RustAllocString, Global>?,
            telemetryProperties: MutableMap<RustAllocString, RustAllocString>?,
            skipProcessInTelemetry: Boolean?,
        ): ErrorOptionBase = ErrorOptionBase(
            source = source,
            name = name,
            message = message,
            error = error,
            userData = userData,
            displayMessage = displayMessage,
            categoriesCtorArg = categories,
            telemetryProperties = telemetryProperties,
            skipProcessInTelemetry = skipProcessInTelemetry,
        )
    }
}

public open class UserErrorOptions(
    public var helpLink: RustAllocString?,
    public var tsData: Value,
) {
    public open fun clone(): UserErrorOptions = UserErrorOptions(helpLink, tsData)

    override fun toString(): String = "UserErrorOptions(helpLink=$helpLink, tsData=$tsData)"

    public companion object
}

public open class SystemErrorOptions(
    public var issueLink: RustAllocString?,
    public var tsData: Value,
) {
    public open fun clone(): SystemErrorOptions = SystemErrorOptions(issueLink, tsData)

    override fun toString(): String = "SystemErrorOptions(issueLink=$issueLink, tsData=$tsData)"

    public companion object
}

public open class UserError(
    public var innerError: Value,
    public var source: Value,
    public var timestamp: Value,
    public var helpLink: Value,
    public var userData: Value,
    public var displayMessage: Value,
    public var categories: Value,
    public var telemetryProperties: Value,
    public var skipProcessInTelemetry: Value,
    public var recommendedOperation: Value,
    public var name: Value,
    public var message: Value,
    public var stack: Value,
) {
    public open fun clone(): UserError = UserError(innerError, source, timestamp, helpLink, userData, displayMessage, categories, telemetryProperties, skipProcessInTelemetry, recommendedOperation, name, message, stack)

    override fun toString(): String = "UserError(innerError=$innerError, source=$source, timestamp=$timestamp, helpLink=$helpLink, userData=$userData, displayMessage=$displayMessage, categories=$categories, telemetryProperties=$telemetryProperties, skipProcessInTelemetry=$skipProcessInTelemetry, recommendedOperation=$recommendedOperation, name=$name, message=$message, stack=$stack)"

    public open fun constructor(args: List<Value>) {
        val param1: Value = getArg(args, 0, Value.Null)
        val param2: Value = getArg(args, 1, Value.Null)
        val param3: Value = getArg(args, 2, Value.Null)
        val param4: Value = getArg(args, 3, Value.Null)
        var option: Value = Value.Null
        if (
            when (param1) {
                is Value.Str -> true
                else -> false
            }
        ) {
            option = run {
                val m3 = Value.mapNew()
                setValue(m3, Value.Str("source"), Value.from(param1.clone()))
                setValue(m3, Value.Str("name"), Value.from(param2.clone()))
                setValue(m3, Value.Str("message"), Value.from(param3.clone()))
                setValue(m3, Value.Str("displayMessage"), Value.from(param4.clone()))
                m3
            }
        } else {
            option = param1
        }
        // message
        var message: Value = run {
            val orL = Value.from(getValue(option, Value.Str("message")))
            if (isTrue(orL)) {
                orL
            } else {
                Value.from(getValue(getValue(option, Value.Str("error")), Value.Str("message")))
            }
        }
        run {
            this.message = Value.from(message)
        }
        // name
        this.name = run {
            val orL1 = Value.from(getValue(option, Value.Str("name")))
            if (isTrue(orL1)) {
                orL1
            } else {
                Value.from(getValue(Value.Null, Value.Str("name")))
            }
        }
        // source
        this.source = run {
            val orL2 = Value.from(getValue(option, Value.Str("source")))
            if (isTrue(orL2)) {
                orL2
            } else {
                Value.from(Value.Str("unknown"))
            }
        }
        // stack
        Error.captureStackTrace(this, Value.Null)
        // prototype
        // innerError
        this.innerError = getValue(option, Value.Str("error"))
        // other fields
        this.helpLink = getValue(option, Value.Str("helpLink"))
        this.userData = getValue(option, Value.Str("userData"))
        this.displayMessage = getValue(option, Value.Str("displayMessage"))
        this.timestamp = Value.from(Value.dateNew(listOf()))
        this.categories = getValue(option, Value.Str("categories"))
        this.skipProcessInTelemetry = getValue(option, Value.Str("skipProcessInTelemetry"))
        this.telemetryProperties = getValue(option, Value.Str("telemetryProperties"))
    }

    public companion object {
        public fun newInstance(args: List<Value>): UserError {
            val instance = UserError(innerError = Value.Null, source = Value.Null, timestamp = Value.Null, helpLink = Value.Null, userData = Value.Null, displayMessage = Value.Null, categories = Value.Null, telemetryProperties = Value.Null, skipProcessInTelemetry = Value.Null, recommendedOperation = Value.Null, name = Value.Null, message = Value.Null, stack = Value.Null)
            instance.constructor(args)
            return instance
        }

        public fun new(args: List<Value>): Value {
            val instance = UserError.newInstance(args)
            val inv =
                { m: Value, a: Value ->
                    when (m.toJsString()) {
                        else -> Value.Null
                    }
                }
            val get =
                { k: Value ->
                    when (k.toJsString()) {
                        "innerError" -> instance.innerError.clone()
                        "source" -> instance.source.clone()
                        "timestamp" -> instance.timestamp.clone()
                        "helpLink" -> instance.helpLink.clone()
                        "userData" -> instance.userData.clone()
                        "displayMessage" -> instance.displayMessage.clone()
                        "categories" -> instance.categories.clone()
                        "telemetryProperties" -> instance.telemetryProperties.clone()
                        "skipProcessInTelemetry" -> instance.skipProcessInTelemetry.clone()
                        "recommendedOperation" -> instance.recommendedOperation.clone()
                        "name" -> instance.name.clone()
                        "message" -> instance.message.clone()
                        "stack" -> instance.stack.clone()
                        else -> Value.Null
                    }
                }
            val set =
                { k: Value, v: Value ->
                    when (k.toJsString()) {
                        "innerError" -> {
                            instance.innerError = v
                        }
                        "source" -> {
                            instance.source = v
                        }
                        "timestamp" -> {
                            instance.timestamp = v
                        }
                        "helpLink" -> {
                            instance.helpLink = v
                        }
                        "userData" -> {
                            instance.userData = v
                        }
                        "displayMessage" -> {
                            instance.displayMessage = v
                        }
                        "categories" -> {
                            instance.categories = v
                        }
                        "telemetryProperties" -> {
                            instance.telemetryProperties = v
                        }
                        "skipProcessInTelemetry" -> {
                            instance.skipProcessInTelemetry = v
                        }
                        "recommendedOperation" -> {
                            instance.recommendedOperation = v
                        }
                        "name" -> {
                            instance.name = v
                        }
                        "message" -> {
                            instance.message = v
                        }
                        "stack" -> {
                            instance.stack = v
                        }
                        else -> {}
                    }
                }
            return makeTsObject(instance, inv, get, set)
        }
    }
}

public open class SystemError(
    public var innerError: Value,
    public var source: Value,
    public var timestamp: Value,
    public var issueLink: Value,
    public var userData: Value,
    public var displayMessage: Value,
    public var categories: Value,
    public var telemetryProperties: Value,
    public var skipProcessInTelemetry: Value,
    public var recommendedOperation: Value,
    public var name: Value,
    public var message: Value,
    public var stack: Value,
) {
    public open fun clone(): SystemError = SystemError(innerError, source, timestamp, issueLink, userData, displayMessage, categories, telemetryProperties, skipProcessInTelemetry, recommendedOperation, name, message, stack)

    override fun toString(): String = "SystemError(innerError=$innerError, source=$source, timestamp=$timestamp, issueLink=$issueLink, userData=$userData, displayMessage=$displayMessage, categories=$categories, telemetryProperties=$telemetryProperties, skipProcessInTelemetry=$skipProcessInTelemetry, recommendedOperation=$recommendedOperation, name=$name, message=$message, stack=$stack)"

    public open fun constructor(args: List<Value>) {
        val param1: Value = getArg(args, 0, Value.Null)
        val param2: Value = getArg(args, 1, Value.Null)
        val param3: Value = getArg(args, 2, Value.Null)
        val param4: Value = getArg(args, 3, Value.Null)
        var option: Value = Value.Null
        if (
            when (param1) {
                is Value.Str -> true
                else -> false
            }
        ) {
            option = run {
                val m6 = Value.mapNew()
                setValue(m6, Value.Str("source"), Value.from(param1.clone()))
                setValue(m6, Value.Str("name"), Value.from(param2.clone()))
                setValue(m6, Value.Str("message"), Value.from(param3.clone()))
                setValue(m6, Value.Str("displayMessage"), Value.from(param4.clone()))
                m6
            }
        } else {
            option = param1
        }
        // message
        var message: Value = run {
            val orL = Value.from(getValue(option, Value.Str("message")))
            if (isTrue(orL)) {
                orL
            } else {
                Value.from(getValue(getValue(option, Value.Str("error")), Value.Str("message")))
            }
        }
        run {
            this.message = Value.from(message)
        }
        // name
        this.name = run {
            val orL1 = Value.from(getValue(option, Value.Str("name")))
            if (isTrue(orL1)) {
                orL1
            } else {
                Value.from(getValue(Value.Null, Value.Str("name")))
            }
        }
        // source
        this.source = run {
            val orL2 = Value.from(getValue(option, Value.Str("source")))
            if (isTrue(orL2)) {
                orL2
            } else {
                Value.from(Value.Str("unknown"))
            }
        }
        // stack
        Error.captureStackTrace(this, Value.Null)
        // prototype
        // innerError
        this.innerError = getValue(option, Value.Str("error"))
        // other fields
        this.issueLink = getValue(option, Value.Str("issueLink"))
        this.userData = getValue(option, Value.Str("userData"))
        this.displayMessage = getValue(option, Value.Str("displayMessage"))
        this.timestamp = Value.from(Value.dateNew(listOf()))
        this.categories = getValue(option, Value.Str("categories"))
        this.skipProcessInTelemetry = getValue(option, Value.Str("skipProcessInTelemetry"))
        this.telemetryProperties = getValue(option, Value.Str("telemetryProperties"))
    }

    public companion object {
        public fun newInstance(args: List<Value>): SystemError {
            val instance = SystemError(innerError = Value.Null, source = Value.Null, timestamp = Value.Null, issueLink = Value.Null, userData = Value.Null, displayMessage = Value.Null, categories = Value.Null, telemetryProperties = Value.Null, skipProcessInTelemetry = Value.Null, recommendedOperation = Value.Null, name = Value.Null, message = Value.Null, stack = Value.Null)
            instance.constructor(args)
            return instance
        }

        public fun new(args: List<Value>): Value {
            val instance = SystemError.newInstance(args)
            val inv =
                { m: Value, a: Value ->
                    when (m.toJsString()) {
                        else -> Value.Null
                    }
                }
            val get =
                { k: Value ->
                    when (k.toJsString()) {
                        "innerError" -> instance.innerError.clone()
                        "source" -> instance.source.clone()
                        "timestamp" -> instance.timestamp.clone()
                        "issueLink" -> instance.issueLink.clone()
                        "userData" -> instance.userData.clone()
                        "displayMessage" -> instance.displayMessage.clone()
                        "categories" -> instance.categories.clone()
                        "telemetryProperties" -> instance.telemetryProperties.clone()
                        "skipProcessInTelemetry" -> instance.skipProcessInTelemetry.clone()
                        "recommendedOperation" -> instance.recommendedOperation.clone()
                        "name" -> instance.name.clone()
                        "message" -> instance.message.clone()
                        "stack" -> instance.stack.clone()
                        else -> Value.Null
                    }
                }
            val set =
                { k: Value, v: Value ->
                    when (k.toJsString()) {
                        "innerError" -> {
                            instance.innerError = v
                        }
                        "source" -> {
                            instance.source = v
                        }
                        "timestamp" -> {
                            instance.timestamp = v
                        }
                        "issueLink" -> {
                            instance.issueLink = v
                        }
                        "userData" -> {
                            instance.userData = v
                        }
                        "displayMessage" -> {
                            instance.displayMessage = v
                        }
                        "categories" -> {
                            instance.categories = v
                        }
                        "telemetryProperties" -> {
                            instance.telemetryProperties = v
                        }
                        "skipProcessInTelemetry" -> {
                            instance.skipProcessInTelemetry = v
                        }
                        "recommendedOperation" -> {
                            instance.recommendedOperation = v
                        }
                        "name" -> {
                            instance.name = v
                        }
                        "message" -> {
                            instance.message = v
                        }
                        "stack" -> {
                            instance.stack = v
                        }
                        else -> {}
                    }
                }
            return makeTsObject(instance, inv, get, set)
        }
    }
}
