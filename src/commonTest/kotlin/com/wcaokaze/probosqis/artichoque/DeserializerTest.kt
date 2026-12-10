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
import kotlin.test.assertFails
import kotlin.test.assertIs

class DeserializerTest {
   private fun deserialize(serializedBytes: String): Any? {
      val buffer = Buffer()

      serializedBytes
         .chunked(2)
         .map { it.toInt(16).toByte() }
         .forEach(buffer::writeByte)

      return deserialize(buffer)
   }

   private inline fun <reified T> assertDeserializer(expected: Any?, serializedBytes: String) {
      val actual = deserialize(serializedBytes)
      assertIs<T>(actual)

      @OptIn(ExperimentalUnsignedTypes::class)
      when (expected) {
         is BooleanArray -> assertContentEquals(expected, actual as BooleanArray)
         is ByteArray    -> assertContentEquals(expected, actual as ByteArray)
         is ShortArray   -> assertContentEquals(expected, actual as ShortArray)
         is IntArray     -> assertContentEquals(expected, actual as IntArray)
         is LongArray    -> assertContentEquals(expected, actual as LongArray)
         is FloatArray   -> assertContentEquals(expected, actual as FloatArray)
         is DoubleArray  -> assertContentEquals(expected, actual as DoubleArray)
         is CharArray    -> assertContentEquals(expected, actual as CharArray)
         is UByteArray   -> assertContentEquals(expected, actual as UByteArray)
         is UShortArray  -> assertContentEquals(expected, actual as UShortArray)
         is UIntArray    -> assertContentEquals(expected, actual as UIntArray)
         is ULongArray   -> assertContentEquals(expected, actual as ULongArray)
         else -> assertEquals(expected, actual)
      }
   }

   @Test
   fun deserializeNull() {
      assertDeserializer<Nothing?>(null, "00")
   }

   @Test
   fun deserializeBoolean() {
      assertDeserializer<Boolean>(true,  "01")
      assertDeserializer<Boolean>(false, "02")
   }

   @Test
   fun deserializeByte() {
      assertDeserializer<Byte>((-  1).toByte(), "03")
      assertDeserializer<Byte>((   0).toByte(), "04")
      assertDeserializer<Byte>((   1).toByte(), "0501")
      assertDeserializer<Byte>((-  2).toByte(), "05fe")
      assertDeserializer<Byte>((-128).toByte(), "0580")
      assertDeserializer<Byte>(( 127).toByte(), "057f")
   }

   @Test
   fun deserializeShort() {
      assertDeserializer<Short>((     0).toShort(), "06")
      assertDeserializer<Short>((     1).toShort(), "0701")
      assertDeserializer<Short>((-    1).toShort(), "07ff")
      assertDeserializer<Short>((   127).toShort(), "077f")
      assertDeserializer<Short>((-  128).toShort(), "0780")
      assertDeserializer<Short>((   128).toShort(), "080080")
      assertDeserializer<Short>((-  129).toShort(), "08ff7f")
      assertDeserializer<Short>(( 32767).toShort(), "087fff")
      assertDeserializer<Short>((-32768).toShort(), "088000")
   }

   @Test
   fun deserializeInt() {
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
   }

   @Test
   fun deserializeLong() {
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
   }

   @Test
   fun deserializeFloat() {
      assertDeserializer<Float>(                  -1.0f, "20")
      assertDeserializer<Float>(                   0.0f, "21")
      assertDeserializer<Float>(                   1.0f, "22")
      assertDeserializer<Float>(                   2.0f, "2340000000")
      assertDeserializer<Float>(Float.        MIN_VALUE, "2300000001")
      assertDeserializer<Float>(Float.        MAX_VALUE, "237f7fffff")
      assertDeserializer<Float>(Float.POSITIVE_INFINITY, "237f800000")
   }

