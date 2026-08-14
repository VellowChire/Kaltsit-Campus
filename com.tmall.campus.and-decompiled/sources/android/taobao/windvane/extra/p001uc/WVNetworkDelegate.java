package android.taobao.windvane.extra.p001uc;

import android.content.Context;
import android.net.Uri;
import android.taobao.windvane.config.WVCommonConfig;
import android.taobao.windvane.monitor.AppMonitorUtil;
import android.taobao.windvane.network.NetworkUtils;
import android.taobao.windvane.util.CommonUtils;
import android.taobao.windvane.util.TaoLog;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.p1574uc.webview.export.WebView;
import com.p1574uc.webview.export.extension.INetworkDelegate;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import com.taobao.android.riverlogger.RVLLevel;
import com.taobao.android.riverlogger.RVLLog;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class WVNetworkDelegate extends INetworkDelegate {
    public static final AtomicBoolean sHasDowngraded = new AtomicBoolean(false);

    public WVNetworkDelegate(@NonNull Context context) {
    }

    @Override // com.p1574uc.webview.export.extension.INetworkDelegate
    public void onBeforeSendRequest(WebView webView, INetworkDelegate.IRequestData iRequestData) {
        String value;
        String key;
        String key2;
        if (iRequestData == null) {
            return;
        }
        String url = iRequestData.getUrl();
        if (CommonUtils.isPicture(url) && shouldModifyAcceptHeader(url)) {
            if (!ExtImgDecoder.getInstance().canExtImgDecoder()) {
                RVLLog.log(RVLLevel.Error, "WindVane/Image", "image decoder is not ready.");
                return;
            }
            Map<String, String> headers = iRequestData.getHeaders();
            if (NetworkUtils.isMainDocumentRequest(headers)) {
                RVLLog.log(RVLLevel.Error, "WindVane/Image", "main document request, skip adding accept: " + url);
                return;
            }
            boolean z = WVCommonConfig.commonConfig.enableHeicAccept;
            boolean zUseAlphaChannelDecoder = ExtImgDecoder.getInstance().useAlphaChannelDecoder();
            if (z || zUseAlphaChannelDecoder) {
                TaoLog.m19e("WindVane/Image", "add heic accept " + z + TextNode.PADDING_TEXT + zUseAlphaChannelDecoder + TextNode.PADDING_TEXT + url);
                if (headers == null) {
                    headers = new HashMap<>();
                }
                Iterator<Map.Entry<String, String>> it = headers.entrySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        value = null;
                        key = null;
                        break;
                    }
                    Map.Entry<String, String> next = it.next();
                    if (next != null && (key2 = next.getKey()) != null && key2.equalsIgnoreCase("accept")) {
                        value = next.getValue();
                        key = next.getKey();
                        break;
                    }
                }
                if (TextUtils.isEmpty(key)) {
                    key = "Accept";
                }
                if (z) {
                    if (TextUtils.isEmpty(value)) {
                        value = "image/heic";
                    } else {
                        value = "image/heic," + value;
                    }
                }
                if (zUseAlphaChannelDecoder) {
                    if (TextUtils.isEmpty(value)) {
                        value = "image/heia";
                    } else {
                        value = "image/heia," + value;
                    }
                }
                iRequestData.setHeader(key, value);
            }
        }
    }

    public static boolean shouldModifyAcceptHeader(String str) {
        if (str == null) {
            return false;
        }
        if (WVCommonConfig.commonConfig.enableDowngradeImage && ExtImgDecoder.getDecodeErrorCount() > 5) {
            if (sHasDowngraded.compareAndSet(false, true)) {
                TaoLog.m19e("WindVane/Image", "downgrade image decoder");
                AppMonitorUtil.commitSuccess("WVConsecutiveDecodeError", "");
            }
            return false;
        }
        if (str.contains("/O1CN")) {
            return true;
        }
        try {
            Uri uri = Uri.parse(str);
            if (uri != null) {
                String host = uri.getHost();
                if (!TextUtils.equals("gw.alicdn.com", host)) {
                    if (TextUtils.equals("img.alicdn.com", host)) {
                    }
                }
                return true;
            }
        } catch (Exception unused) {
        }
        return false;
    }
}
