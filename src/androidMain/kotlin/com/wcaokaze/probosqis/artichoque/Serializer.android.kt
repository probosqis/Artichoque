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
import android.os.Parcel
import android.os.Parcelable
import kotlinx.io.Sink

internal actual fun Sink.writeBundle(value: Bundle) {
   val parcel = Parcel.obtain()
   val serializedBytes = try {
      value.writeToParcel(parcel, /* flags = */ 0)
      parcel.marshall()
   } finally {
      parcel.recycle()
   }

   writeInt(serializedBytes.size)
   write(serializedBytes)
}

internal actual fun Sink.writeParcelable(value: Parcelable) {
   val parcel = Parcel.obtain()
   val serializedBytes = try {
      parcel.writeParcelable(value, 0)
      parcel.marshall()
   } finally {
      parcel.recycle()
   }

   writeInt(serializedBytes.size)
   write(serializedBytes)
}
