package com.alipay.sdk.app;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import com.alipay.sdk.p048m.p067j.C3713b;
import com.alipay.sdk.p048m.p069k.C3718a;
import com.alipay.sdk.p048m.p069k.C3719b;
import com.alipay.sdk.p048m.p085s.C3770a;
import java.util.concurrent.ConcurrentHashMap;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public class APayEntranceActivity extends Activity {

    /* JADX INFO: renamed from: d */
    public static final String f4838d = "ap_order_info";

    /* JADX INFO: renamed from: e */
    public static final String f4839e = "ap_target_packagename";

    /* JADX INFO: renamed from: f */
    public static final String f4840f = "ap_session";

    /* JADX INFO: renamed from: g */
    public static final String f4841g = "ap_local_info";

    /* JADX INFO: renamed from: h */
    public static final ConcurrentHashMap<String, InterfaceC3631a> f4842h = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: a */
    public String f4843a;

    /* JADX INFO: renamed from: b */
    public String f4844b;

    /* JADX INFO: renamed from: c */
    public C3770a f4845c;

    /* JADX INFO: renamed from: com.alipay.sdk.app.APayEntranceActivity$a */
    public interface InterfaceC3631a {
        /* JADX INFO: renamed from: a */
        void mo2349a(String str);
    }

    @Override // android.app.Activity
    public void finish() {
        String str = this.f4844b;
        C3718a.m2601a(this.f4845c, C3719b.f5131l, "BSAFinish", str + "|" + TextUtils.isEmpty(this.f4843a));
        if (TextUtils.isEmpty(this.f4843a)) {
            this.f4843a = C3713b.m2575a();
            C3770a c3770a = this.f4845c;
            if (c3770a != null) {
                c3770a.m2892b(true);
            }
        }
        if (str != null) {
            InterfaceC3631a interfaceC3631aRemove = f4842h.remove(str);
            if (interfaceC3631aRemove != null) {
                interfaceC3631aRemove.mo2349a(this.f4843a);
            } else {
                C3718a.m2606b(this.f4845c, "wr", "refNull", "session=" + str);
            }
        }
        try {
            super.finish();
        } catch (Throwable th) {
            C3718a.m2602a(this.f4845c, "wr", "APStartFinish", th);
        }
    }

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        C3718a.m2601a(this.f4845c, C3719b.f5131l, "BSAOnAR", this.f4844b + "|" + i + SymbolExpUtil.SYMBOL_COMMA + i2);
        if (i == 1000) {
            if (intent != null) {
                try {
                    this.f4843a = intent.getStringExtra("result");
                } catch (Throwable unused) {
                }
            }
            finish();
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            Bundle extras = getIntent().getExtras();
            if (extras == null) {
                finish();
                return;
            }
            String string = extras.getString(f4838d);
            String string2 = extras.getString(f4839e);
            this.f4844b = extras.getString(f4840f);
            String string3 = extras.getString(f4841g, "{}");
            if (!TextUtils.isEmpty(this.f4844b)) {
                C3770a c3770aM2899a = C3770a.a.m2899a(this.f4844b);
                this.f4845c = c3770aM2899a;
                C3718a.m2601a(c3770aM2899a, C3719b.f5131l, "BSAEntryCreate", this.f4844b + "|" + SystemClock.elapsedRealtime());
            }
            Intent intent = new Intent();
            intent.putExtra("order_info", string);
            intent.putExtra("localInfo", string3);
            intent.setClassName(string2, "com.alipay.android.app.flybird.ui.window.FlyBirdWindowActivity");
            try {
                startActivityForResult(intent, 1000);
            } catch (Throwable th) {
                C3718a.m2602a(this.f4845c, "wr", "APStartEx", th);
                finish();
            }
            if (this.f4845c != null) {
                Context applicationContext = getApplicationContext();
                C3770a c3770a = this.f4845c;
                C3718a.m2599a(applicationContext, c3770a, string, c3770a.f5528d);
                this.f4845c.m2890a(true);
            }
        } catch (Throwable unused) {
            finish();
        }
    }
}
