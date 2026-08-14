package com.tmall.campus.webview.mtop;

import java.util.HashMap;
import kotlin.Metadata;
import mtopsdk.mtop.intf.IWVRequestInterceptor;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SiteRequestInterceptor.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0005¢\u0006\u0002\u0010\u0002J4\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\n"}, m86443d2 = {"Lcom/tmall/campus/webview/mtop/SiteRequestInterceptor;", "Lmtopsdk/mtop/intf/IWVRequestInterceptor;", "()V", "intercept", "Ljava/util/HashMap;", "", "api", "version", "url", "Companion", "campus_webview_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class SiteRequestInterceptor implements IWVRequestInterceptor {
    @Override // mtopsdk.mtop.intf.IWVRequestInterceptor
    @Nullable
    public HashMap<String, String> intercept(@Nullable String api, @Nullable String version, @Nullable String url) {
        if (H5LoginStatusDispatcher.useTBLoginStatus(api, url)) {
            return null;
        }
        HashMap<String, String> map = new HashMap<>();
        map.put("accountSite", "tmall-campus");
        return map;
    }
}
