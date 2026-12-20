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
import kotlinx.io.Source
import kotlinx.io.readByteArray

internal actual fun Source.readBundle(classLoader: ClassLoader?): Bundle {
   val size = readInt()
   val serializedBytes = readByteArray(size)

   val parcel = Parcel.obtain()
   try {
      parcel.unmarshall(serializedBytes, /* offset = */ 0, size)
      parcel.setDataPosition(0)

      val bundle = Bundle.CREATOR.createFromParcel(parcel)

      if (classLoader != null) {
         bundle.classLoader = classLoader
      }

      return bundle
   } finally {
      parcel.recycle()
   }
}

internal actual fun Source.readParcelable(
   classLoader: ClassLoader?
): Parcelable? {
   val size = readInt()
   val serializedBytes = readByteArray(size)

   val parcel = Parcel.obtain()
   try {
      parcel.unmarshall(serializedBytes, /* offset = */ 0, size)
      parcel.setDataPosition(0)

      @Suppress("Deprecation")
      return parcel.readParcelable(classLoader) as Parcelable?
   } finally {
      parcel.recycle()
   }
}
