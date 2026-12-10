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
import kotlin.test.assertTrue

class SerializerTest {
   private fun serialize(value: Any?): String {
      val buffer = Buffer()
      serialize(value, buffer)
      return buffer.readByteArray().toHexString()
   }

   private fun assertSerializer(value: Any?, expectedBytes: String) {
      assertEquals(
         expectedBytes,
         serialize(value)
      )
   }

   @Test
   fun serializeNull() {
      assertSerializer(null, "00")
   }

   @Test
   fun serializeBoolean() {
      assertSerializer(true,  "01")
      assertSerializer(false, "02")
   }

   @Test
   fun serializeByte() {
      assertSerializer((-  1).toByte(), "03")
      assertSerializer((   0).toByte(), "04")
      assertSerializer((   1).toByte(), "0501")
      assertSerializer((-  2).toByte(), "05fe")
      assertSerializer((-128).toByte(), "0580")
      assertSerializer(( 127).toByte(), "057f")
   }

   @Test
   fun serializeShort() {
      assertSerializer((     0).toShort(), "06")
      assertSerializer((     1).toShort(), "0701")
      assertSerializer((-    1).toShort(), "07ff")
      assertSerializer((   127).toShort(), "077f")
      assertSerializer((-  128).toShort(), "0780")
      assertSerializer((   128).toShort(), "080080")
      assertSerializer((-  129).toShort(), "08ff7f")
      assertSerializer(( 32767).toShort(), "087fff")
      assertSerializer((-32768).toShort(), "088000")
   }

