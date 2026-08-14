package com.huawei.hms.framework.network.grs;

import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.network.restclient.hianalytics.RCEventListener;
import com.huawei.hms.framework.network.restclient.hwhttp.Interceptor;
import com.huawei.hms.framework.network.restclient.hwhttp.RealInterceptorChain;
import com.huawei.hms.framework.network.restclient.hwhttp.Request;
import com.huawei.hms.framework.network.restclient.hwhttp.Response;
import com.huawei.hms.framework.network.restclient.hwhttp.plugin.PluginInterceptor;
import com.huawei.hms.framework.network.restclient.hwhttp.url.HttpUrl;

/* JADX INFO: renamed from: com.huawei.hms.framework.network.grs.f */
/* JADX INFO: loaded from: classes5.dex */
public class C12605f implements PluginInterceptor {

    /* JADX INFO: renamed from: a */
    private static final String f53258a = "f";

    public Response intercept(Interceptor.Chain chain) {
        RealInterceptorChain realInterceptorChain = (RealInterceptorChain) chain;
        Request request = realInterceptorChain.request();
        String url = request.getUrl().getUrl();
        if (!GrsManager.isGRSSchema(url)) {
            return realInterceptorChain.proceed(request);
        }
        String str = f53258a;
        Logger.m56459v(str, "request url is grs schema.");
        RCEventListener rCEventListener = realInterceptorChain.getRCEventListener();
        rCEventListener.convertGrsStart(url);
        String grs = GrsManager.getInstance().parseGrs(url);
        Request requestBuild = request.newBuilder().url(new HttpUrl(grs)).build();
        Logger.m56460v(str, "origin url is grs schema and by intercepted,and now request is:%s", requestBuild.toString());
        rCEventListener.convertGrsEnd(grs);
        return realInterceptorChain.proceed(requestBuild);
    }

    public String pluginName() {
        return C12605f.class.getSimpleName();
    }
}
