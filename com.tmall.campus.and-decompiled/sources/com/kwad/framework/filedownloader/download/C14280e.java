package com.kwad.framework.filedownloader.download;

import android.os.SystemClock;
import com.kwad.framework.filedownloader.exception.FileDownloadGiveUpRetryException;
import com.kwad.framework.filedownloader.exception.FileDownloadNetworkPolicyException;
import com.kwad.framework.filedownloader.p1063a.InterfaceC14255b;
import com.kwad.framework.filedownloader.p1064b.InterfaceC14261a;
import com.kwad.framework.filedownloader.p1067e.InterfaceC14283a;
import com.kwad.framework.filedownloader.p1068f.C14292d;
import com.kwad.framework.filedownloader.p1068f.C14294f;
import com.kwad.sdk.crash.utils.C15320b;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: com.kwad.framework.filedownloader.download.e */
/* JADX INFO: loaded from: classes5.dex */
public final class C14280e {
    private final int aAO;
    private final long aAW;
    long aAX;
    private final long aAY;
    private final InterfaceC14281f aBL;
    private final int aBN;
    private final InterfaceC14261a aBd;
    private final boolean aBl;
    private final RunnableC14278c aCd;
    private final InterfaceC14255b aCe;
    private InterfaceC14283a aCf;
    private volatile long aCg;
    private volatile long aCh;
    private final String apn;
    private final long contentLength;

    /* JADX INFO: renamed from: nJ */
    private volatile boolean f59550nJ;

    public /* synthetic */ C14280e(InterfaceC14255b interfaceC14255b, C14276a c14276a, RunnableC14278c runnableC14278c, int i, int i2, boolean z, InterfaceC14281f interfaceC14281f, String str, byte b) {
        this(interfaceC14255b, c14276a, runnableC14278c, i, i2, z, interfaceC14281f, str);
    }

    public final void pause() {
        this.f59550nJ = true;
    }

