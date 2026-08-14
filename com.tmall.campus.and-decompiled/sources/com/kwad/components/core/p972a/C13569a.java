package com.kwad.components.core.p972a;

import android.os.SystemClock;
import android.text.TextUtils;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.p1106c.AbstractC14964d;
import com.kwad.sdk.core.p1106c.C14962b;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.report.C15109g;
import com.kwad.sdk.core.report.C15116n;
import java.util.Timer;
import java.util.TimerTask;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.kwad.components.core.a.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13569a {

    /* JADX INFO: renamed from: OQ */
    private String f58462OQ;

    /* JADX INFO: renamed from: OR */
    private String f58463OR;

    /* JADX INFO: renamed from: OS */
    private long f58464OS;

    /* JADX INFO: renamed from: OT */
    private long f58465OT;

    /* JADX INFO: renamed from: OU */
    private Timer f58466OU;

    /* JADX INFO: renamed from: OV */
    private boolean f58467OV = false;
    private final long period;

    /* JADX INFO: renamed from: com.kwad.components.core.a.a$a */
    public static final class a {

        /* JADX INFO: renamed from: OX */
        private static final C13569a f58470OX = new C13569a();
    }

    /* JADX INFO: renamed from: oE */
    public static C13569a m62965oE() {
        return a.f58470OX;
    }

    public C13569a() {
        this.f58464OS = -1L;
        try {
            this.f58464OS = SystemClock.elapsedRealtime();
        } catch (Throwable th) {
            this.f58464OS = System.currentTimeMillis();
            C14994c.printStackTraceOnly(th);
        }
        this.period = TimeUnit.MINUTES.toMillis(C14969e.m68145Jw());
        AbstractC14964d abstractC14964d = new AbstractC14964d() { // from class: com.kwad.components.core.a.a.1
            @Override // com.kwad.sdk.core.p1106c.AbstractC14964d, com.kwad.sdk.core.p1106c.InterfaceC14963c
            public final void onBackToForeground() {
                super.onBackToForeground();
                C13569a.this.m62966az();
            }

            @Override // com.kwad.sdk.core.p1106c.AbstractC14964d, com.kwad.sdk.core.p1106c.InterfaceC14963c
            public final void onBackToBackground() {
                super.onBackToBackground();
                C13569a.this.m62963aA();
            }
        };
        C14962b.m68046LW();
        C14962b.m68049a(abstractC14964d);
    }

    /* JADX INFO: renamed from: az */
    public final void m62966az() {
        if (this.f58467OV) {
            return;
        }
        this.f58467OV = true;
        if (this.period <= 0) {
            return;
        }
        this.f58466OU = new Timer();
        m62964aH(1);
        TimerTask timerTask = new TimerTask() { // from class: com.kwad.components.core.a.a.2
            @Override // java.util.TimerTask, java.lang.Runnable
            public final void run() {
                C13569a.this.m62964aH(2);
            }
        };
        try {
            Timer timer = this.f58466OU;
            long j = this.period;
            timer.schedule(timerTask, j, j);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: aA */
    public void m62963aA() {
        this.f58467OV = false;
        if (this.period <= 0) {
            return;
        }
        Timer timer = this.f58466OU;
        if (timer != null) {
            timer.cancel();
        }
        m62964aH(3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: aH */
    public void m62964aH(int i) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = jElapsedRealtime - this.f58464OS;
        this.f58464OS = jElapsedRealtime;
        if (i == 1) {
            this.f58465OT = 0L;
            this.f58463OR = UUID.randomUUID().toString();
            if (TextUtils.isEmpty(this.f58462OQ)) {
                this.f58462OQ = this.f58463OR;
            }
        }
        this.f58465OT++;
        C15116n c15116n = new C15116n(10220L);
        c15116n.aRP = this.f58465OT;
        if (j > 0) {
            c15116n.aWy = j;
        }
        c15116n.aWz = i;
        c15116n.f59629OQ = this.f58462OQ;
        c15116n.f59630OR = this.f58463OR;
        C15109g.m68717a(c15116n);
    }
}
