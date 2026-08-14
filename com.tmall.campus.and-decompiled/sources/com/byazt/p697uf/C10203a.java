package com.byazt.p697uf;

import android.os.Parcel;
import android.os.Parcelable;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.uf.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 498, 63})
public class C10203a implements Parcelable {
    public static final Parcelable.Creator<C10203a> CREATOR = new Parcelable.Creator<C10203a>() { // from class: com.byazt.uf.a.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
        public C10203a createFromParcel(Parcel parcel) {
            return new C10203a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
        public C10203a[] newArray(int i) {
            return new C10203a[i];
        }
    };

    /* JADX INFO: renamed from: a */
    public int f46139a;

    /* JADX INFO: renamed from: dt */
    public int f46140dt;

    /* JADX INFO: renamed from: i */
    public String f46141i;

    /* JADX INFO: renamed from: t */
    public String f46142t;

    /* JADX INFO: renamed from: vf */
    public int f46143vf;

    /* JADX INFO: renamed from: w */
    public String f46144w;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public C10203a() {
        this.f46142t = "";
        this.f46141i = "";
        this.f46144w = "";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f46143vf);
        parcel.writeInt(this.f46139a);
        parcel.writeString(this.f46142t);
        parcel.writeString(this.f46141i);
        parcel.writeString(this.f46144w);
        parcel.writeInt(this.f46140dt);
    }

    public C10203a(Parcel parcel) {
        this.f46142t = "";
        this.f46141i = "";
        this.f46144w = "";
        this.f46143vf = parcel.readInt();
        this.f46139a = parcel.readInt();
        this.f46142t = parcel.readString();
        this.f46141i = parcel.readString();
        this.f46144w = parcel.readString();
        this.f46140dt = parcel.readInt();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            C10203a c10203a = (C10203a) obj;
            if (this.f46143vf == c10203a.f46143vf && this.f46139a == c10203a.f46139a) {
                String str = this.f46142t;
                if (str != null) {
                    return str.equals(c10203a.f46142t);
                }
                if (c10203a.f46142t == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        int i = ((this.f46143vf * 31) + this.f46139a) * 31;
        String str = this.f46142t;
        return i + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "";
    }
}
