package android.taobao.windvane.export.network;

import android.os.Handler;
import android.taobao.windvane.config.WVCommonConfig;
import android.taobao.windvane.monitor.AppMonitorUtil;
import android.taobao.windvane.thread.HandlerProvider;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.fastjson.JSONObject;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.taobao.android.dinamicx.eventchain.DXAtomicFTData;
import com.taobao.android.riverlogger.RVLBuilder;
import com.taobao.android.riverlogger.RVLLevel;
import com.taobao.android.riverlogger.RVLLog;
import com.taobao.mtop.SsrFilter;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import mtopsdk.security.util.SignConstants;

/* JADX INFO: loaded from: classes.dex */
public class NetworkService {
    public static final Map<Integer, RequestCache> REQUEST_CACHE_POOL = new LinkedHashMap();
    public static final Object LOCK = new Object();

    public static int prefetch(@NonNull Request request, @Nullable RequestCallback requestCallback) {
        return prefetchInternal(request, requestCallback, false);
    }

    public static void prefetchSharedResource(@NonNull Request request) {
        Request request2;
        if (!WVCommonConfig.commonConfig.enableSharedResourcePrefetch) {
            RVLLog.build(RVLLevel.Error, "Themis/Performance/RequestPrefetch").event("sharedResourcePrefetch disabled").done();
            return;
        }
        synchronized (LOCK) {
            Map<Integer, RequestCache> map = REQUEST_CACHE_POOL;
            if (map.size() >= 30) {
                RVLLog.log(RVLLevel.Error, "Themis/Performance/RequestPrefetch", "sharedResource prefetch count exceed limit, url: " + request.getUrl());
                return;
            }
            try {
                Iterator<Map.Entry<Integer, RequestCache>> it = map.entrySet().iterator();
                while (it.hasNext()) {
                    RequestCache value = it.next().getValue();
                    if (value != null && value.isShared() && (request2 = value.getRequest()) != null && request2.getPrefetchMatcher().match(request.getUrl(), request2.getUrl())) {
                        RVLLog.log(RVLLevel.Error, "Themis/Performance/RequestPrefetch", "sharedResource url already exist, url: " + request.getUrl());
                        return;
                    }
                }
            } catch (Exception unused) {
            }
            prefetchInternal(request, null, true);
        }
    }

