package com.anythink.core.common.p157m.p162d.p163a;

import com.anythink.core.common.p157m.p160b.C4876h;
import com.anythink.core.common.p157m.p162d.AbstractC4898f;
import com.anythink.core.common.p202v.C5202p;
import com.anythink.core.common.p202v.p204b.AbstractRunnableC5187f;
import com.anythink.core.common.p202v.p204b.C5185d;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketException;

/* JADX INFO: renamed from: com.anythink.core.common.m.d.a.d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4893d {

    /* JADX INFO: renamed from: c */
    private static final int f15047c = 0;

    /* JADX INFO: renamed from: d */
    private static final int f15048d = 7;

    /* JADX INFO: renamed from: b */
    protected Socket f15050b;

    /* JADX INFO: renamed from: e */
    private String f15051e;

    /* JADX INFO: renamed from: f */
    private int f15052f;

    /* JADX INFO: renamed from: a */
    private final String f15049a = getClass().getSimpleName();

    /* JADX INFO: renamed from: g */
    private byte[] f15053g = null;

    /* JADX INFO: renamed from: h */
    private final byte[] f15054h = new byte[1];

    /* JADX INFO: renamed from: a */
    public abstract void mo11738a(AbstractC4898f abstractC4898f, AbstractC4898f.a aVar);

    /* JADX INFO: renamed from: a */
    private void m11742a(AbstractC4898f abstractC4898f) {
        synchronized (this) {
            try {
                if (this.f15050b == null) {
                    Socket socket = new Socket();
                    this.f15050b = socket;
                    socket.setSoTimeout(60000);
                }
                C4876h c4876hMo11754a_ = abstractC4898f.mo11754a_();
                if (c4876hMo11754a_ != null) {
                    this.f15051e = c4876hMo11754a_.m11702a();
                    this.f15052f = c4876hMo11754a_.m11703b();
                    this.f15050b.connect(new InetSocketAddress(this.f15051e, this.f15052f), 30000);
                } else {
                    throw new IllegalArgumentException("The domain must not can be null or empty.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m11739a() {
        synchronized (this) {
            try {
                Socket socket = this.f15050b;
                if (socket != null) {
                    socket.close();
                    this.f15050b = null;
                }
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private boolean m11745b() {
        Socket socket = this.f15050b;
        return (socket == null || !socket.isConnected() || this.f15050b.isClosed()) ? false : true;
    }

    /* JADX INFO: renamed from: b */
    public final void m11748b(final AbstractC4898f abstractC4898f, final AbstractC4898f.a aVar) {
        AbstractRunnableC5187f abstractRunnableC5187f = new AbstractRunnableC5187f() { // from class: com.anythink.core.common.m.d.a.d.1
            @Override // com.anythink.core.common.p202v.p204b.AbstractRunnableC5187f
            /* JADX INFO: renamed from: a */
            public final void mo11641a() {
                try {
                    try {
                        AbstractC4893d.this.m11744b(abstractC4898f);
                        AbstractC4893d.this.mo11738a(abstractC4898f, aVar);
                    } catch (SocketException unused) {
                        AbstractC4893d.m11740a(AbstractC4893d.this);
                        AbstractC4893d.this.m11744b(abstractC4898f);
                        AbstractC4893d.this.mo11738a(abstractC4898f, aVar);
                    }
                } catch (Throwable th) {
                    th.getMessage();
                    C5202p.m14647a(th.getStackTrace());
                    String unused2 = AbstractC4893d.this.f15051e;
                    int unused3 = AbstractC4893d.this.f15052f;
                    AbstractC4898f.a aVar2 = aVar;
                    if (aVar2 != null) {
                        aVar2.mo11756a(th);
                    }
                }
            }
        };
        int iMo11732a = abstractC4898f.mo11732a();
        if (iMo11732a == 6 || iMo11732a == 9) {
            C5185d.m14395a().m14403a(abstractRunnableC5187f, 2);
        } else {
            C5185d.m14395a().m14403a(abstractRunnableC5187f, 3);
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m11747a(InputStream inputStream) throws SocketException {
        if (inputStream.read(this.f15054h, 0, 1) == -1) {
            throw new SocketException("Socket.InputStream read length = -1!");
        }
        byte[] bArr = this.f15054h;
        byte b = bArr[0];
        bArr[0] = 0;
        return b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public synchronized void m11744b(AbstractC4898f abstractC4898f) {
        try {
            Socket socket = this.f15050b;
            if (socket == null || !socket.isConnected() || this.f15050b.isClosed()) {
                synchronized (this) {
                    try {
                        if (this.f15050b == null) {
                            Socket socket2 = new Socket();
                            this.f15050b = socket2;
                            socket2.setSoTimeout(60000);
                        }
                        C4876h c4876hMo11754a_ = abstractC4898f.mo11754a_();
                        if (c4876hMo11754a_ != null) {
                            this.f15051e = c4876hMo11754a_.m11702a();
                            this.f15052f = c4876hMo11754a_.m11703b();
                            this.f15050b.connect(new InetSocketAddress(this.f15051e, this.f15052f), 30000);
                        } else {
                            throw new IllegalArgumentException("The domain must not can be null or empty.");
                        }
                    } finally {
                    }
                }
            }
            byte[] bArrMo11734c = abstractC4898f.mo11734c();
            if (bArrMo11734c != null) {
                int length = bArrMo11734c.length;
                if (bArrMo11734c.length == 0) {
                    return;
                }
                int i = length + 7;
                byte[] bArr = this.f15053g;
                if (bArr == null || bArr.length < i) {
                    this.f15053g = new byte[i];
                }
                byte[] bArr2 = this.f15053g;
                bArr2[0] = 0;
                bArr2[1] = 3;
                bArr2[2] = (byte) abstractC4898f.mo11732a();
                byte[] bArr3 = this.f15053g;
                bArr3[3] = (byte) ((length >>> 24) & 255);
                bArr3[4] = (byte) ((length >>> 16) & 255);
                bArr3[5] = (byte) ((length >>> 8) & 255);
                bArr3[6] = (byte) (length & 255);
                System.arraycopy(bArrMo11734c, 0, bArr3, 7, bArrMo11734c.length);
                OutputStream outputStream = this.f15050b.getOutputStream();
                outputStream.write(this.f15053g, 0, i);
                outputStream.flush();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m11740a(AbstractC4893d abstractC4893d) {
        synchronized (abstractC4893d) {
            try {
                Socket socket = abstractC4893d.f15050b;
                if (socket != null) {
                    socket.close();
                    abstractC4893d.f15050b = null;
                }
            } catch (Exception unused) {
            }
        }
    }
}
