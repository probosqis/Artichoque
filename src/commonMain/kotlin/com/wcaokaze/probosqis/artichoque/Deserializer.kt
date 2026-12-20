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

import kotlinx.io.IOException
import kotlinx.io.Source
import kotlinx.io.readByteArray
import kotlinx.io.readDouble
import kotlinx.io.readFloat
import kotlinx.io.readUByte
import kotlinx.io.readUInt
import kotlinx.io.readULong
import kotlinx.io.readUShort
import kotlin.experimental.inv
import kotlin.math.ceil

internal fun deserialize(source: Source): Any? {
   val tag = source.readUByte().toInt()
   @OptIn(ExperimentalUnsignedTypes::class)
   when (tag) {
      0x00 -> return null
      0x01 -> return true
      0x02 -> return false
      0x03 -> return (-1).toByte()
      0x04 -> return 0.toByte()
      0x05 -> return source.readByte()
      0x06 -> return 0.toShort()
      0x07 -> return source.readByte().toShort()
      0x08 -> return source.readShort()
      0x09 -> return -1
      0x0a -> return 0
      0x0b -> return 1
      0x0c -> return 2
      0x0d -> return 3
      0x0e -> return 4
      0x0f -> return 5
      0x10 -> return source.readByte().toInt()
      0x11 -> return source.readShort().toInt()
      0x12 -> return source.readByte().toInt() shl 16 or (source.readShort().toInt() and 0xffff)
      0x13 -> return source.readInt()
      0x14 -> return -1L
      0x15 -> return 0L
      0x16 -> return 1L
      0x17 -> return 2L
      0x18 -> return source.readByte().toLong()
      0x19 -> return source.readShort().toLong()
      0x1a -> return source.readByte().toLong() shl 16 or (source.readShort().toLong() and 0xffff)
      0x1b -> return source.readInt().toLong()
      0x1c -> return source.readByte().toLong() shl 32 or (source.readInt().toLong() and 0xffffffff)
      0x1d -> return source.readShort().toLong() shl 32 or (source.readInt().toLong() and 0xffffffff)
      0x1e -> return (source.readByte().toLong() shl 48) or
          (source.readShort().toLong() and 0xffff shl 32) or
          (source.readInt().toLong() and 0xffffffff)
      0x1f -> return source.readLong()
      0x20 -> return -1.0f
      0x21 -> return 0.0f
      0x22 -> return 1.0f
      0x23 -> return source.readFloat()
      0x24 -> return -1.0
      0x25 -> return 0.0
      0x26 -> return 1.0
      0x27 -> return source.readDouble()
      0x28 -> return source.readByte().toInt().and(0xff).toChar()
      0x29 -> return source.readShort().toInt().and(0xffff).toChar()
      0x2a -> return 0.toUByte()
      0x2b -> return source.readUByte()
      0x2c -> return 0.toUShort()
      0x2d -> return source.readUByte().toUShort()
      0x2e -> return source.readUShort()
      0x2f -> return 0.toUInt()
      0x30 -> return 1.toUInt()
      0x31 -> return source.readUByte().toUInt()
      0x32 -> return source.readUShort().toUInt()
      0x33 -> return source.readUByte().toUInt() shl 16 or source.readUShort().toUInt()
      0x34 -> return source.readUInt()
      0x35 -> return 0.toULong()
      0x36 -> return 1.toULong()
      0x37 -> return source.readUByte().toULong()
      0x38 -> return source.readUShort().toULong()
      0x39 -> return source.readUByte().toULong() shl 16 or source.readUShort().toULong()
      0x3a -> return source.readUInt().toULong()
      0x3b -> return source.readUByte().toULong() shl 32 or source.readUInt().toULong()
      0x3c -> return source.readUShort().toULong() shl 32 or source.readUInt().toULong()
      0x3d -> return source.readUByte().toULong() shl 48 or
          (source.readUShort().toULong() shl 32) or
          source.readUInt().toULong()
      0x3e -> return source.readULong()
      0x3f -> return BooleanArray(0)
      0x40 -> {
         val size = source.read1ByteAsInt()
         return source.readBooleanArray(size)
      }
      0x41 -> {
         val size = source.read2BytesAsInt()
         return source.readBooleanArray(size)
      }
      0x42 -> {
         val size = source.read3BytesAsInt()
         return source.readBooleanArray(size)
      }
      0x43 -> {
         val size = source.readInt()
         return source.readBooleanArray(size)
      }
      0x44 -> return ByteArray(0)
      0x45 -> {
         val size = source.read1ByteAsInt()
         return source.readByteArray(size)
      }
      0x46 -> {
         val size = source.read2BytesAsInt()
         return source.readByteArray(size)
      }
      0x47 -> {
         val size = source.read3BytesAsInt()
         return source.readByteArray(size)
      }
      0x48 -> {
         val size = source.readInt()
         return source.readByteArray(size)
      }
      0x49 -> return ShortArray(0)
      0x4a -> {
         val size = source.read1ByteAsInt()
         return source.readShortArraySequence(size)
      }
      0x4b -> {
         val size = source.read2BytesAsInt()
         return source.readShortArraySequence(size)
      }
      0x4c -> {
         val size = source.read3BytesAsInt()
         return source.readShortArraySequence(size)
      }
      0x4d -> {
         val size = source.readInt()
         return source.readShortArraySequence(size)
      }
      0x4e -> return IntArray(0)
      0x4f -> {
         val size = source.read1ByteAsInt()
         return source.readIntArraySequence(size)
      }
      0x50 -> {
         val size = source.read2BytesAsInt()
         return source.readIntArraySequence(size)
      }
      0x51 -> {
         val size = source.read3BytesAsInt()
         return source.readIntArraySequence(size)
      }
      0x52 -> {
         val size = source.readInt()
         return source.readIntArraySequence(size)
      }
      0x53 -> return LongArray(0)
      0x54 -> {
         val size = source.read1ByteAsInt()
         return source.readLongArraySequence(size)
      }
      0x55 -> {
         val size = source.read2BytesAsInt()
         return source.readLongArraySequence(size)
      }
      0x56 -> {
         val size = source.read3BytesAsInt()
         return source.readLongArraySequence(size)
      }
      0x57 -> {
         val size = source.readInt()
         return source.readLongArraySequence(size)
      }
      0x58 -> return FloatArray(0)
      0x59 -> {
         val size = source.read1ByteAsInt()
         return source.readFloatArray(size)
      }
      0x5a -> {
         val size = source.read2BytesAsInt()
         return source.readFloatArray(size)
      }
      0x5b -> {
         val size = source.read3BytesAsInt()
         return source.readFloatArray(size)
      }
      0x5c -> {
         val size = source.readInt()
         return source.readFloatArray(size)
      }
      0x5d -> return DoubleArray(0)
      0x5e -> {
         val size = source.read1ByteAsInt()
         return source.readDoubleArray(size)
      }
      0x5f -> {
         val size = source.read2BytesAsInt()
         return source.readDoubleArray(size)
      }
      0x60 -> {
         val size = source.read3BytesAsInt()
         return source.readDoubleArray(size)
      }
      0x61 -> {
         val size = source.readInt()
         return source.readDoubleArray(size)
      }
      0x62 -> return CharArray(0)
      0x63 -> {
         val size = source.read1ByteAsInt()
         return source.readCharArraySequence(size)
      }
      0x64 -> {
         val size = source.read2BytesAsInt()
         return source.readCharArraySequence(size)
      }
      0x65 -> {
         val size = source.read3BytesAsInt()
         return source.readCharArraySequence(size)
      }
      0x66 -> {
         val size = source.readInt()
         return source.readCharArraySequence(size)
      }
      0x67 -> return UByteArray(0)
      0x68 -> {
         val size = source.read1ByteAsInt()
         return source.readUByteArray(size)
      }
      0x69 -> {
         val size = source.read2BytesAsInt()
         return source.readUByteArray(size)
      }
      0x6a -> {
         val size = source.read3BytesAsInt()
         return source.readUByteArray(size)
      }
      0x6b -> {
         val size = source.readInt()
         return source.readUByteArray(size)
      }
      0x6c -> return UShortArray(0)
      0x6d -> {
         val size = source.read1ByteAsInt()
         return source.readUShortArraySequence(size)
      }
      0x6e -> {
         val size = source.read2BytesAsInt()
         return source.readUShortArraySequence(size)
      }
      0x6f -> {
         val size = source.read3BytesAsInt()
         return source.readUShortArraySequence(size)
      }
      0x70 -> {
         val size = source.readInt()
         return source.readUShortArraySequence(size)
      }
      0x71 -> return UIntArray(0)
      0x72 -> {
         val size = source.read1ByteAsInt()
         return source.readUIntArraySequence(size)
      }
      0x73 -> {
         val size = source.read2BytesAsInt()
         return source.readUIntArraySequence(size)
      }
      0x74 -> {
         val size = source.read3BytesAsInt()
         return source.readUIntArraySequence(size)
      }
      0x75 -> {
         val size = source.readInt()
         return source.readUIntArraySequence(size)
      }
      0x76 -> return ULongArray(0)
      0x77 -> {
         val size = source.read1ByteAsInt()
         return source.readULongArraySequence(size)
      }
      0x78 -> {
         val size = source.read2BytesAsInt()
         return source.readULongArraySequence(size)
      }
      0x79 -> {
         val size = source.read3BytesAsInt()
         return source.readULongArraySequence(size)
      }
      0x7a -> {
         val size = source.readInt()
         return source.readULongArraySequence(size)
      }
      0x7b -> return String()
      0x7c -> {
         val size = source.read1ByteAsInt()
         val chars = source.readCharArraySequence(size)
         return String(chars)
      }
      0x7d -> {
         val size = source.read2BytesAsInt()
         val chars = source.readCharArraySequence(size)
         return String(chars)
      }
      0x7e -> {
         val size = source.read3BytesAsInt()
         val chars = source.readCharArraySequence(size)
         return String(chars)
      }
      0x7f -> {
         val size = source.readInt()
         val chars = source.readCharArraySequence(size)
         return String(chars)
      }
      0x80 -> {
         return source.readBundle()
      }
      0x81 -> {
         return source.readParcelable()
      }
      0x82 -> {
         return source.readSerializable()
      }
      else -> {
         // バイトコード上でLOOKUPSWITCHになるので別のwhenに分けて実装する
         when (tag and 0xf0) {
            0xf0 -> {
               val tag = tag and 0x0f
               val size = when {
                  tag <= 11 -> tag
                  tag == 12 -> source.read1ByteAsInt()
                  tag == 13 -> source.read2BytesAsInt()
                  tag == 14 -> source.read3BytesAsInt()
                  else      -> source.readInt()
               }

               return List(size) {
                  deserialize(source)
               }
            }
            0xe0 -> {
               val tag = tag and 0x0f
               val size = when {
                  tag <= 11 -> tag
                  tag == 12 -> source.read1ByteAsInt()
                  tag == 13 -> source.read2BytesAsInt()
                  tag == 14 -> source.read3BytesAsInt()
                  else      -> source.readInt()
               }

               return buildMap {
                  repeat (size) {
                     val key   = deserialize(source)
                     val value = deserialize(source)
                     put(key, value)
                  }
               }
            }
            0xd0 -> {
               val tag = tag and 0x0f
               val size = when {
                  tag <= 11 -> tag
                  tag == 12 -> source.read1ByteAsInt()
                  tag == 13 -> source.read2BytesAsInt()
                  tag == 14 -> source.read3BytesAsInt()
                  else      -> source.readInt()
               }

               return buildSet {
                  repeat (size) {
                     val value = deserialize(source)
                     add(value)
                  }
               }
            }
            else -> TODO()
         }
      }
   }
}

