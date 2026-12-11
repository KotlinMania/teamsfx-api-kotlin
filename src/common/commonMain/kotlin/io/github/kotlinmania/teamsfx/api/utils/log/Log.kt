// port-lint: source utils/log.rs
package io.github.kotlinmania.teamsfx.api.utils.log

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

public val LOG_LEVEL: Value =
    run {
        val m = Value.mapNew()
        setValue(m, Value.Str("Debug"), Value.Int(1L))
        setValue(m, Value.Str("1"), Value.Str("Debug"))
        setValue(m, Value.Str("Verbose"), Value.Int(2L))
        setValue(m, Value.Str("2"), Value.Str("Verbose"))
        setValue(m, Value.Str("Info"), Value.Int(3L))
        setValue(m, Value.Str("3"), Value.Str("Info"))
        setValue(m, Value.Str("Warning"), Value.Int(4L))
        setValue(m, Value.Str("4"), Value.Str("Warning"))
        setValue(m, Value.Str("Error"), Value.Int(5L))
        setValue(m, Value.Str("5"), Value.Str("Error"))
        m
    }

public interface LogProvider {
    public fun log(logLevel: Value, message: RustAllocString)

    public fun verbose(message: RustAllocString)

    public fun debug(message: RustAllocString)

    public fun info(message: RustAllocString)

    public fun warning(message: RustAllocString)

    public fun error(message: RustAllocString)

    public fun logInFile(logLevel: Value, message: RustAllocString)

    public fun getLogFilePath(): RustAllocString
}

public val COLORS: Value =
    run {
        val m = Value.mapNew()
        setValue(m, Value.Str("BRIGHT_WHITE"), Value.Int(0L))
        setValue(m, Value.Str("0"), Value.Str("BRIGHT_WHITE"))
        setValue(m, Value.Str("WHITE"), Value.Int(1L))
        setValue(m, Value.Str("1"), Value.Str("WHITE"))
        setValue(m, Value.Str("BRIGHT_MAGENTA"), Value.Int(2L))
        setValue(m, Value.Str("2"), Value.Str("BRIGHT_MAGENTA"))
        setValue(m, Value.Str("BRIGHT_GREEN"), Value.Int(3L))
        setValue(m, Value.Str("3"), Value.Str("BRIGHT_GREEN"))
        setValue(m, Value.Str("BRIGHT_YELLOW"), Value.Int(4L))
        setValue(m, Value.Str("4"), Value.Str("BRIGHT_YELLOW"))
        setValue(m, Value.Str("BRIGHT_RED"), Value.Int(5L))
        setValue(m, Value.Str("5"), Value.Str("BRIGHT_RED"))
        setValue(m, Value.Str("BRIGHT_CYAN"), Value.Int(6L))
        setValue(m, Value.Str("6"), Value.Str("BRIGHT_CYAN"))
        m
    }
