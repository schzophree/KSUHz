plugins {
    alias(libs.plugins.agp.app) apply false
    alias(libs.plugins.kotlin) apply false
    alias(libs.plugins.compose.compiler) apply false
}

extra["androidMinSdkVersion"] = 25
extra["androidTargetSdkVersion"] = 37
extra["androidCompileSdkVersion"] = 37
extra["androidCompileSdkVersionMinor"] = 2
extra["androidBuildToolsVersion"] = "37.0.0"
extra["androidCompileNdkVersion"] = libs.versions.ndk.get()
extra["androidSourceCompatibility"] = JavaVersion.VERSION_21
extra["androidTargetCompatibility"] = JavaVersion.VERSION_21
// KSUhz versioning: follow tiann/KernelSU release numbers; override with -PKSUHZ_VERSION_NAME/-PKSUHZ_VERSION_CODE for updates.
extra["managerVersionCode"] =
    (findProperty("KSUHZ_VERSION_CODE") as String?)?.toIntOrNull() ?: 32767
extra["managerVersionName"] =
    (findProperty("KSUHZ_VERSION_NAME") as String?) ?: "v3.3.2"