/** 1バイト読み込み符号なし整数と解釈してInt値をデシリアライズする */
private fun Source.read1ByteAsInt(): Int
   = readUByte().toInt()

/** 2バイト読み込み符号なし整数と解釈してInt値をデシリアライズする */
private fun Source.read2BytesAsInt(): Int
   = readUShort().toInt()

/** 3バイト読み込み符号なし整数と解釈してInt値をデシリアライズする */
private fun Source.read3BytesAsInt(): Int
   = readUByte().toInt() shl 16 or readUShort().toInt()

private fun Source.readBooleanArray(elementCount: Int): BooleanArray {
   val byteCount = ceil(elementCount.toFloat() / 8.0f).toInt()

   return readByteArray(byteCount)
      .flatMap { boolChunk ->
         List(8) { 0x80 shr it }
            .map { boolChunk.toInt() and it != 0 }
      }
      .take(elementCount)
      .toBooleanArray()
}

private fun Source.readShortArraySequence(elementCount: Int): ShortArray {
   return ShortArray(elementCount) {
      readSignedIntSequenceValue()
         .also { check(it in Short.MIN_VALUE..Short.MAX_VALUE) }
         .toShort()
   }
}

private fun Source.readIntArraySequence(elementCount: Int): IntArray {
   return IntArray(elementCount) {
      readSignedIntSequenceValue()
   }
}

