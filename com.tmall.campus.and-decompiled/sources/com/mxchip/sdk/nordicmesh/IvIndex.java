package com.mxchip.sdk.nordicmesh;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Calendar;

/* JADX INFO: loaded from: classes6.dex */
public class IvIndex implements Parcelable {
    public static final Parcelable.Creator<IvIndex> CREATOR = new Parcelable.Creator<IvIndex>() { // from class: com.mxchip.sdk.nordicmesh.IvIndex.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public IvIndex createFromParcel(Parcel parcel) {
            return new IvIndex(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public IvIndex[] newArray(int i) {
            return new IvIndex[i];
        }
    };
    private boolean isIvUpdateActive;
    private final int ivIndex;
    private boolean ivRecoveryFlag;

    @Nullable
    private Calendar transitionDate;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public IvIndex(int i, boolean z, @Nullable Calendar calendar) {
        this.ivRecoveryFlag = false;
        this.ivIndex = i;
        this.isIvUpdateActive = z;
        this.transitionDate = calendar;
    }

    public IvIndex(Parcel parcel) {
        this.ivRecoveryFlag = false;
        this.ivIndex = parcel.readInt();
        this.isIvUpdateActive = parcel.readByte() != 0;
        this.ivRecoveryFlag = parcel.readByte() != 0;
    }

    @NonNull
    public String toString() {
        return "IV Index: " + this.ivIndex + ", IV Update Active: " + this.isIvUpdateActive;
    }

    public int getIvIndex() {
        return this.ivIndex;
    }

    public boolean isIvUpdateActive() {
        return this.isIvUpdateActive;
    }

    public void setIvUpdateActive(boolean z) {
        this.isIvUpdateActive = z;
    }

    public int getTransmitIvIndex() {
        int i;
        return (!this.isIvUpdateActive || (i = this.ivIndex) == 0) ? this.ivIndex : i - 1;
    }

    public boolean getIvRecoveryFlag() {
        return this.ivRecoveryFlag;
    }

    public void setIvRecoveryFlag(boolean z) {
        this.ivRecoveryFlag = z;
    }

    @Nullable
    public Calendar getTransitionDate() {
        return this.transitionDate;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.ivIndex);
        parcel.writeByte(this.isIvUpdateActive ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.ivRecoveryFlag ? (byte) 1 : (byte) 0);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        IvIndex ivIndex = (IvIndex) obj;
        if (this.ivIndex == ivIndex.ivIndex && this.isIvUpdateActive == ivIndex.isIvUpdateActive && this.ivRecoveryFlag == ivIndex.ivRecoveryFlag) {
            Calendar calendar = this.transitionDate;
            Calendar calendar2 = ivIndex.transitionDate;
            if (calendar == calendar2) {
                return true;
            }
            if (calendar != null && calendar2 != null && calendar.getTimeInMillis() == ivIndex.transitionDate.getTimeInMillis()) {
                return true;
            }
        }
        return false;
    }
}
