package com.alibaba.android.intl.privacy.activity;

import android.R;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.appcompat.app.AppCompatActivity;
import com.alibaba.android.intl.privacy.HookUtil;
import com.alibaba.android.intl.privacy.PrivacyInterceptor;
import com.alibaba.android.intl.privacy.PrivacyUtil;
import com.alibaba.android.intl.privacy.interfaces.PrivacyDialogActionListener;
import com.alibaba.android.intl.privacy.interfaces.PrivacyDialogInterface;
import com.bytedance.sdk.openadsdk.TTAdConstant;

/* JADX INFO: loaded from: classes2.dex */
public abstract class PrivacyDialogActivity extends AppCompatActivity {
    public static String TAG = "PrivacyDialogActivity";
    public String oriClsName = null;
    public Intent oriIntent = null;

    public abstract PrivacyDialogInterface createPrivacyDialog();

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Log.d(TAG, "IsAgreePrivacy is " + PrivacyUtil.isNeedShowPrivacyDialog(getApplicationContext()));
        Intent intent = getIntent();
        if (intent != null) {
            this.oriClsName = HookUtil.getIntentOriClassName(intent);
            this.oriIntent = HookUtil.getIntentOriIntentData(intent);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        createPrivacyDialog().show(new PrivacyDialogActionListener() { // from class: com.alibaba.android.intl.privacy.activity.PrivacyDialogActivity.1
            @Override // com.alibaba.android.intl.privacy.interfaces.PrivacyDialogActionListener
            public void onAgreeAction() {
                PrivacyDialogActivity.this.restart();
            }

            @Override // com.alibaba.android.intl.privacy.interfaces.PrivacyDialogActionListener
            public void onDisAgreeAction() {
                PrivacyDialogActivity.this.quit();
            }
        });
    }

    public final void quit() {
        finish();
        System.exit(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void restart() {
        Intent intent;
        PrivacyUtil.agreePrivacy(getApplicationContext());
        if (!TextUtils.isEmpty(this.oriClsName) && (intent = this.oriIntent) != null && !intent.getAction().equalsIgnoreCase("android.intent.action.MAIN")) {
            startActivity(this.oriIntent);
        } else {
            Intent intent2 = new Intent(this, PrivacyInterceptor.getPrivacyControlImpl().getDefaultMainActivityClass());
            intent2.putExtras(this.oriIntent);
            intent2.addFlags(TTAdConstant.KEY_CLICK_AREA);
            intent2.addFlags(8388608);
            intent2.addFlags(268435456);
            intent2.setFlags(65536);
            startActivity(intent2);
        }
        finish();
        overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
    }
}
