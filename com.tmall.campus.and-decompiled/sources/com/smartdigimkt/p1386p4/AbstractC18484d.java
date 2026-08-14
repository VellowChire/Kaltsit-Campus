package com.smartdigimkt.p1386p4;

import com.smartdigimkt.p1380o4.AbstractC18416d;
import com.smartdigimkt.p1380o4.InterfaceC18415c;
import com.smartdigimkt.p1393q4.C18506a;
import com.smartdigimkt.p1424v4.C19111d;
import com.smartdigimkt.p1430w4.C19181a;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.Socket;

/* JADX INFO: renamed from: com.smartdigimkt.p4.d */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC18484d {

    /* JADX INFO: renamed from: b */
    public String f68321b;

    /* JADX INFO: renamed from: c */
    public int f68322c;

    /* JADX INFO: renamed from: d */
    public Socket f68323d;

    /* JADX INFO: renamed from: a */
    public final String f68320a = getClass().getSimpleName();

    /* JADX INFO: renamed from: e */
    public byte[] f68324e = null;

    /* JADX INFO: renamed from: f */
    public final byte[] f68325f = new byte[1];

    /* JADX INFO: renamed from: a */
    public static void m77474a(AbstractC18484d abstractC18484d, AbstractC18416d abstractC18416d) {
        synchronized (abstractC18484d) {
            try {
                Socket socket = abstractC18484d.f68323d;
                if (socket == null || !socket.isConnected() || abstractC18484d.f68323d.isClosed()) {
                    abstractC18484d.m77475a(abstractC18416d);
                }
                byte[] bArrMo77397b = abstractC18416d.mo77397b();
                if (bArrMo77397b != null) {
                    int length = bArrMo77397b.length;
                    if (bArrMo77397b.length == 0) {
                        return;
                    }
                    int i = length + 7;
                    byte[] bArr = abstractC18484d.f68324e;
                    if (bArr == null || bArr.length < i) {
                        abstractC18484d.f68324e = new byte[i];
                    }
                    byte[] bArr2 = abstractC18484d.f68324e;
                    bArr2[0] = 0;
                    bArr2[1] = (byte) 3;
                    bArr2[2] = (byte) abstractC18416d.mo77395a();
                    byte[] bArr3 = abstractC18484d.f68324e;
                    bArr3[3] = (byte) ((length >>> 24) & 255);
                    bArr3[4] = (byte) ((length >>> 16) & 255);
                    bArr3[5] = (byte) ((length >>> 8) & 255);
                    bArr3[6] = (byte) (length & 255);
                    System.arraycopy(bArrMo77397b, 0, bArr3, 7, bArrMo77397b.length);
                    OutputStream outputStream = abstractC18484d.f68323d.getOutputStream();
                    outputStream.write(abstractC18484d.f68324e, 0, i);
                    outputStream.flush();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo77473a(AbstractC18416d abstractC18416d, InterfaceC18415c interfaceC18415c);

    /* JADX INFO: renamed from: a */
    public final void m77475a(AbstractC18416d abstractC18416d) {
        synchronized (this) {
            try {
                if (this.f68323d == null) {
                    Socket socket = new Socket();
                    this.f68323d = socket;
                    socket.setSoTimeout(60000);
                }
                abstractC18416d.getClass();
                C19181a c19181aM78058a = C19111d.m78055c().m78058a();
                C18506a c18506a = c19181aM78058a != null ? new C18506a(c19181aM78058a.f70632C, c19181aM78058a.f70633D) : null;
                if (c18506a != null) {
                    this.f68321b = c18506a.f68372a;
                    this.f68322c = c18506a.f68373b;
                    this.f68323d.connect(new InetSocketAddress(this.f68321b, this.f68322c), 30000);
                } else {
                    throw new IllegalArgumentException("The domain must not can be null or empty.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
