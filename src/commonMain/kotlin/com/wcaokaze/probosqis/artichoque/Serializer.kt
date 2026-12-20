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

import kotlinx.io.Sink
import kotlinx.io.writeDouble
import kotlinx.io.writeFloat
import kotlinx.io.writeUByte
import kotlinx.io.writeUInt
import kotlinx.io.writeULong
import kotlinx.io.writeUShort
import kotlin.toUByte
import kotlin.toUShort

internal fun serialize(value: Any?, into: Sink) {
   @OptIn(ExperimentalUnsignedTypes::class)
   when (value) {
      null -> {
         into.writeByte(0x00)
      }
      true -> {
         into.writeByte(0x01)
      }
      false -> {
         into.writeByte(0x02)
      }
      is Byte -> {
         when (value) {
            (-1).toByte() -> {
               into.writeByte(0x03)
            }
            0.toByte() -> {
               into.writeByte(0x04)
            }
            else -> {
               into.writeByte(0x05)
               into.writeByte(value)
            }
         }
      }
      is Short -> {
         when {
            value == 0.toShort() -> {
               into.writeByte(0x06)
            }
            value >= (-128).toShort() && value <= 127.toShort() -> {
               into.writeByte(0x07)
               into.writeByte(value.toByte())
            }
            else -> {
               into.writeByte(0x08)
               into.writeShort(value)
            }
         }
      }
      is Int -> {
         when {
            value == -1 -> {
               into.writeByte(0x09)
            }
            value == 0 -> {
               into.writeByte(0x0a)
            }
            value == 1 -> {
               into.writeByte(0x0b)
            }
            value == 2 -> {
               into.writeByte(0x0c)
            }
            value == 3 -> {
               into.writeByte(0x0d)
            }
            value == 4 -> {
               into.writeByte(0x0e)
            }
            value == 5 -> {
               into.writeByte(0x0f)
            }
            value >= -128 && value <= 127 -> {
               into.writeByte(0x10)
               into.writeByte(value.toByte())
            }
            value >= -32768 && value <= 32767 -> {
               into.writeByte(0x11)
               into.writeShort(value.toShort())
            }
            value >= -8388608 && value <= 8388607 -> {
               into.writeByte(0x12)
               into.writeByte((value shr 16).toByte())
               into.writeShort(value.toShort())
            }
            else -> {
               into.writeByte(0x13)
               into.writeInt(value)
            }
         }
      }
      is Long -> {
         when {
            value == -1L -> {
               into.writeByte(0x14)
            }
            value == 0L -> {
               into.writeByte(0x15)
            }
            value == 1L -> {
               into.writeByte(0x16)
            }
            value == 2L -> {
               into.writeByte(0x17)
            }
            value >= -128L && value <= 127L -> {
               into.writeByte(0x18)
               into.writeByte(value.toByte())
            }
            value >= -32768L && value <= 32767L -> {
               into.writeByte(0x19)
               into.writeShort(value.toShort())
            }
            value >= -8388608L && value <= 8388607L -> {
               into.writeByte(0x1a)
               into.writeByte((value shr 16).toByte())
               into.writeShort(value.toShort())
            }
            value >= -2147483648L && value <= 2147483647L -> {
               into.writeByte(0x1b)
               into.writeInt(value.toInt())
            }
            value >= -549755813888L && value <= 549755813887L -> {
               into.writeByte(0x1c)
               into.writeByte((value shr 32).toByte())
               into.writeInt(value.toInt())
            }
            value >= -140737488355328L && value <= 140737488355327L -> {
               into.writeByte(0x1d)
               into.writeShort((value shr 32).toShort())
               into.writeInt(value.toInt())
            }
            value >= -36028797018963968L && value <= 36028797018963967L -> {
               into.writeByte(0x1e)
               into.writeByte((value shr 48).toByte())
               into.writeShort((value shr 32).toShort())
               into.writeInt(value.toInt())
            }
            else -> {
               into.writeByte(0x1f)
               into.writeLong(value)
            }
         }
      }
      is Float -> {
         when (value) {
            -1.0f -> {
               into.writeByte(0x20)
            }
            0.0f -> {
               into.writeByte(0x21)
            }
            1.0f -> {
               into.writeByte(0x22)
            }
            else -> {
               into.writeByte(0x23)
               into.writeFloat(value)
            }
         }
      }
      is Double -> {
         when (value) {
            -1.0 -> {
               into.writeByte(0x24)
            }
            0.0 -> {
               into.writeByte(0x25)
            }
            1.0 -> {
               into.writeByte(0x26)
            }
            else -> {
               into.writeByte(0x27)
               into.writeDouble(value)
            }
         }
      }
      is Char -> {
         when {
            value <= '\u00ff' -> {
               into.writeByte(0x28)
               into.writeByte(value.code.toByte())
            }
            else -> {
               into.writeByte(0x29)
               into.writeShort(value.code.toShort())
            }
         }
      }
      is UByte -> {
         when (value) {
            0.toUByte() -> {
               into.writeByte(0x2a)
            }
            else -> {
               into.writeByte(0x2b)
               into.writeUByte(value)
            }
         }
      }
      is UShort -> {
         when {
            value == 0.toUShort() -> {
               into.writeByte(0x2c)
            }
            value <= 255.toUShort() -> {
               into.writeByte(0x2d)
               into.writeUByte(value.toUByte())
            }
            else -> {
               into.writeByte(0x2e)
               into.writeUShort(value)
            }
         }
      }
      is UInt -> {
         when {
            value == 0.toUInt() -> {
               into.writeByte(0x2f)
            }
            value == 1.toUInt() -> {
               into.writeByte(0x30)
            }
            value <= 255.toUInt() -> {
               into.writeByte(0x31)
               into.writeUByte(value.toUByte())
            }
            value <= 65535.toUInt() -> {
               into.writeByte(0x32)
               into.writeUShort(value.toUShort())
            }
            value <= 16777215.toUInt() -> {
               into.writeByte(0x33)
               into.writeUByte((value shr 16).toUByte())
               into.writeUShort(value.toUShort())
            }
            else -> {
               into.writeByte(0x34)
               into.writeUInt(value)
            }
         }
      }
      is ULong -> {
         when {
            value == 0.toULong() -> {
               into.writeByte(0x35)
            }
            value == 1.toULong() -> {
               into.writeByte(0x36)
            }
            value <= 255.toULong() -> {
               into.writeByte(0x37)
               into.writeUByte(value.toUByte())
            }
            value <= 65535.toULong() -> {
               into.writeByte(0x38)
               into.writeUShort(value.toUShort())
            }
            value <= 16777215.toULong() -> {
               into.writeByte(0x39)
               into.writeUByte((value shr 16).toUByte())
               into.writeUShort(value.toUShort())
            }
            value <= 4294967295.toULong() -> {
               into.writeByte(0x3a)
               into.writeUInt(value.toUInt())
            }
            value <= 1099511627775.toULong() -> {
               into.writeByte(0x3b)
               into.writeUByte((value shr 32).toUByte())
               into.writeUInt(value.toUInt())
            }
            value <= 281474976710655.toULong() -> {
               into.writeByte(0x3c)
               into.writeUShort((value shr 32).toUShort())
               into.writeUInt(value.toUInt())
            }
            value <= 72057594037927935.toULong() -> {
               into.writeByte(0x3d)
               into.writeUByte((value shr 48).toUByte())
               into.writeUShort((value shr 32).toUShort())
               into.writeUInt(value.toUInt())
            }
            else -> {
               into.writeByte(0x3e)
               into.writeULong(value)
            }
         }
      }
      is BooleanArray -> {
         val size = value.size
         when {
            size == 0 -> {
               into.writeByte(0x3f)
            }
            size <= 0xff -> {
               into.writeByte(0x40)
               into.writeIntAs1Byte(size)
               into.writeBooleanArray(value)
            }
            size <= 0xffff -> {
               into.writeByte(0x41)
               into.writeIntAs2Bytes(size)
               into.writeBooleanArray(value)
            }
            size <= 0xffffff -> {
               into.writeByte(0x42)
               into.writeIntAs3Bytes(size)
               into.writeBooleanArray(value)
            }
            else -> {
               into.writeByte(0x43)
               into.writeInt(size)
               into.writeBooleanArray(value)
            }
         }
      }
      is ByteArray -> {
         val size = value.size
         when {
            size == 0 -> {
               into.writeByte(0x44)
            }
            size <= 0xff -> {
               into.writeByte(0x45)
               into.writeIntAs1Byte(size)
               into.write(value)
            }
            size <= 0xffff -> {
               into.writeByte(0x46)
               into.writeIntAs2Bytes(size)
               into.write(value)
            }
            size <= 0xffffff -> {
               into.writeByte(0x47)
               into.writeIntAs3Bytes(size)
               into.write(value)
            }
            else -> {
               into.writeByte(0x48)
               into.writeInt(size)
               into.write(value)
            }
         }
      }
      is ShortArray -> {
         val size = value.size
         when {
            size == 0 -> {
               into.writeByte(0x49)
            }
            size <= 0xff -> {
               into.writeByte(0x4a)
               into.writeIntAs1Byte(size)
               into.writeShortArraySequence(value)
            }
            size <= 0xffff -> {
               into.writeByte(0x4b)
               into.writeIntAs2Bytes(size)
               into.writeShortArraySequence(value)
            }
            size <= 0xffffff -> {
               into.writeByte(0x4c)
               into.writeIntAs3Bytes(size)
               into.writeShortArraySequence(value)
            }
            else -> {
               into.writeByte(0x4d)
               into.writeInt(size)
               into.writeShortArraySequence(value)
            }
         }
      }
      is IntArray -> {
         val size = value.size
         when {
            size == 0 -> {
               into.writeByte(0x4e)
            }
            size <= 0xff -> {
               into.writeByte(0x4f)
               into.writeIntAs1Byte(size)
               into.writeIntArraySequence(value)
            }
            size <= 0xffff -> {
               into.writeByte(0x50)
               into.writeIntAs2Bytes(size)
               into.writeIntArraySequence(value)
            }
            size <= 0xffffff -> {
               into.writeByte(0x51)
               into.writeIntAs3Bytes(size)
               into.writeIntArraySequence(value)
            }
            else -> {
               into.writeByte(0x52)
               into.writeInt(size)
               into.writeIntArraySequence(value)
            }
         }
      }
      is LongArray -> {
         val size = value.size
         when {
            size == 0 -> {
               into.writeByte(0x53)
            }
            size <= 0xff -> {
               into.writeByte(0x54)
               into.writeIntAs1Byte(size)
               into.writeLongArraySequence(value)
            }
            size <= 0xffff -> {
               into.writeByte(0x55)
               into.writeIntAs2Bytes(size)
               into.writeLongArraySequence(value)
            }
            size <= 0xffffff -> {
               into.writeByte(0x56)
               into.writeIntAs3Bytes(size)
               into.writeLongArraySequence(value)
            }
            else -> {
               into.writeByte(0x57)
               into.writeInt(size)
               into.writeLongArraySequence(value)
            }
         }
      }
      is FloatArray -> {
         val size = value.size
         when {
            size == 0 -> {
               into.writeByte(0x58)
            }
            size <= 0xff -> {
               into.writeByte(0x59)
               into.writeIntAs1Byte(size)
               into.writeFloatArray(value)
            }
            size <= 0xffff -> {
               into.writeByte(0x5a)
               into.writeIntAs2Bytes(size)
               into.writeFloatArray(value)
            }
            size <= 0xffffff -> {
               into.writeByte(0x5b)
               into.writeIntAs3Bytes(size)
               into.writeFloatArray(value)
            }
            else -> {
               into.writeByte(0x5c)
               into.writeInt(size)
               into.writeFloatArray(value)
            }
         }
      }
      is DoubleArray -> {
         val size = value.size
         when {
            size == 0 -> {
               into.writeByte(0x5d)
            }
            size <= 0xff -> {
               into.writeByte(0x5e)
               into.writeIntAs1Byte(size)
               into.writeDoubleArray(value)
            }
            size <= 0xffff -> {
               into.writeByte(0x5f)
               into.writeIntAs2Bytes(size)
               into.writeDoubleArray(value)
            }
            size <= 0xffffff -> {
               into.writeByte(0x60)
               into.writeIntAs3Bytes(size)
               into.writeDoubleArray(value)
            }
            else -> {
               into.writeByte(0x61)
               into.writeInt(size)
               into.writeDoubleArray(value)
            }
         }
      }
      is CharArray -> {
         val size = value.size
         when {
            size == 0 -> {
               into.writeByte(0x62)
            }
            size <= 0xff -> {
               into.writeByte(0x63)
               into.writeIntAs1Byte(size)
               into.writeCharArraySequence(value)
            }
            size <= 0xffff -> {
               into.writeByte(0x64)
               into.writeIntAs2Bytes(size)
               into.writeCharArraySequence(value)
            }
            size <= 0xffffff -> {
               into.writeByte(0x65)
               into.writeIntAs3Bytes(size)
               into.writeCharArraySequence(value)
            }
            else -> {
               into.writeByte(0x66)
               into.writeInt(size)
               into.writeCharArraySequence(value)
            }
         }
      }
      is UByteArray -> {
         val size = value.size
         when {
            size == 0 -> {
               into.writeByte(0x67)
            }
            size <= 0xff -> {
               into.writeByte(0x68)
               into.writeIntAs1Byte(size)
               into.writeUByteArray(value)
            }
            size <= 0xffff -> {
               into.writeByte(0x69)
               into.writeIntAs2Bytes(size)
               into.writeUByteArray(value)
            }
            size <= 0xffffff -> {
               into.writeByte(0x6a)
               into.writeIntAs3Bytes(size)
               into.writeUByteArray(value)
            }
            else -> {
               into.writeByte(0x6b)
               into.writeInt(size)
               into.writeUByteArray(value)
            }
         }
      }
      is UShortArray -> {
         val size = value.size
         when {
            size == 0 -> {
               into.writeByte(0x6c)
            }
            size <= 0xff -> {
               into.writeByte(0x6d)
               into.writeIntAs1Byte(size)
               into.writeUShortArraySequence(value)
            }
            size <= 0xffff -> {
               into.writeByte(0x6e)
               into.writeIntAs2Bytes(size)
               into.writeUShortArraySequence(value)
            }
            size <= 0xffffff -> {
               into.writeByte(0x6f)
               into.writeIntAs3Bytes(size)
               into.writeUShortArraySequence(value)
            }
            else -> {
               into.writeByte(0x70)
               into.writeInt(size)
               into.writeUShortArraySequence(value)
            }
         }
      }
      is UIntArray -> {
         val size = value.size
         when {
            size == 0 -> {
               into.writeByte(0x71)
            }
            size <= 0xff -> {
               into.writeByte(0x72)
               into.writeIntAs1Byte(size)
               into.writeUIntArraySequence(value)
            }
            size <= 0xffff -> {
               into.writeByte(0x73)
               into.writeIntAs2Bytes(size)
               into.writeUIntArraySequence(value)
            }
            size <= 0xffffff -> {
               into.writeByte(0x74)
               into.writeIntAs3Bytes(size)
               into.writeUIntArraySequence(value)
            }
            else -> {
               into.writeByte(0x75)
               into.writeInt(size)
               into.writeUIntArraySequence(value)
            }
         }
      }
      is ULongArray -> {
         val size = value.size
         when {
            size == 0 -> {
               into.writeByte(0x76)
            }
            size <= 0xff -> {
               into.writeByte(0x77)
               into.writeIntAs1Byte(size)
               into.writeULongArraySequence(value)
            }
            size <= 0xffff -> {
               into.writeByte(0x78)
               into.writeIntAs2Bytes(size)
               into.writeULongArraySequence(value)
            }
            size <= 0xffffff -> {
               into.writeByte(0x79)
               into.writeIntAs3Bytes(size)
               into.writeULongArraySequence(value)
            }
            else -> {
               into.writeByte(0x7a)
               into.writeInt(size)
               into.writeULongArraySequence(value)
            }
         }
      }
      is String -> {
         val chars = value.toCharArray()
         val size = chars.size
         when {
            size == 0 -> {
               into.writeByte(0x7b)
            }
            size <= 0xff -> {
               into.writeByte(0x7c)
               into.writeIntAs1Byte(size)
               into.writeCharArraySequence(chars)
            }
            size <= 0xffff -> {
               into.writeByte(0x7d)
               into.writeIntAs2Bytes(size)
               into.writeCharArraySequence(chars)
            }
            size <= 0xffffff -> {
               into.writeByte(0x7e)
               into.writeIntAs3Bytes(size)
               into.writeCharArraySequence(chars)
            }
            else -> {
               into.writeByte(0x7f)
               into.writeInt(size)
               into.writeCharArraySequence(chars)
            }
         }
      }
      is List<*> -> {
         val size = value.size
         when {
            size <= 11 -> {
               into.writeByte((0xf0 + size).toByte())
            }
            size <= 0xff -> {
               into.writeUByte(0xfcU)
               into.writeIntAs1Byte(size)
            }
            size <= 0xffff -> {
               into.writeUByte(0xfdU)
               into.writeIntAs2Bytes(size)
            }
            size <= 0xffffff -> {
               into.writeUByte(0xfeU)
               into.writeIntAs3Bytes(size)
            }
            else -> {
               into.writeUByte(0xffU)
               into.writeInt(size)
            }
         }

         for (e in value) {
            serialize(e, into)
         }
      }
      is Map<*, *> -> {
         val size = value.size
         when {
            size <= 11 -> {
               into.writeByte((0xe0 + size).toByte())
            }
            size <= 0xff -> {
               into.writeUByte(0xecU)
               into.writeIntAs1Byte(size)
            }
            size <= 0xffff -> {
               into.writeUByte(0xedU)
               into.writeIntAs2Bytes(size)
            }
            size <= 0xffffff -> {
               into.writeUByte(0xeeU)
               into.writeIntAs3Bytes(size)
            }
            else -> {
               into.writeUByte(0xefU)
               into.writeInt(size)
            }
         }

         for ((k, v) in value) {
            serialize(k, into)
            serialize(v, into)
         }
      }
      is Set<*> -> {
         val size = value.size
         when {
            size <= 11 -> {
               into.writeByte((0xd0 + size).toByte())
            }
            size <= 0xff -> {
               into.writeUByte(0xdcU)
               into.writeIntAs1Byte(size)
            }
            size <= 0xffff -> {
               into.writeUByte(0xddU)
               into.writeIntAs2Bytes(size)
            }
            size <= 0xffffff -> {
               into.writeUByte(0xdeU)
               into.writeIntAs3Bytes(size)
            }
            else -> {
               into.writeUByte(0xdfU)
               into.writeInt(size)
            }
         }

         for (e in value) {
            serialize(e, into)
         }
      }
      is AndroidOsBundle -> {
         into.writeUByte(0x80U)
         into.writeBundle(value)
      }
      is AndroidOsParcelable -> {
         into.writeUByte(0x81U)
         into.writeParcelable(value)
      }
      is JavaIoSerializable -> {
         into.writeUByte(0x82U)
         into.writeSerializable(value)
      }
      else -> TODO()
   }
}

