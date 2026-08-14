package com.ubix.ssp.open.comm;

import android.app.Activity;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.text.TextUtils;
import com.ubix.ssp.p1504ad.p1508d.C23158b;
import com.ubix.ssp.p1504ad.p1509e.p1510n.C23182a;
import com.ubix.ssp.p1504ad.p1509e.p1510n.C23183b;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1527a.C23241a;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23322m;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23329t;
import java.io.File;
import mtopsdk.common.util.SymbolExpUtil;
import p007cj.mobile.p015wm.permission.androidsupport.FileProvider;

/* JADX INFO: loaded from: classes7.dex */
public class AdActivity extends Activity {
    public static final String INSTALL_ACTION = "YW5kcm9pZC5pbnRlbnQuYWN0aW9uLlBBQ0tBR0VfQURERUQ=";
    private C23182a apkBr;
    private String packageName;

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        try {
            if (i2 != -1) {
                C23329t.m80216b("未能安装" + i2 + SymbolExpUtil.SYMBOL_COLON + i);
            } else if (!TextUtils.isEmpty(this.packageName) && C23183b.f72212b.get(this.packageName) != null) {
                C23241a c23241a = C23183b.f72212b.get(this.packageName);
                C23183b.f72212b.remove(this.packageName);
                C23183b.m79260b().mo79266a(this, this.packageName, c23241a);
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            Bundle extras = getIntent().getExtras();
            if (extras.getBoolean("dance", false)) {
                finish();
                return;
            }
            String string = extras.getString(FileProvider.ATTR_PATH);
            this.packageName = extras.getString("pkg");
            Intent intent = new Intent("android.intent.action.INSTALL_PACKAGE");
            intent.addFlags(1);
            intent.putExtra("android.intent.extra.RETURN_RESULT", true);
            intent.setData(UBiXFileProvider.getUriForFile(this, getPackageName() + ".UBiXFileProvider", new File(string)));
            startActivityForResult(intent, 1567);
            if (C23158b.f71803v) {
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction(new String(C23322m.m80127a().m80131a(INSTALL_ACTION)));
                intentFilter.addDataScheme("package");
                C23182a c23182a = new C23182a(this.packageName);
                this.apkBr = c23182a;
                registerReceiver(c23182a, intentFilter);
            }
        } catch (Throwable th) {
            th.printStackTrace();
            finish();
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        try {
            C23182a c23182a = this.apkBr;
            if (c23182a != null) {
                unregisterReceiver(c23182a);
            }
        } catch (Exception unused) {
        }
    }
}
