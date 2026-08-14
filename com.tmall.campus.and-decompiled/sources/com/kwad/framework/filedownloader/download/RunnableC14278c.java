package com.kwad.framework.filedownloader.download;

import android.os.Process;
import com.kwad.framework.filedownloader.download.C14280e;
import com.kwad.framework.filedownloader.download.ConnectTask;
import com.kwad.framework.filedownloader.exception.FileDownloadGiveUpRetryException;
import com.kwad.framework.filedownloader.p1063a.InterfaceC14255b;
import com.kwad.framework.filedownloader.p1066d.C14271b;
import com.kwad.framework.filedownloader.p1068f.C14292d;
import com.kwad.framework.filedownloader.p1068f.C14294f;
import java.io.IOException;
import java.net.SocketException;

/* JADX INFO: renamed from: com.kwad.framework.filedownloader.download.c */
/* JADX INFO: loaded from: classes5.dex */
public final class RunnableC14278c implements Runnable {
    private final int aAO;
    private final ConnectTask aBK;
    private final InterfaceC14281f aBL;
    private C14280e aBM;
    final int aBN;
    private final boolean aBl;
    private final String apn;

    /* JADX INFO: renamed from: nJ */
    private volatile boolean f59549nJ;

    public /* synthetic */ RunnableC14278c(int i, int i2, ConnectTask connectTask, InterfaceC14281f interfaceC14281f, boolean z, String str, byte b) {
        this(i, i2, connectTask, interfaceC14281f, z, str);
    }

    private RunnableC14278c(int i, int i2, ConnectTask connectTask, InterfaceC14281f interfaceC14281f, boolean z, String str) {
        this.aAO = i;
        this.aBN = i2;
        this.f59549nJ = false;
        this.aBL = interfaceC14281f;
        this.apn = str;
        this.aBK = connectTask;
        this.aBl = z;
    }

    public final void pause() {
        this.f59549nJ = true;
        C14280e c14280e = this.aBM;
        if (c14280e != null) {
            c14280e.pause();
        }
    }

