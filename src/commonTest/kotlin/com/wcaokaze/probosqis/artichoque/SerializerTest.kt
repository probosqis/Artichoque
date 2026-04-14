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
   private fun assertSerializer(value: Any?, vararg expectedBytes: Byte) {
      val buffer = Buffer()
      serialize(value, buffer)

      assertContentEquals(
         expectedBytes,
         buffer.readByteArray()
      )
   }

   @Test
   fun serialize_null() {
      assertSerializer(null, 0x00)
   }

   @Test
   fun serialize_true() {
      assertSerializer(true, 0x01)
   }

   @Test
   fun serialize_false() {
      assertSerializer(false, 0x02)
   }

   @Test
   fun serialize_byte_minus1() {
      assertSerializer((-1).toByte(), 0x03)
   }

   @Test
   fun serialize_byte_0() {
      assertSerializer(0.toByte(), 0x04)
   }

   @Test
   fun serialize_byte() {
      assertSerializer(1.toByte(), 0x05, 0x01)
   }
}
