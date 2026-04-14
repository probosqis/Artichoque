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
   private fun assertDeserializer(expected: Any?, vararg serializedBytes: Byte) {
      val buffer = Buffer()
      for (b in serializedBytes) {
         buffer.writeByte(b)
      }

      val actual = deserialize(buffer)
      assertEquals(expected, actual)
   }

   @Test
   fun deserializer_null() {
      assertDeserializer(null, 0x00)
   }

   @Test
   fun deserializer_true() {
      assertDeserializer(true, 0x01)
   }

   @Test
   fun deserializer_false() {
      assertDeserializer(false, 0x02)
   }

   @Test
   fun deserializer_byte_minus1() {
      assertDeserializer((-1).toByte(), 0x03)
   }

   @Test
   fun deserializer_byte_0() {
      assertDeserializer(0.toByte(), 0x04)
   }

   @Test
   fun deserializer_byte() {
      assertDeserializer(1.toByte(), 0x05, 0x01)
   }
}
