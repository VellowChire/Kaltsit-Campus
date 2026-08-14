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
import com.bytedance.sdk.openadsdk.TTAdConstant;

/* JADX INFO: loaded from: classes2.dex */
public abstract class PrivacyStartupActivity extends AppCompatActivity {
    public static String TAG = "PrivacyStartupActivity";
    public String oriClsName = null;
    public Intent oriIntent = null;

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        if (intent != null) {
            this.oriClsName = HookUtil.getIntentOriClassName(intent);
            this.oriIntent = HookUtil.getIntentOriIntentData(intent);
        }
        if (PrivacyUtil.isNeedShowPrivacyDialog(getApplicationContext())) {
            Log.d(TAG, "just redirect to PrivacyActivity");
            startActivity(HookUtil.wrapperIntent(new Intent(getBaseContext(), PrivacyInterceptor.getPrivacyControlImpl().getPrivacyDialogActivityClass()), getIntent()));
            finish();
            System.exit(0);
            return;
        }
        Log.d(TAG, "where am i? try restart!");
        restart();
    }

    private void restart() {
        Intent intent;
        if (!TextUtils.isEmpty(this.oriClsName) && (intent = this.oriIntent) != null && !intent.getAction().equalsIgnoreCase("android.intent.action.MAIN")) {
            startActivity(this.oriIntent);
        } else {
            Intent intent2 = new Intent(getBaseContext(), PrivacyInterceptor.getPrivacyControlImpl().getDefaultMainActivityClass());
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
