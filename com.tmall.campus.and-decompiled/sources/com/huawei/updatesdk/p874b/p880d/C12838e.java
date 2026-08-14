package com.huawei.updatesdk.p874b.p880d;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.anythink.core.common.p157m.C4913q;
import com.huawei.updatesdk.p860a.p861a.p863c.p864a.p865a.C12796a;
import com.huawei.updatesdk.p860a.p869b.p871b.C12812b;
import com.huawei.updatesdk.p874b.p882f.C12847c;
import com.huawei.updatesdk.support.p886pm.PackageInstallerActivity;
import java.io.File;

/* JADX INFO: renamed from: com.huawei.updatesdk.b.d.e */
/* JADX INFO: loaded from: classes5.dex */
public class C12838e {
    /* JADX INFO: renamed from: a */
    public static void m57847a(int i, int i2) {
        Intent intent = new Intent();
        Bundle bundle = new Bundle();
        bundle.putInt("INSTALL_STATE", i);
        bundle.putInt("INSTALL_TYPE", i2);
        intent.putExtras(bundle);
        C12847c.m57870b().m57873c(C12812b.m57721a(intent));
    }

    /* JADX INFO: renamed from: a */
    public static void m57848a(Context context, String str, String str2) {
        m57847a(3, 1);
        File file = new File(str);
        if (!file.exists() || !file.isFile() || file.length() <= 0) {
            C12796a.m57642b("InstallProcess", "system install failed,file not existed filePath:" + str);
            m57847a(4, -10003);
            return;
        }
        Intent intent = new Intent(context, (Class<?>) PackageInstallerActivity.class);
        intent.putExtra("install_path", str);
        intent.putExtra("install_packagename", str2);
        if (!(context instanceof Activity)) {
            intent.setFlags(402653184);
        }
        try {
            context.startActivity(intent);
        } catch (ActivityNotFoundException e) {
            m57847a(4, C4913q.f15308n);
            C12796a.m57641a("InstallProcess", " can not start install !", e);
        }
    }
}
