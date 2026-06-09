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
               serialize1ByteInt(size, into)
               serializeBooleanArray(value, into)
            }
            size <= 0xffff -> {
               into.writeByte(0x41)
               serialize2BytesInt(size, into)
               serializeBooleanArray(value, into)
            }
            size <= 0xffffff -> {
               into.writeByte(0x42)
               serialize3BytesInt(size, into)
               serializeBooleanArray(value, into)
            }
            else -> {
               into.writeByte(0x43)
               serialize4BytesInt(size, into)
               serializeBooleanArray(value, into)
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
               serialize1ByteInt(size, into)
               into.write(value)
            }
            size <= 0xffff -> {
               into.writeByte(0x46)
               serialize2BytesInt(size, into)
               into.write(value)
            }
            size <= 0xffffff -> {
               into.writeByte(0x47)
               serialize3BytesInt(size, into)
               into.write(value)
            }
            else -> {
               into.writeByte(0x48)
               serialize4BytesInt(size, into)
               into.write(value)
            }
         }
      }
      else -> TODO()
   }
}

/** 符号なし1バイトで表現可能な0xffまでのInt値をシリアライズする */
private fun serialize1ByteInt(value: Int, into: Sink) {
   into.writeUByte(value.toUByte())
}

/** 符号なし2バイトで表現可能な0xffffまでのInt値をシリアライズする */
private fun serialize2BytesInt(value: Int, into: Sink) {
   into.writeUShort(value.toUShort())
}

/** 符号なし3バイトで表現可能な0xffffffまでのInt値をシリアライズする */
private fun serialize3BytesInt(value: Int, into: Sink) {
   into.writeUByte((value shr 16).toUByte())
   into.writeUShort(value.toUShort())
}

/** 4バイトで表現可能な0x7fffffffまでのInt値をシリアライズする */
private fun serialize4BytesInt(value: Int, into: Sink) {
   into.writeInt(value)
}

private fun serializeBooleanArray(value: BooleanArray, into: Sink) {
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
         into.writeByte(it)
      }
}

internal fun serializeSignedIntegerSequence(value: Sequence<Long>, into: Sink) {
   for (i in value) {
      when {
         i >= -64 && i <= 63 -> {
            into.writeByte((i and 0x7f).toByte())
         }
         i >= -8192 && i <= 8191 -> {
            into.writeShort((i and 0x3fff or 0x8000).toShort())
         }
         i >= -1048576 && i <= 1048575 -> {
            // write24bits(i and 0x1f_ffff or 0xc0_0000)
            into.writeByte((i shr 16 and 0x1f or 0xc0).toByte())
            into.writeShort(i.toShort())
         }
         i >= -134217728 && i <= 134217727 -> {
            into.writeInt((i and 0x0fffffff or 0xe0000000).toInt())
         }
         i >= -17179869184 && i <= 17179869183 -> {
            // write40bits(i and 0x07_ffffffff or 0xf0_00000000)
            into.writeByte((i shr 32 and 0x07 or 0xf0).toByte())
            into.writeInt(i.toInt())
         }
         i >= -2199023255552 && i <= 2199023255551 -> {
            // write48bits(i and 0x03ff_ffffffff or 0xf800_00000000)
            into.writeShort((i shr 32 and 0x03ff or 0xf800).toShort())
            into.writeInt(i.toInt())
         }
         i >= -281474976710656 && i <= 281474976710655 -> {
            // write56bits(i and 0x01_ffff_ffffffff or 0xfc_0000_00000000)
            into.writeByte((i shr 48 and 0x01 or 0xfc).toByte())
            into.writeShort((i shr 32).toShort())
            into.writeInt(i.toInt())
         }
         i >= -36028797018963968 && i <= 36028797018963967 -> {
            // 0xfe00000000000000が符号付き64ビット整数の範囲を超えるため
            // 同等のビット列になる負の値で記述
            into.writeLong(i and 0x00ffffffffffffff or -144115188075855872)
         }
         else -> {
            into.writeByte(0xff.toByte())
            into.writeLong(i)
         }
      }
   }
}
