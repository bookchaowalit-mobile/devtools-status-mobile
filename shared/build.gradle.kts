plugins { kotlin("multiplatform") }

kotlin {
    // JVM target: runs the commonTest suite on any machine and is consumable
    // by an Android app module (androidJvm resolves the jvm variant).
    jvm()
    // Apple targets compile only on macOS hosts; Gradle skips them elsewhere.
    listOf(iosX64(), iosArm64(), iosSimulatorArm64()).forEach {
        it.binaries.framework { baseName = "shared"; isStatic = true }
    }
    sourceSets {
        commonTest.dependencies {
            implementation(kotlin("test"))
        }
    }
}

// Gradle prints no number of tests by itself: say it in the log, so a run with no tests is visible.
tasks.withType<AbstractTestTask>().configureEach {
    addTestListener(object : TestListener {
        override fun beforeSuite(suite: TestDescriptor) {}
        override fun beforeTest(testDescriptor: TestDescriptor) {}
        override fun afterTest(testDescriptor: TestDescriptor, result: TestResult) {}
        override fun afterSuite(suite: TestDescriptor, result: TestResult) {
            if (suite.parent == null) {
                println("$path: ${result.testCount} tests, ${result.successfulTestCount} passed, " +
                    "${result.failedTestCount} failed, ${result.skippedTestCount} skipped")
            }
        }
    })
}
