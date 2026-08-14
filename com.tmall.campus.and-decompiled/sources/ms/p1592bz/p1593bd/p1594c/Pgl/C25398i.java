package ms.p1592bz.p1593bd.p1594c.Pgl;

import android.text.TextUtils;
import com.anythink.core.common.p186s.p187a.InterfaceC5106c;
import com.volcengine.mobsecBiz.matrix.pgla;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.Enumeration;
import ms.p1592bz.p1593bd.p1594c.Pgl.pblz;

/* JADX INFO: renamed from: ms.bz.bd.c.Pgl.i */
/* JADX INFO: loaded from: classes8.dex */
final class C25398i extends pblz.pgla {
    @Override // ms.bz.bd.c.Pgl.pblz.pgla
    /* JADX INFO: renamed from: vf */
    public final Object mo86473vf(long j, String str, Object obj) throws Throwable {
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                NetworkInterface networkInterfaceNextElement = networkInterfaces.nextElement();
                Enumeration<InetAddress> inetAddresses = networkInterfaceNextElement.getInetAddresses();
                while (inetAddresses.hasMoreElements()) {
                    InetAddress inetAddressNextElement = inetAddresses.nextElement();
                    String name = networkInterfaceNextElement.getName();
                    if (!TextUtils.isEmpty(name) && !inetAddressNextElement.isLoopbackAddress() && (inetAddressNextElement instanceof Inet4Address) && name.startsWith((String) pgla.m83695a(16777217, 0, 0L, "f77982", new byte[]{101, 56, 74, 72, 19}))) {
                        pgla.m83695a(16777217, 0, 0L, "950409", new byte[]{33, 57, 70, 84, 46, 42, 62, 6, 100, 119, 59, 119, 77, 65, 2, 43, 96});
                        networkInterfaceNextElement.getName();
                        return networkInterfaceNextElement.getName();
                    }
                }
            }
            return "";
        } catch (SocketException unused) {
            pgla.m83695a(16777217, 0, 0L, "a84f10", new byte[]{119, InterfaceC5106c.f17082c, 83, 82, 39, 55, 67, 29, 97, 36, 117, 41, 84, 82, 8, 38, 107, 21, InterfaceC5106c.f17082c});
            return "";
        }
    }
}
