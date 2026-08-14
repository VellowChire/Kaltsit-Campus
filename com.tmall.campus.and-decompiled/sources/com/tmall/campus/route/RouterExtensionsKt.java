package com.tmall.campus.route;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ali.user.mobile.utils.UTConstans;
import com.bytedance.pangle.provider.ContentProviderManager;
import com.didi.drouter.api.DRouter;
import com.didi.drouter.router.Request;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.SpmManager;
import com.tmall.campus.utils.extensions.StringExtensionsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: RouterExtensions.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0019\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0006\u0010\u0005\u001a\u0019\u0010\u0006\u001a\u00020\u0003*\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0006\u0010\b\u001a\u0019\u0010\t\u001a\u00020\u0003*\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\t\u0010\b\u001a\u0019\u0010\u000b\u001a\u00020\n*\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0019\u0010\u0006\u001a\u00020\u0003*\u00020\u00102\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0006\u0010\u0011\u001a\u001b\u0010\u0013\u001a\u00020\u0003*\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0013\u0010\u0011\u001a\u001b\u0010\u0013\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0013\u0010\u0005\"\u001d\u0010\u0019\u001a\u0004\u0018\u00010\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m86443d2 = {"Landroid/app/Activity;", "", "url", "", "navigateToWebView", "(Landroid/app/Activity;Ljava/lang/String;)V", "openWebViewUrl", "Landroid/content/Context;", "(Landroid/content/Context;Ljava/lang/String;)V", "openSystemBrowser", "", "openDeepLink", "(Landroid/content/Context;Ljava/lang/String;)Z", "Lcom/didi/drouter/router/Request;", "buildOpenWebViewUrlRequest", "(Ljava/lang/String;)Lcom/didi/drouter/router/Request;", "Landroidx/fragment/app/Fragment;", "(Landroidx/fragment/app/Fragment;Ljava/lang/String;)V", ContentProviderManager.PROVIDER_URI, "openPage", "Lcom/tmall/campus/route/INavigator;", "navigator$delegate", "Lkotlin/Lazy;", "getNavigator", "()Lcom/tmall/campus/route/INavigator;", "navigator", "campus_route_release"}, m86444k = 2, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nRouterExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RouterExtensions.kt\ncom/tmall/campus/route/RouterExtensionsKt\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,147:1\n29#2:148\n29#2:149\n29#2:151\n29#2:152\n29#2:153\n29#2:154\n1#3:150\n*S KotlinDebug\n*F\n+ 1 RouterExtensions.kt\ncom/tmall/campus/route/RouterExtensionsKt\n*L\n73#1:148\n80#1:149\n94#1:151\n114#1:152\n128#1:153\n141#1:154\n*E\n"})
public final class RouterExtensionsKt {

