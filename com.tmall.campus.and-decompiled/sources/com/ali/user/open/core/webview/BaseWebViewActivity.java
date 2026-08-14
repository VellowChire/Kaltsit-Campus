package com.ali.user.open.core.webview;

import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Bundle;
import android.taobao.windvane.WindVaneSDK;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.ali.user.mobile.utils.StringUtil;
import com.ali.user.open.core.AliMemberSDK;
import com.ali.user.open.core.C2991R;
import com.ali.user.open.core.config.ConfigManager;
import com.ali.user.open.core.config.WebViewOption;
import com.ali.user.open.core.context.KernelContext;
import com.ali.user.open.core.model.ResultCode;
import com.ali.user.open.core.service.UserTrackerService;
import com.ali.user.open.core.trace.SDKLogger;
import com.ali.user.open.core.util.CommonUtils;
import com.taobao.android.weex_framework.util.AtomString;

/* JADX INFO: loaded from: classes2.dex */
public class BaseWebViewActivity extends AppCompatActivity implements IWebViewClient {
    public static final String TAG = "BaseWebViewActivity";
    protected String CALLBACK = StringUtil.CALLBACK;
    protected boolean forceUcWebView;
    protected IWebViewProxy memberWebView;

    @Override // com.ali.user.open.core.webview.IWebViewClient
    public void onPageFinished(String str) {
    }

