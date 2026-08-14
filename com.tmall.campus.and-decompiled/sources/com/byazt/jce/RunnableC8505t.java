package com.byazt.jce;

import com.byazt.p505ln.C8826qa;
import com.byazt.p610qo.C9619dt;
import com.byazt.p634rp.InterfaceC9813lg;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.C10181g;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.jce.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SEEK_END_ENABLE, 15})
public class RunnableC8505t implements Comparable<RunnableC8505t>, Runnable {

    /* JADX INFO: renamed from: dt */
    public C8507w f37464dt;

    /* JADX INFO: renamed from: t */
    public final Runnable f37469t;

    /* JADX INFO: renamed from: y */
    public long f37471y;

    /* JADX INFO: renamed from: vf */
    public static final AtomicInteger f37463vf = new AtomicInteger(0);

    /* JADX INFO: renamed from: a */
    public static boolean f37462a = false;

    /* JADX INFO: renamed from: i */
    public boolean f37467i = true;

    /* JADX INFO: renamed from: w */
    public boolean f37470w = true;

    /* JADX INFO: renamed from: mj */
    public final long f37468mj = System.currentTimeMillis();

    /* JADX INFO: renamed from: g */
    public int f37466g = 0;

    /* JADX INFO: renamed from: fo */
    public int f37465fo = 0;

    public RunnableC8505t(Runnable runnable) {
        this.f37469t = runnable;
    }

    public RunnableC8505t(Runnable runnable, C8507w c8507w) {
        this.f37469t = runnable;
        this.f37464dt = c8507w;
    }

    /* JADX INFO: renamed from: vf */
    public void m38953vf(C8507w c8507w) {
        this.f37464dt = c8507w;
    }

    /* JADX INFO: renamed from: vf */
    public Runnable m38951vf() {
        return this.f37469t;
    }

    public void run() {
        long j;
        int i;
        int i2;
        long j2;
        C10181g c10181g = C10181g.f45999a;
        boolean zM49683c = c10181g.m49683c();
        if (zM49683c) {
            int activeCount = c10181g.m49690g().getActiveCount();
            int activeCount2 = c10181g.m49689fo().getActiveCount();
            long jCurrentTimeMillis = System.currentTimeMillis();
            i = activeCount;
            i2 = activeCount2;
            j2 = jCurrentTimeMillis;
            j = (jCurrentTimeMillis - this.f37471y) - this.f37468mj;
        } else {
            j = 0;
            i = 0;
            i2 = 0;
            j2 = 0;
        }
        this.f37469t.run();
        long jCurrentTimeMillis2 = System.currentTimeMillis() - j2;
        if (!this.f37467i && this.f37466g == 2) {
            f37463vf.decrementAndGet();
        }
        m38943t(false);
        if (zM49683c) {
            if (m38945vf(j) || jCurrentTimeMillis2 > c10181g.m49706tn()) {
                InterfaceC9813lg interfaceC9813lg = (InterfaceC9813lg) C9619dt.getService("event");
                if (interfaceC9813lg == null) {
                    C8826qa.m41121a("BizRunnable", "IEvent service is null");
                } else {
                    m38944vf(j, jCurrentTimeMillis2, "", 0, i, i2, interfaceC9813lg);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m38946a() {
        this.f37471y = System.currentTimeMillis() - this.f37468mj;
    }

    /* JADX INFO: renamed from: vf */
    private boolean m38945vf(long j) {
        return this.f37465fo == 1 ? j > C10181g.f45999a.m49684cz() : j > C10181g.f45999a.m49695jq();
    }

    /* JADX INFO: renamed from: vf */
    private void m38944vf(long j, long j2, String str, int i, int i2, int i3, InterfaceC9813lg interfaceC9813lg) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("create_time", this.f37468mj);
            jSONObject.put("is_wrap", this.f37469t instanceof RunnableC8505t);
            jSONObject.put("is_oom", f37462a);
            jSONObject.put("pool_wait_time", j);
            jSONObject.put(RemoteMessageConst.Notification.PRIORITY, i);
            jSONObject.put("wait_in_queue", this.f37471y);
            jSONObject.put("pool_type", this.f37466g);
            jSONObject.put("origin_pool_type", this.f37465fo);
            jSONObject.put("run_cost", j2);
            jSONObject.put("task_name", str);
            jSONObject.put(CrashHianalyticsData.THREAD_NAME, Thread.currentThread().getName());
            C10181g c10181g = C10181g.f45999a;
            jSONObject.put("little_active_count", i2);
            jSONObject.put("big_active_count", i3);
            jSONObject.put("is_crash", c10181g.m49692h());
            jSONObject.put("auto_size", C10181g.f46000dt);
            jSONObject.put("pri_task_in_little", f37463vf.get());
            jSONObject.put("core_count", c10181g.m49714y());
            jSONObject.put("max_pool_size", c10181g.m49716z());
            jSONObject.put("use_little_pool", c10181g.m49701qa());
        } catch (Exception unused) {
        }
        interfaceC9813lg.onStatsEvent("task_run_cost", jSONObject);
    }

    /* JADX INFO: renamed from: t */
    private void m38943t(boolean z) {
        C8507w c8507w = this.f37464dt;
        if (c8507w != null) {
            c8507w.m38976vf(this, z);
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
    public int compareTo(RunnableC8505t runnableC8505t) {
        Class<?> cls = this.f37469t.getClass();
        Class<?> cls2 = runnableC8505t.f37469t.getClass();
        if (!cls.isAssignableFrom(cls2) && !cls2.isAssignableFrom(cls)) {
            return 0;
        }
        Runnable runnable = this.f37469t;
        if (!(runnable instanceof Comparable)) {
            return 0;
        }
        Runnable runnable2 = runnableC8505t.f37469t;
        if (runnable2 instanceof Comparable) {
            return ((Comparable) runnable).compareTo(runnable2);
        }
        return 0;
    }

    /* JADX INFO: renamed from: vf */
    public void m38954vf(boolean z) {
        this.f37467i = z;
    }

    /* JADX INFO: renamed from: t */
    public boolean m38949t() {
        return this.f37470w;
    }

    /* JADX INFO: renamed from: a */
    public void m38947a(boolean z) {
        this.f37470w = z;
    }

    /* JADX INFO: renamed from: vf */
    public void m38952vf(int i) {
        int i2 = this.f37466g;
        if (i2 == 0) {
            this.f37465fo = i;
        } else {
            this.f37465fo = i2;
        }
        this.f37466g = i;
    }

    /* JADX INFO: renamed from: dt */
    public int m38948dt() {
        return this.f37466g;
    }
}
