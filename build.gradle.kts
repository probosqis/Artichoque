/*
 * Copyright 2026 wcaokaze
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

plugins {
   alias(libs.plugins.kotlin.multiplatform)

   alias(libs.plugins.android.library)
   alias(libs.plugins.kotlin.parcelize)

   alias(libs.plugins.compose.jb)
   alias(libs.plugins.compose.compiler)
}

kotlin {
   androidTarget()
   jvm("desktop")

   jvmToolchain(17)

   compilerOptions {
      freeCompilerArgs.add("-Xexpect-actual-classes")
   }

   sourceSets {
      commonMain.dependencies {
         implementation(libs.kotlinx.io)
         implementation(compose.runtime)
      }

      commonTest.dependencies {
         implementation(libs.kotlin.test.junit)
      }

      create("jvmAndroidMain") {
         dependsOn(commonMain.get())

         dependencies {
         }
      }

      create("jvmAndroidTest") {
         dependsOn(commonTest.get())

         dependencies {
         }
      }

      androidMain {
         dependsOn(named("jvmAndroidMain").get())

         dependencies {
         }
      }

      androidUnitTest {
         dependsOn(named("jvmAndroidTest").get())

         dependencies {
            implementation(libs.robolectric)
         }
      }

      named("desktopMain") {
         dependsOn(named("jvmAndroidMain").get())

         dependencies {
         }
      }

      named("desktopTest") {
         dependsOn(named("jvmAndroidTest").get())

         dependencies {
            implementation(compose.desktop.uiTestJUnit4)
            implementation(compose.desktop.currentOs)
         }
      }
   }
}

android {
   namespace = "com.wcaokaze.probosqis.artichoque"

   compileSdk = 35

   defaultConfig {
      minSdk = 21
   }

   testOptions {
      unitTests {
         isIncludeAndroidResources = true
      }
   }
}
