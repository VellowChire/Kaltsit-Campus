package com.byazt.p575oy;

import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11112ab;
import com.byazt.p817zn.DeviceUtils;

/* JADX INFO: renamed from: com.byazt.oy.r */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 37, 474})
public class C9411r {
    /* JADX INFO: renamed from: vf */
    public static String m44715vf(int i) {
        switch (i) {
            case 1:
                return "view不可见";
            case 2:
            case 5:
            default:
                return "";
            case 3:
                return "view可见区域比例不够";
            case 4:
                return "屏幕关闭";
            case 6:
                return "view可见宽高不够";
            case 7:
                return "show检测发生崩溃";
            case 8:
                return "设置为了不需要检测";
            case 9:
                return "没有在检测";
            case 10:
                return "没有在检测，已show";
        }
    }

    /* JADX INFO: renamed from: vf */
    private static boolean m44717vf(View view, int i) {
        float fM44708a = m44708a(view);
        return fM44708a > 0.0f && fM44708a >= ((float) i) / 100.0f;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m44718vf(View view, Rect rect, Point point) {
        if (view == null) {
            return false;
        }
        int right = view.getRight() - view.getLeft();
        int bottom = view.getBottom() - view.getTop();
        if (right <= 0 || bottom <= 0) {
            return false;
        }
        rect.set(0, 0, right, bottom);
        if (point != null) {
            point.set(-view.getScrollX(), -view.getScrollY());
        }
        return view.getParent() == null || view.getParent().getChildVisibleRect(view, rect, point);
    }

    /* JADX INFO: renamed from: t */
    private static boolean m44713t(View view) {
        return view != null && view.isShown();
    }

    /* JADX INFO: renamed from: a */
    private static boolean m44709a(View view, int i) {
        return view.getWidth() >= m44712t(view, i) && view.getHeight() >= m44711dt(view, i);
    }

    /* JADX INFO: renamed from: t */
    private static int m44712t(View view, int i) {
        if (i == 3) {
            return (int) (((double) C11112ab.m54234dt(view.getContext().getApplicationContext())) * 0.7d);
        }
        return 20;
    }

    /* JADX INFO: renamed from: dt */
    private static int m44711dt(View view, int i) {
        if (i == 3) {
            return C11112ab.m54244i(view.getContext().getApplicationContext()) / 2;
        }
        return 20;
    }

    /* JADX INFO: renamed from: vf */
    public static int m44714vf(View view, int i, int i2) throws Throwable {
        if (!DeviceUtils.m54193vf()) {
            return 4;
        }
        if (!m44713t(view)) {
            return 1;
        }
        if (m44709a(view, i2)) {
            return !m44717vf(view, i) ? 3 : 0;
        }
        return 6;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m44710a(View view, int i, int i2) {
        return m44714vf(view, i, i2) == 0;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m44716vf(View view) {
        if (view != null && view.getVisibility() == 0 && view.getParent() != null && view.isShown() && view.getGlobalVisibleRect(new Rect())) {
            return m44717vf(view, 20);
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static float m44708a(View view) {
        if (view != null) {
            try {
                if (view.getVisibility() == 0 && view.getParent() != null) {
                    Rect rect = new Rect();
                    if (!view.getGlobalVisibleRect(rect) && (!C9390c.m44357a().m52305jr() || !m44718vf(view, new Rect(), (Point) null))) {
                        return -1.0f;
                    }
                    long jHeight = ((long) rect.height()) * ((long) rect.width());
                    long height = ((long) view.getHeight()) * ((long) view.getWidth());
                    if (height <= 0) {
                        return -1.0f;
                    }
                    return jHeight / height;
                }
            } catch (Throwable unused) {
            }
        }
        return -1.0f;
    }
}
