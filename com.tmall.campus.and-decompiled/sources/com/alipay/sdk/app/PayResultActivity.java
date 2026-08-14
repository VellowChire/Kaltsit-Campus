package com.alipay.sdk.app;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import com.alipay.sdk.p048m.p067j.C3713b;
import com.alipay.sdk.p048m.p069k.C3718a;
import com.alipay.sdk.p048m.p069k.C3719b;
import com.alipay.sdk.p048m.p085s.C3770a;
import com.alipay.sdk.p048m.p087u.C3777e;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class PayResultActivity extends Activity {

    /* JADX INFO: renamed from: b */
    public static final String f4873b = "{\"isLogin\":\"false\"}";

    /* JADX INFO: renamed from: c */
    public static final HashMap<String, Object> f4874c = new HashMap<>();

    /* JADX INFO: renamed from: d */
    public static final String f4875d = "hk.alipay.wallet";

    /* JADX INFO: renamed from: e */
    public static final String f4876e = "phonecashier.pay.hash";

    /* JADX INFO: renamed from: f */
    public static final String f4877f = "orderSuffix";

    /* JADX INFO: renamed from: g */
    public static final String f4878g = "externalPkgName";

    /* JADX INFO: renamed from: h */
    public static final String f4879h = "phonecashier.pay.result";

    /* JADX INFO: renamed from: i */
    public static final String f4880i = "phonecashier.pay.resultOrderHash";

    /* JADX INFO: renamed from: a */
    public C3770a f4881a = null;

    /* JADX INFO: renamed from: com.alipay.sdk.app.PayResultActivity$a */
    public static class RunnableC3636a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Activity f4882a;

        public RunnableC3636a(Activity activity) {
            this.f4882a = activity;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f4882a.finish();
        }
    }

    /* JADX INFO: renamed from: com.alipay.sdk.app.PayResultActivity$b */
    public static final class C3637b {

        /* JADX INFO: renamed from: a */
        public static volatile String f4883a;

        /* JADX INFO: renamed from: b */
        public static volatile String f4884b;
    }

    /* JADX INFO: renamed from: a */
    public static void m2369a(Activity activity, String str, String str2, String str3) {
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            return;
        }
        Intent intent = new Intent();
        try {
            intent.setPackage("hk.alipay.wallet");
            intent.setData(Uri.parse("alipayhk://platformapi/startApp?appId=20000125&schemePaySession=" + URLEncoder.encode(str, "UTF-8") + "&orderSuffix=" + URLEncoder.encode(str2, "UTF-8") + "&packageName=" + URLEncoder.encode(str3, "UTF-8") + "&externalPkgName=" + URLEncoder.encode(str3, "UTF-8")));
        } catch (UnsupportedEncodingException e) {
            C3777e.m2955a(e);
        }
        if (activity != null) {
            try {
                activity.startActivity(intent);
            } catch (Throwable unused) {
                activity.finish();
            }
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            Intent intent = getIntent();
            if (!TextUtils.isEmpty(intent.getStringExtra(f4877f))) {
                C3637b.f4883a = intent.getStringExtra(f4876e);
                String stringExtra = intent.getStringExtra(f4877f);
                String stringExtra2 = intent.getStringExtra(f4878g);
                C3770a c3770aM2898a = C3770a.a.m2898a(intent);
                this.f4881a = c3770aM2898a;
                if (c3770aM2898a == null) {
                    finish();
                }
                m2369a(this, C3637b.f4883a, stringExtra, stringExtra2);
                m2368a(this, 300);
                return;
            }
            if (this.f4881a == null) {
                finish();
            }
            String stringExtra3 = intent.getStringExtra(f4879h);
            int intExtra = intent.getIntExtra(f4880i, 0);
            if (intExtra != 0 && TextUtils.equals(C3637b.f4883a, String.valueOf(intExtra))) {
                if (TextUtils.isEmpty(stringExtra3)) {
                    m2370a(C3637b.f4883a);
                } else {
                    m2371a(stringExtra3, C3637b.f4883a);
                }
                C3637b.f4883a = "";
                m2368a(this, 300);
                return;
            }
            C3718a.m2606b(this.f4881a, C3719b.f5131l, C3719b.f5132l0, "Expected " + C3637b.f4883a + ", got " + intExtra);
            m2370a(C3637b.f4883a);
            m2368a(this, 300);
        } catch (Throwable unused) {
            finish();
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m2370a(String str) {
        C3637b.f4884b = C3713b.m2575a();
        m2372a(f4874c, str);
    }

    /* JADX INFO: renamed from: a */
    public static void m2371a(String str, String str2) {
        C3637b.f4884b = str;
        m2372a(f4874c, str2);
    }

    /* JADX INFO: renamed from: a */
    public static void m2368a(Activity activity, int i) {
        new Handler().postDelayed(new RunnableC3636a(activity), i);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m2372a(HashMap<String, Object> map, String str) {
        Object obj;
        if (map == null || str == null || (obj = map.get(str)) == null) {
            return false;
        }
        synchronized (obj) {
            obj.notifyAll();
        }
        return true;
    }
}
