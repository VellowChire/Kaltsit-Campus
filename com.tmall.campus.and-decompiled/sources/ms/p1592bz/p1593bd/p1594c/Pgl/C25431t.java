package ms.p1592bz.p1593bd.p1594c.Pgl;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.taobao.android.dxcommon.expression.DXNanoExpressionOPCode;
import com.volcengine.mobsecBiz.matrix.pgla;
import java.lang.reflect.Method;
import kotlin.p1590io.encoding.Base64;
import ms.p1592bz.p1593bd.p1594c.Pgl.pblz;

/* JADX INFO: renamed from: ms.bz.bd.c.Pgl.t */
/* JADX INFO: loaded from: classes8.dex */
final class C25431t extends pblz.pgla {
    @Override // ms.bz.bd.c.Pgl.pblz.pgla
    /* JADX INFO: renamed from: vf */
    public final Object mo86473vf(long j, String str, Object obj) throws Throwable {
        Context contextM86554a = pblw.m86553vf().m86554a();
        if (contextM86554a != null) {
            try {
                ConnectivityManager connectivityManager = (ConnectivityManager) contextM86554a.getSystemService((String) pgla.m83695a(16777217, 0, 0L, "7b00dc", new byte[]{37, 111, 77, 74, 94, 119, 32, 74, 119, 105, DXNanoExpressionOPCode.OP_CALL_MEGA_CALLBACK, 121}));
                Method declaredMethod = connectivityManager.getClass().getDeclaredMethod((String) pgla.m83695a(16777217, 0, 0L, "712c29", new byte[]{33, 54, 85, 54, 14, 58, Base64.padSymbol, 6, 102, 29, 35, 39, 86, 24, 31, 37, 29, 30, 101, 60}), new Class[0]);
                declaredMethod.setAccessible(true);
                NetworkInfo networkInfo = (NetworkInfo) declaredMethod.invoke(connectivityManager, new Object[0]);
                if (networkInfo != null) {
                    Method declaredMethod2 = networkInfo.getClass().getDeclaredMethod((String) pgla.m83695a(16777217, 0, 0L, "b1a2d9", new byte[]{122, 32, DXNanoExpressionOPCode.MAX_COUNT, 80, 90, 39, 109, 17, DXNanoExpressionOPCode.OP_CALL_MEGA_CALLBACK, 110, 118}), new Class[0]);
                    declaredMethod2.setAccessible(true);
                    Boolean bool = (Boolean) declaredMethod2.invoke(networkInfo, new Object[0]);
                    bool.booleanValue();
                    return bool;
                }
            } catch (Throwable unused) {
            }
        }
        return Boolean.FALSE;
    }
}
