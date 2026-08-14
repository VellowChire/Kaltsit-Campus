package com.p1274qq.p1275e.ads;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import com.p1274qq.p1275e.comm.C17397a;
import com.p1274qq.p1275e.comm.constants.ErrorCode;
import com.p1274qq.p1275e.comm.managers.C17398a;
import com.p1274qq.p1275e.comm.managers.setting.GlobalSetting;
import com.p1274qq.p1275e.comm.p1276pi.POFactory;
import com.p1274qq.p1275e.comm.util.GDTLogger;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractAD<T> {

    /* JADX INFO: renamed from: g */
    private static final AtomicBoolean f64598g = new AtomicBoolean(true);

    /* JADX INFO: renamed from: a */
    protected T f64599a;

    /* JADX INFO: renamed from: e */
    private volatile boolean f64603e;

    /* JADX INFO: renamed from: c */
    private volatile boolean f64601c = false;

    /* JADX INFO: renamed from: d */
    private volatile boolean f64602d = false;

    /* JADX INFO: renamed from: f */
    private volatile long f64604f = -1;

    /* JADX INFO: renamed from: b */
    private final Handler f64600b = new Handler(Looper.getMainLooper());

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m76114c() {
        if (this.f64604f > 0) {
            try {
                GlobalSetting.getSettings().putOpt("gdtwict", Long.valueOf(SystemClock.elapsedRealtime() - this.f64604f));
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract T mo76115a(Context context, POFactory pOFactory, String str, String str2, String str3);

    /* JADX INFO: renamed from: a */
    public abstract void mo76119a(T t);

    /* JADX INFO: renamed from: b */
    public abstract void mo76122b(int i);

    /* JADX INFO: renamed from: b */
    private void m76113b(Context context, String str, String str2) {
        this.f64603e = true;
        if (C17398a.m76213b().m76219d()) {
            m76109a(context, C17398a.m76213b().m76214a(), str, str2);
        } else {
            m76116a(2003);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m76117a(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            m76113b(context, str, "");
        } else {
            GDTLogger.m76282e("初始化错误：参数错误context或posId为空");
            m76116a(2001);
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m76123b() {
        if (!this.f64601c && f64598g.compareAndSet(true, false)) {
            this.f64604f = SystemClock.elapsedRealtime();
        }
        return this.f64601c;
    }

    /* JADX INFO: renamed from: a */
    public final void m76118a(Context context, String str, String str2) {
        if (context != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            m76113b(context, str, str2);
        } else {
            GDTLogger.m76282e("初始化错误：参数错误，context、posId、token 不可为空");
            m76116a(2001);
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m76109a(final Context context, final String str, final String str2, final String str3) {
        if (C17397a.m76205a(context)) {
            this.f64602d = true;
            C17398a.f64798g.execute(new Runnable() { // from class: com.qq.e.ads.AbstractAD.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        final POFactory pOFactory = C17398a.m76213b().m76218c().getPOFactory();
                        AbstractAD.this.f64600b.post(new Runnable() { // from class: com.qq.e.ads.AbstractAD.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                try {
                                    POFactory pOFactory2 = pOFactory;
                                    if (pOFactory2 != null) {
                                        RunnableC173841 runnableC173841 = RunnableC173841.this;
                                        AbstractAD abstractAD = AbstractAD.this;
                                        abstractAD.f64599a = (T) abstractAD.mo76115a(context, pOFactory2, str, str2, str3);
                                        AbstractAD.this.f64601c = true;
                                        AbstractAD abstractAD2 = AbstractAD.this;
                                        if (abstractAD2.f64599a == null) {
                                            abstractAD2.m76116a(ErrorCode.POFACTORY_GET_INTERFACE_ERROR);
                                        } else {
                                            abstractAD2.m76114c();
                                            AbstractAD abstractAD3 = AbstractAD.this;
                                            abstractAD3.mo76119a(abstractAD3.f64599a);
                                        }
                                    } else {
                                        AbstractAD.this.f64601c = true;
                                        AbstractAD.this.m76116a(ErrorCode.PLUGIN_INIT_ERROR);
                                    }
                                } catch (Throwable th) {
                                    GDTLogger.m76283e("初始化错误：初始化广告实例时发生异常", th);
                                    AbstractAD.this.f64601c = true;
                                    AbstractAD.this.m76116a(2001);
                                }
                            }
                        });
                    } catch (Throwable th) {
                        GDTLogger.m76283e("初始化错误：初始化插件时发生异常", th);
                        AbstractAD.this.f64601c = true;
                        AbstractAD.this.m76116a(ErrorCode.PLUGIN_INIT_ERROR);
                    }
                }
            });
        } else {
            GDTLogger.m76282e("Manifest文件中Activity/Service/Permission的声明有问题或者Permission权限未授予");
            m76116a(4002);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m76116a(final int i) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            mo76122b(i);
        } else {
            this.f64600b.post(new Runnable() { // from class: com.qq.e.ads.AbstractAD.2
                @Override // java.lang.Runnable
                public void run() {
                    AbstractAD.this.mo76122b(i);
                }
            });
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m76121a() {
        return this.f64603e && this.f64602d;
    }

    /* JADX INFO: renamed from: a */
    public final void m76120a(String str) {
        GDTLogger.m76282e(getClass().getSimpleName() + ":调用方法 " + str + "异常，广告实例还未初始化");
    }
}
