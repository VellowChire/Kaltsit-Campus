package com.byazt.p315cx;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.byazt.p420hs.C8155a;
import com.byazt.p483kk.C8651a;
import com.byazt.p505ln.C8826qa;
import com.byazt.p512lz.C8876vf;
import com.byazt.p622rc.C9709a;
import com.byazt.p622rc.C9711fo;
import com.byazt.p672td.C10105a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p680tm.C10127a;
import com.byazt.p709ux.AbstractC10288t;
import com.byazt.p791yk.C10923w;
import com.byazt.p795yr.C10954vf;
import com.bykv.p828vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;
import com.bytedance.msdk.api.activity.TTTransparentActivity;
import com.bytedance.pangle.annotations.ForbidWrapParam;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.lang.ref.SoftReference;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.byazt.cx.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 217, 71})
public abstract class AbstractC7448dt extends AbstractC7449fo {

    /* JADX INFO: renamed from: a */
    public volatile boolean f31361a;

    /* JADX INFO: renamed from: c */
    public SoftReference<Activity> f31362c;

    /* JADX INFO: renamed from: cp */
    public int f31363cp;

    /* JADX INFO: renamed from: e */
    public int f31364e;

    /* JADX INFO: renamed from: mg */
    public final Application.ActivityLifecycleCallbacks f31365mg;

    /* JADX INFO: renamed from: ot */
    public Handler f31366ot;

    /* JADX INFO: renamed from: p */
    public int f31367p;

    /* JADX INFO: renamed from: pw */
    public int f31368pw;

    /* JADX INFO: renamed from: qa */
    public boolean f31369qa;

    /* JADX INFO: renamed from: td */
    public Object f31370td;

    /* JADX INFO: renamed from: tn */
    public SoftReference<Activity> f31371tn;

    /* JADX INFO: renamed from: vf */
    public boolean f31372vf;

    /* JADX INFO: renamed from: ww */
    public AbstractC10288t f31373ww;

    /* JADX INFO: renamed from: yz */
    public String f31374yz;

    /* JADX INFO: renamed from: vf */
    public void mo31443vf(Activity activity, Object obj, String str) {
    }

