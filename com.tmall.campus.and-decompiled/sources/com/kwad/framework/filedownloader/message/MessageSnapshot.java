package com.kwad.framework.filedownloader.message;

import android.os.Parcel;
import android.os.Parcelable;
import com.kwad.framework.filedownloader.message.AbstractC14308d;
import com.kwad.framework.filedownloader.message.AbstractC14312h;
import com.kwad.framework.filedownloader.p1068f.C14294f;

/* JADX INFO: loaded from: classes5.dex */
public abstract class MessageSnapshot implements Parcelable, InterfaceC14307c {
    public static final Parcelable.Creator<MessageSnapshot> CREATOR = new Parcelable.Creator<MessageSnapshot>() { // from class: com.kwad.framework.filedownloader.message.MessageSnapshot.1
        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ MessageSnapshot createFromParcel(Parcel parcel) {
            return m65971c(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ MessageSnapshot[] newArray(int i) {
            return m65972cS(i);
        }

        /* JADX WARN: Removed duplicated region for block: B:46:0x0094  */
        /* JADX WARN: Removed duplicated region for block: B:48:0x0097  */
        /* JADX INFO: renamed from: c */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private static MessageSnapshot m65971c(Parcel parcel) {
            MessageSnapshot jVar;
            MessageSnapshot messageSnapshot;
            boolean z = parcel.readByte() == 1;
            byte b = parcel.readByte();
            if (b != -4) {
                if (b != -3) {
                    if (b != -1) {
                        if (b != 1) {
                            if (b != 2) {
                                if (b != 3) {
                                    if (b != 5) {
                                        if (b != 6) {
                                            messageSnapshot = null;
                                            if (messageSnapshot == null) {
                                                messageSnapshot.aCx = z;
                                                return messageSnapshot;
                                            }
                                            throw new IllegalStateException("Can't restore the snapshot because unknown status: " + ((int) b));
                                        }
                                        jVar = new C14304b(parcel);
                                    } else if (z) {
                                        jVar = new AbstractC14308d.h(parcel);
                                    } else {
                                        jVar = new AbstractC14312h.h(parcel);
                                    }
                                } else if (z) {
                                    jVar = new AbstractC14308d.g(parcel);
                                } else {
                                    jVar = new AbstractC14312h.g(parcel);
                                }
                            } else if (z) {
                                jVar = new AbstractC14308d.c(parcel);
                            } else {
                                jVar = new AbstractC14312h.c(parcel);
                            }
                        } else if (z) {
                            jVar = new AbstractC14308d.f(parcel);
                        } else {
                            jVar = new AbstractC14312h.f(parcel);
                        }
                    } else if (z) {
                        jVar = new AbstractC14308d.d(parcel);
                    } else {
                        jVar = new AbstractC14312h.d(parcel);
                    }
                } else if (z) {
                    jVar = new AbstractC14308d.b(parcel);
                } else {
                    jVar = new AbstractC14312h.b(parcel);
                }
            } else if (z) {
                jVar = new AbstractC14308d.j(parcel);
            } else {
                jVar = new AbstractC14312h.j(parcel);
            }
            messageSnapshot = jVar;
            if (messageSnapshot == null) {
            }
        }

        /* JADX INFO: renamed from: cS */
        private static MessageSnapshot[] m65972cS(int i) {
            return new MessageSnapshot[i];
        }
    };
    protected boolean aCx;

    /* JADX INFO: renamed from: id */
    private final int f59553id;

    /* JADX INFO: renamed from: com.kwad.framework.filedownloader.message.MessageSnapshot$a */
    public interface InterfaceC14303a {
        /* JADX INFO: renamed from: CQ */
        MessageSnapshot mo65973CQ();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public MessageSnapshot(int i) {
        this.f59553id = i;
    }

    public final int getId() {
        return this.f59553id;
    }

    /* JADX INFO: renamed from: CP */
    public Throwable mo65970CP() {
        throw new NoFieldException("getThrowable", this);
    }

    /* JADX INFO: renamed from: AL */
    public int mo65962AL() {
        throw new NoFieldException("getRetryingTimes", this);
    }

    /* JADX INFO: renamed from: CC */
    public boolean mo65964CC() {
        throw new NoFieldException("isResuming", this);
    }

    public String getEtag() {
        throw new NoFieldException("getEtag", this);
    }

    /* JADX INFO: renamed from: CO */
    public long mo65969CO() {
        throw new NoFieldException("getLargeSofarBytes", this);
    }

    /* JADX INFO: renamed from: CM */
    public long mo65967CM() {
        throw new NoFieldException("getLargeTotalBytes", this);
    }

    /* JADX INFO: renamed from: CK */
    public int mo65965CK() {
        throw new NoFieldException("getSmallSofarBytes", this);
    }

    /* JADX INFO: renamed from: CL */
    public int mo65966CL() {
        throw new NoFieldException("getSmallTotalBytes", this);
    }

    /* JADX INFO: renamed from: CN */
    public boolean mo65968CN() {
        throw new NoFieldException("isReusedDownloadedFile", this);
    }

    public String getFileName() {
        throw new NoFieldException("getFileName", this);
    }

    /* JADX INFO: renamed from: AN */
    public final boolean m65963AN() {
        return this.aCx;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.aCx ? (byte) 1 : (byte) 0);
        parcel.writeByte(mo65974AH());
        parcel.writeInt(this.f59553id);
    }

    public MessageSnapshot(Parcel parcel) {
        this.f59553id = parcel.readInt();
    }

    public static class NoFieldException extends IllegalStateException {
        public NoFieldException(String str, MessageSnapshot messageSnapshot) {
            super(C14294f.m65906c("There isn't a field for '%s' in this message %d %d %s", str, Integer.valueOf(messageSnapshot.getId()), Byte.valueOf(messageSnapshot.mo65974AH()), messageSnapshot.getClass().getName()));
        }
    }

    /* JADX INFO: renamed from: com.kwad.framework.filedownloader.message.MessageSnapshot$b */
    public static class C14304b extends MessageSnapshot {
        @Override // com.kwad.framework.filedownloader.message.InterfaceC14307c
        /* JADX INFO: renamed from: AH */
        public final byte mo65974AH() {
            return (byte) 6;
        }

        public C14304b(int i) {
            super(i);
        }

        public C14304b(Parcel parcel) {
            super(parcel);
        }
    }
}
