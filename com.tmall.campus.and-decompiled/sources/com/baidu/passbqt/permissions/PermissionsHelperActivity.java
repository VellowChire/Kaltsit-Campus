package com.baidu.passbqt.permissions;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.baidu.passbqt.common.Log;

/* JADX INFO: loaded from: classes2.dex */
public class PermissionsHelperActivity extends Activity {
    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        PassPermissions.m18898a().m18899b();
        PassPermissions.m18898a().m18900c();
        finish();
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (i != 8001) {
            return;
        }
        for (int i2 = 0; i2 < strArr.length; i2++) {
            if (iArr[i2] == 0) {
                Log.m18846b("PassPermissions", "Permission check result is permission granted");
            } else {
                throw null;
            }
        }
        throw null;
    }

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i != 8000) {
            return;
        }
        PassPermissions.m18898a();
        PassPermissions.m18898a().m18899b();
        throw null;
    }
}
