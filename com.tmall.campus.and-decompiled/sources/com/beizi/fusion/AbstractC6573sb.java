package com.beizi.fusion;

import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: renamed from: com.beizi.fusion.sb */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6573sb {

    /* JADX INFO: renamed from: a */
    private final b f26356a = new b();

    /* JADX INFO: renamed from: b */
    protected final long f26357b;

    public AbstractC6573sb(long j) {
        this.f26357b = j;
    }

    /* JADX INFO: renamed from: a */
    public void m24478a() {
        b bVar = this.f26356a;
        if (bVar != null) {
            bVar.m24481a();
        }
    }

    /* JADX INFO: renamed from: b */
    public abstract void mo23473b();

    /* JADX INFO: renamed from: c */
    public void m24479c() {
        b bVar = this.f26356a;
        if (bVar != null) {
            bVar.m24482a(this.f26357b);
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.sb$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public final class b {

        /* JADX INFO: renamed from: a */
        private Timer f26358a;

        /* JADX INFO: renamed from: b */
        private TimerTask f26359b;

        /* JADX INFO: renamed from: com.beizi.fusion.sb$b$a */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class a extends TimerTask {
            public a() {
            }

            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                AbstractC6573sb.this.mo23473b();
            }
        }

        private b() {
        }

        /* JADX INFO: renamed from: b */
        private void m24480b() {
            m24481a();
            this.f26358a = new Timer();
            this.f26359b = new a();
        }

        /* JADX INFO: renamed from: a */
        public synchronized void m24481a() {
            try {
                TimerTask timerTask = this.f26359b;
                if (timerTask != null) {
                    timerTask.cancel();
                }
                Timer timer = this.f26358a;
                if (timer != null) {
                    timer.cancel();
                    this.f26358a.purge();
                }
                this.f26358a = null;
                this.f26359b = null;
            } catch (Throwable th) {
                throw th;
            }
        }

        /* JADX INFO: renamed from: a */
        public void m24482a(long j) {
            m24480b();
            Timer timer = this.f26358a;
            if (timer != null) {
                timer.schedule(this.f26359b, j);
            }
        }
    }
}
