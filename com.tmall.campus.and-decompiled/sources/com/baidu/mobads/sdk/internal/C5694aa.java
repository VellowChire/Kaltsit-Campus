package com.baidu.mobads.sdk.internal;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.baidu.mobads.sdk.api.IXAdContainerFactory;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.aa */
/* JADX INFO: loaded from: classes2.dex */
public class C5694aa {

    /* JADX INFO: renamed from: a */
    private static final String f21007a = "LoadRemoteDex";

    /* JADX INFO: renamed from: i */
    private static C5694aa f21008i;

    /* JADX INFO: renamed from: b */
    private IXAdContainerFactory f21009b;

    /* JADX INFO: renamed from: c */
    private C5737bp f21010c;

    /* JADX INFO: renamed from: f */
    private Runnable f21013f;

    /* JADX INFO: renamed from: g */
    private Context f21014g;

    /* JADX INFO: renamed from: k */
    private boolean f21017k;

    /* JADX INFO: renamed from: d */
    private int f21011d = 5000;

    /* JADX INFO: renamed from: e */
    private Handler f21012e = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: h */
    private C5743bv f21015h = C5743bv.m18291a();

    /* JADX INFO: renamed from: j */
    private AtomicBoolean f21016j = new AtomicBoolean(false);

    /* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.aa$a */
    public interface a {

        /* JADX INFO: renamed from: a */
        public static final int f21018a = 1;

        /* JADX INFO: renamed from: b */
        public static final int f21019b = 2;

        void onFailure();

        void onSuccess();
    }

    /* JADX INFO: renamed from: a */
    public static C5694aa m17892a() {
        if (f21008i == null) {
            synchronized (C5694aa.class) {
                try {
                    if (f21008i == null) {
                        f21008i = new C5694aa();
                    }
                } finally {
                }
            }
        }
        return f21008i;
    }

    private C5694aa() {
    }

    /* JADX INFO: renamed from: a */
    public void m17902a(Context context, a aVar) {
        if (context == null) {
            this.f21015h.m18308c(f21007a, "init Context is null,error");
            return;
        }
        this.f21014g = context.getApplicationContext();
        C5808s.m18602a().m18605a(aVar);
        if (this.f21009b != null) {
            m17901k();
        } else {
            if (this.f21016j.get()) {
                return;
            }
            m17896f();
        }
    }

    /* JADX INFO: renamed from: b */
    public Context m17903b() {
        return this.f21014g;
    }

    /* JADX INFO: renamed from: c */
    public IXAdContainerFactory m17904c() {
        if (this.f21014g == null) {
            return null;
        }
        if (this.f21009b == null && !this.f21016j.get()) {
            m17896f();
        }
        return this.f21009b;
    }

    /* JADX INFO: renamed from: f */
    private void m17896f() {
        this.f21016j.set(true);
        if (C5708ao.m18009a()) {
            m17898h();
        } else {
            m17897g();
        }
    }

    /* JADX INFO: renamed from: g */
    private void m17897g() {
        synchronized (C5694aa.class) {
            try {
                C5737bp c5737bp = new C5737bp(Class.forName(C5823z.f21856aQ, true, getClass().getClassLoader()), this.f21014g);
                this.f21010c = c5737bp;
                this.f21009b = c5737bp.m18254a();
                m17901k();
            } catch (Exception unused) {
                m17894a("反射调用remote失败");
            }
        }
    }

    /* JADX INFO: renamed from: h */
    private void m17898h() {
        this.f21013f = new RunnableC5695ab(this);
        m17900j();
        if (C5797h.f21635a == null) {
            synchronized (C5750cb.class) {
                try {
                    if (C5797h.f21635a == null) {
                        C5797h.f21635a = new C5750cb(this.f21014g);
                    }
                } finally {
                }
            }
        }
        if (this.f21009b != null) {
            m17901k();
            return;
        }
        if (C5797h.f21635a != null) {
            this.f21015h.m18294a(f21007a, "start load apk");
            try {
                C5797h.f21635a.m18373a(new C5696ac(this));
                return;
            } catch (Throwable th) {
                th.printStackTrace();
                return;
            }
        }
        this.f21015h.m18294a(f21007a, "BaiduXAdSDKContext.mApkLoader == null,not load apk");
    }

    /* JADX INFO: renamed from: i */
    private void m17899i() {
        Runnable runnable = this.f21013f;
        if (runnable != null) {
            this.f21012e.removeCallbacks(runnable);
        }
        this.f21013f = null;
    }

    /* JADX INFO: renamed from: j */
    private void m17900j() {
        Runnable runnable = this.f21013f;
        if (runnable != null) {
            this.f21012e.postDelayed(runnable, this.f21011d);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public void m17901k() {
        this.f21016j.set(false);
        C5735bn.m18234a(this.f21014g);
        m17899i();
        C5808s.m18602a().m18604a(1);
        C5770cp.m18404a(this.f21014g).m18417b();
        C5770cp.m18404a(this.f21014g).m18414a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m17894a(String str) {
        this.f21015h.m18294a(f21007a, "加载dex失败原因=" + str);
        this.f21016j.set(false);
        m17899i();
        C5808s.m18602a().m18604a(2);
    }

    /* JADX INFO: renamed from: d */
    public String m17905d() {
        if (this.f21009b != null) {
            return "_" + this.f21009b.getRemoteVersion();
        }
        return "";
    }

    /* JADX INFO: renamed from: e */
    public boolean m17906e() {
        return this.f21017k;
    }
}
