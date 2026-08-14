package com.tmall.campus.bizwebview.plugin;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.webview.IWVWebView;
import android.util.Log;
import androidx.annotation.Keep;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import com.alibaba.fastjson.JSON;
import com.alipay.sdk.p048m.p090x.C3793d;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.pangle.provider.ContentProviderManager;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.dinamicx.template.utils.DXTemplateNamePathUtil;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.login4android.broadcast.LoginAction;
import com.tmall.campus.baseschool.SchoolUtils;
import com.tmall.campus.bizwebview.R$string;
import com.tmall.campus.p1499ui.widget.dialog.NormalConfirmDialog;
import com.tmall.campus.push.NotificationUtils;
import com.tmall.campus.route.JumpPathUtils;
import com.tmall.campus.route.LocalUrlConfig;
import com.tmall.campus.route.LocalUrls;
import com.tmall.campus.route.RoutePath;
import com.tmall.campus.route.RouteTracker;
import com.tmall.campus.route.Router;
import com.tmall.campus.route.RouterExtensionsKt;
import com.tmall.campus.route.WVCallbackManager;
import com.tmall.campus.user.AtomicLoginFlow;
import com.tmall.campus.user.UserCallback;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.DeviceUtils;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import com.tmall.campus.utils.extensions.WindVaneExtensionsKt;
import com.tmall.campus.webview.event.StandardEventDispatcher;
import java.net.URLDecoder;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;
import p007cj.mobile.p015wm.permission.androidsupport.FileProvider;