/** 符号なし1バイトで表現可能な0xffまでのInt値をシリアライズする */
private fun Sink.writeIntAs1Byte(value: Int) {
   writeUByte(value.toUByte())
}

/** 符号なし2バイトで表現可能な0xffffまでのInt値をシリアライズする */
private fun Sink.writeIntAs2Bytes(value: Int) {
   writeUShort(value.toUShort())
}

/** 符号なし3バイトで表現可能な0xffffffまでのInt値をシリアライズする */
private fun Sink.writeIntAs3Bytes(value: Int) {
   writeUByte((value shr 16).toUByte())
   writeUShort(value.toUShort())
}

/**
 * BooleanArrayを数値シーケンスとして書き込む。
 * この関数に対応する読み込み関数[readBooleanArray]は引数として要素数の指定が
 * 必要だが、この関数は要素数([BooleanArray.size])の書き込みは行わないため、
 * 呼び出し元で別途行う必要がある。
 */
private fun Sink.writeBooleanArray(value: BooleanArray) {
   value
      .asList()
      .chunked(8)
      .map {
         it.plus(List(8) { false })
            .take(8)
            .fold(0) { acc, bool -> acc shl 1 or if (bool) { 1 } else { 0 } }
            .toByte()
      }
      .forEach {
         writeByte(it)
      }
}

