// port-lint: source utils/index.rs
package io.github.kotlinmania.teamsfx.api.utils.index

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

public open class Tools(
    public var logProvider: Value,
    public var tokenProvider: Value,
    public var telemetryReporter: Value,
    public var treeProvider: Value,
    public var ui: Value,
    public var cryptoProvider: Value,
    public var expServiceProvider: Value,
) {
    public open fun clone(): Tools = Tools(logProvider, tokenProvider, telemetryReporter, treeProvider, ui, cryptoProvider, expServiceProvider)

    override fun toString(): String = "Tools(logProvider=$logProvider, tokenProvider=$tokenProvider, telemetryReporter=$telemetryReporter, treeProvider=$treeProvider, ui=$ui, cryptoProvider=$cryptoProvider, expServiceProvider=$expServiceProvider)"

    public companion object
}