    public static int prefetchInternal(@NonNull Request request, @Nullable final RequestCallback requestCallback, boolean z) {
        final Request request2 = new Request(request);
        request2.mark("documentRequestStart");
        int size = -1;
        if (request2.getJustFirstChunk()) {
            if (SsrFilter.validate(request2.getUrl())) {
                request2.addHeaderIfAbsent("x-s-first-chunk", "true");
            } else {
                if (requestCallback != null) {
                    requestCallback.onError(-1, "url not in ssr white list");
                }
                return request2.getRequestId();
            }
        }
        final RequestCache requestCache = new RequestCache(request2);
        requestCache.setIsShared(z);
        final int requestId = request2.getRequestId();
        final String url = request2.getUrl();
        try {
            size = REQUEST_CACHE_POOL.size();
        } catch (Exception unused) {
        }
        RVLLog.build(RVLLevel.Info, "Themis/Performance/RequestPrefetch").event("sendRequest").append("existingPrefetchCount", Integer.valueOf(size)).append(SignConstants.MIDDLE_PARAM_REQUEST_ID, Integer.valueOf(requestId)).append("url", request2.getUrl()).append("headers", request2.getHeaders()).done();
        new NetworkProxyService().asyncSend(request2, new RequestCallback() { // from class: android.taobao.windvane.export.network.NetworkService.1
            @Override // android.taobao.windvane.export.network.RequestCallback
            public void onNetworkResponse(int i, Map<String, List<String>> map) {
                request2.mark("documentNetworkTTFB");
                requestCache.onNetworkResponse(i, map);
                RequestCallback requestCallback2 = requestCallback;
                if (requestCallback2 != null) {
                    requestCallback2.onNetworkResponse(i, map);
                }
                RVLLog.build(RVLLevel.Info, "Themis/Performance/RequestPrefetch").event("onNetworkResponse").append(SignConstants.MIDDLE_PARAM_REQUEST_ID, Integer.valueOf(requestId)).append("headers", map).done();
            }

            @Override // android.taobao.windvane.export.network.RequestCallback
            public void onResponse(int i, Map<String, List<String>> map) {
                request2.mark("documentTTFB");
                requestCache.onResponse(i, map);
                RequestCallback requestCallback2 = requestCallback;
                if (requestCallback2 != null) {
                    requestCallback2.onResponse(i, map);
                }
                RVLLog.build(RVLLevel.Info, "Themis/Performance/RequestPrefetch").event("onResponse").append(SignConstants.MIDDLE_PARAM_REQUEST_ID, Integer.valueOf(requestId)).append("headers", map).done();
            }

            @Override // android.taobao.windvane.export.network.RequestCallback
            public void onError(int i, String str) {
                requestCache.onError(i, str);
                RequestCallback requestCallback2 = requestCallback;
                if (requestCallback2 != null) {
                    requestCallback2.onError(i, str);
                }
                RVLLog.build(RVLLevel.Info, "Themis/Performance/RequestPrefetch").event(DXAtomicFTData.FT_ACTION_FINISH).append(SignConstants.MIDDLE_PARAM_REQUEST_ID, Integer.valueOf(requestId)).append("success", Boolean.FALSE).append(MediationConstant.KEY_ERROR_MSG, str).done();
                request2.mark("documentRequestEnd");
            }

            @Override // android.taobao.windvane.export.network.RequestCallback
            public void onReceiveData(byte[] bArr) {
                requestCache.onReceiveData(bArr);
                RequestCallback requestCallback2 = requestCallback;
                if (requestCallback2 != null) {
                    requestCallback2.onReceiveData(bArr);
                }
            }

            @Override // android.taobao.windvane.export.network.RequestCallback
            public void onFinish() {
                requestCache.onFinish();
                RequestCallback requestCallback2 = requestCallback;
                if (requestCallback2 != null) {
                    requestCallback2.onFinish();
                }
                RVLLog.build(RVLLevel.Info, "Themis/Performance/RequestPrefetch").event(DXAtomicFTData.FT_ACTION_FINISH).append(SignConstants.MIDDLE_PARAM_REQUEST_ID, Integer.valueOf(requestId)).append("success", Boolean.TRUE).done();
                request2.mark("documentRequestEnd");
            }

            @Override // android.taobao.windvane.export.network.RequestCallback
            public void onCustomCallback(int i, Object... objArr) {
                requestCache.onCustomCallback(i, objArr);
                RequestCallback requestCallback2 = requestCallback;
                if (requestCallback2 != null) {
                    requestCallback2.onCustomCallback(i, objArr);
                }
            }
        }, null);
        synchronized (LOCK) {
            REQUEST_CACHE_POOL.put(Integer.valueOf(requestId), requestCache);
        }
        Handler handler = HandlerProvider.getInstance().getHandler();
        if (handler != null) {
            handler.postDelayed(new Runnable() { // from class: android.taobao.windvane.export.network.NetworkService.2
                @Override // java.lang.Runnable
                public void run() {
                    if (NetworkService.remove(requestId)) {
                        RVLLog.build(RVLLevel.Error, "Themis/Performance/RequestPrefetch").event("prefetchExpired").append(SignConstants.MIDDLE_PARAM_REQUEST_ID, Integer.valueOf(requestId)).done();
                        NetworkService.reportPrefetchExpired(url);
                    }
                }
            }, 30000L);
        }
        return requestId;
    }

    public static boolean consumePrefetchResponse(int i, @NonNull RequestCallback requestCallback, @Nullable IStageRecorder iStageRecorder) {
        RequestCache requestCacheRemove;
        synchronized (LOCK) {
            requestCacheRemove = REQUEST_CACHE_POOL.remove(Integer.valueOf(i));
        }
        if (requestCacheRemove == null) {
            return false;
        }
        return consumeRequestCache(requestCacheRemove, requestCallback, iStageRecorder);
    }

