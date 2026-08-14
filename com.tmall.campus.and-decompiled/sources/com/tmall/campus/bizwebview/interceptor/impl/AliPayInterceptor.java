package com.tmall.campus.bizwebview.interceptor.impl;

import android.app.Activity;
import android.taobao.windvane.webview.IWVWebView;
import com.alibaba.fastjson.JSON;
import com.alipay.sdk.app.H5PayCallback;
import com.alipay.sdk.app.PayTask;
import com.alipay.sdk.util.H5PayResultModel;
import com.tmall.campus.bizwebview.interceptor.BaseUrlInterceptor;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.webview.WebTracker;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AliPayInterceptor.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\r\u0010\u000eJ3\u0010\u000b\u001a\u00020\n2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000f"}, m86443d2 = {"Lcom/tmall/campus/bizwebview/interceptor/impl/AliPayInterceptor;", "Lcom/tmall/campus/bizwebview/interceptor/BaseUrlInterceptor;", "", "Landroid/app/Activity;", "activity", "Landroid/taobao/windvane/webview/IWVWebView;", "webview", "", "url", "rootUrl", "", "process", "(Landroid/app/Activity;Landroid/taobao/windvane/webview/IWVWebView;Ljava/lang/String;Ljava/lang/String;)Z", "<init>", "()V", "biz_webview_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class AliPayInterceptor extends BaseUrlInterceptor<Unit> {

    @NotNull
    public static final AliPayInterceptor INSTANCE = new AliPayInterceptor();

    @Override // com.tmall.campus.bizwebview.interceptor.IUrlInterceptor
    public boolean process(@Nullable Activity activity, @NotNull IWVWebView webview, @NotNull final String url, @Nullable String rootUrl) {
        Intrinsics.checkNotNullParameter(webview, "webview");
        Intrinsics.checkNotNullParameter(url, "url");
        return new PayTask(activity).payInterceptorWithUrl(url, true, new H5PayCallback() { // from class: com.tmall.campus.bizwebview.interceptor.impl.AliPayInterceptor$$ExternalSyntheticLambda0
            @Override // com.alipay.sdk.app.H5PayCallback
            public final void onPayResult(H5PayResultModel h5PayResultModel) {
                AliPayInterceptor.process$lambda$0(url, h5PayResultModel);
            }
        });
    }

    public static final void process$lambda$0(String url, H5PayResultModel h5PayResultModel) {
        Intrinsics.checkNotNullParameter(url, "$url");
        if (AppInfo.INSTANCE.isDebug()) {
            Logger logger = Logger.INSTANCE;
            String jSONString = JSON.toJSONString(h5PayResultModel);
            Intrinsics.checkNotNullExpressionValue(jSONString, "toJSONString(...)");
            Logger.d$default(logger, "AliPayInterceptor", jSONString, null, 4, null);
        }
        WebTracker webTracker = WebTracker.INSTANCE;
        String resultCode = h5PayResultModel.resultCode;
        Intrinsics.checkNotNullExpressionValue(resultCode, "resultCode");
        String returnUrl = h5PayResultModel.returnUrl;
        Intrinsics.checkNotNullExpressionValue(returnUrl, "returnUrl");
        webTracker.report("alipay", url, resultCode, returnUrl);
    }
}