/**
 * ShortArrayを数値シーケンスとして書き込む。
 * この関数に対応する読み込み関数[readShortArraySequence]は引数として要素数の
 * 指定が必要だが、この関数は要素数([ShortArray.size])の書き込みは行わないため、
 * 呼び出し元で別途行う必要がある。
 */
private fun Sink.writeShortArraySequence(value: ShortArray) {
   for (v in value) {
      writeSignedIntSequenceValue(v.toInt())
   }
}

/**
 * IntArrayを数値シーケンスとして書き込む。
 * この関数に対応する読み込み関数[readIntArraySequence]は引数として要素数の
 * 指定が必要だが、この関数は要素数([IntArray.size])の書き込みは行わないため、
 * 呼び出し元で別途行う必要がある。
 */
private fun Sink.writeIntArraySequence(value: IntArray) {
   for (v in value) {
      writeSignedIntSequenceValue(v)
   }
}

/**
 * LongArrayを数値シーケンスとして書き込む。
 * この関数に対応する読み込み関数[readLongArraySequence]は引数として要素数の
 * 指定が必要だが、この関数は要素数([LongArray.size])の書き込みは行わないため、
 * 呼び出し元で別途行う必要がある。
 */
private fun Sink.writeLongArraySequence(value: LongArray) {
   for (v in value) {
      writeSignedLongSequenceValue(v)
   }
}

