package com.mxchip.sdk.nordicmesh;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.alipay.sdk.p048m.p087u.C3781i;
import com.kuaishou.weapon.p887p0.C12930bg;
import com.mxchip.sdk.nordicmesh.utils.MeshParserUtils;
import java.nio.ByteBuffer;
import java.util.Calendar;

/* JADX INFO: loaded from: classes6.dex */
public class SecureNetworkBeacon extends MeshBeacon {
    public static final int BEACON_DATA_LENGTH = 22;
    public static final Parcelable.Creator<SecureNetworkBeacon> CREATOR = new Parcelable.Creator<SecureNetworkBeacon>() { // from class: com.mxchip.sdk.nordicmesh.SecureNetworkBeacon.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SecureNetworkBeacon createFromParcel(Parcel parcel) {
            return new SecureNetworkBeacon(parcel.createByteArray());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SecureNetworkBeacon[] newArray(int i) {
            return new SecureNetworkBeacon[i];
        }
    };
    private final byte[] authenticationValue;
    private final int flags;
    private boolean isKeyRefreshActive;
    private final IvIndex ivIndex;
    private final byte[] networkId;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public SecureNetworkBeacon(@NonNull byte[] bArr) {
        super(bArr);
        byte[] bArr2 = new byte[8];
        this.networkId = bArr2;
        byte[] bArr3 = new byte[8];
        this.authenticationValue = bArr3;
        if (bArr.length != 22) {
            throw new IllegalArgumentException("Incorrect Secure Network Beacon length: " + bArr.length + ", expected: 22. Check MTU and Proxy Protocol segmentation.");
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.position(1);
        byte b = byteBufferWrap.get();
        this.flags = b;
        this.isKeyRefreshActive = (b & 1) == 1;
        boolean z = ((b & 2) >> 1) == 1;
        byteBufferWrap.get(bArr2, 0, 8);
        this.ivIndex = new IvIndex(byteBufferWrap.getInt(), z, Calendar.getInstance());
        byteBufferWrap.get(bArr3, 0, 8);
    }

    @NonNull
    public String toString() {
        return "SecureNetworkBeacon { KeyRefreshActive: " + this.isKeyRefreshActive + ", IV Index: " + this.ivIndex + ", Authentication Value: " + MeshParserUtils.bytesToHex(this.authenticationValue, true) + C3781i.f5608d;
    }

    @Override // com.mxchip.sdk.nordicmesh.MeshBeacon
    public int getBeaconType() {
        return this.beaconType;
    }

    public int getFlags() {
        return this.flags;
    }

    public boolean isKeyRefreshActive() {
        return this.isKeyRefreshActive;
    }

    public byte[] getNetworkId() {
        return this.networkId;
    }

    public IvIndex getIvIndex() {
        return this.ivIndex;
    }

    public byte[] getAuthenticationValue() {
        return this.authenticationValue;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByteArray(this.beaconData);
    }

    public boolean canOverwrite(IvIndex ivIndex, Calendar calendar, boolean z, boolean z2, boolean z3) {
        if (this.ivIndex.getIvIndex() <= ivIndex.getIvIndex() || (!z3 && this.ivIndex.getIvIndex() > ivIndex.getIvIndex() + 42)) {
            if (this.ivIndex.getIvIndex() != ivIndex.getIvIndex()) {
                return false;
            }
            if (!ivIndex.isIvUpdateActive() && this.ivIndex.isIvUpdateActive()) {
                return false;
            }
        }
        return isMinimumTimeRequirementCompleted(ivIndex, calendar, z, z2);
    }

    private boolean isMinimumTimeRequirementCompleted(IvIndex ivIndex, Calendar calendar, boolean z, boolean z2) {
        if (calendar == null) {
            return true;
        }
        int ivIndex2 = (((((this.ivIndex.getIvIndex() - ivIndex.getIvIndex()) * 2) - 1) + (ivIndex.isIvUpdateActive() ? 1 : 0)) + (!this.ivIndex.isIvUpdateActive() ? 1 : 0)) - ((z || z2) ? 1 : 0);
        int i = ivIndex2 * 96;
        int timeInMillis = (int) ((Calendar.getInstance().getTimeInMillis() - calendar.getTimeInMillis()) / C12930bg.f54279s);
        return (!z || ivIndex2 <= 1 || timeInMillis >= 192) && timeInMillis >= i;
    }
}
