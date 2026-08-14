package ms.p1592bz.p1593bd.p1594c.Pgl;

import android.util.SparseArray;
import com.anythink.core.common.p186s.p187a.InterfaceC5106c;
import com.taobao.android.dxcommon.expression.DXNanoExpressionOPCode;

/* JADX INFO: loaded from: classes8.dex */
public final class pblz {

    /* JADX INFO: renamed from: a */
    private static final SparseArray<pgla> f78403a = new SparseArray<>();

    /* JADX INFO: renamed from: vf */
    public static final /* synthetic */ int f78404vf = 0;

    public static abstract class pgla {
        /* JADX INFO: renamed from: vf */
        public Object mo86558vf(int i, int i2, long j, String str, Object obj) throws Throwable {
            return mo86473vf(j, str, obj);
        }

        /* JADX INFO: renamed from: vf */
        public Object mo86473vf(long j, String str, Object obj) throws Throwable {
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static Object m86567vf(int i, int i2, long j, String str, Object obj) {
        pgla pglaVar = f78403a.get(i);
        if (pglaVar == null) {
            throw new RuntimeException(String.format((String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "90798e", new byte[]{39, 34, 4, 78, 8, 118, InterfaceC5106c.f17082c, 81, 35, 109, 104, 59, 87, 13, 14, 124, 44, 16, 106, 96, 44}), Integer.valueOf(i)));
        }
        try {
            return pglaVar.mo86558vf(i, i2, j, str, obj);
        } catch (Throwable th) {
            throw new RuntimeException(th);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m86568vf(int i, pgla pglaVar) {
        SparseArray<pgla> sparseArray = f78403a;
        pgla pglaVar2 = sparseArray.get(i);
        if (pglaVar2 != null) {
            throw new RuntimeException(String.format((String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "c6ad67", new byte[]{55, 39, 82, 24, 8, 36, 32, 21, 53, DXNanoExpressionOPCode.OP_LOAD, 124, 116, 0, 21, 14, 41, 115, 3, 53, 38, 60}), pglaVar2.toString()));
        }
        sparseArray.put(i, pglaVar);
    }
}