private fun Source.readLongArraySequence(elementCount: Int): LongArray {
   return LongArray(elementCount) {
      readSignedLongSequenceValue()
   }
}

private fun Source.readFloatArray(elementCount: Int): FloatArray {
   return FloatArray(elementCount) {
      readFloat()
   }
}

private fun Source.readDoubleArray(elementCount: Int): DoubleArray {
   return DoubleArray(elementCount) {
      readDouble()
   }
}

private fun Source.readCharArraySequence(elementCount: Int): CharArray {
   return CharArray(elementCount) {
      Char(
         readUnsignedIntSequenceValue()
            .also { check(it < UShort.MAX_VALUE) }
            .toUShort()
      )
   }
}

@ExperimentalUnsignedTypes
private fun Source.readUByteArray(elementCount: Int): UByteArray {
   // UByteArrayの内部形式はByteArrayであるため
   // readByteArray().toUByteArray() の方が効率がよく見えるが、
   // toUByteArray()はコピーを行うため2倍のメモリを消費する。
   return UByteArray(elementCount) {
      readUByte()
   }
}

@ExperimentalUnsignedTypes
private fun Source.readUShortArraySequence(elementCount: Int): UShortArray {
   return UShortArray(elementCount) {
      readUnsignedIntSequenceValue()
         .also { check(it < UShort.MAX_VALUE) }
         .toUShort()
   }
}

