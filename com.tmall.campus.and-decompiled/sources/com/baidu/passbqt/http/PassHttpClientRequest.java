package com.baidu.passbqt.http;

import android.content.Context;
import com.baidu.passbqt.common.Log;

/* JADX INFO: loaded from: classes2.dex */
public class PassHttpClientRequest implements Comparable<PassHttpClientRequest>, Runnable {

    /* JADX INFO: renamed from: a */
    public Context f22052a;

    /* JADX INFO: renamed from: b */
    public HttpResponseHandler f22053b;

    /* JADX INFO: renamed from: d */
    public PassHttpParamDTO f22054d;

    /* JADX INFO: renamed from: e */
    public Method f22055e;

    /* JADX INFO: renamed from: f */
    public volatile boolean f22056f = false;

    /* JADX INFO: renamed from: h */
    public int f22057h;

    public PassHttpClientRequest(Method method, Context context, PassHttpParamDTO passHttpParamDTO, int i, HttpRequestHandler httpRequestHandler, HttpResponseHandler httpResponseHandler) {
        this.f22057h = i;
        this.f22055e = method;
        this.f22052a = context;
        this.f22054d = passHttpParamDTO;
        this.f22053b = httpResponseHandler;
    }

    @Override // java.lang.Runnable
    public void run() {
        HttpResponseHandler httpResponseHandler = this.f22053b;
        if (httpResponseHandler != null) {
            httpResponseHandler.m18858c();
        }
        Log.m18847d("PassHttpClientRequest", "network request already run");
        try {
            new HttpStack().m18862a((HttpRequestHandler) null).m18867a(this);
        } catch (Exception e) {
            Log.m18847d("PassHttpClientRequest", "PassHttpClientRequestrun " + e.getMessage());
            HttpResponseHandler httpResponseHandler2 = this.f22053b;
            if (httpResponseHandler2 != null) {
                httpResponseHandler2.m18857b(e, e.getMessage());
            }
        }
        HttpResponseHandler httpResponseHandler3 = this.f22053b;
        if (httpResponseHandler3 != null) {
            httpResponseHandler3.m18861d();
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(PassHttpClientRequest passHttpClientRequest) {
        ReqPriority reqPriority = this.f22054d.f22065g;
        ReqPriority reqPriority2 = passHttpClientRequest.f22054d.f22065g;
        return reqPriority == reqPriority2 ? this.f22057h - passHttpClientRequest.f22057h : reqPriority2.ordinal() - reqPriority.ordinal();
    }
}