    /* JADX INFO: renamed from: Bw */
    public final void m65796Bw() {
        pause();
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0141 A[SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        Exception e;
        Process.setThreadPriority(10);
        long j = this.aBK.m65747BY().aAX;
        InterfaceC14255b interfaceC14255bM65744BV = null;
        boolean z2 = false;
        while (!this.f59549nJ) {
            try {
                try {
                    try {
                        interfaceC14255bM65744BV = this.aBK.m65744BV();
                        int responseCode = interfaceC14255bM65744BV.getResponseCode();
                        z = true;
                        if (C14292d.aDr) {
                            C14292d.m65880c(this, "the connection[%d] for %d, is connected %s with requestHttpCode[%d]", Integer.valueOf(this.aBN), Integer.valueOf(this.aAO), this.aBK.m65747BY(), Integer.valueOf(responseCode));
                        }
                        if (responseCode != 206 && responseCode != 200) {
                            throw new SocketException(C14294f.m65906c("Connection failed with request[%s] response[%s] http-state[%d] on task[%d-%d], which is changed after verify connection, so please try again.", this.aBK.getRequestHeader(), interfaceC14255bM65744BV.mo65604BP(), Integer.valueOf(responseCode), Integer.valueOf(this.aAO), Integer.valueOf(this.aBN)));
                        }
                    } catch (FileDownloadGiveUpRetryException e2) {
                        e = e2;
                        z = false;
                        if (this.aBL.mo65769a(e)) {
                            this.aBL.mo65770b(e);
                            if (interfaceC14255bM65744BV != null) {
                                interfaceC14255bM65744BV.mo65605BQ();
                                return;
                            }
                            return;
                        }
                        if (z) {
                            C14280e c14280e = this.aBM;
                            if (c14280e == null) {
                                C14292d.m65881d(this, "it is valid to retry and connection is valid but create fetch-data-task failed, so give up directly with %s", e);
                                this.aBL.mo65770b(e);
                                if (interfaceC14255bM65744BV != null) {
                                    interfaceC14255bM65744BV.mo65605BQ();
                                    return;
                                }
                                return;
                            }
                            this.aBL.mo65768a(e, c14280e.aAX - j);
                        } else {
                            this.aBL.mo65768a(e, 0L);
                        }
                        if (interfaceC14255bM65744BV != null) {
                            interfaceC14255bM65744BV.mo65605BQ();
                        }
                        z2 = z;
                    } catch (IOException e3) {
                        e = e3;
                        z = false;
                        if (this.aBL.mo65769a(e)) {
                        }
                    } catch (ArrayIndexOutOfBoundsException e4) {
                        e = e4;
                        z = false;
                        if (this.aBL.mo65769a(e)) {
                        }
                    } catch (IllegalAccessException e5) {
                        e = e5;
                        z = false;
                        if (this.aBL.mo65769a(e)) {
                        }
                    } catch (IllegalArgumentException e6) {
                        e = e6;
                        z = false;
                        if (this.aBL.mo65769a(e)) {
                        }
                    }
                    try {
                        C14280e.a aVar = new C14280e.a();
                        if (this.f59549nJ) {
                            interfaceC14255bM65744BV.mo65605BQ();
                            return;
                        }
                        C14280e c14280eM65835CE = aVar.m65841cO(this.aAO).m65840cN(this.aBN).m65837b(this.aBL).m65836a(this).m65838bx(this.aBl).m65843d(interfaceC14255bM65744BV).m65839c(this.aBK.m65747BY()).m65842ce(this.apn).m65835CE();
                        this.aBM = c14280eM65835CE;
                        c14280eM65835CE.run();
                        if (this.f59549nJ) {
                            this.aBM.pause();
                        }
                        interfaceC14255bM65744BV.mo65605BQ();
                        return;
                    } catch (FileDownloadGiveUpRetryException e7) {
                        e = e7;
                        if (this.aBL.mo65769a(e)) {
                        }
                    } catch (IOException e8) {
                        e = e8;
                        if (this.aBL.mo65769a(e)) {
                        }
                    } catch (ArrayIndexOutOfBoundsException e9) {
                        e = e9;
                        if (this.aBL.mo65769a(e)) {
                        }
                    } catch (IllegalAccessException e10) {
                        e = e10;
                        if (this.aBL.mo65769a(e)) {
                        }
                    } catch (IllegalArgumentException e11) {
                        e = e11;
                        if (this.aBL.mo65769a(e)) {
                        }
                    }
                } catch (Throwable th) {
                    if (interfaceC14255bM65744BV != null) {
                        interfaceC14255bM65744BV.mo65605BQ();
                    }
                    throw th;
                }
            } catch (FileDownloadGiveUpRetryException | IOException | ArrayIndexOutOfBoundsException | IllegalAccessException | IllegalArgumentException e12) {
                z = z2;
                e = e12;
            }
        }
        if (interfaceC14255bM65744BV != null) {
            interfaceC14255bM65744BV.mo65605BQ();
        }
    }

    /* JADX INFO: renamed from: com.kwad.framework.filedownloader.download.c$a */
    public static class a {
        private Boolean aBI;
        private InterfaceC14281f aBL;
        private final ConnectTask.C14274a aBO = new ConnectTask.C14274a();
        private Integer aBP;
        private String apn;

        /* JADX INFO: renamed from: a */
        public final a m65798a(InterfaceC14281f interfaceC14281f) {
            this.aBL = interfaceC14281f;
            return this;
        }

        /* JADX INFO: renamed from: cL */
        public final a m65802cL(int i) {
            this.aBO.m65753cK(i);
            return this;
        }

        /* JADX INFO: renamed from: cb */
        public final a m65803cb(String str) {
            this.aBO.m65751bY(str);
            return this;
        }

        /* JADX INFO: renamed from: cc */
        public final a m65804cc(String str) {
            this.aBO.m65752bZ(str);
            return this;
        }

        /* JADX INFO: renamed from: c */
        public final a m65801c(C14271b c14271b) {
            this.aBO.m65749a(c14271b);
            return this;
        }

        /* JADX INFO: renamed from: b */
        public final a m65799b(C14276a c14276a) {
            this.aBO.m65750a(c14276a);
            return this;
        }

        /* JADX INFO: renamed from: cd */
        public final a m65805cd(String str) {
            this.apn = str;
            return this;
        }

        /* JADX INFO: renamed from: bv */
        public final a m65800bv(boolean z) {
            this.aBI = Boolean.valueOf(z);
            return this;
        }

        /* JADX INFO: renamed from: i */
        public final a m65806i(Integer num) {
            this.aBP = num;
            return this;
        }

        /* JADX INFO: renamed from: Cr */
        public final RunnableC14278c m65797Cr() {
            if (this.aBL == null || this.apn == null || this.aBI == null || this.aBP == null) {
                throw new IllegalArgumentException(C14294f.m65906c("%s %s %B", this.aBL, this.apn, this.aBI));
            }
            ConnectTask connectTaskM65748BZ = this.aBO.m65748BZ();
            return new RunnableC14278c(connectTaskM65748BZ.aAO, this.aBP.intValue(), connectTaskM65748BZ, this.aBL, this.aBI.booleanValue(), this.apn, (byte) 0);
        }
    }
}
