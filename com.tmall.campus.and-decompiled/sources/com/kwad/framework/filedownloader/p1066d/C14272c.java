package com.kwad.framework.filedownloader.p1066d;

import android.content.ContentValues;
import android.os.Parcel;
import android.os.Parcelable;
import com.kwad.framework.filedownloader.p1068f.C14294f;
import com.taobao.tao.log.statistics.TLogEventConst;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import mtopsdk.common.util.HttpHeaderConstant;
import p007cj.mobile.p015wm.permission.androidsupport.FileProvider;

/* JADX INFO: renamed from: com.kwad.framework.filedownloader.d.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C14272c implements Parcelable {
    public static final Parcelable.Creator<C14272c> CREATOR = new Parcelable.Creator<C14272c>() { // from class: com.kwad.framework.filedownloader.d.c.1
        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ C14272c createFromParcel(Parcel parcel) {
            return m65735e(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ C14272c[] newArray(int i) {
            return m65734cW(i);
        }

        /* JADX INFO: renamed from: e */
        private static C14272c m65735e(Parcel parcel) {
            return new C14272c(parcel);
        }

        /* JADX INFO: renamed from: cW */
        private static C14272c[] m65734cW(int i) {
            return new C14272c[i];
        }
    };
    private boolean aCK;
    private final AtomicInteger aCL;
    private final AtomicLong aCM;
    private long aCN;
    private String aCO;
    private String aCP;
    private int aCQ;
    private boolean aCx;
    private String apn;
    private String filename;

    /* JADX INFO: renamed from: id */
    private int f59547id;
    private String url;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final void setId(int i) {
        this.f59547id = i;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    /* JADX INFO: renamed from: d */
    public final void m65733d(String str, boolean z) {
        this.apn = str;
        this.aCK = z;
    }

    /* JADX INFO: renamed from: d */
    public final void m65732d(byte b) {
        this.aCL.set(b);
    }

    /* JADX INFO: renamed from: af */
    public final void m65725af(long j) {
        this.aCM.set(j);
    }

    /* JADX INFO: renamed from: ag */
    public final void m65726ag(long j) {
        this.aCM.addAndGet(j);
    }

    /* JADX INFO: renamed from: ah */
    public final void m65727ah(long j) {
        this.aCx = j > 2147483647L;
        this.aCN = j;
    }

    public final int getId() {
        return this.f59547id;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getPath() {
        return this.apn;
    }

    public final String getTargetFilePath() {
        return C14294f.m65897a(getPath(), m65716AB(), getFilename());
    }

    /* JADX INFO: renamed from: Cp */
    public final String m65722Cp() {
        if (getTargetFilePath() == null) {
            return null;
        }
        return C14294f.m65909cm(getTargetFilePath());
    }

    /* JADX INFO: renamed from: AH */
    public final byte m65717AH() {
        return (byte) this.aCL.get();
    }

    /* JADX INFO: renamed from: CX */
    public final long m65720CX() {
        return this.aCM.get();
    }

    public final long getTotal() {
        return this.aCN;
    }

    public final boolean isChunked() {
        return this.aCN == -1;
    }

    /* JADX INFO: renamed from: CY */
    public final String m65721CY() {
        return this.aCP;
    }

    /* JADX INFO: renamed from: cg */
    public final void m65729cg(String str) {
        this.aCP = str;
    }

    /* JADX INFO: renamed from: CZ */
    private String m65715CZ() {
        return this.aCO;
    }

    /* JADX INFO: renamed from: ch */
    public final void m65730ch(String str) {
        this.aCO = str;
    }

    /* JADX INFO: renamed from: ci */
    public final void m65731ci(String str) {
        this.filename = str;
    }

    /* JADX INFO: renamed from: AB */
    public final boolean m65716AB() {
        return this.aCK;
    }

    public final String getFilename() {
        return this.filename;
    }

    /* JADX INFO: renamed from: cV */
    public final void m65728cV(int i) {
        this.aCQ = i;
    }

    /* JADX INFO: renamed from: Da */
    public final int m65723Da() {
        return this.aCQ;
    }

    /* JADX INFO: renamed from: Db */
    public final void m65724Db() {
        this.aCQ = 1;
    }

    /* JADX INFO: renamed from: CV */
    public final ContentValues m65719CV() {
        ContentValues contentValues = new ContentValues();
        contentValues.put("_id", Integer.valueOf(getId()));
        contentValues.put("url", getUrl());
        contentValues.put(FileProvider.ATTR_PATH, getPath());
        contentValues.put("status", Byte.valueOf(m65717AH()));
        contentValues.put("sofar", Long.valueOf(m65720CX()));
        contentValues.put("total", Long.valueOf(getTotal()));
        contentValues.put(TLogEventConst.PARAM_ERR_MSG, m65715CZ());
        contentValues.put(HttpHeaderConstant.ETAG, m65721CY());
        contentValues.put("connectionCount", Integer.valueOf(m65723Da()));
        contentValues.put("pathAsDirectory", Boolean.valueOf(m65716AB()));
        if (m65716AB() && getFilename() != null) {
            contentValues.put("filename", getFilename());
        }
        return contentValues;
    }

    /* JADX INFO: renamed from: AN */
    public final boolean m65718AN() {
        return this.aCx;
    }

    public final String toString() {
        return C14294f.m65906c("id[%d], url[%s], path[%s], status[%d], sofar[%s], total[%d], etag[%s], %s", Integer.valueOf(this.f59547id), this.url, this.apn, Integer.valueOf(this.aCL.get()), this.aCM, Long.valueOf(this.aCN), this.aCP, super.toString());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f59547id);
        parcel.writeString(this.url);
        parcel.writeString(this.apn);
        parcel.writeByte(this.aCK ? (byte) 1 : (byte) 0);
        parcel.writeString(this.filename);
        parcel.writeByte((byte) this.aCL.get());
        parcel.writeLong(this.aCM.get());
        parcel.writeLong(this.aCN);
        parcel.writeString(this.aCO);
        parcel.writeString(this.aCP);
        parcel.writeInt(this.aCQ);
        parcel.writeByte(this.aCx ? (byte) 1 : (byte) 0);
    }

    public C14272c() {
        this.aCM = new AtomicLong();
        this.aCL = new AtomicInteger();
    }

    public C14272c(Parcel parcel) {
        this.f59547id = parcel.readInt();
        this.url = parcel.readString();
        this.apn = parcel.readString();
        this.aCK = parcel.readByte() != 0;
        this.filename = parcel.readString();
        this.aCL = new AtomicInteger(parcel.readByte());
        this.aCM = new AtomicLong(parcel.readLong());
        this.aCN = parcel.readLong();
        this.aCO = parcel.readString();
        this.aCP = parcel.readString();
        this.aCQ = parcel.readInt();
        this.aCx = parcel.readByte() != 0;
    }
}
