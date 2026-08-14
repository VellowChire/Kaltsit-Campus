package com.byazt.p817zn;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.app.ActivityOptions;
import android.app.KeyguardManager;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Outline;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.autonavi.amap.mapcore.AMapEngineUtils;
import com.byazt.kur.C8707vf;
import com.byazt.lrx.SSWebView;
import com.byazt.p271az.C7088k;
import com.byazt.p399gv.C8075y;
import com.byazt.p505ln.C8812g;
import com.byazt.p505ln.C8826qa;
import com.byazt.p542nh.InterfaceC9139dt;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9420y;
import com.byazt.p610qo.C9619dt;
import com.byazt.p634rp.InterfaceC9811ju;
import com.byazt.p634rp.InterfaceC9823s;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.bytedance.pangle.annotations.ForbidWrapParam;
import com.taobao.accs.net.JobHeartBeatMgt;
import com.taobao.android.weex_framework.util.AtomString;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.zn.ab */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 104, 1722})
public class C11112ab {

    /* JADX INFO: renamed from: a */
    public static volatile float f50944a = -1.0f;

    /* JADX INFO: renamed from: dt */
    public static volatile float f50945dt = -1.0f;

    /* JADX INFO: renamed from: i */
    public static volatile int f50946i = -1;

    /* JADX INFO: renamed from: mj */
    public static int f50947mj = 13;

    /* JADX INFO: renamed from: t */
    public static volatile int f50948t = -1;

    /* JADX INFO: renamed from: vf */
    public static volatile int f50949vf = -1;

    /* JADX INFO: renamed from: w */
    public static volatile int f50950w = -1;

    /* JADX INFO: renamed from: y */
    public static float f50951y;

    /* JADX INFO: renamed from: com.byazt.zn.ab$vf */
    public interface vf {
        /* JADX INFO: renamed from: vf */
        void mo29586vf(View view);
    }

    /* JADX INFO: renamed from: a */
    public static int m54225a(float f, float f2) {
        if (f <= 0.0f) {
            f = 1.0f;
        }
        return (int) ((f2 / f) + 0.5f);
    }

    /* JADX INFO: renamed from: a */
    private static boolean m54231a(int i) {
        return i == 0 || i == 8 || i == 4;
    }

    /* JADX INFO: renamed from: vf */
    public static int m54262vf(float f, float f2) {
        return (int) ((f2 * f) + 0.5f);
    }

    /* JADX INFO: renamed from: mj */
    private static boolean m54254mj() {
        return f50944a < 0.0f || f50948t < 0 || f50945dt < 0.0f || f50946i < 0 || f50950w < 0;
    }

    /* JADX INFO: renamed from: qa */
    private static float m54255qa(Context context) {
        if (context == null) {
            context = C9390c.getContext();
        }
        return context.getResources().getDisplayMetrics().density;
    }

