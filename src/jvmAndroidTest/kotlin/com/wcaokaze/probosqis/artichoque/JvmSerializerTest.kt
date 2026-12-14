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
import java.io.Serializable
import kotlin.test.Test
import kotlin.test.assertEquals

class JvmSerializerTest {
   private data class SerializableImpl(
      val a: Int,
      val b: String,
   ) : Serializable

   @Test
   fun serializeSerializable() {
      val buffer = Buffer()

      val originValue = SerializableImpl(0, "A")
      serialize(originValue, buffer)

      assertEquals(0x82.toByte(), buffer[0])

      val deserializedValue = deserialize(buffer)
      assertEquals(originValue, deserializedValue)
   }
}
