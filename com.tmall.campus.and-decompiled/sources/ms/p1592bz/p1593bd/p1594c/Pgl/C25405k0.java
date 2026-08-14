package ms.p1592bz.p1593bd.p1594c.Pgl;

import android.content.Context;
import com.anythink.core.common.p186s.p187a.InterfaceC5106c;
import com.taobao.android.dxcommon.expression.DXNanoExpressionOPCode;
import com.volcengine.mobsecBiz.matrix.pgla;
import java.lang.reflect.Method;
import kotlin.jvm.internal.ByteCompanionObject;
import ms.p1592bz.p1593bd.p1594c.Pgl.pblz;

/* JADX INFO: renamed from: ms.bz.bd.c.Pgl.k0 */
/* JADX INFO: loaded from: classes8.dex */
final class C25405k0 extends pblz.pgla {
    @Override // ms.bz.bd.c.Pgl.pblz.pgla
    /* JADX INFO: renamed from: vf */
    public final Object mo86473vf(long j, String str, Object obj) throws Throwable {
        double dDoubleValue;
        Context contextM86554a = pblw.m86553vf().m86554a();
        try {
            Class<?> cls = Class.forName(new String(pblr.m86547vf((String) pgla.m83695a(16777217, 0, 0L, "922ed4", new byte[]{126, 99, 23, 23, 13, 39, 104, 22, 53, 100, 126, 53, 23, 69, 12, 113, 108, 21, 53, 108, 126, 100, 19, 20, 13, 122, 108, 22, 52, 97, 126, 101, 22, 67, 13, 38, 108, 66, 53, 54, 122, 53, 23, 23, 12, 112, 104, 22, 54, 101, 126, 54, 22, 70, 13, 118, 109, 65, 54, 101, ByteCompanionObject.MAX_VALUE, 98, 23, 23, 13, 117, 108, 74, 53, 54, 126, 101}))));
            Object objNewInstance = cls.getConstructor(Context.class).newInstance(contextM86554a);
            Method declaredMethod = cls.getDeclaredMethod(new String(pblr.m86547vf((String) pgla.m83695a(16777217, 0, 0L, "81e6d5", new byte[]{ByteCompanionObject.MAX_VALUE, 100, InterfaceC5106c.f17081b, 23, 12, 118, 111, 65, 99, 48, ByteCompanionObject.MAX_VALUE, 102, 65, 16, 13, 115, 109, 71, 98, DXNanoExpressionOPCode.MAX_COUNT, 124, 99, InterfaceC5106c.f17081b, 68, 12, 117, 109, 69, 99, 52}))), String.class);
            declaredMethod.setAccessible(true);
            dDoubleValue = ((Double) declaredMethod.invoke(objNewInstance, new String(pblr.m86547vf((String) pgla.m83695a(16777217, 0, 0L, "3a6d16", new byte[]{116, DXNanoExpressionOPCode.OP_LOAD, 19, 65, 89, 117, 103, 20, DXNanoExpressionOPCode.OP_LOAD, 97, 117, DXNanoExpressionOPCode.OP_LOAD, 18, 73, 92, 36, 102, 19, DXNanoExpressionOPCode.OP_LOAD, 101, 117, DXNanoExpressionOPCode.MAX_COUNT, 19, 65, 88, 114, 102, 25, 48, 96, 117, 58}))))).doubleValue();
        } catch (Throwable unused) {
            dDoubleValue = 0.0d;
        }
        return Integer.toString((int) dDoubleValue);
    }
}
