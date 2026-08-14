package com.taobao.zcache.api;

import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVResult;
import android.taobao.windvane.webview.IWVWebView;
import android.text.TextUtils;
import androidx.annotation.RestrictTo;
import com.taobao.zcache.core.IZCacheCore;
import com.taobao.zcache.core.Tasks;
import com.taobao.zcache.core.ZCacheCoreManager;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class ZCacheAPI extends WVApiPlugin {
    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, final WVCallBackContext wVCallBackContext) {
        if (TextUtils.equals(str, "prefetch")) {
            final IZCacheCore core = getCore(wVCallBackContext);
            if (core == null) {
                return true;
            }
            final ArrayList arrayList = new ArrayList();
            try {
                Iterator<String> itKeys = new JSONObject(str2).keys();
                while (itKeys.hasNext()) {
                    arrayList.add(itKeys.next());
                }
            } catch (JSONException unused) {
            }
            final String origin = getOrigin();
            Tasks.executeGlobal(new Runnable() { // from class: com.taobao.zcache.api.ZCacheAPI.1
                @Override // java.lang.Runnable
                public void run() {
                    core.prefetch(arrayList, origin);
                    wVCallBackContext.success(new WVResult());
                }
            });
            return true;
        }
        if (!TextUtils.equals(str, "setPackMinVersion")) {
            return false;
        }
        final IZCacheCore core2 = getCore(wVCallBackContext);
        if (core2 == null) {
            return true;
        }
        try {
            JSONObject jSONObject = new JSONObject(str2);
            final String strOptString = jSONObject.optString("name");
            final long jOptLong = jSONObject.optLong("seq");
            Tasks.executeGlobal(new Runnable() { // from class: com.taobao.zcache.api.ZCacheAPI.2
                @Override // java.lang.Runnable
                public void run() {
                    core2.setPackMinSeq(strOptString, jOptLong, "Bridge");
                    wVCallBackContext.success(new WVResult());
                }
            });
            return true;
        } catch (JSONException unused2) {
            WVResult wVResult = new WVResult();
            wVResult.addData("message", "invalid params");
            wVCallBackContext.error(wVResult);
            return true;
        }
    }

    public static IZCacheCore getCore(WVCallBackContext wVCallBackContext) {
        IZCacheCore iZCacheCoreCore = ZCacheCoreManager.core();
        if (iZCacheCoreCore != null) {
            return iZCacheCoreCore;
        }
        WVResult wVResult = new WVResult();
        wVResult.addData("message", ZCacheCoreManager.lastError().getMessage());
        wVCallBackContext.error(wVResult);
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x0006, code lost:
    
        r0 = r0.getUrl();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String getOrigin() {
        String url;
        IWVWebView iWVWebView = this.mWebView;
        if (iWVWebView == null || url == null) {
            return null;
        }
        try {
            URL url2 = new URL(url);
            return url2.getHost() + url2.getPath();
        } catch (Exception unused) {
            return url;
        }
    }
}
