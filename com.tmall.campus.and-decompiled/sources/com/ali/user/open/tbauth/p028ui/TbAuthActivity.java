package com.ali.user.open.tbauth.p028ui;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.ali.user.open.callback.LoginCallback;
import com.ali.user.open.core.context.KernelContext;
import com.ali.user.open.core.trace.SDKLogger;
import com.ali.user.open.tbauth.TbAuthComponent;
import com.ali.user.open.tbauth.TbAuthConstants;
import com.ali.user.open.tbauth.p028ui.context.CallbackContext;
import com.ali.user.open.tbauth.task.RpcPresenter;

/* JADX INFO: loaded from: classes2.dex */
public class TbAuthActivity extends Activity {
    public static final String TAG = "login.TbAuthActivity";
    LinearLayout hiddenLayout;

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LinearLayout linearLayout = new LinearLayout(this);
        this.hiddenLayout = linearLayout;
        linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        setContentView(this.hiddenLayout);
        if (KernelContext.applicationContext == null) {
            KernelContext.applicationContext = getApplicationContext();
        }
        this.hiddenLayout.setOnClickListener(new View.OnClickListener() { // from class: com.ali.user.open.tbauth.ui.TbAuthActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                SDKLogger.m1852e(TbAuthActivity.TAG, "click to destroy");
                TbAuthActivity.this.finish();
            }
        });
        this.hiddenLayout.setClickable(true);
        this.hiddenLayout.setLongClickable(true);
        if (!KernelContext.checkServiceValid()) {
            SDKLogger.m1851d(TAG, "static field null");
            finish();
        } else {
            CallbackContext.setActivity(this);
            SDKLogger.m1852e(TAG, "before mtop call showLogin");
            auth();
        }
    }

    public void auth() {
        int intExtra = getIntent().getIntExtra("login_type", 0);
        if (intExtra == 1) {
            RpcPresenter.loginByIVToken(this, getIntent().getIntExtra("site", 0), getIntent().getStringExtra("loginToken"), getIntent().getStringExtra("scene"), getIntent().getStringExtra(TbAuthConstants.H5_QUERY_STR), (LoginCallback) CallbackContext.loginCallback);
        } else if (intExtra != 4) {
            TbAuthComponent.INSTANCE.showLogin(this);
        }
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        if (KernelContext.checkServiceValid()) {
            return;
        }
        finish();
    }

    @Override // android.app.Activity
    public void onPause() {
        overridePendingTransition(0, 0);
        super.onPause();
    }

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        SDKLogger.m1851d(TAG, "onActivityResult requestCode = " + i + " resultCode=" + i2);
        if (!KernelContext.checkServiceValid()) {
            finish();
            return;
        }
        this.hiddenLayout.setClickable(true);
        this.hiddenLayout.setLongClickable(true);
        super.onActivityResult(i, i2, intent);
        if (CallbackContext.activity == null) {
            CallbackContext.setActivity(this);
        }
        CallbackContext.onActivityResult(i, i2, intent);
    }
}
