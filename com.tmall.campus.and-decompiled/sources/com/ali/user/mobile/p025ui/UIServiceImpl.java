package com.ali.user.mobile.p025ui;

import android.content.Context;
import android.text.TextUtils;
import com.ali.user.mobile.base.p020ui.BaseActivity;
import com.ali.user.mobile.service.UIService;
import com.ali.user.mobile.webview.WebViewActivity;

/* JADX INFO: loaded from: classes.dex */
public class UIServiceImpl implements UIService {
    @Override // com.ali.user.mobile.service.UIService
    public boolean finishWebViewActivity(Context context) {
        if (!(context instanceof WebViewActivity)) {
            return false;
        }
        ((WebViewActivity) context).finish();
        return true;
    }

    @Override // com.ali.user.mobile.service.UIService
    public boolean isWebViewActivity(Context context) {
        return context instanceof WebViewActivity;
    }

    @Override // com.ali.user.mobile.service.UIService
    public void switchWebViewTitleBarRightButton(Context context, boolean z, String str) {
        if (context instanceof WebViewActivity) {
            WebViewActivity webViewActivity = (WebViewActivity) context;
            if (TextUtils.equals(str, "skip")) {
                webViewActivity.switchSkipMenu(z);
            } else {
                webViewActivity.switchHelpMenu(z, str);
            }
        }
    }

    @Override // com.ali.user.mobile.service.UIService
    public void setWebViewTitleBarVisibility(Context context, boolean z) {
        if (context instanceof WebViewActivity) {
            setVisible(z, (WebViewActivity) context);
        }
    }

    public void setVisible(boolean z, BaseActivity baseActivity) {
        if (baseActivity != null) {
            try {
                if (baseActivity.getSupportActionBar() != null) {
                    if (z) {
                        baseActivity.getSupportActionBar().show();
                    } else {
                        baseActivity.getSupportActionBar().hide();
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }
}
