package com.octopus.p1218ad;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Display;
import android.view.Menu;
import android.view.WindowManager;
import android.webkit.CookieSyncManager;
import com.octopus.p1218ad.internal.p1260c.C17233a;
import com.octopus.p1218ad.internal.p1260c.C17238f;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
public class AdActivity extends Activity {

    /* JADX INFO: renamed from: a */
    public static boolean f62255a = false;

    /* JADX INFO: renamed from: b */
    static Class<AdActivity> f62256b = AdActivity.class;

    /* JADX INFO: renamed from: c */
    private InterfaceC17073a f62257c;

    /* JADX INFO: renamed from: com.octopus.ad.AdActivity$a */
    public interface InterfaceC17073a {
        /* JADX INFO: renamed from: a */
        void mo73417a();

        /* JADX INFO: renamed from: b */
        void mo73418b();

        /* JADX INFO: renamed from: c */
        void mo73419c();

        /* JADX INFO: renamed from: d */
        void mo73420d();

        /* JADX INFO: renamed from: e */
        void mo73421e();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static Class<AdActivity> m73414a() {
        return f62256b;
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        String stringExtra = getIntent().getStringExtra("ACTIVITY_TYPE");
        if (TextUtils.isEmpty(stringExtra)) {
            C17238f.m75102e(C17238f.f63732a, C17238f.m75089a(C17080R.string.adactivity_no_type));
            finish();
        } else if ("INTERSTITIAL".equals(stringExtra)) {
            C17191e c17191e = new C17191e(this);
            this.f62257c = c17191e;
            c17191e.mo73417a();
        }
        CookieSyncManager.createInstance(this);
        CookieSyncManager cookieSyncManager = CookieSyncManager.getInstance();
        if (cookieSyncManager != null) {
            cookieSyncManager.startSync();
        }
    }

    @Override // android.app.Activity
    public void onPause() {
        InterfaceC17073a interfaceC17073a = this.f62257c;
        if (interfaceC17073a != null) {
            interfaceC17073a.mo73419c();
        }
        CookieSyncManager cookieSyncManager = CookieSyncManager.getInstance();
        if (cookieSyncManager != null) {
            cookieSyncManager.stopSync();
        }
        super.onPause();
    }

    @Override // android.app.Activity
    public void onResume() {
        InterfaceC17073a interfaceC17073a = this.f62257c;
        if (interfaceC17073a != null) {
            interfaceC17073a.mo73418b();
        }
        CookieSyncManager cookieSyncManager = CookieSyncManager.getInstance();
        if (cookieSyncManager != null) {
            cookieSyncManager.startSync();
        }
        super.onResume();
    }

    @Override // android.app.Activity
    public void onDestroy() {
        InterfaceC17073a interfaceC17073a = this.f62257c;
        if (interfaceC17073a != null) {
            interfaceC17073a.mo73420d();
            this.f62257c = null;
        }
        super.onDestroy();
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        InterfaceC17073a interfaceC17073a = this.f62257c;
        if (interfaceC17073a != null) {
            interfaceC17073a.mo73421e();
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m73415a(Activity activity, int i) {
        m73416b(activity, i);
    }

    @SuppressLint({"SourceLockedOrientationActivity"})
    /* JADX INFO: renamed from: b */
    private static void m73416b(Activity activity, int i) {
        String str = C17233a.m75046a().f63688k;
        Locale locale = Locale.US;
        String upperCase = str.toUpperCase(locale);
        boolean z = C17233a.m75046a().f63687j.toUpperCase(locale).equals("AMAZON") && (upperCase.equals("KFTT") || upperCase.equals("KFJWI") || upperCase.equals("KFJWA"));
        Display defaultDisplay = ((WindowManager) activity.getSystemService(AtomString.ATOM_EXT_window)).getDefaultDisplay();
        if (i == 1) {
            int rotation = defaultDisplay.getRotation();
            if (rotation == 1 || rotation == 2) {
                activity.setRequestedOrientation(9);
                return;
            } else {
                activity.setRequestedOrientation(1);
                return;
            }
        }
        if (i == 2) {
            int rotation2 = defaultDisplay.getRotation();
            if (z) {
                if (rotation2 == 0 || rotation2 == 1) {
                    activity.setRequestedOrientation(8);
                    return;
                } else {
                    activity.setRequestedOrientation(0);
                    return;
                }
            }
            if (rotation2 == 0 || rotation2 == 1) {
                activity.setRequestedOrientation(0);
            } else {
                activity.setRequestedOrientation(8);
            }
        }
    }
}
