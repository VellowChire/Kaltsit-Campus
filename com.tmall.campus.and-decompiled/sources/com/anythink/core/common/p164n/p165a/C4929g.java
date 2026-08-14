package com.anythink.core.common.p164n.p165a;

import com.anythink.core.common.p164n.p165a.AbstractC4926d;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

/* JADX INFO: renamed from: com.anythink.core.common.n.a.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C4929g extends AbstractC4926d {
    public C4929g(String str, int i, long j) {
        super(str, i, j);
    }

    private C4929g(String str, int i, long j, int i2) {
        super(str, i, j, i2);
    }

    @Override // com.anythink.core.common.p164n.p165a.AbstractC4926d
    /* JADX INFO: renamed from: a */
    public final C4927e mo11831a(AbstractC4926d.a aVar, String str, String str2, int i) throws Throwable {
        C4924b c4924b = new C4924b((short) (Math.random() * 65535.0d), i, str2);
        byte[] bArrM11816b = c4924b.m11816b();
        InetAddress byName = InetAddress.getByName(str);
        DatagramSocket datagramSocket = null;
        try {
            final DatagramSocket datagramSocket2 = new DatagramSocket();
            try {
                DatagramPacket datagramPacket = new DatagramPacket(bArrM11816b, bArrM11816b.length, byName, this.f15412b);
                try {
                    datagramSocket2.setSoTimeout((int) this.f15411a);
                } catch (Throwable unused) {
                    datagramSocket2.setSoTimeout(500);
                }
                aVar.f15415a.add(new Runnable() { // from class: com.anythink.core.common.n.a.g.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            datagramSocket2.disconnect();
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        try {
                            datagramSocket2.close();
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                    }
                });
                datagramSocket2.send(datagramPacket);
                DatagramPacket datagramPacket2 = new DatagramPacket(new byte[1500], 1500);
                datagramSocket2.receive(datagramPacket2);
                C4927e c4927e = new C4927e(str, c4924b, datagramPacket2.getData());
                datagramSocket2.close();
                return c4927e;
            } catch (Throwable th) {
                th = th;
                datagramSocket = datagramSocket2;
                if (datagramSocket != null) {
                    datagramSocket.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
