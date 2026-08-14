package ms.p1592bz.p1593bd.p1594c.Pgl;

import android.text.TextUtils;
import android.view.Display;
import com.anythink.core.common.p186s.p187a.InterfaceC5106c;
import com.taobao.android.dxcommon.expression.DXNanoExpressionOPCode;
import com.volcengine.mobsecBiz.matrix.pgla;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.jvm.internal.ByteCompanionObject;
import kotlin.p1590io.encoding.Base64;
import org.json.JSONObject;

/* JADX INFO: renamed from: ms.bz.bd.c.Pgl.q1 */
/* JADX INFO: loaded from: classes8.dex */
public final class C25424q1 {

    /* JADX INFO: renamed from: vf */
    private static C25424q1 f78413vf;

    /* JADX INFO: renamed from: a */
    private long f78414a;

    /* JADX INFO: renamed from: dt */
    private long f78415dt;

    /* JADX INFO: renamed from: fo */
    private boolean f78416fo;

    /* JADX INFO: renamed from: g */
    private String f78417g;

    /* JADX INFO: renamed from: i */
    private int f78418i = 1;

    /* JADX INFO: renamed from: mj */
    private String f78419mj;

    /* JADX INFO: renamed from: t */
    private long f78420t;

    /* JADX INFO: renamed from: w */
    private long f78421w;

    /* JADX INFO: renamed from: y */
    private String f78422y;

    private C25424q1() {
    }