    @NotNull
    public static final Lazy navigator$delegate = LazyKt__LazyJVMKt.lazy(new Function0<INavigator>() { // from class: com.tmall.campus.route.RouterExtensionsKt$navigator$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final INavigator invoke() {
            return (INavigator) DRouter.build(INavigator.class).getService(new Object[0]);
        }
    });

    public static final INavigator getNavigator() {
        return (INavigator) navigator$delegate.getValue();
    }

    public static final void navigateToWebView(@NotNull Activity activity, @NotNull String url) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Intrinsics.checkNotNullParameter(url, "url");
        if (StringsKt__StringsJVMKt.isBlank(url)) {
            return;
        }
        try {
            buildOpenWebViewUrlRequest(url).start(activity);
        } catch (Exception e) {
            e.printStackTrace();
            RouteTracker.INSTANCE.reportError(url, String.valueOf(e.getMessage()));
        }
    }

    public static final void openSystemBrowser(@NotNull Context context, @NotNull String url) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(url, "url");
        Uri uri = Uri.parse(url);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
        context.startActivity(new Intent("android.intent.action.VIEW", uri));
    }

    public static final void openWebViewUrl(@NotNull Activity activity, @NotNull String url) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Intrinsics.checkNotNullParameter(url, "url");
        if (StringsKt__StringsJVMKt.isBlank(url)) {
            return;
        }
        try {
            buildOpenWebViewUrlRequest(url).start(activity);
        } catch (Exception e) {
            e.printStackTrace();
            RouteTracker.INSTANCE.reportError(url, String.valueOf(e.getMessage()));
        }
    }

    public static final void openWebViewUrl(@NotNull Context context, @NotNull String url) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(url, "url");
        if (StringsKt__StringsJVMKt.isBlank(url)) {
            return;
        }
        try {
            Context application = context instanceof Activity ? (Activity) context : null;
            if (application == null) {
                application = AppInfo.INSTANCE.getApplication();
            }
            buildOpenWebViewUrlRequest(url).start(application);
        } catch (Exception e) {
            e.printStackTrace();
            RouteTracker.INSTANCE.reportError(url, String.valueOf(e.getMessage()));
        }
    }

    public static final boolean openDeepLink(@NotNull Context context, @NotNull String url) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            Uri uri = Uri.parse(url);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
            Intent intent = new Intent("android.intent.action.VIEW", uri);
            intent.addFlags(268435456);
            context.startActivity(intent);
            return true;
        } catch (ActivityNotFoundException e) {
            e.printStackTrace();
            return false;
        }
    }

    @NotNull
    public static final Request buildOpenWebViewUrlRequest(@NotNull String url) {
        String strAddOrReplaceQueryParam;
        Intrinsics.checkNotNullParameter(url, "url");
        String spmCnt = SpmManager.INSTANCE.getSpmCnt();
        if (spmCnt == null || (strAddOrReplaceQueryParam = StringExtensionsKt.addOrReplaceQueryParam(url, UTConstans.Args.UT_SPM, spmCnt)) == null) {
            strAddOrReplaceQueryParam = url;
        }
        Logger.d$default(Logger.INSTANCE, "WebRoute", strAddOrReplaceQueryParam, null, 4, null);
        Uri uri = Uri.parse(strAddOrReplaceQueryParam);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
        Object objPutExtra = DRouter.build(Intrinsics.areEqual(uri.getQueryParameter("webMode"), "system") ? "/system/web" : RoutePath.INSTANCE.getWebPath(url)).putExtra("url", strAddOrReplaceQueryParam);
        Intrinsics.checkNotNullExpressionValue(objPutExtra, "putExtra(...)");
        return (Request) objPutExtra;
    }

    public static final void openWebViewUrl(@NotNull Fragment fragment, @NotNull String url) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(url, "url");
        if (StringsKt__StringsJVMKt.isBlank(url)) {
            return;
        }
        try {
            FragmentActivity activity = fragment.getActivity();
            if (activity != null) {
                buildOpenWebViewUrlRequest(url).start(activity);
            }
        } catch (Exception e) {
            e.printStackTrace();
            RouteTracker.INSTANCE.reportError(url, String.valueOf(e.getMessage()));
        }
    }

    public static final void openPage(@NotNull Fragment fragment, @Nullable String str) {
        INavigator navigator;
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        if (str == null || StringsKt__StringsJVMKt.isBlank(str)) {
            return;
        }
        try {
            FragmentActivity activity = fragment.getActivity();
            if (activity == null || (navigator = getNavigator()) == null) {
                return;
            }
            Uri uri = Uri.parse(str);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
            navigator.openPage(activity, uri);
        } catch (Exception e) {
            e.printStackTrace();
            RouteTracker.INSTANCE.reportError(str, String.valueOf(e.getMessage()));
        }
    }

    public static final void openPage(@NotNull Activity activity, @Nullable String str) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        if (str == null || StringsKt__StringsJVMKt.isBlank(str)) {
            return;
        }
        try {
            INavigator navigator = getNavigator();
            if (navigator != null) {
                Uri uri = Uri.parse(str);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
                navigator.openPage(activity, uri);
            }
        } catch (Exception e) {
            e.printStackTrace();
            RouteTracker.INSTANCE.reportError(str, String.valueOf(e.getMessage()));
        }
    }
}
