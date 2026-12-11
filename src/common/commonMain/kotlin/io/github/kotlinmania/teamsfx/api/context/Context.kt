// port-lint: source context.rs
package io.github.kotlinmania.teamsfx.api.context

import io.github.kotlinmania.rustlang.alloc.string.RustAllocString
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

public open class Context(
    public var userInteraction: Value,
    public var logProvider: Value,
    public var telemetryReporter: Value,
    public var expServiceProvider: Value,
    public var tokenProvider: Value,
    public var projectPath: RustAllocString?,
    public var templateVariables: Value,
) {
    public open fun clone(): Context = Context(userInteraction, logProvider, telemetryReporter, expServiceProvider, tokenProvider, projectPath, templateVariables)

    override fun toString(): String = "Context(userInteraction=$userInteraction, logProvider=$logProvider, telemetryReporter=$telemetryReporter, expServiceProvider=$expServiceProvider, tokenProvider=$tokenProvider, projectPath=$projectPath, templateVariables=$templateVariables)"

    public companion object
}
