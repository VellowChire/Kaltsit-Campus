package com.tmall.campus.bizwebview.interceptor.impl;

import com.byazt.p549nr.BaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: SamsungStoreFixUtils.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\b"}, m86443d2 = {"Lcom/tmall/campus/bizwebview/interceptor/impl/SamsungStoreFixUtils;", "", "", "url", "tryFix", "(Ljava/lang/String;)Ljava/lang/String;", "<init>", "()V", "biz_webview_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class SamsungStoreFixUtils {

    @NotNull
    public static final SamsungStoreFixUtils INSTANCE = new SamsungStoreFixUtils();

    @NotNull
    public final String tryFix(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return (StringsKt__StringsJVMKt.startsWith$default(url, "intent://", false, 2, null) && StringsKt__StringsKt.contains$default((CharSequence) url, (CharSequence) BaseConstants.MARKET_SCHEME_SAMSUNG, false, 2, (Object) null)) ? StringsKt__StringsJVMKt.replace$default(url, "intent://", "samsungapps://", false, 4, (Object) null) : url;
    }
}
