package com.beizi.fusion;

import android.graphics.Rect;
import android.view.View;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.Format;
import java.util.Locale;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.beizi.fusion.f5 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6189f5 {

    /* JADX INFO: renamed from: a */
    private View f23961a;

    /* JADX INFO: renamed from: b */
    private InterfaceC6552ri f23962b;

    /* JADX INFO: renamed from: c */
    private InterfaceC6096bo f23963c;

    /* JADX INFO: renamed from: d */
    private ScheduledThreadPoolExecutor f23964d;

    /* JADX INFO: renamed from: e */
    private Runnable f23965e;

    /* JADX INFO: renamed from: f */
    private DecimalFormatSymbols f23966f = new DecimalFormatSymbols(Locale.ENGLISH);

    /* JADX INFO: renamed from: g */
    private Format f23967g = new DecimalFormat("0.00", this.f23966f);

    /* JADX INFO: renamed from: h */
    private boolean f23968h = false;

    /* JADX INFO: renamed from: i */
    private boolean f23969i = false;

    /* JADX INFO: renamed from: com.beizi.fusion.f5$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements Runnable {

        /* JADX INFO: renamed from: com.beizi.fusion.f5$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class RunnableC25927a implements Runnable {

            /* JADX INFO: renamed from: com.beizi.fusion.f5$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
            public class RunnableC25928a implements Runnable {
                public RunnableC25928a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (C6189f5.this.f23962b != null) {
                        C6189f5.this.f23962b.onAdShown();
                    }
                }
            }

            public RunnableC25927a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (C6189f5.this.f23968h || C6189f5.this.m21163a(10)) {
                    if (!C6189f5.this.f23968h && C6189f5.this.f23963c != null) {
                        C6189f5.this.f23968h = true;
                        C6189f5.this.f23963c.mo20271a();
                    }
                    if (!C6189f5.this.f23969i && C6189f5.this.m21163a(50)) {
                        C6189f5.this.f23969i = true;
                        if (C6189f5.this.f23964d != null) {
                            C6189f5.this.f23964d.remove(C6189f5.this.f23965e);
                            C6189f5.this.f23964d = null;
                        }
                        if (C6189f5.this.f23961a != null) {
                            C6189f5.this.f23961a.post(new RunnableC25928a());
                        }
                    }
                }
            }
        }

        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C6189f5.this.f23965e = new RunnableC25927a();
            C6189f5.this.f23964d = C6750x3.m25674c().m25678d();
            if (C6189f5.this.f23964d == null) {
                return;
            }
            C6189f5.this.f23964d.scheduleWithFixedDelay(C6189f5.this.f23965e, 0L, 250L, TimeUnit.MILLISECONDS);
        }
    }

    public C6189f5(View view, InterfaceC6552ri interfaceC6552ri, InterfaceC6096bo interfaceC6096bo) {
        this.f23961a = view;
        this.f23962b = interfaceC6552ri;
        this.f23963c = interfaceC6096bo;
        m21166b();
    }

    /* JADX INFO: renamed from: b */
    private void m21166b() {
        View view = this.f23961a;
        if (view == null) {
            return;
        }
        view.post(new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public boolean m21163a(int i) {
        try {
            View view = this.f23961a;
            if (view != null && view.getVisibility() == 0 && this.f23961a.getParent() != null) {
                Rect rect = new Rect();
                if (!this.f23961a.getGlobalVisibleRect(rect)) {
                    return false;
                }
                int iHeight = rect.height() * rect.width();
                int height = this.f23961a.getHeight() * this.f23961a.getWidth();
                return height > 0 && iHeight * 100 >= i * height;
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m21174a() {
        Runnable runnable;
        try {
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = this.f23964d;
            if (scheduledThreadPoolExecutor != null && (runnable = this.f23965e) != null) {
                scheduledThreadPoolExecutor.remove(runnable);
            }
            this.f23963c = null;
            this.f23962b = null;
            this.f23961a = null;
            this.f23964d = null;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
