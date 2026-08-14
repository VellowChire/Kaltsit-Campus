package android.taobao.windvane.extra.jsbridge;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.taobao.windvane.config.WVCommonConfig;
import android.taobao.windvane.export.webview.IWebViewPageModel;
import android.taobao.windvane.extra.p001uc.WVUCWebView;
import android.taobao.windvane.extra.performance.WVWebViewPageModel;
import android.taobao.windvane.jsbridge.MegaBridgeJS;
import android.taobao.windvane.jsbridge.WVBridgeEngine;
import android.taobao.windvane.util.CommonUtils;
import android.taobao.windvane.util.TaoLog;
import android.webkit.JavascriptInterface;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.alibaba.ability.callback.IOnCallbackListener;
import com.alibaba.ability.env.AbilityContext;
import com.alibaba.ability.hub.AbilityHubAdapter;
import com.alibaba.ability.result.ErrorResult;
import com.alibaba.ability.result.ExecuteResult;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import java.io.Serializable;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes.dex */
@Keep
public class WVMegaBridge implements Serializable {
    private final AbilityHubAdapter mAbilityHubAdapter;
    private final WVUCWebView mWebView;

    public WVMegaBridge(WVUCWebView wVUCWebView, AbilityHubAdapter abilityHubAdapter) {
        this.mAbilityHubAdapter = abilityHubAdapter;
        this.mWebView = wVUCWebView;
    }

    @JavascriptInterface
    @com.p1574uc.webview.export.JavascriptInterface
    public String nativeCall(final String str, final String str2, final String str3) {
        this.mWebView.getWebViewContext().getMegaHandler();
        final String[] strArr = {null};
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: android.taobao.windvane.extra.jsbridge.WVMegaBridge.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    AbilityContext abilityContext = new AbilityContext();
                    if (WVMegaBridge.this.mWebView != null) {
                        String url = WVMegaBridge.this.mWebView.getUrl();
                        abilityContext.withUserData("url", url);
                        abilityContext.withUserData("pageId", WVMegaBridge.this.mWebView.getCurId());
                        abilityContext.withInvokeView(WVMegaBridge.this.mWebView);
                        String customMegaBizId = WVMegaBridge.this.mWebView.getWebViewContext().getCustomMegaBizId();
                        String customMegaNamespace = WVMegaBridge.this.mWebView.getWebViewContext().getCustomMegaNamespace();
                        if (WVCommonConfig.commonConfig.enableChangeBizId) {
                            abilityContext.setEnv(CommonUtils.getAbilityEnv(url, customMegaBizId, customMegaNamespace, WVMegaBridge.this.mWebView.getContext()));
                        }
                    }
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    ExecuteResult executeResultSyncCall = WVMegaBridge.this.mAbilityHubAdapter.syncCall(str, str2, abilityContext, JSON.parseObject(str3), new IOnCallbackListener() { // from class: android.taobao.windvane.extra.jsbridge.WVMegaBridge.1.1
                        @Override // com.alibaba.ability.callback.IOnCallbackListener
                        public void onCallback(@NonNull ExecuteResult executeResult) {
                        }
                    });
                    if (executeResultSyncCall != null) {
                        strArr[0] = new JSONObject(executeResultSyncCall.toFormattedData()).toJSONString();
                    }
                    long jUptimeMillis2 = SystemClock.uptimeMillis();
                    if (WVCommonConfig.commonConfig.enableLogUnexpectedAPICall) {
                        long j = jUptimeMillis2 - jUptimeMillis;
                        if (j > 100 || strArr[0] == null) {
                            String str4 = strArr[0];
                            TaoLog.m19e("WVMegaBridge", "API: " + str + "." + str2 + " cost: " + j + " resLen: " + (str4 == null ? 0 : str4.length()));
                        }
                    }
                } catch (Throwable th) {
                    String[] strArr2 = strArr;
                    if (strArr2[0] == null) {
                        strArr2[0] = ErrorResult.StandardError.megaException(th.getMessage()).toFormattedData().toString();
                    }
                }
                countDownLatch.countDown();
            }
        });
        try {
            countDownLatch.await();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return strArr[0];
    }

    @JavascriptInterface
    @com.p1574uc.webview.export.JavascriptInterface
    public String getMegaBridgeJs() {
        if (WVCommonConfig.commonConfig.enableFixMegaBridgeJS) {
            return WVBridgeEngine.WINDVANE_CORE_JS;
        }
        return MegaBridgeJS.getMegaBridgeJS();
    }

    @JavascriptInterface
    @com.p1574uc.webview.export.JavascriptInterface
    public String getInjectJS() {
        return this.mWebView.getInjectJS();
    }

    @JavascriptInterface
    @com.p1574uc.webview.export.JavascriptInterface
    public String getStages() {
        try {
            IWebViewPageModel webViewPageModel = this.mWebView.getWebViewContext().getWebViewPageModel();
            if (webViewPageModel instanceof WVWebViewPageModel) {
                return JSON.toJSONString(((WVWebViewPageModel) webViewPageModel).getStageMap());
            }
            return "{}";
        } catch (Exception unused) {
            return "{}";
        }
    }
}
