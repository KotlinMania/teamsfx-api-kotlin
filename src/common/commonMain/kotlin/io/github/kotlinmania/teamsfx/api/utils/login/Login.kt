// port-lint: source utils/login.rs
package io.github.kotlinmania.teamsfx.api.utils.login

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

public val SIGNED_IN: Value = Value.Str("SignedIn")

public val SIGNED_OUT: Value = Value.Str("SignedOut")

public typealias AzureCredential = Value

public interface ITeamsFxTokenCredential {
    public fun getToken(scopes: Value, options: Value): Value
}

public open class AuthenticationWWWAuthenticateRequest internal constructor(
    public var wwwAuthenticate: RustAllocString,
    scopesCtorArg: Vec<RustAllocString, Global>?,
    public var tsData: Value,
) {
    public var scopes: Vec<RustAllocString, Global>? = scopesCtorArg
        internal set

    public open fun clone(): AuthenticationWWWAuthenticateRequest = AuthenticationWWWAuthenticateRequest(wwwAuthenticate, scopes, tsData)

    override fun toString(): String = "AuthenticationWWWAuthenticateRequest(wwwAuthenticate=$wwwAuthenticate, scopes=$scopes, tsData=$tsData)"

    public companion object {
        public operator fun invoke(
            wwwAuthenticate: RustAllocString,
            scopes: Vec<RustAllocString, Global>?,
            tsData: Value,
        ): AuthenticationWWWAuthenticateRequest = AuthenticationWWWAuthenticateRequest(
            wwwAuthenticate = wwwAuthenticate,
            scopesCtorArg = scopes,
            tsData = tsData,
        )
    }
}

/**
 * * Difference between getAccountCredential and getIdentityCredential [Node Azure Authenticate](https://docs.microsoft.com/en-us/azure/developer/javascript/core/node-sdk-azure-authenticate)
 * * You can search at [Azure JS SDK](https://docs.microsoft.com/en-us/javascript/api/overview/azure/?view=azure-node-latest) to see which credential you need.
 */
public interface AzureAccountProvider {
    public fun getIdentityCredentialAsync(showDialog: Boolean?, authenticationSessionRequest: AuthenticationWWWAuthenticateRequest?): ITeamsFxTokenCredential?

    public fun getIdentityCredential(credential: Value): ITeamsFxTokenCredential?

    public fun signout(): Boolean

    public fun switchTenant(tenantId: RustAllocString): Value

    public fun setStatusChangeMap(name: RustAllocString, statusChange: Value, immediateCall: Boolean?): Boolean

    public fun removeStatusChangeMap(name: RustAllocString): Boolean

    public fun getJsonObject(showDialog: Boolean?): MutableMap<RustAllocString, Value>?

    public fun listSubscriptions(): Vec<Value, Global>

    public fun setSubscription(subscriptionId: RustAllocString)

    public fun getAccountInfo(): MutableMap<RustAllocString, RustAllocString>?

    public fun getSelectedSubscription(triggerUI: Boolean?): Value
}

public typealias SubscriptionInfo = Value

public typealias TokenRequest = Value

public typealias LoginStatus = Value

/**
 * * Provide M365 accessToken and JSON object
 * *
 */
public interface M365TokenProvider {
    public fun getAccessToken(tokenRequest: Value): Value

    public fun getJsonObject(tokenRequest: Value, tenantId: RustAllocString?): Value

    public fun getStatus(tokenRequest: Value): Value

    public fun signout(): Boolean

    public fun switchTenant(tenantId: RustAllocString): Value

    public fun setStatusChangeMap(name: RustAllocString, tokenRequest: Value, statusChange: Value, immediateCall: Boolean?): Value

    public fun removeStatusChangeMap(name: RustAllocString): Value
}

public typealias TokenProvider = Value

public open class BasicLogin(
    @set:kotlin.jvm.JvmName("assignStatusChangeMapField") public var statusChangeMap: Value,
    public var selfRef: Value,
) {
    public open fun clone(): BasicLogin = BasicLogin(statusChangeMap, selfRef)

    override fun toString(): String = "BasicLogin(statusChangeMap=$statusChangeMap, selfRef=$selfRef)"

    public open fun setStatusChangeMap(name: Value, tokenRequest: Value, statusChange: Value, immediateCall: Value): Value {
        var immediateCall1 = immediateCall
        if (isNull(immediateCall1)) {
            immediateCall1 = Value.from(Value.Bool(true))
        }
        this.statusChangeMap.set(name, statusChange)
        if (immediateCall1.asBool() == true) {
            val loginStatusRes: Value = this.getStatus(tokenRequest)
            if (isTrue(loginStatusRes.isOk())) {
                statusChange(getValue(getValue(loginStatusRes, Value.Str("value")), Value.Str("status")), getValue(getValue(loginStatusRes, Value.Str("value")), Value.Str("token")), getValue(getValue(loginStatusRes, Value.Str("value")), Value.Str("accountInfo")))
            }
        }
        return ok(Value.Bool(true))
    }

    public open fun removeStatusChangeMap(name: Value): Value {
        this.statusChangeMap.delete(name)
        return Promise.resolve(ok(Value.Bool(true)))
    }

    public open fun getStatus(tokenRequest: Value): Value = invokeMethod(this.selfRef, "getStatus", listOf(Value.from(tokenRequest)))

    public open fun notifyStatus(tokenRequest: Value): Value {
        val loginStatusRes: Value = this.getStatus(tokenRequest)
        if (isTrue(loginStatusRes.isOk())) {
            for (entry in iterValues((this.statusChangeMap.entries()))) {
                getValue(entry, Value.Int(1L))(getValue(getValue(loginStatusRes, Value.Str("value")), Value.Str("status")), getValue(getValue(loginStatusRes, Value.Str("value")), Value.Str("token")), getValue(getValue(loginStatusRes, Value.Str("value")), Value.Str("accountInfo")))
            }
        }
        return Value.Null
    }

    public companion object {
        public fun newInstance(args: List<Value>): BasicLogin = BasicLogin(statusChangeMap = Value.mapNew(), selfRef = Value.Null)

        public fun new(args: List<Value>): Value {
            val instance = BasicLogin.newInstance(args)
            val inv =
                { m: Value, a: Value ->
                    when (m.toJsString()) {
                        "setStatusChangeMap" -> Value.from(instance.setStatusChangeMap(getValue(a, Value.Int(0L)), getValue(a, Value.Int(1L)), getValue(a, Value.Int(2L)), getValue(a, Value.Int(3L))))
                        "removeStatusChangeMap" -> Value.from(instance.removeStatusChangeMap(getValue(a, Value.Int(0L))))
                        "getStatus" -> Value.from(instance.getStatus(getValue(a, Value.Int(0L))))
                        "notifyStatus" -> Value.from(instance.notifyStatus(getValue(a, Value.Int(0L))))
                        else -> Value.Null
                    }
                }
            val get =
                { k: Value ->
                    when (k.toJsString()) {
                        "statusChangeMap" -> instance.statusChangeMap.clone()
                        else -> Value.Null
                    }
                }
            val set =
                { k: Value, v: Value ->
                    when (k.toJsString()) {
                        "statusChangeMap" -> {
                            instance.statusChangeMap = v
                        }
                        "__self" -> {
                            instance.selfRef = v
                        }
                        else -> {}
                    }
                }
            return makeTsObject(instance, inv, get, set)
        }
    }
}
