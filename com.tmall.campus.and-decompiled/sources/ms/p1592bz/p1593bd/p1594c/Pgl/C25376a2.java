package ms.p1592bz.p1593bd.p1594c.Pgl;

import android.content.Context;
import com.anythink.core.common.p186s.p187a.InterfaceC5106c;
import com.taobao.android.dxcommon.expression.DXNanoExpressionOPCode;
import com.volcengine.mobsecBiz.matrix.pgla;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: ms.bz.bd.c.Pgl.a2 */
/* JADX INFO: loaded from: classes8.dex */
public final class C25376a2 {

    /* JADX INFO: renamed from: a */
    private Class f78310a;

    /* JADX INFO: renamed from: dt */
    private Method f78311dt;

    /* JADX INFO: renamed from: t */
    private Object f78312t;

    /* JADX INFO: renamed from: vf */
    private final Context f78313vf;

    public C25376a2(Context context) {
        this.f78313vf = context;
        try {
            Class<?> cls = Class.forName((String) pgla.m83695a(16777217, 0, 0L, "6fd825", new byte[]{36, 107, 26, 2, 12, 44, DXNanoExpressionOPCode.OP_LOAD, 85, 58, 97, 35, 42, 30, 72, 67, 43, 56, 87, 57, 38, 14, 96, 39, 94, 2, 52, 60, 67, 48, 122, 14, 105, 7, InterfaceC5106c.f17081b}));
            this.f78310a = cls;
            this.f78312t = cls.newInstance();
        } catch (Exception unused) {
        }
        try {
            this.f78311dt = this.f78310a.getMethod((String) pgla.m83695a(16777217, 0, 0L, "589b43", new byte[]{35, InterfaceC5106c.f17082c, 94, 57, 42, 13, 18}), Context.class);
        } catch (Exception unused2) {
        }
    }

    /* JADX INFO: renamed from: vf */
    public final String m86476vf() {
        Context context = this.f78313vf;
        Method method = this.f78311dt;
        Object obj = this.f78312t;
        if (obj != null && method != null) {
            try {
                return (String) method.invoke(obj, context);
            } catch (Exception unused) {
            }
        }
        return null;
    }
}
