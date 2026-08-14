package ms.p1592bz.p1593bd.p1594c.Pgl;

import com.taobao.android.dxcommon.expression.DXNanoExpressionOPCode;
import com.volcengine.mobsecBiz.matrix.pgla;
import java.lang.reflect.Method;
import java.util.HashSet;
import ms.p1592bz.p1593bd.p1594c.Pgl.pblz;

/* JADX INFO: renamed from: ms.bz.bd.c.Pgl.h0 */
/* JADX INFO: loaded from: classes8.dex */
final class C25396h0 extends pblz.pgla {
    @Override // ms.bz.bd.c.Pgl.pblz.pgla
    /* JADX INFO: renamed from: vf */
    public final Object mo86473vf(long j, String str, Object obj) throws Throwable {
        String[] strArr = {(String) pgla.m83695a(16777217, 0, 0L, "fed4f9", new byte[]{120, 119, 7, 79}), (String) pgla.m83695a(16777217, 0, 0L, "180b4e", new byte[]{45, DXNanoExpressionOPCode.MAX_COUNT, 86, 31}), (String) pgla.m83695a(16777217, 0, 0L, "411fb1", new byte[]{DXNanoExpressionOPCode.MAX_COUNT, 58, 84, 29}), (String) pgla.m83695a(16777217, 0, 0L, "f724c7", new byte[]{122, 48, 72, 90, 73}), (String) pgla.m83695a(16777217, 0, 0L, "a30e30", new byte[]{98, 52, 71, 28, 5}), (String) pgla.m83695a(16777217, 0, 0L, "c0a91c", new byte[]{106, 59, 19, 66, 3, 125}), (String) pgla.m83695a(16777217, 0, 0L, "dab23c", new byte[]{125, 118, 16, 81, 9, 125}), (String) pgla.m83695a(16777217, 0, 0L, "3da7cb", new byte[]{45, 104, 23, 83, 80, 96, 35}), (String) pgla.m83695a(16777217, 0, 0L, "7577cb", new byte[]{42, 62, 74, 70, 93, 114, DXNanoExpressionOPCode.OP_LOAD}), (String) pgla.m83695a(16777217, 0, 0L, "3a73c2", new byte[]{DXNanoExpressionOPCode.OP_LOAD, 98, 73, 84, 73, 43, 55}), (String) pgla.m83695a(16777217, 0, 0L, "91d06e", new byte[]{48, 35, 24, 87, 12, 118}), (String) pgla.m83695a(16777217, 0, 0L, "683138", new byte[]{105, 54, 69, 80, 5, 97}), (String) pgla.m83695a(16777217, 0, 0L, "2becee", new byte[]{DXNanoExpressionOPCode.OP_LOAD, 101, 23, 27, 87, 119}), (String) pgla.m83695a(16777217, 0, 0L, "01cded", new byte[]{32, 32, 5, 3}), (String) pgla.m83695a(16777217, 0, 0L, "38318d", new byte[]{32, 54, 65, 70, 12, 96, 56, 24, 112, 106}), (String) pgla.m83695a(16777217, 0, 0L, "ded861", new byte[]{120, 98, 30, 88, 28}), (String) pgla.m83695a(16777217, 0, 0L, "825fba", new byte[]{37, 57, 68, 1, 72}), (String) pgla.m83695a(16777217, 0, 0L, "c1863b", new byte[]{125, 35, 71, 87, 31}), (String) pgla.m83695a(16777217, 0, 0L, "513756", new byte[]{44, 60, 78, 76, 24})};
        HashSet hashSet = new HashSet();
        try {
            Method declaredMethod = Class.forName((String) pgla.m83695a(16777217, 0, 0L, "56003b", new byte[]{37, 58, 71, 86, 3, 124, DXNanoExpressionOPCode.OP_CALL_MEGA_CALLBACK, 89, 110, 115, 106, 7, 70, 86, 26, 124, 53, 18, 76, 97, 42, 53, 68, 65, 30})).getDeclaredMethod((String) pgla.m83695a(16777217, 0, 0L, "a580bc", new byte[]{124, 62, 88, 80, 110, 113, 112, 2, 96, 99, 117, 36}), new Class[0]);
            declaredMethod.setAccessible(true);
            String[] strArr2 = (String[]) declaredMethod.invoke(null, new Object[0]);
            if (strArr2 != null) {
                for (String str2 : strArr2) {
                    for (int i = 0; i < 19; i++) {
                        String str3 = strArr[i];
                        if (str2.toLowerCase().contains(str3)) {
                            hashSet.add(str3);
                        }
                    }
                }
            }
        } catch (Exception unused) {
        }
        return hashSet.toString();
    }
}
