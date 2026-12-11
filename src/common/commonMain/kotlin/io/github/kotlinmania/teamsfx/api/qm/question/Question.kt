// port-lint: source qm/question.rs
package io.github.kotlinmania.teamsfx.api.qm.question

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

public open class FunctionRouter(
    public var namespace: RustAllocString,
    public var method: RustAllocString,
    public var tsData: Value,
) {
    public open fun clone(): FunctionRouter = FunctionRouter(namespace, method, tsData)

    override fun toString(): String = "FunctionRouter(namespace=$namespace, method=$method, tsData=$tsData)"

    public companion object
}

public open class Func(
    public var params: Value,
) {
    public open fun clone(): Func = Func(params)

    override fun toString(): String = "Func(params=$params)"

    public companion object
}

/**
 * * definition of a function that return some dynamic value
 */
public typealias LocalFunc = Value

public typealias OnSelectionChangeFunc = Value

/**
 * * static option is `string` array or `OptionItem` array.
 * * If the option is a string array, each element of which will be converted to an `OptionItem` object with `id` and `label` field equal to the string element.
 * * For example, option=[`id1`,`id2`] => [('id':`id1`, label:`id1`),('id':`id2`, label:`id2`)].
 */
public typealias StaticOptions = Value

/**
 * * dynamic option is defined by a function
 */
public typealias DynamicOptions = Value

/**
 * * Basic question data
 */
public open class BaseQuestion internal constructor(
    public var name: RustAllocString,
    public var title: Value,
    public var value: Value,
    public var valueType: RustAllocString?,
    public var default: Value,
    public var step: Double?,
    public var totalSteps: Double?,
    public var innerStep: Double?,
    public var innerTotalStep: Double?,
    public var forgetLastValue: Boolean?,
    buttonsCtorArg: Vec<Value, Global>?,
) {
    public var buttons: Vec<Value, Global>? = buttonsCtorArg
        internal set

    public open fun clone(): BaseQuestion = BaseQuestion(name, title, value, valueType, default, step, totalSteps, innerStep, innerTotalStep, forgetLastValue, buttons)

    override fun toString(): String = "BaseQuestion(name=$name, title=$title, value=$value, valueType=$valueType, default=$default, step=$step, totalSteps=$totalSteps, innerStep=$innerStep, innerTotalStep=$innerTotalStep, forgetLastValue=$forgetLastValue, buttons=$buttons)"

    public companion object {
        public operator fun invoke(
            name: RustAllocString,
            title: Value,
            value: Value,
            valueType: RustAllocString?,
            default: Value,
            step: Double?,
            totalSteps: Double?,
            innerStep: Double?,
            innerTotalStep: Double?,
            forgetLastValue: Boolean?,
            buttons: Vec<Value, Global>?,
        ): BaseQuestion = BaseQuestion(
            name = name,
            title = title,
            value = value,
            valueType = valueType,
            default = default,
            step = step,
            totalSteps = totalSteps,
            innerStep = innerStep,
            innerTotalStep = innerTotalStep,
            forgetLastValue = forgetLastValue,
            buttonsCtorArg = buttons,
        )
    }
}

/**
 * * Definition of question that needs human input
 */
public open class UserInputQuestion internal constructor(
    public var type: RustAllocString,
    public var title: Value,
    public var sampleValue: Value,
    public var prompt: Value,
    public var default: Value,
    public var validation: Value,
    public var validationHelp: RustAllocString?,
    public var required: Boolean?,
    alternativeNamesCtorArg: Vec<RustAllocString, Global>?,
    public var cliName: RustAllocString?,
    public var cliShortName: RustAllocString?,
    public var isBoolean: Boolean?,
    public var cliType: RustAllocString?,
    public var cliDescription: RustAllocString?,
    public var cliHidden: Boolean?,
) {
    public var alternativeNames: Vec<RustAllocString, Global>? = alternativeNamesCtorArg
        internal set

    public open fun clone(): UserInputQuestion = UserInputQuestion(type, title, sampleValue, prompt, default, validation, validationHelp, required, alternativeNames, cliName, cliShortName, isBoolean, cliType, cliDescription, cliHidden)

    override fun toString(): String = "UserInputQuestion(type=$type, title=$title, sampleValue=$sampleValue, prompt=$prompt, default=$default, validation=$validation, validationHelp=$validationHelp, required=$required, alternativeNames=$alternativeNames, cliName=$cliName, cliShortName=$cliShortName, isBoolean=$isBoolean, cliType=$cliType, cliDescription=$cliDescription, cliHidden=$cliHidden)"

    public companion object {
        public operator fun invoke(
            type: RustAllocString,
            title: Value,
            sampleValue: Value,
            prompt: Value,
            default: Value,
            validation: Value,
            validationHelp: RustAllocString?,
            required: Boolean?,
            alternativeNames: Vec<RustAllocString, Global>?,
            cliName: RustAllocString?,
            cliShortName: RustAllocString?,
            isBoolean: Boolean?,
            cliType: RustAllocString?,
            cliDescription: RustAllocString?,
            cliHidden: Boolean?,
        ): UserInputQuestion = UserInputQuestion(
            type = type,
            title = title,
            sampleValue = sampleValue,
            prompt = prompt,
            default = default,
            validation = validation,
            validationHelp = validationHelp,
            required = required,
            alternativeNamesCtorArg = alternativeNames,
            cliName = cliName,
            cliShortName = cliShortName,
            isBoolean = isBoolean,
            cliType = cliType,
            cliDescription = cliDescription,
            cliHidden = cliHidden,
        )
    }
}

