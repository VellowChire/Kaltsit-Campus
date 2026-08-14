package com.taobao.android.weex_framework.common;

import com.taobao.android.weex_framework.devtool.NetworkResourceType;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public class MUSRequest {
    public static final int DEFAULT_TIMEOUT_MS = 3000;
    private static final AtomicInteger globalTraceId = new AtomicInteger(0);
    public String body;
    public String method;
    public RequestContext requestContext;
    public double startTime;
    public String url;
    public double zcacheEndTime;
    public final Map<String, String> params = new ConcurrentHashMap();
    public int timeOutMs = 3000;
    public boolean disableZCache = false;
    public final String traceId = "WX_Req_" + globalTraceId.incrementAndGet();

    public static class RequestContext {
        public int instanceId;
        public NetworkResourceType resourceType;

        public RequestContext(NetworkResourceType networkResourceType, int i) {
            this.instanceId = i;
            this.resourceType = networkResourceType;
        }
    }
}