    @Override // com.ali.user.open.core.webview.IWebViewClient
    public void onPageStarted(String str) {
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        if ("true".equals(pipOrange())) {
            Display defaultDisplay = getWindowManager().getDefaultDisplay();
            int height = defaultDisplay.getHeight();
            int width = defaultDisplay.getWidth();
            String str = TAG;
            Log.e(str, "height=" + height + ",width=" + width);
            if (height > width) {
                WindowManager windowManager = (WindowManager) getSystemService(AtomString.ATOM_EXT_window);
                DisplayMetrics displayMetrics = new DisplayMetrics();
                windowManager.getDefaultDisplay().getMetrics(displayMetrics);
                int i = displayMetrics.widthPixels;
                int i2 = displayMetrics.heightPixels;
                Log.e(str, "height=" + i2 + ",width=" + i);
                float f = displayMetrics.density;
                int i3 = (int) (((float) i) / f);
                int i4 = (int) (((float) i2) / f);
                Log.e(str, "dp width=" + i3 + ",height=" + i4);
                Configuration configuration = getResources().getConfiguration();
                if (getResources().getConfiguration().orientation != 1) {
                    Log.e(str, "force portrait");
                    configuration.orientation = 1;
                    configuration.screenHeightDp = i4;
                    configuration.screenWidthDp = i3;
                    onConfigurationChanged(configuration);
                }
            }
        }
        super.onCreate(bundle);
        try {
            initParams(getIntent());
        } catch (Throwable th) {
            th.printStackTrace();
        }
        try {
            initViews(bundle);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        IWebViewProxy iWebViewProxy = this.memberWebView;
        if (iWebViewProxy == null || iWebViewProxy.getWebView(this) == null) {
            SDKLogger.m1852e(TAG, "init webview failed,finish");
            finish();
            return;
        }
        if (KernelContext.applicationContext == null) {
            KernelContext.applicationContext = getApplicationContext();
        }
        if (ConfigManager.getInstance().getWebViewOption() != WebViewOption.SYSTEM || this.memberWebView == null) {
            return;
        }
        if (AliMemberSDK.getService(UserTrackerService.class) != null) {
            ((UserTrackerService) AliMemberSDK.getService(UserTrackerService.class)).skipPage(this);
        }
        this.memberWebView.addBridgeObject("ALBBUserTrackJSBridge", new UserTrackBridge());
        this.memberWebView.addBridgeObject("aluWVJSBridge", new UserInfoBridge());
    }

    public String pipOrange() {
        return "true";
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        Uri data;
        super.onNewIntent(intent);
        try {
            String stringExtra = intent.getStringExtra("url");
            if (TextUtils.isEmpty(stringExtra) && (data = getIntent().getData()) != null) {
                stringExtra = data.getQueryParameter("url");
                this.forceUcWebView = true;
                SDKLogger.m1852e(TAG, "read url fomr uri:");
            }
            SDKLogger.m1851d(TAG, "onCreate url=" + stringExtra);
            if (KernelContext.checkServiceValid()) {
                if (!CommonUtils.isNetworkAvailable()) {
                    CommonUtils.toast("member_sdk_network_not_available_message");
                    return;
                }
                try {
                    this.memberWebView.resumeTimers();
                    this.memberWebView.onResume();
                } catch (Exception e) {
                    e.printStackTrace();
                }
                loadUrl(stringExtra);
                return;
            }
            finish();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void initParams(Intent intent) {
        checkWindVaneExist();
    }

    public void initViews(Bundle bundle) {
        Uri data;
        setContentView(getLayout());
        setActionBar();
        this.memberWebView = createWebView();
        FrameLayout frameLayout = (FrameLayout) findViewById(C2991R.id.ali_user_webview_container);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        IWebViewProxy iWebViewProxy = this.memberWebView;
        if (iWebViewProxy != null && iWebViewProxy.getWebView(this) != null) {
            frameLayout.addView(this.memberWebView.getWebView(this), layoutParams);
            String stringExtra = getIntent().getStringExtra("url");
            if (TextUtils.isEmpty(stringExtra) && (data = getIntent().getData()) != null) {
                stringExtra = data.getQueryParameter("url");
                SDKLogger.m1852e(TAG, "read url fomr uri:");
            }
            SDKLogger.m1851d(TAG, "onCreate url=" + stringExtra);
            if (KernelContext.checkServiceValid() && !TextUtils.isEmpty(stringExtra)) {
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
            return;
        }
        finish();
    }

    public void setActionBar() {
        AliUccCustomToolbar aliUccCustomToolbar = (AliUccCustomToolbar) findViewById(C2991R.id.ali_user_webview_toolbar);
        setSupportActionBar(aliUccCustomToolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        } else {
            try {
                if (getActionBar() != null) {
                    getActionBar().setDisplayHomeAsUpEnabled(true);
                }
            } catch (Throwable unused) {
            }
        }
        if (aliUccCustomToolbar != null) {
            aliUccCustomToolbar.setNavigationIcon(C2991R.drawable.member_sdk_auth_back);
            aliUccCustomToolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.ali.user.open.core.webview.BaseWebViewActivity.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    BaseWebViewActivity.this.onBackHistory();
                }
            });
        }
    }

    public void loadUrl(String str) {
        IWebViewProxy iWebViewProxy;
        if (TextUtils.isEmpty(str) || (iWebViewProxy = this.memberWebView) == null) {
            return;
        }
        iWebViewProxy.loadUrl(str);
    }

    public int getLayout() {
        return C2991R.layout.member_sdk_activity_webview;
    }

    public boolean checkWebviewBridge(String str) {
        Uri uri = Uri.parse(str);
        StringBuilder sb = new StringBuilder();
        sb.append(uri.getAuthority());
        sb.append(uri.getPath());
        return this.CALLBACK.contains(sb.toString());
    }

    public IWebViewProxy createWebView() {
        if (ConfigManager.getInstance().getCustomWebViewClass() != null) {
            try {
                return (IWebViewProxy) ConfigManager.getInstance().getCustomWebViewClass().newInstance();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        if (ConfigManager.getInstance().getWebViewOption() == WebViewOption.UC || this.forceUcWebView) {
            if (checkWindVaneExist()) {
                return new WVUcWebViewProxy(this);
            }
            return new SystemWebViewProxy(this);
        }
        return new SystemWebViewProxy(this);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        IWebViewProxy iWebViewProxy = this.memberWebView;
        if (iWebViewProxy != null && iWebViewProxy.getWebView(this) != null) {
            ViewGroup viewGroup = (ViewGroup) this.memberWebView.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(this.memberWebView.getWebView(this));
            }
            this.memberWebView.removeAllViews();
            this.memberWebView.destroy();
            this.memberWebView = null;
        }
        super.onDestroy();
    }

    public void setResult(ResultCode resultCode) {
        onFailure(resultCode);
    }

    public void onFailure(ResultCode resultCode) {
        finish();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        onBackHistory();
    }

    public void onBackHistory() {
        setResult(ResultCode.USER_CANCEL.code, new Intent());
        finish();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        IWebViewProxy iWebViewProxy = this.memberWebView;
        if (iWebViewProxy != null) {
            try {
                iWebViewProxy.resumeTimers();
                this.memberWebView.onResume();
            } catch (Exception unused) {
            }
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        if (AliMemberSDK.getService(UserTrackerService.class) != null) {
            ((UserTrackerService) AliMemberSDK.getService(UserTrackerService.class)).pageDisAppear(this);
        }
    }

    public boolean checkWindVaneExist() {
        try {
            int i = WindVaneSDK.$r8$clinit;
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public Bundle serialBundle(String str) {
        if (str == null || str.length() <= 0) {
            return null;
        }
        String[] strArrSplit = str.split("&");
        Bundle bundle = new Bundle();
        for (String str2 : strArrSplit) {
            int iIndexOf = str2.indexOf("=");
            if (iIndexOf > 0 && iIndexOf < str2.length() - 1) {
                bundle.putString(str2.substring(0, iIndexOf), str2.substring(iIndexOf + 1));
            }
        }
        return bundle;
    }

    @Override // com.ali.user.open.core.webview.IWebViewClient
    public boolean shouldOverrideUrlLoading(String str) {
        loadUrl(str);
        return true;
    }

    @Override // com.ali.user.open.core.webview.IWebViewClient
    public void onReceivedTitle(String str) {
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle(str);
            return;
        }
        try {
            if (getActionBar() != null) {
                getActionBar().setTitle(str);
            }
        } catch (Throwable unused) {
        }
    }
}