private fun Sink.writeFloatArray(value: FloatArray) {
   for (v in value) {
      writeFloat(v)
   }
}

private fun Sink.writeDoubleArray(value: DoubleArray) {
   for (v in value) {
      writeDouble(v)
   }
}

/**
 * CharArrayを数値シーケンスとして書き込む。
 * この関数に対応する読み込み関数[readCharArraySequence]は引数として要素数の
 * 指定が必要だが、この関数は要素数([CharArray.size])の書き込みは行わないため、
 * 呼び出し元で別途行う必要がある。
 */
private fun Sink.writeCharArraySequence(value: CharArray) {
   for (v in value) {
      writeUnsignedIntSequenceValue(v.code.toUInt())
   }
}

@ExperimentalUnsignedTypes
private fun Sink.writeUByteArray(value: UByteArray) {
   // UByteArrayの内部形式はByteArrayであるため
   // write(value.toByteArray()) の方が効率がよく見えるが、
   // toByteArray()はコピーを行うため2倍のメモリを消費する。
   for (v in value) {
      writeUByte(v)
   }
}

/**
 * UShortArrayを数値シーケンスとして書き込む。
 * この関数に対応する読み込み関数[readUShortArraySequence]は引数として要素数の
 * 指定が必要だが、この関数は要素数([UShortArray.size])の書き込みは行わないため、
 * 呼び出し元で別途行う必要がある。
 */
