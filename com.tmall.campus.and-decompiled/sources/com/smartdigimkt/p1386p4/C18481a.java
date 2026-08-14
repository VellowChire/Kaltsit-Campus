package com.smartdigimkt.p1386p4;

import com.smartdigimkt.p1380o4.AbstractC18416d;
import com.smartdigimkt.p1380o4.InterfaceC18415c;
import java.net.SocketException;

/* JADX INFO: renamed from: com.smartdigimkt.p4.a */
/* JADX INFO: loaded from: classes6.dex */
public final class C18481a extends AbstractC18484d {
    @Override // com.smartdigimkt.p1386p4.AbstractC18484d
    /* JADX INFO: renamed from: a */
    public final synchronized void mo77473a(AbstractC18416d abstractC18416d, InterfaceC18415c interfaceC18415c) {
        try {
            if (this.f68323d.getInputStream().read(this.f68325f, 0, 1) == -1) {
                throw new SocketException("Socket.InputStream read length = -1!");
            }
            byte[] bArr = this.f68325f;
            byte b = bArr[0];
            bArr[0] = 0;
            if (b != 1) {
                throw new Exception("Response Error Code:" + ((int) b));
            }
            if (interfaceC18415c != null) {
                interfaceC18415c.mo77399a(abstractC18416d);
            }
            abstractC18416d.toString();
        } catch (Throwable th) {
            throw th;
        }
    }
}