    public AbstractC7448dt(Context context) {
        super(context);
        this.f31372vf = false;
        this.f31369qa = true;
        this.f31361a = false;
        this.f31371tn = new SoftReference<>(null);
        this.f31362c = new SoftReference<>(null);
        this.f31363cp = 0;
        this.f31367p = 2;
        this.f31364e = 0;
        this.f31368pw = 15000;
        this.f31365mg = new Application.ActivityLifecycleCallbacks() { // from class: com.byazt.cx.dt.1
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityDestroyed(@NonNull @ForbidWrapParam Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPaused(@NonNull @ForbidWrapParam Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityResumed(@NonNull @ForbidWrapParam Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivitySaveInstanceState(@NonNull @ForbidWrapParam Activity activity, @NonNull Bundle bundle) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStarted(@NonNull @ForbidWrapParam Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStopped(@NonNull @ForbidWrapParam Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityCreated(@NonNull @ForbidWrapParam Activity activity, @Nullable Bundle bundle) {
                C8651a.m40000a(MediationConstant.TAG, "--==--- onActivityCreated: activity: ".concat(String.valueOf(activity)));
                Activity activity2 = (Activity) AbstractC7448dt.this.f31362c.get();
                if (activity2 == null) {
                    C8651a.m40000a(MediationConstant.TAG, "--==--- onActivityCreated: start transparent activity");
                    if (activity instanceof TTTransparentActivity) {
                        AbstractC7448dt.this.f31362c = new SoftReference(activity);
                        C8651a.m40000a(MediationConstant.TAG, "--==--- onActivityCreated: start transparent activity, callSuperShowAd");
                        AbstractC7448dt abstractC7448dt = AbstractC7448dt.this;
                        abstractC7448dt.m31420a(abstractC7448dt.f31373ww, activity, AbstractC7448dt.this.f31370td, AbstractC7448dt.this.f31374yz);
                        C8651a.m40000a(MediationConstant.TAG, "--==--- onActivityCreated: end");
                        return;
                    }
                    return;
                }
                C8651a.m40000a(MediationConstant.TAG, "--==--- onActivityCreated again, showingActivity: ".concat(String.valueOf(activity2)));
                String name = activity.getClass().getName();
                if ((activity2 instanceof TTTransparentActivity) && C8876vf.m41275a(name)) {
                    C8651a.m40000a(MediationConstant.TAG, "--==--- onActivityCreated again, is adn ad activity: ".concat(String.valueOf(activity)));
                    activity2.finish();
                    AbstractC7448dt.this.f31362c = new SoftReference(activity);
                } else {
                    C8651a.m40000a(MediationConstant.TAG, "--==--- onActivityCreated again, is not adn ad activity");
                }
                C8651a.m40000a(MediationConstant.TAG, "--==--- onActivityCreated: end 2");
            }
        };
    }

    /* JADX INFO: renamed from: a */
    public void m31438a(C10105a c10105a) {
        m31407vf(c10105a);
        C9709a c9709a = this.f31352mj;
        if (c9709a != null) {
            this.f31364e = c9709a.m46631qa();
            if (m31422dt()) {
                this.f31367p = this.f31352mj.m46584cz();
                C9709a c9709a2 = this.f31352mj;
                int iM46665z = c9709a2.m46665z(c9709a2.m46577ab());
                this.f31368pw = iM46665z;
                if (iM46665z <= 0) {
                    this.f31368pw = 15000;
                }
                this.f31366ot = new Handler(Looper.getMainLooper());
                return;
            }
            C8651a.m40000a(MediationConstant.TAG, "--==--- inter full refresh is not enabled");
        }
    }

    /* JADX INFO: renamed from: dt */
    private boolean m31422dt() {
        return this.f31364e != 0;
    }

    /* JADX INFO: renamed from: i */
    private void m31424i() {
        if (this.f31361a) {
            return;
        }
        Application applicationM36859vf = C8155a.vf.m36859vf();
        if (applicationM36859vf == null) {
            C8651a.m40000a(MediationConstant.TAG, "--==--- app is null, 插全屏轮播直接return");
            return;
        }
        applicationM36859vf.unregisterActivityLifecycleCallbacks(this.f31365mg);
        applicationM36859vf.registerActivityLifecycleCallbacks(this.f31365mg);
        this.f31361a = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m31420a(AbstractC10288t abstractC10288t, Activity activity, Object obj, String str) {
        super.mo31444vf(abstractC10288t, activity, obj, str);
    }

    @Override // com.byazt.p315cx.AbstractC7449fo
    /* JADX INFO: renamed from: vf */
    public void mo31444vf(AbstractC10288t abstractC10288t, Activity activity, Object obj, String str) {
        if (m31422dt()) {
            m31424i();
            this.f31371tn = new SoftReference<>(activity);
            this.f31373ww = abstractC10288t;
            this.f31344dt = abstractC10288t;
            this.f31370td = obj;
            this.f31374yz = str;
            Intent intent = new Intent(C8155a.getContext(), (Class<?>) TTTransparentActivity.class);
            intent.addFlags(268435456);
            C8155a.getContext().startActivity(intent);
            return;
        }
        super.mo31444vf(abstractC10288t, activity, obj, str);
    }

    @Override // com.byazt.p315cx.AbstractC7449fo
    /* JADX INFO: renamed from: ot */
    public boolean mo31441ot() {
        return this.f31372vf;
    }

    /* JADX INFO: renamed from: vf */
    private void m31429vf(final Handler handler, final Activity activity) {
        int i = this.f31368pw + AVMDLDataLoader.AVMDLErrorIsInvalidContentLenth;
        if (i <= 0) {
            return;
        }
        handler.postDelayed(new Runnable() { // from class: com.byazt.cx.dt.2
            @Override // java.lang.Runnable
            public void run() {
                if (!AbstractC7448dt.this.m31431vf(activity)) {
                    AbstractC7448dt.this.m31436w();
                    return;
                }
                Toast toastMakeText = Toast.makeText(C8155a.getContext(), "2秒后播放下一个广告", 0);
                toastMakeText.show();
                Handler handler2 = handler;
                handler2.postDelayed(new vf(toastMakeText, 1, handler2), 1000L);
            }
        }, i);
    }

    /* JADX INFO: renamed from: com.byazt.cx.dt$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 217, 111})
    public static class vf implements Runnable {

        /* JADX INFO: renamed from: a */
        public final int f31383a;

        /* JADX INFO: renamed from: t */
        public final Handler f31384t;

        /* JADX INFO: renamed from: vf */
        public Toast f31385vf;

        private vf(Toast toast, int i, Handler handler) {
            this.f31385vf = toast;
            this.f31383a = i;
            this.f31384t = handler;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f31383a > 0) {
                this.f31385vf.cancel();
                Toast toastMakeText = Toast.makeText(C8155a.getContext(), this.f31383a + "秒后播放下一个广告", 0);
                this.f31385vf = toastMakeText;
                toastMakeText.show();
                Handler handler = this.f31384t;
                handler.postDelayed(new vf(this.f31385vf, this.f31383a - 1, handler), 1000L);
                return;
            }
            this.f31385vf.cancel();
        }
    }

    /* JADX INFO: renamed from: cp */
    public final void m31439cp() {
        if (m31422dt()) {
            this.f31369qa = true;
            this.f31363cp++;
            final Activity activity = this.f31371tn.get();
            final Activity activity2 = this.f31362c.get();
            final AbstractC10288t abstractC10288t = this.f31373ww;
            if (!m31432vf(activity2, activity, abstractC10288t)) {
                m31436w();
                return;
            }
            Handler handler = this.f31366ot;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
                m31429vf(this.f31366ot, activity2);
                this.f31366ot.postDelayed(new Runnable() { // from class: com.byazt.cx.dt.3
                    @Override // java.lang.Runnable
                    public void run() {
                        if (!AbstractC7448dt.this.m31431vf(activity2)) {
                            AbstractC7448dt.this.m31436w();
                            return;
                        }
                        C8651a.m40000a(MediationConstant.TAG, "--==--- 插全屏轮播 开始，先showingActivity finish");
                        AbstractC7448dt.this.f31369qa = false;
                        activity2.finish();
                        abstractC10288t.onDestroy();
                        AbstractC7448dt.this.f31362c = new SoftReference(null);
                        C8651a.m40000a(MediationConstant.TAG, "--==--- 插全屏轮播开始 showingActivity finish end");
                        AbstractC7448dt.this.f31372vf = true;
                        AbstractC7448dt abstractC7448dt = AbstractC7448dt.this;
                        abstractC7448dt.mo31443vf(activity, abstractC7448dt.f31370td, AbstractC7448dt.this.f31374yz);
                    }
                }, this.f31368pw);
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m31442p() {
        if (m31422dt()) {
            if (this.f31369qa) {
                C8651a.m40000a(MediationConstant.TAG, "--==--- 用户关闭了广告，停止轮播");
                Activity activity = this.f31362c.get();
                if (activity instanceof TTTransparentActivity) {
                    C8651a.m40000a(MediationConstant.TAG, "--==--- 用户关闭了广告，finish showingActivity");
                    activity.finish();
                    this.f31362c = new SoftReference<>(null);
                }
                m31436w();
                return;
            }
            C8651a.m40000a(MediationConstant.TAG, "--==--- 调用finish触发了close回调");
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m31440e() {
        if (m31422dt()) {
            C8651a.m40000a(MediationConstant.TAG, "--==--- 用户点击了广告，停止轮播");
            m31436w();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public void m31436w() {
        Handler handler = this.f31366ot;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        Application applicationM36859vf = C8155a.vf.m36859vf();
        if (applicationM36859vf != null) {
            applicationM36859vf.unregisterActivityLifecycleCallbacks(this.f31365mg);
        }
    }

    /* JADX INFO: renamed from: vf */
    private boolean m31435vf(C9711fo c9711fo) {
        return c9711fo.m46685f() && c9711fo.m46721vf() != 1;
    }

    /* JADX INFO: renamed from: dt */
    private boolean m31423dt(AbstractC10288t abstractC10288t) {
        return abstractC10288t.isCustomAd() && abstractC10288t.getIsRefresh() != 1;
    }

    /* JADX INFO: renamed from: vf */
    private boolean m31432vf(Activity activity, Activity activity2, AbstractC10288t abstractC10288t) {
        if (this.f31363cp >= this.f31367p) {
            C8651a.m40000a(MediationConstant.TAG, "--==--- 插全屏轮播，轮播次数已达上限: " + this.f31367p);
            return false;
        }
        if (activity2 == null) {
            C8651a.m40000a(MediationConstant.TAG, "--==--- 插全屏轮播 停止轮播 developerActivity为null");
            return false;
        }
        if (abstractC10288t == null) {
            C8651a.m40000a(MediationConstant.TAG, "--==--- 插全屏轮播，ttBaseAd为null，不轮播");
            return false;
        }
        if (m31423dt(abstractC10288t)) {
            C8651a.m40000a(MediationConstant.TAG, "--==--- 插全屏轮播，展示的是自定义adn，则不轮播");
            return false;
        }
        if (!C8876vf.m41280vf(abstractC10288t.getAdNetWorkName(), abstractC10288t.getAdType(), abstractC10288t.getSubAdType())) {
            if (activity != null) {
                return true;
            }
            C8651a.m40000a(MediationConstant.TAG, "--==--- 插全屏轮播，showingActivity是null，停止轮播");
            C10923w.m53306vf(this.f31355w, 81010);
            return false;
        }
        C8651a.m40000a(MediationConstant.TAG, "--==--- 插全屏轮播，当前展示的广告不支持轮播: " + abstractC10288t.getAdNetWorkName() + ", adtype: " + abstractC10288t.getAdType() + ", subType: " + abstractC10288t.getSubAdType());
        C10923w.m53306vf(this.f31355w, 81011);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public boolean m31431vf(Activity activity) {
        if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
            C8651a.m40000a(MediationConstant.TAG, "--==--- 插全屏轮播，showingActivity正在finish或已经destroy，停止轮播");
            return false;
        }
        int iM31437yz = m31437yz();
        if (iM31437yz == 2) {
            C8651a.m40000a(MediationConstant.TAG, "--==--- 插全屏轮播，无任何广告可用，停止轮播");
            C10923w.m53306vf(this.f31355w, 81008);
            return false;
        }
        if (iM31437yz == 1) {
            C8651a.m40000a(MediationConstant.TAG, "--==--- 插全屏轮播，仅有自定义adn广告可用，停止轮播");
            C10923w.m53306vf(this.f31355w, 81009);
            return false;
        }
        int iM31380a = AbstractC7447a.m31380a(this.f31348i);
        if (iM31380a == 0) {
            return true;
        }
        C8651a.m40000a(MediationConstant.TAG, "--==--- 插全屏轮播，命中了展示频控，停止轮播");
        C10923w.m53306vf(this.f31355w, iM31380a);
        return false;
    }

    /* JADX INFO: renamed from: yz */
    private int m31437yz() {
        CopyOnWriteArrayList<AbstractC10288t> copyOnWriteArrayListM49412z;
        CopyOnWriteArrayList<AbstractC10288t> copyOnWriteArrayListM49366h;
        CopyOnWriteArrayList<AbstractC10288t> copyOnWriteArrayListM49371l;
        boolean z;
        C10127a c10127a = this.f31353t;
        List<C9711fo> listM31389a = null;
        if (c10127a != null) {
            copyOnWriteArrayListM49412z = c10127a.m49412z();
            copyOnWriteArrayListM49366h = this.f31353t.m49366h();
            copyOnWriteArrayListM49371l = this.f31353t.m49371l();
        } else {
            copyOnWriteArrayListM49412z = null;
            copyOnWriteArrayListM49366h = null;
            copyOnWriteArrayListM49371l = null;
        }
        if (copyOnWriteArrayListM49412z == null || copyOnWriteArrayListM49412z.size() <= 0) {
            z = false;
        } else {
            z = false;
            for (AbstractC10288t abstractC10288t : copyOnWriteArrayListM49412z) {
                if (abstractC10288t != null && abstractC10288t.isReady(this.f31348i) && !abstractC10288t.isHasShown()) {
                    if (!m31423dt(abstractC10288t) && !C8876vf.m41280vf(abstractC10288t.getAdNetWorkName(), abstractC10288t.getAdType(), abstractC10288t.getSubAdType())) {
                        return 0;
                    }
                    z = true;
                }
            }
        }
        if (copyOnWriteArrayListM49371l != null && copyOnWriteArrayListM49371l.size() > 0) {
            for (AbstractC10288t abstractC10288t2 : copyOnWriteArrayListM49371l) {
                if (abstractC10288t2 != null && abstractC10288t2.isReady(this.f31348i) && !abstractC10288t2.isHasShown()) {
                    if (!m31423dt(abstractC10288t2) && !C8876vf.m41280vf(abstractC10288t2.getAdNetWorkName(), abstractC10288t2.getAdType(), abstractC10288t2.getSubAdType())) {
                        return 0;
                    }
                    z = true;
                }
            }
        }
        if (copyOnWriteArrayListM49366h != null && copyOnWriteArrayListM49366h.size() > 0) {
            for (AbstractC10288t abstractC10288t3 : copyOnWriteArrayListM49366h) {
                if (abstractC10288t3 != null && abstractC10288t3.isReady(this.f31348i) && !abstractC10288t3.isHasShown()) {
                    if (!m31423dt(abstractC10288t3) && !C8876vf.m41280vf(abstractC10288t3.getAdNetWorkName(), abstractC10288t3.getAdType(), abstractC10288t3.getSubAdType())) {
                        return 0;
                    }
                    z = true;
                }
            }
        }
        try {
            listM31389a = m31389a();
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
        if (listM31389a != null && listM31389a.size() > 0) {
            for (C9711fo c9711fo : listM31389a) {
                String strM46698jq = c9711fo.m46698jq();
                if (c9711fo.m46678c() && C10954vf.m53508vf().m53518dt(this.f31348i, strM46698jq, m31398jq()) && C10954vf.m53508vf().m53524vf(strM46698jq, this.f31355w, false) == 3) {
                    if (!m31435vf(c9711fo) && !C8876vf.m41280vf(c9711fo.m46702lg(), c9711fo.m46699ju(), c9711fo.m46729w())) {
                        return 0;
                    }
                    z = true;
                }
            }
        }
        return z ? 1 : 2;
    }
}
