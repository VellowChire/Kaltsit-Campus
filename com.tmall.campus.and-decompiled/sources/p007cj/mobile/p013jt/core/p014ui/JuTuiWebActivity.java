package p007cj.mobile.p013jt.core.p014ui;

import android.app.Activity;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import java.lang.reflect.Field;
import java.util.HashMap;
import p007cj.mobile.p013jt.common.log.C2168a;
import p007cj.mobile.p013jt.common.utils.C2296a;
import p007cj.mobile.p013jt.common.utils.C2313f1;

/* JADX INFO: loaded from: classes.dex */
public class JuTuiWebActivity extends Activity implements View.OnClickListener, InterfaceC2552c, InterfaceC2556g {

    /* JADX INFO: renamed from: j */
    public static final HashMap f3918j = new HashMap();

    /* JADX INFO: renamed from: k */
    public static final Object f3919k = new Object();

    /* JADX INFO: renamed from: a */
    public FrameLayout f3920a;

    /* JADX INFO: renamed from: b */
    public ViewOnTouchListenerC2570i f3921b;

    /* JADX INFO: renamed from: c */
    public ProgressBar f3922c;

    /* JADX INFO: renamed from: d */
    public String f3923d;

    /* JADX INFO: renamed from: e */
    public String f3924e;

    /* JADX INFO: renamed from: f */
    public C2296a f3925f;

    /* JADX INFO: renamed from: g */
    public String f3926g;

    /* JADX INFO: renamed from: h */
    public boolean f3927h = false;

    /* JADX INFO: renamed from: i */
    public C2569h f3928i;

