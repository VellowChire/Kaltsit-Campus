package com.ali.user.open.ucc.webview;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.ali.user.mobile.utils.UTConstans;
import com.ali.user.open.core.AliMemberSDK;
import com.ali.user.open.core.callback.CallbackManager;
import com.ali.user.open.core.config.ConfigManager;
import com.ali.user.open.core.config.WebViewOption;
import com.ali.user.open.core.context.KernelContext;
import com.ali.user.open.core.service.StatusBarService;
import com.ali.user.open.core.service.UserTrackerService;
import com.ali.user.open.core.trace.SDKLogger;
import com.ali.user.open.core.util.CommonUtils;
import com.ali.user.open.core.webview.IWebViewProxy;
import com.ali.user.open.core.webview.SystemWebViewProxy;
import com.ali.user.open.core.webview.WVUcWebViewProxy;
import com.ali.user.open.ucc.C3077R;
import com.ali.user.open.ucc.UccCallback;
import com.ali.user.open.ucc.model.UccParams;
import com.ali.user.open.ucc.util.UTHitConstants;
import com.ali.user.open.ucc.util.UTHitUtils;
import com.ali.user.open.ucc.util.UccConstants;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class WebViewDialogActivity extends UccWebViewActivity {
    public static final String TAG = "ucc.webdialog";
    private String page = "page_usercenterbind";

    @Override // com.ali.user.open.core.webview.BaseWebViewActivity
    public void setActionBar() {
    }

    @Override // com.ali.user.open.ucc.webview.UccWebViewActivity
    public void showTitleBar(Uri uri) {
    }

    @Override // com.ali.user.open.ucc.webview.UccWebViewActivity, com.ali.user.open.core.webview.BaseWebViewActivity
    public int getLayout() {
        if (AliMemberSDK.getService(StatusBarService.class) != null && ((StatusBarService) AliMemberSDK.getService(StatusBarService.class)).getWebDialogLayout() > 0) {
            return ((StatusBarService) AliMemberSDK.getService(StatusBarService.class)).getWebDialogLayout();
        }
        return C3077R.layout.member_sdk_ucc_dialog_layout;
    }

    @Override // com.ali.user.open.core.webview.BaseWebViewActivity
    public void initViews(Bundle bundle) {
        String stringExtra;
        setContentView(getLayout());
        setActionBar();
        this.memberWebView = createWebView();
        ((FrameLayout) findViewById(C3077R.id.ali_user_webview_container)).addView(this.memberWebView.getWebView(this), new FrameLayout.LayoutParams(-1, -1));
        try {
            stringExtra = getIntent().getStringExtra("url");
        } catch (Throwable th) {
            th.printStackTrace();
            stringExtra = "";
        }
        ImageView imageView = (ImageView) findViewById(C3077R.id.ali_ucc_close);
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.ali.user.open.ucc.webview.WebViewDialogActivity.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    WebViewDialogActivity.this.onBackHistory();
                }
            });
        }
        TextView textView = (TextView) findViewById(C3077R.id.ali_ucc_bind_title);
        if (!TextUtils.isEmpty(ConfigManager.getInstance().getBindTitle()) && textView != null) {
            textView.setText(ConfigManager.getInstance().getBindTitle());
        }
        SDKLogger.m1851d("ucc.webdialog", "onCreate url=" + stringExtra);
        if (KernelContext.checkServiceValid()) {
            if (!CommonUtils.isNetworkAvailable()) {
                CommonUtils.toast("member_sdk_network_not_available_message");
                return;
            }
            try {
                this.memberWebView.resumeTimers();
                this.memberWebView.onResume();
            } catch (Exception unused) {
            }
            loadUrl(stringExtra);
            return;
        }
        finish();
    }

    @Override // com.ali.user.open.core.webview.BaseWebViewActivity
    public IWebViewProxy createWebView() {
        if (ConfigManager.getInstance().getWebViewOption() == WebViewOption.UC) {
            if (checkWindVaneExist()) {
                return new WVUcWebViewProxy(this);
            }
            return new SystemWebViewProxy(this, "#25252B");
        }
        return new SystemWebViewProxy(this, "#25252B");
    }

    @Override // com.ali.user.open.ucc.webview.UccWebViewActivity, com.ali.user.open.core.webview.BaseWebViewActivity
    public void onBackHistory() {
        if (this.memberWebView.canGoBack() && (this.memberWebView.getUrl().contains("authorization-notice") || this.memberWebView.getUrl().contains("agreement"))) {
            this.memberWebView.goBack();
            return;
        }
        HashMap map = new HashMap();
        map.put(UTConstans.Args.UT_SPM, "a2h21.13789771.close.1");
        ((UserTrackerService) AliMemberSDK.getService(UserTrackerService.class)).sendControl(this.page, "close", "", map);
        UTHitUtils.send(UTHitConstants.PageUccBind, "UccBind_Cancel", this.mUccParams, new HashMap());
        UccCallback uccCallback = (UccCallback) CallbackManager.getCallback(Integer.valueOf(UccConstants.UCC_H5_CALLBACK_TYPE));
        if (uccCallback != null) {
            if (this.mUccParams == null) {
                this.mUccParams = new UccParams();
            }
            uccCallback.onFail(this.mUccParams.bindSite, 1403, getResources().getString(C3077R.string.member_sdk_cancel));
            CallbackManager.unregisterCallback(UccConstants.UCC_H5_CALLBACK_TYPE);
        }
        finish();
    }
}
