package com.huawei.updatesdk.support.p886pm;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.huawei.updatesdk.fileprovider.UpdateSdkFileProvider;
import com.huawei.updatesdk.p860a.p861a.p863c.p864a.p865a.C12796a;
import com.huawei.updatesdk.p860a.p861a.p866d.p867h.C12806c;
import com.huawei.updatesdk.p860a.p869b.p871b.C12812b;
import com.huawei.updatesdk.p874b.p880d.C12838e;
import java.io.File;

/* JADX INFO: loaded from: classes5.dex */
public class PackageInstallerActivity extends Activity {
    /* JADX INFO: renamed from: a */
    private Intent m58039a(Context context, String str) {
        if (TextUtils.isEmpty(str) || str.contains("../") || str.contains("..") || str.contains("%00") || str.contains(".\\.\\") || str.contains("./")) {
            throw new IllegalArgumentException("getNomalInstallIntent: Not a standard path");
        }
        Intent intent = new Intent();
        intent.setAction("android.intent.action.INSTALL_PACKAGE");
        intent.addFlags(1);
        intent.setData(UpdateSdkFileProvider.getUriForFile(context, context.getApplicationContext().getPackageName() + UpdateSdkFileProvider.AUTHORITIES_SUFFIX, new File(str)));
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        return intent;
    }

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (1000 == i) {
            if (i2 == 0) {
                C12838e.m57847a(7, 0);
            } else {
                int iM57722a = intent != null ? C12812b.m57721a(intent).m57722a("android.intent.extra.INSTALL_RESULT", -10004) : -10004;
                if (iM57722a != 0 && iM57722a != 1) {
                    C12838e.m57847a(4, iM57722a);
                }
            }
        }
        finish();
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        String str;
        requestWindowFeature(1);
        C12806c.m57694d().m57707a(getWindow());
        super.onCreate(bundle);
        Intent intent = getIntent();
        if (intent == null) {
            finish();
            str = "PackageInstallerActivity error intent";
        } else {
            C12812b c12812bM57721a = C12812b.m57721a(intent);
            String strM57724a = c12812bM57721a.m57724a("install_path");
            String strM57724a2 = c12812bM57721a.m57724a("install_packagename");
            if (!TextUtils.isEmpty(strM57724a)) {
                try {
                    Intent intentM58039a = m58039a(this, strM57724a);
                    intentM58039a.putExtra("android.intent.extra.NOT_UNKNOWN_SOURCE", true);
                    intentM58039a.putExtra("android.intent.extra.RETURN_RESULT", true);
                    C12796a.m57643c("PackageInstallerActivity", " onCreate filePath:" + strM57724a + ",packageName:" + strM57724a2 + ",taskId:" + getTaskId());
                    startActivityForResult(intentM58039a, 1000);
                    return;
                } catch (Exception unused) {
                    C12796a.m57642b("PackageInstallerActivity", "can not start install action");
                    C12838e.m57847a(4, -2);
                    finish();
                    return;
                }
            }
            C12838e.m57847a(4, -3);
            finish();
            str = "PackageInstallerActivity can not find filePath.";
        }
        C12796a.m57642b("PackageInstallerActivity", str);
    }

    @Override // android.app.Activity
    public void onDestroy() {
        finishActivity(1000);
        super.onDestroy();
    }
}
