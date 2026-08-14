package com.taobao.login4android.scan;

import android.content.Intent;
import android.os.Bundle;
import com.ali.user.mobile.common.api.AliUserLogin;
import com.ali.user.mobile.common.api.LoginApprearanceExtensions;
import com.ali.user.mobile.p025ui.C2956R;

/* JADX INFO: loaded from: classes6.dex */
public class QrScanTransparentActivity extends QrScanActivity {
    @Override // com.ali.user.mobile.base.p020ui.BaseActivity
    public void setDefaultTheme() {
    }

    @Override // com.taobao.login4android.scan.QrScanActivity, com.ali.user.mobile.base.p020ui.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.activityIsTranslucent = true;
        super.onCreate(bundle);
    }

    @Override // com.taobao.login4android.scan.QrScanActivity, com.ali.user.mobile.base.p020ui.BaseActivity
    public int getLayoutContent() {
        return C2956R.layout.user_scan_transparent_activity;
    }

    @Override // com.taobao.login4android.scan.QrScanActivity
    public void openFragmentById(Intent intent) {
        LoginApprearanceExtensions loginApprearanceExtensions = AliUserLogin.mAppreanceExtentions;
        if (intent.getData() != null && intent.getData().toString().contains("youku://passport/qrlogin")) {
            openYoukuConfirm(intent, loginApprearanceExtensions);
        } else {
            openConfirm(intent, loginApprearanceExtensions);
        }
    }
}
