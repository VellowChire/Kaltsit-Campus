package com.beizi.fusion;

import android.graphics.Rect;
import android.view.View;

/* JADX INFO: renamed from: com.beizi.fusion.bq */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6098bq {
    /* JADX INFO: renamed from: a */
    public static boolean m20272a(View view) {
        if (view == null || view.getVisibility() != 0 || view.getParent() == null || !(C6508q1.m23854i().m23882w() || view.hasWindowFocus())) {
            return false;
        }
        Rect rect = new Rect();
        if (!view.getGlobalVisibleRect(rect)) {
            return false;
        }
        int iHeight = rect.height() * rect.width();
        int height = (int) (((double) (view.getHeight() * view.getWidth())) * 0.95d);
        return height > 0 && iHeight >= height;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m20274b(View view) {
        if (view != null) {
            try {
                if (view.getVisibility() == 0 && view.getParent() != null && view.hasWindowFocus()) {
                    Rect rect = new Rect();
                    if (view.getGlobalVisibleRect(rect)) {
                        return rect.height() * rect.width() > 0;
                    }
                    return false;
                }
            } catch (Exception unused) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m20273a(View view, double d) {
        if (view != null && view.getVisibility() == 0 && view.getParent() != null && view.hasWindowFocus()) {
            Rect rect = new Rect();
            if (!view.getGlobalVisibleRect(rect)) {
                return false;
            }
            int iHeight = rect.height() * rect.width();
            int height = (int) (((double) (view.getHeight() * view.getWidth())) * d);
            if (height > 0 && iHeight >= height) {
                return true;
            }
        }
        return false;
    }
}