   @Test
   fun serializeInt() {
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

   @Test
   fun serializeLong() {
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
   }

   @Test
   fun serializeFloat() {
      assertSerializer(                  -1.0f, "20")
      assertSerializer(                   0.0f, "21")
      assertSerializer(                   1.0f, "22")
      assertSerializer(                   2.0f, "2340000000")
      assertSerializer(Float.        MIN_VALUE, "2300000001")
      assertSerializer(Float.        MAX_VALUE, "237f7fffff")
      assertSerializer(Float.POSITIVE_INFINITY, "237f800000")
   }

   @Test
   fun serializeDouble() {
      assertSerializer(                    -1.0, "24")
      assertSerializer(                     0.0, "25")
      assertSerializer(                     1.0, "26")
      assertSerializer(                     2.0, "274000000000000000")
      assertSerializer(Double.        MIN_VALUE, "270000000000000001")
      assertSerializer(Double.        MAX_VALUE, "277fefffffffffffff")
      assertSerializer(Double.POSITIVE_INFINITY, "277ff0000000000000")
   }

   @Test
   fun serializeChar() {
      assertSerializer('\u0000', "2800")
      assertSerializer('\u00ff', "28ff")
      assertSerializer('\u0100', "290100")
      assertSerializer('\uffff', "29ffff")
   }

   @Test
   fun serializeUByte() {
      assertSerializer(  0.toUByte(), "2a")
      assertSerializer(  1.toUByte(), "2b01")
      assertSerializer(255.toUByte(), "2bff")
   }

   @Test
   fun serializeUShort() {
      assertSerializer(    0.toUShort(), "2c")
      assertSerializer(    1.toUShort(), "2d01")
      assertSerializer(  255.toUShort(), "2dff")
      assertSerializer(  256.toUShort(), "2e0100")
      assertSerializer(65535.toUShort(), "2effff")
   }

   @Test
   fun serializeUInt() {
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
   }

   @Test
   fun serializeULong() {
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
   }

   @Test
   fun serializeBooleanArray() {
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

   @Test
   fun serializeByteArray() {
      assertSerializer(byteArrayOf(), "44")
      assertSerializer(byteArrayOf(0), "450100")
      assertSerializer(byteArrayOf(1, 16, 0, 64, 2, -2, -65), "45070110004002febf")
      assertSerializer(
         ByteArray(255),
         "45ff" + "00".repeat(255)
      )
      assertSerializer(
         ByteArray(256),
         "460100" + "00".repeat(256)
      )
   }

   @Test
   fun serializeShortArray() {
      assertSerializer(shortArrayOf(), "49")
      assertSerializer(shortArrayOf(0), "4a0100")
      assertSerializer(shortArrayOf(1, 16, 0, 64, 2, -2, -65), "4a070110008040027ebfbf")
      assertSerializer(
         ShortArray(255),
         "4aff" + "00".repeat(255)
      )
      assertSerializer(
         ShortArray(256),
         "4b0100" + "00".repeat(256)
      )
   }

   @Test
   fun serializeIntArray() {
      assertSerializer(intArrayOf(), "4e")
      assertSerializer(intArrayOf(0), "4f0100")
      assertSerializer(intArrayOf(1, 16, 0, 64, 2, -2, -65), "4f070110008040027ebfbf")
      assertSerializer(
         IntArray(255),
         "4fff" + "00".repeat(255)
      )
      assertSerializer(
         IntArray(256),
         "500100" + "00".repeat(256)
      )
   }

   @Test
   fun serializeLongArray() {
      assertSerializer(longArrayOf(), "53")
      assertSerializer(longArrayOf(0), "540100")
      assertSerializer(longArrayOf(1, 16, 0, 64, 2, -2, -65), "54070110008040027ebfbf")
      assertSerializer(
         LongArray(255),
         "54ff" + "00".repeat(255)
      )
      assertSerializer(
         LongArray(256),
         "550100" + "00".repeat(256)
      )
   }

   @Test
   fun serializeFloatArray() {
      assertSerializer(floatArrayOf(), "58")
      assertSerializer(
         floatArrayOf(1.0f, 0.0f, 2.5f, -0.0f, -2.0f, Float.POSITIVE_INFINITY),
         "59063f800000000000004020000080000000c00000007f800000"
      )
      assertSerializer(
         FloatArray(255),
         "59ff" + "00000000".repeat(255)
      )
      assertSerializer(
         FloatArray(256),
         "5a0100" + "00000000".repeat(256)
      )
   }

   @Test
   fun serializeDoubleArray() {
      assertSerializer(doubleArrayOf(), "5d")
      assertSerializer(
         doubleArrayOf(1.0, 0.0, 2.5, -0.0, -2.0, Double.POSITIVE_INFINITY),
         "5e063ff0000000000000000000000000000040040000000000008000000000000000c0000000000000007ff0000000000000"
      )
      assertSerializer(
         DoubleArray(255),
         "5eff" + "0000000000000000".repeat(255)
      )
      assertSerializer(
         DoubleArray(256),
         "5f0100" + "0000000000000000".repeat(256)
      )
   }

   @Test
   fun serializeCharArray() {
      assertSerializer(charArrayOf(), "62")
      assertSerializer(charArrayOf('\u0000'), "630100")
      assertSerializer(charArrayOf('\u0001', 'a', 'A', '\uD800', '\uDC00'), "6305016141c0d800c0dc00")
      assertSerializer(
         CharArray(255),
         "63ff" + "00".repeat(255)
      )
      assertSerializer(
         CharArray(256),
         "640100" + "00".repeat(256)
      )
   }

   @OptIn(ExperimentalUnsignedTypes::class)
   @Test
   fun serializeUByteArray() {
      assertSerializer(ubyteArrayOf(), "67")
      assertSerializer(ubyteArrayOf(0U), "680100")
      assertSerializer(ubyteArrayOf(1U, 16U, 0U, 128U), "680401100080")
      assertSerializer(
         UByteArray(255),
         "68ff" + "00".repeat(255)
      )
      assertSerializer(
         UByteArray(256),
         "690100" + "00".repeat(256)
      )
   }

   @OptIn(ExperimentalUnsignedTypes::class)
   @Test
   fun serializeUShortArray() {
      assertSerializer(ushortArrayOf(), "6c")
      assertSerializer(ushortArrayOf(0U), "6d0100")
      assertSerializer(ushortArrayOf(1U, 16U, 0U, 128U), "6d040110008080")
      assertSerializer(
         UShortArray(255),
         "6dff" + "00".repeat(255)
      )
      assertSerializer(
         UShortArray(256),
         "6e0100" + "00".repeat(256)
      )
   }

   @OptIn(ExperimentalUnsignedTypes::class)
   @Test
   fun serializeUIntArray() {
      assertSerializer(uintArrayOf(), "71")
      assertSerializer(uintArrayOf(0U), "720100")
      assertSerializer(uintArrayOf(1U, 16U, 0U, 128U), "72040110008080")
      assertSerializer(
         UIntArray(255),
         "72ff" + "00".repeat(255)
      )
      assertSerializer(
         UIntArray(256),
         "730100" + "00".repeat(256)
      )
   }

   @OptIn(ExperimentalUnsignedTypes::class)
   @Test
   fun serializeULongArray() {
      assertSerializer(ulongArrayOf(), "76")
      assertSerializer(ulongArrayOf(0UL), "770100")
      assertSerializer(ulongArrayOf(1UL, 16UL, 0UL, 128UL), "77040110008080")
      assertSerializer(
         ULongArray(255),
         "77ff" + "00".repeat(255)
      )
      assertSerializer(
         ULongArray(256),
         "780100" + "00".repeat(256)
      )
   }

   @Test
   fun serializeString() {
      assertSerializer("", "7b")
      assertSerializer("\u0000", "7c0100")
      assertSerializer("\u0001aA\uD800\uDC00", "7c05016141c0d800c0dc00")
      assertSerializer(
         "\u0000".repeat(255),
         "7cff" + "00".repeat(255)
      )
      assertSerializer(
         "\u0000".repeat(256),
         "7d0100" + "00".repeat(256)
      )
   }

   @Test
   fun serializeList() {
      assertSerializer(listOf<Nothing>(), "f0")
      assertSerializer(listOf<Int>(), "f0")
      assertSerializer(listOf(0), "f10a")
      assertSerializer(listOf(""), "f17b")
      assertSerializer(listOf(0, "", null, 255UL), "f40a7b0037ff")
      assertSerializer(
         listOf(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12),
         "fc0c0b0c0d0e0f1006100710081009100a100b100c"
      )
      assertSerializer(
         List(255) { 0 },
         "fcff" + "0a".repeat(255)
      )
      assertSerializer(
         List(256) { 0 },
         "fd0100" + "0a".repeat(256)
      )
   }

   @Test
   fun serializeMap() {
      assertSerializer(mapOf<Nothing, Nothing>(), "e0")
      assertSerializer(mapOf<Int, String>(), "e0")
      assertSerializer(mapOf(0 to ""), "e10a7b")
      assertSerializer(mapOf("" to 0), "e17b0a")

      fun assertMapSizeTag(expectedPrefix: String, entryCount: Int) {
         val map = buildMap {
            repeat (entryCount) { i ->
               put(i, 0)
            }
         }
         val serializedBytes = serialize(map)
         assertTrue(serializedBytes.startsWith(expectedPrefix))
      }

      // Mapの要素は順不同であり、Iteratorの走査順次第でシリアライズ結果が変わる。
      // そのためここではMapのサイズごとにタグが切り替わることの検証だけを行う。
      assertMapSizeTag("e1",       1)
      assertMapSizeTag("e2",       2)
      assertMapSizeTag("eb",      11)
      assertMapSizeTag("ec0c",    12)
      assertMapSizeTag("ecff",   255)
      assertMapSizeTag("ed0100", 256)
   }

   @Test
   fun serializeSet() {
      assertSerializer(setOf<Nothing>(), "d0")
      assertSerializer(setOf<Int>(), "d0")
      assertSerializer(setOf(0), "d10a")
      assertSerializer(setOf(""), "d17b")

      fun assertSetSizeTag(expectedPrefix: String, entryCount: Int) {
         val set = buildSet {
            repeat (entryCount) { i ->
               add(i)
            }
         }
         val serializedBytes = serialize(set)
         assertTrue(serializedBytes.startsWith(expectedPrefix))
      }

      // Setの要素は順不同であり、Iteratorの走査順次第でシリアライズ結果が変わる。
      // そのためここではSetのサイズごとにタグが切り替わることの検証だけを行う。
      assertSetSizeTag("d1",       1)
      assertSetSizeTag("d2",       2)
      assertSetSizeTag("db",      11)
      assertSetSizeTag("dc0c",    12)
      assertSetSizeTag("dcff",   255)
      assertSetSizeTag("dd0100", 256)
   }

   @Test
   fun serializeSignedIntegerSequence() {
      fun assertIntSequenceSerializer(
         expectedBytes: String,
         vararg integerSequence: Int
      ) {
         val buffer = Buffer()

         for (value in integerSequence) {
            buffer.writeSignedIntSequenceValue(value)
         }

         assertEquals(
            expectedBytes,
            buffer.readByteArray().toHexString()
         )
      }

      fun assertLongSequenceSerializer(
         expectedBytes: String,
         vararg integerSequence: Long
      ) {
         val buffer = Buffer()

         for (value in integerSequence) {
            buffer.writeSignedLongSequenceValue(value)
         }

         assertEquals(
            expectedBytes,
            buffer.readByteArray().toHexString()
         )
      }

      assertLongSequenceSerializer(
         "",
         integerSequence = LongArray(0)
      )

      assertIntSequenceSerializer ("00", 0)
      assertLongSequenceSerializer("00", 0L)

      assertIntSequenceSerializer ("3f", 63)
      assertLongSequenceSerializer("3f", 63L)

      assertIntSequenceSerializer ("8040", 64)
      assertLongSequenceSerializer("8040", 64L)

      assertIntSequenceSerializer ("9fff", 8191)
      assertLongSequenceSerializer("9fff", 8191L)

      assertIntSequenceSerializer ("c02000", 8192)
      assertLongSequenceSerializer("c02000", 8192L)

      assertIntSequenceSerializer ("cfffff", 1048575)
      assertLongSequenceSerializer("cfffff", 1048575L)

      assertIntSequenceSerializer ("e0100000", 1048576)
      assertLongSequenceSerializer("e0100000", 1048576L)

      assertIntSequenceSerializer ("e7ffffff", 134217727)
      assertLongSequenceSerializer("e7ffffff", 134217727L)

      assertIntSequenceSerializer ("f008000000", 134217728)
      assertLongSequenceSerializer("f008000000", 134217728L)

      assertIntSequenceSerializer("f07fffffff", Int.MAX_VALUE)

      assertLongSequenceSerializer(
         "f3ffffffff",
         17179869183L
      )

      assertLongSequenceSerializer(
         "f80400000000",
         17179869184L
      )

      assertLongSequenceSerializer(
         "f9ffffffffff",
         2199023255551L
      )

      assertLongSequenceSerializer(
         "fc020000000000",
         2199023255552L
      )

      assertLongSequenceSerializer(
         "fcffffffffffff",
         281474976710655L
      )

      assertLongSequenceSerializer(
         "fe01000000000000",
         281474976710656L
      )

      assertLongSequenceSerializer(
         "fe7fffffffffffff",
         36028797018963967L
      )

      assertLongSequenceSerializer(
         "ff0080000000000000",
         36028797018963968L
      )

      assertLongSequenceSerializer(
         "ff7fffffffffffffff",
         9223372036854775807L
      )

      // value:  0b(..1111)_11111111
      // mask:   0b         0xxxxxxx
      // result: 0b         01111111
      assertIntSequenceSerializer ("7f", -1)
      assertLongSequenceSerializer("7f", -1L)

      // value:  0b(..1111)_11000000
      // mask:   0b         0xxxxxxx
      // result: 0b         01000000
      assertIntSequenceSerializer ("40", -64)
      assertLongSequenceSerializer("40", -64L)

      // value:  0b(..1111)_11111111_10111111
      // mask:   0b         10xxxxxx_xxxxxxxx
      // result: 0b         10111111_10111111
      assertIntSequenceSerializer ("bfbf", -65)
      assertLongSequenceSerializer("bfbf", -65L)

      // value:  0b(..1111)_11100000_00000000
      // mask:   0b         10xxxxxx_xxxxxxxx
      // result: 0b         10100000_00000000
      assertIntSequenceSerializer ("a000", -8192)
      assertLongSequenceSerializer("a000", -8192L)

      // value:  0b(..1111)_11111111_11011111_11111111
      // mask:   0b         110xxxxx_xxxxxxxx_xxxxxxxx
      // result: 0b         11011111_11011111_11111111
      assertIntSequenceSerializer ("dfdfff", -8193)
      assertLongSequenceSerializer("dfdfff", -8193L)

      // value:  0b(..1111)_11110000_00000000_00000000
      // mask:   0b         110xxxxx_xxxxxxxx_xxxxxxxx
      // result: 0b         11010000_00000000_00000000
      assertIntSequenceSerializer ("d00000", -1048576)
      assertLongSequenceSerializer("d00000", -1048576L)

      // value:  0b(..1111)_11111111_11101111_11111111_11111111
      // mask:   0b         1110xxxx_xxxxxxxx_xxxxxxxx_xxxxxxxx
      // result: 0b         11101111_11101111_11111111_11111111
      assertIntSequenceSerializer ("efefffff", -1048577)
      assertLongSequenceSerializer("efefffff", -1048577L)

      // value:  0b(..1111)_11111000_00000000_00000000_00000000
      // mask:   0b         1110xxxx_xxxxxxxx_xxxxxxxx_xxxxxxxx
      // result: 0b         11101000_00000000_00000000_00000000
      assertIntSequenceSerializer ("e8000000", -134217728)
      assertLongSequenceSerializer("e8000000", -134217728L)

      // value:  0b(..1111)_11111111_11110111_11111111_11111111_11111111
      // mask:   0b         11110xxx_xxxxxxxx_xxxxxxxx_xxxxxxxx_xxxxxxxx
      // result: 0b         11110111_11110111_11111111_11111111_11111111
      assertIntSequenceSerializer ("f7f7ffffff", -134217729)
      assertLongSequenceSerializer("f7f7ffffff", -134217729L)

      // value:  0b(..1111)_11111111_10000000_00000000_00000000_00000000
      // mask:   0b         11110xxx_xxxxxxxx_xxxxxxxx_xxxxxxxx_xxxxxxxx
      // result: 0b         11110111_10000000_00000000_00000000_00000000
      assertIntSequenceSerializer("f780000000", Int.MIN_VALUE)

      // value:  0b(..1111)_11111100_00000000_00000000_00000000_00000000
      // mask:   0b         11110xxx_xxxxxxxx_xxxxxxxx_xxxxxxxx_xxxxxxxx
      // result: 0b         11110100_00000000_00000000_00000000_00000000
      assertLongSequenceSerializer(
         "f400000000",
         -17179869184L
      )

      // value:  0b(..1111)_11111111_11111011_11111111_11111111_11111111_11111111
      // mask:   0b         111110xx_xxxxxxxx_xxxxxxxx_xxxxxxxx_xxxxxxxx_xxxxxxxx
      // result: 0b         11111011_11111011_11111111_11111111_11111111_11111111
      assertLongSequenceSerializer(
         "fbfbffffffff",
         -17179869185L
      )

      // value:  0b(..1111)_11111110_00000000_00000000_00000000_00000000_00000000
      // mask:   0b         111110xx_xxxxxxxx_xxxxxxxx_xxxxxxxx_xxxxxxxx_xxxxxxxx
      // result: 0b         11111010_00000000_00000000_00000000_00000000_00000000
      assertLongSequenceSerializer(
         "fa0000000000",
         -2199023255552L
      )

      // value:  0b(..1111)_11111111_11111101_11111111_11111111_11111111_11111111_11111111
      // mask:   0b         1111110x_xxxxxxxx_xxxxxxxx_xxxxxxxx_xxxxxxxx_xxxxxxxx_xxxxxxxx
      // result: 0b         11111101_11111101_11111111_11111111_11111111_11111111_11111111
      assertLongSequenceSerializer(
         "fdfdffffffffff",
         -2199023255553L
      )

      // value:  0b(..1111)_11111111_00000000_00000000_00000000_00000000_00000000_00000000
      // mask:   0b         1111110x_xxxxxxxx_xxxxxxxx_xxxxxxxx_xxxxxxxx_xxxxxxxx_xxxxxxxx
      // result: 0b         11111101_00000000_00000000_00000000_00000000_00000000_00000000
      assertLongSequenceSerializer(
         "fd000000000000",
         -281474976710656L
      )

      // value:  0b11111111_11111111_11111110_11111111_11111111_11111111_11111111_11111111_11111111
      // mask:   0b         11111110_xxxxxxxx_xxxxxxxx_xxxxxxxx_xxxxxxxx_xxxxxxxx_xxxxxxxx_xxxxxxxx
      // result: 0b         11111110_11111110_11111111_11111111_11111111_11111111_11111111_11111111
      assertLongSequenceSerializer(
         "fefeffffffffffff",
         -281474976710657L
      )

      // value:  0b11111111_11111111_10000000_00000000_00000000_00000000_00000000_00000000_00000000
      // mask:   0b         11111110_xxxxxxxx_xxxxxxxx_xxxxxxxx_xxxxxxxx_xxxxxxxx_xxxxxxxx_xxxxxxxx
      // result: 0b         11111110_10000000_00000000_00000000_00000000_00000000_00000000_00000000
      assertLongSequenceSerializer(
         "fe80000000000000",
         -36028797018963968L
      )

      // value:  0b         11111111_01111111_11111111_11111111_11111111_11111111_11111111_11111111
      // mask:   0b11111111_xxxxxxxx_xxxxxxxx_xxxxxxxx_xxxxxxxx_xxxxxxxx_xxxxxxxx_xxxxxxxx_xxxxxxxx
      // result: 0b11111111_11111111_01111111_11111111_11111111_11111111_11111111_11111111_11111111
      assertLongSequenceSerializer(
         "ffff7fffffffffffff",
         -36028797018963969L
      )

      // value:  0b         10000000_00000000_00000000_00000000_00000000_00000000_00000000_00000000
      // mask:   0b11111111_xxxxxxxx_xxxxxxxx_xxxxxxxx_xxxxxxxx_xxxxxxxx_xxxxxxxx_xxxxxxxx_xxxxxxxx
      // result: 0b11111111_10000000_00000000_00000000_00000000_00000000_00000000_00000000_00000000
      assertLongSequenceSerializer(
         "ff8000000000000000",
         Long.MIN_VALUE
      )

      assertLongSequenceSerializer(
         "000102",
         0L, 1L, 2L
      )

      assertLongSequenceSerializer(
         "007f7e",
         0L, -1L, -2L
      )

      assertLongSequenceSerializer(
         "007f3f408040bfbf",
         0L, -1L, 63L, -64L, 64L, -65L
      )
   }

   @OptIn(ExperimentalUnsignedTypes::class)
   @Test
   fun serializeUnsignedIntegerSequence() {
      fun assertUIntSequenceSerializer(
         expectedBytes: String,
         vararg integerSequence: UInt
      ) {
         val buffer = Buffer()

         for (value in integerSequence) {
            buffer.writeUnsignedIntSequenceValue(value)
         }

         assertEquals(
            expectedBytes,
            buffer.readByteArray().toHexString()
         )
      }

      fun assertULongSequenceSerializer(
         expectedBytes: String,
         vararg integerSequence: ULong
      ) {
         val buffer = Buffer()

         for (value in integerSequence) {
            buffer.writeUnsignedLongSequenceValue(value)
         }

         assertEquals(
            expectedBytes,
            buffer.readByteArray().toHexString()
         )
      }

      assertULongSequenceSerializer(
         "",
         integerSequence = ULongArray(0)
      )

      assertUIntSequenceSerializer ("00", 0U)
      assertULongSequenceSerializer("00", 0UL)

      assertUIntSequenceSerializer ("7f", 127U)
      assertULongSequenceSerializer("7f", 127UL)

      assertUIntSequenceSerializer ("8080", 128U)
      assertULongSequenceSerializer("8080", 128UL)

      assertUIntSequenceSerializer ("bfff", 16383U)
      assertULongSequenceSerializer("bfff", 16383UL)

      assertUIntSequenceSerializer ("c04000", 16384U)
      assertULongSequenceSerializer("c04000", 16384UL)

      assertUIntSequenceSerializer ("dfffff", 2097151U)
      assertULongSequenceSerializer("dfffff", 2097151UL)

      assertUIntSequenceSerializer ("e0200000", 2097152U)
      assertULongSequenceSerializer("e0200000", 2097152UL)

      assertUIntSequenceSerializer ("efffffff", 268435455U)
      assertULongSequenceSerializer("efffffff", 268435455UL)

      assertUIntSequenceSerializer ("f010000000", 268435456U)
      assertULongSequenceSerializer("f010000000", 268435456UL)

      assertUIntSequenceSerializer("f0ffffffff", UInt.MAX_VALUE)

      assertULongSequenceSerializer(
         "f7ffffffff",
         34359738367UL
      )

      assertULongSequenceSerializer(
         "f80800000000",
         34359738368UL
      )

      assertULongSequenceSerializer(
         "fbffffffffff",
         4398046511103UL
      )

      assertULongSequenceSerializer(
         "fc040000000000",
         4398046511104UL
      )

      assertULongSequenceSerializer(
         "fdffffffffffff",
         562949953421311UL
      )

      assertULongSequenceSerializer(
         "fe02000000000000",
         562949953421312UL
      )

      assertULongSequenceSerializer(
         "feffffffffffffff",
         72057594037927935UL
      )

      assertULongSequenceSerializer(
         "ff0100000000000000",
         72057594037927936UL
      )

      assertULongSequenceSerializer(
         "ffffffffffffffffff",
         18446744073709551615UL
      )

      assertULongSequenceSerializer(
         "000102",
         0UL, 1UL, 2UL
      )

      assertULongSequenceSerializer(
         "007f8080",
         0UL, 127UL, 128UL
      )
   }
}
