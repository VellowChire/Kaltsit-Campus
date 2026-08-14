package p007cj.mobile.content.game;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.webkit.DownloadListener;
import android.webkit.JavascriptInterface;
import android.webkit.SslErrorHandler;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.p1574uc.webview.export.media.MessageID;
import com.taobao.android.weex_framework.util.AtomString;
import mtopsdk.security.util.SignConstants;
import org.json.JSONObject;
import p007cj.mobile.CJMobileAd;
import p007cj.mobile.CJRewardVideo;
import p007cj.mobile.dialog.LoadingDialog;
import p007cj.mobile.listener.CJRewardListener;
import p007cj.mobile.utils.Common;
import p007cj.p008ad.p009ly.C1244R;

/* JADX INFO: loaded from: classes.dex */
public class CJGameActivity extends Activity {
    public Activity activity;
    public LoadingDialog dialog;
    public boolean isOnLoadReward;
    public String rewardId;
    public WebView webView;

    public class JSListener {
        public JSListener() {
        }

        @JavascriptInterface
        public void backGame() {
            CJGameActivity.this.runOnUiThread(new Runnable() { // from class: cj.mobile.content.game.CJGameActivity.JSListener.8
                @Override // java.lang.Runnable
                public void run() {
                    CJGameActivity.this.webView.goBack();
                }
            });
        }

        @JavascriptInterface
        public void backInGame() {
            CJGameActivity.this.runOnUiThread(new Runnable() { // from class: cj.mobile.content.game.CJGameActivity.JSListener.5
                @Override // java.lang.Runnable
                public void run() {
                    CJGameActivity.this.activity.finish();
                }
            });
        }

        @JavascriptInterface
        public void cjLoadAnShowRewardVideoAd(final String str, final String str2) {
            CJGameActivity.this.runOnUiThread(new Runnable() { // from class: cj.mobile.content.game.CJGameActivity.JSListener.4
                @Override // java.lang.Runnable
                public void run() {
                    CJGameActivity.this.loadReward(str, str2);
                }
            });
        }

        @JavascriptInterface
        public void closeLoading() {
            CJGameActivity.this.runOnUiThread(new Runnable() { // from class: cj.mobile.content.game.CJGameActivity.JSListener.7
                @Override // java.lang.Runnable
                public void run() {
                    CJGameActivity.this.dialog.dismiss();
                }
            });
        }

        @JavascriptInterface
        public void getDeviceId() {
            CJGameActivity.this.runOnUiThread(new Runnable() { // from class: cj.mobile.content.game.CJGameActivity.JSListener.1
                @Override // java.lang.Runnable
                public void run() {
                    CJGameActivity.this.setupGameParams();
                }
            });
        }

        @JavascriptInterface
        public void setLandscape() {
            CJGameActivity.this.runOnUiThread(new Runnable() { // from class: cj.mobile.content.game.CJGameActivity.JSListener.2
                @Override // java.lang.Runnable
                public void run() {
                    CJGameActivity.this.setOrientation(0);
                }
            });
        }

        @JavascriptInterface
        public void setPortrait() {
            CJGameActivity.this.runOnUiThread(new Runnable() { // from class: cj.mobile.content.game.CJGameActivity.JSListener.3
                @Override // java.lang.Runnable
                public void run() {
                    CJGameActivity.this.setOrientation(1);
                }
            });
        }

        @JavascriptInterface
        public void showLoading() {
            CJGameActivity.this.runOnUiThread(new Runnable() { // from class: cj.mobile.content.game.CJGameActivity.JSListener.6
                @Override // java.lang.Runnable
                public void run() {
                    CJGameActivity.this.dialog.show();
                }
            });
        }
    }

    public class MyWebViewDownLoadListener implements DownloadListener {
        public MyWebViewDownLoadListener() {
        }

        @Override // android.webkit.DownloadListener
        public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
            CJGameActivity.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void back() {
        WebView webView = this.webView;
        if (webView == null) {
            finish();
        } else if (webView.canGoBack()) {
            this.webView.goBack();
        } else {
            finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOrientation(int i) {
        setRequestedOrientation(i);
    }

    public void callBackAd(Activity activity, final JSONObject jSONObject) {
        activity.runOnUiThread(new Runnable() { // from class: cj.mobile.content.game.CJGameActivity.4
            @Override // java.lang.Runnable
            public void run() {
                CJGameActivity.this.webView.loadUrl("javascript:loadAdResultCallback(" + jSONObject + ")");
            }
        });
    }

    @SuppressLint({"JavascriptInterface"})
    public void initWebView() {
        WebSettings settings = this.webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        settings.setDisplayZoomControls(false);
        settings.setDomStorageEnabled(true);
        settings.setSupportZoom(true);
        settings.setBuiltInZoomControls(true);
        settings.setUseWideViewPort(true);
        settings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.SINGLE_COLUMN);
        settings.setLoadWithOverviewMode(true);
        settings.setMixedContentMode(0);
        this.webView.setDownloadListener(new MyWebViewDownLoadListener());
        this.webView.addJavascriptInterface(new JSListener(), "sdkManager");
        this.webView.setWebViewClient(new WebViewClient() { // from class: cj.mobile.content.game.CJGameActivity.2
            @Override // android.webkit.WebViewClient
            public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                sslErrorHandler.cancel();
                super.onReceivedSslError(webView, sslErrorHandler, sslError);
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                if (str.startsWith("http")) {
                    return false;
                }
                try {
                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
                    intent.addFlags(270532608);
                    CJGameActivity.this.startActivity(intent);
                    return true;
                } catch (Exception unused) {
                    return true;
                }
            }
        });
    }