/**
 * * Definition of single selection question
 */
public open class SingleSelectQuestion(
    public var type: RustAllocString,
    public var staticOptions: Value,
    public var dynamicOptions: Value,
    public var value: Value,
    public var default: Value,
    public var returnObject: Boolean?,
    public var skipSingleOption: Value,
    public var cliChoiceListCommand: RustAllocString?,
    public var skipValidation: Boolean?,
    public var onDidSelection: Value,
) {
    public open fun clone(): SingleSelectQuestion = SingleSelectQuestion(type, staticOptions, dynamicOptions, value, default, returnObject, skipSingleOption, cliChoiceListCommand, skipValidation, onDidSelection)

    override fun toString(): String = "SingleSelectQuestion(type=$type, staticOptions=$staticOptions, dynamicOptions=$dynamicOptions, value=$value, default=$default, returnObject=$returnObject, skipSingleOption=$skipSingleOption, cliChoiceListCommand=$cliChoiceListCommand, skipValidation=$skipValidation, onDidSelection=$onDidSelection)"

    public companion object
}

/**
 * * Definition of single selection question
 */
public open class ConfirmQuestion(
    public var type: RustAllocString,
    public var transformer: Value,
    public var value: Boolean?,
    public var default: Value,
) {
    public open fun clone(): ConfirmQuestion = ConfirmQuestion(type, transformer, value, default)

    override fun toString(): String = "ConfirmQuestion(type=$type, transformer=$transformer, value=$value, default=$default)"

    public companion object
}

/**
 * * Definition of multiple selection question
 */
public open class MultiSelectQuestion(
    public var type: RustAllocString,
    public var staticOptions: Value,
    public var dynamicOptions: Value,
    public var value: Value,
    public var default: Value,
    public var returnObject: Boolean?,
    public var skipSingleOption: Boolean?,
    public var onDidChangeSelection: Value,
    public var validation: Value,
    public var cliChoiceListCommand: RustAllocString?,
    public var skipValidation: Boolean?,
) {
    public open fun clone(): MultiSelectQuestion = MultiSelectQuestion(type, staticOptions, dynamicOptions, value, default, returnObject, skipSingleOption, onDidChangeSelection, validation, cliChoiceListCommand, skipValidation)

    override fun toString(): String = "MultiSelectQuestion(type=$type, staticOptions=$staticOptions, dynamicOptions=$dynamicOptions, value=$value, default=$default, returnObject=$returnObject, skipSingleOption=$skipSingleOption, onDidChangeSelection=$onDidChangeSelection, validation=$validation, cliChoiceListCommand=$cliChoiceListCommand, skipValidation=$skipValidation)"

    public companion object
}

/**
 * * Definition of text input question
 */
public open class TextInputQuestion(
    public var type: RustAllocString,
    public var password: Boolean?,
    public var value: RustAllocString?,
    public var default: Value,
    public var validation: Value,
    public var additionalValidationOnAccept: Value,
) {
    public open fun clone(): TextInputQuestion = TextInputQuestion(type, password, value, default, validation, additionalValidationOnAccept)

    override fun toString(): String = "TextInputQuestion(type=$type, password=$password, value=$value, default=$default, validation=$validation, additionalValidationOnAccept=$additionalValidationOnAccept)"

    public companion object
}

/**
 * * Definition of text input question of a sub-question of SingleFileOrInputQuestion
 */
public open class InnerTextInputQuestion(
    public var type: RustAllocString,
    public var password: Boolean?,
    public var value: RustAllocString?,
    public var default: Value,
    public var validation: Value,
) {
    public open fun clone(): InnerTextInputQuestion = InnerTextInputQuestion(type, password, value, default, validation)

    override fun toString(): String = "InnerTextInputQuestion(type=$type, password=$password, value=$value, default=$default, validation=$validation)"

    public companion object
}

