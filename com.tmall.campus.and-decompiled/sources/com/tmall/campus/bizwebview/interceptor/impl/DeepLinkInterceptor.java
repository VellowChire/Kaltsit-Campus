package com.tmall.campus.bizwebview.interceptor.impl;

import android.app.Activity;
import android.net.Uri;
import android.taobao.windvane.webview.IWVWebView;
import com.alibaba.fastjson.JSON;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.tmall.campus.bizwebview.interceptor.BaseUrlInterceptor;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.utils.DeepLinkUtils;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: DeepLinkInterceptor.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ3\u0010\u000b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003H\u0014¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0013\u001a\u00020\u00122\u0006\u0010\b\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0015\u001a\u00020\n2\b\u0010\b\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0017\u0010\u0016R\u0016\u0010\u0018\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u001a¨\u0006\u001d"}, m86443d2 = {"Lcom/tmall/campus/bizwebview/interceptor/impl/DeepLinkInterceptor;", "Lcom/tmall/campus/bizwebview/interceptor/BaseUrlInterceptor;", "", "", "Landroid/app/Activity;", "activity", "Landroid/taobao/windvane/webview/IWVWebView;", "webview", "url", "rootUrl", "", "process", "(Landroid/app/Activity;Landroid/taobao/windvane/webview/IWVWebView;Ljava/lang/String;Ljava/lang/String;)Z", "getConfigKey", "()Ljava/lang/String;", WeexContainerFragment.KEY_CONFIG, "parseConfigData", "(Ljava/lang/String;)Ljava/util/List;", "", "updateTBOpen", "(Ljava/lang/String;Ljava/lang/String;)V", "getTBOpenQuery", "(Ljava/lang/String;)Z", "isTaoBaoOpen", "tbOpenEnable", "Z", "Ljava/lang/String;", "<init>", "()V", "biz_webview_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nDeepLinkInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeepLinkInterceptor.kt\ncom/tmall/campus/bizwebview/interceptor/impl/DeepLinkInterceptor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,73:1\n1#2:74\n*E\n"})
public final class DeepLinkInterceptor extends BaseUrlInterceptor<List<? extends String>> {

    @NotNull
    public static final DeepLinkInterceptor INSTANCE = new DeepLinkInterceptor();

    @Nullable
    public static String rootUrl;
    public static volatile boolean tbOpenEnable;

    public final void updateTBOpen(String url, String rootUrl2) {
        if (Intrinsics.areEqual(rootUrl, rootUrl2)) {
            tbOpenEnable = tbOpenEnable || getTBOpenQuery(rootUrl2) || getTBOpenQuery(url);
            Logger.d$default(Logger.INSTANCE, "DeepLinkInterceptor", "root url no change: " + rootUrl2 + ", tbOpenEnable: " + tbOpenEnable, null, 4, null);
            return;
        }
        tbOpenEnable = getTBOpenQuery(rootUrl2);
        rootUrl = rootUrl2;
        Logger.d$default(Logger.INSTANCE, "DeepLinkInterceptor", "root url change: " + rootUrl2 + ", tbOpenEnable: " + tbOpenEnable, null, 4, null);
    }

    @Override // com.tmall.campus.bizwebview.interceptor.IUrlInterceptor
    public boolean process(@Nullable Activity activity, @NotNull IWVWebView webview, @NotNull String url, @Nullable String rootUrl2) {
        Object obj;
        Intrinsics.checkNotNullParameter(webview, "webview");
        Intrinsics.checkNotNullParameter(url, "url");
        boolean z = false;
        if (url.length() == 0) {
            return false;
        }
        updateTBOpen(url, rootUrl2);
        List<? extends String> configInfo = getConfigInfo();
        if (configInfo != null) {
            Iterator<T> it = configInfo.iterator();
            while (true) {
                obj = null;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (StringsKt__StringsJVMKt.startsWith$default(url, (String) next, false, 2, null)) {
                    obj = next;
                    break;
                }
            }
            if (((String) obj) != null) {
                Logger logger = Logger.INSTANCE;
                Logger.d$default(logger, "DeepLinkInterceptor", "process deeplink: " + url, null, 4, null);
                z = true;
                if (isTaoBaoOpen(url) && !tbOpenEnable) {
                    Logger.d$default(logger, "DeepLinkInterceptor", "this webpage not support tbopen!", null, 4, null);
                    return true;
                }
                String strTryFix = SamsungStoreFixUtils.INSTANCE.tryFix(url);
                DeepLinkUtils.INSTANCE.openDeepLink(strTryFix, activity);
                Logger.d$default(logger, "DeepLinkInterceptor", "open deeplink: " + strTryFix, null, 4, null);
            }
        }
        return z;
    }

    public final boolean getTBOpenQuery(String url) {
        if (url == null) {
            return false;
        }
        try {
            String queryParameter = Uri.parse(url).getQueryParameter("tbopen");
            if (queryParameter != null && queryParameter.length() != 0) {
                return Boolean.parseBoolean(queryParameter);
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public final boolean isTaoBaoOpen(String url) {
        return StringsKt__StringsJVMKt.startsWith$default(url, "tbopen", false, 2, null);
    }

    @Override // com.tmall.campus.bizwebview.interceptor.BaseUrlInterceptor
    @NotNull
    public String getConfigKey() {
        return "deep_link_protocols";
    }

    @Override // com.tmall.campus.bizwebview.interceptor.BaseUrlInterceptor
    @Nullable
    public List<? extends String> parseConfigData(@Nullable String config) {
        try {
            return JSON.parseArray(ConfigUtils.readStringConfig("deep_link_protocols", ""), String.class);
        } catch (Exception unused) {
            return null;
        }
    }
}
