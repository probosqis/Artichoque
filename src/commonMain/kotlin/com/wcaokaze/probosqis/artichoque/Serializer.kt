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
      else -> TODO()
   }
}