@ExperimentalUnsignedTypes
private fun Source.readUIntArraySequence(elementCount: Int): UIntArray {
   return UIntArray(elementCount) {
      readUnsignedIntSequenceValue()
   }
}

@ExperimentalUnsignedTypes
private fun Source.readULongArraySequence(elementCount: Int): ULongArray {
   return ULongArray(elementCount) {
      readUnsignedLongSequenceValue()
   }
}

internal expect fun Source.readBundle(
   classLoader: JavaLangClassLoader? = null
): AndroidOsBundle

internal expect fun Source.readParcelable(
   classLoader: JavaLangClassLoader? = null
): AndroidOsParcelable?

internal expect fun Source.readSerializable(): Any

internal fun Source.readSignedIntSequenceValue(): Int {
   val firstByte = readByte()
   when (firstByte.inv().countLeadingZeroBits()) {
      0 -> {
         return if (firstByte.toInt() and 0x40 == 0) {
            firstByte.toInt()
         } else {
            firstByte.toInt() or (-1 shl 7)
         }
      }
      1 -> {
         val secondByte = readByte()
         return if (firstByte.toInt() and 0x20 == 0) {
            (firstByte.toInt() and 0x3f shl 8) or (secondByte.toInt() and 0xff)
         } else {
            (firstByte.toInt()          shl 8) or (secondByte.toInt() and 0xff) or (-1 shl 14)
         }
      }
      2 -> {
         val secondBytes = readShort()
         return if (firstByte.toInt() and 0x10 == 0) {
            (firstByte.toInt() and 0x1f shl 16) or (secondBytes.toInt() and 0xffff)
         } else {
            (firstByte.toInt()          shl 16) or (secondBytes.toInt() and 0xffff) or (-1 shl 21)
         }
      }
      3 -> {
         val secondByte = readByte()
         val thirdBytes = readShort()
         return if (firstByte.toInt() and 0x08 == 0) {
            (firstByte.toInt() and 0x0f shl 24) or (secondByte.toInt() and 0xff shl 16) or (thirdBytes.toInt() and 0xffff)
         } else {
            (firstByte.toInt()          shl 24) or (secondByte.toInt() and 0xff shl 16) or (thirdBytes.toInt() and 0xffff) or (-1 shl 28)
         }
      }
      4 -> {
         val secondBytes = readInt()

         fun throwIOException(): Nothing {
            val hexSequence = buildString {
               append(firstByte.toHexString())
               append(secondBytes.toHexString())
            }
            throw IOException("Invalid integer sequence value found ($hexSequence)")
         }

         // パターンが0b11110xxx_xxxxxxxx_xxxxxxxx_xxxxxxxx_xxxxxxxxであるため
         // データが32ビット整数の場合、下位32ビットを除いた1バイト目は
         // 0b11110000か0b11110111のいずれかに確定する。
         return when (firstByte) {
            0xf0.toByte() -> {
               if (secondBytes < 0) { throwIOException() }
               secondBytes
            }
            0xf7.toByte() -> {
               if (secondBytes > 0) { throwIOException() }
               secondBytes
            }
            else -> throwIOException()
         }
      }
      else -> throw IOException(
         "Invalid integer sequence value found (${firstByte.toHexString()})"
      )
   }
}