    private C14280e(InterfaceC14255b interfaceC14255b, C14276a c14276a, RunnableC14278c runnableC14278c, int i, int i2, boolean z, InterfaceC14281f interfaceC14281f, String str) {
        this.aCg = 0L;
        this.aCh = 0L;
        this.aBL = interfaceC14281f;
        this.apn = str;
        this.aCe = interfaceC14255b;
        this.aBl = z;
        this.aCd = runnableC14278c;
        this.aBN = i2;
        this.aAO = i;
        this.aBd = C14277b.m65780Ca().m65787Cc();
        this.aAW = c14276a.aAW;
        this.aAY = c14276a.aAY;
        this.aAX = c14276a.aAX;
        this.contentLength = c14276a.contentLength;
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x0113, code lost:
    
        if (r6 == null) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0115, code lost:
    
        sync();
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0118, code lost:
    
        com.kwad.sdk.crash.utils.C15320b.closeQuietly(r4);
        com.kwad.sdk.crash.utils.C15320b.closeQuietly(r6);
        r4 = r13.aAX - r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0125, code lost:
    
        if (r0 == (-1)) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0129, code lost:
    
        if (r0 != r4) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0159, code lost:
    
        throw new com.kwad.framework.filedownloader.exception.FileDownloadGiveUpRetryException(com.kwad.framework.filedownloader.p1068f.C14294f.m65906c("fetched length[%d] != content length[%d], range[%d, %d) offset[%d] fetch begin offset", java.lang.Long.valueOf(r4), java.lang.Long.valueOf(r0), java.lang.Long.valueOf(r13.aAW), java.lang.Long.valueOf(r13.aAY), java.lang.Long.valueOf(r13.aAX), java.lang.Long.valueOf(r2)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x015a, code lost:
    
        r13.aBL.mo65767a(r13.aCd, r13.aAW, r13.aAY);
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0165, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() throws Throwable {
        InterfaceC14283a interfaceC14283aM65915cs;
        boolean zM65789Ce;
        String strM65906c;
        if (this.f59550nJ) {
            return;
        }
        long jM65902b = C14294f.m65902b(this.aBN, this.aCe);
        if (jM65902b == 0) {
            throw new FileDownloadGiveUpRetryException(C14294f.m65906c("there isn't any content need to download on %d-%d with the content-length is 0", Integer.valueOf(this.aAO), Integer.valueOf(this.aBN)));
        }
        long j = this.contentLength;
        if (j > 0 && jM65902b != j) {
            if (this.aAY == 0) {
                strM65906c = C14294f.m65906c("range[%d-)", Long.valueOf(this.aAX));
            } else {
                strM65906c = C14294f.m65906c("range[%d-%d)", Long.valueOf(this.aAX), Long.valueOf(this.aAY));
            }
            throw new FileDownloadGiveUpRetryException(C14294f.m65906c("require %s with contentLength(%d), but the backend response contentLength is %d on downloadId[%d]-connectionIndex[%d], please ask your backend dev to fix such problem.", strM65906c, Long.valueOf(this.contentLength), Long.valueOf(jM65902b), Integer.valueOf(this.aAO), Integer.valueOf(this.aBN)));
        }
        long j2 = this.aAX;
        try {
            zM65789Ce = C14277b.m65780Ca().m65789Ce();
            if (this.aCd != null && !zM65789Ce) {
                throw new IllegalAccessException("can't using multi-download when the output stream can't support seek");
            }
            interfaceC14283aM65915cs = C14294f.m65915cs(this.apn);
        } catch (Throwable th) {
            th = th;
            interfaceC14283aM65915cs = null;
        }
        try {
            this.aCf = interfaceC14283aM65915cs;
            if (zM65789Ce) {
                interfaceC14283aM65915cs.seek(this.aAX);
            }
            if (C14292d.aDr) {
                C14292d.m65880c(this, "start fetch(%d): range [%d, %d), seek to[%d]", Integer.valueOf(this.aBN), Long.valueOf(this.aAW), Long.valueOf(this.aAY), Long.valueOf(this.aAX));
            }
            InputStream inputStream = this.aCe.getInputStream();
            byte[] bArr = new byte[4096];
            if (!this.f59550nJ) {
                while (true) {
                    int i = inputStream.read(bArr);
                    if (i == -1) {
                        break;
                    }
                    interfaceC14283aM65915cs.write(bArr, 0, i);
                    long j3 = i;
                    this.aAX += j3;
                    this.aBL.onProgress(j3);
                    m65834CD();
                    if (this.f59550nJ) {
                        break;
                    } else if (this.aBl && C14294f.m65892DE()) {
                        throw new FileDownloadNetworkPolicyException();
                    }
                }
            } else {
                C15320b.closeQuietly(inputStream);
                C15320b.closeQuietly(interfaceC14283aM65915cs);
            }
        } catch (Throwable th2) {
            th = th2;
            C15320b.closeQuietly((Closeable) null);
            C15320b.closeQuietly(interfaceC14283aM65915cs);
            throw th;
        }
    }

    /* JADX INFO: renamed from: CD */
    private void m65834CD() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (C14294f.m65920i(this.aAX - this.aCg, jElapsedRealtime - this.aCh)) {
            sync();
            this.aCg = this.aAX;
            this.aCh = jElapsedRealtime;
        }
    }

    private void sync() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        try {
            this.aCf.mo65848Du();
            if (this.aCd != null) {
                this.aBd.mo65624a(this.aAO, this.aBN, this.aAX);
            } else {
                this.aBL.mo65765Cm();
            }
            if (C14292d.aDr) {
                C14292d.m65880c(this, "require flushAndSync id[%d] index[%d] offset[%d], consume[%d]", Integer.valueOf(this.aAO), Integer.valueOf(this.aBN), Long.valueOf(this.aAX), Long.valueOf(SystemClock.uptimeMillis() - jUptimeMillis));
            }
        } catch (IOException e) {
            if (C14292d.aDr) {
                C14292d.m65880c(this, "Because of the system cannot guarantee that all the buffers have been synchronized with physical media, or write to filefailed, we just not flushAndSync process to database too %s", e);
            }
        }
    }

    /* JADX INFO: renamed from: com.kwad.framework.filedownloader.download.e$a */
    public static class a {
        Integer aAU;
        C14276a aAV;
        Boolean aBI;
        InterfaceC14281f aBL;
        Integer aBP;
        InterfaceC14255b aCe;
        RunnableC14278c aCi;
        String apn;

        /* JADX INFO: renamed from: d */
        public final a m65843d(InterfaceC14255b interfaceC14255b) {
            this.aCe = interfaceC14255b;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public final a m65839c(C14276a c14276a) {
            this.aAV = c14276a;
            return this;
        }

        /* JADX INFO: renamed from: b */
        public final a m65837b(InterfaceC14281f interfaceC14281f) {
            this.aBL = interfaceC14281f;
            return this;
        }

        /* JADX INFO: renamed from: ce */
        public final a m65842ce(String str) {
            this.apn = str;
            return this;
        }

        /* JADX INFO: renamed from: bx */
        public final a m65838bx(boolean z) {
            this.aBI = Boolean.valueOf(z);
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m65836a(RunnableC14278c runnableC14278c) {
            this.aCi = runnableC14278c;
            return this;
        }

        /* JADX INFO: renamed from: cN */
        public final a m65840cN(int i) {
            this.aBP = Integer.valueOf(i);
            return this;
        }

        /* JADX INFO: renamed from: cO */
        public final a m65841cO(int i) {
            this.aAU = Integer.valueOf(i);
            return this;
        }

        /* JADX INFO: renamed from: CE */
        public final C14280e m65835CE() {
            InterfaceC14255b interfaceC14255b;
            C14276a c14276a;
            Integer num;
            if (this.aBI == null || (interfaceC14255b = this.aCe) == null || (c14276a = this.aAV) == null || this.aBL == null || this.apn == null || (num = this.aAU) == null || this.aBP == null) {
                throw new IllegalArgumentException();
            }
            return new C14280e(interfaceC14255b, c14276a, this.aCi, num.intValue(), this.aBP.intValue(), this.aBI.booleanValue(), this.aBL, this.apn, (byte) 0);
        }
    }
}
