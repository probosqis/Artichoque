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
import kotlin.test.Test
import kotlin.test.assertEquals

class DeserializerTest {
   @Test
   fun deserializer() {
      fun assertDeserializer(expected: Any?, serializedBytes: String) {
         val buffer = Buffer()
         serializedBytes
            .chunked(2)
            .map { it.toInt(16).toByte() }
            .forEach(buffer::writeByte)

         val actual = deserialize(buffer)
         assertEquals(expected, actual)
      }

      assertDeserializer(null, "00")

      assertDeserializer(true,  "01")
      assertDeserializer(false, "02")

      assertDeserializer((-  1).toByte(), "03")
      assertDeserializer((   0).toByte(), "04")
      assertDeserializer((   1).toByte(), "0501")
      assertDeserializer((-  2).toByte(), "05fe")
      assertDeserializer((-128).toByte(), "0580")
      assertDeserializer(( 127).toByte(), "057f")

      assertDeserializer((     0).toShort(), "06")
      assertDeserializer((     1).toShort(), "0701")
      assertDeserializer((-    1).toShort(), "07ff")
      assertDeserializer((   127).toShort(), "077f")
      assertDeserializer((-  128).toShort(), "0780")
      assertDeserializer((   128).toShort(), "080080")
      assertDeserializer((-  129).toShort(), "08ff7f")
      assertDeserializer(( 32767).toShort(), "087fff")
      assertDeserializer((-32768).toShort(), "088000")
   }
}
