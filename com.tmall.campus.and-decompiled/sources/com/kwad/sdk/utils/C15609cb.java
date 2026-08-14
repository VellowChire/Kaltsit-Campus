package com.kwad.sdk.utils;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import com.kwad.sdk.wrapper.C15668m;

/* JADX INFO: renamed from: com.kwad.sdk.utils.cb */
/* JADX INFO: loaded from: classes5.dex */
public final class C15609cb {
    /* JADX INFO: renamed from: r */
    public static boolean m71322r(View view, int i) {
        return view != null && m71319b(view, i, true) && view.hasWindowFocus() && m71320dL(view.getContext());
    }

    /* JADX INFO: renamed from: a */
    public static boolean m71318a(View view, int i, boolean z) {
        return view != null && m71319b(view, i, z) && m71320dL(view.getContext());
    }

    /* JADX INFO: renamed from: b */
    private static boolean m71319b(View view, int i, boolean z) {
        if (view == null || view.getParent() == null) {
            return false;
        }
        Activity activityFromContext = C15668m.getActivityFromContext(view.getContext());
        if ((activityFromContext != null && activityFromContext.isFinishing()) || !view.isShown() || view.getVisibility() != 0 || (z && !view.hasWindowFocus())) {
            return false;
        }
        Rect rect = new Rect();
        if (view.getGlobalVisibleRect(rect)) {
            long jHeight = ((long) rect.height()) * ((long) rect.width());
            long height = ((long) view.getHeight()) * ((long) view.getWidth());
            if (height > 0 && jHeight * 100 >= ((long) i) * height) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: k */
    public static double m71321k(View view, boolean z) {
        if (view == null) {
            return -1.0d;
        }
        if (!m71320dL(view.getContext())) {
            return -2.0d;
        }
        if (view.getParent() == null) {
            return -3.0d;
        }
        Activity activityFromContext = C15668m.getActivityFromContext(view.getContext());
        if (activityFromContext != null && activityFromContext.isFinishing()) {
            return -4.0d;
        }
        if (!view.isShown() || view.getVisibility() != 0) {
            return -5.0d;
        }
        if (!view.hasWindowFocus()) {
            return -6.0d;
        }
        Rect rect = new Rect();
        if (!view.getGlobalVisibleRect(rect)) {
            return -8.0d;
        }
        long jHeight = ((long) rect.height()) * ((long) rect.width());
        long height = ((long) view.getHeight()) * ((long) view.getWidth());
        if (height <= 0) {
            return -7.0d;
        }
        return (jHeight * 100.0d) / height;
    }

    /* JADX INFO: renamed from: dL */
    private static boolean m71320dL(Context context) {
        return C15570ay.m71058VX().m71059dL(context);
    }
}
