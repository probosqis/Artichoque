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

      assertSerializer(-                  1L, "14")
      assertSerializer(                   0L, "15")
      assertSerializer(                   1L, "16")
      assertSerializer(                   2L, "17")
      assertSerializer(                   3L, "1803")
      assertSerializer(-                  2L, "18fe")
      assertSerializer(                 127L, "187f")
      assertSerializer(-                128L, "1880")
      assertSerializer(                 128L, "190080")
      assertSerializer(-                129L, "19ff7f")
      assertSerializer(               32767L, "197fff")
      assertSerializer(-              32768L, "198000")
      assertSerializer(               32768L, "1a008000")
      assertSerializer(-              32769L, "1aff7fff")
      assertSerializer(             8388607L, "1a7fffff")
      assertSerializer(-            8388608L, "1a800000")
      assertSerializer(             8388608L, "1b00800000")
      assertSerializer(-            8388609L, "1bff7fffff")
      assertSerializer(          2147483647L, "1b7fffffff")
      assertSerializer(-         2147483648L, "1b80000000")
      assertSerializer(          2147483648L, "1c0080000000")
      assertSerializer(-         2147483649L, "1cff7fffffff")
      assertSerializer(        549755813887L, "1c7fffffffff")
      assertSerializer(-       549755813888L, "1c8000000000")
      assertSerializer(        549755813888L, "1d008000000000")
      assertSerializer(-       549755813889L, "1dff7fffffffff")
      assertSerializer(     140737488355327L, "1d7fffffffffff")
      assertSerializer(-    140737488355328L, "1d800000000000")
      assertSerializer(     140737488355328L, "1e00800000000000")
      assertSerializer(-    140737488355329L, "1eff7fffffffffff")
      assertSerializer(   36028797018963967L, "1e7fffffffffffff")
      assertSerializer(-  36028797018963968L, "1e80000000000000")
      assertSerializer(   36028797018963968L, "1f0080000000000000")
      assertSerializer(-  36028797018963969L, "1fff7fffffffffffff")
      assertSerializer( 9223372036854775807L, "1f7fffffffffffffff")
      assertSerializer(       Long.MIN_VALUE, "1f8000000000000000")

      assertSerializer(                  -1.0f, "20")
      assertSerializer(                   0.0f, "21")
      assertSerializer(                   1.0f, "22")
      assertSerializer(                   2.0f, "2340000000")
      assertSerializer(Float.        MIN_VALUE, "2300000001")
      assertSerializer(Float.        MAX_VALUE, "237f7fffff")
      assertSerializer(Float.POSITIVE_INFINITY, "237f800000")

      assertSerializer(                    -1.0, "24")
      assertSerializer(                     0.0, "25")
      assertSerializer(                     1.0, "26")
      assertSerializer(                     2.0, "274000000000000000")
      assertSerializer(Double.        MIN_VALUE, "270000000000000001")
      assertSerializer(Double.        MAX_VALUE, "277fefffffffffffff")
      assertSerializer(Double.POSITIVE_INFINITY, "277ff0000000000000")

      assertSerializer('\u0000', "2800")
      assertSerializer('\u00ff', "28ff")
      assertSerializer('\u0100', "290100")
      assertSerializer('\uffff', "29ffff")

      assertSerializer(  0.toUByte(), "2a")
      assertSerializer(  1.toUByte(), "2b01")
      assertSerializer(255.toUByte(), "2bff")

      assertSerializer(    0.toUShort(), "2c")
      assertSerializer(    1.toUShort(), "2d01")
      assertSerializer(  255.toUShort(), "2dff")
      assertSerializer(  256.toUShort(), "2e0100")
      assertSerializer(65535.toUShort(), "2effff")

      assertSerializer(         0.toUInt(), "2f")
      assertSerializer(         1.toUInt(), "30")
      assertSerializer(         2.toUInt(), "3102")
      assertSerializer(       255.toUInt(), "31ff")
      assertSerializer(       256.toUInt(), "320100")
      assertSerializer(     65535.toUInt(), "32ffff")
      assertSerializer(     65536.toUInt(), "33010000")
      assertSerializer(  16777215.toUInt(), "33ffffff")
      assertSerializer(  16777216.toUInt(), "3401000000")
      assertSerializer(4294967295.toUInt(), "34ffffffff")

      assertSerializer(                0.toULong(), "35")
      assertSerializer(                1.toULong(), "36")
      assertSerializer(                2.toULong(), "3702")
      assertSerializer(              255.toULong(), "37ff")
      assertSerializer(              256.toULong(), "380100")
      assertSerializer(            65535.toULong(), "38ffff")
      assertSerializer(            65536.toULong(), "39010000")
      assertSerializer(         16777215.toULong(), "39ffffff")
      assertSerializer(         16777216.toULong(), "3a01000000")
      assertSerializer(       4294967295.toULong(), "3affffffff")
      assertSerializer(       4294967296.toULong(), "3b0100000000")
      assertSerializer(    1099511627775.toULong(), "3bffffffffff")
      assertSerializer(    1099511627776.toULong(), "3c010000000000")
      assertSerializer(  281474976710655.toULong(), "3cffffffffffff")
      assertSerializer(  281474976710656.toULong(), "3d01000000000000")
      assertSerializer(72057594037927935.toULong(), "3dffffffffffffff")
      assertSerializer(72057594037927936.toULong(), "3e0100000000000000")
      assertSerializer(ULong.            MAX_VALUE, "3effffffffffffffff")

      assertSerializer(booleanArrayOf(), "3f")
      assertSerializer(booleanArrayOf(true), "400180")
      assertSerializer(
         booleanArrayOf(true, false, true, true, false, true, false, true),
         "4008b5"
      )
      assertSerializer(
         booleanArrayOf(true, false, true, true, false, true, false, true, false),
         "4009b500"
      )
      assertSerializer(
         BooleanArray(255) { false },
         "40ff" + "00".repeat(32)
      )
      assertSerializer(
         BooleanArray(256) { false },
         "410100" + "00".repeat(32)
      )
   }
}
