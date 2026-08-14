package com.smartdigimkt.p1386p4;

import com.smartdigimkt.p1380o4.AbstractC18416d;
import com.smartdigimkt.p1380o4.InterfaceC18415c;
import java.io.InputStream;
import java.net.SocketException;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.smartdigimkt.p4.b */
/* JADX INFO: loaded from: classes6.dex */
public final class C18482b extends AbstractC18484d {
    @Override // com.smartdigimkt.p1386p4.AbstractC18484d
    /* JADX INFO: renamed from: a */
    public final synchronized void mo77473a(AbstractC18416d abstractC18416d, InterfaceC18415c interfaceC18415c) {
        InputStream inputStream = this.f68323d.getInputStream();
        if (inputStream.read(this.f68325f, 0, 1) == -1) {
            throw new SocketException("Socket.InputStream read length = -1!");
        }
        byte[] bArr = this.f68325f;
        byte b = bArr[0];
        bArr[0] = 0;
        if (b != 2) {
            if (interfaceC18415c != null) {
                interfaceC18415c.mo77399a((Object) null);
            }
            return;
        }
        inputStream.read(new byte[1], 0, 1);
        byte[] bArr2 = new byte[4];
        inputStream.read(bArr2, 0, 4);
        int i = ByteBuffer.wrap(bArr2).getInt();
        if (i <= 0) {
            if (interfaceC18415c != null) {
                interfaceC18415c.mo77399a((Object) null);
            }
            return;
        }
        byte[] bArr3 = new byte[i];
        inputStream.read(bArr3, 0, i);
        String str = new String(bArr3);
        if (interfaceC18415c != null) {
            interfaceC18415c.mo77399a(str);
        }
    }
}
