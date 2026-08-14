package com.byazt.p563oi;

import android.R;
import android.content.Context;
import android.util.TypedValue;
import android.view.Display;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.byazt.oi.mj */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1576, 120})
public class C9302mj {

    /* JADX INFO: renamed from: a */
    public static Method f41255a;

    /* JADX INFO: renamed from: dt */
    public static Field f41256dt;

    /* JADX INFO: renamed from: i */
    public static boolean f41257i;

    /* JADX INFO: renamed from: t */
    public static boolean f41258t;

    /* JADX INFO: renamed from: vf */
    public static Field f41259vf;

    /* JADX INFO: renamed from: vf */
    public static int m43961vf(View view) {
        return view.getLayoutDirection();
    }

    /* JADX INFO: renamed from: vf */
    public static void m43963vf(View view, Runnable runnable) {
        view.postOnAnimation(runnable);
    }

    /* JADX INFO: renamed from: vf */
    public static void m43964vf(View view, Runnable runnable, long j) {
        view.postOnAnimationDelayed(runnable, j);
    }

    /* JADX INFO: renamed from: vf */
    public static float m43960vf(ViewConfiguration viewConfiguration, Context context) {
        return viewConfiguration.getScaledHorizontalScrollFactor();
    }

    /* JADX INFO: renamed from: a */
    public static float m43950a(ViewConfiguration viewConfiguration, Context context) {
        return viewConfiguration.getScaledVerticalScrollFactor();
    }

    /* JADX INFO: renamed from: t */
    private static float m43958t(ViewConfiguration viewConfiguration, Context context) {
        if (f41255a != null) {
            try {
                return ((Integer) r0.invoke(viewConfiguration, new Object[0])).intValue();
            } catch (Exception unused) {
                C8826qa.m41136vf("ViewConfigCompat", "Could not find method getScaledScrollFactor() on ViewConfiguration");
            }
        }
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(R.attr.listPreferredItemHeight, typedValue, true)) {
            return typedValue.getDimension(context.getResources().getDisplayMetrics());
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: a */
    public static int m43951a(View view) {
        return view.getImportantForAccessibility();
    }

    /* JADX INFO: renamed from: vf */
    public static void m43962vf(View view, int i) {
        view.setImportantForAccessibility(i);
    }

    /* JADX INFO: renamed from: t */
    public static void m43959t(View view) {
        view.postInvalidateOnAnimation();
    }

    /* JADX INFO: renamed from: dt */
    public static int m43953dt(View view) {
        return view.getMinimumWidth();
    }

    /* JADX INFO: renamed from: i */
    public static int m43956i(View view) {
        return view.getMinimumHeight();
    }

    /* JADX INFO: renamed from: w */
    public static boolean m43966w(View view) {
        return view.hasTransientState();
    }

    /* JADX INFO: renamed from: mj */
    public static Display m43957mj(View view) {
        return view.getDisplay();
    }

    /* JADX INFO: renamed from: y */
    public static boolean m43967y(View view) {
        return view.isAttachedToWindow();
    }

    /* JADX INFO: renamed from: g */
    public static int m43955g(View view) {
        return view.getImportantForAutofill();
    }

    /* JADX INFO: renamed from: a */
    public static void m43952a(View view, int i) {
        view.setImportantForAutofill(i);
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m43965vf(MotionEvent motionEvent, int i) {
        return (motionEvent.getSource() & i) == i;
    }

    /* JADX INFO: renamed from: fo */
    public static void m43954fo(View view) {
        view.stopNestedScroll();
    }
}
