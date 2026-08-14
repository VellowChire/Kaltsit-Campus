package com.baidu.passbqt.http;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.passbqt.common.Log;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public class PassHttpClient {

    /* JADX INFO: renamed from: a */
    public static final int f22045a;

    /* JADX INFO: renamed from: b */
    public static final int f22046b;

    /* JADX INFO: renamed from: c */
    public static final AtomicInteger f22047c;

    /* JADX INFO: renamed from: d */
    public static final ThreadFactory f22048d;

    /* JADX INFO: renamed from: e */
    public static final ThreadPoolExecutor f22049e;

    /* JADX INFO: renamed from: f */
    public static final PassHttpClient f22050f;

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        f22045a = iAvailableProcessors;
        int i = iAvailableProcessors > 64 ? iAvailableProcessors / 2 : 32;
        f22046b = i;
        f22047c = new AtomicInteger();
        ThreadFactory threadFactory = new ThreadFactory() { // from class: com.baidu.passbqt.http.PassHttpClient.1

            /* JADX INFO: renamed from: a */
            public final AtomicInteger f22051a = new AtomicInteger(1);

            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                return new Thread(runnable, "pass_net_thread#" + this.f22051a.getAndIncrement());
            }
        };
        f22048d = threadFactory;
        f22050f = new PassHttpClient();
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(i, i, 60L, TimeUnit.SECONDS, new PriorityBlockingQueue(), threadFactory);
        f22049e = threadPoolExecutor;
        threadPoolExecutor.allowCoreThreadTimeOut(true);
    }

    /* JADX INFO: renamed from: a */
    public static PassHttpClient m18879a() {
        return f22050f;
    }

    /* JADX INFO: renamed from: a */
    public PassHttpClientRequest m18880a(Context context, PassHttpParamDTO passHttpParamDTO, HttpResponseHandler httpResponseHandler) {
        try {
            m18883a(context, passHttpParamDTO);
            return m18882a(Method.GET, context, passHttpParamDTO, httpResponseHandler);
        } catch (Exception e) {
            Log.m18847d("PASSPORT", "get ex=" + e.getMessage());
            if (httpResponseHandler == null) {
                return null;
            }
            httpResponseHandler.m18860c(e, e.getMessage());
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m18883a(Context context, PassHttpParamDTO passHttpParamDTO) {
        if (context == null) {
            throw new IllegalArgumentException("Invalid context argument");
        }
        if (passHttpParamDTO == null || TextUtils.isEmpty(passHttpParamDTO.f22059a)) {
            throw new IllegalArgumentException("paramDTO can't be null or paramDTO.url can't be empty");
        }
    }

    /* JADX INFO: renamed from: a */
    public final PassHttpClientRequest m18882a(Method method, Context context, PassHttpParamDTO passHttpParamDTO, HttpResponseHandler httpResponseHandler) {
        return m18881a(method, context, passHttpParamDTO, null, httpResponseHandler);
    }

    /* JADX INFO: renamed from: a */
    public final PassHttpClientRequest m18881a(Method method, Context context, PassHttpParamDTO passHttpParamDTO, HttpRequestHandler httpRequestHandler, HttpResponseHandler httpResponseHandler) {
        PassHttpClientRequest passHttpClientRequest = new PassHttpClientRequest(method, context, passHttpParamDTO, f22047c.incrementAndGet(), httpRequestHandler, httpResponseHandler);
        f22049e.execute(passHttpClientRequest);
        return passHttpClientRequest;
    }
}
