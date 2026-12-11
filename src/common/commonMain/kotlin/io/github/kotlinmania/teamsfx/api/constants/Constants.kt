// port-lint: source constants.rs
package io.github.kotlinmania.teamsfx.api.constants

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

public val CONFIG_FOLDER_NAME: Value = Value.Str("fx")

public val APP_PACKAGE_FOLDER_NAME: Value = Value.Str("appPackage")

public val BUILD_FOLDER_NAME: Value = Value.Str("build")

public val RESPONSE_TEMPLATES_FOLDER_NAME: Value = Value.Str("responseTemplates")

public val TEMPLATE_FOLDER_NAME: Value = Value.Str("templates")

public val PRODUCT_NAME: Value = Value.Str("teamsfx")

public val AUTO_GENERATED_README: Value = Value.Str("README-auto-generated.md")

public val DEFAULT_README: Value = Value.Str("README.md")

public val SETTINGS_FOLDER_NAME: Value = Value.Str("teamsfx")

public val MANIFEST_TEMPLATE_FILE_NAME: Value = Value.Str("manifest.json")

public val DEFAULT_API_SPEC_FOLDER_NAME: Value = Value.Str("apiSpecificationFile")

public val DEFAULT_API_SPEC_YAML_FILE_NAME: Value = Value.Str("openapi.yaml")

public val DEFAULT_API_SPEC_JSON_FILE_NAME: Value = Value.Str("openapi.json")

public val DEFAULT_PLUGIN_MANIFEST_FILE_NAME: Value = Value.Str("ai-plugin.json")

public val PLATFORM: Value =
    run {
        val m = Value.mapNew()
        setValue(m, Value.Str("VSCode"), Value.Str("vsc"))
        setValue(m, Value.Str("CLI"), Value.Str("cli"))
        setValue(m, Value.Str("VS"), Value.Str("vs"))
        setValue(m, Value.Str("CLI_HELP"), Value.Str("cli_help"))
        m
    }

public val STATIC_PLATFORMS: Value = Value.arrayFrom(listOf(Value.from(getValue(PLATFORM, Value.Str("CLI_HELP")))))

public val DYNAMIC_PLATFORMS: Value = Value.arrayFrom(listOf(Value.from(getValue(PLATFORM, Value.Str("VSCode"))), Value.from(getValue(PLATFORM, Value.Str("CLI"))), Value.from(getValue(PLATFORM, Value.Str("VS")))))

public val CLI_PLATFORMS: Value = Value.arrayFrom(listOf(Value.from(getValue(PLATFORM, Value.Str("CLI"))), Value.from(getValue(PLATFORM, Value.Str("CLI_HELP")))))

public val VS_CODE_ENV: Value =
    run {
        val m = Value.mapNew()
        setValue(m, Value.Str("local"), Value.Str("local"))
        setValue(m, Value.Str("codespaceBrowser"), Value.Str("codespaceBrowser"))
        setValue(m, Value.Str("codespaceVsCode"), Value.Str("codespaceVsCode"))
        setValue(m, Value.Str("remote"), Value.Str("remote"))
        m
    }