internal fun Source.readSignedLongSequenceValue(): Long {
   val firstByte = readByte()
   when (firstByte.inv().countLeadingZeroBits()) {
      0 -> {
         return if (firstByte.toInt() and 0x40 == 0) {
            firstByte.toLong()
         } else {
            firstByte.toLong() or (-1L shl 7)
         }
      }
      1 -> {
         val secondByte = readByte()
         return if (firstByte.toInt() and 0x20 == 0) {
            (firstByte.toLong() and 0x3fL shl 8) or (secondByte.toLong() and 0xffL)
         } else {
            (firstByte.toLong()           shl 8) or (secondByte.toLong() and 0xffL) or (-1L shl 14)
         }
      }
      2 -> {
         val secondBytes = readShort()
         return if (firstByte.toInt() and 0x10 == 0) {
            (firstByte.toLong() and 0x1fL shl 16) or (secondBytes.toLong() and 0xffffL)
         } else {
            (firstByte.toLong()           shl 16) or (secondBytes.toLong() and 0xffffL) or (-1L shl 21)
         }
      }
      3 -> {
         val secondByte = readByte()
         val thirdBytes = readShort()
         return if (firstByte.toInt() and 0x08 == 0) {
            (firstByte.toLong() and 0x0fL shl 24) or (secondByte.toLong() and 0xffL shl 16) or (thirdBytes.toLong() and 0xffffL)
         } else {
            (firstByte.toLong()           shl 24) or (secondByte.toLong() and 0xffL shl 16) or (thirdBytes.toLong() and 0xffffL) or (-1L shl 28)
         }
      }
      4 -> {
         val secondBytes = readInt()
         return if (firstByte.toInt() and 0x04 == 0) {
            (firstByte.toLong() and 0x07L shl 32) or (secondBytes.toLong() and 0xffffffffL)
         } else {
            (firstByte.toLong()           shl 32) or (secondBytes.toLong() and 0xffffffffL) or (-1L shl 35)
         }
      }
      5 -> {
         val secondByte = readByte()
         val thirdBytes = readInt()
         return if (firstByte.toInt() and 0x02 == 0) {
            (firstByte.toLong() and 0x03L shl 40) or (secondByte.toLong() and 0xffL shl 32) or (thirdBytes.toLong() and 0xffffffffL)
         } else {
            (firstByte.toLong()           shl 40) or (secondByte.toLong() and 0xffL shl 32) or (thirdBytes.toLong() and 0xffffffffL) or (-1L shl 42)
         }
      }
      6 -> {
         val secondBytes = readShort()
         val thirdBytes = readInt()
         return if (firstByte.toInt() and 0x01 == 0) {
            (firstByte.toLong() and 0x01L shl 48) or (secondBytes.toLong() and 0xffffL shl 32) or (thirdBytes.toLong() and 0xffffffffL)
         } else {
            (firstByte.toLong()           shl 48) or (secondBytes.toLong() and 0xffffL shl 32) or (thirdBytes.toLong() and 0xffffffffL) or (-1L shl 49)
         }
      }
      7 -> {
         val secondByte = readByte()
         val thirdBytes = readShort()
         val fourthBytes = readInt()
         return (secondByte.toLong() shl 48) or (thirdBytes.toLong() and 0xffffL shl 32) or (fourthBytes.toLong() and 0xffffffffL)
      }
      else -> {
         return readLong()
      }
   }
}

