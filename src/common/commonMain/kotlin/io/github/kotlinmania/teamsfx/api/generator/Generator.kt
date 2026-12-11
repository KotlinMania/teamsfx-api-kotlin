// port-lint: source generator.rs
package io.github.kotlinmania.teamsfx.api.generator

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

public open class IGenerator(
    public var componentName: RustAllocString,
    public var tsData: Value,
) {
    public open fun clone(): IGenerator = IGenerator(componentName, tsData)

    override fun toString(): String = "IGenerator(componentName=$componentName, tsData=$tsData)"

    public companion object
}

public interface IGeneratorMethods {
    public fun run(context: Value, inputs: Value, destinationPath: RustAllocString): Value
}

public open class GeneratorResult internal constructor(
    warningsCtorArg: Vec<Value, Global>?,
) {
    public var warnings: Vec<Value, Global>? = warningsCtorArg
        internal set

    public open fun clone(): GeneratorResult = GeneratorResult(warnings)

    override fun toString(): String = "GeneratorResult(warnings=$warnings)"

    public companion object {
        public operator fun invoke(
            warnings: Vec<Value, Global>?,
        ): GeneratorResult = GeneratorResult(
            warningsCtorArg = warnings,
        )
    }
}
