// port-lint: source types.rs
package io.github.kotlinmania.teamsfx.api.types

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
 * * Definition of option item in single selection or multiple selection
 */
public open class OptionItem internal constructor(
    public var id: RustAllocString,
    public var label: RustAllocString,
    public var description: RustAllocString?,
    public var detail: RustAllocString?,
    public var data: Value,
    public var cliName: RustAllocString?,
    public var groupName: RustAllocString?,
    buttonsCtorArg: Vec<Value, Global>?,
) {
    public var buttons: Vec<Value, Global>? = buttonsCtorArg
        internal set

    public open fun clone(): OptionItem = OptionItem(id, label, description, detail, data, cliName, groupName, buttons)

    override fun toString(): String = "OptionItem(id=$id, label=$label, description=$description, detail=$detail, data=$data, cliName=$cliName, groupName=$groupName, buttons=$buttons)"

    public companion object {
        public operator fun invoke(
            id: RustAllocString,
            label: RustAllocString,
            description: RustAllocString?,
            detail: RustAllocString?,
            data: Value,
            cliName: RustAllocString?,
            groupName: RustAllocString?,
            buttons: Vec<Value, Global>?,
        ): OptionItem = OptionItem(
            id = id,
            label = label,
            description = description,
            detail = detail,
            data = data,
            cliName = cliName,
            groupName = groupName,
            buttonsCtorArg = buttons,
        )
    }
}

public val VOID: Value = Value.mapNew()

/**
 * * environment meta data
 */
public open class EnvMeta(
    public var name: RustAllocString,
    public var local: Boolean,
    public var sideloading: Boolean,
    public var tsData: Value,
) {
    public open fun clone(): EnvMeta = EnvMeta(name, local, sideloading, tsData)

    override fun toString(): String = "EnvMeta(name=$name, local=$local, sideloading=$sideloading, tsData=$tsData)"

    public companion object
}

public typealias AuthCredentialSource = RustAllocString

public open class Inputs internal constructor(
    public var platform: Value,
    public var projectPath: RustAllocString?,
    public var projectId: RustAllocString?,
    public var nonInteractive: Boolean?,
    public var correlationId: RustAllocString?,
    public var agent: RustAllocString?,
    apiAuthDataCtorArg: Vec<AuthInfo, Global>?,
    public var authCredentialSource: Value,
) {
    public var apiAuthData: Vec<AuthInfo, Global>? = apiAuthDataCtorArg
        internal set

    public open fun clone(): Inputs = Inputs(platform, projectPath, projectId, nonInteractive, correlationId, agent, apiAuthData, authCredentialSource)

    override fun toString(): String = "Inputs(platform=$platform, projectPath=$projectPath, projectId=$projectId, nonInteractive=$nonInteractive, correlationId=$correlationId, agent=$agent, apiAuthData=$apiAuthData, authCredentialSource=$authCredentialSource)"

    public companion object {
        public operator fun invoke(
            platform: Value,
            projectPath: RustAllocString?,
            projectId: RustAllocString?,
            nonInteractive: Boolean?,
            correlationId: RustAllocString?,
            agent: RustAllocString?,
            apiAuthData: Vec<AuthInfo, Global>?,
            authCredentialSource: Value,
        ): Inputs = Inputs(
            platform = platform,
            projectPath = projectPath,
            projectId = projectId,
            nonInteractive = nonInteractive,
            correlationId = correlationId,
            agent = agent,
            apiAuthDataCtorArg = apiAuthData,
            authCredentialSource = authCredentialSource,
        )
    }
}

public typealias InputsWithProjectPath = Value

public typealias CreateProjectInputs = Value

// This type has not been supported by TypeScript yet.
// Check here https://github.com/microsoft/TypeScript/issues/13923.
public typealias DeepReadonly = Value

public typealias MaybePromise = Value

/**
 * * simplified tooling settings for v3
 */
public open class Settings(
    public var version: RustAllocString,
    public var trackingId: RustAllocString,
    public var tsData: Value,
) {
    public open fun clone(): Settings = Settings(version, trackingId, tsData)

    override fun toString(): String = "Settings(version=$version, trackingId=$trackingId, tsData=$tsData)"

    public companion object
}

public typealias ManifestCapability = Value

public open class AuthInfo(
    public var serverUrl: RustAllocString,
    public var authName: RustAllocString?,
    public var authType: RustAllocString?,
    public var tsData: Value,
) {
    public open fun clone(): AuthInfo = AuthInfo(serverUrl, authName, authType, tsData)

    override fun toString(): String = "AuthInfo(serverUrl=$serverUrl, authName=$authName, authType=$authType, tsData=$tsData)"

    public companion object
}

public open class ApiOperation(
    public var id: RustAllocString,
    public var label: RustAllocString,
    public var groupName: RustAllocString,
    public var data: AuthInfo,
    public var detail: RustAllocString?,
    public var tsData: Value,
) {
    public open fun clone(): ApiOperation = ApiOperation(id, label, groupName, data, detail, tsData)

    override fun toString(): String = "ApiOperation(id=$id, label=$label, groupName=$groupName, data=$data, detail=$detail, tsData=$tsData)"

    public companion object
}

public open class Warning(
    public var type: RustAllocString,
    public var content: RustAllocString,
    public var data: Value,
) {
    public open fun clone(): Warning = Warning(type, content, data)

    override fun toString(): String = "Warning(type=$type, content=$content, data=$data)"

    public companion object
}

public open class CreateProjectResult internal constructor(
    public var projectPath: RustAllocString,
    warningsCtorArg: Vec<Warning, Global>?,
    public var shouldInvokeTeamsAgent: Boolean?,
    public var projectId: RustAllocString?,
    public var lastCommand: RustAllocString?,
    public var tsData: Value,
) {
    public var warnings: Vec<Warning, Global>? = warningsCtorArg
        internal set

    public open fun clone(): CreateProjectResult = CreateProjectResult(projectPath, warnings, shouldInvokeTeamsAgent, projectId, lastCommand, tsData)

    override fun toString(): String = "CreateProjectResult(projectPath=$projectPath, warnings=$warnings, shouldInvokeTeamsAgent=$shouldInvokeTeamsAgent, projectId=$projectId, lastCommand=$lastCommand, tsData=$tsData)"

    public companion object {
        public operator fun invoke(
            projectPath: RustAllocString,
            warnings: Vec<Warning, Global>?,
            shouldInvokeTeamsAgent: Boolean?,
            projectId: RustAllocString?,
            lastCommand: RustAllocString?,
            tsData: Value,
        ): CreateProjectResult = CreateProjectResult(
            projectPath = projectPath,
            warningsCtorArg = warnings,
            shouldInvokeTeamsAgent = shouldInvokeTeamsAgent,
            projectId = projectId,
            lastCommand = lastCommand,
            tsData = tsData,
        )
    }
}

public open class TeamsAppInputs(
    public var env: RustAllocString?,
    public var tsData: Value,
) {
    public open fun clone(): TeamsAppInputs = TeamsAppInputs(env, tsData)

    override fun toString(): String = "TeamsAppInputs(env=$env, tsData=$tsData)"

    public companion object
}
