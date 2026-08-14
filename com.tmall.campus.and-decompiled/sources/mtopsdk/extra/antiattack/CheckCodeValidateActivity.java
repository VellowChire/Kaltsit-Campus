package mtopsdk.extra.antiattack;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.taobao.windvane.extra.p001uc.WVUCWebView;
import android.taobao.windvane.extra.p001uc.WVUCWebViewClient;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.ali.user.mobile.eventbus.EventBusEnum;
import com.p1574uc.webview.export.WebView;
import java.net.MalformedURLException;
import java.net.URL;

/* JADX INFO: loaded from: classes8.dex */
public class CheckCodeValidateActivity extends Activity {
    private static final String HTTP_REFER_KEY = "http_referer=";
    private static final String NATIVE_FLAG = "native=1";
    private static final String RESULT_BROADCAST_ACTION = "mtopsdk.extra.antiattack.result.notify.action";
    private static final String TAG = "mtopsdk.CheckActivity";
    private static final String TMD_NC_FLAG = "tmd_nc=1";
    WVUCWebView webView = null;
    String httpReferValue = "";

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            LinearLayout linearLayout = new LinearLayout(this);
            linearLayout.setOrientation(1);
            linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
            setContentView(linearLayout);
            WVUCWebView wVUCWebView = new WVUCWebView(this);
            this.webView = wVUCWebView;
            linearLayout.addView(wVUCWebView, new ViewGroup.LayoutParams(-1, -1));
            this.webView.setWebViewClient(new WVUCWebViewClient(this) { // from class: mtopsdk.extra.antiattack.CheckCodeValidateActivity.1
                @Override // android.taobao.windvane.extra.p001uc.WVUCWebViewClient, com.p1574uc.webview.export.WebViewClient
                public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                    if (!TextUtils.isEmpty(str) && str.equalsIgnoreCase(CheckCodeValidateActivity.this.httpReferValue)) {
                        CheckCodeValidateActivity.this.sendResult("success");
                        CheckCodeValidateActivity.this.finish();
                        return true;
                    }
                    return super.shouldOverrideUrlLoading(webView, str);
                }
            });
            String stringExtra = getIntent().getStringExtra("Location");
            LogTool.print(16, TAG, "origin load url. " + stringExtra, null);
            String strDealWithLocationUrl = dealWithLocationUrl(stringExtra);
            LogTool.print(16, TAG, "load url. " + strDealWithLocationUrl, null);
            this.webView.loadUrl(strDealWithLocationUrl);
        } catch (Exception e) {
            LogTool.print(16, TAG, "onCreate failed.", e);
            sendResult("fail");
            finish();
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        sendResult(EventBusEnum.ResultType.RESULT_CANCEL);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendResult(String str) {
        LogTool.print(16, TAG, "sendResult: " + str, null);
        Intent intent = new Intent(RESULT_BROADCAST_ACTION);
        intent.setPackage(getApplicationContext().getPackageName());
        intent.putExtra("Result", str);
        sendBroadcast(intent);
    }

    private String dealWithLocationUrl(String str) throws MalformedURLException {
        String query = new URL(str).getQuery();
        StringBuilder sb = new StringBuilder(32);
        if (!TextUtils.isEmpty(query)) {
            String str2 = null;
            for (String str3 : query.split("&")) {
                if (str3.startsWith(HTTP_REFER_KEY)) {
                    this.httpReferValue = str3.substring(13);
                    str2 = str3;
                } else if (!str3.equalsIgnoreCase(NATIVE_FLAG)) {
                    sb.append(str3);
                    sb.append("&");
                }
            }
            sb.append(TMD_NC_FLAG);
            if (str2 != null) {
                sb.append("&");
                sb.append(str2);
            }
            return str.replace(query, sb.toString());
        }
        sb.append(str);
        if (!str.endsWith("?")) {
            sb.append("?");
        }
        sb.append(TMD_NC_FLAG);
        return sb.toString();
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        WVUCWebView wVUCWebView = this.webView;
        if (wVUCWebView != null) {
            try {
                wVUCWebView.setVisibility(8);
                this.webView.removeAllViews();
                this.webView.coreDestroy();
                this.webView = null;
            } catch (Exception e) {
                LogTool.print(16, TAG, "WVUCWebView onDestroy error.", e);
            }
        }
    }
}
