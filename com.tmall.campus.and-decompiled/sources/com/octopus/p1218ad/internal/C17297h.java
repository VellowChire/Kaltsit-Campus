package com.octopus.p1218ad.internal;

import android.graphics.Rect;
import android.view.View;
import com.octopus.p1218ad.internal.nativead.NativeAdShownListener;
import com.octopus.p1218ad.p1232d.p1256b.C17177f;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.octopus.ad.internal.h */
/* JADX INFO: compiled from: CheckViewVisibilityDetector.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17297h {

    /* JADX INFO: renamed from: a */
    private View f64160a;

    /* JADX INFO: renamed from: b */
    private NativeAdShownListener f64161b;

    /* JADX INFO: renamed from: c */
    private ScheduledExecutorService f64162c;

    /* JADX INFO: renamed from: d */
    private Runnable f64163d;

    public C17297h(View view, NativeAdShownListener nativeAdShownListener) {
        this.f64160a = view;
        this.f64161b = nativeAdShownListener;
        m75527b();
    }

    /* JADX INFO: renamed from: a */
    public static C17297h m75522a(View view, NativeAdShownListener nativeAdShownListener) {
        if (view == null) {
            return null;
        }
        return new C17297h(view, nativeAdShownListener);
    }

    /* JADX INFO: renamed from: b */
    private void m75527b() {
        this.f64163d = new Runnable() { // from class: com.octopus.ad.internal.h.1
            @Override // java.lang.Runnable
            public void run() {
                if (C17297h.this.m75529c()) {
                    if (C17297h.this.f64161b != null) {
                        C17297h.this.f64161b.onAdShown(true);
                    }
                    if (C17297h.this.f64162c != null) {
                        C17297h.this.f64162c.shutdownNow();
                    }
                    C17297h.this.f64161b = null;
                    C17297h.this.f64160a = null;
                    C17297h.this.f64162c = null;
                }
            }
        };
        ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
        this.f64162c = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
        scheduledExecutorServiceNewSingleThreadScheduledExecutor.scheduleWithFixedDelay(new Runnable() { // from class: com.octopus.ad.internal.h.2
            @Override // java.lang.Runnable
            public void run() {
                if (C17297h.this.f64160a != null) {
                    C17297h.this.f64160a.post(C17297h.this.f64163d);
                }
            }
        }, 0L, 250L, TimeUnit.MILLISECONDS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public boolean m75529c() {
        int i;
        View view = this.f64160a;
        if (view == null || view.getVisibility() != 0 || this.f64160a.getParent() == null) {
            return false;
        }
        Rect rect = new Rect();
        this.f64160a.getLocalVisibleRect(rect);
        try {
            DecimalFormat decimalFormat = new DecimalFormat("##0.00");
            DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols();
            decimalFormatSymbols.setDecimalSeparator('.');
            decimalFormat.setDecimalFormatSymbols(decimalFormatSymbols);
            if (rect.left != 0 || rect.top < 0 || rect.bottom > this.f64160a.getHeight() || Float.parseFloat(decimalFormat.format((((double) ((rect.bottom - rect.top) * rect.right)) * 1.0d) / ((double) (this.f64160a.getWidth() * this.f64160a.getHeight())))) <= 0.5d) {
                if (rect.left <= 0 || (i = rect.right) < 0 || i > this.f64160a.getWidth()) {
                    return false;
                }
                if (Float.parseFloat(decimalFormat.format((((double) ((rect.right - rect.left) * (rect.bottom - rect.top))) * 1.0d) / ((double) (this.f64160a.getWidth() * this.f64160a.getHeight())))) <= 0.5d) {
                    return false;
                }
            }
            return true;
        } catch (Exception e) {
            C17177f.m74450a("OctopusAd", "An Exception Caught", e);
            return true;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m75532a() {
        ScheduledExecutorService scheduledExecutorService = this.f64162c;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdownNow();
            this.f64162c = null;
        }
        View view = this.f64160a;
        if (view != null) {
            view.removeCallbacks(this.f64163d);
            this.f64160a = null;
        }
        this.f64161b = null;
    }
}
