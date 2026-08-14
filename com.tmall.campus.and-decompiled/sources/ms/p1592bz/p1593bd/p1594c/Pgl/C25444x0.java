package ms.p1592bz.p1593bd.p1594c.Pgl;

import com.anythink.core.common.p186s.p187a.InterfaceC5106c;
import com.volcengine.mobsecBiz.matrix.pgla;
import java.lang.reflect.Method;
import ms.p1592bz.p1593bd.p1594c.Pgl.pblz;

/* JADX INFO: renamed from: ms.bz.bd.c.Pgl.x0 */
/* JADX INFO: loaded from: classes8.dex */
final class C25444x0 extends pblz.pgla {
    @Override // ms.bz.bd.c.Pgl.pblz.pgla
    /* JADX INFO: renamed from: vf */
    public final Object mo86473vf(long j, String str, Object obj) throws Throwable {
        try {
            Class<?> cls = Class.forName((String) pgla.m83695a(16777217, 0, 0L, "fe9a42", new byte[]{116, 104, 71, 91, 24, 54, 43, 69, 102, 53, 101, 104, 67, 17, 69, 48, 98, 71, 38, 32, 98, 104, 94, 20, 69, 7, 65, 106, 109, 37, 96, 104, 88, 30, InterfaceC5106c.f17082c, 36, 98, 103, 103, InterfaceC5106c.f17082c, 99, 98, 82, 1, 59, 55, 106, 82, 97, 53, 114, 117, 107, 17, 10, 53, 113, 65, 122}));
            Method declaredMethod = cls.getDeclaredMethod((String) pgla.m83695a(16777217, 0, 0L, "bff27e", new byte[]{126, 101, 7, 77, 41, 97, 79, 66, 32, 87, 96, 97, 7}), new Class[0]);
            declaredMethod.setAccessible(true);
            Object objNewInstance = cls.newInstance();
            if (objNewInstance == null || !((Boolean) declaredMethod.invoke(objNewInstance, new Object[0])).booleanValue()) {
                return null;
            }
            return (String) pgla.m83695a(16777217, 0, 0L, "894e7b", new byte[]{39, 62, 80, 36, 27, 112, 41});
        } catch (Throwable unused) {
            pgla.m83695a(16777217, 0, 0L, "158d9a", new byte[]{39, 54, 77});
            return null;
        }
    }
}
