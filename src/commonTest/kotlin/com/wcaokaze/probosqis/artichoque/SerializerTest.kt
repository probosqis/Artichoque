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
import kotlin.test.assertEquals

class SerializerTest {
   @Test
   fun serialize() {
      fun assertSerializer(value: Any?, expectedBytes: String) {
         val buffer = Buffer()
         serialize(value, buffer)

         assertEquals(
            expectedBytes,
            buffer.readByteArray().toHexString()
         )
      }

      assertSerializer(null, "00")

      assertSerializer(true,  "01")
      assertSerializer(false, "02")

      assertSerializer((-  1).toByte(), "03")
      assertSerializer((   0).toByte(), "04")
      assertSerializer((   1).toByte(), "0501")
      assertSerializer((-  2).toByte(), "05fe")
      assertSerializer((-128).toByte(), "0580")
      assertSerializer(( 127).toByte(), "057f")

      assertSerializer((     0).toShort(), "06")
      assertSerializer((     1).toShort(), "0701")
      assertSerializer((-    1).toShort(), "07ff")
      assertSerializer((   127).toShort(), "077f")
      assertSerializer((-  128).toShort(), "0780")
      assertSerializer((   128).toShort(), "080080")
      assertSerializer((-  129).toShort(), "08ff7f")
      assertSerializer(( 32767).toShort(), "087fff")
      assertSerializer((-32768).toShort(), "088000")

      assertSerializer(-         1, "09")
      assertSerializer(          0, "0a")
      assertSerializer(          1, "0b")
      assertSerializer(          2, "0c")
      assertSerializer(          3, "0d")
      assertSerializer(          4, "0e")
      assertSerializer(          5, "0f")
      assertSerializer(          6, "1006")
      assertSerializer(-         2, "10fe")
      assertSerializer(        127, "107f")
      assertSerializer(-       128, "1080")
      assertSerializer(        128, "110080")
      assertSerializer(-       129, "11ff7f")
      assertSerializer(      32767, "117fff")
      assertSerializer(-     32768, "118000")
      assertSerializer(      32768, "12008000")
      assertSerializer(-     32769, "12ff7fff")
      assertSerializer(    8388607, "127fffff")
      assertSerializer(-   8388608, "12800000")
      assertSerializer(    8388608, "1300800000")
      assertSerializer(-   8388609, "13ff7fffff")
      assertSerializer( 2147483647, "137fffffff")
      assertSerializer(-2147483648, "1380000000")
   }
}
