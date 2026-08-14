package com.byazt.p631rm;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.rm.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 212, 16})
public class C9784vf implements Parcelable {
    public static final Parcelable.Creator<C9784vf> CREATOR = new Parcelable.Creator<C9784vf>() { // from class: com.byazt.rm.vf.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
        public C9784vf createFromParcel(Parcel parcel) {
            return new C9784vf(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
        public C9784vf[] newArray(int i) {
            return new C9784vf[i];
        }
    };

    /* JADX INFO: renamed from: vf */
    public final IBinder f44027vf;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public C9784vf(Parcel parcel) {
        this.f44027vf = parcel.readStrongBinder();
    }

    public C9784vf(IBinder iBinder) {
        this.f44027vf = iBinder;
    }

    /* JADX INFO: renamed from: vf */
    public IBinder m47160vf() {
        return this.f44027vf;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeStrongBinder(this.f44027vf);
    }
}
