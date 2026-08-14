package com.taobao.slide.probe;

import android.text.TextUtils;
import anet.channel.request.Request;
import anetwork.channel.interceptor.Callback;
import anetwork.channel.interceptor.Interceptor;
import com.taobao.slide.core.SlideLoadEngine;
import com.taobao.slide.task.UpdateTask;
import com.taobao.slide.util.SLog;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes6.dex */
public class SlideInterceptor implements Interceptor {
    public SlideLoadEngine engine;

    public SlideInterceptor(SlideLoadEngine slideLoadEngine) {
        this.engine = slideLoadEngine;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0033, code lost:
    
        r3 = java.lang.String.format("%s=%s&%s=%s", "appKey", r8.engine.getConfig().getAppKey(), "ver", r8.engine.getCurVersion());
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0060, code lost:
    
        if (android.text.TextUtils.isEmpty(r3) != false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0062, code lost:
    
        r0 = r9.request().newBuilder().addHeader("A-SLIDER-Q", com.taobao.slide.util.CommonUtil.getEncodeValue(r3)).build();
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0080, code lost:
    
        r1 = new com.taobao.slide.probe.SlideInterceptor.C208671(r8);
     */
    @Override // anetwork.channel.interceptor.Interceptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Future intercept(final Interceptor.Chain chain) {
        Request request = chain.request();
        Callback callback = chain.callback();
        try {
            if (UpdateTask.isAllow() && !TextUtils.isEmpty(request.getHost())) {
                String[] probeHosts = this.engine.getConfig().getProbeHosts();
                int length = probeHosts.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        break;
                    }
                    if (request.getHost().contains(probeHosts[i])) {
                        break;
                    }
                    i++;
                }
            }
        } catch (Throwable th) {
            SLog.m78583e("SlideInterceptor", "intercept", th, new Object[0]);
        }
        return chain.proceed(request, callback);
    }

    public static List<String> getHeaderFieldByKey(Map<String, List<String>> map, String str) {
        if (map != null && !map.isEmpty() && !TextUtils.isEmpty(str)) {
            for (Map.Entry<String, List<String>> entry : map.entrySet()) {
                if (str.equalsIgnoreCase(entry.getKey())) {
                    return entry.getValue();
                }
            }
        }
        return null;
    }
}
