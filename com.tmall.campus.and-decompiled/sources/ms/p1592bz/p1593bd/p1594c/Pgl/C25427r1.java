package ms.p1592bz.p1593bd.p1594c.Pgl;

import android.app.Application;
import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import android.view.Display;
import com.anythink.core.common.p186s.p187a.InterfaceC5106c;
import com.byazt.p403ha.C8099t;
import com.taobao.android.dxcommon.expression.DXNanoExpressionOPCode;

/* JADX INFO: renamed from: ms.bz.bd.c.Pgl.r1 */
/* JADX INFO: loaded from: classes8.dex */
public final class C25427r1 {

    /* JADX INFO: renamed from: vf */
    private static C25427r1 f78423vf;

    /* JADX INFO: renamed from: a */
    private final HandlerThread f78424a;

    /* JADX INFO: renamed from: dt */
    private boolean f78425dt = false;

    /* JADX INFO: renamed from: i */
    private DisplayManager f78426i;

    /* JADX INFO: renamed from: t */
    private Context f78427t;

    /* JADX INFO: renamed from: w */
    private pbll f78428w;

    /* JADX INFO: renamed from: ms.bz.bd.c.Pgl.r1$pgla */
    public class pgla implements Runnable {
        public pgla() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                if (C25427r1.this.f78427t != null) {
                    C25427r1.this.f78424a.start();
                    Handler handler = new Handler(C25427r1.this.f78424a.getLooper());
                    C25427r1 c25427r1 = C25427r1.this;
                    c25427r1.f78426i = (DisplayManager) c25427r1.f78427t.getApplicationContext().getSystemService((String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "3572f3", new byte[]{38, 62, 87, 86, 85, 37, 41}));
                    if (C25427r1.this.f78426i != null) {
                        Display[] displays = C25427r1.this.f78426i.getDisplays();
                        int length = displays.length;
                        if (length > 1) {
                            C25424q1 c25424q1M86578vf = C25424q1.m86578vf();
                            c25424q1M86578vf.getClass();
                            String strM86577vf = C25424q1.m86577vf(displays);
                            String strM86575a = C25424q1.m86575a(displays);
                            c25424q1M86578vf.m86584vf(length);
                            c25424q1M86578vf.m86579a();
                            if (!TextUtils.isEmpty(strM86577vf)) {
                                c25424q1M86578vf.m86586vf(strM86577vf);
                            }
                            if (!TextUtils.isEmpty(strM86575a)) {
                                c25424q1M86578vf.m86581a(strM86575a);
                            }
                        }
                        C25427r1 c25427r12 = C25427r1.this;
                        c25427r12.f78428w = new pbll(c25427r12.f78426i);
                        C25427r1.this.f78426i.registerDisplayListener(C25427r1.this.f78428w, handler);
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    private C25427r1(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f78427t = applicationContext;
        if (!(applicationContext instanceof Application)) {
            Context contextM86587a = m86587a();
            this.f78427t = contextM86587a == null ? this.f78427t : contextM86587a;
        }
        this.f78424a = new HandlerThread((String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "d432c3", new byte[]{88, 5, 115, 116}));
    }

    /* JADX INFO: renamed from: a */
    private static Application m86587a() {
        try {
            return (Application) Class.forName((String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "866d0b", new byte[]{40, 58, 65, 2, 0, 124, InterfaceC5106c.f17082c, 89, 102, 36, 57, 122, 100, 19, 27, 124, 45, 30, 115, 45, 29, 60, 87, 21, 14, 113})).getMethod((String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "38287b", new byte[]{33, 47, 83, 94, 13, 123, 36, 56, 115, 120, 46, DXNanoExpressionOPCode.MAX_COUNT, 66, 77, 28, 124, InterfaceC5106c.f17082c, 23}), new Class[0]).invoke(null, null);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static C25427r1 m86592vf(Context context) {
        C25427r1 c25427r1;
        synchronized (C25427r1.class) {
            try {
                if (f78423vf == null) {
                    f78423vf = new C25427r1(context);
                }
                c25427r1 = f78423vf;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c25427r1;
    }

    public final void finalize() throws Throwable {
        pbll pbllVar;
        synchronized (this) {
            try {
                DisplayManager displayManager = this.f78426i;
                if (displayManager != null && (pbllVar = this.f78428w) != null) {
                    displayManager.unregisterDisplayListener(pbllVar);
                }
            } catch (Throwable unused) {
            }
            HandlerThread handlerThread = this.f78424a;
            if (handlerThread != null) {
                try {
                    handlerThread.quitSafely();
                } catch (Throwable unused2) {
                }
            }
        }
        super.finalize();
    }

    /* JADX INFO: renamed from: vf */
    public final synchronized void m86595vf() {
        if (this.f78425dt) {
            return;
        }
        this.f78425dt = true;
        new C8099t(new pgla(), "z/bd/c/Pgl/r1").start();
    }
}
