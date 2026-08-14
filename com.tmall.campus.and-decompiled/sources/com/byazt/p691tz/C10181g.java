package com.byazt.p691tz;

import com.alipay.sdk.p048m.p087u.C3774b;
import com.byazt.jce.C8503i;
import com.byazt.jce.InterfaceC8501a;
import com.byazt.p372fo.C7860a;
import com.byazt.p372fo.C7861dt;
import com.byazt.p403ha.C8100vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;
import p007cj.mobile.utils.Common;

/* JADX INFO: renamed from: com.byazt.tz.g */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 263, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS})
public final class C10181g {

    /* JADX INFO: renamed from: c */
    public volatile ThreadPoolExecutor f46002c;

    /* JADX INFO: renamed from: fo */
    public volatile boolean f46006fo;

    /* JADX INFO: renamed from: jq */
    public C8503i f46011jq;

    /* JADX INFO: renamed from: ot */
    public volatile ScheduledExecutorService f46017ot;

    /* JADX INFO: renamed from: p */
    public int f46018p;

    /* JADX INFO: renamed from: td */
    public volatile boolean f46022td;

    /* JADX INFO: renamed from: tn */
    public volatile ThreadPoolExecutor f46023tn;

    /* JADX INFO: renamed from: ww */
    public boolean f46025ww;

    /* JADX INFO: renamed from: yz */
    public volatile boolean f46027yz;

    /* JADX INFO: renamed from: vf */
    public static final int f46001vf = Runtime.getRuntime().availableProcessors();

    /* JADX INFO: renamed from: a */
    public static final C10181g f45999a = new C10181g();

    /* JADX INFO: renamed from: dt */
    public static boolean f46000dt = true;

    /* JADX INFO: renamed from: t */
    public volatile boolean f46021t = true;

    /* JADX INFO: renamed from: mj */
    public long f46016mj = 5000;

    /* JADX INFO: renamed from: y */
    public long f46026y = 20000;

    /* JADX INFO: renamed from: g */
    public volatile boolean f46007g = true;

    /* JADX INFO: renamed from: z */
    public boolean f46028z = true;

    /* JADX INFO: renamed from: l */
    public long f46013l = 100;

    /* JADX INFO: renamed from: ju */
    public long f46012ju = 50;

    /* JADX INFO: renamed from: h */
    public long f46009h = 1000;

    /* JADX INFO: renamed from: lg */
    public long f46014lg = C3774b.f5560a;

    /* JADX INFO: renamed from: qa */
    public boolean f46020qa = false;

    /* JADX INFO: renamed from: cz */
    public volatile boolean f46004cz = true;

    /* JADX INFO: renamed from: cp */
    public boolean f46003cp = true;

    /* JADX INFO: renamed from: e */
    public boolean f46005e = true;

    /* JADX INFO: renamed from: pw */
    public InterfaceC8501a f46019pw = new InterfaceC8501a() { // from class: com.byazt.tz.g.1
        @Override // com.byazt.jce.InterfaceC8501a
        /* JADX INFO: renamed from: vf */
        public String mo38936vf(String str) {
            if (str != null) {
                return str.startsWith(Common.csjStr) ? str : "csj_".concat(str);
            }
            return "csj_uk";
        }
    };

    /* JADX INFO: renamed from: mg */
    public volatile boolean f46015mg = true;

    /* JADX INFO: renamed from: gn */
    public volatile boolean f46008gn = true;

    /* JADX INFO: renamed from: i */
    public int f46010i = Math.min(f46001vf, 4);

    /* JADX INFO: renamed from: w */
    public int f46024w = 50;

    private C10181g() {
    }

    /* JADX INFO: renamed from: vf */
    public void m49707vf(int i) {
        this.f46018p = i;
    }

