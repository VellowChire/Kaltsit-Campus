package com.tmall.campus.route;

import android.net.Uri;
import com.tmall.campus.configcenter.ConfigUtils;
import java.util.HashMap;
import java.util.Set;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import p007cj.mobile.p015wm.permission.androidsupport.FileProvider;

/* JADX INFO: compiled from: RoutePath.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tR3\u0010\r\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b0\nj\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b`\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015¨\u0006\u001a"}, m86443d2 = {"Lcom/tmall/campus/route/RoutePath;", "", "", FileProvider.ATTR_PATH, "Landroid/net/Uri;", "buildNativeRouteUri", "(Ljava/lang/String;)Landroid/net/Uri;", "url", "getWebPath", "(Ljava/lang/String;)Ljava/lang/String;", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "pathCallbackMap", "Ljava/util/HashMap;", "getPathCallbackMap", "()Ljava/util/HashMap;", "", "systemPaths", "Ljava/util/Set;", "getSystemPaths", "()Ljava/util/Set;", "wholePathSet", "getWholePathSet", "<init>", "()V", "campus_route_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nRoutePath.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RoutePath.kt\ncom/tmall/campus/route/RoutePath\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,390:1\n29#2:391\n*S KotlinDebug\n*F\n+ 1 RoutePath.kt\ncom/tmall/campus/route/RoutePath\n*L\n382#1:391\n*E\n"})
public final class RoutePath {

    @NotNull
    public static final RoutePath INSTANCE = new RoutePath();

    @NotNull
    public static final HashMap<String, Boolean> pathCallbackMap;

    @NotNull
    public static final Set<String> systemPaths;

    @NotNull
    public static final Set<String> wholePathSet;

    static {
        Boolean bool = Boolean.TRUE;
        pathCallbackMap = MapsKt__MapsKt.hashMapOf(TuplesKt.m86450to("/tools/scan", bool), TuplesKt.m86450to("/map/search", bool), TuplesKt.m86450to("/school/choose", bool), TuplesKt.m86450to("aiBookkeeping/input", bool));
        systemPaths = SetsKt__SetsKt.setOf((Object[]) new String[]{"/system/settings", "/system/wifi", "/system/bluetooth", "/system/location", "/system/remotePush"});
        wholePathSet = SetsKt__SetsKt.setOf((Object[]) new String[]{"/", "/dx", "/dx/dxPreview", "/weex/open", "/main/splash", "/tools/scan", "/main/page", "/school/tools", "/web/open", "/system/web", "/base/EmbedWebViewActivity", "/profile/settings", "/system/settings", "/system/bluetooth", "/system/location", "/system/wifi", "/map/search", "/user/login", "/unionpay/auth", "/user/bindTaobao", "/chat/list", "/chat/customerServiceList", "/chat/details", "/chat/customerServiceDetails", "/jumpLanding/updateGuide", "/user/studentAuth", "/base/cashier", "/cashier/success", "/school/choose", "/main/allQuickLink", "/sign/detail", "/user/profile", "/profile/post", "/wd/auth", "/wd/browser", "/notification/settings", "/member/pay", "/search/commodity", "/chat/system", "/community/message", "/post/detail", "/aiPortrait/list", "/publish/post", "/main/hotSplash", "/community/hotTopic", "/topic/detail", "/votetopic/detail", "/community/followFans", "/pay/success", "/community/page", "/aiPortrait/detail", "/photoSolve/page", "/photoSolve/detail", "/photoSolve/history", "/ai/chat", "/ai/chat/history", "/nfc/readWaterCardCode", "/eleme/auth", "/post/search", "/course/preview", "/course/home", "/course/timeTable", "/course/timeTableSetting", "/publish/tradePost", "/aiassistant/chat", "/ai/assistant/history", "/ai/assistant/guide", "/ainote/list", "/ainote/recording", "/ainote/detail", "/ainote/mindmap", "/ai/bookkeeping", "aiBookkeeping/input"});
    }

    @NotNull
    public final HashMap<String, Boolean> getPathCallbackMap() {
        return pathCallbackMap;
    }

    @NotNull
    public final Set<String> getSystemPaths() {
        return systemPaths;
    }

    @NotNull
    public final Set<String> getWholePathSet() {
        return wholePathSet;
    }

    @NotNull
    public final Uri buildNativeRouteUri(@NotNull String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        Uri uri = Uri.parse("tmallcampus:/" + path);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
        return uri;
    }

    @NotNull
    public final String getWebPath(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return new Regex(ConfigUtils.readStringConfig("wd_mall_regex", "")).matches(url) ? "/wd/browser" : "/web/open";
    }
}