@ExperimentalUnsignedTypes
private fun Sink.writeUShortArraySequence(value: UShortArray) {
   for (v in value) {
      writeUnsignedIntSequenceValue(v.toUInt())
   }
}

/**
 * UIntArrayを数値シーケンスとして書き込む。
 * この関数に対応する読み込み関数[readUIntArraySequence]は引数として要素数の
 * 指定が必要だが、この関数は要素数([UIntArray.size])の書き込みは行わないため、
 * 呼び出し元で別途行う必要がある。
 */
@ExperimentalUnsignedTypes
private fun Sink.writeUIntArraySequence(value: UIntArray) {
   for (v in value) {
      writeUnsignedIntSequenceValue(v)
   }
}

/**
 * ULongArrayを数値シーケンスとして書き込む。
 * この関数に対応する読み込み関数[readULongArraySequence]は引数として要素数の
 * 指定が必要だが、この関数は要素数([ULongArray.size])の書き込みは行わないため、
 * 呼び出し元で別途行う必要がある。
 */
@ExperimentalUnsignedTypes
private fun Sink.writeULongArraySequence(value: ULongArray) {
   for (v in value) {
      writeUnsignedLongSequenceValue(v)
   }
}

internal expect fun Sink.writeBundle(value: AndroidOsBundle)
internal expect fun Sink.writeParcelable(value: AndroidOsParcelable)
internal expect fun Sink.writeSerializable(value: JavaIoSerializable)

