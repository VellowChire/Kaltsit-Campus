package com.mxchip.sdk.nordicmesh;

import android.os.Parcel;
import android.os.Parcelable;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;

/* JADX INFO: loaded from: classes6.dex */
public class Features implements Parcelable {
    public static final Parcelable.Creator<Features> CREATOR = new Parcelable.Creator<Features>() { // from class: com.mxchip.sdk.nordicmesh.Features.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Features createFromParcel(Parcel parcel) {
            return new Features(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Features[] newArray(int i) {
            return new Features[i];
        }
    };
    public static final int DISABLED = 0;
    public static final int ENABLED = 1;
    public static final int UNSUPPORTED = 2;
    private int friend;
    private int lowPower;
    private int proxy;
    private int relay;

    private short bitValue(int i) {
        return i != 1 ? (short) 0 : (short) 1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Features(int i, int i2, int i3, int i4) {
        this.friend = i;
        this.lowPower = i2;
        this.proxy = i3;
        this.relay = i4;
    }

    private Features(Parcel parcel) {
        this.friend = parcel.readInt();
        this.lowPower = parcel.readInt();
        this.proxy = parcel.readInt();
        this.relay = parcel.readInt();
    }

    public String toString() {
        return "Features{friend=" + this.friend + ", lowPower=" + this.lowPower + ", proxy=" + this.proxy + ", relay=" + this.relay + DinamicTokenizer.TokenRBR;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.friend);
        parcel.writeInt(this.lowPower);
        parcel.writeInt(this.proxy);
        parcel.writeInt(this.relay);
    }

    public int getFriend() {
        return this.friend;
    }

    public void setFriend(int i) {
        this.friend = i;
    }

    public int getLowPower() {
        return this.lowPower;
    }

    public void setLowPower(int i) {
        this.lowPower = i;
    }

    public int getProxy() {
        return this.proxy;
    }

    public void setProxy(int i) {
        this.proxy = i;
    }

    public int getRelay() {
        return this.relay;
    }

    public void setRelay(int i) {
        this.relay = i;
    }

    public boolean isFriendFeatureSupported() {
        return this.friend != 2;
    }

    public boolean isRelayFeatureSupported() {
        return this.relay != 2;
    }

    public boolean isProxyFeatureSupported() {
        return this.proxy != 2;
    }

    public boolean isLowPowerFeatureSupported() {
        return this.lowPower != 2;
    }

    public int assembleFeatures() {
        return (bitValue(this.lowPower) << 3) | (bitValue(this.friend) << 2) | (bitValue(this.proxy) << 1) | bitValue(this.relay);
    }
}
