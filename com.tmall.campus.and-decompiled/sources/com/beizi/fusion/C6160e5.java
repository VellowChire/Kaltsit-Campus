package com.beizi.fusion;

import android.graphics.Rect;
import android.view.View;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.beizi.fusion.e5 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6160e5 {

    /* JADX INFO: renamed from: a */
    private View f23806a;

    /* JADX INFO: renamed from: b */
    private InterfaceC6096bo f23807b;

    /* JADX INFO: renamed from: c */
    private ScheduledThreadPoolExecutor f23808c;

    /* JADX INFO: renamed from: d */
    private Runnable f23809d;

    /* JADX INFO: renamed from: e */
    private boolean f23810e = false;

    /* JADX INFO: renamed from: com.beizi.fusion.e5$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if ((!C6160e5.this.f23810e && !C6160e5.this.m20985b()) || C6160e5.this.f23810e || C6160e5.this.f23807b == null) {
                return;
            }
            C6160e5.this.f23810e = true;
            C6160e5.this.f23807b.mo20271a();
            if (C6160e5.this.f23808c != null) {
                C6160e5.this.f23808c.remove(C6160e5.this.f23809d);
                C6160e5.this.f23808c = null;
            }
        }
    }

    public C6160e5(View view, InterfaceC6096bo interfaceC6096bo) {
        this.f23806a = view;
        this.f23807b = interfaceC6096bo;
        m20988c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public boolean m20985b() {
        try {
            View view = this.f23806a;
            if (view != null && view.getVisibility() == 0 && this.f23806a.getParent() != null) {
                Rect rect = new Rect();
                if (this.f23806a.getGlobalVisibleRect(rect)) {
                    return this.f23806a.getHeight() * this.f23806a.getWidth() > 0 && rect.height() * rect.width() > 0;
                }
                return false;
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    private void m20988c() {
        if (this.f23806a == null) {
            return;
        }
        this.f23809d = new a();
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutorM25678d = C6750x3.m25674c().m25678d();
        this.f23808c = scheduledThreadPoolExecutorM25678d;
        scheduledThreadPoolExecutorM25678d.scheduleWithFixedDelay(this.f23809d, 0L, 100L, TimeUnit.MILLISECONDS);
    }

    /* JADX INFO: renamed from: a */
    public void m20991a() {
        Runnable runnable;
        try {
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = this.f23808c;
            if (scheduledThreadPoolExecutor != null && (runnable = this.f23809d) != null) {
                scheduledThreadPoolExecutor.remove(runnable);
            }
            this.f23807b = null;
            this.f23806a = null;
            this.f23808c = null;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
