package com.tmall.campus.home.store;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.didi.drouter.api.DRouter;
import com.taobao.android.dinamicx.widget.XQRichTextView;
import com.tmall.campus.route.INavigator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: NavigatorHelper.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u0012\u0010\u0006\u001a\u00020\u0007*\u00020\b2\u0006\u0010\t\u001a\u00020\n\"\u001d\u0010\u0000\u001a\u0004\u0018\u00010\u00018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u000b"}, m86443d2 = {"navigator", "Lcom/tmall/campus/route/INavigator;", "getNavigator", "()Lcom/tmall/campus/route/INavigator;", "navigator$delegate", "Lkotlin/Lazy;", XQRichTextView.E_OPEN_URL, "", "Landroid/view/View;", "url", "", "biz_home_release"}, m86444k = 2, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nNavigatorHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavigatorHelper.kt\ncom/tmall/campus/home/store/NavigatorHelperKt\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,13:1\n29#2:14\n*S KotlinDebug\n*F\n+ 1 NavigatorHelper.kt\ncom/tmall/campus/home/store/NavigatorHelperKt\n*L\n11#1:14\n*E\n"})
public final class NavigatorHelperKt {

    @NotNull
    public static final Lazy navigator$delegate = LazyKt__LazyJVMKt.lazy(new Function0<INavigator>() { // from class: com.tmall.campus.home.store.NavigatorHelperKt$navigator$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final INavigator invoke() {
            return (INavigator) DRouter.build(INavigator.class).getService(new Object[0]);
        }
    });

    public static final INavigator getNavigator() {
        return (INavigator) navigator$delegate.getValue();
    }

    public static final void openUrl(@NotNull View view, @NotNull String url) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(url, "url");
        INavigator navigator = getNavigator();
        if (navigator != null) {
            Context context = view.getContext();
            Uri uri = Uri.parse(url);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
            navigator.openPage(context, uri);
        }
    }
}
