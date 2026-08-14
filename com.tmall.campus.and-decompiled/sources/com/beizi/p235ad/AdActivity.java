package com.beizi.p235ad;

import android.app.Activity;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Menu;
import android.webkit.CookieSyncManager;
import android.webkit.WebView;
import com.beizi.fusion.AbstractC6449nq;
import com.beizi.fusion.C6807z4;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes.dex */
public class AdActivity extends Activity {

    /* JADX INFO: renamed from: b */
    public static boolean f22078b = false;

    /* JADX INFO: renamed from: c */
    static Class f22079c = AdActivity.class;

    /* JADX INFO: renamed from: a */
    private InterfaceC5879b f22080a;

    /* JADX INFO: renamed from: com.beizi.ad.AdActivity$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class RunnableC5878a implements Runnable {
        public RunnableC5878a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i = 0;
            while (i != 3) {
                i++;
                if (AdActivity.f22078b) {
                    AdActivity.f22078b = false;
                    AdActivity.this.finish();
                    i = 3;
                }
                SystemClock.sleep(500L);
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.AdActivity$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public interface InterfaceC5879b {
        /* JADX INFO: renamed from: a */
        WebView mo18901a();

        /* JADX INFO: renamed from: b */
        void mo18902b();

        /* JADX INFO: renamed from: c */
        void mo18903c();

        void destroy();
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        InterfaceC5879b interfaceC5879b = this.f22080a;
        if (interfaceC5879b != null) {
            interfaceC5879b.mo18903c();
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            String stringExtra = getIntent().getStringExtra("ACTIVITY_TYPE");
            boolean booleanExtra = getIntent().getBooleanExtra("ACTIVITY_CAN_JUMP", false);
            boolean booleanExtra2 = getIntent().getBooleanExtra("ACTIVITY_CAN_DOWNLOAD", false);
            String stringExtra2 = getIntent().getStringExtra("deeplinkUrl");
            int intExtra = getIntent().getIntExtra("webDeepLink", 0);
            if (TextUtils.isEmpty(stringExtra)) {
                finish();
            } else if ("BROWSER".equals(stringExtra)) {
                C6807z4 c6807z4 = new C6807z4(this, booleanExtra, booleanExtra2, stringExtra2, intExtra);
                this.f22080a = c6807z4;
                c6807z4.mo18902b();
            } else if ("DOWNLOADBROWSER".equals(stringExtra)) {
                C6807z4 c6807z42 = new C6807z4(this, booleanExtra, booleanExtra2, stringExtra2, intExtra);
                this.f22080a = c6807z42;
                c6807z42.mo18902b();
                new Thread(new RunnableC5878a()).start();
            }
            CookieSyncManager.createInstance(this);
            CookieSyncManager cookieSyncManager = CookieSyncManager.getInstance();
            if (cookieSyncManager != null) {
                cookieSyncManager.startSync();
            }
        } catch (Exception unused) {
        }
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        return false;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        InterfaceC5879b interfaceC5879b = this.f22080a;
        if (interfaceC5879b != null) {
            interfaceC5879b.destroy();
        }
        super.onDestroy();
    }

    @Override // android.app.Activity
    public void onPause() {
        InterfaceC5879b interfaceC5879b = this.f22080a;
        if (interfaceC5879b != null) {
            AbstractC6449nq.m23447a(interfaceC5879b.mo18901a());
        }
        CookieSyncManager cookieSyncManager = CookieSyncManager.getInstance();
        if (cookieSyncManager != null) {
            cookieSyncManager.stopSync();
        }
        super.onPause();
    }

    @Override // android.app.Activity
    public void onResume() {
        InterfaceC5879b interfaceC5879b = this.f22080a;
        if (interfaceC5879b != null) {
            AbstractC6449nq.m23448b(interfaceC5879b.mo18901a());
        }
        CookieSyncManager cookieSyncManager = CookieSyncManager.getInstance();
        if (cookieSyncManager != null) {
            cookieSyncManager.startSync();
        }
        super.onResume();
    }
}
