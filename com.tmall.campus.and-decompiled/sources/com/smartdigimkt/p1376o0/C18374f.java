package com.smartdigimkt.p1376o0;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.metadata.id3.ChapterFrame;
import com.smartdigimkt.p1420v0.AbstractC19100t;
import java.util.Arrays;

/* JADX INFO: renamed from: com.smartdigimkt.o0.f */
/* JADX INFO: loaded from: classes6.dex */
public final class C18374f extends AbstractC18383o {
    public static final Parcelable.Creator<C18374f> CREATOR = new C18373e();

    /* JADX INFO: renamed from: b */
    public final String f68049b;

    /* JADX INFO: renamed from: c */
    public final int f68050c;

    /* JADX INFO: renamed from: d */
    public final int f68051d;

    /* JADX INFO: renamed from: e */
    public final long f68052e;

    /* JADX INFO: renamed from: f */
    public final long f68053f;

    /* JADX INFO: renamed from: g */
    public final AbstractC18383o[] f68054g;

    public C18374f(String str, int i, int i2, long j, long j2, AbstractC18383o[] abstractC18383oArr) {
        super(ChapterFrame.f52489ID);
        this.f68049b = str;
        this.f68050c = i;
        this.f68051d = i2;
        this.f68052e = j;
        this.f68053f = j2;
        this.f68054g = abstractC18383oArr;
    }

    @Override // com.smartdigimkt.p1376o0.AbstractC18383o, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C18374f.class != obj.getClass()) {
            return false;
        }
        C18374f c18374f = (C18374f) obj;
        return this.f68050c == c18374f.f68050c && this.f68051d == c18374f.f68051d && this.f68052e == c18374f.f68052e && this.f68053f == c18374f.f68053f && AbstractC19100t.m78043a(this.f68049b, c18374f.f68049b) && Arrays.equals(this.f68054g, c18374f.f68054g);
    }

    public final int hashCode() {
        int i = (((((((this.f68050c + 527) * 31) + this.f68051d) * 31) + ((int) this.f68052e)) * 31) + ((int) this.f68053f)) * 31;
        String str = this.f68049b;
        return i + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f68049b);
        parcel.writeInt(this.f68050c);
        parcel.writeInt(this.f68051d);
        parcel.writeLong(this.f68052e);
        parcel.writeLong(this.f68053f);
        parcel.writeInt(this.f68054g.length);
        for (AbstractC18383o abstractC18383o : this.f68054g) {
            parcel.writeParcelable(abstractC18383o, 0);
        }
    }

    public C18374f(Parcel parcel) {
        super(ChapterFrame.f52489ID);
        this.f68049b = parcel.readString();
        this.f68050c = parcel.readInt();
        this.f68051d = parcel.readInt();
        this.f68052e = parcel.readLong();
        this.f68053f = parcel.readLong();
        int i = parcel.readInt();
        this.f68054g = new AbstractC18383o[i];
        for (int i2 = 0; i2 < i; i2++) {
            this.f68054g[i2] = (AbstractC18383o) parcel.readParcelable(AbstractC18383o.class.getClassLoader());
        }
    }
}
