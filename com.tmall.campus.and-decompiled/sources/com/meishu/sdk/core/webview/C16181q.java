package com.meishu.sdk.core.webview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Base64;
import android.view.ViewGroup;
import android.webkit.WebView;
import com.anythink.core.common.res.C5094d;
import com.meishu.sdk.C15841R;
import com.meishu.sdk.activity.C15897a;
import com.meishu.sdk.core.AdSdk;
import com.meishu.sdk.core.safe.RunnableC16036l;
import com.meishu.sdk.core.service.C16043d;
import com.meishu.sdk.core.utils.LogUtil;
import java.io.ByteArrayOutputStream;

/* JADX INFO: renamed from: com.meishu.sdk.core.webview.q */
/* JADX INFO: compiled from: WebViewUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16181q {

    /* JADX INFO: renamed from: h */
    public static final String f60439h;

    /* JADX INFO: renamed from: i */
    public static Handler f60440i;

    /* JADX INFO: renamed from: j */
    public static int f60441j;

    /* JADX INFO: renamed from: a */
    public WebView f60442a;

    /* JADX INFO: renamed from: c */
    public int f60444c;

    /* JADX INFO: renamed from: d */
    public boolean f60445d;

    /* JADX INFO: renamed from: e */
    public long f60446e;

    /* JADX INFO: renamed from: g */
    public InterfaceC16163j f60448g;

    /* JADX INFO: renamed from: b */
    public int f60443b = 1;

    /* JADX INFO: renamed from: f */
    public Runnable f60447f = new a();

    /* JADX INFO: renamed from: com.meishu.sdk.core.webview.q$a */
    /* JADX INFO: compiled from: WebViewUtil.java */
    public class a extends RunnableC16036l {
        public a() {
        }

        @Override // com.meishu.sdk.core.safe.RunnableC16036l
        public void safeRun() {
            try {
                if (!C16043d.m71787a()) {
                    C16181q c16181q = C16181q.this;
                    if (c16181q.f60446e == 0) {
                        c16181q.f60446e = System.currentTimeMillis();
                    }
                    C16181q c16181q2 = C16181q.this;
                    c16181q2.f60444c += 500;
                    c16181q2.f60443b = 2;
                    Handler handler = C16181q.f60440i;
                    if (handler != null) {
                        handler.postDelayed(c16181q2.f60447f, 500L);
                        return;
                    }
                    return;
                }
                C16181q c16181q3 = C16181q.this;
                if (c16181q3.f60443b != 1 && c16181q3.f60446e > 0) {
                    if (System.currentTimeMillis() - C16181q.this.f60446e < C16181q.f60441j) {
                        LogUtil.m71802e("WebViewUtil", "task_interrupted, mUpdateTime=" + C16181q.this.f60444c + ",rewardTmpTime=" + C16181q.f60441j);
                        C16181q.m72066a(C16181q.this, "task_interrupted");
                    } else {
                        LogUtil.m71802e("WebViewUtil", "达到目标时间，成功 ,task_completed");
                        C16181q.this.f60445d = true;
                        C16181q.m72066a(C16181q.this, "task_completed");
                        C16181q.this.f60444c = 0;
                        C16181q.f60440i.removeCallbacksAndMessages(null);
                        InterfaceC16163j interfaceC16163j = C16181q.this.f60448g;
                        if (interfaceC16163j != null) {
                            interfaceC16163j.onRewardSuccess();
                        }
                    }
                }
                C16181q.f60440i.postDelayed(C16181q.this.f60447f, 500L);
                C16181q c16181q4 = C16181q.this;
                c16181q4.getClass();
                c16181q4.f60443b = 1;
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    static {
        StringBuilder sbM71655a = C15897a.m71655a("\n<!DOCTYPE html>\n<html>\n<head>\n    <meta charset=\"utf-8\">\n    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0, maximum-scale=1.0, user-scalable=no\">\n    <title>500 - 服务器错误</title>\n    <style>\n        body {\n            margin: 0;\n            padding: 0;\n            background-color: white;\n            display: flex;\n            flex-direction: column;\n            justify-content: center;\n            align-items: center;\n            height: 100vh;\n            overflow: hidden;\n            touch-action: none;\n        }\n        .error-image {\n            width: 140px;\n            height: 119px;\n            margin-bottom: 16px;\n        }\n        .error-text {\n            font-weight: 400;\n            font-size: 14px;\n            color: #888888;\n            text-align: center;\n            line-height: 24px;\n            max-width: 80%;\n        }\n    </style>\n</head>\n<body>\n<img class=\"error-image\" src=\"data:image/png;base64,");
        sbM71655a.append(m72064a(AdSdk.getContext(), C15841R.drawable.ad_mate_error));
        sbM71655a.append("\" alt=\"500错误提示图\">\n<p class=\"error-text\">页面加载失败<br>可尝试刷新或检查网络~</p>\n</body>\n</html>\n");
        f60439h = sbM71655a.toString();
        f60441j = 9000;
    }

    /* JADX INFO: renamed from: a */
    public static void m72065a(WebView webView) {
        if (webView == null) {
            return;
        }
        try {
            webView.stopLoading();
            webView.loadUrl(C5094d.f16966a);
            webView.clearHistory();
            webView.clearCache(false);
            ViewGroup viewGroup = (ViewGroup) webView.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(webView);
            }
            webView.destroy();
            Handler handler = f60440i;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m72068a(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            if (!str.startsWith("about:") && !str.startsWith("data:")) {
                if (!str.toLowerCase().contains("android_asset")) {
                    return false;
                }
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m72066a(C16181q c16181q, String str) {
        if (c16181q.f60442a == null || f60440i == null) {
            return;
        }
        LogUtil.m71802e("WebViewUtil", "notifyWebStatus----------------");
        c16181q.f60442a.post(new C16182r(c16181q, str));
    }

    /* JADX INFO: renamed from: a */
    public static String m72064a(Context context, int i) {
        try {
            Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(context.getResources(), i);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmapDecodeResource.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
            return Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
        } catch (Throwable unused) {
            return "";
        }
    }
}