/* JADX INFO: compiled from: Navigator.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001:\u00010B\t\b\u0002¢\u0006\u0004\b.\u0010/J#\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\u0007\u001a\u00020\r2\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\u000eJ+\u0010\u0010\u001a\u00020\u000f2\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0012\u001a\u0004\u0018\u00010\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0014\u0010\u0015J-\u0010\u0017\u001a\u00020\r2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0019\u0010\u0015J#\u0010\u001a\u001a\u00020\r2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ#\u0010\u001c\u001a\u00020\r2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u001c\u0010\u001bJ-\u0010\u001d\u001a\u0004\u0018\u00010\r2\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ+\u0010 \u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\r0\u001fH\u0002¢\u0006\u0004\b \u0010!J\u0019\u0010\"\u001a\u0004\u0018\u00010\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\"\u0010#J\u0019\u0010$\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b$\u0010\u0015J\u0019\u0010%\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b%\u0010\u0015J\u001a\u0010&\u001a\u00020\u000f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0082@¢\u0006\u0004\b&\u0010'J!\u0010*\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b*\u0010+J%\u0010,\u001a\u0004\u0018\u00010\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b,\u0010-¨\u00061"}, m86443d2 = {"Lcom/tmall/campus/bizwebview/plugin/Navigator;", "", "", "params", "Landroid/taobao/windvane/jsbridge/WVCallBackContext;", "callback", "Lkotlinx/coroutines/Job;", "openPage", "(Ljava/lang/String;Landroid/taobao/windvane/jsbridge/WVCallBackContext;)Lkotlinx/coroutines/Job;", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "Landroid/net/Uri;", ContentProviderManager.PROVIDER_URI, "", "(Landroid/content/Context;Landroid/net/Uri;Landroid/taobao/windvane/jsbridge/WVCallBackContext;)V", "", "openNativeUri", "(Landroid/content/Context;Landroid/net/Uri;Landroid/taobao/windvane/jsbridge/WVCallBackContext;)Z", "openStudentAuthPage", "(Landroid/content/Context;Landroid/taobao/windvane/jsbridge/WVCallBackContext;)Lkotlinx/coroutines/Job;", "exit", "(Landroid/taobao/windvane/jsbridge/WVCallBackContext;)V", FileProvider.ATTR_PATH, "openSystemPage", "(Landroid/content/Context;Ljava/lang/String;Landroid/taobao/windvane/jsbridge/WVCallBackContext;)V", C3793d.f5690u, "openJumpLandingPage", "(Landroid/content/Context;Landroid/taobao/windvane/jsbridge/WVCallBackContext;)V", "openSignDetailPage", "openWebUrl", "(Landroid/content/Context;Landroid/net/Uri;Landroid/taobao/windvane/jsbridge/WVCallBackContext;)Lkotlin/Unit;", "Lkotlin/Function1;", "toStudentAuthPage", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;)V", "getPagePath", "(Landroid/net/Uri;)Ljava/lang/String;", "startLogin", "bindTaobao", "showBindTaobaoConfirmDialog", "(Landroid/taobao/windvane/jsbridge/WVCallBackContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lorg/json/JSONObject;", "resultObject", "doBind", "(Landroid/taobao/windvane/jsbridge/WVCallBackContext;Lorg/json/JSONObject;)V", "appendScanQueryParam", "(Ljava/lang/String;Landroid/taobao/windvane/jsbridge/WVCallBackContext;)Ljava/lang/String;", "<init>", "()V", "NavigatorParams", "biz_webview_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nNavigator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Navigator.kt\ncom/tmall/campus/bizwebview/plugin/Navigator\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Uri.kt\nandroidx/core/net/UriKt\n+ 4 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,403:1\n1#2:404\n29#3:405\n29#3:417\n314#4,11:406\n*S KotlinDebug\n*F\n+ 1 Navigator.kt\ncom/tmall/campus/bizwebview/plugin/Navigator\n*L\n174#1:405\n393#1:417\n350#1:406,11\n*E\n"})
public final class Navigator {

    @NotNull
    public static final Navigator INSTANCE = new Navigator();

    /* JADX INFO: renamed from: com.tmall.campus.bizwebview.plugin.Navigator$openPage$1 */
    /* JADX INFO: compiled from: Navigator.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.bizwebview.plugin.Navigator$openPage$1", m86453f = "Navigator.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    @SourceDebugExtension({"SMAP\nNavigator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Navigator.kt\ncom/tmall/campus/bizwebview/plugin/Navigator$openPage$1\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,403:1\n29#2:404\n*S KotlinDebug\n*F\n+ 1 Navigator.kt\ncom/tmall/campus/bizwebview/plugin/Navigator$openPage$1\n*L\n63#1:404\n*E\n"})
    public static final class C215401 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ WVCallBackContext $callback;
        final /* synthetic */ String $params;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C215401(String str, WVCallBackContext wVCallBackContext, Continuation<? super C215401> continuation) {
            super(2, continuation);
            this.$params = str;
            this.$callback = wVCallBackContext;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C215401(this.$params, this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C215401) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            String uri;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                uri = ((NavigatorParams) JSON.parseObject(this.$params, NavigatorParams.class)).getUri();
            } catch (Exception e) {
                WindVaneExtensionsKt.safeError(this.$callback, e.getMessage());
            }
            if (uri.length() != 0) {
                Uri uri2 = Uri.parse(uri);
                Intrinsics.checkNotNullExpressionValue(uri2, "parse(this)");
                Navigator navigator = Navigator.INSTANCE;
                IWVWebView webview = this.$callback.getWebview();
                navigator.openPage(webview != null ? webview.getContext() : null, uri2, this.$callback);
                return Unit.INSTANCE;
            }
            WindVaneExtensionsKt.safeError$default(this.$callback, "invalid uri!", null, null, 6, null);
            return Unit.INSTANCE;
        }
    }

    @Nullable
    public final Job openPage(@Nullable String params, @Nullable WVCallBackContext callback) {
        if (callback != null) {
            return WindVaneExtensionsKt.launch$default(callback, Dispatchers.getIO(), null, new C215401(params, callback, null), 2, null);
        }
        return null;
    }

    public static /* synthetic */ void openPage$default(Navigator navigator, Context context, Uri uri, WVCallBackContext wVCallBackContext, int i, Object obj) {
        if ((i & 4) != 0) {
            wVCallBackContext = null;
        }
        navigator.openPage(context, uri, wVCallBackContext);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b4 A[Catch: Exception -> 0x0117, TryCatch #0 {Exception -> 0x0117, blocks: (B:3:0x000a, B:6:0x0012, B:11:0x0027, B:13:0x0040, B:14:0x0044, B:16:0x0049, B:19:0x0054, B:20:0x005c, B:23:0x0066, B:25:0x006c, B:28:0x0073, B:30:0x007e, B:32:0x0085, B:33:0x0091, B:39:0x00a1, B:42:0x00b0, B:56:0x00f7, B:43:0x00b4, B:45:0x00c1, B:47:0x00e1, B:49:0x00e5, B:52:0x00ec, B:54:0x00f2, B:36:0x0098, B:58:0x00fd, B:61:0x0105, B:63:0x010b, B:10:0x001b), top: B:68:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f7 A[Catch: Exception -> 0x0117, TryCatch #0 {Exception -> 0x0117, blocks: (B:3:0x000a, B:6:0x0012, B:11:0x0027, B:13:0x0040, B:14:0x0044, B:16:0x0049, B:19:0x0054, B:20:0x005c, B:23:0x0066, B:25:0x006c, B:28:0x0073, B:30:0x007e, B:32:0x0085, B:33:0x0091, B:39:0x00a1, B:42:0x00b0, B:56:0x00f7, B:43:0x00b4, B:45:0x00c1, B:47:0x00e1, B:49:0x00e5, B:52:0x00ec, B:54:0x00f2, B:36:0x0098, B:58:0x00fd, B:61:0x0105, B:63:0x010b, B:10:0x001b), top: B:68:0x000a }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void openPage(@Nullable Context context, @NotNull Uri uri, @Nullable WVCallBackContext callback) {
        Uri uriBuild;
        String string;
        String scheme;
        Intrinsics.checkNotNullParameter(uri, "uri");
        try {
            String scheme2 = uri.getScheme();
            uriBuild = (scheme2 == null || scheme2.length() == 0) ? uri.buildUpon().scheme("https").build() : uri;
            String string2 = uriBuild.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            string = StringsKt__StringsKt.trim((CharSequence) string2).toString();
            scheme = uriBuild.getScheme();
        } catch (Exception unused) {
            if (callback != null) {
                WindVaneExtensionsKt.safeError(callback, (String) null);
                return;
            }
            return;
        }
        if (scheme != null) {
            switch (scheme.hashCode()) {
                case 3213448:
                    if (!scheme.equals("http")) {
                    }
                    if (Intrinsics.areEqual(uriBuild.getQueryParameter("systembrowser"), "true")) {
                        if (Intrinsics.areEqual(uri.getQueryParameter("wh_weex"), "true")) {
                            Router.INSTANCE.navigation(context, "/weex/open", TuplesKt.m86450to("url", string));
                            if (Intrinsics.areEqual(uri.getQueryParameter("weexPop"), "true")) {
                                Activity activity = context instanceof Activity ? (Activity) context : null;
                                if (activity != null) {
                                    activity.finish();
                                }
                            }
                        } else if (context != null) {
                            RouterExtensionsKt.openWebViewUrl(context, string);
                        }
                    } else if (context != null) {
                        RouterExtensionsKt.openSystemBrowser(context, string);
                    }
                    if (callback == null) {
                        WindVaneExtensionsKt.safeSuccess(callback, (JSONObject) null);
                    }
                    break;
                case 99617003:
                    if (scheme.equals("https")) {
                        if (Intrinsics.areEqual(uriBuild.getQueryParameter("systembrowser"), "true")) {
                        }
                        if (callback == null) {
                        }
                    }
                    break;
                case 1186311008:
                    if (scheme.equals("appstore")) {
                        String host = uriBuild.getHost();
                        if (host != null && host.length() != 0) {
                            DeviceUtils.INSTANCE.goToAppMarket(AppInfo.getAppContext(), host);
                            if (callback != null) {
                                WindVaneExtensionsKt.safeSuccess(callback, (JSONObject) null);
                            }
                        }
                        if (callback != null) {
                            WindVaneExtensionsKt.safeError$default(callback, "invalid host!", null, null, 6, null);
                        }
                        break;
                    }
                    break;
                case 2070811495:
                    if (scheme.equals("tmallcampus")) {
                        Intrinsics.checkNotNull(uriBuild);
                        openNativeUri(context, uriBuild, callback);
                    }
                    break;
            }
            return;
        }
        if (context == null || !RouterExtensionsKt.openDeepLink(context, string)) {
            if (callback != null) {
                WindVaneExtensionsKt.safeError$default(callback, "target app not found!", null, null, 6, null);
            }
        } else if (callback != null) {
            WindVaneExtensionsKt.safeSuccess(callback, (JSONObject) null);
        }
    }

    public static /* synthetic */ boolean openNativeUri$default(Navigator navigator, Context context, Uri uri, WVCallBackContext wVCallBackContext, int i, Object obj) {
        if ((i & 4) != 0) {
            wVCallBackContext = null;
        }
        return navigator.openNativeUri(context, uri, wVCallBackContext);
    }

    public final boolean openNativeUri(@Nullable Context context, @NotNull Uri uri, @Nullable WVCallBackContext callback) {
        String path;
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (!Intrinsics.areEqual(uri.getScheme(), "tmallcampus")) {
            return false;
        }
        String host = uri.getHost();
        if (host == null || host.length() == 0 || (path = uri.getPath()) == null || path.length() == 0) {
            if (callback != null) {
                WindVaneExtensionsKt.safeError$default(callback, "invalid uri: " + uri, null, null, 6, null);
            }
            return false;
        }
        String pagePath = getPagePath(uri);
        String str = DXTemplateNamePathUtil.DIR + uri.getHost() + uri.getPath();
        if (str.length() == 0) {
            if (callback == null) {
                return true;
            }
            WindVaneExtensionsKt.safeError$default(callback, "invalid uri: " + uri, null, null, 6, null);
            return true;
        }
        if (Intrinsics.areEqual(str, "/web/open")) {
            openWebUrl(context, uri, callback);
            return true;
        }
        if (Intrinsics.areEqual(str, "/user/login")) {
            startLogin(callback);
            return true;
        }
        if (Intrinsics.areEqual(str, "/user/bindTaobao")) {
            bindTaobao(callback);
            return true;
        }
        if (Intrinsics.areEqual(str, "/user/studentAuth")) {
            openStudentAuthPage(context, callback);
            return true;
        }
        RoutePath routePath = RoutePath.INSTANCE;
        if (routePath.getSystemPaths().contains(str)) {
            openSystemPage(context, pagePath, callback);
            return true;
        }
        if (Intrinsics.areEqual(routePath.getPathCallbackMap().get(str), Boolean.TRUE)) {
            WVCallbackManager.INSTANCE.openUriForResult(context, appendScanQueryParam(pagePath, callback), callback, new Pair[0]);
            return true;
        }
        if (Intrinsics.areEqual(str, "/sign/detail")) {
            openSignDetailPage(context, callback);
            return true;
        }
        if (routePath.getWholePathSet().contains(str)) {
            Router.INSTANCE.navigation(context, pagePath, new Pair[0]);
            if (callback == null) {
                return true;
            }
            WindVaneExtensionsKt.safeSuccess(callback, (JSONObject) null);
            return true;
        }
        RouteTracker routeTracker = RouteTracker.INSTANCE;
        String string = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        routeTracker.reportInvalidUrl(string);
        openJumpLandingPage(context, callback);
        return true;
    }

    public final void openJumpLandingPage(Context context, WVCallBackContext callback) {
        Router.INSTANCE.navigation(context, "/jumpLanding/updateGuide", new Pair[0]);
        if (callback != null) {
            WindVaneExtensionsKt.safeSuccess(callback, (JSONObject) null);
        }
    }

    public final void openSignDetailPage(Context context, WVCallBackContext callback) {
        try {
            String signInUrl = LocalUrlConfig.INSTANCE.getSignInUrl(SchoolUtils.INSTANCE.getCampusId());
            if (signInUrl != null && context != null) {
                RouterExtensionsKt.openWebViewUrl(context, signInUrl);
            }
            if (callback != null) {
                WindVaneExtensionsKt.safeSuccess(callback, (JSONObject) null);
            }
        } catch (Exception e) {
            if (callback != null) {
                WindVaneExtensionsKt.safeError(callback, e.getMessage());
            }
        }
    }

    public final Unit openWebUrl(Context context, Uri uri, WVCallBackContext callback) {
        try {
            String strDecode = URLDecoder.decode(uri.getQueryParameter("url"), "UTF-8");
            Intrinsics.checkNotNull(strDecode);
            Uri uri2 = Uri.parse(strDecode);
            Intrinsics.checkNotNullExpressionValue(uri2, "parse(this)");
            openPage(context, uri2, callback);
            return Unit.INSTANCE;
        } catch (Exception e) {
            if (callback == null) {
                return null;
            }
            WindVaneExtensionsKt.safeError(callback, e.getMessage());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.bizwebview.plugin.Navigator$openStudentAuthPage$1 */
    /* JADX INFO: compiled from: Navigator.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.bizwebview.plugin.Navigator$openStudentAuthPage$1", m86453f = "Navigator.kt", m86454i = {}, m86455l = {181}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C215411 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ WVCallBackContext $callback;
        final /* synthetic */ Context $context;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C215411(Context context, WVCallBackContext wVCallBackContext, Continuation<? super C215411> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$callback = wVCallBackContext;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C215411(this.$context, this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C215411) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AtomicLoginFlow atomicLoginFlow = AtomicLoginFlow.INSTANCE;
                Context context = this.$context;
                this.label = 1;
                obj = atomicLoginFlow.start(context, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Pair pair = (Pair) obj;
            boolean zBooleanValue = ((Boolean) pair.component1()).booleanValue();
            final JSONObject jSONObject = (JSONObject) pair.component2();
            if (!zBooleanValue) {
                WVCallBackContext wVCallBackContext = this.$callback;
                if (wVCallBackContext != null) {
                    WindVaneExtensionsKt.safeSuccess(wVCallBackContext, jSONObject);
                }
                return Unit.INSTANCE;
            }
            UserCenter userCenter = UserCenter.INSTANCE;
            if (userCenter.isStudentAuthSuccess()) {
                jSONObject.put("studentAuthStatus", userCenter.getStudentAuthStatus());
                WVCallBackContext wVCallBackContext2 = this.$callback;
                if (wVCallBackContext2 != null) {
                    WindVaneExtensionsKt.safeSuccess(wVCallBackContext2, jSONObject);
                }
                return Unit.INSTANCE;
            }
            Navigator navigator = Navigator.INSTANCE;
            Context context2 = this.$context;
            final WVCallBackContext wVCallBackContext3 = this.$callback;
            navigator.toStudentAuthPage(context2, new Function1<String, Unit>() { // from class: com.tmall.campus.bizwebview.plugin.Navigator.openStudentAuthPage.1.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(String str) {
                    invoke2(str);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull String it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    jSONObject.put("studentAuthStatus", it);
                    WVCallBackContext wVCallBackContext4 = wVCallBackContext3;
                    if (wVCallBackContext4 != null) {
                        WindVaneExtensionsKt.safeSuccess(wVCallBackContext4, jSONObject);
                    }
                }
            });
            return Unit.INSTANCE;
        }
    }

    @Nullable
    public final Job openStudentAuthPage(@Nullable Context context, @Nullable WVCallBackContext callback) {
        if (context != null) {
            return CoroutineExtensionsKt.launch$default(context, Dispatchers.getIO(), (CoroutineStart) null, new C215411(context, callback, null), 2, (Object) null);
        }
        return null;
    }

    public final void toStudentAuthPage(Context context, final Function1<? super String, Unit> callback) {
        StandardEventDispatcher.INSTANCE.registerOnceEventListener("studentAuthStatusDidChange", new Function1<String, Unit>() { // from class: com.tmall.campus.bizwebview.plugin.Navigator.toStudentAuthPage.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable String str) {
                String string;
                try {
                    string = new JSONObject(str).getString("studentAuthStatus");
                } catch (Exception unused) {
                    string = "unknown";
                }
                Function1<String, Unit> function1 = callback;
                Intrinsics.checkNotNull(string);
                function1.invoke(string);
            }
        });
        Router.INSTANCE.navigation(context, "/web/open", TuplesKt.m86450to("url", LocalUrls.INSTANCE.getStudentAuthUrl()), TuplesKt.m86450to("cancelEvent", "studentAuthStatusDidChange"));
    }

    public final String getPagePath(Uri uri) {
        try {
            String encodedSchemeSpecificPart = uri.getEncodedSchemeSpecificPart();
            Intrinsics.checkNotNull(encodedSchemeSpecificPart);
            String strSubstring = encodedSchemeSpecificPart.substring(1, encodedSchemeSpecificPart.length());
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public final void exit(@Nullable WVCallBackContext callback) {
        IWVWebView webview;
        Context context = (callback == null || (webview = callback.getWebview()) == null) ? null : webview.getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null) {
            activity.finish();
        }
        if (callback != null) {
            WindVaneExtensionsKt.safeSuccess(callback, (JSONObject) null);
        }
    }

    public static /* synthetic */ void openSystemPage$default(Navigator navigator, Context context, String str, WVCallBackContext wVCallBackContext, int i, Object obj) {
        if ((i & 1) != 0) {
            context = null;
        }
        navigator.openSystemPage(context, str, wVCallBackContext);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void openSystemPage(@Nullable Context context, @Nullable String path, @Nullable WVCallBackContext callback) {
        IWVWebView webview;
        Context context2;
        if (callback != null && (webview = callback.getWebview()) != null && (context2 = webview.getContext()) != null) {
            context = context2;
        }
        if (context != null) {
            if (path != null) {
                switch (path.hashCode()) {
                    case -1780002938:
                        if (path.equals("/system/location")) {
                            JumpPathUtils.INSTANCE.openLocationSettings(context);
                        }
                        break;
                    case -1686468591:
                        if (path.equals("/system/remotePush")) {
                            NotificationUtils.INSTANCE.openNotifySetting(context);
                        }
                        break;
                    case -474411779:
                        if (path.equals("/system/bluetooth")) {
                            JumpPathUtils.INSTANCE.openBluetoothSettings(context);
                        }
                        break;
                    case 192540518:
                        if (path.equals("/system/wifi")) {
                            JumpPathUtils.INSTANCE.openWifiSettings(context);
                        }
                        break;
                    case 2048551924:
                        if (path.equals("/system/settings")) {
                            JumpPathUtils.openSettings(context);
                        }
                        break;
                }
            }
            if (callback != null) {
                WindVaneExtensionsKt.safeSuccess(callback, (JSONObject) null);
            }
        }
    }

    public final void back(@Nullable WVCallBackContext callback) {
        IWVWebView webview;
        if (callback != null) {
            WindVaneExtensionsKt.safeSuccess(callback, (JSONObject) null);
        }
        Context context = (callback == null || (webview = callback.getWebview()) == null) ? null : webview.getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.bizwebview.plugin.Navigator$startLogin$1 */
    /* JADX INFO: compiled from: Navigator.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.bizwebview.plugin.Navigator$startLogin$1", m86453f = "Navigator.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_TRAN_CONNECT_TIME, MediaPlayer.MEDIA_PLAYER_OPTION_UPDATE_TIMESTAMP_MODE}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C215421 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ WVCallBackContext $callback;
        final /* synthetic */ JSONObject $resultObject;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C215421(JSONObject jSONObject, WVCallBackContext wVCallBackContext, Continuation<? super C215421> continuation) {
            super(2, continuation);
            this.$resultObject = jSONObject;
            this.$callback = wVCallBackContext;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C215421(this.$resultObject, this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C215421) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r8v6, types: [com.tmall.campus.bizwebview.plugin.Navigator$startLogin$1$userCallback$1, com.tmall.campus.user.UserCallback] */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                UserCenter userCenter = UserCenter.INSTANCE;
                this.label = 1;
                obj = userCenter.isLogin(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
            }
            if (((Boolean) obj).booleanValue()) {
                this.$resultObject.put("isLoggedIn", true);
                WindVaneExtensionsKt.safeSuccess(this.$callback, this.$resultObject);
                return Unit.INSTANCE;
            }
            final JSONObject jSONObject = this.$resultObject;
            final WVCallBackContext wVCallBackContext = this.$callback;
            final ?? r8 = new UserCallback() { // from class: com.tmall.campus.bizwebview.plugin.Navigator$startLogin$1$userCallback$1
                @Override // com.tmall.campus.user.UserCallback
                public void callback(boolean result) {
                    Log.d("Navigator", "login callback: " + result);
                    if (result) {
                        jSONObject.put("isLoggedIn", true);
                        WindVaneExtensionsKt.safeSuccess(wVCallBackContext, jSONObject);
                    } else {
                        jSONObject.put("isLoggedIn", false);
                        WindVaneExtensionsKt.safeSuccess(wVCallBackContext, jSONObject);
                    }
                }
            };
            UserCenter userCenter2 = UserCenter.INSTANCE;
            userCenter2.registerUserUpdateHandler(r8);
            LoginAction loginAction = LoginAction.NOTIFY_LOGIN_CANCEL;
            final JSONObject jSONObject2 = this.$resultObject;
            final WVCallBackContext wVCallBackContext2 = this.$callback;
            userCenter2.registerActionHandler(loginAction, new Function0<Unit>() { // from class: com.tmall.campus.bizwebview.plugin.Navigator.startLogin.1.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    UserCenter.INSTANCE.unregisterUserUpdateHandler(r8);
                    jSONObject2.put("isLoggedIn", false);
                    WindVaneExtensionsKt.safeSuccess(wVCallBackContext2, jSONObject2);
                }
            });
            this.label = 2;
            if (userCenter2.startLogin(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
    }

    public final void startLogin(WVCallBackContext callback) {
        JSONObject jSONObject = new JSONObject();
        if (callback != null) {
            WindVaneExtensionsKt.launch$default(callback, Dispatchers.getMain(), null, new C215421(jSONObject, callback, null), 2, null);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.bizwebview.plugin.Navigator$bindTaobao$1 */
    /* JADX INFO: compiled from: Navigator.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.bizwebview.plugin.Navigator$bindTaobao$1", m86453f = "Navigator.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_SECURE_BUFFER_THRESHOLD, 301, 303, 313, MediaPlayer.MEDIA_PLAYER_OPTION_GET_FIRST_VIDEO_PTS}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C215381 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ WVCallBackContext $callback;
        final /* synthetic */ JSONObject $resultObject;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C215381(JSONObject jSONObject, WVCallBackContext wVCallBackContext, Continuation<? super C215381> continuation) {
            super(2, continuation);
            this.$resultObject = jSONObject;
            this.$callback = wVCallBackContext;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C215381(this.$resultObject, this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C215381) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:37:0x00a0  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x00aa  */
        /* JADX WARN: Removed duplicated region for block: B:43:0x00cb A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:46:0x00d4  */
        /* JADX WARN: Type inference failed for: r10v35, types: [com.tmall.campus.bizwebview.plugin.Navigator$bindTaobao$1$userCallback$1, com.tmall.campus.user.UserCallback] */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                UserCenter userCenter = UserCenter.INSTANCE;
                this.label = 1;
                obj = userCenter.isLogin(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i == 2) {
                        ResultKt.throwOnFailure(obj);
                        if (!((Boolean) obj).booleanValue() && !UserCenter.INSTANCE.isBindTB()) {
                            this.$resultObject.put("isLoggedIn", true);
                            Navigator navigator = Navigator.INSTANCE;
                            WVCallBackContext wVCallBackContext = this.$callback;
                            this.label = 3;
                            obj = navigator.showBindTaobaoConfirmDialog(wVCallBackContext, this);
                            if (obj == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            if (!((Boolean) obj).booleanValue()) {
                            }
                            return Unit.INSTANCE;
                        }
                        UserCenter userCenter2 = UserCenter.INSTANCE;
                        this.label = 4;
                        obj = userCenter2.isLogin(this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        if (!((Boolean) obj).booleanValue()) {
                        }
                        return Unit.INSTANCE;
                    }
                    if (i == 3) {
                        ResultKt.throwOnFailure(obj);
                        if (!((Boolean) obj).booleanValue()) {
                            Navigator.INSTANCE.doBind(this.$callback, this.$resultObject);
                        } else {
                            this.$resultObject.put("boundTaobao", false);
                            this.$resultObject.put("cancelled", true);
                            WindVaneExtensionsKt.safeSuccess(this.$callback, this.$resultObject);
                        }
                        return Unit.INSTANCE;
                    }
                    if (i != 4) {
                        if (i != 5) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    }
                    ResultKt.throwOnFailure(obj);
                    if (!((Boolean) obj).booleanValue()) {
                        final JSONObject jSONObject = this.$resultObject;
                        final WVCallBackContext wVCallBackContext2 = this.$callback;
                        final ?? r10 = new UserCallback() { // from class: com.tmall.campus.bizwebview.plugin.Navigator$bindTaobao$1$userCallback$1
                            @Override // com.tmall.campus.user.UserCallback
                            public void callback(boolean result) {
                                Log.d("Navigator", "callback: " + result);
                                if (result) {
                                    jSONObject.put("isLoggedIn", true);
                                    WindVaneExtensionsKt.launch$default(wVCallBackContext2, Dispatchers.getMain(), null, new Navigator$bindTaobao$1$userCallback$1$callback$1(wVCallBackContext2, jSONObject, null), 2, null);
                                } else {
                                    jSONObject.put("isLoggedIn", false);
                                    jSONObject.put("boundTaobao", false);
                                    WindVaneExtensionsKt.safeSuccess(wVCallBackContext2, jSONObject);
                                }
                            }
                        };
                        UserCenter userCenter3 = UserCenter.INSTANCE;
                        userCenter3.registerUserUpdateHandler(r10);
                        LoginAction loginAction = LoginAction.NOTIFY_LOGIN_CANCEL;
                        final JSONObject jSONObject2 = this.$resultObject;
                        final WVCallBackContext wVCallBackContext3 = this.$callback;
                        userCenter3.registerActionHandler(loginAction, new Function0<Unit>() { // from class: com.tmall.campus.bizwebview.plugin.Navigator.bindTaobao.1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                invoke2();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2() {
                                UserCenter.INSTANCE.unregisterUserUpdateHandler(r10);
                                jSONObject2.put("isLoggedIn", false);
                                jSONObject2.put("boundTaobao", false);
                                WindVaneExtensionsKt.safeSuccess(wVCallBackContext3, jSONObject2);
                            }
                        });
                        this.label = 5;
                        if (userCenter3.startLogin(this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
            }
            if (((Boolean) obj).booleanValue() && UserCenter.INSTANCE.isBindTB()) {
                this.$resultObject.put("isLoggedIn", true);
                this.$resultObject.put("boundTaobao", true);
                WindVaneExtensionsKt.safeSuccess(this.$callback, this.$resultObject);
                return Unit.INSTANCE;
            }
            UserCenter userCenter4 = UserCenter.INSTANCE;
            this.label = 2;
            obj = userCenter4.isLogin(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            if (!((Boolean) obj).booleanValue()) {
            }
            UserCenter userCenter22 = UserCenter.INSTANCE;
            this.label = 4;
            obj = userCenter22.isLogin(this);
            if (obj == coroutine_suspended) {
            }
            if (!((Boolean) obj).booleanValue()) {
            }
            return Unit.INSTANCE;
        }
    }

    public final void bindTaobao(WVCallBackContext callback) {
        JSONObject jSONObject = new JSONObject();
        if (callback != null) {
            WindVaneExtensionsKt.launch$default(callback, Dispatchers.getMain(), null, new C215381(jSONObject, callback, null), 2, null);
        }
    }

    public final Object showBindTaobaoConfirmDialog(WVCallBackContext wVCallBackContext, Continuation<? super Boolean> continuation) {
        IWVWebView webview;
        Context context = (wVCallBackContext == null || (webview = wVCallBackContext.getWebview()) == null) ? null : webview.getContext();
        AppCompatActivity appCompatActivity = context instanceof AppCompatActivity ? (AppCompatActivity) context : null;
        if (appCompatActivity == null) {
            return Boxing.boxBoolean(false);
        }
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        NormalConfirmDialog.Companion companion = NormalConfirmDialog.INSTANCE;
        String string = appCompatActivity.getString(R$string.bind_taobao_dialog_title);
        String string2 = appCompatActivity.getString(R$string.bind_taobao_dialog_content);
        String string3 = appCompatActivity.getString(com.tmall.campus.p1499ui.R$string.to_bind);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        NormalConfirmDialog normalConfirmDialogNewInstance = companion.newInstance(string, string2, string3, appCompatActivity.getString(R$string.cancel));
        normalConfirmDialogNewInstance.setOnDismissListener(new Function1<Boolean, Unit>() { // from class: com.tmall.campus.bizwebview.plugin.Navigator$showBindTaobaoConfirmDialog$2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean z) {
                if (cancellableContinuationImpl.isActive()) {
                    cancellableContinuationImpl.resumeWith(Result.m87511constructorimpl(Boolean.valueOf(z)));
                }
            }
        });
        FragmentManager supportFragmentManager = appCompatActivity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        normalConfirmDialogNewInstance.show(supportFragmentManager, (String) null);
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    /* JADX INFO: renamed from: com.tmall.campus.bizwebview.plugin.Navigator$doBind$1 */
    /* JADX INFO: compiled from: Navigator.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.bizwebview.plugin.Navigator$doBind$1", m86453f = "Navigator.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C215391 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ WVCallBackContext $callback;
        final /* synthetic */ JSONObject $resultObject;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C215391(WVCallBackContext wVCallBackContext, JSONObject jSONObject, Continuation<? super C215391> continuation) {
            super(2, continuation);
            this.$callback = wVCallBackContext;
            this.$resultObject = jSONObject;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C215391(this.$callback, this.$resultObject, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C215391) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Context context = this.$callback.getWebview().getContext();
            AppCompatActivity appCompatActivity = context instanceof AppCompatActivity ? (AppCompatActivity) context : null;
            if (appCompatActivity != null) {
                final JSONObject jSONObject = this.$resultObject;
                final WVCallBackContext wVCallBackContext = this.$callback;
                UserCenter.INSTANCE.bindTaoBao(appCompatActivity, new Function2<Integer, String, Unit>() { // from class: com.tmall.campus.bizwebview.plugin.Navigator$doBind$1$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    /* JADX INFO: renamed from: invoke */
                    public /* bridge */ /* synthetic */ Unit mo86887invoke(Integer num, String str) {
                        invoke(num.intValue(), str);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(int i, @Nullable String str) {
                        Log.d("Navigator", "doBind: " + i + ' ' + str);
                        if (i == 0) {
                            jSONObject.put("boundTaobao", true);
                            WindVaneExtensionsKt.safeSuccess(wVCallBackContext, jSONObject);
                        } else {
                            jSONObject.put("boundTaobao", false);
                            WindVaneExtensionsKt.safeSuccess(wVCallBackContext, jSONObject);
                        }
                    }
                });
            }
            return Unit.INSTANCE;
        }
    }

    public final void doBind(WVCallBackContext callback, JSONObject resultObject) {
        if (callback != null) {
            WindVaneExtensionsKt.launch$default(callback, Dispatchers.getMain(), null, new C215391(callback, resultObject, null), 2, null);
        }
    }

    public final String appendScanQueryParam(String path, WVCallBackContext callback) {
        if (callback == null || !Intrinsics.areEqual(path, "/tools/scan")) {
            return path;
        }
        Uri uri = Uri.parse(path);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
        return uri.buildUpon().appendQueryParameter("needNoAction", "true").build().toString();
    }

    /* JADX INFO: compiled from: Navigator.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, m86443d2 = {"Lcom/tmall/campus/bizwebview/plugin/Navigator$NavigatorParams;", "", ContentProviderManager.PROVIDER_URI, "", "(Ljava/lang/String;)V", "getUri", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_webview_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class NavigatorParams {

        @NotNull
        private final String uri;

        public static /* synthetic */ NavigatorParams copy$default(NavigatorParams navigatorParams, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = navigatorParams.uri;
            }
            return navigatorParams.copy(str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getUri() {
            return this.uri;
        }

        @NotNull
        public final NavigatorParams copy(@NotNull String uri) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            return new NavigatorParams(uri);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof NavigatorParams) && Intrinsics.areEqual(this.uri, ((NavigatorParams) other).uri);
        }

        public int hashCode() {
            return this.uri.hashCode();
        }

        @NotNull
        public String toString() {
            return "NavigatorParams(uri=" + this.uri + DinamicTokenizer.TokenRPR;
        }

        public NavigatorParams(@NotNull String uri) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            this.uri = uri;
        }

        @NotNull
        public final String getUri() {
            return this.uri;
        }
    }
}