   @Test
   fun deserializeDouble() {
      assertDeserializer<Double>(                    -1.0, "24")
      assertDeserializer<Double>(                     0.0, "25")
      assertDeserializer<Double>(                     1.0, "26")
      assertDeserializer<Double>(                     2.0, "274000000000000000")
      assertDeserializer<Double>(Double.        MIN_VALUE, "270000000000000001")
      assertDeserializer<Double>(Double.        MAX_VALUE, "277fefffffffffffff")
      assertDeserializer<Double>(Double.POSITIVE_INFINITY, "277ff0000000000000")
   }

   @Test
   fun deserializeChar() {
      assertDeserializer<Char>('\u0000', "2800")
      assertDeserializer<Char>('\u00ff', "28ff")
      assertDeserializer<Char>('\u0100', "290100")
      assertDeserializer<Char>('\uffff', "29ffff")
   }

   @Test
   fun deserializeUByte() {
      assertDeserializer<UByte>(  0.toUByte(), "2a")
      assertDeserializer<UByte>(  1.toUByte(), "2b01")
      assertDeserializer<UByte>(255.toUByte(), "2bff")
   }

   @Test
   fun deserializeUShort() {
      assertDeserializer<UShort>(    0.toUShort(), "2c")
      assertDeserializer<UShort>(    1.toUShort(), "2d01")
      assertDeserializer<UShort>(  255.toUShort(), "2dff")
      assertDeserializer<UShort>(  256.toUShort(), "2e0100")
      assertDeserializer<UShort>(65535.toUShort(), "2effff")
   }

   @Test
   fun deserializeUInt() {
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
   }

   @Test
   fun deserializeULong() {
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
   }

