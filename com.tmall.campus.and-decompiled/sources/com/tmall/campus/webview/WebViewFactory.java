package com.tmall.campus.webview;

import android.content.Context;
import android.taobao.windvane.extra.p001uc.WVUCUtils;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.webview.holder.WebViewHolder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: WebViewFactory.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\b\u0010\u0007\u001a\u00020\bH\u0002¨\u0006\t"}, m86443d2 = {"Lcom/tmall/campus/webview/WebViewFactory;", "", "()V", "genWebView", "Lcom/tmall/campus/webview/holder/WebViewHolder;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "isSupportUC", "", "campus_webview_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nWebViewFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WebViewFactory.kt\ncom/tmall/campus/webview/WebViewFactory\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,29:1\n1#2:30\n*E\n"})
public final class WebViewFactory {

    @NotNull
    public static final WebViewFactory INSTANCE = new WebViewFactory();

    public final boolean isSupportUC() {
        if (!WVUCUtils.isArchContains("x86")) {
            return true;
        }
        WebTracker.INSTANCE.report("init", "not support for x86 devices");
        return false;
    }

    @NotNull
    public final WebViewHolder genWebView(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (isSupportUC()) {
            return new WebViewHolder(context, WebkitType.f71544UC);
        }
        return new WebViewHolder(context, WebkitType.CHROMIUM);
    }
}
