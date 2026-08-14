package com.tmall.campus.bizwebview.interceptor;

import android.app.Activity;
import android.taobao.windvane.webview.IWVWebView;
import com.tmall.campus.bizwebview.interceptor.impl.AliPayInterceptor;
import com.tmall.campus.bizwebview.interceptor.impl.DeepLinkInterceptor;
import com.tmall.campus.bizwebview.interceptor.impl.ForbiddenRedirectInterceptor;
import com.tmall.campus.bizwebview.interceptor.impl.NativeStackInterceptor;
import com.tmall.campus.bizwebview.interceptor.impl.NavigatorInterceptor;
import com.tmall.campus.bizwebview.interceptor.impl.RedirectInterceptor;
import com.tmall.campus.bizwebview.interceptor.impl.WVEmbedInterceptor;
import com.tmall.campus.bizwebview.interceptor.impl.WebTaoBaoLoginInterceptor;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Interceptors.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u00020\u0006H\u0016J,\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m86443d2 = {"Lcom/tmall/campus/bizwebview/interceptor/Interceptors;", "Lcom/tmall/campus/bizwebview/interceptor/IUrlInterceptor;", "()V", "initInterceptors", "", "init", "", "process", "", "activity", "Landroid/app/Activity;", "webview", "Landroid/taobao/windvane/webview/IWVWebView;", "url", "", "rootUrl", "biz_webview_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nInterceptors.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Interceptors.kt\ncom/tmall/campus/bizwebview/interceptor/Interceptors\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,36:1\n1855#2,2:37\n1855#2,2:39\n*S KotlinDebug\n*F\n+ 1 Interceptors.kt\ncom/tmall/campus/bizwebview/interceptor/Interceptors\n*L\n22#1:37,2\n29#1:39,2\n*E\n"})
public final class Interceptors implements IUrlInterceptor {

    @NotNull
    public static final Interceptors INSTANCE = new Interceptors();

    @NotNull
    public static final List<IUrlInterceptor> initInterceptors = CollectionsKt__CollectionsKt.listOf((Object[]) new IUrlInterceptor[]{NativeStackInterceptor.INSTANCE, DeepLinkInterceptor.INSTANCE, RedirectInterceptor.INSTANCE, ForbiddenRedirectInterceptor.INSTANCE, WVEmbedInterceptor.INSTANCE, NavigatorInterceptor.INSTANCE, WebTaoBaoLoginInterceptor.INSTANCE, AliPayInterceptor.INSTANCE});

    @Override // com.tmall.campus.bizwebview.interceptor.IUrlInterceptor
    public void init() {
        try {
            Iterator<T> it = initInterceptors.iterator();
            while (it.hasNext()) {
                ((IUrlInterceptor) it.next()).init();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.tmall.campus.bizwebview.interceptor.IUrlInterceptor
    public boolean process(@Nullable Activity activity, @NotNull IWVWebView webview, @NotNull String url, @Nullable String rootUrl) {
        Intrinsics.checkNotNullParameter(webview, "webview");
        Intrinsics.checkNotNullParameter(url, "url");
        Iterator<T> it = initInterceptors.iterator();
        while (it.hasNext()) {
            if (((IUrlInterceptor) it.next()).process(activity, webview, url, rootUrl)) {
                return true;
            }
        }
        return false;
    }
}
