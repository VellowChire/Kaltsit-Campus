package com.taobao.themis.web.utils;

import android.net.Uri;
import android.taobao.windvane.export.network.IPrefetchMatcher;
import android.taobao.windvane.export.network.NetworkService;
import android.taobao.windvane.export.network.Request;
import android.text.TextUtils;
import com.taobao.themis.kernel.basic.TMSLogger;
import com.taobao.themis.kernel.utils.TMSConfigUtils;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import mtopsdk.common.util.SymbolExpUtil;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: HTMLPrefetchJob.kt */
/* JADX INFO: loaded from: classes7.dex */
public final class HTMLPrefetchJob implements Serializable {

    @NotNull
    public static final HTMLPrefetchJob INSTANCE = new HTMLPrefetchJob();

    @NotNull
    private static final String TAG = "HTMLPrefetchJob";

    private HTMLPrefetchJob() {
    }

    @JvmStatic
    public static final void preloadHTMLResource(@NotNull String h5Url, boolean z) {
        Intrinsics.checkNotNullParameter(h5Url, "h5Url");
        TMSLogger.m78603e(TAG, Intrinsics.stringPlus("start preloadHTMLResource tms h5Url: ", h5Url));
        NetworkService.prefetchSharedResource(new Request.Builder().setUrl(h5Url).setMethod("GET").setPrefetchMatcher(new IPrefetchMatcher() { // from class: com.taobao.themis.web.utils.HTMLPrefetchJob$preloadHTMLResource$request$1
            /* JADX WARN: Removed duplicated region for block: B:17:0x0056  */
            @Override // android.taobao.windvane.export.network.IPrefetchMatcher
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final boolean match(String str, String str2) {
                Object objM87511constructorimpl;
                Object objM87511constructorimpl2;
                TMSLogger.m78603e("HTMLPrefetchJob", Intrinsics.stringPlus("prefetch url matched. ", str));
                boolean z2 = true;
                if (str == null || !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "ignore_prefetch_query_match=true", false, 2, (Object) null)) {
                    if (HTMLPrefetchJob.enableStricterPrefetchMatch()) {
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            Uri uri = Uri.parse(str);
                            Uri uri2 = Uri.parse(str2);
                            if (!Intrinsics.areEqual(uri.getScheme(), uri2.getScheme()) || !Intrinsics.areEqual(uri.getHost(), uri2.getHost()) || !Intrinsics.areEqual(uri.getPath(), uri2.getPath()) || !HTMLPrefetchJob.isQueryContains(uri.getQuery(), uri2.getQuery())) {
                                z2 = false;
                            }
                            objM87511constructorimpl = Result.m87511constructorimpl(Boolean.valueOf(z2));
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.INSTANCE;
                            objM87511constructorimpl = Result.m87511constructorimpl(ResultKt.createFailure(th));
                        }
                        if (Result.m87514exceptionOrNullimpl(objM87511constructorimpl) != null) {
                            objM87511constructorimpl = Boolean.FALSE;
                        }
                        return ((Boolean) objM87511constructorimpl).booleanValue();
                    }
                    if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
                        Intrinsics.checkNotNull(str);
                        Intrinsics.checkNotNull(str2);
                        if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) str2, false, 2, (Object) null) || StringsKt__StringsKt.contains$default((CharSequence) str2, (CharSequence) str, false, 2, (Object) null)) {
                            return true;
                        }
                    }
                    return false;
                }
                try {
                    Result.Companion companion3 = Result.INSTANCE;
                    Uri uri3 = Uri.parse(str);
                    Uri uri4 = Uri.parse(str2);
                    if (HTMLPrefetchJob.enableStricterPrefetchMatch()) {
                        if (!Intrinsics.areEqual(uri3.getScheme(), uri4.getScheme()) || !Intrinsics.areEqual(uri3.getHost(), uri4.getHost()) || !Intrinsics.areEqual(uri3.getPath(), uri4.getPath())) {
                            z2 = false;
                        }
                        objM87511constructorimpl2 = Result.m87511constructorimpl(Boolean.valueOf(z2));
                    } else {
                        if (!Intrinsics.areEqual(uri3.getHost(), uri4.getHost()) || !Intrinsics.areEqual(uri3.getPath(), uri4.getPath())) {
                        }
                        objM87511constructorimpl2 = Result.m87511constructorimpl(Boolean.valueOf(z2));
                    }
                } catch (Throwable th2) {
                    Result.Companion companion4 = Result.INSTANCE;
                    objM87511constructorimpl2 = Result.m87511constructorimpl(ResultKt.createFailure(th2));
                }
                if (Result.m87514exceptionOrNullimpl(objM87511constructorimpl2) != null) {
                    objM87511constructorimpl2 = Boolean.FALSE;
                }
                return ((Boolean) objM87511constructorimpl2).booleanValue();
            }
        }).build());
        TMSLogger.m78603e(TAG, Intrinsics.stringPlus("finish preloadHTMLResource: ", Long.valueOf(System.currentTimeMillis())));
    }

    @JvmStatic
    public static final boolean preloadJSAPI(@NotNull String h5Url) {
        Intrinsics.checkNotNullParameter(h5Url, "h5Url");
        String strPreloadAPIWhiteList = TMSConfigUtils.preloadAPIWhiteList();
        if (TextUtils.isEmpty(strPreloadAPIWhiteList)) {
            return false;
        }
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) strPreloadAPIWhiteList, new String[]{SymbolExpUtil.SYMBOL_COMMA}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listSplit$default) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (StringsKt__StringsKt.contains$default((CharSequence) h5Url, (CharSequence) it.next(), false, 2, (Object) null)) {
                    preloadHTMLResource(h5Url, false);
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @JvmStatic
    public static final boolean isQueryContains(String str, String str2) {
        if (str == null) {
            return str2 == null;
        }
        if (str2 == null) {
            return false;
        }
        return StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) str2, false, 2, (Object) null) || StringsKt__StringsKt.contains$default((CharSequence) str2, (CharSequence) str, false, 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @JvmStatic
    public static final boolean enableStricterPrefetchMatch() {
        return TMSConfigUtils.getBooleanConfigLocal("themis_common_config", "enableStricterPrefetchMatch", Boolean.TRUE);
    }
}
