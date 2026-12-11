// port-lint: source qm/validation.rs
package io.github.kotlinmania.teamsfx.api.qm.validation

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

public typealias ValidateFunc = Value

/**
 * * Validation for Any Instance Type
 * * JSON Schema Validation reference: http://json-schema.org/draft/2019-09/json-schema-validation.html
 */
public open class StaticValidation(
    public var required: Boolean?,
    public var equals: Value,
) {
    public open fun clone(): StaticValidation = StaticValidation(required, equals)

    override fun toString(): String = "StaticValidation(required=$required, equals=$equals)"

    public companion object
}

/**
 * * Validation for Strings
 */
public open class StringValidation internal constructor(
    public var maxLength: Double?,
    public var minLength: Double?,
    public var pattern: RustAllocString?,
    enumValCtorArg: Vec<RustAllocString, Global>?,
    public var startsWith: RustAllocString?,
    public var endsWith: RustAllocString?,
    public var includes: RustAllocString?,
    public var equals: RustAllocString?,
    public var notEquals: RustAllocString?,
    excludesEnumCtorArg: Vec<RustAllocString, Global>?,
    public var tsData: Value,
) {
    public var enumVal: Vec<RustAllocString, Global>? = enumValCtorArg
        internal set

    public var excludesEnum: Vec<RustAllocString, Global>? = excludesEnumCtorArg
        internal set

    public open fun clone(): StringValidation = StringValidation(maxLength, minLength, pattern, enumVal, startsWith, endsWith, includes, equals, notEquals, excludesEnum, tsData)

    override fun toString(): String = "StringValidation(maxLength=$maxLength, minLength=$minLength, pattern=$pattern, enumVal=$enumVal, startsWith=$startsWith, endsWith=$endsWith, includes=$includes, equals=$equals, notEquals=$notEquals, excludesEnum=$excludesEnum, tsData=$tsData)"

    public companion object {
        public operator fun invoke(
            maxLength: Double?,
            minLength: Double?,
            pattern: RustAllocString?,
            enumVal: Vec<RustAllocString, Global>?,
            startsWith: RustAllocString?,
            endsWith: RustAllocString?,
            includes: RustAllocString?,
            equals: RustAllocString?,
            notEquals: RustAllocString?,
            excludesEnum: Vec<RustAllocString, Global>?,
            tsData: Value,
        ): StringValidation = StringValidation(
            maxLength = maxLength,
            minLength = minLength,
            pattern = pattern,
            enumValCtorArg = enumVal,
            startsWith = startsWith,
            endsWith = endsWith,
            includes = includes,
            equals = equals,
            notEquals = notEquals,
            excludesEnumCtorArg = excludesEnum,
            tsData = tsData,
        )
    }
}

/**
 * * Validation for String Arrays
 */
public open class StringArrayValidation internal constructor(
    public var maxItems: Double?,
    public var minItems: Double?,
    public var uniqueItems: Boolean?,
    equalsCtorArg: Vec<RustAllocString, Global>?,
    enumValCtorArg: Vec<RustAllocString, Global>?,
    public var excludes: RustAllocString?,
    public var contains: RustAllocString?,
    containsAllCtorArg: Vec<RustAllocString, Global>?,
    containsAnyCtorArg: Vec<RustAllocString, Global>?,
    public var tsData: Value,
) {
    public var equals: Vec<RustAllocString, Global>? = equalsCtorArg
        internal set

    public var enumVal: Vec<RustAllocString, Global>? = enumValCtorArg
        internal set

    public var containsAll: Vec<RustAllocString, Global>? = containsAllCtorArg
        internal set

    public var containsAny: Vec<RustAllocString, Global>? = containsAnyCtorArg
        internal set

    public open fun clone(): StringArrayValidation = StringArrayValidation(maxItems, minItems, uniqueItems, equals, enumVal, excludes, contains, containsAll, containsAny, tsData)

    override fun toString(): String = "StringArrayValidation(maxItems=$maxItems, minItems=$minItems, uniqueItems=$uniqueItems, equals=$equals, enumVal=$enumVal, excludes=$excludes, contains=$contains, containsAll=$containsAll, containsAny=$containsAny, tsData=$tsData)"

    public companion object {
        public operator fun invoke(
            maxItems: Double?,
            minItems: Double?,
            uniqueItems: Boolean?,
            equals: Vec<RustAllocString, Global>?,
            enumVal: Vec<RustAllocString, Global>?,
            excludes: RustAllocString?,
            contains: RustAllocString?,
            containsAll: Vec<RustAllocString, Global>?,
            containsAny: Vec<RustAllocString, Global>?,
            tsData: Value,
        ): StringArrayValidation = StringArrayValidation(
            maxItems = maxItems,
            minItems = minItems,
            uniqueItems = uniqueItems,
            equalsCtorArg = equals,
            enumValCtorArg = enumVal,
            excludes = excludes,
            contains = contains,
            containsAllCtorArg = containsAll,
            containsAnyCtorArg = containsAny,
            tsData = tsData,
        )
    }
}

/**
 * * The validation is checked by a validFunc provided by user
 */
public open class FuncValidation(
    public var validFunc: Value,
) {
    public open fun clone(): FuncValidation = FuncValidation(validFunc)

    override fun toString(): String = "FuncValidation(validFunc=$validFunc)"

    public companion object
}

public typealias ConditionFunc = Value

/**
 * * Definition of validation schema, which is a union of `StringValidation`, `StringArrayValidation` and `FuncValidation<any>`
 */
public typealias ValidationSchema = Value