    public void loadReward(String str, String str2) {
        final CJRewardVideo cJRewardVideo = new CJRewardVideo();
        cJRewardVideo.setListener(new CJRewardListener() { // from class: cj.mobile.content.game.CJGameActivity.3
            @Override // p007cj.mobile.listener.CJRewardListener
            public void onClick() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("eventType", AtomString.ATOM_EXT_onClick);
                    jSONObject.put("adType", MediationConstant.RIT_TYPE_REWARD_VIDEO);
                    CJGameActivity cJGameActivity = CJGameActivity.this;
                    cJGameActivity.callBackAd(cJGameActivity.activity, jSONObject);
                } catch (Exception unused) {
                }
            }

            @Override // p007cj.mobile.listener.CJRewardListener
            public void onClose() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("eventType", "onClose");
                    jSONObject.put("adType", MediationConstant.RIT_TYPE_REWARD_VIDEO);
                    CJGameActivity cJGameActivity = CJGameActivity.this;
                    cJGameActivity.callBackAd(cJGameActivity.activity, jSONObject);
                } catch (Exception unused) {
                }
            }

            @Override // p007cj.mobile.listener.CJRewardListener
            public void onError(String str3, String str4) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("eventType", MessageID.onError);
                    jSONObject.put("adType", MediationConstant.RIT_TYPE_REWARD_VIDEO);
                    jSONObject.put("code", str3);
                    jSONObject.put("msg", str4);
                    CJGameActivity cJGameActivity = CJGameActivity.this;
                    cJGameActivity.callBackAd(cJGameActivity.activity, jSONObject);
                } catch (Exception unused) {
                }
            }

            @Override // p007cj.mobile.listener.CJRewardListener
            public void onLoad() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("eventType", "onLoad");
                    jSONObject.put("adType", MediationConstant.RIT_TYPE_REWARD_VIDEO);
                    CJGameActivity cJGameActivity = CJGameActivity.this;
                    cJGameActivity.callBackAd(cJGameActivity.activity, jSONObject);
                } catch (Exception unused) {
                }
                cJRewardVideo.showAd(CJGameActivity.this.activity);
            }

            @Override // p007cj.mobile.listener.CJRewardListener
            public void onReward(String str3) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("eventType", "onReward");
                    jSONObject.put("adType", MediationConstant.RIT_TYPE_REWARD_VIDEO);
                    jSONObject.put(SignConstants.MIDDLE_PARAM_REQUEST_ID, str3);
                    CJGameActivity cJGameActivity = CJGameActivity.this;
                    cJGameActivity.callBackAd(cJGameActivity.activity, jSONObject);
                } catch (Exception unused) {
                }
            }

            @Override // p007cj.mobile.listener.CJRewardListener
            public void onShow() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("eventType", MessageID.onShow);
                    jSONObject.put("adType", MediationConstant.RIT_TYPE_REWARD_VIDEO);
                    CJGameActivity cJGameActivity = CJGameActivity.this;
                    cJGameActivity.callBackAd(cJGameActivity.activity, jSONObject);
                } catch (Exception unused) {
                }
            }

            @Override // p007cj.mobile.listener.CJRewardListener
            public void onVideoEnd() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("eventType", "onVideoEnd");
                    jSONObject.put("adType", MediationConstant.RIT_TYPE_REWARD_VIDEO);
                    CJGameActivity cJGameActivity = CJGameActivity.this;
                    cJGameActivity.callBackAd(cJGameActivity.activity, jSONObject);
                } catch (Exception unused) {
                }
            }

            @Override // p007cj.mobile.listener.CJRewardListener
            public void onVideoStart() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("eventType", "onVideoStart");
                    jSONObject.put("adType", MediationConstant.RIT_TYPE_REWARD_VIDEO);
                    CJGameActivity cJGameActivity = CJGameActivity.this;
                    cJGameActivity.callBackAd(cJGameActivity.activity, jSONObject);
                } catch (Exception unused) {
                }
            }
        });
        cJRewardVideo.setIsPreLoad(false);
        cJRewardVideo.setMainActivity(this.activity);
        cJRewardVideo.loadAd(this.rewardId);
    }

    @Override // android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C1244R.layout.ly_activity_game);
        this.activity = this;
        this.webView = (WebView) findViewById(C1244R.id.web);
        findViewById(C1244R.id.iv_back).setOnClickListener(new View.OnClickListener() { // from class: cj.mobile.content.game.CJGameActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                CJGameActivity.this.back();
            }
        });
        this.dialog = new LoadingDialog(this.activity);
        String stringExtra = getIntent().getStringExtra("url");
        String stringExtra2 = getIntent().getStringExtra("type");
        this.rewardId = getIntent().getStringExtra("rewardId");
        if (stringExtra2 != null && !stringExtra2.equals("") && !stringExtra2.equals("all")) {
            stringExtra = stringExtra + "/" + stringExtra2;
        }
        initWebView();
        this.webView.loadUrl(stringExtra);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i != 4) {
            return super.onKeyDown(i, keyEvent);
        }
        back();
        return false;
    }

    public void setupGameParams() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("appKey", Common.appKey);
            jSONObject.put("deviceId", CJMobileAd.getCJDeviceId(this));
        } catch (Exception unused) {
        }
        this.webView.loadUrl("javascript:setupGameParams(" + jSONObject + ")");
    }
}
