package com.alipay.sdk.app;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import com.alipay.sdk.p048m.p069k.C3718a;
import com.alipay.sdk.p048m.p069k.C3719b;
import com.alipay.sdk.p048m.p085s.C3770a;
import com.alipay.sdk.p048m.p087u.C3784l;
import com.baidu.mobads.sdk.internal.C5750cb;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class AlipayResultActivity extends Activity {

    /* JADX INFO: renamed from: a */
    public static final ConcurrentHashMap<String, InterfaceC3632a> f4846a = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: com.alipay.sdk.app.AlipayResultActivity$a */
    public interface InterfaceC3632a {
        /* JADX INFO: renamed from: a */
        void m2351a(int i, String str, String str2);
    }

    /* JADX INFO: renamed from: a */
    private void m2350a(String str, Bundle bundle) {
        InterfaceC3632a interfaceC3632aRemove = f4846a.remove(str);
        if (interfaceC3632aRemove == null) {
            return;
        }
        try {
            interfaceC3632aRemove.m2351a(bundle.getInt("endCode"), bundle.getString(C3784l.f5617b), bundle.getString("result"));
        } finally {
            finish();
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        Throwable th;
        super.onCreate(bundle);
        try {
            Intent intent = getIntent();
            try {
                String stringExtra = intent.getStringExtra("session");
                Bundle bundleExtra = intent.getBundleExtra("result");
                String stringExtra2 = intent.getStringExtra("scene");
                C3770a c3770aM2899a = C3770a.a.m2899a(stringExtra);
                if (c3770aM2899a == null) {
                    finish();
                    return;
                }
                C3718a.m2601a(c3770aM2899a, C3719b.f5131l, "BSPSession", stringExtra + "|" + SystemClock.elapsedRealtime());
                if (TextUtils.equals("mqpSchemePay", stringExtra2)) {
                    m2350a(stringExtra, bundleExtra);
                    return;
                }
                if ((TextUtils.isEmpty(stringExtra) || bundleExtra == null) && intent.getData() != null) {
                    try {
                        JSONObject jSONObject = new JSONObject(new String(Base64.decode(intent.getData().getQuery(), 2), "UTF-8"));
                        JSONObject jSONObject2 = jSONObject.getJSONObject("result");
                        stringExtra = jSONObject.getString("session");
                        C3718a.m2601a(c3770aM2899a, C3719b.f5131l, "BSPUriSession", stringExtra);
                        Bundle bundle2 = new Bundle();
                        try {
                            Iterator<String> itKeys = jSONObject2.keys();
                            while (itKeys.hasNext()) {
                                String next = itKeys.next();
                                bundle2.putString(next, jSONObject2.getString(next));
                            }
                            bundleExtra = bundle2;
                        } catch (Throwable th2) {
                            th = th2;
                            bundleExtra = bundle2;
                            C3718a.m2602a(c3770aM2899a, C3719b.f5131l, "BSPResEx", th);
                            C3718a.m2602a(c3770aM2899a, C3719b.f5131l, C3719b.f5146s0, th);
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
                if (TextUtils.isEmpty(stringExtra) || bundleExtra == null) {
                    C3718a.m2605b(this, c3770aM2899a, "", c3770aM2899a.f5528d);
                    finish();
                    return;
                }
                try {
                    C3718a.m2601a(c3770aM2899a, C3719b.f5131l, C3719b.f5114V, "" + SystemClock.elapsedRealtime());
                    C3718a.m2601a(c3770aM2899a, C3719b.f5131l, C3719b.f5115W, bundleExtra.getInt("endCode", -1) + "|" + bundleExtra.getString(C3784l.f5617b, "-"));
                    OpenAuthTask.m2366a(stringExtra, 9000, C5750cb.f21390k, bundleExtra);
                    C3718a.m2605b(this, c3770aM2899a, "", c3770aM2899a.f5528d);
                    finish();
                } catch (Throwable th4) {
                    C3718a.m2605b(this, c3770aM2899a, "", c3770aM2899a.f5528d);
                    finish();
                    throw th4;
                }
            } catch (Throwable th5) {
                C3718a.m2602a((C3770a) null, C3719b.f5131l, "BSPSerError", th5);
                C3718a.m2602a((C3770a) null, C3719b.f5131l, C3719b.f5144r0, th5);
                finish();
            }
        } catch (Throwable unused) {
            finish();
        }
    }
}
