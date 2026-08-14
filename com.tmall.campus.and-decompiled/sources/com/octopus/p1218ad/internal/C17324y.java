package com.octopus.p1218ad.internal;

import android.graphics.Rect;
import android.view.View;
import com.octopus.p1218ad.internal.p1260c.C17238f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.octopus.ad.internal.y */
/* JADX INFO: compiled from: VisibilityDetector.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17324y {

    /* JADX INFO: renamed from: c */
    private View f64306c;

    /* JADX INFO: renamed from: e */
    private Runnable f64308e;

    /* JADX INFO: renamed from: f */
    private ScheduledExecutorService f64309f;

    /* JADX INFO: renamed from: a */
    private boolean f64304a = false;

    /* JADX INFO: renamed from: b */
    private boolean f64305b = false;

    /* JADX INFO: renamed from: d */
    private ArrayList<a> f64307d = new ArrayList<>();

    /* JADX INFO: renamed from: com.octopus.ad.internal.y$a */
    /* JADX INFO: compiled from: VisibilityDetector.java */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo75555a(boolean z);
    }

    /* JADX INFO: renamed from: a */
    public static C17324y m75628a(View view) {
        if (view == null) {
            C17238f.m75098b(C17238f.f63743l, "Unable to check visibility");
            return null;
        }
        return new C17324y(view);
    }

    private C17324y(View view) {
        this.f64306c = view;
        m75637b();
    }

    /* JADX INFO: renamed from: a */
    public void m75636a(a aVar) {
        if (aVar != null) {
            this.f64307d.add(aVar);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m75638b(a aVar) {
        this.f64307d.remove(aVar);
    }

    /* JADX INFO: renamed from: a */
    public void m75635a() {
        this.f64305b = true;
    }

    /* JADX INFO: renamed from: b */
    public void m75637b() {
        if (this.f64304a) {
            return;
        }
        this.f64304a = true;
        this.f64308e = new Runnable() { // from class: com.octopus.ad.internal.y.1
            @Override // java.lang.Runnable
            public void run() {
                if (C17324y.this.f64307d != null) {
                    ArrayList arrayList = new ArrayList(C17324y.this.f64307d);
                    if (C17324y.this.m75639c()) {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            ((a) it.next()).mo75555a(true);
                        }
                    } else {
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            ((a) it2.next()).mo75555a(false);
                        }
                    }
                }
            }
        };
        ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
        this.f64309f = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
        scheduledExecutorServiceNewSingleThreadScheduledExecutor.scheduleWithFixedDelay(new Runnable() { // from class: com.octopus.ad.internal.y.2
            @Override // java.lang.Runnable
            public void run() {
                C17324y.this.f64306c.post(C17324y.this.f64308e);
                if (!C17324y.this.f64305b || C17324y.this.f64309f == null) {
                    return;
                }
                C17324y.this.f64309f.shutdownNow();
                C17324y.this.f64309f = null;
            }
        }, 0L, 250L, TimeUnit.MILLISECONDS);
    }

    /* JADX INFO: renamed from: c */
    public boolean m75639c() {
        View view = this.f64306c;
        if (view == null || view.getVisibility() != 0 || this.f64306c.getParent() == null) {
            return false;
        }
        Rect rect = new Rect();
        if (!this.f64306c.getGlobalVisibleRect(rect)) {
            return false;
        }
        int iHeight = rect.height() * rect.width();
        int height = this.f64306c.getHeight() * this.f64306c.getWidth();
        return height > 0 && iHeight * 100 >= height * 50;
    }

    /* JADX INFO: renamed from: d */
    public void m75640d() {
        ScheduledExecutorService scheduledExecutorService = this.f64309f;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdownNow();
            this.f64309f = null;
        }
        View view = this.f64306c;
        if (view != null) {
            view.removeCallbacks(this.f64308e);
            this.f64306c = null;
        }
        this.f64307d = null;
    }
}
