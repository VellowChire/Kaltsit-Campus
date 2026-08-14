package com.mxchip.sdk.nordicmesh;

import android.os.Parcelable;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class MeshBeacon implements Parcelable {
    static final int MESH_BEACON = 43;
    private static final String TAG = "MeshBeacon";
    final byte[] beaconData;
    final int beaconType;

    public abstract int getBeaconType();

    public MeshBeacon(@NonNull byte[] bArr) {
        if (bArr == null) {
            throw new IllegalArgumentException("Invalid beacon data");
        }
        this.beaconData = bArr;
        this.beaconType = bArr[0];
    }
}