public val STAGE: Value =
    run {
        val m = Value.mapNew()
        setValue(m, Value.Str("create"), Value.Str("create"))
        setValue(m, Value.Str("createTdp"), Value.Str("createTdp"))
        setValue(m, Value.Str("build"), Value.Str("build"))
        setValue(m, Value.Str("debug"), Value.Str("debug"))
        setValue(m, Value.Str("provision"), Value.Str("provision"))
        setValue(m, Value.Str("deploy"), Value.Str("deploy"))
        setValue(m, Value.Str("package"), Value.Str("package"))
        setValue(m, Value.Str("publish"), Value.Str("publish"))
        setValue(m, Value.Str("share"), Value.Str("share"))
        setValue(m, Value.Str("shareRemove"), Value.Str("shareRemove"))
        setValue(m, Value.Str("createEnv"), Value.Str("createEnv"))
        setValue(m, Value.Str("listEnv"), Value.Str("listEnv"))
        setValue(m, Value.Str("removeEnv"), Value.Str("removeEnv"))
        setValue(m, Value.Str("switchEnv"), Value.Str("switchEnv"))
        setValue(m, Value.Str("userTask"), Value.Str("userTask"))
        setValue(m, Value.Str("update"), Value.Str("update"))
        setValue(m, Value.Str("grantPermission"), Value.Str("grantPermission"))
        setValue(m, Value.Str("checkPermission"), Value.Str("checkPermission"))
        setValue(m, Value.Str("listCollaborator"), Value.Str("listCollaborator"))
        setValue(m, Value.Str("getQuestions"), Value.Str("getQuestions"))
        setValue(m, Value.Str("getProjectConfig"), Value.Str("getProjectConfig"))
        setValue(m, Value.Str("addFeature"), Value.Str("addFeature"))
        setValue(m, Value.Str("addWebpart"), Value.Str("addWebpart"))
        setValue(m, Value.Str("addResource"), Value.Str("addResource"))
        setValue(m, Value.Str("addCapability"), Value.Str("addCapability"))
        setValue(m, Value.Str("addCiCdFlow"), Value.Str("addCiCdFlow"))
        setValue(m, Value.Str("deployAad"), Value.Str("deployAad"))
        setValue(m, Value.Str("buildAad"), Value.Str("buildAad"))
        setValue(m, Value.Str("ConvertAadToNewSchema"), Value.Str("convertAadToNewSchema"))
        setValue(m, Value.Str("deployTeams"), Value.Str("deployTeams"))
        setValue(m, Value.Str("initDebug"), Value.Str("initDebug"))
        setValue(m, Value.Str("initInfra"), Value.Str("initInfra"))
        setValue(m, Value.Str("publishInDeveloperPortal"), Value.Str("publishInDeveloperPortal"))
        setValue(m, Value.Str("validateApplication"), Value.Str("validateApplication"))
        setValue(m, Value.Str("createAppPackage"), Value.Str("createAppPackage"))
        setValue(m, Value.Str("previewWithManifest"), Value.Str("previewWithManifest"))
        setValue(m, Value.Str("copilotPluginAddAPI"), Value.Str("copilotPluginAddAPI"))
        setValue(m, Value.Str("syncManifest"), Value.Str("syncManifest"))
        setValue(m, Value.Str("addPlugin"), Value.Str("addPlugin"))
        setValue(m, Value.Str("metaOSExtendToDA"), Value.Str("metaOSExtendToDA"))
        setValue(m, Value.Str("RegeneratePlugin"), Value.Str("regeneratePlugin"))
        setValue(m, Value.Str("kiotaRegenerate"), Value.Str("kiotaRegenerate"))
        setValue(m, Value.Str("addAuthAction"), Value.Str("addAuthAction"))
        setValue(m, Value.Str("addKnowledge"), Value.Str("addKnowledge"))
        setValue(m, Value.Str("addSkill"), Value.Str("addSkill"))
        setValue(m, Value.Str("setSensitivityLabel"), Value.Str("setSensitivityLabel"))
        setValue(m, Value.Str("installApp"), Value.Str("installApp"))
        setValue(m, Value.Str("updateActionWithMCP"), Value.Str("updateActionWithMCP"))
        m
    }

public val TELEMETRY_EVENT: Value =
    run {
        val m = Value.mapNew()
        setValue(m, Value.Str("askQuestion"), Value.Str("askQuestion"))
        m
    }

public val TELEMETRY_PROPERTY: Value =
    run {
        val m = Value.mapNew()
        setValue(m, Value.Str("answerType"), Value.Str("answerType"))
        setValue(m, Value.Str("question"), Value.Str("question"))
        setValue(m, Value.Str("answer"), Value.Str("answer"))
        setValue(m, Value.Str("platform"), Value.Str("platform"))
        setValue(m, Value.Str("stage"), Value.Str("stage"))
        m
    }

public val CORE_CALLBACK_EVENT: Value =
    run {
        val m = Value.mapNew()
        setValue(m, Value.Str("lock"), Value.Str("lock"))
        setValue(m, Value.Str("unlock"), Value.Str("unlock"))
        m
    }
