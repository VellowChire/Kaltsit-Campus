package p007cj.mobile.p013jt.common.utils;

import android.content.Context;
import android.graphics.Rect;
import android.os.PowerManager;
import android.util.Log;
import android.view.View;

/* JADX INFO: renamed from: cj.mobile.jt.common.utils.n1 */
/* JADX INFO: loaded from: classes.dex */
public final class C2337n1 {
    /* JADX WARN: Removed duplicated region for block: B:49:0x009d  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m1541a(View view) {
        int i;
        int width;
        PowerManager powerManager;
        if (view == null) {
            Log.w("ViewUtils", "View is null");
            i = 506;
        } else {
            int iHeight = 500;
            try {
            } catch (Exception e) {
                Log.e("ViewUtils", "Error checking view visibility", e);
                i = iHeight;
            }
            if (view.isShown()) {
                try {
                } catch (Exception e2) {
                    Log.e("ViewUtils", "Error checking partial visibility", e2);
                }
                if (view.getGlobalVisibleRect(new Rect())) {
                    Context context = view.getContext();
                    if (context == null) {
                        i = 503;
                    } else {
                        try {
                            powerManager = (PowerManager) context.getSystemService("power");
                        } catch (Exception e3) {
                            Log.e("ViewUtils", "Error checking screen state", e3);
                        }
                        if (powerManager != null) {
                            if (powerManager.isScreenOn()) {
                                if (view.getVisibility() != 0 || view.getWidth() <= 0 || view.getHeight() <= 0) {
                                    i = 505;
                                } else {
                                    try {
                                        Rect rect = new Rect();
                                        if (view.getGlobalVisibleRect(rect) && !rect.isEmpty() && (width = view.getWidth() * view.getHeight()) > 1) {
                                            int iWidth = rect.width();
                                            iHeight = rect.height();
                                            int i2 = iWidth * iHeight;
                                            if (i2 > 1 && i2 / width >= 0.33333334f) {
                                                i = 504;
                                            }
                                        }
                                    } catch (Exception e4) {
                                        Log.e("ViewUtils", "Error checking two-thirds visibility", e4);
                                    }
                                }
                            }
                        }
                        i = 503;
                    }
                } else {
                    i = 502;
                }
            } else {
                i = iHeight;
            }
        }
        Log.w("ViewUtils", " isVisible reason " + i);
        return i == 504;
    }

    /* JADX INFO: renamed from: a */
    public static ViewTreeObserverOnGlobalLayoutListenerC2331l1 m1540a(View view, InterfaceC2334m1 interfaceC2334m1, boolean z, long j) {
        Log.w("ViewUtils", "start check visible, polling: " + z);
        if (view != null) {
            try {
                ViewTreeObserverOnGlobalLayoutListenerC2331l1 viewTreeObserverOnGlobalLayoutListenerC2331l1 = new ViewTreeObserverOnGlobalLayoutListenerC2331l1(view, interfaceC2334m1);
                view.getViewTreeObserver().addOnScrollChangedListener(viewTreeObserverOnGlobalLayoutListenerC2331l1);
                view.getViewTreeObserver().addOnGlobalLayoutListener(viewTreeObserverOnGlobalLayoutListenerC2331l1);
                if (z) {
                    if (j > 0) {
                        viewTreeObserverOnGlobalLayoutListenerC2331l1.m1531a(j);
                    } else {
                        viewTreeObserverOnGlobalLayoutListenerC2331l1.m1531a(100L);
                    }
                }
                return viewTreeObserverOnGlobalLayoutListenerC2331l1;
            } catch (Exception e) {
                Log.e("ViewUtils", "Error setting up visibility observer", e);
                return null;
            }
        }
        Log.w("ViewUtils", "View or listener is null");
        return null;
    }
}