    public static boolean consumePrefetchResponseWithUrl(String str, @NonNull RequestCallback requestCallback, @Nullable IStageRecorder iStageRecorder) {
        RequestCache requestCache;
        RequestCache value;
        Integer key;
        Request request;
        synchronized (LOCK) {
            requestCache = null;
            try {
            } catch (Exception e) {
                e = e;
                value = null;
            }
            for (Map.Entry<Integer, RequestCache> entry : REQUEST_CACHE_POOL.entrySet()) {
                value = entry.getValue();
                if (value != null && value.isShared() && (request = value.getRequest()) != null && request.getPrefetchMatcher().match(str, request.getUrl())) {
                    try {
                        key = entry.getKey();
                    } catch (Exception e2) {
                        e = e2;
                        RVLLog.log(RVLLevel.Error, "Themis/Performance/RequestPrefetch", "consumePrefetchResponseWithUrl error: " + e.getMessage());
                        key = null;
                    }
                    requestCache = value;
                    break;
                }
            }
            key = null;
            if (requestCache != null && key != null) {
                REQUEST_CACHE_POOL.remove(key);
            }
        }
        return consumeRequestCache(requestCache, requestCallback, iStageRecorder);
    }

    public static boolean isPrefetchExists(int i) {
        boolean zContainsKey;
        synchronized (LOCK) {
            zContainsKey = REQUEST_CACHE_POOL.containsKey(Integer.valueOf(i));
        }
        return zContainsKey;
    }

    public static boolean isPrefetchExists(String str) {
        RequestCache requestCache;
        synchronized (LOCK) {
            requestCache = null;
            try {
                Iterator<Map.Entry<Integer, RequestCache>> it = REQUEST_CACHE_POOL.entrySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    RequestCache value = it.next().getValue();
                    if (value != null && value.isShared()) {
                        Request request = value.getRequest();
                        if (request.getPrefetchMatcher().match(str, request.getUrl())) {
                            requestCache = value;
                            break;
                        }
                    }
                }
            } catch (Exception e) {
                RVLLog.log(RVLLevel.Error, "Themis/Performance/RequestPrefetch", "consumePrefetchResponseWithUrl error: " + e.getMessage());
            }
        }
        return requestCache != null && requestCache.isShared();
    }

    public static boolean consumeRequestCache(RequestCache requestCache, RequestCallback requestCallback, @Nullable final IStageRecorder iStageRecorder) {
        if (requestCache == null || !requestCache.consume(requestCallback)) {
            return false;
        }
        final Request request = requestCache.getRequest();
        request.mark("documentPrefetchHitTime");
        request.bindStageRecorder(new IStageRecorder() { // from class: android.taobao.windvane.export.network.NetworkService.3
            public long mRequestStartTime;
            public final RVLBuilder mLogBuilder = RVLLog.build(RVLLevel.Info, "Themis/Performance/RequestPrefetch").event("prefetchTiming");
            public int mCnt = 0;

            @Override // android.taobao.windvane.export.network.IStageRecorder
            public void recordStage(String str, long j) {
                IStageRecorder iStageRecorder2 = iStageRecorder;
                if (iStageRecorder2 != null) {
                    iStageRecorder2.recordStage(str, j);
                }
                if ("documentRequestStart".equals(str)) {
                    this.mRequestStartTime = j;
                } else {
                    this.mLogBuilder.append(str, Long.valueOf(j - this.mRequestStartTime));
                }
                if ("documentRequestEnd".equals(str) || "documentPrefetchHitTime".equals(str)) {
                    this.mCnt++;
                }
                if (this.mCnt == 2) {
                    try {
                        this.mLogBuilder.append("type", iStageRecorder == null ? "system" : "uc").append(SignConstants.MIDDLE_PARAM_REQUEST_ID, Integer.valueOf(request.getRequestId())).append("url", request.getUrl()).done();
                    } catch (Exception unused) {
                    }
                }
            }

            @Override // android.taobao.windvane.export.network.IStageRecorder
            public void recordProperty(String str, String str2) {
                IStageRecorder iStageRecorder2 = iStageRecorder;
                if (iStageRecorder2 != null) {
                    iStageRecorder2.recordProperty(str, str2);
                }
            }
        });
        RVLLog.build(RVLLevel.Info, "Themis/Performance/RequestPrefetch").event("consume").append(SignConstants.MIDDLE_PARAM_REQUEST_ID, Integer.valueOf(request.getRequestId())).append("url", request.getUrl()).append("isShared", Boolean.valueOf(requestCache.isShared())).done();
        return true;
    }

    public static boolean remove(int i) {
        boolean z;
        synchronized (LOCK) {
            z = REQUEST_CACHE_POOL.remove(Integer.valueOf(i)) != null;
        }
        return z;
    }

    public static void reportPrefetchExpired(String str) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("url", (Object) str);
        AppMonitorUtil.commitSuccess("wvPrefetchExpired", jSONObject.toJSONString());
    }
}