internal fun Sink.writeSignedIntSequenceValue(value: Int) {
   when {
      value >= -64 && value <= 63 -> {
         writeByte((value and 0x7f).toByte())
      }
      value >= -8192 && value <= 8191 -> {
         writeShort((value and 0x3fff or 0x8000).toShort())
      }
      value >= -1048576 && value <= 1048575 -> {
         // write24bits(i and 0x1f_ffff or 0xc0_0000)
         writeByte((value shr 16 and 0x1f or 0xc0).toByte())
         writeShort(value.toShort())
      }
      value >= -134217728 && value <= 134217727 -> {
         writeInt(value and 0x0fffffff or 0xe0000000.toInt())
      }

      // パターンが0b11110xxx_xxxxxxxx_xxxxxxxx_xxxxxxxx_xxxxxxxxであるため
      // データが32ビット整数の場合、下位32ビットを除いた1バイト目は
      // 0b11110000か0b11110111のいずれかに確定する。
      value >= 0 -> {
         writeByte(0xf0.toByte())
         writeInt(value)
      }
      else -> {
         writeByte(0xf7.toByte())
         writeInt(value)
      }
   }
}

internal fun Sink.writeSignedLongSequenceValue(value: Long) {
   when {
      value >= -64L && value <= 63L -> {
         writeByte((value and 0x7fL).toByte())
      }
      value >= -8192L && value <= 8191L -> {
         writeShort((value and 0x3fffL or 0x8000L).toShort())
      }
      value >= -1048576L && value <= 1048575L -> {
         // write24bits(i and 0x1f_ffffL or 0xc0_0000L)
         writeByte((value shr 16 and 0x1fL or 0xc0L).toByte())
         writeShort(value.toShort())
      }
      value >= -134217728L && value <= 134217727L -> {
         writeInt((value and 0x0fffffffL or 0xe0000000L).toInt())
      }
      value >= -17179869184L && value <= 17179869183L -> {
         // write40bits(i and 0x07_ffffffffL or 0xf0_00000000L)
         writeByte((value shr 32 and 0x07L or 0xf0L).toByte())
         writeInt(value.toInt())
      }
      value >= -2199023255552L && value <= 2199023255551L -> {
         // write48bits(i and 0x03ff_ffffffffL or 0xf800_00000000L)
         writeShort((value shr 32 and 0x03ffL or 0xf800L).toShort())
         writeInt(value.toInt())
      }
      value >= -281474976710656L && value <= 281474976710655L -> {
         // write56bits(i and 0x01_ffff_ffffffffL or 0xfc_0000_00000000L)
         writeByte((value shr 48 and 0x01L or 0xfcL).toByte())
         writeShort((value shr 32).toShort())
         writeInt(value.toInt())
      }
      value >= -36028797018963968L && value <= 36028797018963967L -> {
         // 0xfe00000000000000Lが符号付き64ビット整数の範囲を超えるため
         // 同等のビット列になる負の値で記述
         writeLong(value and 0x00ffffffffffffffL or -144115188075855872L)
      }
      else -> {
         writeByte(0xff.toByte())
         writeLong(value)
      }
   }
}