   @Test
   fun deserializeBooleanArray() {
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

   @Test
   fun deserializeByteArray() {
      assertDeserializer<ByteArray>(byteArrayOf(), "44")
      assertDeserializer<ByteArray>(byteArrayOf(0), "450100")
      assertDeserializer<ByteArray>(byteArrayOf(1, 16, 0, 64, 2, -2, -65), "45070110004002febf")
      assertDeserializer<ByteArray>(
         ByteArray(255),
         "45ff" + "00".repeat(255)
      )
      assertDeserializer<ByteArray>(
         ByteArray(256),
         "460100" + "00".repeat(256)
      )
   }

   @Test
   fun deserializeShortArray() {
      assertDeserializer<ShortArray>(shortArrayOf(), "49")
      assertDeserializer<ShortArray>(shortArrayOf(0), "4a0100")
      assertDeserializer<ShortArray>(shortArrayOf(1, 16, 0, 64, 2, -2, -65), "4a070110008040027ebfbf")
      assertDeserializer<ShortArray>(
         ShortArray(255),
         "4aff" + "00".repeat(255)
      )
      assertDeserializer<ShortArray>(
         ShortArray(256),
         "4b0100" + "00".repeat(256)
      )
   }

   @Test
   fun deserializeIntArray() {
      assertDeserializer<IntArray>(intArrayOf(), "4e")
      assertDeserializer<IntArray>(intArrayOf(0), "4f0100")
      assertDeserializer<IntArray>(intArrayOf(1, 16, 0, 64, 2, -2, -65), "4f070110008040027ebfbf")
      assertDeserializer<IntArray>(
         IntArray(255),
         "4fff" + "00".repeat(255)
      )
      assertDeserializer<IntArray>(
         IntArray(256),
         "500100" + "00".repeat(256)
      )
   }

   @Test
   fun deserializeLongArray() {
      assertDeserializer<LongArray>(longArrayOf(), "53")
      assertDeserializer<LongArray>(longArrayOf(0), "540100")
      assertDeserializer<LongArray>(longArrayOf(1, 16, 0, 64, 2, -2, -65), "54070110008040027ebfbf")
      assertDeserializer<LongArray>(
         LongArray(255),
         "54ff" + "00".repeat(255)
      )
      assertDeserializer<LongArray>(
         LongArray(256),
         "550100" + "00".repeat(256)
      )
   }

   @Test
   fun deserializeFloatArray() {
      assertDeserializer<FloatArray>(floatArrayOf(), "58")
      assertDeserializer<FloatArray>(
         floatArrayOf(1.0f, 0.0f, 2.5f, -0.0f, -2.0f, Float.POSITIVE_INFINITY),
         "59063f800000000000004020000080000000c00000007f800000"
      )
      assertDeserializer<FloatArray>(
         FloatArray(255),
         "59ff" + "00000000".repeat(255)
      )
      assertDeserializer<FloatArray>(
         FloatArray(256),
         "5a0100" + "00000000".repeat(256)
      )
   }

   @Test
   fun deserializeDoubleArray() {
      assertDeserializer<DoubleArray>(doubleArrayOf(), "5d")
      assertDeserializer<DoubleArray>(
         doubleArrayOf(1.0, 0.0, 2.5, -0.0, -2.0, Double.POSITIVE_INFINITY),
         "5e063ff0000000000000000000000000000040040000000000008000000000000000c0000000000000007ff0000000000000"
      )
      assertDeserializer<DoubleArray>(
         DoubleArray(255),
         "5eff" + "0000000000000000".repeat(255)
      )
      assertDeserializer<DoubleArray>(
         DoubleArray(256),
         "5f0100" + "0000000000000000".repeat(256)
      )
   }

   @Test
   fun deserializeCharArray() {
      assertDeserializer<CharArray>(charArrayOf(), "62")
      assertDeserializer<CharArray>(charArrayOf('\u0000'), "630100")
      assertDeserializer<CharArray>(charArrayOf('\u0001', 'a', 'A', '\uD800', '\uDC00'), "6305016141c0d800c0dc00")
      assertDeserializer<CharArray>(
         CharArray(255),
         "63ff" + "00".repeat(255)
      )
      assertDeserializer<CharArray>(
         CharArray(256),
         "640100" + "00".repeat(256)
      )
   }

   @OptIn(ExperimentalUnsignedTypes::class)
   @Test
   fun deserializeUByteArray() {
      assertDeserializer<UByteArray>(ubyteArrayOf(), "67")
      assertDeserializer<UByteArray>(ubyteArrayOf(0U), "680100")
      assertDeserializer<UByteArray>(ubyteArrayOf(1U, 16U, 0U, 128U), "680401100080")
      assertDeserializer<UByteArray>(
         UByteArray(255),
         "68ff" + "00".repeat(255)
      )
      assertDeserializer<UByteArray>(
         UByteArray(256),
         "690100" + "00".repeat(256)
      )
   }

   @OptIn(ExperimentalUnsignedTypes::class)
   @Test
   fun deserializeUShortArray() {
      assertDeserializer<UShortArray>(ushortArrayOf(), "6c")
      assertDeserializer<UShortArray>(ushortArrayOf(0U), "6d0100")
      assertDeserializer<UShortArray>(ushortArrayOf(1U, 16U, 0U, 128U), "6d040110008080")
      assertDeserializer<UShortArray>(
         UShortArray(255),
         "6dff" + "00".repeat(255)
      )
      assertDeserializer<UShortArray>(
         UShortArray(256),
         "6e0100" + "00".repeat(256)
      )
   }

   @OptIn(ExperimentalUnsignedTypes::class)
   @Test
   fun deserializeUIntArray() {
      assertDeserializer<UIntArray>(uintArrayOf(), "71")
      assertDeserializer<UIntArray>(uintArrayOf(0U), "720100")
      assertDeserializer<UIntArray>(uintArrayOf(1U, 16U, 0U, 128U), "72040110008080")
      assertDeserializer<UIntArray>(
         UIntArray(255),
         "72ff" + "00".repeat(255)
      )
      assertDeserializer<UIntArray>(
         UIntArray(256),
         "730100" + "00".repeat(256)
      )
   }

   @OptIn(ExperimentalUnsignedTypes::class)
   @Test
   fun deserializeULongArray() {
      assertDeserializer<ULongArray>(ulongArrayOf(), "76")
      assertDeserializer<ULongArray>(ulongArrayOf(0UL), "770100")
      assertDeserializer<ULongArray>(ulongArrayOf(1UL, 16UL, 0UL, 128UL), "77040110008080")
      assertDeserializer<ULongArray>(
         ULongArray(255),
         "77ff" + "00".repeat(255)
      )
      assertDeserializer<ULongArray>(
         ULongArray(256),
         "780100" + "00".repeat(256)
      )
   }

   @Test
   fun deserializeString() {
      assertDeserializer<String>("", "7b")
      assertDeserializer<String>("\u0000", "7c0100")
      assertDeserializer<String>("\u0001aA\uD800\uDC00", "7c05016141c0d800c0dc00")
      assertDeserializer<String>(
         "\u0000".repeat(255),
         "7cff" + "00".repeat(255)
      )
      assertDeserializer<String>(
         "\u0000".repeat(256),
         "7d0100" + "00".repeat(256)
      )
   }

   @Test
   fun deserializeList() {
      assertDeserializer<List<*>>(listOf<Nothing>(), "f0")
      assertDeserializer<List<*>>(listOf<Int>(), "f0")
      assertDeserializer<List<*>>(listOf(0), "f10a")
      assertDeserializer<List<*>>(listOf(""), "f17b")
      assertDeserializer<List<*>>(listOf(0, "", null, 255UL), "f40a7b0037ff")
      assertDeserializer<List<*>>(
         listOf(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12),
         "fc0c0b0c0d0e0f1006100710081009100a100b100c"
      )
      assertDeserializer<List<*>>(
         List(255) { 0 },
         "fcff" + "0a".repeat(255)
      )
      assertDeserializer<List<*>>(
         List(256) { 0 },
         "fd0100" + "0a".repeat(256)
      )
   }

   @Test
   fun deserializeMap() {
      assertDeserializer<Map<*, *>>(mapOf<Nothing, Nothing>(), "e0")
      assertDeserializer<Map<*, *>>(mapOf<Int, String>(), "e0")
      assertDeserializer<Map<*, *>>(mapOf(0 to ""), "e10a7b")
      assertDeserializer<Map<*, *>>(mapOf("" to 0), "e17b0a")

      fun assertMap(serializedBytesPrefix: String, entryCount: Int) {
         val expected = buildMap {
            repeat (entryCount) { i ->
               put(i, 0)
            }
         }

         val serializedBytes = buildString {
            append(serializedBytesPrefix)
            repeat (entryCount) { i ->
               when {
                  i == 0 -> append("0a")
                  i == 1 -> append("0b")
                  i == 2 -> append("0c")
                  i == 3 -> append("0d")
                  i == 4 -> append("0e")
                  i == 5 -> append("0f")
                  i <= 127 -> {
                     append("10")
                     append(
                        i.toHexString(
                           HexFormat {
                              number {
                                 removeLeadingZeros = true
                                 minLength = 2
                              }
                           }
                        )
                     )
                  }
                  else -> {
                     append("11")
                     append(
                        i.toHexString(
                           HexFormat {
                              number {
                                 removeLeadingZeros = true
                                 minLength = 4
                              }
                           }
                        )
                     )
                  }
               }
               append("0a")
            }
         }

         assertDeserializer<Map<*, *>>(expected, serializedBytes)
      }
      assertMap("e1",       1)
      assertMap("e2",       2)
      assertMap("eb",      11)
      assertMap("ec0c",    12)
      assertMap("ecff",   255)
      assertMap("ed0100", 256)
   }

   @Test
   fun deserializeSet() {
      assertDeserializer<Set<*>>(setOf<Nothing>(), "d0")
      assertDeserializer<Set<*>>(setOf<Int>(), "d0")
      assertDeserializer<Set<*>>(setOf(0), "d10a")
      assertDeserializer<Set<*>>(setOf(""), "d17b")

      fun assertSet(serializedBytesPrefix: String, entryCount: Int) {
         val expected = buildSet {
            repeat (entryCount) { i ->
               add(i)
            }
         }

         val serializedBytes = buildString {
            append(serializedBytesPrefix)
            repeat (entryCount) { i ->
               when {
                  i == 0 -> append("0a")
                  i == 1 -> append("0b")
                  i == 2 -> append("0c")
                  i == 3 -> append("0d")
                  i == 4 -> append("0e")
                  i == 5 -> append("0f")
                  i <= 127 -> {
                     append("10")
                     append(
                        i.toHexString(
                           HexFormat {
                              number {
                                 removeLeadingZeros = true
                                 minLength = 2
                              }
                           }
                        )
                     )
                  }
                  else -> {
                     append("11")
                     append(
                        i.toHexString(
                           HexFormat {
                              number {
                                 removeLeadingZeros = true
                                 minLength = 4
                              }
                           }
                        )
                     )
                  }
               }
            }
         }

         assertDeserializer<Set<*>>(expected, serializedBytes)
      }
      assertSet("d1",       1)
      assertSet("d2",       2)
      assertSet("db",      11)
      assertSet("dc0c",    12)
      assertSet("dcff",   255)
      assertSet("dd0100", 256)
   }

   @Test
   fun deserializeSignedIntegerSequence() {
      fun createBuffer(bytes: String) = Buffer().also {
         bytes
            .chunked(2)
            .map { it.toInt(16).toByte() }
            .forEach(it::writeByte)
      }

      fun assertIntSequenceDeserializerFails(serializedBytes: String) {
         val buffer = createBuffer(serializedBytes)
         assertFails {
            buffer.readSignedIntSequenceValue()
         }
      }

      fun assertIntSequenceDeserializer(
         serializedBytes: String,
         vararg expected: Int
      ) {
         val buffer = createBuffer(serializedBytes)

         val actual = List(expected.size) {
            buffer.readSignedIntSequenceValue()
         }

         assertEquals(expected.toList(), actual)
      }

      fun assertLongSequenceDeserializer(
         serializedBytes: String,
         vararg expected: Long
      ) {
         val buffer = createBuffer(serializedBytes)

         val actual = List(expected.size) {
            buffer.readSignedLongSequenceValue()
         }

         assertEquals(expected.toList(), actual)
      }

      assertIntSequenceDeserializer ("00", 0)
      assertLongSequenceDeserializer("00", 0L)

      assertIntSequenceDeserializer ("3f", 63)
      assertLongSequenceDeserializer("3f", 63L)

      assertIntSequenceDeserializer ("8040", 64)
      assertLongSequenceDeserializer("8040", 64L)

      assertIntSequenceDeserializer ("9fff", 8191)
      assertLongSequenceDeserializer("9fff", 8191L)

      assertIntSequenceDeserializer ("c02000", 8192)
      assertLongSequenceDeserializer("c02000", 8192L)

      assertIntSequenceDeserializer ("cfffff", 1048575)
      assertLongSequenceDeserializer("cfffff", 1048575L)

      assertIntSequenceDeserializer ("e0100000", 1048576)
      assertLongSequenceDeserializer("e0100000", 1048576L)

      assertIntSequenceDeserializer ("e7ffffff", 134217727)
      assertLongSequenceDeserializer("e7ffffff", 134217727L)

      assertIntSequenceDeserializer ("f008000000", 134217728)
      assertLongSequenceDeserializer("f008000000", 134217728L)

      assertIntSequenceDeserializer("f07fffffff", Int.MAX_VALUE)
      assertIntSequenceDeserializerFails("f080000000")

      assertIntSequenceDeserializerFails("f3ffffffff")
      assertLongSequenceDeserializer    ("f3ffffffff", 17179869183L)

      assertIntSequenceDeserializerFails("f80000000000")

      assertLongSequenceDeserializer(
         "f80400000000",
         17179869184L
      )

      assertLongSequenceDeserializer(
         "f9ffffffffff",
         2199023255551L
      )

      assertLongSequenceDeserializer(
         "fc020000000000",
         2199023255552L
      )

      assertLongSequenceDeserializer(
         "fcffffffffffff",
         281474976710655L
      )

      assertLongSequenceDeserializer(
         "fe01000000000000",
         281474976710656L
      )

      assertLongSequenceDeserializer(
         "fe7fffffffffffff",
         36028797018963967L
      )

      assertLongSequenceDeserializer(
         "ff0080000000000000",
         36028797018963968L
      )

      assertLongSequenceDeserializer(
         "ff7fffffffffffffff",
         9223372036854775807L
      )

      // value:  0b(..1111)_11111111
      // mask:   0b         0xxxxxxx
      // result: 0b         01111111
      assertIntSequenceDeserializer ("7f", -1)
      assertLongSequenceDeserializer("7f", -1L)

      // value:  0b(..1111)_11000000
      // mask:   0b         0xxxxxxx
      // result: 0b         01000000
      assertIntSequenceDeserializer ("40", -64)
      assertLongSequenceDeserializer("40", -64L)

      // value:  0b(..1111)_11111111_10111111
      // mask:   0b         10xxxxxx_xxxxxxxx
      // result: 0b         10111111_10111111
      assertIntSequenceDeserializer ("bfbf", -65)
      assertLongSequenceDeserializer("bfbf", -65L)

      // value:  0b(..1111)_11100000_00000000
      // mask:   0b         10xxxxxx_xxxxxxxx
      // result: 0b         10100000_00000000
      assertIntSequenceDeserializer ("a000", -8192)
      assertLongSequenceDeserializer("a000", -8192L)

      // value:  0b(..1111)_11111111_11011111_11111111
      // mask:   0b         110xxxxx_xxxxxxxx_xxxxxxxx
      // result: 0b         11011111_11011111_11111111
      assertIntSequenceDeserializer ("dfdfff", -8193)
      assertLongSequenceDeserializer("dfdfff", -8193L)

      // value:  0b(..1111)_11110000_00000000_00000000
      // mask:   0b         110xxxxx_xxxxxxxx_xxxxxxxx
      // result: 0b         11010000_00000000_00000000
      assertIntSequenceDeserializer ("d00000", -1048576)
      assertLongSequenceDeserializer("d00000", -1048576L)

      // value:  0b(..1111)_11111111_11101111_11111111_11111111
      // mask:   0b         1110xxxx_xxxxxxxx_xxxxxxxx_xxxxxxxx
      // result: 0b         11101111_11101111_11111111_11111111
      assertIntSequenceDeserializer ("efefffff", -1048577)
      assertLongSequenceDeserializer("efefffff", -1048577L)

      // value:  0b(..1111)_11111000_00000000_00000000_00000000
      // mask:   0b         1110xxxx_xxxxxxxx_xxxxxxxx_xxxxxxxx
      // result: 0b         11101000_00000000_00000000_00000000
      assertIntSequenceDeserializer ("e8000000", -134217728)
      assertLongSequenceDeserializer("e8000000", -134217728L)

      // value:  0b(..1111)_11111111_11110111_11111111_11111111_11111111
      // mask:   0b         11110xxx_xxxxxxxx_xxxxxxxx_xxxxxxxx_xxxxxxxx
      // result: 0b         11110111_11110111_11111111_11111111_11111111
      assertIntSequenceDeserializer ("f7f7ffffff", -134217729)
      assertLongSequenceDeserializer("f7f7ffffff", -134217729L)

      // value:  0b(..1111)_11111111_10000000_00000000_00000000_00000000
      // mask:   0b         11110xxx_xxxxxxxx_xxxxxxxx_xxxxxxxx_xxxxxxxx
      // result: 0b         11110111_10000000_00000000_00000000_00000000
      assertIntSequenceDeserializer("f780000000", Int.MIN_VALUE)

      // value:  1b(..1111)_11111111_01111111_11111111_11111111_11111111
      // mask:   0b         11110xxx_xxxxxxxx_xxxxxxxx_xxxxxxxx_xxxxxxxx
      // result: 1b         11110111_01111111_11111111_11111111_11111111
      assertIntSequenceDeserializerFails("f77fffffff")

      // value:  0b(..1111)_11111100_00000000_00000000_00000000_00000000
      // mask:   0b         11110xxx_xxxxxxxx_xxxxxxxx_xxxxxxxx_xxxxxxxx
      // result: 0b         11110100_00000000_00000000_00000000_00000000
      assertIntSequenceDeserializerFails("f400000000")
      assertLongSequenceDeserializer    ("f400000000", -17179869184L)

      // value:  0b(..1111)_11111111_11111011_11111111_11111111_11111111_11111111
      // mask:   0b         111110xx_xxxxxxxx_xxxxxxxx_xxxxxxxx_xxxxxxxx_xxxxxxxx
      // result: 0b         11111011_11111011_11111111_11111111_11111111_11111111
      assertLongSequenceDeserializer(
         "fbfbffffffff",
         -17179869185L
      )

      // value:  0b(..1111)_11111110_00000000_00000000_00000000_00000000_00000000
      // mask:   0b         111110xx_xxxxxxxx_xxxxxxxx_xxxxxxxx_xxxxxxxx_xxxxxxxx
      // result: 0b         11111010_00000000_00000000_00000000_00000000_00000000
      assertLongSequenceDeserializer(
         "fa0000000000",
         -2199023255552L
      )

      // value:  0b(..1111)_11111111_11111101_11111111_11111111_11111111_11111111_11111111
      // mask:   0b         1111110x_xxxxxxxx_xxxxxxxx_xxxxxxxx_xxxxxxxx_xxxxxxxx_xxxxxxxx
      // result: 0b         11111101_11111101_11111111_11111111_11111111_11111111_11111111
      assertLongSequenceDeserializer(
         "fdfdffffffffff",
         -2199023255553L
      )

      // value:  0b(..1111)_11111111_00000000_00000000_00000000_00000000_00000000_00000000
      // mask:   0b         1111110x_xxxxxxxx_xxxxxxxx_xxxxxxxx_xxxxxxxx_xxxxxxxx_xxxxxxxx
      // result: 0b         11111101_00000000_00000000_00000000_00000000_00000000_00000000
      assertLongSequenceDeserializer(
         "fd000000000000",
         -281474976710656L
      )

      // value:  0b11111111_11111111_11111110_11111111_11111111_11111111_11111111_11111111_11111111
      // mask:   0b         11111110_xxxxxxxx_xxxxxxxx_xxxxxxxx_xxxxxxxx_xxxxxxxx_xxxxxxxx_xxxxxxxx
      // result: 0b         11111110_11111110_11111111_11111111_11111111_11111111_11111111_11111111
      assertLongSequenceDeserializer(
         "fefeffffffffffff",
         -281474976710657L
      )

      // value:  0b11111111_11111111_10000000_00000000_00000000_00000000_00000000_00000000_00000000
      // mask:   0b         11111110_xxxxxxxx_xxxxxxxx_xxxxxxxx_xxxxxxxx_xxxxxxxx_xxxxxxxx_xxxxxxxx
      // result: 0b         11111110_10000000_00000000_00000000_00000000_00000000_00000000_00000000
      assertLongSequenceDeserializer(
         "fe80000000000000",
         -36028797018963968L
      )

      // value:  0b         11111111_01111111_11111111_11111111_11111111_11111111_11111111_11111111
      // mask:   0b11111111_xxxxxxxx_xxxxxxxx_xxxxxxxx_xxxxxxxx_xxxxxxxx_xxxxxxxx_xxxxxxxx_xxxxxxxx
      // result: 0b11111111_11111111_01111111_11111111_11111111_11111111_11111111_11111111_11111111
      assertLongSequenceDeserializer(
         "ffff7fffffffffffff",
         -36028797018963969L
      )

      // value:  0b         10000000_00000000_00000000_00000000_00000000_00000000_00000000_00000000
      // mask:   0b11111111_xxxxxxxx_xxxxxxxx_xxxxxxxx_xxxxxxxx_xxxxxxxx_xxxxxxxx_xxxxxxxx_xxxxxxxx
      // result: 0b11111111_10000000_00000000_00000000_00000000_00000000_00000000_00000000_00000000
      assertLongSequenceDeserializer(
         "ff8000000000000000",
         Long.MIN_VALUE
      )

      assertLongSequenceDeserializer(
         "000102",
         0L, 1L, 2L
      )

      assertLongSequenceDeserializer(
         "007f7e",
         0L, -1L, -2L
      )

      assertLongSequenceDeserializer(
         "007f3f408040bfbf",
         0L, -1L, 63L, -64L, 64L, -65L
      )
   }

   @OptIn(ExperimentalUnsignedTypes::class)
   @Test
   fun deserializeUnsignedIntegerSequence() {
      fun createBuffer(bytes: String) = Buffer().also {
         bytes
            .chunked(2)
            .map { it.toInt(16).toByte() }
            .forEach(it::writeByte)
      }

      fun assertUIntSequenceDeserializerFails(serializedBytes: String) {
         val buffer = createBuffer(serializedBytes)
         assertFails {
            buffer.readUnsignedIntSequenceValue()
         }
      }

      fun assertUIntSequenceDeserializer(
         serializedBytes: String,
         vararg expected: UInt
      ) {
         val buffer = createBuffer(serializedBytes)

         val actual = List(expected.size) {
            buffer.readUnsignedIntSequenceValue()
         }

         assertEquals(expected.toList(), actual)
      }

      fun assertULongSequenceDeserializer(
         serializedBytes: String,
         vararg expected: ULong
      ) {
         val buffer = createBuffer(serializedBytes)

         val actual = List(expected.size) {
            buffer.readUnsignedLongSequenceValue()
         }

         assertEquals(expected.toList(), actual)
      }

      assertUIntSequenceDeserializer ("00", 0U)
      assertULongSequenceDeserializer("00", 0UL)

      assertUIntSequenceDeserializer ("7f", 127U)
      assertULongSequenceDeserializer("7f", 127UL)

      assertUIntSequenceDeserializer ("8080", 128U)
      assertULongSequenceDeserializer("8080", 128UL)

      assertUIntSequenceDeserializer ("bfff", 16383U)
      assertULongSequenceDeserializer("bfff", 16383UL)

      assertUIntSequenceDeserializer ("c04000", 16384U)
      assertULongSequenceDeserializer("c04000", 16384UL)

      assertUIntSequenceDeserializer ("dfffff", 2097151U)
      assertULongSequenceDeserializer("dfffff", 2097151UL)

      assertUIntSequenceDeserializer ("e0200000", 2097152U)
      assertULongSequenceDeserializer("e0200000", 2097152UL)

      assertUIntSequenceDeserializer ("efffffff", 268435455U)
      assertULongSequenceDeserializer("efffffff", 268435455UL)

      assertUIntSequenceDeserializer ("f010000000", 268435456U)
      assertULongSequenceDeserializer("f010000000", 268435456UL)

      assertUIntSequenceDeserializer("f0ffffffff", UInt.MAX_VALUE)
      assertUIntSequenceDeserializerFails("f100000000")

      assertUIntSequenceDeserializerFails("f7ffffffff")
      assertULongSequenceDeserializer    ("f7ffffffff", 34359738367UL)

      assertULongSequenceDeserializer(
         "f80800000000",
         34359738368UL
      )

      assertULongSequenceDeserializer(
         "fbffffffffff",
         4398046511103UL
      )

      assertULongSequenceDeserializer(
         "fc040000000000",
         4398046511104UL
      )

      assertULongSequenceDeserializer(
         "fdffffffffffff",
         562949953421311UL
      )

      assertULongSequenceDeserializer(
         "fe02000000000000",
         562949953421312UL
      )

      assertULongSequenceDeserializer(
         "feffffffffffffff",
         72057594037927935UL
      )

      assertULongSequenceDeserializer(
         "ff0100000000000000",
         72057594037927936UL
      )

      assertULongSequenceDeserializer(
         "ffffffffffffffffff",
         18446744073709551615UL
      )

      assertULongSequenceDeserializer(
         "000102",
         0UL, 1UL, 2UL
      )

      assertULongSequenceDeserializer(
         "007f8080",
         0UL, 127UL, 128UL
      )
   }
}
