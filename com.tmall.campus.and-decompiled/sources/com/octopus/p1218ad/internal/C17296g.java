package com.octopus.p1218ad.internal;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import com.octopus.p1218ad.internal.nativead.NativeAdShownListener;
import com.octopus.p1218ad.p1232d.C17185g;
import com.octopus.p1218ad.p1232d.p1256b.C17177f;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.octopus.ad.internal.g */
/* JADX INFO: compiled from: CheckVideoVisibilityDetector.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17296g {

    /* JADX INFO: renamed from: a */
    private View f64154a;

    /* JADX INFO: renamed from: b */
    private NativeAdShownListener f64155b;

    /* JADX INFO: renamed from: c */
    private ScheduledExecutorService f64156c;

    /* JADX INFO: renamed from: d */
    private Runnable f64157d;

    public C17296g(View view, NativeAdShownListener nativeAdShownListener) {
        this.f64154a = view;
        this.f64155b = nativeAdShownListener;
        m75516b();
    }

    /* JADX INFO: renamed from: a */
    public static C17296g m75512a(View view, NativeAdShownListener nativeAdShownListener) {
        if (view == null) {
            return null;
        }
        return new C17296g(view, nativeAdShownListener);
    }

    /* JADX INFO: renamed from: b */
    private void m75516b() {
        this.f64157d = new Runnable() { // from class: com.octopus.ad.internal.g.1
            @Override // java.lang.Runnable
            public void run() {
                boolean zM75518c = C17296g.this.m75518c();
                if (C17296g.this.f64155b != null) {
                    C17296g.this.f64155b.onAdShown(zM75518c);
                }
            }
        };
        ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
        this.f64156c = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
        scheduledExecutorServiceNewSingleThreadScheduledExecutor.scheduleWithFixedDelay(new Runnable() { // from class: com.octopus.ad.internal.g.2
            @Override // java.lang.Runnable
            public void run() {
                if (C17296g.this.f64154a != null) {
                    C17296g.this.f64154a.post(C17296g.this.f64157d);
                }
            }
        }, 0L, 250L, TimeUnit.MILLISECONDS);
    }

    /* JADX INFO: renamed from: a */
    public void m75520a() {
        ScheduledExecutorService scheduledExecutorService = this.f64156c;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdownNow();
        }
        this.f64155b = null;
        this.f64154a = null;
        this.f64156c = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public boolean m75518c() {
        int i;
        View view = this.f64154a;
        if (view == null || view.getVisibility() != 0 || this.f64154a.getParent() == null) {
            return false;
        }
        try {
            if (!m75513a(this.f64154a)) {
                return false;
            }
            Rect rect = new Rect();
            this.f64154a.getLocalVisibleRect(rect);
            DecimalFormat decimalFormat = new DecimalFormat("##0.00");
            DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols();
            decimalFormatSymbols.setDecimalSeparator('.');
            decimalFormat.setDecimalFormatSymbols(decimalFormatSymbols);
            if (rect.left != 0 || rect.top < 0 || rect.bottom > this.f64154a.getHeight() || Float.parseFloat(decimalFormat.format((((double) ((rect.bottom - rect.top) * rect.right)) * 1.0d) / ((double) (this.f64154a.getWidth() * this.f64154a.getHeight())))) <= 0.5d) {
                if (rect.left <= 0 || (i = rect.right) < 0 || i > this.f64154a.getWidth()) {
                    return false;
                }
                if (Float.parseFloat(decimalFormat.format((((double) ((rect.right - rect.left) * (rect.bottom - rect.top))) * 1.0d) / ((double) (this.f64154a.getWidth() * this.f64154a.getHeight())))) <= 0.5d) {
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
    public static boolean m75513a(View view) {
        Context context;
        if (view == null) {
            return false;
        }
        try {
            Object parent = view.getParent();
            if (parent != null) {
                context = ((View) parent).getContext();
            } else {
                context = view.getContext();
            }
            if (!(context instanceof Activity)) {
                return false;
            }
            String simpleName = ((Activity) context).getClass().getSimpleName();
            String strM74537a = C17185g.m74520a(context).f63091a.m74537a();
            return strM74537a == null || simpleName.equals(strM74537a);
        } catch (Exception unused) {
            return false;
        }
    }
}