    /* JADX INFO: renamed from: a */
    public final void m1744a(String str, String str2) {
        ViewOnTouchListenerC2570i viewOnTouchListenerC2570i = new ViewOnTouchListenerC2570i(this);
        this.f3921b = viewOnTouchListenerC2570i;
        viewOnTouchListenerC2570i.setWebChromeClient(new C2553d(this));
        C2569h c2569h = new C2569h(this, this);
        this.f3928i = c2569h;
        c2569h.f4010c = true;
        this.f3921b.setWebViewClient(c2569h);
        this.f3920a.addView(this.f3921b, 0, new FrameLayout.LayoutParams(-1, -1));
        this.f3921b.setTag(str + "_" + str2);
        this.f3921b.loadUrl(this.f3923d);
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        ViewOnTouchListenerC2570i viewOnTouchListenerC2570i = this.f3921b;
        if (viewOnTouchListenerC2570i == null || !viewOnTouchListenerC2570i.canGoBack()) {
            m1742a();
        } else {
            this.f3921b.goBack();
        }
        super.onBackPressed();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == 10003) {
            onBackPressed();
        } else {
            m1742a();
        }
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(new C2554e(this));
        C2313f1.m1481a();
        String stringExtra = getIntent().getStringExtra("callbackKey");
        this.f3926g = stringExtra;
        if (stringExtra != null) {
            synchronized (f3919k) {
                try {
                    C2555f c2555f = (C2555f) f3918j.remove(this.f3926g);
                    if (c2555f != null) {
                        this.f3925f = c2555f.f3937a;
                    }
                } finally {
                }
            }
        }
        this.f3923d = getIntent().getStringExtra("webUrl");
        String stringExtra2 = getIntent().getStringExtra("adType");
        String stringExtra3 = getIntent().getStringExtra("slotId");
        this.f3924e = getIntent().getStringExtra("replacePkg");
        this.f3922c = (ProgressBar) findViewById(10002);
        this.f3920a = (FrameLayout) findViewById(10006);
        try {
            m1744a(stringExtra2, stringExtra3);
        } catch (Exception e) {
            C2168a.m1338b("Error initializing browser: " + e.getMessage());
        }
        findViewById(10003).setOnClickListener(this);
        findViewById(10007).setOnClickListener(this);
        findViewById(10004).setOnClickListener(this);
        if (isFinishing()) {
            Log.w("JuTuiStatusBarUtil", "Activity is null or finishing, skip setStatusBarMode");
            return;
        }
        if ("Xiaomi".equalsIgnoreCase(Build.MANUFACTURER)) {
            try {
                Class<?> cls = Class.forName("android.view.MiuiWindowManager$LayoutParams");
                int i = cls.getField("EXTRA_FLAG_STATUS_BAR_DARK_MODE").getInt(cls);
                Class<?> cls2 = getWindow().getClass();
                Class<?> cls3 = Integer.TYPE;
                cls2.getMethod("setExtraFlags", cls3, cls3).invoke(getWindow(), Integer.valueOf(i), Integer.valueOf(i));
            } catch (Exception e2) {
                Log.w("JuTuiStatusBarUtil", "Set MIUI dark mode failed: " + e2.getMessage());
            }
        }
        if ("Meizu".equalsIgnoreCase(Build.MANUFACTURER)) {
            try {
                WindowManager.LayoutParams attributes = getWindow().getAttributes();
                Field declaredField = WindowManager.LayoutParams.class.getDeclaredField("MEIZU_FLAG_DARK_STATUS_BAR_ICON");
                Field declaredField2 = WindowManager.LayoutParams.class.getDeclaredField("meizuFlags");
                declaredField.setAccessible(true);
                declaredField2.setAccessible(true);
                declaredField2.setInt(attributes, declaredField.getInt(null) | declaredField2.getInt(attributes));
                getWindow().setAttributes(attributes);
            } catch (Exception e3) {
                Log.w("JuTuiStatusBarUtil", "Set Flyme dark mode failed: " + e3.getMessage());
            }
        }
        getWindow().getDecorView().setSystemUiVisibility(8192);
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        this.f3925f = null;
        if (this.f3926g != null) {
            synchronized (f3919k) {
                f3918j.remove(this.f3926g);
            }
        }
        C2569h c2569h = this.f3928i;
        if (c2569h != null) {
            c2569h.f4011d.clear();
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 4 && keyEvent.getAction() == 0) {
            ViewOnTouchListenerC2570i viewOnTouchListenerC2570i = this.f3921b;
            if (viewOnTouchListenerC2570i != null && viewOnTouchListenerC2570i.canGoBack()) {
                this.f3921b.goBack();
                return false;
            }
            m1742a();
        }
        return false;
    }

    @Override // android.app.Activity
    public final void onPause() {
        try {
            ViewOnTouchListenerC2570i viewOnTouchListenerC2570i = this.f3921b;
            if (viewOnTouchListenerC2570i != null) {
                viewOnTouchListenerC2570i.onPause();
                this.f3921b.pauseTimers();
            }
        } catch (Exception e) {
            C2168a.m1338b("Error in onPause: " + e.getMessage());
        }
        super.onPause();
    }

    @Override // android.view.Window.Callback
    public final void onPointerCaptureChanged(boolean z) {
        super.onPointerCaptureChanged(z);
    }

    @Override // android.app.Activity
    public final void onResume() {
        try {
            ViewOnTouchListenerC2570i viewOnTouchListenerC2570i = this.f3921b;
            if (viewOnTouchListenerC2570i != null) {
                viewOnTouchListenerC2570i.onResume();
                this.f3921b.resumeTimers();
            }
        } catch (Exception e) {
            C2168a.m1338b("Error in onResume: " + e.getMessage());
        }
        super.onResume();
    }

    /* JADX INFO: renamed from: a */
    public final void m1742a() {
        try {
            try {
                ViewOnTouchListenerC2570i viewOnTouchListenerC2570i = this.f3921b;
                if (viewOnTouchListenerC2570i != null) {
                    this.f3920a.removeView(viewOnTouchListenerC2570i);
                    this.f3921b.getSettings().setJavaScriptEnabled(false);
                    this.f3921b.stopLoading();
                    this.f3921b.removeAllViews();
                    this.f3921b.clearHistory();
                    this.f3921b.clearCache(true);
                    this.f3921b.freeMemory();
                    this.f3921b.destroy();
                    this.f3921b = null;
                }
            } catch (Exception e) {
                C2168a.m1338b("Error cleaning webView: " + e.getMessage());
            }
            C2296a c2296a = this.f3925f;
            if (c2296a != null && !this.f3927h) {
                this.f3927h = true;
                try {
                    c2296a.m1462a();
                } catch (Exception e2) {
                    C2168a.m1338b("LandingPageCallback error: " + e2.getMessage());
                }
            }
            this.f3920a.removeAllViews();
            finish();
        } finally {
            try {
            } finally {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m1743a(int i, boolean z, boolean z2) {
        ProgressBar progressBar = this.f3922c;
        if (progressBar != null) {
            if (z) {
                progressBar.setVisibility(0);
            }
            if (z2 || i == 100) {
                this.f3922c.setVisibility(8);
            }
            this.f3922c.setProgress(i);
        }
    }
}
