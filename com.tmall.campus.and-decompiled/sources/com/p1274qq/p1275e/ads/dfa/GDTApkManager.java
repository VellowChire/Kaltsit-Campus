package com.p1274qq.p1275e.ads.dfa;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.p1274qq.p1275e.comm.C17397a;
import com.p1274qq.p1275e.comm.managers.C17398a;
import com.p1274qq.p1275e.comm.p1276pi.DFA;
import com.p1274qq.p1275e.comm.p1276pi.POFactory;
import com.p1274qq.p1275e.comm.util.GDTLogger;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public class GDTApkManager {

    /* JADX INFO: renamed from: a */
    private DFA f64649a;

    /* JADX INFO: renamed from: b */
    private boolean f64650b = false;

    /* JADX INFO: renamed from: c */
    private boolean f64651c = false;

    /* JADX INFO: renamed from: d */
    private AtomicInteger f64652d = new AtomicInteger(0);

    /* JADX INFO: renamed from: e */
    private Context f64653e;

    public GDTApkManager(Context context, IGDTApkListener iGDTApkListener) {
        if (C17398a.m76213b().m76219d()) {
            m76141a(context, C17398a.m76213b().m76214a(), iGDTApkListener);
        }
    }

    public final void loadGDTApk() {
        if (this.f64650b) {
            if (!this.f64651c) {
                this.f64652d.incrementAndGet();
                return;
            }
            DFA dfa = this.f64649a;
            if (dfa != null) {
                dfa.loadGDTApk();
            } else {
                GDTLogger.m76282e("调用loadGDTApk失败，实例未被正常初始化");
            }
        }
    }

    public final void startInstall(GDTApk gDTApk) {
        DFA dfa = this.f64649a;
        if (dfa != null) {
            dfa.startInstall(this.f64653e, gDTApk);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m76141a(Context context, String str, final IGDTApkListener iGDTApkListener) {
        if (TextUtils.isEmpty(str) || context == null) {
            GDTLogger.m76282e("初始化错误：GDTApkManager 构造失败，Context和appID不能为空");
        } else {
            if (!C17397a.m76205a(context)) {
                GDTLogger.m76282e("初始化错误：必需的 Activity/Service/Permission 没有在AndroidManifest.xml中声明");
                return;
            }
            this.f64650b = true;
            this.f64653e = context;
            C17398a.f64798g.execute(new Runnable() { // from class: com.qq.e.ads.dfa.GDTApkManager.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        final POFactory pOFactory = C17398a.m76213b().m76218c().getPOFactory();
                        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.qq.e.ads.dfa.GDTApkManager.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                try {
                                    if (pOFactory != null) {
                                        GDTApkManager.this.f64649a = C17398a.m76213b().m76218c().getPOFactory().getGDTApkDelegate(iGDTApkListener);
                                        GDTApkManager.this.f64651c = true;
                                        while (GDTApkManager.this.f64652d.getAndDecrement() > 0) {
                                            GDTApkManager.this.loadGDTApk();
                                        }
                                    }
                                } finally {
                                    try {
                                    } finally {
                                    }
                                }
                            }
                        });
                    } catch (Throwable th) {
                        GDTLogger.m76283e("初始化错误：初始化时发生异常", th);
                    }
                }
            });
        }
    }
}