/**
 * * Definition of single file selection
 */
public open class SingleFileQuestion(
    public var type: RustAllocString,
    public var value: RustAllocString?,
    public var default: Value,
    public var validation: Value,
    public var filters: Value,
    public var defaultFolder: Value,
    public var possibleFiles: Value,
) {
    public open fun clone(): SingleFileQuestion = SingleFileQuestion(type, value, default, validation, filters, defaultFolder, possibleFiles)

    override fun toString(): String = "SingleFileQuestion(type=$type, value=$value, default=$default, validation=$validation, filters=$filters, defaultFolder=$defaultFolder, possibleFiles=$possibleFiles)"

    public companion object
}

public open class MultiFileQuestion internal constructor(
    public var type: RustAllocString,
    valueCtorArg: Vec<RustAllocString, Global>?,
    public var default: Value,
    public var validation: Value,
) {
    public var value: Vec<RustAllocString, Global>? = valueCtorArg
        internal set

    public open fun clone(): MultiFileQuestion = MultiFileQuestion(type, value, default, validation)

    override fun toString(): String = "MultiFileQuestion(type=$type, value=$value, default=$default, validation=$validation)"

    public companion object {
        public operator fun invoke(
            type: RustAllocString,
            value: Vec<RustAllocString, Global>?,
            default: Value,
            validation: Value,
        ): MultiFileQuestion = MultiFileQuestion(
            type = type,
            valueCtorArg = value,
            default = default,
            validation = validation,
        )
    }
}

public open class FolderQuestion(
    public var type: RustAllocString,
    public var value: RustAllocString?,
    public var default: Value,
    public var validation: Value,
) {
    public open fun clone(): FolderQuestion = FolderQuestion(type, value, default, validation)

    override fun toString(): String = "FolderQuestion(type=$type, value=$value, default=$default, validation=$validation)"

    public companion object
}

public open class SingleFileOrInputQuestion(
    public var type: RustAllocString,
    public var inputOptionItem: Value,
    public var inputBoxConfig: InnerTextInputQuestion,
    public var filters: Value,
) {
    public open fun clone(): SingleFileOrInputQuestion = SingleFileOrInputQuestion(type, inputOptionItem, inputBoxConfig, filters)

    override fun toString(): String = "SingleFileOrInputQuestion(type=$type, inputOptionItem=$inputOptionItem, inputBoxConfig=$inputBoxConfig, filters=$filters)"

    public companion object
}

/**
 * * `Group` is a virtual node in the question tree that wraps a group of questions, which share the same activation condition in this group.
 */
public open class Group(
    public var type: RustAllocString,
    public var name: RustAllocString?,
    public var tsData: Value,
) {
    public open fun clone(): Group = Group(type, name, tsData)

    override fun toString(): String = "Group(type=$type, name=$name, tsData=$tsData)"

    public companion object
}

public typealias Question = Value

/**
 * * IQTreeNode is the tree node data structure, which have three main properties:
 * * - data: data is either a group or question. Questions can be organized into a group, which has the same trigger condition.
 * * - condition: trigger condition for this node to be activated;
 * * - children: child questions that will be activated according their trigger condition.
 */
public open class IQTreeNode internal constructor(
    public var data: Value,
    public var condition: Value,
    public var conditionResult: Boolean?,
    childrenCtorArg: Vec<Value, Global>?,
    public var cliOptionDisabled: RustAllocString?,
    public var inputsDisabled: RustAllocString?,
) {
    public var children: Vec<Value, Global>? = childrenCtorArg
        internal set

    public open fun clone(): IQTreeNode = IQTreeNode(data, condition, conditionResult, children, cliOptionDisabled, inputsDisabled)

    override fun toString(): String = "IQTreeNode(data=$data, condition=$condition, conditionResult=$conditionResult, children=$children, cliOptionDisabled=$cliOptionDisabled, inputsDisabled=$inputsDisabled)"

    public companion object {
        public operator fun invoke(
            data: Value,
            condition: Value,
            conditionResult: Boolean?,
            children: Vec<Value, Global>?,
            cliOptionDisabled: RustAllocString?,
            inputsDisabled: RustAllocString?,
        ): IQTreeNode = IQTreeNode(
            data = data,
            condition = condition,
            conditionResult = conditionResult,
            childrenCtorArg = children,
            cliOptionDisabled = cliOptionDisabled,
            inputsDisabled = inputsDisabled,
        )
    }
}
