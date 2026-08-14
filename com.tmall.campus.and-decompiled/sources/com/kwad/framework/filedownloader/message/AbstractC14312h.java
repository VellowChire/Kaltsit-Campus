package com.kwad.framework.filedownloader.message;

import android.os.Parcel;
import com.kwad.framework.filedownloader.message.MessageSnapshot;

/* JADX INFO: renamed from: com.kwad.framework.filedownloader.message.h */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC14312h extends MessageSnapshot {
    public AbstractC14312h(int i2) {
        super(i2);
        this.aCx = false;
    }

    public AbstractC14312h(Parcel parcel) {
        super(parcel);
    }

    @Override // com.kwad.framework.filedownloader.message.MessageSnapshot
    /* JADX INFO: renamed from: CM */
    public final long mo65967CM() {
        return mo65966CL();
    }

    @Override // com.kwad.framework.filedownloader.message.MessageSnapshot
    /* JADX INFO: renamed from: CO */
    public final long mo65969CO() {
        return mo65965CK();
    }

    /* JADX INFO: renamed from: com.kwad.framework.filedownloader.message.h$f */
    public static class f extends AbstractC14312h {
        private final int aCH;
        private final int aCI;

        /* JADX INFO: renamed from: AH */
        public byte mo65974AH() {
            return (byte) 1;
        }

        public f(f fVar) {
            this(fVar.getId(), fVar.mo65965CK(), fVar.mo65966CL());
        }

        public f(int i, int i2, int i3) {
            super(i);
            this.aCI = i2;
            this.aCH = i3;
        }

        public f(Parcel parcel) {
            super(parcel);
            this.aCI = parcel.readInt();
            this.aCH = parcel.readInt();
        }

        @Override // com.kwad.framework.filedownloader.message.MessageSnapshot, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.aCI);
            parcel.writeInt(this.aCH);
        }

        @Override // com.kwad.framework.filedownloader.message.MessageSnapshot
        /* JADX INFO: renamed from: CK */
        public final int mo65965CK() {
            return this.aCI;
        }

        @Override // com.kwad.framework.filedownloader.message.MessageSnapshot
        /* JADX INFO: renamed from: CL */
        public final int mo65966CL() {
            return this.aCH;
        }
    }

    /* JADX INFO: renamed from: com.kwad.framework.filedownloader.message.h$c */
    public static class c extends AbstractC14312h {
        private final String aAR;
        private final int aCH;
        private final boolean aCu;
        private final String fileName;

        @Override // com.kwad.framework.filedownloader.message.InterfaceC14307c
        /* JADX INFO: renamed from: AH */
        public final byte mo65974AH() {
            return (byte) 2;
        }

        @Override // com.kwad.framework.filedownloader.message.MessageSnapshot, android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public c(int i, boolean z, int i2, String str, String str2) {
            super(i);
            this.aCu = z;
            this.aCH = i2;
            this.aAR = str;
            this.fileName = str2;
        }

        @Override // com.kwad.framework.filedownloader.message.MessageSnapshot, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeByte(this.aCu ? (byte) 1 : (byte) 0);
            parcel.writeInt(this.aCH);
            parcel.writeString(this.aAR);
            parcel.writeString(this.fileName);
        }

        public c(Parcel parcel) {
            super(parcel);
            this.aCu = parcel.readByte() != 0;
            this.aCH = parcel.readInt();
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
        /* JADX INFO: renamed from: CL */
        public final int mo65966CL() {
            return this.aCH;
        }

        @Override // com.kwad.framework.filedownloader.message.MessageSnapshot
        public final String getEtag() {
            return this.aAR;
        }
    }

    /* JADX INFO: renamed from: com.kwad.framework.filedownloader.message.h$g */
    public static class g extends AbstractC14312h {
        private final int aCI;

        @Override // com.kwad.framework.filedownloader.message.InterfaceC14307c
        /* JADX INFO: renamed from: AH */
        public final byte mo65974AH() {
            return (byte) 3;
        }

        @Override // com.kwad.framework.filedownloader.message.MessageSnapshot, android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public g(int i, int i2) {
            super(i);
            this.aCI = i2;
        }

        @Override // com.kwad.framework.filedownloader.message.MessageSnapshot
        /* JADX INFO: renamed from: CK */
        public final int mo65965CK() {
            return this.aCI;
        }

        @Override // com.kwad.framework.filedownloader.message.MessageSnapshot, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.aCI);
        }

        public g(Parcel parcel) {
            super(parcel);
            this.aCI = parcel.readInt();
        }
    }

    /* JADX INFO: renamed from: com.kwad.framework.filedownloader.message.h$a */
    public static class a extends b implements InterfaceC14306b {
        public a(int i, boolean z, int i2) {
            super(i, true, i2);
        }
    }

    /* JADX INFO: renamed from: com.kwad.framework.filedownloader.message.h$b */
    public static class b extends AbstractC14312h {
        private final int aCH;
        private final boolean aCt;

        @Override // com.kwad.framework.filedownloader.message.InterfaceC14307c
        /* JADX INFO: renamed from: AH */
        public final byte mo65974AH() {
            return (byte) -3;
        }

        @Override // com.kwad.framework.filedownloader.message.MessageSnapshot, android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public b(int i, boolean z, int i2) {
            super(i);
            this.aCt = z;
            this.aCH = i2;
        }

        @Override // com.kwad.framework.filedownloader.message.MessageSnapshot, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeByte(this.aCt ? (byte) 1 : (byte) 0);
            parcel.writeInt(this.aCH);
        }

        public b(Parcel parcel) {
            super(parcel);
            this.aCt = parcel.readByte() != 0;
            this.aCH = parcel.readInt();
        }

        @Override // com.kwad.framework.filedownloader.message.MessageSnapshot
        /* JADX INFO: renamed from: CL */
        public final int mo65966CL() {
            return this.aCH;
        }

        @Override // com.kwad.framework.filedownloader.message.MessageSnapshot
        /* JADX INFO: renamed from: CN */
        public final boolean mo65968CN() {
            return this.aCt;
        }
    }

    /* JADX INFO: renamed from: com.kwad.framework.filedownloader.message.h$d */
    public static class d extends AbstractC14312h {
        private final int aCI;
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

        public d(int i, int i2, Throwable th) {
            super(i);
            this.aCI = i2;
            this.aCw = th;
        }

        @Override // com.kwad.framework.filedownloader.message.MessageSnapshot
        /* JADX INFO: renamed from: CK */
        public final int mo65965CK() {
            return this.aCI;
        }

        @Override // com.kwad.framework.filedownloader.message.MessageSnapshot
        /* JADX INFO: renamed from: CP */
        public final Throwable mo65970CP() {
            return this.aCw;
        }

        @Override // com.kwad.framework.filedownloader.message.MessageSnapshot, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.aCI);
            parcel.writeSerializable(this.aCw);
        }

        public d(Parcel parcel) {
            super(parcel);
            this.aCI = parcel.readInt();
            this.aCw = (Throwable) parcel.readSerializable();
        }
    }

    /* JADX INFO: renamed from: com.kwad.framework.filedownloader.message.h$h */
    public static class h extends d {
        private final int aCc;

        @Override // com.kwad.framework.filedownloader.message.AbstractC14312h.d, com.kwad.framework.filedownloader.message.InterfaceC14307c
        /* JADX INFO: renamed from: AH */
        public final byte mo65974AH() {
            return (byte) 5;
        }

        @Override // com.kwad.framework.filedownloader.message.AbstractC14312h.d, com.kwad.framework.filedownloader.message.MessageSnapshot, android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public h(int i, int i2, Throwable th, int i3) {
            super(i, i2, th);
            this.aCc = i3;
        }

        @Override // com.kwad.framework.filedownloader.message.MessageSnapshot
        /* JADX INFO: renamed from: AL */
        public final int mo65962AL() {
            return this.aCc;
        }

        @Override // com.kwad.framework.filedownloader.message.AbstractC14312h.d, com.kwad.framework.filedownloader.message.MessageSnapshot, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.aCc);
        }

        public h(Parcel parcel) {
            super(parcel);
            this.aCc = parcel.readInt();
        }
    }

    /* JADX INFO: renamed from: com.kwad.framework.filedownloader.message.h$i */
    public static class i extends j implements InterfaceC14306b {
        public i(int i, int i2, int i3) {
            super(i, i2, i3);
        }
    }

    /* JADX INFO: renamed from: com.kwad.framework.filedownloader.message.h$j */
    public static class j extends f implements MessageSnapshot.InterfaceC14303a {
        @Override // com.kwad.framework.filedownloader.message.AbstractC14312h.f, com.kwad.framework.filedownloader.message.InterfaceC14307c
        /* JADX INFO: renamed from: AH */
        public final byte mo65974AH() {
            return (byte) -4;
        }

        public j(int i, int i2, int i3) {
            super(i, i2, i3);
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

    /* JADX INFO: renamed from: com.kwad.framework.filedownloader.message.h$e */
    public static class e extends f {
        @Override // com.kwad.framework.filedownloader.message.AbstractC14312h.f, com.kwad.framework.filedownloader.message.InterfaceC14307c
        /* JADX INFO: renamed from: AH */
        public final byte mo65974AH() {
            return (byte) -2;
        }

        public e(int i, int i2, int i3) {
            super(i, i2, i3);
        }
    }
}
