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

package com.wcaokaze.probosqis.artichoque

import kotlinx.io.Buffer
import kotlinx.io.readByteArray
import kotlin.test.Test
import kotlin.test.assertContentEquals

class SerializerTest {
   @Test
   fun serialize() {
      fun assertSerializer(value: Any?, expectedBytes: String) {
         val buffer = Buffer()
         serialize(value, buffer)

         val expectedByteArray = expectedBytes
            .chunked(2)
            .map { it.toInt(16).toByte() }
            .toByteArray()

         assertContentEquals(expectedByteArray, buffer.readByteArray())
      }

      assertSerializer(null, "00")
      assertSerializer(true, "01")
      assertSerializer(false, "02")
      assertSerializer((-1).toByte(), "03")
      assertSerializer(0.toByte(), "04")
      assertSerializer(1.toByte(), "0501")
   }
}
