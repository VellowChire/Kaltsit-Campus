package com.smartdigimkt.p1376o0;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.metadata.id3.ChapterTocFrame;
import com.smartdigimkt.p1420v0.AbstractC19100t;
import java.util.Arrays;

/* JADX INFO: renamed from: com.smartdigimkt.o0.h */
/* JADX INFO: loaded from: classes6.dex */
public final class C18376h extends AbstractC18383o {
    public static final Parcelable.Creator<C18376h> CREATOR = new C18375g();

    /* JADX INFO: renamed from: b */
    public final String f68055b;

    /* JADX INFO: renamed from: c */
    public final boolean f68056c;

    /* JADX INFO: renamed from: d */
    public final boolean f68057d;

    /* JADX INFO: renamed from: e */
    public final String[] f68058e;

    /* JADX INFO: renamed from: f */
    public final AbstractC18383o[] f68059f;

    public C18376h(String str, boolean z, boolean z2, String[] strArr, AbstractC18383o[] abstractC18383oArr) {
        super(ChapterTocFrame.f52490ID);
        this.f68055b = str;
        this.f68056c = z;
        this.f68057d = z2;
        this.f68058e = strArr;
        this.f68059f = abstractC18383oArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C18376h.class != obj.getClass()) {
            return false;
        }
        C18376h c18376h = (C18376h) obj;
        return this.f68056c == c18376h.f68056c && this.f68057d == c18376h.f68057d && AbstractC19100t.m78043a(this.f68055b, c18376h.f68055b) && Arrays.equals(this.f68058e, c18376h.f68058e) && Arrays.equals(this.f68059f, c18376h.f68059f);
    }

    public final int hashCode() {
        int i = ((((this.f68056c ? 1 : 0) + 527) * 31) + (this.f68057d ? 1 : 0)) * 31;
        String str = this.f68055b;
        return i + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f68055b);
        parcel.writeByte(this.f68056c ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f68057d ? (byte) 1 : (byte) 0);
        parcel.writeStringArray(this.f68058e);
        parcel.writeInt(this.f68059f.length);
        for (AbstractC18383o abstractC18383o : this.f68059f) {
            parcel.writeParcelable(abstractC18383o, 0);
        }
    }

    public C18376h(Parcel parcel) {
        super(ChapterTocFrame.f52490ID);
        this.f68055b = parcel.readString();
        this.f68056c = parcel.readByte() != 0;
        this.f68057d = parcel.readByte() != 0;
        this.f68058e = parcel.createStringArray();
        int i = parcel.readInt();
        this.f68059f = new AbstractC18383o[i];
        for (int i2 = 0; i2 < i; i2++) {
            this.f68059f[i2] = (AbstractC18383o) parcel.readParcelable(AbstractC18383o.class.getClassLoader());
        }
    }
}
