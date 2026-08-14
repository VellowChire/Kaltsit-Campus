package ms.p1592bz.p1593bd.p1594c.Pgl;

import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.text.TextUtils;
import com.anythink.core.common.p186s.p187a.InterfaceC5106c;
import com.volcengine.mobsecBiz.matrix.pgla;
import java.lang.reflect.Method;
import ms.p1592bz.p1593bd.p1594c.Pgl.pblz;

/* JADX INFO: renamed from: ms.bz.bd.c.Pgl.y */
/* JADX INFO: loaded from: classes8.dex */
final class C25446y extends pblz.pgla {
    @Override // ms.bz.bd.c.Pgl.pblz.pgla
    /* JADX INFO: renamed from: vf */
    public final Object mo86473vf(long j, String str, Object obj) throws Throwable {
        String string;
        try {
            WifiInfo connectionInfo = ((WifiManager) pblw.m86553vf().m86554a().getApplicationContext().getSystemService((String) pgla.m83695a(16777217, 0, 0L, "3fbede", new byte[]{53, 109, 23, 24}))).getConnectionInfo();
            Method declaredMethod = connectionInfo.getClass().getDeclaredMethod(new String(pblr.m86547vf((String) pgla.m83695a(16777217, 0, 0L, "61dc8f", new byte[]{113, 100, 65, 66, 80, 37, 97, 73, 98, 99, 115, 98, 65, 67, 81, 37, 98, 66, 99, 102, 112, 96, InterfaceC5106c.f17081b, 68}))), new Class[0]);
            declaredMethod.setAccessible(true);
            string = Integer.toString(((Integer) declaredMethod.invoke(connectionInfo, new Object[0])).intValue());
        } catch (Throwable unused) {
            string = null;
        }
        return TextUtils.isEmpty(string) ? (String) pgla.m83695a(16777217, 0, 0L, "587fb1", new byte[]{116}) : string.trim();
    }
}
