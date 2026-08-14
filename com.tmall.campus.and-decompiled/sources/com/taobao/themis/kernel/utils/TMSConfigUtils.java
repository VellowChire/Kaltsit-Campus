package com.taobao.themis.kernel.utils;

import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.parser.Feature;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.themis.kernel.adapter.IConfigAdapter;
import com.taobao.themis.kernel.basic.TMSLogger;
import com.taobao.themis.kernel.manager.TMSAdapterManager;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;
import mtopsdk.common.util.SymbolExpUtil;
import org.android.agoo.common.AgooConstants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TMSConfigUtils.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u000b\n\u0002\u0010\"\n\u0002\bW\n\u0002\u0010 \n\u0002\b\u0014\bÆ\u0002\u0018\u00002\u00020\u0001B\u000b\b\u0002¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J'\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\b\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\b\u0010\u0007J)\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0004\b\n\u0010\u000bJ)\u0010\f\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0004\b\f\u0010\u000bJ'\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0016\u0010\u0012J\u000f\u0010\u0017\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\tH\u0007¢\u0006\u0004\b\u001b\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\tH\u0007¢\u0006\u0004\b\u001c\u0010\u001aJ\u000f\u0010\u001d\u001a\u00020\tH\u0007¢\u0006\u0004\b\u001d\u0010\u001aJ\u001d\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00100\u001f2\u0006\u0010\u001e\u001a\u00020\u0002H\u0007¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\u0002H\u0007¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\tH\u0007¢\u0006\u0004\b%\u0010\u001aJ\u000f\u0010&\u001a\u00020\tH\u0007¢\u0006\u0004\b&\u0010\u001aJ\u000f\u0010'\u001a\u00020\tH\u0007¢\u0006\u0004\b'\u0010\u001aJ\u000f\u0010(\u001a\u00020\tH\u0007¢\u0006\u0004\b(\u0010\u001aJ\u000f\u0010)\u001a\u00020\tH\u0007¢\u0006\u0004\b)\u0010\u001aJ\u000f\u0010*\u001a\u00020\tH\u0007¢\u0006\u0004\b*\u0010\u001aJ\u000f\u0010+\u001a\u00020\tH\u0007¢\u0006\u0004\b+\u0010\u001aJ\u000f\u0010,\u001a\u00020\u0002H\u0007¢\u0006\u0004\b,\u0010\u0018J\u000f\u0010-\u001a\u00020\u0002H\u0007¢\u0006\u0004\b-\u0010\u0018J\u000f\u0010.\u001a\u00020\tH\u0007¢\u0006\u0004\b.\u0010\u001aJ\u000f\u0010/\u001a\u00020\tH\u0007¢\u0006\u0004\b/\u0010\u001aJ\u000f\u00100\u001a\u00020\tH\u0007¢\u0006\u0004\b0\u0010\u001aJ\u000f\u00101\u001a\u00020\tH\u0007¢\u0006\u0004\b1\u0010\u001aJ\u000f\u00102\u001a\u00020\tH\u0007¢\u0006\u0004\b2\u0010\u001aJ\u000f\u00103\u001a\u00020\tH\u0007¢\u0006\u0004\b3\u0010\u001aJ\u000f\u00104\u001a\u00020\tH\u0007¢\u0006\u0004\b4\u0010\u001aJ\u000f\u00105\u001a\u00020\tH\u0007¢\u0006\u0004\b5\u0010\u001aJ\u000f\u00106\u001a\u00020\rH\u0007¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\tH\u0007¢\u0006\u0004\b8\u0010\u001aJ\u000f\u00109\u001a\u00020\tH\u0007¢\u0006\u0004\b9\u0010\u001aJ\u000f\u0010:\u001a\u00020\tH\u0007¢\u0006\u0004\b:\u0010\u001aJ\u000f\u0010;\u001a\u00020\u0002H\u0007¢\u0006\u0004\b;\u0010\u0018J\u000f\u0010<\u001a\u00020\tH\u0007¢\u0006\u0004\b<\u0010\u001aJ\u000f\u0010=\u001a\u00020\tH\u0007¢\u0006\u0004\b=\u0010\u001aJ\u000f\u0010>\u001a\u00020\tH\u0007¢\u0006\u0004\b>\u0010\u001aJ\u000f\u0010?\u001a\u00020\tH\u0007¢\u0006\u0004\b?\u0010\u001aJ\u000f\u0010@\u001a\u00020\tH\u0007¢\u0006\u0004\b@\u0010\u001aJ\u000f\u0010A\u001a\u00020\tH\u0007¢\u0006\u0004\bA\u0010\u001aJ\u000f\u0010B\u001a\u00020\tH\u0007¢\u0006\u0004\bB\u0010\u001aJ\u000f\u0010C\u001a\u00020\tH\u0007¢\u0006\u0004\bC\u0010\u001aJ\u000f\u0010D\u001a\u00020\tH\u0007¢\u0006\u0004\bD\u0010\u001aJ\u000f\u0010E\u001a\u00020\tH\u0007¢\u0006\u0004\bE\u0010\u001aJ\u000f\u0010F\u001a\u00020\tH\u0007¢\u0006\u0004\bF\u0010\u001aJ\u000f\u0010G\u001a\u00020\tH\u0007¢\u0006\u0004\bG\u0010\u001aJ\u000f\u0010H\u001a\u00020\tH\u0007¢\u0006\u0004\bH\u0010\u001aJ\u000f\u0010I\u001a\u00020\u0002H\u0007¢\u0006\u0004\bI\u0010\u0018J\u000f\u0010J\u001a\u00020\tH\u0007¢\u0006\u0004\bJ\u0010\u001aJ\u000f\u0010K\u001a\u00020\u0002H\u0007¢\u0006\u0004\bK\u0010\u0018J\u0017\u0010M\u001a\u00020\t2\u0006\u0010L\u001a\u00020\u0002H\u0007¢\u0006\u0004\bM\u0010$J\u000f\u0010N\u001a\u00020\tH\u0007¢\u0006\u0004\bN\u0010\u001aJ\u000f\u0010O\u001a\u00020\tH\u0007¢\u0006\u0004\bO\u0010\u001aJ\u000f\u0010P\u001a\u00020\u0002H\u0007¢\u0006\u0004\bP\u0010\u0018J\u000f\u0010Q\u001a\u00020\tH\u0007¢\u0006\u0004\bQ\u0010\u001aJ\u000f\u0010R\u001a\u00020\u0002H\u0007¢\u0006\u0004\bR\u0010\u0018J\u000f\u0010S\u001a\u00020\tH\u0007¢\u0006\u0004\bS\u0010\u001aJ\u000f\u0010T\u001a\u00020\tH\u0007¢\u0006\u0004\bT\u0010\u001aJ\u000f\u0010U\u001a\u00020\tH\u0007¢\u0006\u0004\bU\u0010\u001aJ\u0017\u0010W\u001a\u00020\t2\u0006\u0010V\u001a\u00020\u0002H\u0007¢\u0006\u0004\bW\u0010$J\u0017\u0010X\u001a\u00020\t2\u0006\u0010L\u001a\u00020\u0002H\u0007¢\u0006\u0004\bX\u0010$J\u000f\u0010Y\u001a\u00020\tH\u0007¢\u0006\u0004\bY\u0010\u001aJ\u000f\u0010Z\u001a\u00020\tH\u0007¢\u0006\u0004\bZ\u0010\u001aJ\u000f\u0010[\u001a\u00020\tH\u0007¢\u0006\u0004\b[\u0010\u001aJ\u000f\u0010\\\u001a\u00020\tH\u0007¢\u0006\u0004\b\\\u0010\u001aJ\u000f\u0010]\u001a\u00020\tH\u0007¢\u0006\u0004\b]\u0010\u001aJ\u000f\u0010^\u001a\u00020\tH\u0007¢\u0006\u0004\b^\u0010\u001aJ\u000f\u0010_\u001a\u00020\tH\u0007¢\u0006\u0004\b_\u0010\u001aJ\u000f\u0010`\u001a\u00020\tH\u0007¢\u0006\u0004\b`\u0010\u001aJ\u000f\u0010a\u001a\u00020\tH\u0007¢\u0006\u0004\ba\u0010\u001aJ\u000f\u0010b\u001a\u00020\tH\u0007¢\u0006\u0004\bb\u0010\u001aJ\u000f\u0010c\u001a\u00020\tH\u0007¢\u0006\u0004\bc\u0010\u001aJ\u000f\u0010d\u001a\u00020\tH\u0007¢\u0006\u0004\bd\u0010\u001aJ\u000f\u0010e\u001a\u00020\tH\u0007¢\u0006\u0004\be\u0010\u001aJ\u000f\u0010f\u001a\u00020\tH\u0007¢\u0006\u0004\bf\u0010\u001aJ\u000f\u0010g\u001a\u00020\tH\u0007¢\u0006\u0004\bg\u0010\u001aJ\u000f\u0010h\u001a\u00020\u0002H\u0007¢\u0006\u0004\bh\u0010\u0018J\u000f\u0010i\u001a\u00020\tH\u0007¢\u0006\u0004\bi\u0010\u001aJ\u000f\u0010j\u001a\u00020\tH\u0007¢\u0006\u0004\bj\u0010\u001aJ\u0019\u0010k\u001a\u00020\t2\b\u0010L\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\bk\u0010$J\u000f\u0010l\u001a\u00020\tH\u0007¢\u0006\u0004\bl\u0010\u001aJ\u000f\u0010m\u001a\u00020\tH\u0007¢\u0006\u0004\bm\u0010\u001aJ\u000f\u0010n\u001a\u00020\tH\u0007¢\u0006\u0004\bn\u0010\u001aJ\u000f\u0010o\u001a\u00020\tH\u0007¢\u0006\u0004\bo\u0010\u001aJ\u000f\u0010p\u001a\u00020\tH\u0007¢\u0006\u0004\bp\u0010\u001aJ\u000f\u0010q\u001a\u00020\tH\u0007¢\u0006\u0004\bq\u0010\u001aJ\u000f\u0010r\u001a\u00020\tH\u0007¢\u0006\u0004\br\u0010\u001aJ\u000f\u0010s\u001a\u00020\tH\u0007¢\u0006\u0004\bs\u0010\u001aJ\u000f\u0010t\u001a\u00020\u0010H\u0007¢\u0006\u0004\bt\u0010uJ\u000f\u0010v\u001a\u00020\u0010H\u0007¢\u0006\u0004\bv\u0010uJ\u0015\u0010x\u001a\b\u0012\u0004\u0012\u00020\u00020wH\u0007¢\u0006\u0004\bx\u0010yJ\u000f\u0010z\u001a\u00020\tH\u0007¢\u0006\u0004\bz\u0010\u001aJ\u000f\u0010{\u001a\u00020\tH\u0007¢\u0006\u0004\b{\u0010\u001aJ\u000f\u0010|\u001a\u00020\tH\u0007¢\u0006\u0004\b|\u0010\u001aJ\u0019\u0010}\u001a\u00020\t2\b\u0010L\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b}\u0010$J\r\u0010~\u001a\u00020\u0002¢\u0006\u0004\b~\u0010\u0018J\r\u0010\u007f\u001a\u00020\t¢\u0006\u0004\b\u007f\u0010\u001aJ\u000f\u0010\u0080\u0001\u001a\u00020\t¢\u0006\u0005\b\u0080\u0001\u0010\u001aJ\u000f\u0010\u0081\u0001\u001a\u00020\t¢\u0006\u0005\b\u0081\u0001\u0010\u001aJ\u000f\u0010\u0082\u0001\u001a\u00020\t¢\u0006\u0005\b\u0082\u0001\u0010\u001aJ\u000f\u0010\u0083\u0001\u001a\u00020\t¢\u0006\u0005\b\u0083\u0001\u0010\u001aJ\u000f\u0010\u0084\u0001\u001a\u00020\t¢\u0006\u0005\b\u0084\u0001\u0010\u001aJ\u000f\u0010\u0085\u0001\u001a\u00020\u0002¢\u0006\u0005\b\u0085\u0001\u0010\u0018J\u000f\u0010\u0086\u0001\u001a\u00020\t¢\u0006\u0005\b\u0086\u0001\u0010\u001aJ\u000f\u0010\u0087\u0001\u001a\u00020\t¢\u0006\u0005\b\u0087\u0001\u0010\u001aJ\u000f\u0010\u0088\u0001\u001a\u00020\t¢\u0006\u0005\b\u0088\u0001\u0010\u001a¨\u0006\u008b\u0001"}, m86443d2 = {"Lcom/taobao/themis/kernel/utils/TMSConfigUtils;", "", "", "groupName", "key", "defaultValue", "getStringConfig", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "getStringConfigLocal", "", "getBooleanConfig", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Z", "getBooleanConfigLocal", "", "getLongConfig", "(Ljava/lang/String;Ljava/lang/String;J)J", "", "getIntConfig", "(Ljava/lang/String;Ljava/lang/String;I)I", "", "getDoubleConfig", "(Ljava/lang/String;Ljava/lang/String;D)D", "getIntConfigLocal", "afcEnterTMSBlackList", "()Ljava/lang/String;", "enableOptimizedWeex", "()Z", "enableRecheckH5Url", "enableUniAppPrefetchV2", "enableAutoSPM", "featureName", "", "getHttpErrorCode", "(Ljava/lang/String;)Ljava/util/Set;", "appId", "checkCloseWindowAccessList", "(Ljava/lang/String;)Z", "enableAspectFixRatio", "enableFoldRelaunch", "enableReportRum", "enableSafeAreaTop", "enablePageOrientation", "enableInjectBuiltinVariable", "enableUniApp", "uniAppBlackList", "themisDomainWhiteList", "enableFoldOrPadAutoRotation", "enableThemisH5LegacyErrorView", "enableNewAPPInfoDB", "disableSinglePageModifyWindowOnResume", "enableGameLandScapeTitleBarHeight", "fixSwiperDocumentPreload", "enableSkipAPMReport", "enableWebViewAsyncLoad", "waitUCReadyTimeout", "()J", "enableAddUniAppPoints", "enableFixBgColor", "enableFragmentDestroyView", "getAppInfoTable", "enablePopPageExitContainer", "enableTabBarNumberChange", "enableManifestVariable", "enableReportCacheHitRate", "enableAbilityHubDestroy", "enableH5UseDefaultTitleBar", "enableSupportEmbedPageErrorV2", "enableReloadUrl", "enableShowError", "enableShowErrorWidget", "enableSinglePageWebMetaGet", "enableAppInfoForceUpdate", "enableFixSwiperPagePreload", "preloadAPIWhiteList", "enableSpecifyWebViewCore", "systemWebViewUrlList", "url", "useSystemWebView", "enableManifestPreset", "enableDowngradeUniAppWhenMainfestHasError", "getGameV8BlackList", "enableV8JSRuntime", "getGameV8WhiteList", "enableAppInfoDefaultCache", "enableWaitWebReady", "enableInterceptorPageClosePermissionControl", "uniAppId", "pageCloseInterceptorWhiteListWithUniApp", "pageCloseInterceptorWhiteListWithSinglePage", "enableOptGMSyncAPI", "enableSwiperSubPageQuery", "enableUseGetRealPage", "enableFixLifeCycle", "enableOptLifeCycleSticky", "enableUTSubPageUrlFix", "enableFixUniAppDocumentNotHit", "enableFixScrollConflict", "enableFixSwiperLifecycle", "enableDispatchWebHttpError", "enableUseABTest", "enableFixDefaultWebGesture", "enableCreateExtensionBeforeInit", "enableFixAFCNavToOtherACNotLaunch", "enableCacheTrafficTagging", "cacheTrafficTaggingWhiteList", "enablePrefetchWeex", "enableSkipHandleOnNewIntent", "enableAddSessionId", "enableFixExpBucketIsolate", "enableEmbedWebTransparent", "enableFixRenderStatusError", "enableAddInitData", "enableInstanceControl", "enableReportUtOnCreate", "enableAsyncJSAPI", "enableSetParentIdToWebView", "getFallbackMode", "()I", "getFallBackDefaultDocumentSize", "", "getFallBackDefaultRequiredElements", "()Ljava/util/List;", "enableHttpErrorPageFallbackForAllSolutions", "enableFixForceWindowRatio", "enableFixPageResizeListenerAPI", "isNewUserUrl", "getManifestPreloadUrl", "enableNewManifestPath", "enableFixCheckManifest", "enableUniAppForceReload", "enableFixQueryEncodeV2", "enableCheckPageVersion", "enableUniAppRapidMode", "highPerformanceGameList", "enableNewManifestUrl", "disableAsyncManifestRequest", "enableFixAsyncWeexRenderStatusError", "<init>", "()V", "themis_kernel_release"}, m86444k = 1, m86445mv = {1, 6, 0})
public final class TMSConfigUtils {

    @NotNull
    public static final TMSConfigUtils INSTANCE = new TMSConfigUtils();

    @JvmStatic
    @NotNull
    public static final String getStringConfig(@NotNull String groupName, @NotNull String key, @NotNull String defaultValue) {
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        String configByGroupAndName = ((IConfigAdapter) TMSAdapterManager.getNotNull(IConfigAdapter.class)).getConfigByGroupAndName(groupName, key, defaultValue);
        Intrinsics.checkNotNullExpressionValue(configByGroupAndName, "getNotNull(IConfigAdapte…   defaultValue\n        )");
        return configByGroupAndName;
    }

    @JvmStatic
    @NotNull
    public static final String getStringConfigLocal(@NotNull String groupName, @NotNull String key, @NotNull String defaultValue) {
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        String configByGroupAndNameFromLocal = ((IConfigAdapter) TMSAdapterManager.getNotNull(IConfigAdapter.class)).getConfigByGroupAndNameFromLocal(groupName, key, defaultValue);
        Intrinsics.checkNotNullExpressionValue(configByGroupAndNameFromLocal, "getNotNull(IConfigAdapte…efaultValue\n            )");
        return configByGroupAndNameFromLocal;
    }

    @JvmStatic
    public static final boolean getBooleanConfig(@NotNull String groupName, @NotNull String key, @Nullable Boolean defaultValue) {
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        Intrinsics.checkNotNullParameter(key, "key");
        return Intrinsics.areEqual(((IConfigAdapter) TMSAdapterManager.getNotNull(IConfigAdapter.class)).getConfigByGroupAndName(groupName, key, defaultValue == null ? null : defaultValue.toString()), "true");
    }

    @JvmStatic
    public static final boolean getBooleanConfigLocal(@NotNull String groupName, @NotNull String key, @Nullable Boolean defaultValue) {
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        Intrinsics.checkNotNullParameter(key, "key");
        return Intrinsics.areEqual("true", ((IConfigAdapter) TMSAdapterManager.getNotNull(IConfigAdapter.class)).getConfigByGroupAndNameFromLocal(groupName, key, defaultValue == null ? null : defaultValue.toString()));
    }

    @JvmStatic
    public static final long getLongConfig(@NotNull String groupName, @NotNull String key, long defaultValue) {
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            String configByGroupAndName = ((IConfigAdapter) TMSAdapterManager.getNotNull(IConfigAdapter.class)).getConfigByGroupAndName(groupName, key, String.valueOf(defaultValue));
            Intrinsics.checkNotNullExpressionValue(configByGroupAndName, "getNotNull(IConfigAdapte….toString()\n            )");
            return Long.parseLong(configByGroupAndName);
        } catch (Throwable th) {
            TMSLogger.m78604e("TMSConfigUtils", "getLongConfig has error", th);
            return defaultValue;
        }
    }

    @JvmStatic
    public static final int getIntConfig(@NotNull String groupName, @NotNull String key, int defaultValue) {
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            String configByGroupAndName = ((IConfigAdapter) TMSAdapterManager.getNotNull(IConfigAdapter.class)).getConfigByGroupAndName(groupName, key, String.valueOf(defaultValue));
            Intrinsics.checkNotNullExpressionValue(configByGroupAndName, "getNotNull(IConfigAdapte….toString()\n            )");
            return Integer.parseInt(configByGroupAndName);
        } catch (Throwable th) {
            TMSLogger.m78604e("TMSConfigUtils", "getIntConfig has error", th);
            return defaultValue;
        }
    }

    @JvmStatic
    public static final double getDoubleConfig(@NotNull String groupName, @NotNull String key, double defaultValue) {
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            String configByGroupAndName = ((IConfigAdapter) TMSAdapterManager.getNotNull(IConfigAdapter.class)).getConfigByGroupAndName(groupName, key, String.valueOf(defaultValue));
            Intrinsics.checkNotNullExpressionValue(configByGroupAndName, "getNotNull(IConfigAdapte….toString()\n            )");
            return Double.parseDouble(configByGroupAndName);
        } catch (Throwable th) {
            TMSLogger.m78604e("TMSConfigUtils", "getIntConfig has error", th);
            return defaultValue;
        }
    }

    @JvmStatic
    public static final int getIntConfigLocal(@NotNull String groupName, @NotNull String key, int defaultValue) {
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            String configByGroupAndNameFromLocal = ((IConfigAdapter) TMSAdapterManager.getNotNull(IConfigAdapter.class)).getConfigByGroupAndNameFromLocal(groupName, key, String.valueOf(defaultValue));
            Intrinsics.checkNotNullExpressionValue(configByGroupAndNameFromLocal, "getNotNull(IConfigAdapte…tring()\n                )");
            return Integer.parseInt(configByGroupAndNameFromLocal);
        } catch (Throwable th) {
            TMSLogger.m78604e("TMSConfigUtils", "getIntConfig has error", th);
            return defaultValue;
        }
    }

    @JvmStatic
    @NotNull
    public static final String afcEnterTMSBlackList() {
        return getStringConfigLocal("themis_common_config", "afcEnterTMSBlackList", "");
    }

    @JvmStatic
    public static final boolean enableOptimizedWeex() {
        return getBooleanConfigLocal("themis_common_config", "enableOptimizedWeexV2", Boolean.TRUE);
    }

    @NotNull
    public final String getManifestPreloadUrl() {
        return getStringConfig("themis_common_config", "manifestPreloadUrl", "https://app-manifest.m.taobao.com/wow/z/uniapp/");
    }

    public final boolean enableNewManifestPath() {
        return getBooleanConfig("themis_common_config", "enableNewManifestPath", Boolean.TRUE);
    }

    public final boolean enableFixCheckManifest() {
        return getBooleanConfig("themis_common_config", "enableFixCheckManifest", Boolean.TRUE);
    }

    @JvmStatic
    public static final boolean enableRecheckH5Url() {
        return getBooleanConfig("themis_common_config", "enableRecheckH5Url", Boolean.TRUE);
    }

    @JvmStatic
    public static final boolean enableUniAppPrefetchV2() {
        return getBooleanConfig("themis_common_config", "enableUniAppPrefetchV2", Boolean.TRUE);
    }

    @JvmStatic
    public static final boolean enableAutoSPM() {
        return getBooleanConfig("themis_common_config", "enableAutoSPM", Boolean.TRUE);
    }

    @JvmStatic
    @NotNull
    public static final Set<Integer> getHttpErrorCode(@NotNull String featureName) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        try {
            String stringConfigLocal = getStringConfigLocal("themis_common_config", featureName, "");
            if (stringConfigLocal.length() == 0) {
                return linkedHashSet;
            }
            String strSubstring = stringConfigLocal.substring(1, stringConfigLocal.length() - 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            Iterator it = StringsKt__StringsKt.split$default((CharSequence) strSubstring, new String[]{SymbolExpUtil.SYMBOL_COMMA}, false, 0, 6, (Object) null).iterator();
            while (it.hasNext()) {
                linkedHashSet.add(Integer.valueOf(Integer.parseInt((String) it.next())));
            }
        } catch (Exception e) {
            TMSLogger.m78604e("TMSABTestUtils", "getHttpErrorCode error", e);
        }
        return linkedHashSet;
    }

    @JvmStatic
    public static final boolean checkCloseWindowAccessList(@NotNull String appId) {
        JSONArray array;
        Intrinsics.checkNotNullParameter(appId, "appId");
        if (appId.length() == 0) {
            return false;
        }
        try {
            String stringConfigLocal = getStringConfigLocal("triver_white_list_config", "closeWindowAccessList", "");
            if (TextUtils.isEmpty(stringConfigLocal)) {
                array = null;
            } else {
                array = JSON.parseArray(stringConfigLocal);
                array.add("3000000083541514");
                array.add("22129413");
            }
            if (array != null) {
                if (array.contains(appId)) {
                    return true;
                }
            }
        } catch (Exception e) {
            TMSLogger.m78604e("TMSConfigUtils", Intrinsics.stringPlus("checkCloseWindowAccessList, ", e.getMessage()), e);
        }
        return false;
    }

    @JvmStatic
    public static final boolean enableAspectFixRatio() {
        return getBooleanConfig("themis_common_config", "enableAspectFixRatio", Boolean.TRUE);
    }

    @JvmStatic
    public static final boolean enableFoldRelaunch() {
        return getBooleanConfig("themis_common_config", "enableFoldRelaunch", Boolean.TRUE);
    }

    @JvmStatic
    public static final boolean enableReportRum() {
        return getBooleanConfig("themis_common_config", "enableReportRum", Boolean.TRUE);
    }

    @JvmStatic
    public static final boolean enableSafeAreaTop() {
        return getBooleanConfig("themis_common_config", "enableSafeAreaTop", Boolean.TRUE);
    }

    @JvmStatic
    public static final boolean enablePageOrientation() {
        return getBooleanConfig("themis_common_config", "enablePageOrientation", Boolean.TRUE);
    }

    @JvmStatic
    public static final boolean enableInjectBuiltinVariable() {
        return getBooleanConfig("themis_common_config", "enableInjectBuiltinVariable", Boolean.TRUE);
    }

    @JvmStatic
    public static final boolean enableUniApp() {
        return getBooleanConfig("themis_common_config", "enableUniApp", Boolean.TRUE);
    }

    @JvmStatic
    @NotNull
    public static final String uniAppBlackList() {
        return getStringConfigLocal("themis_common_config", "uniAppBlackListV2", "null");
    }

    @JvmStatic
    @NotNull
    public static final String themisDomainWhiteList() {
        return getStringConfig("themis_common_config", "themis_domain_white_list", "");
    }

    @JvmStatic
    public static final boolean enableFoldOrPadAutoRotation() {
        return getBooleanConfig("themis_common_config", "enableFoldOrPadAutoRotation", Boolean.TRUE);
    }

    @JvmStatic
    public static final boolean enableThemisH5LegacyErrorView() {
        return getBooleanConfig("themis_common_config", "enableThemisH5LegacyErrorView", Boolean.TRUE);
    }

    public final boolean enableUniAppForceReload() {
        return getBooleanConfig("themis_common_config", "enableUniAppForceReloadV2", Boolean.TRUE);
    }

    @JvmStatic
    public static final boolean enableNewAPPInfoDB() {
        return getBooleanConfig("themis_common_config", "enableNewAPPInfoDB", Boolean.TRUE);
    }

    @JvmStatic
    public static final boolean disableSinglePageModifyWindowOnResume() {
        return getBooleanConfig("themis_common_config", "disableSinglePageModifyWindowOnResume", Boolean.TRUE);
    }

    @JvmStatic
    public static final boolean enableGameLandScapeTitleBarHeight() {
        return getBooleanConfig("themis_common_config", "enableGameLandScapeTitleBarHeight", Boolean.TRUE);
    }

    @JvmStatic
    public static final boolean fixSwiperDocumentPreload() {
        return getBooleanConfig("themis_common_config", "fixSwiperDocumentPreload", Boolean.TRUE);
    }

    @JvmStatic
    public static final boolean enableSkipAPMReport() {
        return getBooleanConfig("themis_common_config", "enableSkipAPMReport", Boolean.TRUE);
    }

    @JvmStatic
    public static final boolean enableWebViewAsyncLoad() {
        return getBooleanConfigLocal("themis_common_config", "enableWebViewAsyncLoad", Boolean.TRUE);
    }

    @JvmStatic
    public static final long waitUCReadyTimeout() {
        return getLongConfig("themis_common_config", "waitUCReadyTimeout", C3774b.f5560a);
    }

    @JvmStatic
    public static final boolean enableAddUniAppPoints() {
        return getBooleanConfig("themis_common_config", "enableAddUniAppPoints", Boolean.TRUE);
    }

    @JvmStatic
    public static final boolean enableFixBgColor() {
        return getBooleanConfig("themis_common_config", "enableFixBgColor", Boolean.TRUE);
    }

    @JvmStatic
    public static final boolean enableFragmentDestroyView() {
        return getBooleanConfig("themis_common_config", "enableFragmentDestroyView", Boolean.TRUE);
    }

    @JvmStatic
    @NotNull
    public static final String getAppInfoTable() {
        if (enableNewAPPInfoDB()) {
            return "cached_app_info3";
        }
        return "cached_app_info2";
    }

    @JvmStatic
    public static final boolean enablePopPageExitContainer() {
        return getBooleanConfig("themis_common_config", "enablePopPageExitContainer", Boolean.TRUE);
    }

    @JvmStatic
    public static final boolean enableTabBarNumberChange() {
        return getBooleanConfig("themis_common_config", "enableTabBarNumberChange", Boolean.TRUE);
    }

    @JvmStatic
    public static final boolean enableManifestVariable() {
        return getBooleanConfig("themis_common_config", "enableManifestVariable", Boolean.TRUE);
    }

    @JvmStatic
    public static final boolean enableReportCacheHitRate() {
        return getBooleanConfigLocal("themis_common_config", "enableReportCacheHitRate", Boolean.TRUE);
    }

    public final boolean enableFixQueryEncodeV2() {
        return getBooleanConfig("themis_common_config", "enableFixQueryEncodeV2", Boolean.TRUE);
    }

    @JvmStatic
    public static final boolean enableAbilityHubDestroy() {
        return getBooleanConfig("themis_common_config", "enableAbilityHubDestroy", Boolean.TRUE);
    }

    @JvmStatic
    public static final boolean enableH5UseDefaultTitleBar() {
        return getBooleanConfig("themis_common_config", "enableH5UseDefaultTitleBar", Boolean.TRUE);
    }

    @JvmStatic
    public static final boolean enableSupportEmbedPageErrorV2() {
        return getBooleanConfig("themis_common_config", "enableSupportEmbedPageErrorV2", Boolean.FALSE);
    }

    @JvmStatic
    public static final boolean enableReloadUrl() {
        return getBooleanConfig("themis_common_config", "enableReloadUrl", Boolean.TRUE);
    }

    @JvmStatic
    public static final boolean enableShowError() {
        return getBooleanConfig("themis_common_config", "enableShowError", Boolean.TRUE);
    }

    @JvmStatic
    public static final boolean enableShowErrorWidget() {
        return getBooleanConfig("themis_common_config", "enableShowErrorWidget", Boolean.TRUE);
    }

    @JvmStatic
    public static final boolean enableSinglePageWebMetaGet() {
        return getBooleanConfig("themis_common_config", "enableSinglePageWebMetaGet", Boolean.TRUE);
    }

    @JvmStatic
    public static final boolean enableAppInfoForceUpdate() {
        return getBooleanConfig("themis_common_config", "enable_appinfo_force_update", Boolean.TRUE);
    }

    @JvmStatic
    public static final boolean enableFixSwiperPagePreload() {
        return getBooleanConfig("themis_common_config", "enableFixSwiperPagePreload", Boolean.TRUE);
    }

    @JvmStatic
    @NotNull
    public static final String preloadAPIWhiteList() {
        return getStringConfig("themis_common_config", "preloadAPIWhiteList", "");
    }

    @JvmStatic
    public static final boolean enableSpecifyWebViewCore() {
        return getBooleanConfig("themis_common_config", "enableSpecifyWebViewCoreV1", Boolean.TRUE);
    }

    @JvmStatic
    @NotNull
    public static final String systemWebViewUrlList() {
        return getStringConfigLocal("themis_common_config", "systemWebViewUrlListV1", "");
    }

    @JvmStatic
    public static final boolean useSystemWebView(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) systemWebViewUrlList(), new String[]{SymbolExpUtil.SYMBOL_COMMA}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listSplit$default) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (StringsKt__StringsKt.contains$default((CharSequence) url, (CharSequence) it.next(), false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }

    @JvmStatic
    public static final boolean enableManifestPreset() {
        return getBooleanConfigLocal("themis_common_config", "enableManifestPreset", Boolean.TRUE);
    }

    @JvmStatic
    public static final boolean enableDowngradeUniAppWhenMainfestHasError() {
        return getBooleanConfigLocal("themis_common_config", "enableDowngradeUniAppWhenMainfestHasErrorV2", Boolean.TRUE);
    }

    @JvmStatic
    @NotNull
    public static final String getGameV8BlackList() {
        return getStringConfigLocal("themis_graphics_android", "gameV8BlackList", "['3000000102776865','3000000111923735']");
    }

    @JvmStatic
    public static final boolean enableV8JSRuntime() {
        return getBooleanConfigLocal("themis_graphics_android", "enableV8JSRuntime", Boolean.TRUE);
    }

    @JvmStatic
    @NotNull
    public static final String getGameV8WhiteList() {
        return getStringConfigLocal("themis_graphics_android", "gameV8WhiteList", "");
    }

    @JvmStatic
    public static final boolean enableAppInfoDefaultCache() {
        return getBooleanConfigLocal("themis_common_config", "enableAppInfoDefaultCache", Boolean.TRUE);
    }

    @JvmStatic
    public static final boolean enableWaitWebReady() {
        return getBooleanConfigLocal("themis_common_config", "enableWaitWebReady", Boolean.TRUE);
    }

    public final boolean enableCheckPageVersion() {
        return getBooleanConfig("themis_common_config", "enableCheckPageVersion", Boolean.TRUE);
    }

    @JvmStatic
    public static final boolean enableInterceptorPageClosePermissionControl() {
        return getBooleanConfigLocal("themis_white_list_config", "enableInterceptorPageClosePermissionControl", Boolean.FALSE);
    }

    @JvmStatic
    public static final boolean pageCloseInterceptorWhiteListWithUniApp(@NotNull String uniAppId) {
        Intrinsics.checkNotNullParameter(uniAppId, "uniAppId");
        Iterator it = StringsKt__StringsKt.split$default((CharSequence) getStringConfigLocal("themis_white_list_config", "pageCloseInterceptorWhiteListWithUniApp", ""), new String[]{SymbolExpUtil.SYMBOL_COMMA}, false, 0, 6, (Object) null).iterator();
        while (it.hasNext()) {
            if (StringsKt__StringsKt.contains$default((CharSequence) it.next(), (CharSequence) uniAppId, false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x006a A[Catch: all -> 0x0086, TryCatch #0 {all -> 0x0086, blocks: (B:3:0x0007, B:6:0x0019, B:9:0x0024, B:11:0x0035, B:12:0x003d, B:14:0x0043, B:17:0x0050, B:19:0x0060, B:21:0x006a, B:23:0x0070, B:27:0x007e, B:28:0x0085, B:18:0x005c), top: B:30:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007e A[Catch: all -> 0x0086, TryCatch #0 {all -> 0x0086, blocks: (B:3:0x0007, B:6:0x0019, B:9:0x0024, B:11:0x0035, B:12:0x003d, B:14:0x0043, B:17:0x0050, B:19:0x0060, B:21:0x006a, B:23:0x0070, B:27:0x007e, B:28:0x0085, B:18:0x005c), top: B:30:0x0007 }] */
    @JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean pageCloseInterceptorWhiteListWithSinglePage(@NotNull String url) {
        List listEmptyList;
        Object[] array;
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            String stringConfigLocal = getStringConfigLocal("themis_white_list_config", "pageCloseInterceptorWhiteListWithSinglePage", "");
            if (stringConfigLocal.length() == 0) {
                return false;
            }
            if (!Intrinsics.areEqual(stringConfigLocal, AtomString.ATOM__star_)) {
                List<String> listSplit = new Regex(SymbolExpUtil.SYMBOL_COMMA).split(stringConfigLocal, 0);
                if (!listSplit.isEmpty()) {
                    ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
                    while (listIterator.hasPrevious()) {
                        if (listIterator.previous().length() != 0) {
                            listEmptyList = CollectionsKt___CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                            break;
                        }
                    }
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    array = listEmptyList.toArray(new String[0]);
                    if (array != null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                    }
                    String[] strArr = (String[]) array;
                    int length = strArr.length;
                    int i = 0;
                    while (i < length) {
                        String str = strArr[i];
                        i++;
                        if (StringsKt__StringsKt.contains$default((CharSequence) url, (CharSequence) str, false, 2, (Object) null)) {
                        }
                    }
                    return false;
                }
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                array = listEmptyList.toArray(new String[0]);
                if (array != null) {
                }
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    @JvmStatic
    public static final boolean enableOptGMSyncAPI() {
        return getBooleanConfigLocal("themis_common_config", "enableOptGMSyncAPI", Boolean.TRUE);
    }

    @JvmStatic
    public static final boolean enableSwiperSubPageQuery() {
        return getBooleanConfigLocal("themis_common_config", "enableSwiperSubPageQuery", Boolean.TRUE);
    }

    @JvmStatic
    public static final boolean enableUseGetRealPage() {
        return getBooleanConfigLocal("themis_common_config", "enableUseGetRealPage", Boolean.TRUE);
    }

    @JvmStatic
    public static final boolean enableFixLifeCycle() {
        return getBooleanConfigLocal("themis_common_config", "enableFixLifeCycle", Boolean.TRUE);
    }

    @JvmStatic
    public static final boolean enableOptLifeCycleSticky() {
        return getBooleanConfigLocal("themis_common_config", "enableOptLifeCycleSticky", Boolean.TRUE);
    }

    @JvmStatic
    public static final boolean enableUTSubPageUrlFix() {
        return getBooleanConfig("themis_common_config", "enableUTSubPageUrlFix", Boolean.TRUE);
    }

    @JvmStatic
    public static final boolean enableFixUniAppDocumentNotHit() {
        return getBooleanConfig("themis_common_config", "enableFixUniAppDocumentNotHit", Boolean.TRUE);
    }

    @JvmStatic
    public static final boolean enableFixScrollConflict() {
        return getBooleanConfigLocal("themis_common_config", "enableFixScrollConflict", Boolean.TRUE);
    }

    @JvmStatic
    public static final boolean enableFixSwiperLifecycle() {
        return getBooleanConfigLocal("themis_common_config", "enableFixSwiperLifecycle", Boolean.TRUE);
    }

    @JvmStatic
    public static final boolean enableDispatchWebHttpError() {
        return getBooleanConfigLocal("themis_common_config", "enableDispatchWebHttpError", Boolean.FALSE);
    }

    @JvmStatic
    public static final boolean enableUseABTest() {
        return getBooleanConfig("themis_common_config", "enableUseABTest", Boolean.TRUE);
    }

    public final boolean enableUniAppRapidMode() {
        return getBooleanConfig("themis_common_config", "enableUniAppRapidMode", Boolean.TRUE);
    }

    @JvmStatic
    public static final boolean enableFixDefaultWebGesture() {
        return getBooleanConfig("themis_common_config", "enableFixDefaultWebGesture", Boolean.TRUE);
    }

    @JvmStatic
    public static final boolean enableCreateExtensionBeforeInit() {
        return getBooleanConfig("themis_common_config", "enableCreateExtensionBeforeInit", Boolean.TRUE);
    }

    @JvmStatic
    public static final boolean enableFixAFCNavToOtherACNotLaunch() {
        return getBooleanConfig("themis_common_config", "enableFixAFCNavToOtherACNotLaunch", Boolean.TRUE);
    }

    @NotNull
    public final String highPerformanceGameList() {
        return getStringConfig("themis_game_config", "highPerformanceGameList", "");
    }

    @JvmStatic
    public static final boolean enableCacheTrafficTagging() {
        return getBooleanConfig("hudong_common_config", "enableCacheTrafficTagging", Boolean.FALSE);
    }

    @JvmStatic
    @NotNull
    public static final String cacheTrafficTaggingWhiteList() {
        return getStringConfig("hudong_common_config", "cacheTrafficTaggingWhiteList", "");
    }

    @JvmStatic
    public static final boolean enablePrefetchWeex() {
        return getBooleanConfigLocal("themis_common_config", "enablePrefetchWeex", Boolean.FALSE);
    }

    @JvmStatic
    public static final boolean enableSkipHandleOnNewIntent() {
        return getBooleanConfigLocal("themis_common_config", "enableSkipHandleOnNewIntent", Boolean.TRUE);
    }

    @JvmStatic
    public static final boolean enableAddSessionId(@Nullable String url) {
        if (INSTANCE.isNewUserUrl(url)) {
            return getBooleanConfigLocal("themis_common_config", "enableAddSessionId", Boolean.FALSE);
        }
        return false;
    }

    public final boolean isNewUserUrl(String url) {
        if (url == null) {
            return false;
        }
        return StringsKt__StringsKt.contains$default((CharSequence) url, (CharSequence) "pages-fast.m.taobao.com/wow/z/app/ug/crowd/newuser", false, 2, (Object) null) || StringsKt__StringsKt.contains$default((CharSequence) url, (CharSequence) "web.m.taobao.com/app/ug/crowd-weex2/newuser-foreign", false, 2, (Object) null);
    }

    @JvmStatic
    public static final boolean enableFixExpBucketIsolate() {
        return getBooleanConfigLocal("themis_common_config", "enableFixExpBucketIsolate", Boolean.TRUE);
    }

    public final boolean enableNewManifestUrl() {
        return getBooleanConfigLocal("themis_common_config", "enableNewManifestUrl", Boolean.FALSE);
    }

    public final boolean disableAsyncManifestRequest() {
        return getBooleanConfigLocal("themis_common_config", "disableAsyncManifestRequest", Boolean.FALSE);
    }

    @JvmStatic
    public static final boolean enableEmbedWebTransparent() {
        return getBooleanConfigLocal("themis_common_config", "enableEmbedWebTransparent", Boolean.TRUE);
    }

    @JvmStatic
    public static final boolean enableFixRenderStatusError() {
        return getBooleanConfigLocal("themis_common_config", "enableFixRenderStatusError", Boolean.TRUE);
    }

    public final boolean enableFixAsyncWeexRenderStatusError() {
        return getBooleanConfigLocal("themis_common_config", "enableFixAsyncWeexRenderStatusError", Boolean.TRUE);
    }

    @JvmStatic
    public static final boolean enableAddInitData() {
        return getBooleanConfigLocal("themis_common_config", "enableAddInitData", Boolean.TRUE);
    }

    @JvmStatic
    public static final boolean enableInstanceControl() {
        return getBooleanConfigLocal("themis_common_config", "enable_instance_control", Boolean.TRUE);
    }

    @JvmStatic
    public static final boolean enableReportUtOnCreate() {
        return getBooleanConfigLocal("themis_common_config", "enableReportUtOnCreate", Boolean.FALSE);
    }

    @JvmStatic
    public static final boolean enableAsyncJSAPI() {
        return getBooleanConfigLocal("themis_common_config", "enableAsyncJSAPI", Boolean.TRUE);
    }

    @JvmStatic
    public static final boolean enableSetParentIdToWebView() {
        return getBooleanConfigLocal("themis_common_config", "enableSetParentIdToWebView", Boolean.TRUE);
    }

    @JvmStatic
    public static final int getFallbackMode() {
        return getIntConfig("themis_common_config", "pageFallbackStrategyMode", 1);
    }

    @JvmStatic
    public static final int getFallBackDefaultDocumentSize() {
        return getIntConfigLocal("themis_common_config", "uniapp_fallback_default_min_document_size", 20);
    }

    @JvmStatic
    @NotNull
    public static final List<String> getFallBackDefaultRequiredElements() {
        try {
            Object object = JSON.parseObject(getStringConfigLocal("themis_common_config", "uniapp_fallback_default_required_elements", "[\"head\", \"meta\", \"body\"]"), (Type) List.class, new Feature[0]);
            Intrinsics.checkNotNullExpressionValue(object, "parseObject<List<String>…gLocal, List::class.java)");
            return (List) object;
        } catch (Throwable th) {
            TMSLogger.m78603e("TMSConfigUtils", Intrinsics.stringPlus("getFallBackDefaultRequiredElements error ", th.getMessage()));
            return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"head", AtomString.ATOM_meta, AgooConstants.MESSAGE_BODY});
        }
    }

    @JvmStatic
    public static final boolean enableHttpErrorPageFallbackForAllSolutions() {
        return getBooleanConfigLocal("themis_common_config", "enableHttpErrorPageFallbackForAllSolutions", Boolean.FALSE);
    }

    @JvmStatic
    public static final boolean enableFixForceWindowRatio() {
        return getBooleanConfigLocal("themis_common_config", "enableFixForceWindowRatio", Boolean.TRUE);
    }

    @JvmStatic
    public static final boolean enableFixPageResizeListenerAPI() {
        return getBooleanConfigLocal("themis_common_config", "enableFixPageResizeListenerAPI", Boolean.TRUE);
    }
}
