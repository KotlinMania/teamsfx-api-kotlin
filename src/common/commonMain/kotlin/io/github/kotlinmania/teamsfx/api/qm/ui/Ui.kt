// port-lint: source qm/ui.rs
package io.github.kotlinmania.teamsfx.api.qm.ui

import io.github.kotlinmania.rustlang.alloc.alloc.Global
import io.github.kotlinmania.rustlang.alloc.string.RustAllocString
import io.github.kotlinmania.rustlang.alloc.vec.Vec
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

/**
 * * A base structure of user interaction (UI) configuration
 */
public open class UIConfig internal constructor(
    public var name: RustAllocString,
    public var title: RustAllocString,
    public var sampleValue: RustAllocString?,
    public var prompt: RustAllocString?,
    public var step: Double?,
    public var totalSteps: Double?,
    public var default: Value,
    public var validation: Value,
    buttonsCtorArg: Vec<Value, Global>?,
    public var innerStep: Double?,
    public var innerTotalStep: Double?,
) {
    public var buttons: Vec<Value, Global>? = buttonsCtorArg
        internal set

    public open fun clone(): UIConfig = UIConfig(name, title, sampleValue, prompt, step, totalSteps, default, validation, buttons, innerStep, innerTotalStep)

    override fun toString(): String = "UIConfig(name=$name, title=$title, sampleValue=$sampleValue, prompt=$prompt, step=$step, totalSteps=$totalSteps, default=$default, validation=$validation, buttons=$buttons, innerStep=$innerStep, innerTotalStep=$innerTotalStep)"

    public companion object {
        public operator fun invoke(
            name: RustAllocString,
            title: RustAllocString,
            sampleValue: RustAllocString?,
            prompt: RustAllocString?,
            step: Double?,
            totalSteps: Double?,
            default: Value,
            validation: Value,
            buttons: Vec<Value, Global>?,
            innerStep: Double?,
            innerTotalStep: Double?,
        ): UIConfig = UIConfig(
            name = name,
            title = title,
            sampleValue = sampleValue,
            prompt = prompt,
            step = step,
            totalSteps = totalSteps,
            default = default,
            validation = validation,
            buttonsCtorArg = buttons,
            innerStep = innerStep,
            innerTotalStep = innerTotalStep,
        )
    }
}

public open class ConfirmConfig(
    public var transformer: Value,
    public var isBoolean: Boolean?,
) {
    public open fun clone(): ConfirmConfig = ConfirmConfig(transformer, isBoolean)

    override fun toString(): String = "ConfirmConfig(transformer=$transformer, isBoolean=$isBoolean)"

    public companion object
}

/**
 * * single selection UI config
 */
public open class SingleSelectConfig(
    public var options: Value,
    public var default: Value,
    public var returnObject: Boolean?,
    public var skipSingleOption: Boolean?,
) {
    public open fun clone(): SingleSelectConfig = SingleSelectConfig(options, default, returnObject, skipSingleOption)

    override fun toString(): String = "SingleSelectConfig(options=$options, default=$default, returnObject=$returnObject, skipSingleOption=$skipSingleOption)"

    public companion object
}

/**
 * * multiple selection UI config
 */
public open class MultiSelectConfig(
    public var options: Value,
    public var default: Value,
    public var returnObject: Boolean?,
    public var onDidChangeSelection: Value,
    public var skipSingleOption: Boolean?,
) {
    public open fun clone(): MultiSelectConfig = MultiSelectConfig(options, default, returnObject, onDidChangeSelection, skipSingleOption)

    override fun toString(): String = "MultiSelectConfig(options=$options, default=$default, returnObject=$returnObject, onDidChangeSelection=$onDidChangeSelection, skipSingleOption=$skipSingleOption)"

    public companion object
}

/**
 * * text input UI config
 */
public open class InputTextConfig(
    public var password: Boolean?,
    public var default: Value,
    public var additionalValidationOnAccept: Value,
) {
    public open fun clone(): InputTextConfig = InputTextConfig(password, default, additionalValidationOnAccept)

    override fun toString(): String = "InputTextConfig(password=$password, default=$default, additionalValidationOnAccept=$additionalValidationOnAccept)"

    public companion object
}

/**
 * * single file selector config
 */
public typealias SelectFileConfig = Value

/**
 * * multiple files selector config
 */
public typealias SelectFilesConfig = Value

/**
 * * folder selector config
 */
public typealias SelectFolderConfig = Value

/**
 * * func execution config
 */