internal fun Source.readUnsignedIntSequenceValue(): UInt {
   val firstByte = readUByte()
   when (firstByte.inv().countLeadingZeroBits()) {
      0 -> {
         return firstByte.toUInt()
      }
      1 -> {
         val secondByte = readUByte()
         return (firstByte.toUInt() and 0x3fU shl 8) or secondByte.toUInt()
      }
      2 -> {
         val secondBytes = readUShort()
         return (firstByte.toUInt() and 0x1fU shl 16) or secondBytes.toUInt()
      }
      3 -> {
         val secondByte = readUByte()
         val thirdBytes = readUShort()
         return (firstByte.toUInt() and 0x0fU shl 24) or (secondByte.toUInt() shl 16) or thirdBytes.toUInt()
      }
      4 -> {
         val secondBytes = readUInt()

         fun throwIOException(): Nothing {
            val hexSequence = buildString {
               append(firstByte.toHexString())
               append(secondBytes.toHexString())
            }
            throw IOException("Invalid integer sequence value found ($hexSequence)")
         }

         // パターンが0b11110xxx_xxxxxxxx_xxxxxxxx_xxxxxxxx_xxxxxxxxであるため
         // データが32ビット整数の場合、下位32ビットを除いた1バイト目は
         // 0b11110000に確定する。
         if (firstByte != 0xf0U.toUByte()) { throwIOException() }

         return secondBytes
      }
      else -> throw IOException(
         "Invalid integer sequence value found (${firstByte.toHexString()})"
      )
   }
}

internal fun Source.readUnsignedLongSequenceValue(): ULong {
   val firstByte = readUByte()
   when (firstByte.inv().countLeadingZeroBits()) {
      0 -> {
         return firstByte.toULong()
      }
      1 -> {
         val secondByte = readUByte()
         return (firstByte.toULong() and 0x3fUL shl 8) or secondByte.toULong()
      }
      2 -> {
         val secondBytes = readUShort()
         return (firstByte.toULong() and 0x1fUL shl 16) or secondBytes.toULong()
      }
      3 -> {
         val secondByte = readUByte()
         val thirdBytes = readUShort()
         return (firstByte.toULong() and 0x0fUL shl 24) or (secondByte.toULong() shl 16) or thirdBytes.toULong()
      }
      4 -> {
         val secondBytes = readUInt()
         return (firstByte.toULong() and 0x07UL shl 32) or secondBytes.toULong()
      }
      5 -> {
         val secondByte = readUByte()
         val thirdBytes = readUInt()
         return (firstByte.toULong() and 0x03UL shl 40) or (secondByte.toULong() shl 32) or thirdBytes.toULong()
      }
      6 -> {
         val secondBytes = readUShort()
         val thirdBytes = readUInt()
         return (firstByte.toULong() and 0x01UL shl 48) or (secondBytes.toULong() shl 32) or thirdBytes.toULong()
      }
      7 -> {
         val secondByte = readUByte()
         val thirdBytes = readUShort()
         val fourthBytes = readUInt()
         return (secondByte.toULong() shl 48) or (thirdBytes.toULong() shl 32) or fourthBytes.toULong()
      }
      else -> {
         return readULong()
      }
   }
}
