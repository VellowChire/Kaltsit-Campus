package android.taobao.windvane.extra.p001uc;

import android.os.Handler;
import android.os.SystemClock;
import android.taobao.windvane.config.WVCommonConfig;
import android.taobao.windvane.config.WVCommonConfigData;
import android.taobao.windvane.extra.p001uc.prefetch.UCDefaultUserAgent;
import android.taobao.windvane.extra.storage.FirstChunkStorage;
import android.taobao.windvane.extra.storage.ResponseContext;
import android.taobao.windvane.monitor.AppMonitorUtil;
import android.taobao.windvane.util.TaoLog;
import android.text.TextUtils;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.riverlogger.RVLBuilder;
import com.taobao.android.riverlogger.RVLLevel;
import com.taobao.android.riverlogger.RVLLog;
import com.taobao.mtop.IssrRequestCallback;
import com.taobao.mtop.IssrService;
import com.taobao.mtop.SsrAdapter;
import com.taobao.mtop.SsrRequest;
import com.taobao.mtop.SsrResponse;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class FirstTruckCacheSSRService implements IssrService {
    public final IssrService mService;

    public FirstTruckCacheSSRService() {
        if (WVCommonConfig.commonConfig.enableSSRPrerender) {
            this.mService = new SSRPrerenderService();
        } else {
            this.mService = SsrAdapter.getService();
        }
    }

    public static List<String> listOf(Object... objArr) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : objArr) {
            arrayList.add(obj.toString());
        }
        return arrayList;
    }

    @Override // com.taobao.mtop.IssrService
    public boolean asyncSend(SsrRequest ssrRequest, final IssrRequestCallback issrRequestCallback, Handler handler) {
        if (ssrRequest == null) {
            RVLLog.log(RVLLevel.Error, "WindVane/NetworkSSRCache", "ssrRequest is null.");
            return false;
        }
        if (WVCommonConfig.commonConfig.enableAddBrowserUserAgent) {
            try {
                ssrRequest.headers.put("Browser-User-Agent", UCDefaultUserAgent.VALUE);
            } catch (Exception e) {
                RVLLog.log(RVLLevel.Error, "WindVane/NetworkSSRCache", "failed to add Browser-User-Agent header: " + e);
            }
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        final FirstChunkStorage firstChunkStorage = new FirstChunkStorage(ssrRequest.url);
        final ResponseContext responseContext = firstChunkStorage.read(ssrRequest.url);
        boolean z = responseContext != null && responseContext.isExpired();
        if (z) {
            firstChunkStorage.remove();
        }
        boolean z2 = (responseContext == null || TextUtils.isEmpty(responseContext.getHtml()) || z) ? false : true;
        if (z2) {
            HashMap map = new HashMap();
            map.put("Content-Type", listOf("text/html"));
            issrRequestCallback.onResponse(ssrRequest, 200, map);
            issrRequestCallback.onReceiveData(ssrRequest, responseContext.getHtml().getBytes(StandardCharsets.UTF_8));
            WVCommonConfigData wVCommonConfigData = WVCommonConfig.commonConfig;
            if (wVCommonConfigData.enableFCCHitHeader) {
                try {
                    ssrRequest.headers.put("x-fcc", "hit");
                    if (wVCommonConfigData.enableAddFCCVersionHeader) {
                        ssrRequest.headers.put("x-fcc-version", responseContext.getVersion());
                    }
                } catch (Exception e2) {
                    TaoLog.m19e("WindVane/NetworkSSRCache", "failed to add x-fcc header: " + e2.getMessage());
                }
            }
        }
        if (WVCommonConfig.commonConfig.enableCustomEventCallback && (issrRequestCallback instanceof ChunkCacheRequestCallback)) {
            ((ChunkCacheRequestCallback) issrRequestCallback).onCustomCallback(1, Boolean.valueOf(z2));
        }
        final long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
        final ResponseContext responseContext2 = new ResponseContext();
        responseContext2.setUrl(ssrRequest.url);
        final ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        final AtomicInteger atomicInteger = new AtomicInteger(0);
        final AtomicBoolean atomicBoolean2 = new AtomicBoolean(false);
        final boolean z3 = z2;
        final boolean z4 = z;
        return this.mService.asyncSend(ssrRequest, new IssrRequestCallback() { // from class: android.taobao.windvane.extra.uc.FirstTruckCacheSSRService.1
            @Override // com.taobao.mtop.IssrRequestCallback
            public void onResponse(SsrRequest ssrRequest2, int i, Map<String, List<String>> map2) {
                int i2;
                WVCommonConfigData wVCommonConfigData2 = WVCommonConfig.commonConfig;
                if (wVCommonConfigData2.enableSSRHeaderCompatible) {
                    FirstTruckCacheSSRService.this.parseResponseHeadersCompatible(responseContext2, map2);
                } else {
                    FirstTruckCacheSSRService.this.parseResponseHeaders(responseContext2, map2);
                }
                if (z3) {
                    i2 = (responseContext2.isEnable() && TextUtils.equals(responseContext2.getVersion(), responseContext.getVersion())) ? 1 : 2;
                } else {
                    i2 = z4 ? 3 : 0;
                }
                RVLLevel rVLLevel = RVLLevel.Info;
                RVLBuilder rVLBuilderAppend = RVLLog.build(rVLLevel, "Themis/Performance/Snapshot").event("access").append("message", FirstTruckCacheSSRService.this.translateType(i2)).append("enable", Boolean.valueOf(responseContext2.isEnable())).append("url", ssrRequest2.url).append("cost", Long.valueOf(jUptimeMillis2)).append("responseHeaders", map2).append("serverVersion", responseContext2.getVersion());
                ResponseContext responseContext3 = responseContext;
                RVLBuilder rVLBuilderAppend2 = rVLBuilderAppend.append("localVersion", responseContext3 == null ? "" : responseContext3.getVersion());
                ResponseContext responseContext4 = responseContext;
                rVLBuilderAppend2.append("localPriority", Integer.valueOf(responseContext4 == null ? 0 : responseContext4.getPriority())).done();
                IssrRequestCallback issrRequestCallback2 = issrRequestCallback;
                if (issrRequestCallback2 instanceof ChunkCacheRequestCallback) {
                    if (wVCommonConfigData2.enableCustomEventCallback) {
                        ((ChunkCacheRequestCallback) issrRequestCallback2).onCustomCallback(0, Integer.valueOf(i2));
                    }
                    ((ChunkCacheRequestCallback) issrRequestCallback).onNetworkResponse(i, map2);
                }
                FirstTruckCacheSSRService.this.reportFirstChunkCache(ssrRequest2.url, i2);
                atomicBoolean2.set(z3 && responseContext2.isEnable() && !TextUtils.equals(responseContext2.getVersion(), responseContext.getVersion()));
                if (z3) {
                    if (responseContext2.isEnable()) {
                        return;
                    }
                    RVLLog.build(rVLLevel, "WindVane/NetworkSSRCache").event("disableCache").done();
                    firstChunkStorage.remove();
                    String str = ssrRequest2.url;
                    if (str != null && str.contains("fcc-downgrade-failover=true")) {
                        RVLLog.build(rVLLevel, "WindVane/NetworkSSRCache").event("downgradeFailover").done();
                        issrRequestCallback.onReceiveData(ssrRequest2, "<script>window.location.reload();</script>".getBytes(StandardCharsets.UTF_8));
                        return;
                    } else {
                        RVLLog.build(rVLLevel, "WindVane/NetworkSSRCache").event("downgradeDefault").done();
                        issrRequestCallback.onReceiveData(ssrRequest2, "<script>document.getRootNode().activeElement.innerHTML=null;document.head.innerHTML=null</script>".getBytes(StandardCharsets.UTF_8));
                        return;
                    }
                }
                issrRequestCallback.onResponse(ssrRequest2, i, map2);
            }

            @Override // com.taobao.mtop.IssrRequestCallback
            public void onReceiveData(SsrRequest ssrRequest2, byte[] bArr) {
                String string;
                int iIndexOf;
                if (bArr == null) {
                    return;
                }
                if ((responseContext2.isEnable() || atomicBoolean2.get()) && !atomicBoolean.get()) {
                    try {
                        byteArrayOutputStream.write(Arrays.copyOf(bArr, bArr.length));
                    } catch (IOException unused) {
                        RVLLog.log(RVLLevel.Error, "WindVane/NetworkSSRCache", "failed to write bytes.");
                    }
                    String strSubstring = null;
                    try {
                        string = byteArrayOutputStream.toString(StandardCharsets.UTF_8.name());
                    } catch (UnsupportedEncodingException e3) {
                        RVLLog.log(RVLLevel.Error, "WindVane/NetworkSSRCache", "toString error: " + e3.getMessage());
                        string = null;
                    }
                    if (!TextUtils.isEmpty(string) && (iIndexOf = string.indexOf("<div><!--fcc--></div>")) >= 0) {
                        int i = iIndexOf + 21;
                        try {
                            strSubstring = string.substring(0, i);
                        } catch (Exception unused2) {
                            RVLLog.log(RVLLevel.Error, "WindVane/NetworkSSRCache", "failed to substring firstTrunkHtml");
                        }
                        if (strSubstring != null) {
                            RVLLevel rVLLevel = RVLLevel.Info;
                            RVLLog.build(rVLLevel, "WindVane/NetworkSSRCache").event("fccIndexed").done();
                            WVCommonConfigData wVCommonConfigData2 = WVCommonConfig.commonConfig;
                            if (wVCommonConfigData2.enableCustomEventCallback) {
                                IssrRequestCallback issrRequestCallback2 = issrRequestCallback;
                                if (issrRequestCallback2 instanceof ChunkCacheRequestCallback) {
                                    ((ChunkCacheRequestCallback) issrRequestCallback2).onCustomCallback(2, new Object[0]);
                                }
                            }
                            Charset charset = StandardCharsets.UTF_8;
                            byte[] bytes = strSubstring.getBytes(charset);
                            if (atomicBoolean2.get()) {
                                RVLLog.build(rVLLevel, "WindVane/NetworkSSRCache").event("invalidateCache").done();
                                issrRequestCallback.onReceiveData(ssrRequest2, "<script>document.getRootNode().activeElement.innerHTML=null;document.head.innerHTML=null</script>".getBytes(charset));
                                issrRequestCallback.onReceiveData(ssrRequest2, bytes);
                            }
                            int length = bytes.length - atomicInteger.get();
                            if (z3 && length >= 0 && length < bArr.length) {
                                byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, length, bArr.length);
                                if (bArrCopyOfRange.length > 0) {
                                    issrRequestCallback.onReceiveData(ssrRequest2, bArrCopyOfRange);
                                }
                            } else {
                                RVLLog.log(RVLLevel.Error, "WindVane/NetworkSSRCache", "no remaining bytes fccByteIndex=" + length + ", bytes.length=" + bArr.length);
                            }
                            responseContext2.setHtml(strSubstring);
                            atomicBoolean.set(true);
                            long jUptimeMillis3 = SystemClock.uptimeMillis();
                            if (wVCommonConfigData2.enableFirstChunkPriority && z3 && !atomicBoolean2.get()) {
                                if (responseContext2.getPriority() >= responseContext.getPriority()) {
                                    firstChunkStorage.write(responseContext2);
                                    RVLLog.build(rVLLevel, "WindVane/NetworkSSRCache").event("updateCache").append("cost", Long.valueOf(SystemClock.uptimeMillis() - jUptimeMillis3)).done();
                                } else {
                                    RVLLog.build(rVLLevel, "WindVane/NetworkSSRCache").event("ignoreCacheUpdate").append("cost", Long.valueOf(SystemClock.uptimeMillis() - jUptimeMillis3)).done();
                                }
                            } else {
                                firstChunkStorage.write(responseContext2);
                                RVLLog.build(rVLLevel, "WindVane/NetworkSSRCache").event("writeCache").append("index", Integer.valueOf(i)).append("cost", Long.valueOf(SystemClock.uptimeMillis() - jUptimeMillis3)).done();
                            }
                            try {
                                byteArrayOutputStream.close();
                            } catch (IOException unused3) {
                                RVLLog.log(RVLLevel.Info, "WindVane/NetworkSSRCache", "failed to close byteArrayOutputStream");
                            }
                        }
                    }
                    if (!z3) {
                        issrRequestCallback.onReceiveData(ssrRequest2, bArr);
                    }
                } else {
                    issrRequestCallback.onReceiveData(ssrRequest2, bArr);
                }
                atomicInteger.addAndGet(bArr.length);
            }

            @Override // com.taobao.mtop.IssrRequestCallback
            public void onError(SsrRequest ssrRequest2, SsrResponse ssrResponse) {
                IssrRequestCallback issrRequestCallback2 = issrRequestCallback;
                if (issrRequestCallback2 != null) {
                    issrRequestCallback2.onError(ssrRequest2, ssrResponse);
                }
            }

            @Override // com.taobao.mtop.IssrRequestCallback
            public void onFinish(SsrRequest ssrRequest2) {
                IssrRequestCallback issrRequestCallback2 = issrRequestCallback;
                if (issrRequestCallback2 != null) {
                    issrRequestCallback2.onFinish(ssrRequest2);
                }
            }
        }, handler);
    }

    public final String translateType(int i) {
        if (i == 0) {
            return "无缓存";
        }
        if (i == 1) {
            return "命中缓存";
        }
        if (i == 2) {
            return "覆盖";
        }
        if (i == 3) {
            return "过期";
        }
        return "unexpected type";
    }

    public final void parseResponseHeaders(ResponseContext responseContext, Map<String, List<String>> map) {
        List list;
        List list2;
        List list3;
        List list4;
        List list5;
        TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        for (Map.Entry<String, List<String>> entry : map.entrySet()) {
            if (entry != null && entry.getKey() != null) {
                treeMap.put(entry.getKey(), entry.getValue());
            }
        }
        if (treeMap.containsKey("fcc-enable") && (list5 = (List) treeMap.get("fcc-enable")) != null && list5.size() > 0) {
            String str = (String) list5.get(0);
            if (!TextUtils.isEmpty(str)) {
                responseContext.setEnable("true".equals(str));
            }
        }
        if (treeMap.containsKey("fcc-url-query-rule") && (list4 = (List) treeMap.get("fcc-url-query-rule")) != null && list4.size() > 0) {
            String str2 = (String) list4.get(0);
            if (!TextUtils.isEmpty(str2)) {
                responseContext.setRule(str2);
            }
        }
        if (treeMap.containsKey("fcc-version") && (list3 = (List) treeMap.get("fcc-version")) != null && list3.size() > 0) {
            String str3 = (String) list3.get(0);
            if (!TextUtils.isEmpty(str3)) {
                responseContext.setVersion(str3);
            }
        }
        if (treeMap.containsKey("fcc-no-store-cache") && (list2 = (List) treeMap.get("fcc-no-store-cache")) != null && list2.size() > 0) {
            String str4 = (String) list2.get(0);
            if (!TextUtils.isEmpty(str4)) {
                try {
                    responseContext.setNoStorageCache(TextUtils.equals(str4.toLowerCase(), "true"));
                } catch (Exception unused) {
                }
            }
        }
        if (treeMap.containsKey("fcc-expire-time") && (list = (List) treeMap.get("fcc-expire-time")) != null && list.size() > 0) {
            String str5 = (String) list.get(0);
            if (!TextUtils.isEmpty(str5)) {
                try {
                    responseContext.setExpiredTime(Long.parseLong(str5));
                } catch (Exception unused2) {
                }
            }
        }
        if (responseContext.getExpiredTime() == 0) {
            responseContext.setExpiredTime(ResponseContext.getDefaultExpiredTime());
        }
    }

    public final void parseResponseHeadersCompatible(ResponseContext responseContext, Map<String, List<String>> map) {
        TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        for (Map.Entry<String, List<String>> entry : map.entrySet()) {
            if (entry != null && entry.getKey() != null) {
                treeMap.put(entry.getKey(), entry.getValue());
            }
        }
        String responseValueCompatible = getResponseValueCompatible(treeMap, "fcc-enable");
        if (!TextUtils.isEmpty(responseValueCompatible)) {
            responseContext.setEnable("true".equals(responseValueCompatible));
        }
        String responseValueCompatible2 = getResponseValueCompatible(treeMap, "fcc-url-query-rule");
        if (!TextUtils.isEmpty(responseValueCompatible2)) {
            responseContext.setRule(responseValueCompatible2);
        }
        String responseValueCompatible3 = getResponseValueCompatible(treeMap, "fcc-version");
        if (!TextUtils.isEmpty(responseValueCompatible3)) {
            responseContext.setVersion(responseValueCompatible3);
        }
        String responseValueCompatible4 = getResponseValueCompatible(treeMap, "fcc-expire-time");
        if (!TextUtils.isEmpty(responseValueCompatible4)) {
            try {
                responseContext.setExpiredTime(Long.parseLong(responseValueCompatible4));
            } catch (Exception unused) {
            }
        }
        String responseValueCompatible5 = getResponseValueCompatible(treeMap, "fcc-no-store-cache");
        if (!TextUtils.isEmpty(responseValueCompatible5)) {
            responseContext.setNoStorageCache(TextUtils.equals(responseValueCompatible5.toLowerCase(), "true"));
        }
        if (responseContext.getExpiredTime() == 0) {
            responseContext.setExpiredTime(ResponseContext.getDefaultExpiredTime());
        }
    }

    public final String getResponseValue(Map<String, List<String>> map, String str) {
        List<String> list;
        if (map != null && map.containsKey(str) && (list = map.get(str)) != null && list.size() > 0) {
            return list.get(0);
        }
        return null;
    }

    public final String getResponseValueCompatible(Map<String, List<String>> map, String str) {
        String responseValue = getResponseValue(map, str);
        if (!TextUtils.isEmpty(responseValue)) {
            return responseValue;
        }
        return getResponseValue(map, "mtop-" + str);
    }

    public final void reportFirstChunkCache(String str, int i) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("url", (Object) str);
        jSONObject.put("type", (Object) Integer.valueOf(i));
        AppMonitorUtil.commitSuccess("firstChunkCache", jSONObject.toJSONString());
    }
}
