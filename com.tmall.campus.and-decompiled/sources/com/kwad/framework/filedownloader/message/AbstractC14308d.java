package com.kwad.framework.filedownloader.message;

import android.os.Parcel;
import com.kwad.framework.filedownloader.message.MessageSnapshot;

/* JADX INFO: renamed from: com.kwad.framework.filedownloader.message.d */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC14308d extends MessageSnapshot {
    public AbstractC14308d(int i2) {
        super(i2);
        this.aCx = true;
    }

    public AbstractC14308d(Parcel parcel) {
        super(parcel);
    }

    @Override // com.kwad.framework.filedownloader.message.MessageSnapshot
    /* JADX INFO: renamed from: CK */
    public final int mo65965CK() {
        if (mo65969CO() > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int) mo65969CO();
    }

    @Override // com.kwad.framework.filedownloader.message.MessageSnapshot
    /* JADX INFO: renamed from: CL */
    public final int mo65966CL() {
        if (mo65967CM() > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int) mo65967CM();
    }

    /* JADX INFO: renamed from: com.kwad.framework.filedownloader.message.d$f */
    public static class f extends AbstractC14308d {
        private final long aCv;
        private final long totalBytes;

        /* JADX INFO: renamed from: AH */
        public byte mo65974AH() {
            return (byte) 1;
        }

        @Override // com.kwad.framework.filedownloader.message.MessageSnapshot, android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public f(f fVar) {
            this(fVar.getId(), fVar.mo65969CO(), fVar.mo65967CM());
        }

        public f(int i, long j, long j2) {
            super(i);
            this.aCv = j;
            this.totalBytes = j2;
        }

        @Override // com.kwad.framework.filedownloader.message.MessageSnapshot
        /* JADX INFO: renamed from: CO */
        public final long mo65969CO() {
            return this.aCv;
        }

        @Override // com.kwad.framework.filedownloader.message.MessageSnapshot
        /* JADX INFO: renamed from: CM */
        public final long mo65967CM() {
            return this.totalBytes;
        }

        @Override // com.kwad.framework.filedownloader.message.MessageSnapshot, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeLong(this.aCv);
            parcel.writeLong(this.totalBytes);
        }

        public f(Parcel parcel) {
            super(parcel);
            this.aCv = parcel.readLong();
            this.totalBytes = parcel.readLong();
        }
    }

    /* JADX INFO: renamed from: com.kwad.framework.filedownloader.message.d$c */
    public static class c extends AbstractC14308d {
        private final String aAR;
        private final boolean aCu;
        private final String fileName;
        private final long totalBytes;

        @Override // com.kwad.framework.filedownloader.message.InterfaceC14307c
        /* JADX INFO: renamed from: AH */
        public final byte mo65974AH() {
            return (byte) 2;
        }

        @Override // com.kwad.framework.filedownloader.message.MessageSnapshot, android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public c(int i, boolean z, long j, String str, String str2) {
            super(i);
            this.aCu = z;
            this.totalBytes = j;
            this.aAR = str;
            this.fileName = str2;
        }

        @Override // com.kwad.framework.filedownloader.message.MessageSnapshot, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeByte(this.aCu ? (byte) 1 : (byte) 0);
            parcel.writeLong(this.totalBytes);
            parcel.writeString(this.aAR);
            parcel.writeString(this.fileName);
        }

        public c(Parcel parcel) {
            super(parcel);
            this.aCu = parcel.readByte() != 0;
            this.totalBytes = parcel.readLong();
            this.aAR = parcel.readString();
            this.fileName = parcel.readString();
        }

        @Override // com.kwad.framework.filedownloader.message.MessageSnapshot
        public final String getFileName() {
            return this.fileName;
        }

        @Override // com.kwad.framework.filedownloader.message.MessageSnapshot
        /* JADX INFO: renamed from: CC */
        public final boolean mo65964CC() {
            return this.aCu;
        }

        @Override // com.kwad.framework.filedownloader.message.MessageSnapshot
        /* JADX INFO: renamed from: CM */
        public final long mo65967CM() {
            return this.totalBytes;
        }

        @Override // com.kwad.framework.filedownloader.message.MessageSnapshot
        public final String getEtag() {
            return this.aAR;
        }
    }

    /* JADX INFO: renamed from: com.kwad.framework.filedownloader.message.d$g */
    public static class g extends AbstractC14308d {
        private final long aCv;

        @Override // com.kwad.framework.filedownloader.message.InterfaceC14307c
        /* JADX INFO: renamed from: AH */
        public final byte mo65974AH() {
            return (byte) 3;
        }

        @Override // com.kwad.framework.filedownloader.message.MessageSnapshot, android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public g(int i, long j) {
            super(i);
            this.aCv = j;
        }

        @Override // com.kwad.framework.filedownloader.message.MessageSnapshot
        /* JADX INFO: renamed from: CO */
        public final long mo65969CO() {
            return this.aCv;
        }

        @Override // com.kwad.framework.filedownloader.message.MessageSnapshot, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeLong(this.aCv);
        }

        public g(Parcel parcel) {
            super(parcel);
            this.aCv = parcel.readLong();
        }
    }

    /* JADX INFO: renamed from: com.kwad.framework.filedownloader.message.d$a */
    public static class a extends b implements InterfaceC14306b {
        public a(int i, boolean z, long j) {
            super(i, true, j);
        }
    }

    /* JADX INFO: renamed from: com.kwad.framework.filedownloader.message.d$b */
    public static class b extends AbstractC14308d {
        private final boolean aCt;
        private final long totalBytes;

        @Override // com.kwad.framework.filedownloader.message.InterfaceC14307c
        /* JADX INFO: renamed from: AH */
        public final byte mo65974AH() {
            return (byte) -3;
        }

        @Override // com.kwad.framework.filedownloader.message.MessageSnapshot, android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public b(int i, boolean z, long j) {
            super(i);
            this.aCt = z;
            this.totalBytes = j;
        }

        @Override // com.kwad.framework.filedownloader.message.MessageSnapshot, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeByte(this.aCt ? (byte) 1 : (byte) 0);
            parcel.writeLong(this.totalBytes);
        }

        public b(Parcel parcel) {
            super(parcel);
            this.aCt = parcel.readByte() != 0;
            this.totalBytes = parcel.readLong();
        }

        @Override // com.kwad.framework.filedownloader.message.MessageSnapshot
        /* JADX INFO: renamed from: CM */
        public final long mo65967CM() {
            return this.totalBytes;
        }

        @Override // com.kwad.framework.filedownloader.message.MessageSnapshot
        /* JADX INFO: renamed from: CN */
        public final boolean mo65968CN() {
            return this.aCt;
        }
    }

    /* JADX INFO: renamed from: com.kwad.framework.filedownloader.message.d$d */
    public static class d extends AbstractC14308d {
        private final long aCv;
        private final Throwable aCw;

        @Override // com.kwad.framework.filedownloader.message.InterfaceC14307c
        /* JADX INFO: renamed from: AH */
        public byte mo65974AH() {
            return (byte) -1;
        }

        @Override // com.kwad.framework.filedownloader.message.MessageSnapshot, android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public d(int i, long j, Throwable th) {
            super(i);
            this.aCv = j;
            this.aCw = th;
        }

        @Override // com.kwad.framework.filedownloader.message.MessageSnapshot
        /* JADX INFO: renamed from: CO */
        public final long mo65969CO() {
            return this.aCv;
        }

        @Override // com.kwad.framework.filedownloader.message.MessageSnapshot
        /* JADX INFO: renamed from: CP */
        public final Throwable mo65970CP() {
            return this.aCw;
        }

        @Override // com.kwad.framework.filedownloader.message.MessageSnapshot, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeLong(this.aCv);
            parcel.writeSerializable(this.aCw);
        }

        public d(Parcel parcel) {
            super(parcel);
            this.aCv = parcel.readLong();
            this.aCw = (Throwable) parcel.readSerializable();
        }
    }

    /* JADX INFO: renamed from: com.kwad.framework.filedownloader.message.d$h */
    public static class h extends d {
        private final int aCc;

        @Override // com.kwad.framework.filedownloader.message.AbstractC14308d.d, com.kwad.framework.filedownloader.message.InterfaceC14307c
        /* JADX INFO: renamed from: AH */
        public final byte mo65974AH() {
            return (byte) 5;
        }

        @Override // com.kwad.framework.filedownloader.message.AbstractC14308d.d, com.kwad.framework.filedownloader.message.MessageSnapshot, android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public h(int i, long j, Throwable th, int i2) {
            super(i, j, th);
            this.aCc = i2;
        }

        @Override // com.kwad.framework.filedownloader.message.MessageSnapshot
        /* JADX INFO: renamed from: AL */
        public final int mo65962AL() {
            return this.aCc;
        }

        @Override // com.kwad.framework.filedownloader.message.AbstractC14308d.d, com.kwad.framework.filedownloader.message.MessageSnapshot, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.aCc);
        }

        public h(Parcel parcel) {
            super(parcel);
            this.aCc = parcel.readInt();
        }
    }

    /* JADX INFO: renamed from: com.kwad.framework.filedownloader.message.d$i */
    public static class i extends j implements InterfaceC14306b {
        public i(int i, long j, long j2) {
            super(i, j, j2);
        }
    }

    /* JADX INFO: renamed from: com.kwad.framework.filedownloader.message.d$j */
    public static class j extends f implements MessageSnapshot.InterfaceC14303a {
        @Override // com.kwad.framework.filedownloader.message.AbstractC14308d.f, com.kwad.framework.filedownloader.message.InterfaceC14307c
        /* JADX INFO: renamed from: AH */
        public final byte mo65974AH() {
            return (byte) -4;
        }

        public j(int i, long j, long j2) {
            super(i, j, j2);
        }

        public j(Parcel parcel) {
            super(parcel);
        }

        @Override // com.kwad.framework.filedownloader.message.MessageSnapshot.InterfaceC14303a
        /* JADX INFO: renamed from: CQ */
        public final MessageSnapshot mo65973CQ() {
            return new f(this);
        }
    }

    /* JADX INFO: renamed from: com.kwad.framework.filedownloader.message.d$e */
    public static class e extends f {
        @Override // com.kwad.framework.filedownloader.message.AbstractC14308d.f, com.kwad.framework.filedownloader.message.InterfaceC14307c
        /* JADX INFO: renamed from: AH */
        public final byte mo65974AH() {
            return (byte) -2;
        }

        public e(int i, long j, long j2) {
            super(i, j, j2);
        }
    }
}
