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
            value >= 0xff80.toShort() && value <= 0x007f.toShort() -> {
               into.writeByte(0x07)
               into.writeByte(value.toByte())
            }
            else -> {
               into.writeByte(0x08)
               into.writeShort(value)
            }
         }
      }
      else -> TODO()
   }
}
