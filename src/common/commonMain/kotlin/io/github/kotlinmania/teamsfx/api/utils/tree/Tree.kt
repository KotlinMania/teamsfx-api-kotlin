// port-lint: source utils/tree.rs
package io.github.kotlinmania.teamsfx.api.utils.tree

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

public open class TreeItem internal constructor(
    public var commandId: RustAllocString,
    public var label: RustAllocString,
    public var callback: Value,
    public var parent: Value,
    public var contextValue: RustAllocString?,
    public var icon: RustAllocString?,
    subTreeItemsCtorArg: Vec<Value, Global>?,
    public var tooltip: Value,
    public var description: RustAllocString?,
    public var isCustom: Boolean?,
    public var expanded: Boolean?,
) {
    public var subTreeItems: Vec<Value, Global>? = subTreeItemsCtorArg
        internal set

    public open fun clone(): TreeItem = TreeItem(commandId, label, callback, parent, contextValue, icon, subTreeItems, tooltip, description, isCustom, expanded)

    override fun toString(): String = "TreeItem(commandId=$commandId, label=$label, callback=$callback, parent=$parent, contextValue=$contextValue, icon=$icon, subTreeItems=$subTreeItems, tooltip=$tooltip, description=$description, isCustom=$isCustom, expanded=$expanded)"

    public companion object {
        public operator fun invoke(
            commandId: RustAllocString,
            label: RustAllocString,
            callback: Value,
            parent: Value,
            contextValue: RustAllocString?,
            icon: RustAllocString?,
            subTreeItems: Vec<Value, Global>?,
            tooltip: Value,
            description: RustAllocString?,
            isCustom: Boolean?,
            expanded: Boolean?,
        ): TreeItem = TreeItem(
            commandId = commandId,
            label = label,
            callback = callback,
            parent = parent,
            contextValue = contextValue,
            icon = icon,
            subTreeItemsCtorArg = subTreeItems,
            tooltip = tooltip,
            description = description,
            isCustom = isCustom,
            expanded = expanded,
        )
    }
}

public open class TreeProvider(
    public var refresh: Value,
    public var add: Value,
    public var remove: Value,
) {
    public open fun clone(): TreeProvider = TreeProvider(refresh, add, remove)

    override fun toString(): String = "TreeProvider(refresh=$refresh, add=$add, remove=$remove)"

    public companion object
}

public val TREE_CATEGORY: Value =
    run {
        val m = Value.mapNew()
        setValue(m, Value.Str("GettingStarted"), Value.Int(0L))
        setValue(m, Value.Str("0"), Value.Str("GettingStarted"))
        setValue(m, Value.Str("Account"), Value.Int(1L))
        setValue(m, Value.Str("1"), Value.Str("Account"))
        setValue(m, Value.Str("Feedback"), Value.Int(2L))
        setValue(m, Value.Str("2"), Value.Str("Feedback"))
        setValue(m, Value.Str("Project"), Value.Int(3L))
        setValue(m, Value.Str("3"), Value.Str("Project"))
        setValue(m, Value.Str("Provision"), Value.Int(4L))
        setValue(m, Value.Str("4"), Value.Str("Provision"))
        setValue(m, Value.Str("Environment"), Value.Int(5L))
        setValue(m, Value.Str("5"), Value.Str("Environment"))
        m
    }
