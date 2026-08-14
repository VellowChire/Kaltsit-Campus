package com.amap.api.col.p0933l;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.amap.api.col.p0933l.C4108s;
import com.autonavi.base.amap.api.mapcore.IAMapDelegate;
import com.autonavi.base.amap.mapcore.MapConfig;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.amap.api.col.3l.r */
/* JADX INFO: compiled from: AuthProTask.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4107r extends Thread {

    /* JADX INFO: renamed from: c */
    public static int f7915c = 0;

    /* JADX INFO: renamed from: d */
    public static int f7916d = 3;

    /* JADX INFO: renamed from: e */
    public static long f7917e = 30000;

    /* JADX INFO: renamed from: g */
    public static boolean f7918g = false;

    /* JADX INFO: renamed from: a */
    public WeakReference<Context> f7919a;

    /* JADX INFO: renamed from: b */
    public IAMapDelegate f7920b;

    /* JADX INFO: renamed from: f */
    public a f7921f = null;

    /* JADX INFO: renamed from: h */
    public Handler f7922h = new Handler(Looper.getMainLooper()) { // from class: com.amap.api.col.3l.r.1
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            super.handleMessage(message);
            if (C4107r.f7918g) {
                return;
            }
            if (C4107r.this.f7921f == null) {
                C4107r c4107r = C4107r.this;
                c4107r.f7921f = new a(c4107r.f7920b, C4107r.this.f7919a == null ? null : (Context) C4107r.this.f7919a.get());
            }
            C3906dv.m3917a().m3920a(C4107r.this.f7921f);
        }
    };

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ int m5568b() {
        int i = f7915c;
        f7915c = i + 1;
        return i;
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ boolean m5573e() {
        f7918g = true;
        return true;
    }

    public C4107r(Context context, IAMapDelegate iAMapDelegate) {
        this.f7919a = null;
        if (context != null) {
            this.f7919a = new WeakReference<>(context);
        }
        this.f7920b = iAMapDelegate;
        m5574f();
    }

    /* JADX INFO: renamed from: f */
    public static void m5574f() {
        f7915c = 0;
        f7918g = false;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        try {
            m5575g();
        } catch (Throwable th) {
            C3987gv.m4789b(th, "AMapDelegateImpGLSurfaceView", "mVerfy");
            th.printStackTrace();
            C3910dz.m3995b(C3909dy.f6332e, "auth pro exception " + th.getMessage());
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m5575g() {
        if (f7918g) {
            return;
        }
        int i = 0;
        while (i <= f7916d) {
            i++;
            this.f7922h.sendEmptyMessageDelayed(0, ((long) i) * f7917e);
        }
    }

    @Override // java.lang.Thread
    public final void interrupt() {
        this.f7920b = null;
        this.f7919a = null;
        Handler handler = this.f7922h;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        this.f7922h = null;
        this.f7921f = null;
        m5574f();
        super.interrupt();
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.r$a */
    /* JADX INFO: compiled from: AuthProTask.java */
    public static class a extends AbstractRunnableC4048jb {

        /* JADX INFO: renamed from: a */
        public WeakReference<IAMapDelegate> f7924a;

        /* JADX INFO: renamed from: b */
        public WeakReference<Context> f7925b;

        /* JADX INFO: renamed from: c */
        public C4108s f7926c;

        public a(IAMapDelegate iAMapDelegate, Context context) {
            this.f7924a = null;
            this.f7925b = null;
            this.f7924a = new WeakReference<>(iAMapDelegate);
            if (context != null) {
                this.f7925b = new WeakReference<>(context);
            }
        }

        @Override // com.amap.api.col.p0933l.AbstractRunnableC4048jb
        public final void runTask() {
            C4108s.a aVarM4227d;
            WeakReference<Context> weakReference;
            try {
                if (C4107r.f7918g) {
                    return;
                }
                if (this.f7926c == null && (weakReference = this.f7925b) != null && weakReference.get() != null) {
                    this.f7926c = new C4108s(this.f7925b.get(), "");
                }
                C4107r.m5568b();
                if (C4107r.f7915c > C4107r.f7916d) {
                    C4107r.m5573e();
                    m5577a();
                    return;
                }
                C4108s c4108s = this.f7926c;
                if (c4108s == null || (aVarM4227d = c4108s.m4227d()) == null) {
                    return;
                }
                if (!aVarM4227d.f7934d) {
                    m5577a();
                }
                C4107r.m5573e();
            } catch (Throwable th) {
                C3987gv.m4789b(th, "authForPro", "loadConfigData_uploadException");
                C3910dz.m3995b(C3909dy.f6332e, "auth exception get data " + th.getMessage());
            }
        }

        /* JADX INFO: renamed from: a */
        private void m5577a() {
            final IAMapDelegate iAMapDelegate;
            WeakReference<IAMapDelegate> weakReference = this.f7924a;
            if (weakReference == null || weakReference.get() == null || (iAMapDelegate = this.f7924a.get()) == null || iAMapDelegate.getMapConfig() == null) {
                return;
            }
            iAMapDelegate.queueEvent(new Runnable() { // from class: com.amap.api.col.3l.r.a.1
                @Override // java.lang.Runnable
                public final void run() {
                    IAMapDelegate iAMapDelegate2 = iAMapDelegate;
                    if (iAMapDelegate2 == null || iAMapDelegate2.getMapConfig() == null) {
                        return;
                    }
                    MapConfig mapConfig = iAMapDelegate.getMapConfig();
                    mapConfig.setProFunctionAuthEnable(false);
                    if (mapConfig.isUseProFunction()) {
                        iAMapDelegate.setMapCustomEnable(mapConfig.isCustomStyleEnable(), true);
                        iAMapDelegate.reloadMapCustomStyle();
                        C3889dd.m3827a(a.this.f7925b == null ? null : (Context) a.this.f7925b.get(), "鉴权失败，当前key没有自定义纹理的使用权限，自定义纹理相关内容，将不会呈现！");
                    }
                }
            });
        }
    }
}
