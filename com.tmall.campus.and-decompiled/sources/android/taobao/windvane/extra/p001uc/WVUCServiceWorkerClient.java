package android.taobao.windvane.extra.p001uc;

import android.taobao.windvane.cache.WVCacheManager;
import android.taobao.windvane.cache.WVMemoryCache;
import android.taobao.windvane.cache.WVMemoryCacheInfo;
import android.taobao.windvane.export.network.NetworkUtils;
import android.taobao.windvane.monitor.WVMonitorService;
import android.taobao.windvane.service.WVEventResult;
import android.taobao.windvane.service.WVEventService;
import android.taobao.windvane.util.DigestUtils;
import android.taobao.windvane.util.TaoLog;
import android.taobao.windvane.util.WVUrlUtil;
import android.taobao.windvane.webview.WVWrapWebResourceResponse;
import com.p1574uc.webview.export.ServiceWorkerClient;
import com.p1574uc.webview.export.WebResourceRequest;
import com.p1574uc.webview.export.WebResourceResponse;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class WVUCServiceWorkerClient extends ServiceWorkerClient {
    /* JADX WARN: Removed duplicated region for block: B:27:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0109  */
    @Override // com.p1574uc.webview.export.ServiceWorkerClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public WebResourceResponse shouldInterceptRequest(WebResourceRequest webResourceRequest) {
        WVMemoryCacheInfo memoryCacheByUrl;
        FileInputStream fileInputStream;
        String string = webResourceRequest.getUrl().toString();
        WVEventResult wVEventResultOnEvent = WVEventService.getInstance().onEvent(1004, null, string, new Object[0]);
        if (wVEventResultOnEvent.isSuccess) {
            Object obj = wVEventResultOnEvent.resultObj;
            if ((obj instanceof WVWrapWebResourceResponse) && ((WVWrapWebResourceResponse) obj).mInputStream != null) {
                WVWrapWebResourceResponse wVWrapWebResourceResponse = (WVWrapWebResourceResponse) obj;
                if (TaoLog.getLogStatus()) {
                    TaoLog.m17d("WVUCServiceWorkerClient", "预加载命中 : " + string);
                }
                WebResourceResponse webResourceResponse = new WebResourceResponse(wVWrapWebResourceResponse.mMimeType, wVWrapWebResourceResponse.mEncoding, wVWrapWebResourceResponse.mInputStream);
                webResourceResponse.setResponseHeaders(NetworkUtils.fillMissingACAOHeaderValueIfNecessary(string, wVWrapWebResourceResponse.mHeaders));
                return webResourceResponse;
            }
        }
        if (WVMonitorService.getPerformanceMonitor() != null) {
            WVMonitorService.getPerformanceMonitor().didGetResourceStatusCode(string, 0, WVUCWebView.getFromType(), null, null);
        }
        if (WVCacheManager.getInstance().isCacheEnabled(string)) {
            try {
                fileInputStream = new FileInputStream(new File(WVCacheManager.getInstance().getCacheDir(true) + File.separator + DigestUtils.md5ToHex(WVUrlUtil.removeScheme(string))));
                try {
                    WebResourceResponse webResourceResponse2 = new WebResourceResponse("image/png", "UTF-8", fileInputStream);
                    HashMap map = new HashMap();
                    map.put("Access-Control-Allow-Origin", AtomString.ATOM__star_);
                    webResourceResponse2.setResponseHeaders(map);
                    return webResourceResponse2;
                } catch (Exception unused) {
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (IOException unused2) {
                        }
                    }
                    memoryCacheByUrl = WVMemoryCache.getInstance().getMemoryCacheByUrl(string);
                    if (memoryCacheByUrl == null) {
                    }
                }
            } catch (Exception unused3) {
                fileInputStream = null;
            }
        }
        memoryCacheByUrl = WVMemoryCache.getInstance().getMemoryCacheByUrl(string);
        if (memoryCacheByUrl == null) {
            WebResourceResponse webResourceResponse3 = System.currentTimeMillis() - memoryCacheByUrl.cachedTime < 2000 ? new WebResourceResponse(memoryCacheByUrl.mimiType, "UTF-8", new ByteArrayInputStream(memoryCacheByUrl.mCachedDatas)) : null;
            WVMemoryCache.getInstance().clearCacheByUrl(string);
            TaoLog.m22i("WVUCServiceWorkerClient", "WVMemoryCacheInfo 命中 : " + string);
            return webResourceResponse3;
        }
        if (TaoLog.getLogStatus()) {
            TaoLog.m17d("WVUCServiceWorkerClient", "shouldInterceptRequest : " + string);
        }
        return super.shouldInterceptRequest(webResourceRequest);
    }
}