public open class ExecuteFuncConfig(
    public var func: Value,
    public var inputs: Value,
) {
    public open fun clone(): ExecuteFuncConfig = ExecuteFuncConfig(func, inputs)

    override fun toString(): String = "ExecuteFuncConfig(func=$func, inputs=$inputs)"

    public companion object
}

public open class SingleFileOrInputConfig(
    public var inputOptionItem: Value,
    public var inputBoxConfig: Value,
    public var filters: Value,
) {
    public open fun clone(): SingleFileOrInputConfig = SingleFileOrInputConfig(inputOptionItem, inputBoxConfig, filters)

    override fun toString(): String = "SingleFileOrInputConfig(inputOptionItem=$inputOptionItem, inputBoxConfig=$inputBoxConfig, filters=$filters)"

    public companion object
}

/**
 * * a wrapper of user input result
 */
public open class InputResult(
    public var type: RustAllocString,
    public var result: Value,
    public var options: Value,
) {
    public open fun clone(): InputResult = InputResult(type, result, options)

    override fun toString(): String = "InputResult(type=$type, result=$result, options=$options)"

    public companion object
}

public typealias ConfirmResult = Value

public typealias SingleSelectResult = Value

public typealias MultiSelectResult = Value

public typealias InputTextResult = Value

public typealias SelectFileResult = Value

public typealias SelectFilesResult = Value

public typealias SelectFolderResult = Value

/**
 * * Definition of user interaction, which is platform independent
 */
public open class UserInteraction(
    public var confirm: Value,
    public var selectOption: Value,
    public var selectOptions: Value,
    public var inputText: Value,
    public var selectFile: Value,
    public var selectFiles: Value,
    public var selectFolder: Value,
    public var createProgressBar: Value,
) {
    public open fun clone(): UserInteraction = UserInteraction(confirm, selectOption, selectOptions, inputText, selectFile, selectFiles, selectFolder, createProgressBar)

    override fun toString(): String = "UserInteraction(confirm=$confirm, selectOption=$selectOption, selectOptions=$selectOptions, inputText=$inputText, selectFile=$selectFile, selectFiles=$selectFiles, selectFolder=$selectFolder, createProgressBar=$createProgressBar)"

    public companion object
}

public interface UserInteractionMethods {
    public fun openUrl(link: RustAllocString): Value

    public fun showMessage(level: RustAllocString, message: RustAllocString, modal: Boolean, items: Vec<RustAllocString, Global>): Value

    public fun reload(): Value

    public fun executeFunction(config: ExecuteFuncConfig): Value

    public fun openFile(filePath: RustAllocString): Value

    public fun runCommand(args: Value): Value

    public fun selectFileOrInput(config: SingleFileOrInputConfig): Value

    public fun showDiagnosticInfo(diagnostics: Vec<IDiagnosticInfo, Global>)
}

public open class IProgressHandler(
    public var start: Value,
    public var next: Value,
    public var end: Value,
    public var text: Value,
) {
    public open fun clone(): IProgressHandler = IProgressHandler(start, next, end, text)

    override fun toString(): String = "IProgressHandler(start=$start, next=$next, end=$end, text=$text)"

    public companion object
}

public val DIAGNOSTIC_SEVERITY: Value =
    run {
        val m = Value.mapNew()
        setValue(m, Value.Str("Error"), Value.Int(0L))
        setValue(m, Value.Str("0"), Value.Str("Error"))
        setValue(m, Value.Str("Warning"), Value.Int(1L))
        setValue(m, Value.Str("1"), Value.Str("Warning"))
        setValue(m, Value.Str("Information"), Value.Int(2L))
        setValue(m, Value.Str("2"), Value.Str("Information"))
        setValue(m, Value.Str("Hint"), Value.Int(3L))
        setValue(m, Value.Str("3"), Value.Str("Hint"))
        m
    }

public open class IDiagnosticInfo(
    public var filePath: RustAllocString,
    public var startLine: Double,
    public var startIndex: Double,
    public var endLine: Double,
    public var endIndex: Double,
    public var message: RustAllocString,
    public var severity: Value,
    public var code: Value,
) {
    public open fun clone(): IDiagnosticInfo = IDiagnosticInfo(filePath, startLine, startIndex, endLine, endIndex, message, severity, code)

    override fun toString(): String = "IDiagnosticInfo(filePath=$filePath, startLine=$startLine, startIndex=$startIndex, endLine=$endLine, endIndex=$endIndex, message=$message, severity=$severity, code=$code)"

    public companion object
}
