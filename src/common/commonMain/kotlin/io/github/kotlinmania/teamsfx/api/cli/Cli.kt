// port-lint: source cli.rs
package io.github.kotlinmania.teamsfx.api.cli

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

public typealias OptionValue = Value

public typealias CLIOptionType = RustAllocString

public open class CLICommand internal constructor(
    public var name: RustAllocString,
    aliasesCtorArg: Vec<RustAllocString, Global>?,
    public var fullName: RustAllocString?,
    public var version: RustAllocString?,
    public var description: RustAllocString,
    argumentsCtorArg: Vec<Value, Global>?,
    optionsCtorArg: Vec<Value, Global>?,
    public var sortOptions: Boolean?,
    commandsCtorArg: Vec<Value, Global>?,
    public var sortCommands: Boolean?,
    examplesCtorArg: Vec<CLIExample, Global>?,
    public var handler: Value,
    public var telemetry: Value,
    public var header: RustAllocString?,
    public var footer: RustAllocString?,
    public var hidden: Boolean?,
    public var defaultInteractiveOption: Boolean?,
    reservedOptionNamesInInteractiveModeCtorArg: Vec<RustAllocString, Global>?,
) {
    public var aliases: Vec<RustAllocString, Global>? = aliasesCtorArg
        internal set

    public var arguments: Vec<Value, Global>? = argumentsCtorArg
        internal set

    public var options: Vec<Value, Global>? = optionsCtorArg
        internal set

    public var commands: Vec<Value, Global>? = commandsCtorArg
        internal set

    public var examples: Vec<CLIExample, Global>? = examplesCtorArg
        internal set

    public var reservedOptionNamesInInteractiveMode: Vec<RustAllocString, Global>? = reservedOptionNamesInInteractiveModeCtorArg
        internal set

    public open fun clone(): CLICommand = CLICommand(name, aliases, fullName, version, description, arguments, options, sortOptions, commands, sortCommands, examples, handler, telemetry, header, footer, hidden, defaultInteractiveOption, reservedOptionNamesInInteractiveMode)

    override fun toString(): String = "CLICommand(name=$name, aliases=$aliases, fullName=$fullName, version=$version, description=$description, arguments=$arguments, options=$options, sortOptions=$sortOptions, commands=$commands, sortCommands=$sortCommands, examples=$examples, handler=$handler, telemetry=$telemetry, header=$header, footer=$footer, hidden=$hidden, defaultInteractiveOption=$defaultInteractiveOption, reservedOptionNamesInInteractiveMode=$reservedOptionNamesInInteractiveMode)"

    public companion object {
        public operator fun invoke(
            name: RustAllocString,
            aliases: Vec<RustAllocString, Global>?,
            fullName: RustAllocString?,
            version: RustAllocString?,
            description: RustAllocString,
            arguments: Vec<Value, Global>?,
            options: Vec<Value, Global>?,
            sortOptions: Boolean?,
            commands: Vec<Value, Global>?,
            sortCommands: Boolean?,
            examples: Vec<CLIExample, Global>?,
            handler: Value,
            telemetry: Value,
            header: RustAllocString?,
            footer: RustAllocString?,
            hidden: Boolean?,
            defaultInteractiveOption: Boolean?,
            reservedOptionNamesInInteractiveMode: Vec<RustAllocString, Global>?,
        ): CLICommand = CLICommand(
            name = name,
            aliasesCtorArg = aliases,
            fullName = fullName,
            version = version,
            description = description,
            argumentsCtorArg = arguments,
            optionsCtorArg = options,
            sortOptions = sortOptions,
            commandsCtorArg = commands,
            sortCommands = sortCommands,
            examplesCtorArg = examples,
            handler = handler,
            telemetry = telemetry,
            header = header,
            footer = footer,
            hidden = hidden,
            defaultInteractiveOption = defaultInteractiveOption,
            reservedOptionNamesInInteractiveModeCtorArg = reservedOptionNamesInInteractiveMode,
        )
    }
}

public open class CLIFoundCommand(
    public var fullName: RustAllocString,
    public var tsData: Value,
) {
    public open fun clone(): CLIFoundCommand = CLIFoundCommand(fullName, tsData)

    override fun toString(): String = "CLIFoundCommand(fullName=$fullName, tsData=$tsData)"

    public companion object
}

public open class CLIContext internal constructor(
    public var command: CLIFoundCommand,
    public var optionValues: MutableMap<RustAllocString, Value>,
    public var globalOptionValues: MutableMap<RustAllocString, Value>,
    argumentValuesCtorArg: Vec<Value, Global>,
    public var telemetryProperties: MutableMap<RustAllocString, RustAllocString>,
) {
    public var argumentValues: Vec<Value, Global> = argumentValuesCtorArg
        internal set

    public open fun clone(): CLIContext = CLIContext(command, optionValues, globalOptionValues, argumentValues, telemetryProperties)

    override fun toString(): String = "CLIContext(command=$command, optionValues=$optionValues, globalOptionValues=$globalOptionValues, argumentValues=$argumentValues, telemetryProperties=$telemetryProperties)"

    public companion object {
        public operator fun invoke(
            command: CLIFoundCommand,
            optionValues: MutableMap<RustAllocString, Value>,
            globalOptionValues: MutableMap<RustAllocString, Value>,
            argumentValues: Vec<Value, Global>,
            telemetryProperties: MutableMap<RustAllocString, RustAllocString>,
        ): CLIContext = CLIContext(
            command = command,
            optionValues = optionValues,
            globalOptionValues = globalOptionValues,
            argumentValuesCtorArg = argumentValues,
            telemetryProperties = telemetryProperties,
        )
    }
}

