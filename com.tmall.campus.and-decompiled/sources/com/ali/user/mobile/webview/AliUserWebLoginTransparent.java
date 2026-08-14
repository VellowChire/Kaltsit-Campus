package com.ali.user.mobile.webview;

import com.ali.user.mobile.p025ui.C2956R;

/* JADX INFO: loaded from: classes.dex */
public class AliUserWebLoginTransparent extends WebViewActivity {
    @Override // com.ali.user.mobile.webview.WebViewActivity, com.ali.user.mobile.base.p020ui.BaseActivity
    public int getLayoutContent() {
        return C2956R.layout.aliuser_login_web_trans;
    }

    @Override // com.ali.user.mobile.webview.WebViewActivity, com.ali.user.mobile.base.p020ui.BaseActivity
    public void initViews() {
        super.initViews();
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }
    }
}