internal fun Sink.writeUnsignedIntSequenceValue(value: UInt) {
   when {
      value <= 127U -> {
         writeUByte(value.toUByte())
      }
      value <= 16383U -> {
         writeUShort((value and 0x3fffU or 0x8000U).toUShort())
      }
      value <= 2097151U -> {
         // write24bits(i and 0x1f_ffff or 0xc0_0000)
         writeUByte((value shr 16 and 0x1fU or 0xc0U).toUByte())
         writeUShort(value.toUShort())
      }
      value <= 268435455U -> {
         writeUInt(value and 0x0fffffffU or 0xe0000000U.toUInt())
      }

      // パターンが0b11110xxx_xxxxxxxx_xxxxxxxx_xxxxxxxx_xxxxxxxxであるため
      // データが32ビット整数の場合、下位32ビットを除いた1バイト目は
      // 0b11110000に確定する。
      else -> {
         writeUByte(0xf0U.toUByte())
         writeUInt(value)
      }
   }
}

internal fun Sink.writeUnsignedLongSequenceValue(value: ULong) {
   when {
      value <= 127UL -> {
         writeUByte(value.toUByte())
      }
      value <= 16383UL -> {
         writeUShort((value or 0x8000UL).toUShort())
      }
      value <= 2097151UL -> {
         // write24bits(i and 0x1f_ffff or 0xc0_0000)
         writeUByte((value shr 16 or 0xc0UL).toUByte())
         writeUShort(value.toUShort())
      }
      value <= 268435455UL -> {
         writeUInt((value or 0xe0000000UL).toUInt())
      }
      value <= 34359738367UL -> {
         // write40bits(i and 0x07_ffffffffL or 0xf0_00000000L)
         writeUByte((value shr 32 or 0xf0UL).toUByte())
         writeUInt(value.toUInt())
      }
      value <= 4398046511103UL -> {
         // write48bits(i and 0x03ff_ffffffffL or 0xf800_00000000L)
         writeUShort((value shr 32 or 0xf800UL).toUShort())
         writeUInt(value.toUInt())
      }
      value <= 562949953421311UL -> {
         // write56bits(i and 0x01_ffff_ffffffffL or 0xfc_0000_00000000L)
         writeUByte((value shr 48 or 0xfcUL).toUByte())
         writeUShort((value shr 32).toUShort())
         writeUInt(value.toUInt())
      }
      value <= 72057594037927935UL -> {
         writeULong(value or 0xfe00000000000000UL)
      }
      else -> {
         writeUByte(0xffU)
         writeULong(value)
      }
   }
}
