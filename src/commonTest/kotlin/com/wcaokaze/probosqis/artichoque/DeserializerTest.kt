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

      assertDeserializer(-         1, "09")
      assertDeserializer(          0, "0a")
      assertDeserializer(          1, "0b")
      assertDeserializer(          2, "0c")
      assertDeserializer(          3, "0d")
      assertDeserializer(          4, "0e")
      assertDeserializer(          5, "0f")
      assertDeserializer(          6, "1006")
      assertDeserializer(-         2, "10fe")
      assertDeserializer(        127, "107f")
      assertDeserializer(-       128, "1080")
      assertDeserializer(        128, "110080")
      assertDeserializer(-       129, "11ff7f")
      assertDeserializer(      32767, "117fff")
      assertDeserializer(-     32768, "118000")
      assertDeserializer(      32768, "12008000")
      assertDeserializer(-     32769, "12ff7fff")
      assertDeserializer(    8388607, "127fffff")
      assertDeserializer(-   8388608, "12800000")
      assertDeserializer(    8388608, "1300800000")
      assertDeserializer(-   8388609, "13ff7fffff")
      assertDeserializer( 2147483647, "137fffffff")
      assertDeserializer(-2147483648, "1380000000")

      assertDeserializer(-                  1L, "14")
      assertDeserializer(                   0L, "15")
      assertDeserializer(                   1L, "16")
      assertDeserializer(                   2L, "17")
      assertDeserializer(                   3L, "1803")
      assertDeserializer(-                  2L, "18fe")
      assertDeserializer(                 127L, "187f")
      assertDeserializer(-                128L, "1880")
      assertDeserializer(                 128L, "190080")
      assertDeserializer(-                129L, "19ff7f")
      assertDeserializer(               32767L, "197fff")
      assertDeserializer(-              32768L, "198000")
      assertDeserializer(               32768L, "1a008000")
      assertDeserializer(-              32769L, "1aff7fff")
      assertDeserializer(             8388607L, "1a7fffff")
      assertDeserializer(-            8388608L, "1a800000")
      assertDeserializer(             8388608L, "1b00800000")
      assertDeserializer(-            8388609L, "1bff7fffff")
      assertDeserializer(          2147483647L, "1b7fffffff")
      assertDeserializer(-         2147483648L, "1b80000000")
      assertDeserializer(          2147483648L, "1c0080000000")
      assertDeserializer(-         2147483649L, "1cff7fffffff")
      assertDeserializer(        549755813887L, "1c7fffffffff")
      assertDeserializer(-       549755813888L, "1c8000000000")
      assertDeserializer(        549755813888L, "1d008000000000")
      assertDeserializer(-       549755813889L, "1dff7fffffffff")
      assertDeserializer(     140737488355327L, "1d7fffffffffff")
      assertDeserializer(-    140737488355328L, "1d800000000000")
      assertDeserializer(     140737488355328L, "1e00800000000000")
      assertDeserializer(-    140737488355329L, "1eff7fffffffffff")
      assertDeserializer(   36028797018963967L, "1e7fffffffffffff")
      assertDeserializer(-  36028797018963968L, "1e80000000000000")
      assertDeserializer(   36028797018963968L, "1f0080000000000000")
      assertDeserializer(-  36028797018963969L, "1fff7fffffffffffff")
      assertDeserializer( 9223372036854775807L, "1f7fffffffffffffff")
      assertDeserializer(       Long.MIN_VALUE, "1f8000000000000000")

      assertDeserializer(                  -1.0f, "20")
      assertDeserializer(                   0.0f, "21")
      assertDeserializer(                   1.0f, "22")
      assertDeserializer(                   2.0f, "2340000000")
      assertDeserializer(Float.        MIN_VALUE, "2300000001")
      assertDeserializer(Float.        MAX_VALUE, "237f7fffff")
      assertDeserializer(Float.POSITIVE_INFINITY, "237f800000")

      assertDeserializer(                    -1.0, "24")
      assertDeserializer(                     0.0, "25")
      assertDeserializer(                     1.0, "26")
      assertDeserializer(                     2.0, "274000000000000000")
      assertDeserializer(Double.        MIN_VALUE, "270000000000000001")
      assertDeserializer(Double.        MAX_VALUE, "277fefffffffffffff")
      assertDeserializer(Double.POSITIVE_INFINITY, "277ff0000000000000")

      assertDeserializer('\u0000', "2800")
      assertDeserializer('\u00ff', "28ff")
      assertDeserializer('\u0100', "290100")
      assertDeserializer('\uffff', "29ffff")

      assertDeserializer(  0.toUByte(), "2a")
      assertDeserializer(  1.toUByte(), "2b01")
      assertDeserializer(255.toUByte(), "2bff")

      assertDeserializer(    0.toUShort(), "2c")
      assertDeserializer(    1.toUShort(), "2d01")
      assertDeserializer(  255.toUShort(), "2dff")
      assertDeserializer(  256.toUShort(), "2e0100")
      assertDeserializer(65535.toUShort(), "2effff")
   }
}
