package p007cj.mobile.p012fw.download.beans;

import android.os.Messenger;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import p007cj.mobile._cq;
import p007cj.mobile._d1;

/* JADX INFO: loaded from: classes.dex */
public class RequestInfo implements Parcelable {
    public static final Parcelable.Creator<RequestInfo> CREATOR = new C2097_a();

    /* JADX INFO: renamed from: _a */
    public String f2929_a;

    /* JADX INFO: renamed from: _b */
    public String f2930_b;

    /* JADX INFO: renamed from: _c */
    public String f2931_c;

    /* JADX INFO: renamed from: _d */
    public int f2932_d;

    /* JADX INFO: renamed from: _e */
    public Messenger f2933_e;

    /* JADX INFO: renamed from: _f */
    public _d1 f2934_f;

    /* JADX INFO: renamed from: _g */
    public _cq f2935_g;

    /* JADX INFO: renamed from: _h */
    public boolean f2936_h;

    /* JADX INFO: renamed from: cj.mobile.fw.download.beans.RequestInfo$_a */
    public class C2097_a implements Parcelable.Creator<RequestInfo> {
        @Override // android.os.Parcelable.Creator
        public final RequestInfo createFromParcel(Parcel parcel) {
            return new RequestInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final RequestInfo[] newArray(int i) {
            return new RequestInfo[i];
        }
    }

    public RequestInfo(Parcel parcel) {
        this.f2931_c = parcel.readString();
        this.f2929_a = parcel.readString();
        this.f2930_b = parcel.readString();
        this.f2932_d = parcel.readInt();
        this.f2933_e = (Messenger) parcel.readParcelable(Messenger.class.getClassLoader());
        this.f2934_f = (_d1) parcel.readSerializable();
        this.f2936_h = parcel.readByte() != 0;
    }

    public RequestInfo(String str) {
        this.f2931_c = str;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return TextUtils.equals(this.f2931_c, ((RequestInfo) obj).f2931_c);
    }

    public final int hashCode() {
        String str = this.f2931_c;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f2931_c);
        parcel.writeString(this.f2929_a);
        parcel.writeString(this.f2930_b);
        parcel.writeInt(this.f2932_d);
        parcel.writeParcelable(this.f2933_e, i);
        parcel.writeSerializable(this.f2934_f);
        parcel.writeByte(this.f2936_h ? (byte) 1 : (byte) 0);
    }
}
