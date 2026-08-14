package android.taobao.windvane.jsbridge.api;

import android.net.Uri;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVResult;
import android.taobao.windvane.monitor.AppMonitorUtil;
import android.taobao.windvane.util.TaoLog;
import android.taobao.windvane.webview.IWVWebView;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.taobao.weaver.prefetch.GetPrefetchCallback;
import com.taobao.weaver.prefetch.PrefetchDataResponse;
import com.taobao.weaver.prefetch.WMLPrefetch;
import java.util.Map;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;

/* JADX INFO: loaded from: classes.dex */
public class WVPrefetch extends WVApiPlugin {
    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) {
        if ("getData".equals(str)) {
            getData(str2, wVCallBackContext);
            return true;
        }
        if (!"requestData".equals(str)) {
            return false;
        }
        requestData(str2, wVCallBackContext);
        return true;
    }

    public void getData(String str, final WVCallBackContext wVCallBackContext) {
        try {
            JSONObject object = JSON.parseObject(str);
            IWVWebView webview = wVCallBackContext.getWebview();
            if (webview == null) {
                WVResult wVResult = new WVResult();
                wVResult.addData("msg", "NO_WEBVIEW");
                wVCallBackContext.error(wVResult);
                return;
            }
            final String url = webview.getUrl();
            final String string = object.getString("externalKey");
            String string2 = object.getString("url");
            if (TextUtils.isEmpty(string2)) {
                string2 = webview.getUrl();
            }
            final String str2 = string2;
            String matchingUrl = getMatchingUrl(str2);
            if (!TextUtils.isEmpty(string)) {
                matchingUrl = matchingUrl + "#" + string;
            }
            TaoLog.m17d("WVPrefetch", "getData: " + matchingUrl);
            WMLPrefetch.getInstance().getData(matchingUrl, new GetPrefetchCallback() { // from class: android.taobao.windvane.jsbridge.api.WVPrefetch.1
                @Override // com.taobao.weaver.prefetch.GetPrefetchCallback
                public void onComplete(PrefetchDataResponse prefetchDataResponse) {
                    try {
                        if (!TextUtils.isEmpty(prefetchDataResponse.jsonData)) {
                            wVCallBackContext.success(prefetchDataResponse.jsonData);
                            return;
                        }
                    } catch (Throwable unused) {
                    }
                    Map<String, Object> map = prefetchDataResponse.data;
                    if (map instanceof JSONObject) {
                        wVCallBackContext.success(((JSONObject) map).toJSONString());
                    } else {
                        wVCallBackContext.success(new JSONObject(prefetchDataResponse.data).toJSONString());
                    }
                    AppMonitorUtil.commitWVPrefetchInfo(url, str2, string, "getData", null, null, true);
                }

                @Override // com.taobao.weaver.prefetch.GetPrefetchCallback
                public void onError(PrefetchDataResponse prefetchDataResponse) {
                    WVResult wVResult2 = new WVResult();
                    wVResult2.addData("msg", prefetchDataResponse.performanceData.getStatus().getMsg());
                    wVResult2.addData("code", prefetchDataResponse.performanceData.getStatus().getCode());
                    wVCallBackContext.error(wVResult2);
                    AppMonitorUtil.commitWVPrefetchInfo(url, str2, string, "getData", prefetchDataResponse.performanceData.getStatus().getCode(), prefetchDataResponse.performanceData.getStatus().getMsg(), false);
                }
            });
        } catch (Throwable th) {
            th.printStackTrace();
            WVResult wVResult2 = new WVResult();
            wVResult2.addData("msg", "exception");
            wVResult2.addData("code", BiddingConst.ADN_ID.OTHER);
            wVCallBackContext.error(wVResult2);
        }
    }

    public void requestData(String str, WVCallBackContext wVCallBackContext) {
        try {
            JSONObject object = JSON.parseObject(str);
            String string = object.getString("url");
            if (TextUtils.isEmpty(string)) {
                wVCallBackContext.error(WVResult.RET_PARAM_ERR);
                return;
            }
            object.put("userAgent", (Object) this.mWebView.getUserAgentString());
            TaoLog.m17d("WVPrefetch", "requestData: " + string + " with params: " + object.toJSONString());
            WMLPrefetch.getInstance().prefetchData(string, object);
            IWVWebView webview = wVCallBackContext.getWebview();
            if (webview != null) {
                AppMonitorUtil.commitWVPrefetchInfo(webview.getUrl(), string, "", "requestData", null, null, true);
            }
        } catch (Throwable th) {
            th.printStackTrace();
            WVResult wVResult = new WVResult();
            wVResult.addData("msg", "exception");
            wVResult.addData("code", BiddingConst.ADN_ID.OTHER);
            wVCallBackContext.error(wVResult);
        }
    }

    public final String getMatchingUrl(String str) {
        Uri uri = Uri.parse(str);
        return uri.getHost() + uri.getPath();
    }
}
