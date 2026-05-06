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
import kotlin.test.assertContentEquals
import kotlin.test.assertEquals
import kotlin.test.assertIs

class DeserializerTest {
   private inline fun <reified T> assertDeserializer(expected: Any?, serializedBytes: String) {
      val buffer = Buffer()
      serializedBytes
         .chunked(2)
         .map { it.toInt(16).toByte() }
         .forEach(buffer::writeByte)

      val actual = deserialize(buffer)
      assertIs<T>(actual)

      when (expected) {
         is BooleanArray -> assertContentEquals(expected, actual as BooleanArray)
         else -> assertEquals(expected, actual)
      }
   }

   @Test
   fun deserializer() {
      assertDeserializer<Nothing?>(null, "00")

      assertDeserializer<Boolean>(true,  "01")
      assertDeserializer<Boolean>(false, "02")

      assertDeserializer<Byte>((-  1).toByte(), "03")
      assertDeserializer<Byte>((   0).toByte(), "04")
      assertDeserializer<Byte>((   1).toByte(), "0501")
      assertDeserializer<Byte>((-  2).toByte(), "05fe")
      assertDeserializer<Byte>((-128).toByte(), "0580")
      assertDeserializer<Byte>(( 127).toByte(), "057f")

      assertDeserializer<Short>((     0).toShort(), "06")
      assertDeserializer<Short>((     1).toShort(), "0701")
      assertDeserializer<Short>((-    1).toShort(), "07ff")
      assertDeserializer<Short>((   127).toShort(), "077f")
      assertDeserializer<Short>((-  128).toShort(), "0780")
      assertDeserializer<Short>((   128).toShort(), "080080")
      assertDeserializer<Short>((-  129).toShort(), "08ff7f")
      assertDeserializer<Short>(( 32767).toShort(), "087fff")
      assertDeserializer<Short>((-32768).toShort(), "088000")

      assertDeserializer<Int>(-         1, "09")
      assertDeserializer<Int>(          0, "0a")
      assertDeserializer<Int>(          1, "0b")
      assertDeserializer<Int>(          2, "0c")
      assertDeserializer<Int>(          3, "0d")
      assertDeserializer<Int>(          4, "0e")
      assertDeserializer<Int>(          5, "0f")
      assertDeserializer<Int>(          6, "1006")
      assertDeserializer<Int>(-         2, "10fe")
      assertDeserializer<Int>(        127, "107f")
      assertDeserializer<Int>(-       128, "1080")
      assertDeserializer<Int>(        128, "110080")
      assertDeserializer<Int>(-       129, "11ff7f")
      assertDeserializer<Int>(      32767, "117fff")
      assertDeserializer<Int>(-     32768, "118000")
      assertDeserializer<Int>(      32768, "12008000")
      assertDeserializer<Int>(-     32769, "12ff7fff")
      assertDeserializer<Int>(    8388607, "127fffff")
      assertDeserializer<Int>(-   8388608, "12800000")
      assertDeserializer<Int>(    8388608, "1300800000")
      assertDeserializer<Int>(-   8388609, "13ff7fffff")
      assertDeserializer<Int>( 2147483647, "137fffffff")
      assertDeserializer<Int>(-2147483648, "1380000000")

      assertDeserializer<Long>(-                  1L, "14")
      assertDeserializer<Long>(                   0L, "15")
      assertDeserializer<Long>(                   1L, "16")
      assertDeserializer<Long>(                   2L, "17")
      assertDeserializer<Long>(                   3L, "1803")
      assertDeserializer<Long>(-                  2L, "18fe")
      assertDeserializer<Long>(                 127L, "187f")
      assertDeserializer<Long>(-                128L, "1880")
      assertDeserializer<Long>(                 128L, "190080")
      assertDeserializer<Long>(-                129L, "19ff7f")
      assertDeserializer<Long>(               32767L, "197fff")
      assertDeserializer<Long>(-              32768L, "198000")
      assertDeserializer<Long>(               32768L, "1a008000")
      assertDeserializer<Long>(-              32769L, "1aff7fff")
      assertDeserializer<Long>(             8388607L, "1a7fffff")
      assertDeserializer<Long>(-            8388608L, "1a800000")
      assertDeserializer<Long>(             8388608L, "1b00800000")
      assertDeserializer<Long>(-            8388609L, "1bff7fffff")
      assertDeserializer<Long>(          2147483647L, "1b7fffffff")
      assertDeserializer<Long>(-         2147483648L, "1b80000000")
      assertDeserializer<Long>(          2147483648L, "1c0080000000")
      assertDeserializer<Long>(-         2147483649L, "1cff7fffffff")
      assertDeserializer<Long>(        549755813887L, "1c7fffffffff")
      assertDeserializer<Long>(-       549755813888L, "1c8000000000")
      assertDeserializer<Long>(        549755813888L, "1d008000000000")
      assertDeserializer<Long>(-       549755813889L, "1dff7fffffffff")
      assertDeserializer<Long>(     140737488355327L, "1d7fffffffffff")
      assertDeserializer<Long>(-    140737488355328L, "1d800000000000")
      assertDeserializer<Long>(     140737488355328L, "1e00800000000000")
      assertDeserializer<Long>(-    140737488355329L, "1eff7fffffffffff")
      assertDeserializer<Long>(   36028797018963967L, "1e7fffffffffffff")
      assertDeserializer<Long>(-  36028797018963968L, "1e80000000000000")
      assertDeserializer<Long>(   36028797018963968L, "1f0080000000000000")
      assertDeserializer<Long>(-  36028797018963969L, "1fff7fffffffffffff")
      assertDeserializer<Long>( 9223372036854775807L, "1f7fffffffffffffff")
      assertDeserializer<Long>(       Long.MIN_VALUE, "1f8000000000000000")

      assertDeserializer<Float>(                  -1.0f, "20")
      assertDeserializer<Float>(                   0.0f, "21")
      assertDeserializer<Float>(                   1.0f, "22")
      assertDeserializer<Float>(                   2.0f, "2340000000")
      assertDeserializer<Float>(Float.        MIN_VALUE, "2300000001")
      assertDeserializer<Float>(Float.        MAX_VALUE, "237f7fffff")
      assertDeserializer<Float>(Float.POSITIVE_INFINITY, "237f800000")

      assertDeserializer<Double>(                    -1.0, "24")
      assertDeserializer<Double>(                     0.0, "25")
      assertDeserializer<Double>(                     1.0, "26")
      assertDeserializer<Double>(                     2.0, "274000000000000000")
      assertDeserializer<Double>(Double.        MIN_VALUE, "270000000000000001")
      assertDeserializer<Double>(Double.        MAX_VALUE, "277fefffffffffffff")
      assertDeserializer<Double>(Double.POSITIVE_INFINITY, "277ff0000000000000")

      assertDeserializer<Char>('\u0000', "2800")
      assertDeserializer<Char>('\u00ff', "28ff")
      assertDeserializer<Char>('\u0100', "290100")
      assertDeserializer<Char>('\uffff', "29ffff")

      assertDeserializer<UByte>(  0.toUByte(), "2a")
      assertDeserializer<UByte>(  1.toUByte(), "2b01")
      assertDeserializer<UByte>(255.toUByte(), "2bff")

      assertDeserializer<UShort>(    0.toUShort(), "2c")
      assertDeserializer<UShort>(    1.toUShort(), "2d01")
      assertDeserializer<UShort>(  255.toUShort(), "2dff")
      assertDeserializer<UShort>(  256.toUShort(), "2e0100")
      assertDeserializer<UShort>(65535.toUShort(), "2effff")

      assertDeserializer<UInt>(         0.toUInt(), "2f")
      assertDeserializer<UInt>(         1.toUInt(), "30")
      assertDeserializer<UInt>(         2.toUInt(), "3102")
      assertDeserializer<UInt>(       255.toUInt(), "31ff")
      assertDeserializer<UInt>(       256.toUInt(), "320100")
      assertDeserializer<UInt>(     65535.toUInt(), "32ffff")
      assertDeserializer<UInt>(     65536.toUInt(), "33010000")
      assertDeserializer<UInt>(  16777215.toUInt(), "33ffffff")
      assertDeserializer<UInt>(  16777216.toUInt(), "3401000000")
      assertDeserializer<UInt>(4294967295.toUInt(), "34ffffffff")

      assertDeserializer<ULong>(                0.toULong(), "35")
      assertDeserializer<ULong>(                1.toULong(), "36")
      assertDeserializer<ULong>(                2.toULong(), "3702")
      assertDeserializer<ULong>(              255.toULong(), "37ff")
      assertDeserializer<ULong>(              256.toULong(), "380100")
      assertDeserializer<ULong>(            65535.toULong(), "38ffff")
      assertDeserializer<ULong>(            65536.toULong(), "39010000")
      assertDeserializer<ULong>(         16777215.toULong(), "39ffffff")
      assertDeserializer<ULong>(         16777216.toULong(), "3a01000000")
      assertDeserializer<ULong>(       4294967295.toULong(), "3affffffff")
      assertDeserializer<ULong>(       4294967296.toULong(), "3b0100000000")
      assertDeserializer<ULong>(    1099511627775.toULong(), "3bffffffffff")
      assertDeserializer<ULong>(    1099511627776.toULong(), "3c010000000000")
      assertDeserializer<ULong>(  281474976710655.toULong(), "3cffffffffffff")
      assertDeserializer<ULong>(  281474976710656.toULong(), "3d01000000000000")
      assertDeserializer<ULong>(72057594037927935.toULong(), "3dffffffffffffff")
      assertDeserializer<ULong>(72057594037927936.toULong(), "3e0100000000000000")
      assertDeserializer<ULong>(ULong.            MAX_VALUE, "3effffffffffffffff")

      assertDeserializer<BooleanArray>(booleanArrayOf(), "3f")
      assertDeserializer<BooleanArray>(booleanArrayOf(true), "400180")
      assertDeserializer<BooleanArray>(
         booleanArrayOf(true, false, true, true, false, true, false, true),
         "4008b5"
      )
      assertDeserializer<BooleanArray>(
         booleanArrayOf(true, false, true, true, false, true, false, true, false),
         "4009b500"
      )
      assertDeserializer<BooleanArray>(
         BooleanArray(255) { false },
         "40ff" + "00".repeat(32)
      )
      assertDeserializer<BooleanArray>(
         BooleanArray(256) { false },
         "410100" + "00".repeat(32)
      )
   }
}
