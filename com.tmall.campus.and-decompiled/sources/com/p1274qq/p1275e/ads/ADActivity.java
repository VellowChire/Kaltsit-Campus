package com.p1274qq.p1275e.ads;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.p1274qq.p1275e.comm.managers.C17398a;
import com.p1274qq.p1275e.comm.managers.plugin.C17400a;
import com.p1274qq.p1275e.comm.p1276pi.ACTD;
import com.p1274qq.p1275e.comm.p1276pi.POFactory;
import com.p1274qq.p1275e.comm.util.GDTLogger;

/* JADX INFO: loaded from: classes6.dex */
public class ADActivity extends Activity {
    public static final String NOTCH_CONTAINER_TAG = "NOTCH_CONTAINER";

    /* JADX INFO: renamed from: a */
    protected ACTD f64596a;

    /* JADX INFO: renamed from: b */
    private FrameLayout f64597b;

    /* JADX INFO: renamed from: a */
    private void m76107a() {
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        linearLayout.setOrientation(1);
        super.setContentView(linearLayout);
        FrameLayout frameLayout = new FrameLayout(this);
        frameLayout.setTag(NOTCH_CONTAINER_TAG);
        frameLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        linearLayout.addView(frameLayout);
        this.f64597b = new FrameLayout(this);
        this.f64597b.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        linearLayout.addView(this.f64597b);
    }

    /* JADX INFO: renamed from: b */
    private void m76108b() {
        String string = null;
        try {
            POFactory pOFactory = C17398a.m76213b().m76218c().getPOFactory();
            if (pOFactory == null) {
                return;
            }
            Intent intent = getIntent();
            intent.setExtrasClassLoader(pOFactory.getClass().getClassLoader());
            Bundle extras = intent.getExtras();
            if (extras == null) {
                return;
            }
            string = extras.getString(ACTD.DELEGATE_NAME_KEY);
            String string2 = extras.getString("appid");
            if (TextUtils.isEmpty(string) || TextUtils.isEmpty(string2) || !C17398a.m76213b().m76219d()) {
                return;
            }
            ACTD activityDelegate = pOFactory.getActivityDelegate(string, this);
            this.f64596a = activityDelegate;
            if (activityDelegate == null) {
                GDTLogger.m76282e("创建 ADActivity Delegate " + string + " 失败");
            }
        } catch (Throwable th) {
            GDTLogger.m76283e("创建ADActivity Delegate" + string + "发生异常", th);
        }
    }

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        ACTD actd = this.f64596a;
        if (actd != null) {
            actd.onActivityResult(i, i2, intent);
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        ACTD actd = this.f64596a;
        if (actd != null) {
            actd.onBackPressed();
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ACTD actd = this.f64596a;
        if (actd != null) {
            actd.onConfigurationChanged(configuration);
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        m76108b();
        ACTD actd = this.f64596a;
        if (actd != null) {
            actd.onBeforeCreate(bundle);
        } else {
            try {
                finish();
            } catch (Throwable th) {
                GDTLogger.m76283e("ADActivity onCreate 发生异常", th);
            }
        }
        try {
            super.onCreate(bundle);
        } catch (Throwable th2) {
            C17400a.m76243a(th2, "ADActivity onCreate 发生异常");
            GDTLogger.m76283e("ADActivity onCreate 发生异常", th2);
        }
        ACTD actd2 = this.f64596a;
        if (actd2 != null) {
            actd2.onAfterCreate(bundle);
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ACTD actd = this.f64596a;
        if (actd != null) {
            actd.onDestroy();
        }
    }

    @Override // android.app.Activity
    public void onPause() {
        ACTD actd = this.f64596a;
        if (actd != null) {
            actd.onPause();
        }
        super.onPause();
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        ACTD actd = this.f64596a;
        if (actd != null) {
            actd.onResume();
        }
    }

    @Override // android.app.Activity
    public void onStop() {
        ACTD actd = this.f64596a;
        if (actd != null) {
            actd.onStop();
        }
        super.onStop();
    }

    @Override // android.app.Activity
    public void setContentView(int i) {
        m76107a();
        LayoutInflater.from(this).inflate(i, (ViewGroup) this.f64597b, true);
    }

    @Override // android.app.Activity
    public void setContentView(View view) {
        m76107a();
        this.f64597b.addView(view);
    }

    @Override // android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m76107a();
        this.f64597b.addView(view, layoutParams);
    }
}