    /* JADX INFO: renamed from: a */
    public static String m86575a(Display[] displayArr) {
        try {
            StringBuilder sb = new StringBuilder();
            for (Display display : displayArr) {
                StringBuilder sb2 = new StringBuilder();
                Object objM86576vf = m86576vf(display, (String) pgla.m83695a(16777217, 0, 0L, "fbb0ac", new byte[]{122, 68, 24, 87, 78, 120, 100, 90, 26, 110, 113, 111}));
                sb2.append(m86576vf(objM86576vf, (String) pgla.m83695a(16777217, 0, 0L, "f42403", new byte[]{120, 33, 79, 69, 29, 20, 100, 22, 104, 101, 112, DXNanoExpressionOPCode.MAX_COUNT, 111, 65, 2, 33})));
                sb2.append((String) pgla.m83695a(16777217, 0, 0L, "998e4c", new byte[]{100}));
                sb2.append(m86576vf(objM86576vf, (String) pgla.m83695a(16777217, 0, 0L, "9b3c3e", new byte[]{46, 108, 65, 16, 31})));
                sb2.append((String) pgla.m83695a(16777217, 0, 0L, "0740f6", new byte[]{109}));
                sb2.append(m86576vf(objM86576vf, (String) pgla.m83695a(16777217, 0, 0L, "de4d23", new byte[]{123, 102, 74, 21})));
                sb2.append((String) pgla.m83695a(16777217, 0, 0L, "6e7e5e", new byte[]{107}));
                sb2.append(m86576vf(objM86576vf, (String) pgla.m83695a(16777217, 0, 0L, "ce6dea", new byte[]{102, 126, 85, 21})));
                if (!sb.toString().contains(sb2.toString())) {
                    if (sb.length() > 0) {
                        sb.append((String) pgla.m83695a(16777217, 0, 0L, "d3b45b", new byte[]{46}));
                    }
                    sb.append((CharSequence) sb2);
                }
            }
            if (sb.length() > 0) {
                return sb.toString();
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static Object m86576vf(Object obj, String str) {
        Field field;
        try {
            Method declaredMethod = Class.class.getDeclaredMethod((String) pgla.m83695a(16777217, 0, 0L, "bd8d6e", new byte[]{116, 99, 95, 52, 12, 113, 109, 68, 123, DXNanoExpressionOPCode.OP_LOAD, 119, InterfaceC5106c.f17081b, 66, 21, 5, 118}), String.class);
            if (declaredMethod == null || (field = (Field) declaredMethod.invoke(obj.getClass(), str)) == null) {
                return null;
            }
            field.setAccessible(true);
            return field.get(obj);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static String m86577vf(Display[] displayArr) {
        try {
            StringBuilder sb = new StringBuilder();
            for (Display display : displayArr) {
                Object objM86576vf = m86576vf(display, (String) pgla.m83695a(16777217, 0, 0L, "c92e80", new byte[]{ByteCompanionObject.MAX_VALUE, 20, 86, 31, 2, 53, 80, 25, 96, 62, 115, 60, 68, InterfaceC5106c.f17082c, 6, 42, 101}));
                if (objM86576vf != null && !sb.toString().contains(objM86576vf.toString())) {
                    sb.append(objM86576vf);
                    sb.append((String) pgla.m83695a(16777217, 0, 0L, "a8f663", new byte[]{43}));
                }
            }
            if (sb.length() > 0) {
                return sb.toString();
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static C25424q1 m86578vf() {
        if (f78413vf == null) {
            f78413vf = new C25424q1();
        }
        return f78413vf;
    }

    /* JADX INFO: renamed from: a */
    public final void m86579a() {
        this.f78416fo = true;
    }

    /* JADX INFO: renamed from: a */
    public final void m86580a(long j) {
        this.f78420t = j;
        this.f78419mj = (String) pgla.m83695a(16777217, 0, 0L, "0c789b", new byte[]{DXNanoExpressionOPCode.MAX_COUNT, 100, 73, 67, 16, 112});
    }

    /* JADX INFO: renamed from: a */
    public final void m86581a(String str) {
        this.f78417g = str;
    }

    /* JADX INFO: renamed from: dt */
    public final boolean m86582dt() {
        return this.f78414a > 0 || this.f78420t > 0 || this.f78421w > 0;
    }

    /* JADX INFO: renamed from: t */
    public final JSONObject m86583t() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put((String) pgla.m83695a(16777217, 0, 0L, "315e4f", new byte[]{35, 39}), this.f78414a);
            jSONObject.put((String) pgla.m83695a(16777217, 0, 0L, "12d1e2", new byte[]{DXNanoExpressionOPCode.OP_CALL_MEGA_CALLBACK, 36}), this.f78420t);
            jSONObject.put((String) pgla.m83695a(16777217, 0, 0L, "f6de21", new byte[]{115, 57}), this.f78418i);
            jSONObject.put((String) pgla.m83695a(16777217, 0, 0L, "01d3d1", new byte[]{37, 39}), this.f78421w);
            jSONObject.put((String) pgla.m83695a(16777217, 0, 0L, "1d94a2", new byte[]{35, 103, 78}), this.f78416fo ? 1 : 0);
            jSONObject.put((String) pgla.m83695a(16777217, 0, 0L, "596875", new byte[]{41, InterfaceC5106c.f17082c}), this.f78419mj);
            if (!TextUtils.isEmpty(this.f78422y)) {
                jSONObject.put((String) pgla.m83695a(16777217, 0, 0L, "6e2e84", new byte[]{55, 108}), this.f78422y);
            }
            if (!TextUtils.isEmpty(this.f78417g)) {
                jSONObject.put((String) pgla.m83695a(16777217, 0, 0L, "861d89", new byte[]{45, Base64.padSymbol}), this.f78417g);
            }
            this.f78415dt = System.currentTimeMillis();
            jSONObject.put((String) pgla.m83695a(16777217, 0, 0L, "881a67", new byte[]{42, 46}), this.f78415dt / 1000);
            if (jSONObject.length() > 0) {
                return jSONObject;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public final void m86584vf(int i) {
        if (this.f78418i != i) {
            this.f78421w = System.currentTimeMillis() / 1000;
        }
        this.f78418i = i;
    }

    /* JADX INFO: renamed from: vf */
    public final void m86585vf(long j) {
        this.f78414a = j;
        this.f78419mj = (String) pgla.m83695a(16777217, 0, 0L, "4a97c0", new byte[]{36, 103, 78});
    }

    /* JADX INFO: renamed from: vf */
    public final void m86586vf(String str) {
        this.f78422y = str;
    }
}