    /* JADX INFO: renamed from: a */
    public boolean m49682a(int i) {
        return (this.f46018p & i) == i;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m49711vf() {
        return this.f46028z;
    }

    /* JADX INFO: renamed from: vf */
    public void m49710vf(boolean z) {
        this.f46028z = z;
    }

    /* JADX INFO: renamed from: a */
    public boolean m49681a() {
        return this.f46003cp;
    }

    /* JADX INFO: renamed from: a */
    public void m49680a(boolean z) {
        this.f46003cp = z;
    }

    /* JADX INFO: renamed from: t */
    public InterfaceC8501a m49702t() {
        return this.f46019pw;
    }

    /* JADX INFO: renamed from: dt */
    public long m49685dt() {
        return this.f46013l;
    }

    /* JADX INFO: renamed from: i */
    public boolean m49694i() {
        return this.f46021t;
    }

    /* JADX INFO: renamed from: t */
    public void m49705t(boolean z) {
        this.f46021t = z;
    }

    /* JADX INFO: renamed from: w */
    public boolean m49713w() {
        return this.f46025ww;
    }

    /* JADX INFO: renamed from: dt */
    public void m49688dt(boolean z) {
        this.f46025ww = z;
    }

    /* JADX INFO: renamed from: mj */
    public C8503i m49699mj() {
        if (this.f46011jq == null) {
            this.f46011jq = new C8503i();
        }
        return this.f46011jq;
    }

    /* JADX INFO: renamed from: y */
    public int m49714y() {
        return this.f46010i;
    }

    /* JADX INFO: renamed from: t */
    public void m49703t(int i) {
        this.f46010i = i;
        m49690g().setCorePoolSize(i);
        m49689fo().setCorePoolSize(i);
    }

    /* JADX INFO: renamed from: g */
    public ThreadPoolExecutor m49690g() {
        if (this.f46023tn == null) {
            synchronized (this) {
                try {
                    if (this.f46023tn == null) {
                        this.f46023tn = new C7861dt(this.f46010i, this.f46024w, this.f46026y, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new ThreadFactoryC10187y(10, "a") { // from class: com.byazt.tz.g.2
                            @Override // com.byazt.p691tz.ThreadFactoryC10187y
                            /* JADX INFO: renamed from: vf */
                            public Thread mo49717vf(ThreadGroup threadGroup, Runnable runnable, String str) {
                                return new Thread(threadGroup, runnable, str);
                            }
                        });
                    }
                } finally {
                }
            }
        }
        return this.f46023tn;
    }

    /* JADX INFO: renamed from: fo */
    public ThreadPoolExecutor m49689fo() {
        if (this.f46002c == null) {
            synchronized (this) {
                if (this.f46002c == null) {
                    this.f46002c = new C7860a(this.f46010i, this.f46024w, this.f46016mj, TimeUnit.MILLISECONDS, new ThreadFactoryC10187y(10, "b") { // from class: com.byazt.tz.g.3
                        @Override // com.byazt.p691tz.ThreadFactoryC10187y
                        /* JADX INFO: renamed from: vf */
                        public Thread mo49717vf(ThreadGroup threadGroup, Runnable runnable, String str) {
                            return new Thread(threadGroup, runnable, str);
                        }
                    });
                    if (this.f46008gn) {
                        try {
                            this.f46002c.allowCoreThreadTimeOut(true);
                        } catch (Throwable unused) {
                        }
                    }
                }
            }
        }
        return this.f46002c;
    }

    /* JADX INFO: renamed from: dt */
    public void m49686dt(int i) {
        this.f46024w = i;
        m49690g().setMaximumPoolSize(i);
        m49689fo().setMaximumPoolSize(i);
    }

    /* JADX INFO: renamed from: z */
    public int m49716z() {
        return this.f46024w;
    }

    /* JADX INFO: renamed from: i */
    public void m49693i(boolean z) {
        this.f46006fo = z;
    }

    /* JADX INFO: renamed from: l */
    public ScheduledExecutorService m49697l() {
        if (this.f46017ot == null) {
            synchronized (this) {
                try {
                    if (this.f46017ot == null) {
                        this.f46017ot = new ScheduledThreadPoolExecutor(1, new ThreadFactory() { // from class: com.byazt.tz.g.4
                            @Override // java.util.concurrent.ThreadFactory
                            public Thread newThread(Runnable runnable) {
                                return new Thread(runnable, C10181g.this.f46025ww ? "csj-p-wp" : "csj-wp");
                            }
                        }, C8100vf.f35007vf);
                    }
                } finally {
                }
            }
        }
        return this.f46017ot;
    }

    /* JADX INFO: renamed from: ju */
    public ThreadPoolExecutor m49696ju() {
        if (this.f46006fo) {
            return m49689fo();
        }
        return m49690g();
    }

    /* JADX INFO: renamed from: vf */
    public void m49708vf(long j) {
        this.f46016mj = j;
        m49689fo().setKeepAliveTime(j, TimeUnit.MILLISECONDS);
    }

    /* JADX INFO: renamed from: w */
    public void m49712w(boolean z) {
        this.f46007g = z;
    }

    /* JADX INFO: renamed from: h */
    public boolean m49692h() {
        return this.f46022td;
    }

    /* JADX INFO: renamed from: mj */
    public void m49700mj(boolean z) {
        if (z) {
            m49715y(false);
            f46000dt = false;
        }
        this.f46022td = z;
    }

    /* JADX INFO: renamed from: lg */
    public boolean m49698lg() {
        return this.f46027yz;
    }

    /* JADX INFO: renamed from: qa */
    public boolean m49701qa() {
        return this.f46015mg && f46000dt;
    }

    /* JADX INFO: renamed from: y */
    public void m49715y(boolean z) {
        if (this.f46022td) {
            return;
        }
        if (this.f46002c != null) {
            this.f46002c.allowCoreThreadTimeOut(z);
        }
        this.f46008gn = z;
    }

    /* JADX INFO: renamed from: cz */
    public long m49684cz() {
        return this.f46012ju;
    }

    /* JADX INFO: renamed from: a */
    public void m49679a(long j) {
        this.f46012ju = j;
    }

    /* JADX INFO: renamed from: jq */
    public long m49695jq() {
        return this.f46009h;
    }

    /* JADX INFO: renamed from: t */
    public void m49704t(long j) {
        this.f46009h = j;
    }

    /* JADX INFO: renamed from: tn */
    public long m49706tn() {
        return this.f46014lg;
    }

    /* JADX INFO: renamed from: dt */
    public void m49687dt(long j) {
        this.f46014lg = j;
    }

    /* JADX INFO: renamed from: c */
    public boolean m49683c() {
        return this.f46020qa;
    }

    /* JADX INFO: renamed from: g */
    public void m49691g(boolean z) {
        this.f46020qa = z;
    }

    /* JADX INFO: renamed from: vf */
    public void m49709vf(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        C10181g c10181g = f45999a;
        int iOptInt = jSONObject.optInt("big_max_mum", 50);
        if (iOptInt > 0) {
            c10181g.m49686dt(iOptInt);
        }
        int iOptInt2 = jSONObject.optInt("core_count", 0);
        if (iOptInt2 > 0) {
            c10181g.m49703t(iOptInt2);
        }
        int iOptInt3 = jSONObject.optInt("big_keep_alive", 0);
        if (iOptInt3 > 0) {
            c10181g.m49708vf(iOptInt3);
        }
        c10181g.m49693i(jSONObject.optBoolean("big_priority", false));
        c10181g.m49705t(jSONObject.optBoolean("catch_oom", true));
        c10181g.m49680a(jSONObject.optBoolean("forbid_autosize_oom", true));
        c10181g.m49712w(jSONObject.optBoolean("enable_proxy", true));
        f46000dt = jSONObject.optBoolean("autosize", true);
        c10181g.m49691g(jSONObject.optBoolean("report_task", false));
        c10181g.m49679a(jSONObject.optInt("wait_in_big", 50));
        c10181g.m49704t(jSONObject.optInt("wait_in_little", 2000));
        c10181g.m49687dt(jSONObject.optInt("run_cost", 6000));
    }
}
