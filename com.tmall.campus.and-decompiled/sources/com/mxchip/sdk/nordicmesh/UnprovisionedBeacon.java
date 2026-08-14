package com.mxchip.sdk.nordicmesh;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.nio.ByteBuffer;
import java.util.UUID;

/* JADX INFO: loaded from: classes6.dex */
public class UnprovisionedBeacon extends MeshBeacon {
    private static final int BEACON_DATA_LENGTH = 19;
    public static final Parcelable.Creator<UnprovisionedBeacon> CREATOR = new Parcelable.Creator<UnprovisionedBeacon>() { // from class: com.mxchip.sdk.nordicmesh.UnprovisionedBeacon.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public UnprovisionedBeacon createFromParcel(Parcel parcel) {
            return new UnprovisionedBeacon(parcel.createByteArray());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public UnprovisionedBeacon[] newArray(int i) {
            return new UnprovisionedBeacon[i];
        }
    };
    private static final int OOB_INDEX = 17;
    private static final int URI_HASH_INDEX = 19;
    private final byte[] oobInformation;
    private final byte[] uriHash;
    private final UUID uuid;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public UnprovisionedBeacon(@NonNull byte[] bArr) {
        super(bArr);
        byte[] bArr2 = new byte[2];
        this.oobInformation = bArr2;
        byte[] bArr3 = new byte[4];
        this.uriHash = bArr3;
        if (bArr.length < 19) {
            throw new IllegalArgumentException("Invalid unprovisioned beacon data");
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.position(1);
        this.uuid = new UUID(byteBufferWrap.getLong(), byteBufferWrap.getLong());
        byteBufferWrap.get(bArr2, 0, 2);
        if (byteBufferWrap.remaining() == 4) {
            byteBufferWrap.get(bArr3, 0, 4);
        }
    }

    @Override // com.mxchip.sdk.nordicmesh.MeshBeacon
    public int getBeaconType() {
        return this.beaconType;
    }

    public UUID getUuid() {
        return this.uuid;
    }

    public byte[] getOobInformation() {
        return this.oobInformation;
    }

    public byte[] getUriHash() {
        return this.uriHash;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByteArray(this.beaconData);
    }
}
