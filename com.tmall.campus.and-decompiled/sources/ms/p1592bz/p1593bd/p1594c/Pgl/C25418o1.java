package ms.p1592bz.p1593bd.p1594c.Pgl;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.anythink.core.common.p157m.C4913q;
import com.anythink.core.common.p186s.p187a.InterfaceC5106c;
import com.taobao.android.dxcommon.expression.DXNanoExpressionOPCode;
import com.volcengine.mobsecBiz.matrix.pgla;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: ms.bz.bd.c.Pgl.o1 */
/* JADX INFO: loaded from: classes8.dex */
public final class C25418o1 {

    /* JADX INFO: renamed from: vf */
    private static C25418o1 f78335vf;

    /* JADX INFO: renamed from: a */
    private Context f78336a;

    /* JADX INFO: renamed from: t */
    private ArrayList f78337t = new ArrayList();

    private C25418o1(Context context) {
        this.f78336a = null;
        this.f78336a = context;
    }

    /* JADX INFO: renamed from: vf */
    public static C25418o1 m86495vf(Context context) {
        if (f78335vf == null) {
            synchronized (C25418o1.class) {
                try {
                    if (f78335vf == null) {
                        f78335vf = new C25418o1(context);
                    }
                } finally {
                }
            }
        }
        return f78335vf;
    }

    /* JADX INFO: renamed from: a */
    public final int m86496a() {
        Intent intentRegisterReceiver = this.f78336a.registerReceiver(null, new IntentFilter((String) pgla.m83695a(16777217, 0, 0L, "9db7e8", new byte[]{41, 104, 21, 81, 85, 38, 62, 11, 58, 105, 60, 99, 31, 87, 20, 46, 57, 81, 58, 104, 38, 40, DXNanoExpressionOPCode.MAX_COUNT, 98, 110, 27, 31, 119, 10, 88, 11, 78, 48, 109, 125, 10, 30})));
        if (intentRegisterReceiver == null) {
            return -1;
        }
        int intExtra = intentRegisterReceiver.getIntExtra((String) pgla.m83695a(16777217, 0, 0L, "121b32", new byte[]{DXNanoExpressionOPCode.MAX_COUNT, 36, 67, 2, 25, 54}), -1);
        return (intExtra == 2 || intExtra == 5) ? 1 : 0;
    }

    /* JADX INFO: renamed from: dt */
    public final void m86497dt() {
        int i;
        int iM86499t;
        int iM86500vf;
        try {
            if (pble.m86520vf() != null) {
                try {
                    synchronized (this) {
                        iM86499t = m86499t();
                        iM86500vf = m86500vf();
                    }
                    i = (iM86499t * 10000) + iM86500vf;
                } catch (Exception unused) {
                    i = C4913q.f15307m;
                }
                this.f78337t.add(Integer.valueOf(i));
                try {
                    int size = this.f78337t.size();
                    if (size > 20) {
                        ArrayList arrayList = new ArrayList(this.f78337t.subList(size - 10, size));
                        this.f78337t.clear();
                        this.f78337t = arrayList;
                        return;
                    }
                    return;
                } catch (Throwable unused2) {
                    return;
                }
            }
        } catch (Throwable unused3) {
        }
        pgla.m83695a(16777217, 0, 0L, "d997ca", new byte[]{118, DXNanoExpressionOPCode.MAX_COUNT, 79, InterfaceC5106c.f17081b, 87, 54, 97, 29, 124, 100, 125, 25, 75, 87, 72, 115, 117, 1, 91, 115, 116, 47, 95, 80, 111, 98, 117, 17, 102, 96, 53, DXNanoExpressionOPCode.OP_CALL_MEGA_CALLBACK, 68, 3, 94, 119, 100, 19, 111, 117, 122, 46, 68, 71});
    }

    /* JADX INFO: renamed from: i */
    public final synchronized int[] m86498i() {
        int size = this.f78337t.size();
        if (size <= 0) {
            return new int[0];
        }
        if (size == 1) {
            return new int[]{((Integer) this.f78337t.get(0)).intValue()};
        }
        try {
            ArrayList arrayList = this.f78337t;
            int i = size - 10;
            if (i <= 0) {
                i = 0;
            }
            List listSubList = arrayList.subList(i, size);
            int[] iArr = new int[listSubList.size()];
            for (int i2 = 0; i2 < listSubList.size(); i2++) {
                iArr[i2] = ((Integer) listSubList.get(i2)).intValue();
            }
            return iArr;
        } catch (Throwable unused) {
            return new int[0];
        }
    }

    /* JADX INFO: renamed from: t */
    public final int m86499t() {
        Intent intentRegisterReceiver = this.f78336a.registerReceiver(null, new IntentFilter((String) pgla.m83695a(16777217, 0, 0L, "06808f", new byte[]{32, 58, 79, 86, 8, 120, 55, 89, 96, 110, 53, DXNanoExpressionOPCode.OP_LOAD, 69, 80, 73, 112, 48, 3, 96, 111, 47, 122, 105, 101, DXNanoExpressionOPCode.MAX_COUNT, 69, 22, 37, 80, 95, 2, 28, 106, 106, 32, 84, 23})));
        if (intentRegisterReceiver == null) {
            return -1;
        }
        return intentRegisterReceiver.getIntExtra((String) pgla.m83695a(16777217, 0, 0L, "d6bce0", new byte[]{101, 56, 4, 16, 93, 34, 99}), -1);
    }

    /* JADX INFO: renamed from: vf */
    public final int m86500vf() {
        if (this.f78336a.registerReceiver(null, new IntentFilter((String) pgla.m83695a(16777217, 0, 0L, "9ac916", new byte[]{41, 109, 20, 95, 1, 40, 62, 14, 59, 103, 60, 102, 30, 89, InterfaceC5106c.f17081b, 32, 57, 84, 59, 102, 38, 45, DXNanoExpressionOPCode.OP_CALL_MEGA_CALLBACK, 108, 58, 21, 31, 114, 11, 86, 11, 75, DXNanoExpressionOPCode.OP_LOAD, 99, 41, 4, 30}))) == null) {
            return -1;
        }
        return Math.round(((r1.getIntExtra((String) pgla.m83695a(16777217, 0, 0L, "5aa482", new byte[]{40, 102, 4, 69, 11}), -1) / r1.getIntExtra((String) pgla.m83695a(16777217, 0, 0L, "eeb620", new byte[]{103, 100, 16, 78, 8}), -1)) * 100.0f) * 10.0f) / 10;
    }
}