public open class CLICommandOptionBase(
    public var name: RustAllocString,
    public var questionName: RustAllocString?,
    public var description: RustAllocString,
    public var shortName: RustAllocString?,
    public var type: Value,
    public var required: Boolean?,
    public var hidden: Boolean?,
) {
    public open fun clone(): CLICommandOptionBase = CLICommandOptionBase(name, questionName, description, shortName, type, required, hidden)

    override fun toString(): String = "CLICommandOptionBase(name=$name, questionName=$questionName, description=$description, shortName=$shortName, type=$type, required=$required, hidden=$hidden)"

    public companion object
}

public open class CLIBooleanOption(
    public var type: RustAllocString,
    public var default: Boolean?,
    public var value: Boolean?,
    public var tsData: Value,
) {
    public open fun clone(): CLIBooleanOption = CLIBooleanOption(type, default, value, tsData)

    override fun toString(): String = "CLIBooleanOption(type=$type, default=$default, value=$value, tsData=$tsData)"

    public companion object
}

public open class CLIStringOption internal constructor(
    public var type: RustAllocString,
    public var default: RustAllocString?,
    public var value: RustAllocString?,
    choicesCtorArg: Vec<RustAllocString, Global>?,
    public var skipValidation: Boolean?,
    public var choiceListCommand: RustAllocString?,
    public var tsData: Value,
) {
    public var choices: Vec<RustAllocString, Global>? = choicesCtorArg
        internal set

    public open fun clone(): CLIStringOption = CLIStringOption(type, default, value, choices, skipValidation, choiceListCommand, tsData)

    override fun toString(): String = "CLIStringOption(type=$type, default=$default, value=$value, choices=$choices, skipValidation=$skipValidation, choiceListCommand=$choiceListCommand, tsData=$tsData)"

    public companion object {
        public operator fun invoke(
            type: RustAllocString,
            default: RustAllocString?,
            value: RustAllocString?,
            choices: Vec<RustAllocString, Global>?,
            skipValidation: Boolean?,
            choiceListCommand: RustAllocString?,
            tsData: Value,
        ): CLIStringOption = CLIStringOption(
            type = type,
            default = default,
            value = value,
            choicesCtorArg = choices,
            skipValidation = skipValidation,
            choiceListCommand = choiceListCommand,
            tsData = tsData,
        )
    }
}

public open class CLIArrayOption internal constructor(
    public var type: RustAllocString,
    defaultCtorArg: Vec<RustAllocString, Global>?,
    valueCtorArg: Vec<RustAllocString, Global>?,
    choicesCtorArg: Vec<RustAllocString, Global>?,
    public var skipValidation: Boolean?,
    public var choiceListCommand: RustAllocString?,
    public var tsData: Value,
) {
    public var default: Vec<RustAllocString, Global>? = defaultCtorArg
        internal set

    public var value: Vec<RustAllocString, Global>? = valueCtorArg
        internal set

    public var choices: Vec<RustAllocString, Global>? = choicesCtorArg
        internal set

    public open fun clone(): CLIArrayOption = CLIArrayOption(type, default, value, choices, skipValidation, choiceListCommand, tsData)

    override fun toString(): String = "CLIArrayOption(type=$type, default=$default, value=$value, choices=$choices, skipValidation=$skipValidation, choiceListCommand=$choiceListCommand, tsData=$tsData)"

    public companion object {
        public operator fun invoke(
            type: RustAllocString,
            default: Vec<RustAllocString, Global>?,
            value: Vec<RustAllocString, Global>?,
            choices: Vec<RustAllocString, Global>?,
            skipValidation: Boolean?,
            choiceListCommand: RustAllocString?,
            tsData: Value,
        ): CLIArrayOption = CLIArrayOption(
            type = type,
            defaultCtorArg = default,
            valueCtorArg = value,
            choicesCtorArg = choices,
            skipValidation = skipValidation,
            choiceListCommand = choiceListCommand,
            tsData = tsData,
        )
    }
}

public typealias CLICommandOption = Value

public typealias CLICommandArgument = Value

public open class CLIExample(
    public var command: RustAllocString,
    public var description: RustAllocString,
    public var tsData: Value,
) {
    public open fun clone(): CLIExample = CLIExample(command, description, tsData)

    override fun toString(): String = "CLIExample(command=$command, description=$description, tsData=$tsData)"

    public companion object
}
