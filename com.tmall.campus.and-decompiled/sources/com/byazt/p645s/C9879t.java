package com.byazt.p645s;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.byazt.p675tg.InterfaceC10114vf;
import com.p1574uc.crashsdk.export.LogType;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;

/* JADX INFO: renamed from: com.byazt.s.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, LogType.UNEXP_OTHER, 15})
public class C9879t implements Parcelable, Comparable {
    public static final Parcelable.Creator<C9879t> CREATOR = new Parcelable.Creator<C9879t>() { // from class: com.byazt.s.t.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
        public C9879t createFromParcel(Parcel parcel) {
            return new C9879t(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
        public C9879t[] newArray(int i) {
            return new C9879t[i];
        }
    };

    /* JADX INFO: renamed from: a */
    public final String f44474a;

    /* JADX INFO: renamed from: vf */
    public final String f44475vf;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public C9879t(String str, String str2) {
        this.f44475vf = str;
        this.f44474a = str2;
    }

    public C9879t(Parcel parcel) {
        this.f44475vf = parcel.readString();
        this.f44474a = parcel.readString();
    }

    /* JADX INFO: renamed from: vf */
    public String m47636vf() {
        return this.f44475vf;
    }

    /* JADX INFO: renamed from: a */
    public String m47635a() {
        return this.f44474a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f44475vf);
        parcel.writeString(this.f44474a);
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        if (!(obj instanceof C9879t)) {
            return 1;
        }
        C9879t c9879t = (C9879t) obj;
        if (TextUtils.equals(this.f44475vf, c9879t.m47636vf())) {
            return 0;
        }
        String str = this.f44475vf;
        if (str == null) {
            return -1;
        }
        int iCompareTo = str.compareTo(c9879t.m47636vf());
        if (iCompareTo > 0) {
            return 1;
        }
        return iCompareTo < 0 ? -1 : 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            C9879t c9879t = (C9879t) obj;
            if (TextUtils.equals(this.f44475vf, c9879t.f44475vf) && TextUtils.equals(this.f44474a, c9879t.f44474a)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f44475vf;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f44474a;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "HttpHeader{name='" + this.f44475vf + DinamicTokenizer.TokenSQ + ", value='" + this.f44474a + DinamicTokenizer.TokenSQ + DinamicTokenizer.TokenRBR;
    }
}
