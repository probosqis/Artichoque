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

import android.os.Bundle
import android.os.Parcelable
import kotlinx.io.Buffer
import kotlinx.parcelize.Parcelize
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs

@RunWith(RobolectricTestRunner::class)
class AndroidSerializerTest {
   @Parcelize
   data class ParcelableImpl(
      val a: Int,
      val b: String,
   ) : Parcelable

   @Test
   fun serializeBundle() {
      val buffer = Buffer()

      val originValue = Bundle()
      originValue.putInt("c", 3)
      originValue.putString("d", "d")
      originValue.putParcelable("e", ParcelableImpl(0, "A"))

      serialize(originValue, buffer)

      assertEquals(0x80.toByte(), buffer[0])

      val deserializedValue = deserialize(buffer)
      assertIs<Bundle>(deserializedValue)
      assertEquals(originValue.keySet(), deserializedValue.keySet())
      for (key in originValue.keySet()) {
         @Suppress("Deprecation")
         assertEquals(originValue.get(key), deserializedValue.get(key))
      }
   }

   @Test
   fun serializeParcelable() {
      val buffer = Buffer()

      val originValue = ParcelableImpl(0, "A")
      serialize(originValue, buffer)

      assertEquals(0x81.toByte(), buffer[0])

      val deserializedValue = deserialize(buffer)
      assertEquals(originValue, deserializedValue)
   }
}
