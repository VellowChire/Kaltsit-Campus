package com.tmall.campus.bizwebview.interceptor.impl;

import android.app.Activity;
import android.taobao.windvane.webview.IWVWebView;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.tmall.campus.bizwebview.interceptor.BaseUrlInterceptor;
import com.tmall.campus.logger.Logger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ForbiddenRedirectInterceptor.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0011\u0010\u0012J3\u0010\n\u001a\u00020\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u000f\u001a\u0004\u0018\u00010\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002H\u0014¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, m86443d2 = {"Lcom/tmall/campus/bizwebview/interceptor/impl/ForbiddenRedirectInterceptor;", "Lcom/tmall/campus/bizwebview/interceptor/BaseUrlInterceptor;", "", "Landroid/app/Activity;", "activity", "Landroid/taobao/windvane/webview/IWVWebView;", "webview", "url", "rootUrl", "", "process", "(Landroid/app/Activity;Landroid/taobao/windvane/webview/IWVWebView;Ljava/lang/String;Ljava/lang/String;)Z", "getConfigKey", "()Ljava/lang/String;", WeexContainerFragment.KEY_CONFIG, "parseConfigData", "(Ljava/lang/String;)Ljava/lang/String;", "<init>", "()V", "biz_webview_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class ForbiddenRedirectInterceptor extends BaseUrlInterceptor<String> {

    @NotNull
    public static final ForbiddenRedirectInterceptor INSTANCE = new ForbiddenRedirectInterceptor();

    @Override // com.tmall.campus.bizwebview.interceptor.BaseUrlInterceptor
    @Nullable
    public String parseConfigData(@Nullable String config) {
        return config;
    }

    @Override // com.tmall.campus.bizwebview.interceptor.IUrlInterceptor
    public boolean process(@Nullable Activity activity, @NotNull IWVWebView webview, @NotNull String url, @Nullable String rootUrl) {
        Intrinsics.checkNotNullParameter(webview, "webview");
        Intrinsics.checkNotNullParameter(url, "url");
        String configInfo = getConfigInfo();
        if (configInfo == null || !new Regex(configInfo).matches(url)) {
            return false;
        }
        Logger.d$default(Logger.INSTANCE, "ForbiddenRedirectInterceptor", url + " has been forbidden!", null, 4, null);
        return true;
    }

    @Override // com.tmall.campus.bizwebview.interceptor.BaseUrlInterceptor
    @NotNull
    public String getConfigKey() {
        return "forbidden_web_url";
    }
}