    /* JADX INFO: renamed from: vf */
    public static void m54267vf(Context context) {
        Resources resources;
        if (context == null) {
            context = C9390c.getContext();
        }
        if (context == null || (resources = context.getResources()) == null) {
            return;
        }
        if (m54254mj()) {
            DisplayMetrics displayMetrics = resources.getDisplayMetrics();
            f50944a = displayMetrics.density;
            f50948t = displayMetrics.densityDpi;
            f50945dt = displayMetrics.scaledDensity;
            f50946i = displayMetrics.widthPixels;
            f50950w = displayMetrics.heightPixels;
        }
        if (resources.getConfiguration() != null) {
            if (resources.getConfiguration().orientation == 1) {
                if (f50946i > f50950w) {
                    int i = f50946i;
                    f50946i = f50950w;
                    f50950w = i;
                    return;
                }
                return;
            }
            if (f50946i < f50950w) {
                int i2 = f50946i;
                f50946i = f50950w;
                f50950w = i2;
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public static float m54261vf(Context context, float f) {
        m54267vf(context);
        return TypedValue.applyDimension(2, f, context.getResources().getDisplayMetrics());
    }

    /* JADX INFO: renamed from: a */
    public static int m54226a(Context context, float f) {
        m54267vf(context);
        float fM54251mj = m54251mj(context);
        if (fM54251mj <= 0.0f) {
            fM54251mj = 1.0f;
        }
        return (int) ((f / fM54251mj) + 0.5f);
    }

    /* JADX INFO: renamed from: t */
    public static int m54256t(Context context, float f) {
        m54267vf(context);
        return (int) ((f * m54255qa(context)) + 0.5f);
    }

    /* JADX INFO: renamed from: dt */
    public static int m54235dt(Context context, float f) {
        m54267vf(context);
        float fM54255qa = m54255qa(context);
        if (fM54255qa <= 0.0f) {
            fM54255qa = 1.0f;
        }
        return (int) ((f / fM54255qa) + 0.5f);
    }

    /* JADX INFO: renamed from: a */
    public static int[] m54232a(Context context) {
        WindowManager windowManager = null;
        if (context == null) {
            return null;
        }
        try {
            windowManager = (WindowManager) context.getSystemService(AtomString.ATOM_EXT_window);
        } catch (Exception unused) {
        }
        int[] iArr = new int[2];
        if (windowManager != null) {
            try {
                if (Build.VERSION.SDK_INT >= 30) {
                    Rect bounds = windowManager.getCurrentWindowMetrics().getBounds();
                    iArr[0] = bounds.width();
                    iArr[1] = bounds.height();
                } else {
                    DisplayMetrics displayMetrics = new DisplayMetrics();
                    windowManager.getDefaultDisplay().getMetrics(displayMetrics);
                    iArr[0] = displayMetrics.widthPixels;
                    iArr[1] = displayMetrics.heightPixels;
                }
            } catch (Throwable unused2) {
            }
        }
        if (iArr[0] <= 0 || iArr[1] <= 0) {
            DisplayMetrics displayMetrics2 = context.getResources().getDisplayMetrics();
            iArr[0] = displayMetrics2.widthPixels;
            iArr[1] = displayMetrics2.heightPixels;
        }
        return iArr;
    }

    /* JADX INFO: renamed from: t */
    public static int[] m54259t(Context context) {
        m54267vf(context);
        return new int[]{f50946i, f50950w};
    }

    /* JADX INFO: renamed from: dt */
    public static int m54234dt(Context context) {
        m54267vf(context);
        return f50946i;
    }

    /* JADX INFO: renamed from: i */
    public static int m54244i(Context context) {
        m54267vf(context);
        return f50950w;
    }

    /* JADX INFO: renamed from: w */
    public static float m54288w(Context context) {
        m54267vf(context);
        return f50944a;
    }

    /* JADX INFO: renamed from: mj */
    public static float m54251mj(Context context) {
        m54267vf(context);
        return f50945dt;
    }

    /* JADX INFO: renamed from: vf */
    public static void m54271vf(View view, int i, int i2, int i3, int i4) {
        Rect rect = new Rect();
        view.getHitRect(rect);
        rect.top -= i;
        rect.bottom += i2;
        rect.left -= i3;
        rect.right += i4;
        ((View) view.getParent()).setTouchDelegate(new C8812g(rect, view));
    }

    /* JADX INFO: renamed from: vf */
    public static int[] m54287vf(View view) {
        if (view == null || view.getVisibility() != 0) {
            return null;
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        return iArr;
    }

    /* JADX INFO: renamed from: a */
    public static int[] m54233a(View view) {
        if (view == null) {
            return null;
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        return iArr;
    }

    /* JADX INFO: renamed from: t */
    public static int[] m54260t(View view) {
        if (view != null) {
            return new int[]{view.getWidth(), view.getHeight()};
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public static void m54270vf(View view, int i) {
        if (view == null || view.getVisibility() == i || !m54231a(i)) {
            return;
        }
        view.setVisibility(i);
    }

    /* JADX INFO: renamed from: vf */
    public static void m54269vf(View view, float f) {
        if (view == null) {
            return;
        }
        view.setAlpha(f);
    }

    /* JADX INFO: renamed from: dt */
    public static boolean m54238dt(View view) {
        return view != null && view.getVisibility() == 0;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m54286vf(SSWebView sSWebView) {
        if (sSWebView == null || !sSWebView.canGoBack()) {
            return false;
        }
        sSWebView.goBack();
        return true;
    }

    /* JADX INFO: renamed from: vf */
    public static void m54284vf(final InterfaceC9139dt interfaceC9139dt) {
        if (interfaceC9139dt == null) {
            return;
        }
        C8075y.m36205vf(new Runnable() { // from class: com.byazt.zn.ab.1
            @Override // java.lang.Runnable
            public void run() {
                WebSettings settings;
                WebView webView = interfaceC9139dt.getWebView();
                if (webView == null || (settings = webView.getSettings()) == null) {
                    return;
                }
                settings.setTextZoom(100);
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public static void m54282vf(TextView textView, CharSequence charSequence) {
        if (textView == null || TextUtils.isEmpty(charSequence)) {
            return;
        }
        textView.setText(charSequence);
    }

    /* JADX INFO: renamed from: a */
    public static void m54229a(View view, int i, int i2, int i3, int i4) {
        ViewGroup.LayoutParams layoutParams;
        if (view == null || (layoutParams = view.getLayoutParams()) == null || !(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return;
        }
        m54275vf(view, (ViewGroup.MarginLayoutParams) layoutParams, i, i2, i3, i4);
    }

    /* JADX INFO: renamed from: vf */
    private static void m54275vf(View view, ViewGroup.MarginLayoutParams marginLayoutParams, int i, int i2, int i3, int i4) {
        if (view == null || marginLayoutParams == null) {
            return;
        }
        if (marginLayoutParams.leftMargin == i && marginLayoutParams.topMargin == i2 && marginLayoutParams.rightMargin == i3 && marginLayoutParams.bottomMargin == i4) {
            return;
        }
        if (i != -3) {
            marginLayoutParams.leftMargin = i;
        }
        if (i2 != -3) {
            marginLayoutParams.topMargin = i2;
        }
        if (i3 != -3) {
            marginLayoutParams.rightMargin = i3;
        }
        if (i4 != -3) {
            marginLayoutParams.bottomMargin = i4;
        }
        view.setLayoutParams(marginLayoutParams);
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m54285vf() {
        try {
            return !((KeyguardManager) C9390c.getContext().getSystemService("keyguard")).inKeyguardRestrictedInputMode();
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static JSONObject m54265vf(JSONObject jSONObject, String str) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            if (!jSONObject.has("app_scene")) {
                jSONObject.put("app_scene", C9420y.m44864qa().m44954vf() ? 1 : 0);
            }
            if (!jSONObject.has("lock_scene")) {
                jSONObject.put("lock_scene", !m54285vf() ? 1 : 0);
            }
            if (str != null && !str.isEmpty() && !jSONObject.has("auto_show_check")) {
                jSONObject.put("auto_show_check", str);
            }
        } catch (Throwable th) {
            C8826qa.m41126t("addShowScene error " + th.toString());
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: i */
    public static void m54246i(final View view) {
        if (view == null) {
            return;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.byazt.zn.ab.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                C11112ab.m54270vf(view, 8);
                ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f).setDuration(0L).start();
            }
        });
        objectAnimatorOfFloat.setDuration(800L);
        objectAnimatorOfFloat.start();
    }

    /* JADX INFO: renamed from: w */
    public static void m54290w(View view) {
        if (view == null) {
            return;
        }
        m54270vf(view, 0);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.byazt.zn.ab.3
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                super.onAnimationEnd(animator);
            }
        });
        objectAnimatorOfFloat.setDuration(300L);
        objectAnimatorOfFloat.start();
    }

    /* JADX INFO: renamed from: y */
    public static int m54292y(Context context) {
        if (context == null) {
            context = C9390c.getContext();
        }
        Display defaultDisplay = ((WindowManager) context.getSystemService(AtomString.ATOM_EXT_window)).getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getRealMetrics(displayMetrics);
        return displayMetrics.heightPixels;
    }

    /* JADX INFO: renamed from: g */
    public static int m54241g(Context context) {
        if (context == null) {
            context = C9390c.getContext();
        }
        Display defaultDisplay = ((WindowManager) context.getSystemService(AtomString.ATOM_EXT_window)).getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getRealMetrics(displayMetrics);
        return displayMetrics.widthPixels;
    }

    /* JADX INFO: renamed from: fo */
    public static float m54239fo(Context context) {
        if (context == null) {
            context = C9390c.getContext();
        }
        try {
            if (context.getApplicationContext().getResources().getIdentifier("status_bar_height", "dimen", "android") > 0) {
                return context.getApplicationContext().getResources().getDimensionPixelSize(r1);
            }
            return 0.0f;
        } catch (Throwable th) {
            C8826qa.m41121a("TTUtils", "Get StatusBarHeight failed:" + th.getMessage());
            return 0.0f;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m54266vf(Activity activity) {
        if (activity == null) {
            return;
        }
        try {
            activity.getWindow().getDecorView().setSystemUiVisibility(3846);
            m54227a(activity);
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m54227a(Activity activity) {
        try {
            m54257t(activity);
            activity.getWindow().addFlags(AMapEngineUtils.HALF_MAX_P20_WIDTH);
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
    }

    /* JADX INFO: renamed from: t */
    public static void m54257t(Activity activity) {
        try {
            activity.getWindow().getDecorView().setSystemUiVisibility(JobHeartBeatMgt.HB_JOB_ID);
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
    }

    /* JADX INFO: renamed from: fo */
    private static boolean m54240fo(Activity activity) {
        try {
            if (activity.getWindow().getDecorView().getHeight() > 0 && activity.getWindow().getDecorView().getWidth() > 0) {
                if (m54292y((Context) activity) - activity.getWindow().getDecorView().getHeight() <= 0) {
                    return m54241g((Context) activity) - activity.getWindow().getDecorView().getWidth() > 0;
                }
                return true;
            }
        } catch (Exception unused) {
        }
        return false;
    }

    /* JADX INFO: renamed from: dt */
    public static boolean m54237dt(Activity activity) {
        return m54291w(activity) || m54263vf("ro.miui.notch") == 1 || m54296z((Context) activity) || m54249l(activity) || m54236dt() || m54247i() || m54240fo(activity) || m54248ju(activity);
    }

    /* JADX INFO: renamed from: i */
    public static void m54245i(@ForbidWrapParam Activity activity) {
        if (m54258t()) {
            return;
        }
        try {
            final WeakReference weakReference = new WeakReference(activity);
            activity.getWindow().getDecorView().post(new Runnable() { // from class: com.byazt.zn.ab.4
                @Override // java.lang.Runnable
                public void run() {
                    C8075y.m36204vf(new AbstractRunnableC10183mj("check_notch") { // from class: com.byazt.zn.ab.4.1
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                Activity activity2 = (Activity) weakReference.get();
                                if (activity2 != null && !C11112ab.m54258t()) {
                                    C11112ab.f50949vf = C11112ab.m54237dt(activity2) ? 1 : 0;
                                }
                            } catch (Throwable unused) {
                            }
                        }
                    });
                }
            });
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m54230a() {
        return f50949vf == 1 || f50949vf == -1;
    }

    /* JADX INFO: renamed from: t */
    public static boolean m54258t() {
        return f50949vf != -1;
    }

    /* JADX INFO: renamed from: vf */
    public static void m54274vf(View view, View view2) {
        if (view == null || view2 == null) {
            return;
        }
        try {
            if (Build.VERSION.SDK_INT >= 28 && f50951y == 0.0f) {
                WindowInsets rootWindowInsets = view.getRootWindowInsets();
                if ((rootWindowInsets != null ? rootWindowInsets.getDisplayCutout() : null) != null) {
                    f50951y = r3.getSafeInsetTop();
                }
            }
            if (f50951y == 0.0f) {
                return;
            }
            float fMax = Math.max(m54239fo(view2.getContext()), f50951y);
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            if (layoutParams instanceof FrameLayout.LayoutParams) {
                ((FrameLayout.LayoutParams) layoutParams).topMargin = (int) (r1.topMargin + fMax);
            }
            if (layoutParams instanceof RelativeLayout.LayoutParams) {
                ((RelativeLayout.LayoutParams) layoutParams).topMargin = (int) (r1.topMargin + fMax);
            }
            if (layoutParams instanceof LinearLayout.LayoutParams) {
                ((LinearLayout.LayoutParams) layoutParams).topMargin = (int) (r1.topMargin + fMax);
            }
            view2.setLayoutParams(layoutParams);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: w */
    public static boolean m54291w(Activity activity) {
        if (Build.VERSION.SDK_INT < 28) {
            return false;
        }
        try {
            WindowInsets rootWindowInsets = activity.getWindow().getDecorView().getRootWindowInsets();
            return (rootWindowInsets != null ? rootWindowInsets.getDisplayCutout() : null) != null;
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
            return false;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static int m54263vf(String str) {
        InterfaceC9823s interfaceC9823s;
        if (!C11137pw.m54590c() || (interfaceC9823s = (InterfaceC9823s) C9619dt.getService("system_info")) == null) {
            return 0;
        }
        return interfaceC9823s.getInt(str);
    }

    /* JADX INFO: renamed from: z */
    public static boolean m54296z(Context context) {
        try {
            Class<?> clsLoadClass = context.getClassLoader().loadClass("com.huawei.android.util.HwNotchSizeUtil");
            return ((Boolean) clsLoadClass.getMethod("hasNotchInScreen", new Class[0]).invoke(clsLoadClass, new Object[0])).booleanValue();
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: l */
    public static boolean m54249l(Context context) {
        try {
            if ("V1938CT".equals(((InterfaceC9811ju) C9619dt.getService("device_info_new")).getDeviceModel())) {
                return false;
            }
            Class<?> clsLoadClass = context.getClassLoader().loadClass("android.util.FtFeature");
            return ((Boolean) clsLoadClass.getMethod("isFeatureSupport", Integer.TYPE).invoke(clsLoadClass, 32)).booleanValue();
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: ju */
    public static boolean m54248ju(Context context) {
        String strM54513ju = C11136po.m54513ju("com.kllk.feature.screen.heteromorphism");
        if (context == null || context.getPackageManager() == null) {
            return false;
        }
        try {
            return context.getPackageManager().hasSystemFeature(strM54513ju);
        } catch (Throwable unused) {
            return true;
        }
    }

    /* JADX INFO: renamed from: dt */
    public static boolean m54236dt() {
        String deviceModel = ((InterfaceC9811ju) C9619dt.getService("device_info_new")).getDeviceModel();
        return deviceModel.equals("IN2010") || deviceModel.equals("IN2020") || deviceModel.equals("KB2000");
    }

    /* JADX INFO: renamed from: i */
    public static boolean m54247i() {
        return Build.MANUFACTURER.equals("samsung");
    }

    /* JADX INFO: renamed from: vf */
    public static void m54272vf(View view, View.OnClickListener onClickListener, String str) {
        if (view == null) {
            C8826qa.m41125dt("OnclickListener ", str + " is null , can not set OnClickListener !!!");
            return;
        }
        view.setOnClickListener(onClickListener);
    }

    /* JADX INFO: renamed from: vf */
    public static void m54273vf(View view, View.OnTouchListener onTouchListener, String str) {
        if (view == null) {
            C8826qa.m41125dt("OnTouchListener ", str + " is null , can not set OnTouchListener !!!");
            return;
        }
        view.setOnTouchListener(onTouchListener);
    }

    /* JADX INFO: renamed from: vf */
    public static void m54277vf(final View view, final vf vfVar) {
        if (view == null) {
            return;
        }
        view.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.byazt.zn.ab.5
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                view.getViewTreeObserver().removeGlobalOnLayoutListener(this);
                vf vfVar2 = vfVar;
                if (vfVar2 != null) {
                    vfVar2.mo29586vf(view);
                }
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public static void m54276vf(View view, final C7088k c7088k) {
        if (view == null || c7088k == null) {
            return;
        }
        view.setClickable(true);
        view.setFocusable(true);
        view.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.zn.ab.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                C11124i.m54369vf(C9390c.getContext(), c7088k);
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public static void m54283vf(TextView textView, String str, Context context) {
        if (textView == null || TextUtils.isEmpty(str) || context == null) {
            return;
        }
        textView.setText(str);
        textView.setTextSize(2, 8.0f);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor("#1F161823"));
        gradientDrawable.setCornerRadius(m54256t(context, 3.0f));
        textView.setBackgroundDrawable(gradientDrawable);
        textView.setTextColor(-1073741825);
        textView.setGravity(17);
        textView.setPadding(m54256t(context, 2.0f), m54256t(context, 3.0f), m54256t(context, 2.0f), m54256t(context, 3.0f));
    }

    /* JADX INFO: renamed from: vf */
    public static void m54280vf(TextView textView, C7088k c7088k) {
        if (textView == null || c7088k == null) {
            m54278vf(textView);
            return;
        }
        String strM28404te = c7088k.m28404te();
        if (TextUtils.isEmpty(strM28404te)) {
            m54278vf(textView);
            m54276vf((View) textView, c7088k);
        } else {
            m54283vf(textView, strM28404te, C9390c.getContext());
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m54281vf(TextView textView, C7088k c7088k, int i, int i2) {
        if (textView == null || c7088k == null) {
            m54279vf(textView, i, i2);
            return;
        }
        String strM28404te = c7088k.m28404te();
        if (TextUtils.isEmpty(strM28404te)) {
            m54279vf(textView, i, i2);
            m54276vf((View) textView, c7088k);
        } else {
            m54283vf(textView, strM28404te, C9390c.getContext());
        }
    }

    /* JADX INFO: renamed from: mj */
    public static Bitmap m54252mj(View view) {
        if (view == null) {
            return null;
        }
        view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        view.draw(canvas);
        canvas.save();
        return bitmapCreateBitmap;
    }

    /* JADX INFO: renamed from: vf */
    private static void m54278vf(TextView textView) {
        if (textView == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        layoutParams.width = m54256t(C9390c.getContext(), 32.0f);
        layoutParams.height = m54256t(C9390c.getContext(), 14.0f);
        textView.setLayoutParams(layoutParams);
    }

    /* JADX INFO: renamed from: vf */
    private static void m54279vf(TextView textView, int i, int i2) {
        if (i <= 0) {
            i = 32;
        }
        if (i2 <= 0) {
            i2 = 14;
        }
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        layoutParams.width = m54256t(C9390c.getContext(), i);
        layoutParams.height = m54256t(C9390c.getContext(), i2);
        textView.setLayoutParams(layoutParams);
    }

    /* JADX INFO: renamed from: mj */
    public static void m54253mj(Activity activity) {
        try {
            m54295z(activity);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: y */
    public static void m54293y(Activity activity) {
        try {
            Class<?> cls = null;
            for (Class<?> cls2 : Activity.class.getDeclaredClasses()) {
                if (cls2.getSimpleName().contains("TranslucentConversionListener")) {
                    cls = cls2;
                }
            }
            Method declaredMethod = Activity.class.getDeclaredMethod("convertToTranslucent", cls);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(activity, null);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: z */
    private static void m54295z(Activity activity) {
        Object objInvoke;
        try {
            Method declaredMethod = Activity.class.getDeclaredMethod("getActivityOptions", new Class[0]);
            declaredMethod.setAccessible(true);
            objInvoke = declaredMethod.invoke(activity, new Object[0]);
        } catch (Throwable unused) {
            objInvoke = null;
        }
        try {
            Class<?> cls = null;
            for (Class<?> cls2 : Activity.class.getDeclaredClasses()) {
                if (cls2.getSimpleName().startsWith("TranslucentConversionListener")) {
                    cls = cls2;
                }
            }
            Method declaredMethod2 = Activity.class.getDeclaredMethod("convertToTranslucent", cls, ActivityOptions.class);
            declaredMethod2.setAccessible(true);
            declaredMethod2.invoke(activity, null, objInvoke);
        } catch (Throwable unused2) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m54228a(View view, final float f) {
        if (view != null && f > 0.0f) {
            view.setOutlineProvider(new ViewOutlineProvider() { // from class: com.byazt.zn.ab.7
                @Override // android.view.ViewOutlineProvider
                public void getOutline(View view2, Outline outline) {
                    if (outline == null) {
                        return;
                    }
                    outline.setRoundRect(0, 0, view2.getWidth(), view2.getHeight(), f);
                }
            });
            view.setClipToOutline(true);
        }
    }

    @Deprecated
    /* JADX INFO: renamed from: vf */
    public static void m54268vf(Context context, String str, int i) {
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        Toast toast = new Toast(context);
        LinearLayout linearLayout = new LinearLayout(context);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(Color.parseColor("#CC000000"));
        gradientDrawable.setCornerRadius(C8707vf.m40352a().mo34860vf(context, 4.0f));
        linearLayout.setBackground(gradientDrawable);
        TextView textView = new TextView(context);
        textView.setClickable(false);
        textView.setFocusable(false);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        int iM54256t = m54256t(context, 20.0f);
        int iM54256t2 = m54256t(context, 11.0f);
        textView.setPadding(iM54256t, iM54256t2, iM54256t, iM54256t2);
        textView.setLayoutParams(layoutParams);
        textView.setTextColor(-1);
        textView.setTextSize(f50947mj);
        textView.setGravity(17);
        textView.setText(str);
        linearLayout.addView(textView);
        toast.setView(linearLayout);
        toast.setGravity(17, 0, 0);
        toast.setDuration(i);
        toast.show();
    }

    /* JADX INFO: renamed from: h */
    public static TextView m54243h(Context context) {
        if (context == null) {
            return null;
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(Color.parseColor("#CC000000"));
        gradientDrawable.setCornerRadius(C8707vf.m40352a().mo34860vf(context, 4.0f));
        TextView textView = new TextView(context);
        textView.setClickable(false);
        textView.setFocusable(false);
        textView.setBackground(gradientDrawable);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        layoutParams.topMargin = (int) (((double) m54244i(context)) * (-0.3d));
        int iM54256t = m54256t(context, 20.0f);
        int iM54256t2 = m54256t(context, 11.0f);
        textView.setPadding(iM54256t, iM54256t2, iM54256t, iM54256t2);
        textView.setLayoutParams(layoutParams);
        textView.setTextColor(-1);
        textView.setTextSize(f50947mj);
        textView.setGravity(17);
        return textView;
    }

    /* JADX INFO: renamed from: y */
    public static void m54294y(View view) {
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view);
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public static boolean m54242g(Activity activity) {
        return (activity.isFinishing() || activity.isDestroyed()) ? false : true;
    }

    /* JADX INFO: renamed from: lg */
    public static int m54250lg(Context context) {
        int identifier = context.getResources().getIdentifier("navigation_bar_height", "dimen", "android");
        if (identifier > 0) {
            return context.getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    /* JADX INFO: renamed from: vf */
    public static String m54264vf(int i) {
        if (i == 120) {
            return "ldpi";
        }
        if (i == 160) {
            return "mdpi";
        }
        if (i == 240) {
            return "hdpi";
        }
        if (i == 320) {
            return "xhdpi";
        }
        if (i == 480) {
            return "xxhdpi";
        }
        if (i != 640) {
            return "mdpi";
        }
        return "xxxhdpi";
    }

    /* JADX INFO: renamed from: w */
    public static String m54289w() {
        return m54264vf(((InterfaceC9811ju) C9619dt.getService("device_info_new")).getDisplayDpi());
    }
}
