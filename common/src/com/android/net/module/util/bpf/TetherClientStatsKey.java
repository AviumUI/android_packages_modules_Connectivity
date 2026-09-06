/*
 * Copyright (C) 2026 The Android Open Source Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.android.net.module.util.bpf;

import android.net.MacAddress;

import androidx.annotation.NonNull;

import com.android.net.module.util.Struct;

import java.util.Objects;

/** Key type for tethering client statistics map. */
public class TetherClientStatsKey extends Struct {
    @Field(order = 0, type = Type.S32)
    public final int upstreamIfindex;

    @Field(order = 1, type = Type.S32)
    public final int downstreamIfindex;

    @Field(order = 2, type = Type.EUI48, padding = 2)
    public final MacAddress clientMac;

    public TetherClientStatsKey(final int upstreamIfindex, final int downstreamIfindex,
            @NonNull final MacAddress clientMac) {
        Objects.requireNonNull(clientMac);

        this.upstreamIfindex = upstreamIfindex;
        this.downstreamIfindex = downstreamIfindex;
        this.clientMac = clientMac;
    }

    @Override
    public String toString() {
        return String.format("upstreamIfindex: %d, downstreamIfindex: %d, clientMac: %s",
                upstreamIfindex, downstreamIfindex, clientMac);
    }
}
