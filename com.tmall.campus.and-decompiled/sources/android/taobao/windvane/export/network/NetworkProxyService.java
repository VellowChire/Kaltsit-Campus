package android.taobao.windvane.export.network;

import android.os.Handler;
import android.taobao.windvane.config.WVCommonConfig;
import android.taobao.windvane.extra.p001uc.prefetch.UCDefaultUserAgent;
import android.taobao.windvane.thread.HandlerProvider;
import android.webkit.CookieManager;
import androidx.annotation.NonNull;
import com.anythink.core.common.p115b.C4541e;
import com.kwad.sdk.api.core.RequestParamsUtils;
import com.taobao.android.riverlogger.RVLLevel;
import com.taobao.android.riverlogger.RVLLog;
import com.taobao.mtop.SsrFilter;
import com.taobao.zcache.ResourceRequest;
import com.taobao.zcache.ResourceResponse;
import com.taobao.zcache.ZCache;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import mtopsdk.security.util.SignConstants;

/* JADX INFO: loaded from: classes.dex */
public class NetworkProxyService {
    public void asyncSend(@NonNull final Request request, final RequestCallback requestCallback, final Handler handler) {
        if (handler == null) {
            handler = HandlerProvider.getInstance().getHandler();
        }
        if (handler == null) {
            asyncSendImpl(request, requestCallback, null);
        } else {
            handler.post(new Runnable() { // from class: android.taobao.windvane.export.network.NetworkProxyService.1
                @Override // java.lang.Runnable
                public void run() {
                    NetworkProxyService.this.asyncSendImpl(request, requestCallback, handler);
                }
            });
        }
    }

    public final void addDefaultHeaders(@NonNull Request request) {
        String cookie;
        request.addHeaderIfAbsent("Accept", "text/html,application/xhtml+xml,application/xml;q=0.9,*/*;q=0.8");
        request.addHeaderIfAbsent("Accept-Encoding", "gzip, deflate");
        request.addHeaderIfAbsent("Accept-Language", "zh-CN,zh;q=0.9,en-CN;q=0.8,en-US;q=0.7,en;q=0.6;");
        request.addHeaderIfAbsent(RequestParamsUtils.USER_AGENT_KEY, UCDefaultUserAgent.VALUE);
        if (1 == WVCommonConfig.commonConfig.UCCookieType) {
            try {
                cookie = CookieManager.getInstance().getCookie(request.getUrl());
            } catch (Throwable th) {
                RVLLog.build(RVLLevel.Error, "Themis/Performance/RequestPrefetch").event("getCookieError").append("url", Integer.valueOf(request.getRequestId())).append(C4541e.f11120a, th).done();
                cookie = null;
            }
        } else {
            cookie = com.p1574uc.webview.export.CookieManager.getInstance().getCookie(request.getUrl());
        }
        if (cookie != null) {
            request.addHeaderIfAbsent("Cookie", cookie);
        }
    }

    public final void asyncSendImpl(@NonNull Request request, RequestCallback requestCallback, Handler handler) {
        request.mark("documentRequestThreadSwitched");
        addDefaultHeaders(request);
        request.mark("documentRequestHeaderAdded");
        String url = request.getUrl();
        if (WVCommonConfig.commonConfig.enablePrefetchWithZCache && !url.contains("prefetch-disable-zcache=true")) {
            try {
                ResourceResponse resource = ZCache.getResource(new ResourceRequest(url, request.getHeaders()));
                if (resource != null && resource.getError() == null && resource.getData() != null) {
                    IResponseValidator responseValidator = request.getResponseValidator();
                    if (responseValidator != null && !responseValidator.isValid(resource.getHeader())) {
                        RVLLog.build(RVLLevel.Info, "Themis/Performance/RequestPrefetch").event("zcacheInvalid").append(SignConstants.MIDDLE_PARAM_REQUEST_ID, Integer.valueOf(request.getRequestId())).done();
                    }
                    Map<String, List<String>> map = new HashMap<>();
                    for (Map.Entry<String, String> entry : resource.getHeader().entrySet()) {
                        List<String> arrayList = new ArrayList<>();
                        arrayList.add(entry.getValue());
                        map.put(entry.getKey(), arrayList);
                    }
                    requestCallback.onResponse(200, map);
                    requestCallback.onNetworkResponse(200, map);
                    requestCallback.onReceiveData(resource.getData());
                    requestCallback.onFinish();
                    RVLLog.build(RVLLevel.Info, "Themis/Performance/RequestPrefetch").event("zcacheHit").append(SignConstants.MIDDLE_PARAM_REQUEST_ID, Integer.valueOf(request.getRequestId())).done();
                    return;
                }
            } catch (Exception e) {
                RVLLog.build(RVLLevel.Error, "Themis/Performance/RequestPrefetch").event("zcacheError").append(SignConstants.MIDDLE_PARAM_REQUEST_ID, Integer.valueOf(request.getRequestId())).append(C4541e.f11120a, e).done();
            }
        } else {
            RVLLog.build(RVLLevel.Info, "Themis/Performance/RequestPrefetch").event("zcacheDisable").append(SignConstants.MIDDLE_PARAM_REQUEST_ID, Integer.valueOf(request.getRequestId())).done();
        }
        request.mark("documentRequestZCacheRead");
        boolean zValidate = SsrFilter.validate(url);
        if (zValidate) {
            new MtopSSRService().asyncSend(request, requestCallback, handler);
        } else {
            new TNetService().asyncSend(request, requestCallback, null);
        }
        request.mark("documentRequestSent");
        RVLLog.build(RVLLevel.Info, "Themis/Performance/RequestPrefetch").event("requestSent").append("isMtopSSRRequest", Boolean.valueOf(zValidate)).append(SignConstants.MIDDLE_PARAM_REQUEST_ID, Integer.valueOf(request.getRequestId())).append("headers", request.getHeaders()).done();
    }
}
