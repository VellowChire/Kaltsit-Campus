package android.taobao.windvane.extra.p001uc.preRender;

import android.content.Context;
import android.net.Uri;
import android.taobao.windvane.extra.p001uc.preRender.PreRenderWebView;
import android.taobao.windvane.util.TaoLog;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.URLUtil;
import androidx.annotation.Keep;
import androidx.annotation.UiThread;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.tscheduleprotocol.ScheduleProtocolCallback;
import java.lang.reflect.ParameterizedType;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class BasePreInitManager<WebView extends PreRenderWebView> {
    public Class<WebView> WebViewClass;
    public Map<String, WebView> preRenderWebViews = new HashMap();
    public Map<String, WebView> preInitWebViews = new HashMap();
    public Map<String, ScheduleProtocolCallback> callbacks = new HashMap();

    public BasePreInitManager() {
        try {
            this.WebViewClass = (Class) ((ParameterizedType) getClass().getGenericSuperclass()).getActualTypeArguments()[0];
        } catch (Exception e) {
            e.printStackTrace();
        }
        Log.v("BasePreInitManager", "WebViewClass " + this.WebViewClass);
    }

    public final String getRealKey(String str) {
        return (URLUtil.isHttpUrl(str) || URLUtil.isHttpsUrl(str)) ? removeHash(str) : str;
    }

    public final String removeHash(String str) {
        return str.split("#")[0];
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x006d A[ADDED_TO_REGION, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a0  */
    @Keep
    @UiThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public WebView getPreRenderWebView(String str, Context context) {
        String key;
        if (str != null && !str.isEmpty()) {
            TaoLog.m19e("BasePreInitManager", "getPreRenderWebView for url: " + str);
            String realKey = getRealKey(str);
            WebView webview = this.preRenderWebViews.get(realKey);
            if (webview == null) {
                Uri uri = Uri.parse(realKey);
                Iterator<Map.Entry<String, WebView>> it = this.preRenderWebViews.entrySet().iterator();
                while (it.hasNext()) {
                    key = it.next().getKey();
                    Uri uri2 = Uri.parse(key);
                    if (isSameUrl(uri2, uri)) {
                        if (isSameQuery(uri2, uri)) {
                            webview = this.preRenderWebViews.get(key);
                        }
                        if (webview == null || !webview.isPreRenderSuccess() || webview.getExpireTime() < System.currentTimeMillis()) {
                            return null;
                        }
                        ScheduleProtocolCallback scheduleProtocolCallback = this.callbacks.get(key);
                        HashMap map = new HashMap();
                        map.put("fullUrl", str);
                        webview = (scheduleProtocolCallback != null || scheduleProtocolCallback.resolveParameter(str, map)) ? webview : null;
                        if (webview != null) {
                            webview.setOuterContext(context);
                        }
                    }
                }
                key = "";
                if (webview == null) {
                    return null;
                }
                ScheduleProtocolCallback scheduleProtocolCallback2 = this.callbacks.get(key);
                HashMap map2 = new HashMap();
                map2.put("fullUrl", str);
                if (scheduleProtocolCallback2 != null) {
                    if (webview != null) {
                    }
                }
            } else {
                key = "";
                if (webview == null) {
                }
            }
        }
        return webview;
    }

    public final boolean isSameUrl(Uri uri, Uri uri2) {
        String host = uri.getHost();
        String host2 = uri2.getHost();
        if (!TextUtils.equals(host, host2)) {
            TaoLog.m19e("BasePreInitManager", "host equal=[false],require=[" + host + "],real=[" + host2 + "]");
            return false;
        }
        String path = uri.getPath();
        String path2 = uri2.getPath();
        if (TextUtils.equals(path, path2)) {
            return true;
        }
        TaoLog.m19e("BasePreInitManager", "path equal=[false],require=[" + path + "],real=[" + path2 + "]");
        return false;
    }

    public final boolean isSameQuery(Uri uri, Uri uri2) {
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        if (queryParameterNames == null || queryParameterNames.isEmpty()) {
            return true;
        }
        Set<String> queryParameterNames2 = uri2.getQueryParameterNames();
        if (queryParameterNames2 == null || queryParameterNames2.isEmpty()) {
            TaoLog.m19e("BasePreInitManager", "real url miss query");
            return false;
        }
        for (String str : queryParameterNames) {
            String queryParameter = uri.getQueryParameter(str);
            String queryParameter2 = uri2.getQueryParameter(str);
            if (!TextUtils.equals(queryParameter, queryParameter2)) {
                try {
                    JSONObject object = JSON.parseObject(queryParameter);
                    JSONObject object2 = JSON.parseObject(queryParameter2);
                    if (object2 != null && object != null) {
                        for (String str2 : object.keySet()) {
                            if (!TextUtils.equals(object.getString(str2), object2.getString(str2))) {
                                TaoLog.m19e("BasePreInitManager", "query value is not equal, require=[" + queryParameter + "],real=[" + queryParameter2 + "]");
                                return false;
                            }
                        }
                    }
                } catch (Throwable unused) {
                    TaoLog.m19e("BasePreInitManager", "query value is not equal, require=[" + queryParameter + "],real=[" + queryParameter2 + "]");
                    return false;
                }
            }
        }
        return true;
    }
}
