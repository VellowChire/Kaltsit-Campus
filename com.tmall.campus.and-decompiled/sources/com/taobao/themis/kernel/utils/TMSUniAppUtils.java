package com.taobao.themis.kernel.utils;

import android.net.Uri;
import android.text.TextUtils;
import android.util.LruCache;
import com.ali.user.mobile.rpc.ApiConstants;
import com.alipay.sdk.p048m.p075n.C3734a;
import com.bytedance.pangle.provider.ContentProviderManager;
import com.huawei.hms.actions.SearchIntents;
import com.taobao.android.dinamicx.template.utils.DXTemplateNamePathUtil;
import com.taobao.android.weex_framework.module.builtin.WXDomModule;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.themis.kernel.adapter.IEnvironmentService;
import com.taobao.themis.kernel.basic.TMSLogger;
import com.taobao.themis.kernel.manager.TMSAdapterManager;
import com.taobao.themis.kernel.metaInfo.TMSMetaInfoWrapper;
import com.taobao.themis.kernel.metaInfo.manifest.AppManifest;
import com.taobao.themis.kernel.metaInfo.manifest.PageExtKt;
import com.taobao.themis.kernel.metaInfo.manifest.QueryPass;
import com.taobao.themis.utils.TMSCommonUtils;
import com.taobao.themis.utils.TMSUrlUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchGroup;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.Typography;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TMSUniAppUtils.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001:\u00016B\t\b\u0002¢\u0006\u0004\b4\u00105J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006JI\u0010\r\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\n2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\nH\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0007¢\u0006\u0004\b\u0014\u0010\u0013J\u0017\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0015¢\u0006\u0004\b\u0019\u0010\u001aJ)\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u00072\b\b\u0002\u0010\u001c\u001a\u00020\u00042\b\b\u0002\u0010\u001d\u001a\u00020\u0004¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010#\u001a\u0004\u0018\u00010\"2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00152\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b#\u0010$J)\u0010'\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\b\u0010&\u001a\u0004\u0018\u00010%2\b\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b)\u0010*J\u0019\u0010+\u001a\u00020\u0004*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b+\u0010,JI\u0010-\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\n2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\nH\u0002¢\u0006\u0004\b-\u0010\u000eR\u0014\u0010/\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R \u00102\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0015018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103¨\u00067"}, m86443d2 = {"Lcom/taobao/themis/kernel/utils/TMSUniAppUtils;", "", "Landroid/net/Uri;", ContentProviderManager.PROVIDER_URI, "", "isUniApp", "(Landroid/net/Uri;)Z", "", "url", "queries", "", "allowList", "ignoreList", "completeQueries", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)Ljava/lang/String;", "bundleUrl", "isValidWeexV2URL", "(Ljava/lang/String;)Z", "getManifestOnlineUrl", "()Ljava/lang/String;", "getManifestPreUrl", "Lcom/taobao/themis/kernel/utils/TMSUniAppUtils$UniAppBaseInfo;", "parseUniAppUrl", "(Ljava/lang/String;)Lcom/taobao/themis/kernel/utils/TMSUniAppUtils$UniAppBaseInfo;", ApiConstants.ApiField.BASE_INFO, "canSaveManifest", "(Lcom/taobao/themis/kernel/utils/TMSUniAppUtils$UniAppBaseInfo;)Z", "id", "isPreload", "isPre", "generateManifestUrlWithId", "(Ljava/lang/String;ZZ)Ljava/lang/String;", "Lcom/taobao/themis/kernel/metaInfo/TMSMetaInfoWrapper;", "metaInfo", "Lcom/taobao/themis/kernel/metaInfo/manifest/AppManifest$Page;", "getFirstLoadPage", "(Lcom/taobao/themis/kernel/utils/TMSUniAppUtils$UniAppBaseInfo;Lcom/taobao/themis/kernel/metaInfo/TMSMetaInfoWrapper;)Lcom/taobao/themis/kernel/metaInfo/manifest/AppManifest$Page;", "Lcom/taobao/themis/kernel/metaInfo/manifest/QueryPass;", "queryPass", "getTargetUrlWithQueryPass", "(Ljava/lang/String;Lcom/taobao/themis/kernel/metaInfo/manifest/QueryPass;Ljava/lang/String;)Ljava/lang/String;", "getPageRendererFromQuery", "(Ljava/lang/String;)Ljava/lang/String;", "equal", "(Landroid/net/Uri;Landroid/net/Uri;)Z", "completeQueriesOld", "Lkotlin/text/Regex;", "pattern", "Lkotlin/text/Regex;", "Landroid/util/LruCache;", "baseInfoCache", "Landroid/util/LruCache;", "<init>", "()V", "UniAppBaseInfo", "themis_kernel_release"}, m86444k = 1, m86445mv = {1, 6, 0})
public final class TMSUniAppUtils {

    @NotNull
    public static final TMSUniAppUtils INSTANCE = new TMSUniAppUtils();

    @NotNull
    public static final Regex pattern = new Regex("^(https?://[^/]+/wow/z/uniapp/)([0-9]+)/?([^?]+)?");

    @NotNull
    public static final LruCache<String, UniAppBaseInfo> baseInfoCache = new LruCache<>(5);

    /* JADX INFO: compiled from: TMSUniAppUtils.kt */
    @Metadata(m86442d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b#\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\u001a\u0010\u0011\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u000eR\u001a\u0010\u0013\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000eR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\bR\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0006\"\u0004\b\u001a\u0010\bR\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0006\"\u0004\b\u001d\u0010\bR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0006\"\u0004\b \u0010\bR\u001a\u0010!\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\f\"\u0004\b#\u0010\u000eR\u001c\u0010$\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0006\"\u0004\b&\u0010\bR\u001c\u0010'\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0006\"\u0004\b)\u0010\bR\u001c\u0010*\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u0006\"\u0004\b,\u0010\b¨\u0006-"}, m86443d2 = {"Lcom/taobao/themis/kernel/utils/TMSUniAppUtils$UniAppBaseInfo;", "", "()V", "baseUrl", "", "getBaseUrl", "()Ljava/lang/String;", "setBaseUrl", "(Ljava/lang/String;)V", "forceCache", "", "getForceCache", "()Z", "setForceCache", "(Z)V", "isExternal", "setExternal", "isMockManifest", "setMockManifest", "isPre", "setPre", "manifestUrl", "getManifestUrl", "setManifestUrl", "originUrl", "getOriginUrl", "setOriginUrl", "pageId", "getPageId", "setPageId", SearchIntents.EXTRA_QUERY, "getQuery", "setQuery", "rapidMode", "getRapidMode", "setRapidMode", "renderer", "getRenderer", "setRenderer", "subPageId", "getSubPageId", "setSubPageId", "uniAppId", "getUniAppId", "setUniAppId", "themis_kernel_release"}, m86444k = 1, m86445mv = {1, 6, 0}, m86447xi = 48)
    public static final class UniAppBaseInfo {

        @Nullable
        public String baseUrl;
        public boolean forceCache;
        public boolean isExternal;
        public boolean isMockManifest;
        public boolean isPre;

        @Nullable
        public String manifestUrl;

        @Nullable
        public String originUrl;

        @Nullable
        public String pageId;

        @Nullable
        public String query;
        public boolean rapidMode;

        @Nullable
        public String renderer;

        @Nullable
        public String subPageId;

        @Nullable
        public String uniAppId;

        @Nullable
        public final String getBaseUrl() {
            return this.baseUrl;
        }

        public final void setBaseUrl(@Nullable String str) {
            this.baseUrl = str;
        }

        @Nullable
        public final String getUniAppId() {
            return this.uniAppId;
        }

        public final void setUniAppId(@Nullable String str) {
            this.uniAppId = str;
        }

        @Nullable
        public final String getPageId() {
            return this.pageId;
        }

        public final void setPageId(@Nullable String str) {
            this.pageId = str;
        }

        @Nullable
        public final String getOriginUrl() {
            return this.originUrl;
        }

        public final void setOriginUrl(@Nullable String str) {
            this.originUrl = str;
        }

        @Nullable
        public final String getManifestUrl() {
            return this.manifestUrl;
        }

        public final void setManifestUrl(@Nullable String str) {
            this.manifestUrl = str;
        }

        @Nullable
        public final String getQuery() {
            return this.query;
        }

        public final void setQuery(@Nullable String str) {
            this.query = str;
        }

        /* JADX INFO: renamed from: isExternal, reason: from getter */
        public final boolean getIsExternal() {
            return this.isExternal;
        }

        public final void setExternal(boolean z) {
            this.isExternal = z;
        }

        /* JADX INFO: renamed from: isMockManifest, reason: from getter */
        public final boolean getIsMockManifest() {
            return this.isMockManifest;
        }

        public final void setMockManifest(boolean z) {
            this.isMockManifest = z;
        }

        /* JADX INFO: renamed from: isPre, reason: from getter */
        public final boolean getIsPre() {
            return this.isPre;
        }

        public final void setPre(boolean z) {
            this.isPre = z;
        }

        @Nullable
        public final String getSubPageId() {
            return this.subPageId;
        }

        public final void setSubPageId(@Nullable String str) {
            this.subPageId = str;
        }

        public final boolean getRapidMode() {
            return this.rapidMode;
        }

        public final void setRapidMode(boolean z) {
            this.rapidMode = z;
        }

        @Nullable
        public final String getRenderer() {
            return this.renderer;
        }

        public final void setRenderer(@Nullable String str) {
            this.renderer = str;
        }

        public final boolean getForceCache() {
            return this.forceCache;
        }

        public final void setForceCache(boolean z) {
            this.forceCache = z;
        }
    }

    @JvmStatic
    public static final boolean isUniApp(@Nullable Uri uri) {
        UniAppBaseInfo uniAppUrl;
        String path;
        if (!TMSConfigUtils.enableUniApp() || (uniAppUrl = INSTANCE.parseUniAppUrl(String.valueOf(uri))) == null || StringsKt__StringsKt.contains$default((CharSequence) TMSConfigUtils.uniAppBlackList(), (CharSequence) String.valueOf(uniAppUrl.getUniAppId()), false, 2, (Object) null)) {
            return false;
        }
        if (Intrinsics.areEqual(uri == null ? null : uri.getQueryParameter("tms_force_h5"), "true")) {
            return false;
        }
        if (Intrinsics.areEqual(uri == null ? null : uri.getQueryParameter("tms_force_weex"), "true") || uri == null || Intrinsics.areEqual(uri.getQueryParameter("isUniApp"), "false")) {
            return false;
        }
        String queryParameter = uri.getQueryParameter("uniapp_id");
        return (queryParameter != null && (StringsKt__StringsJVMKt.isBlank(queryParameter) ^ true)) || (path = uri.getPath()) == null || StringsKt__StringsKt.contains$default((CharSequence) path, (CharSequence) "wow/z/uniapp", false, 2, (Object) null);
    }

    @NotNull
    public final String getManifestOnlineUrl() {
        if (TMSConfigUtils.INSTANCE.enableNewManifestUrl()) {
            return "https://app-manifest.m.taobao.com/wow/z/uniapp/";
        }
        return "https://pages-fast.m.taobao.com/wow/z/uniapp/";
    }

    @NotNull
    public final String getManifestPreUrl() {
        return "https://pre-pages-fast.m.taobao.com/wow/z/uniapp/";
    }

    @Nullable
    public final UniAppBaseInfo parseUniAppUrl(@NotNull String url) {
        String str;
        String value;
        String value2;
        Intrinsics.checkNotNullParameter(url, "url");
        LruCache<String, UniAppBaseInfo> lruCache = baseInfoCache;
        UniAppBaseInfo uniAppBaseInfo = lruCache.get(url);
        if (uniAppBaseInfo != null) {
            return uniAppBaseInfo;
        }
        Uri uri = Uri.parse(url);
        UniAppBaseInfo uniAppBaseInfo2 = new UniAppBaseInfo();
        str = "/";
        if (!TextUtils.isEmpty(uri.getQueryParameter("uniapp_id"))) {
            uniAppBaseInfo2.setBaseUrl(url);
            uniAppBaseInfo2.setUniAppId(uri.getQueryParameter("uniapp_id"));
            String queryParameter = uri.getQueryParameter("uniapp_page");
            uniAppBaseInfo2.setPageId(queryParameter != null ? queryParameter : "/");
            uniAppBaseInfo2.setPre(Intrinsics.areEqual(uri.getQueryParameter("uniapp_env"), "pre"));
            String uniAppId = uniAppBaseInfo2.getUniAppId();
            uniAppBaseInfo2.setManifestUrl(generateManifestUrlWithId(uniAppId != null ? uniAppId : "", false, uniAppBaseInfo2.getIsPre()));
            uniAppBaseInfo2.setExternal(true);
        } else {
            MatchResult matchResultFind$default = Regex.find$default(pattern, url, 0, 2, null);
            if (matchResultFind$default == null) {
                return null;
            }
            MatchGroup matchGroup = matchResultFind$default.getGroups().get(1);
            uniAppBaseInfo2.setBaseUrl(matchGroup == null ? null : matchGroup.getValue());
            MatchGroup matchGroup2 = matchResultFind$default.getGroups().get(2);
            if (matchGroup2 == null || (value = matchGroup2.getValue()) == null) {
                value = "";
            }
            uniAppBaseInfo2.setUniAppId(value);
            MatchGroup matchGroup3 = matchResultFind$default.getGroups().get(3);
            if (matchGroup3 != null && (value2 = matchGroup3.getValue()) != null) {
                str = value2;
            }
            uniAppBaseInfo2.setPageId(str);
            String host = uri.getHost();
            uniAppBaseInfo2.setPre(host != null && StringsKt__StringsJVMKt.startsWith$default(host, "pre-", false, 2, null));
            String uniAppId2 = uniAppBaseInfo2.getUniAppId();
            uniAppBaseInfo2.setManifestUrl(generateManifestUrlWithId(uniAppId2 != null ? uniAppId2 : "", false, uniAppBaseInfo2.getIsPre()));
        }
        if (TMSConfigUtils.enableSwiperSubPageQuery() && StringsKt__StringsKt.contains$default((CharSequence) url, (CharSequence) "uniapp_sub_page", false, 2, (Object) null)) {
            uniAppBaseInfo2.setSubPageId(uri.getQueryParameter("uniapp_sub_page"));
        }
        uniAppBaseInfo2.setOriginUrl(url);
        uniAppBaseInfo2.setQuery(uri.getEncodedQuery());
        if (CommonExtKt.isDebugMode()) {
            TMSLogger.m78603e("TMSUniAppUtils", "hit debugMode");
            String queryParameter2 = uri.getQueryParameter("_manifest");
            if (queryParameter2 != null) {
                TMSLogger.m78603e("TMSUniAppUtils", "mock manifest");
                uniAppBaseInfo2.setManifestUrl(queryParameter2);
                if (!Intrinsics.areEqual(TMSUrlUtils.getUrlParamByKey(url, "tms_auto_reload"), "true")) {
                    uniAppBaseInfo2.setMockManifest(true);
                }
            }
        }
        uniAppBaseInfo2.setRapidMode(Intrinsics.areEqual(uri.getQueryParameter("uniapp_mode"), "rapid"));
        uniAppBaseInfo2.setRenderer(uri.getQueryParameter("uniapp_renderer"));
        uniAppBaseInfo2.setForceCache(uri.getBooleanQueryParameter("_forceCache", false));
        lruCache.put(url, uniAppBaseInfo2);
        return uniAppBaseInfo2;
    }

    public final boolean canSaveManifest(@NotNull UniAppBaseInfo baseInfo) {
        Intrinsics.checkNotNullParameter(baseInfo, "baseInfo");
        return baseInfo.getForceCache() || !baseInfo.getIsPre();
    }

    @NotNull
    public final String generateManifestUrlWithId(@NotNull String id, boolean isPreload, boolean isPre) {
        String manifestOnlineUrl;
        Intrinsics.checkNotNullParameter(id, "id");
        if (isPreload) {
            manifestOnlineUrl = TMSConfigUtils.INSTANCE.getManifestPreloadUrl();
        } else if (isPre) {
            manifestOnlineUrl = getManifestPreUrl();
        } else {
            manifestOnlineUrl = getManifestOnlineUrl();
        }
        if (TMSConfigUtils.INSTANCE.enableNewManifestPath()) {
            return manifestOnlineUrl + id + DXTemplateNamePathUtil.DIR;
        }
        return manifestOnlineUrl + id + "?wh_showError=false&x-ssr=true";
    }

    @Nullable
    public final AppManifest.Page getFirstLoadPage(@Nullable UniAppBaseInfo baseInfo, @NotNull TMSMetaInfoWrapper metaInfo) {
        String pageId;
        Object next;
        AppManifest.Page page;
        List<AppManifest.Page> manifestPages;
        Object next2;
        AppManifest.Page page2;
        String str;
        List<AppManifest.Page> manifestPages2;
        Intrinsics.checkNotNullParameter(metaInfo, "metaInfo");
        Object obj = null;
        if (baseInfo == null || (pageId = baseInfo.getPageId()) == null) {
            return null;
        }
        List<AppManifest.Page> manifestPages3 = metaInfo.getManifestPages();
        if (manifestPages3 == null) {
            page = null;
        } else {
            Iterator<T> it = manifestPages3.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.areEqual(((AppManifest.Page) next).getId(), pageId)) {
                    break;
                }
            }
            page = (AppManifest.Page) next;
        }
        if (!TMSConfigUtils.enableFixSwiperPagePreload() || page == null || !PageExtKt.isSwiper(page)) {
            return page;
        }
        String subPageId = baseInfo.getSubPageId();
        if (subPageId == null || (manifestPages = metaInfo.getManifestPages()) == null) {
            page2 = null;
        } else {
            Iterator<T> it2 = manifestPages.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it2.next();
                if (Intrinsics.areEqual(((AppManifest.Page) next2).getId(), subPageId)) {
                    break;
                }
            }
            page2 = (AppManifest.Page) next2;
        }
        if (page2 != null) {
            return page2;
        }
        List<String> children = page.getChildren();
        if (children == null || (str = children.get(PageExtKt.getSwiperDefaultIndex(page))) == null || (manifestPages2 = metaInfo.getManifestPages()) == null) {
            return null;
        }
        Iterator<T> it3 = manifestPages2.iterator();
        while (true) {
            if (!it3.hasNext()) {
                break;
            }
            Object next3 = it3.next();
            if (Intrinsics.areEqual(((AppManifest.Page) next3).getId(), str)) {
                obj = next3;
                break;
            }
        }
        return (AppManifest.Page) obj;
    }

    public final String completeQueriesOld(String url, String queries, List<String> allowList, List<String> ignoreList) {
        String str;
        String str2;
        if (url == null) {
            return null;
        }
        if (queries == null) {
            return url;
        }
        Uri uri = Uri.parse(url);
        Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
        List<String> listSplit$default = StringsKt__StringsKt.split$default((CharSequence) queries, new String[]{"&"}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList();
        boolean z = allowList != null;
        for (String str3 : listSplit$default) {
            try {
                Result.Companion companion = Result.INSTANCE;
                List listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) str3, new String[]{"="}, false, 0, 6, (Object) null);
                str = (String) listSplit$default2.get(0);
                str2 = (String) listSplit$default2.get(1);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m87511constructorimpl(ResultKt.createFailure(th));
            }
            if (!z || allowList == null || !allowList.contains(str)) {
                if (!z && (ignoreList == null || !ignoreList.contains(str))) {
                }
                Result.m87511constructorimpl(Unit.INSTANCE);
            }
            arrayList.add(str);
            builderClearQuery.appendQueryParameter(str, str2);
            Result.m87511constructorimpl(Unit.INSTANCE);
        }
        for (String str4 : uri.getQueryParameterNames()) {
            if (!arrayList.contains(str4)) {
                builderClearQuery.appendQueryParameter(str4, uri.getQueryParameter(str4));
            }
        }
        return builderClearQuery.build().toString();
    }

    public static /* synthetic */ String completeQueries$default(String str, String str2, List list, List list2, int i, Object obj) {
        if ((i & 4) != 0) {
            list = null;
        }
        if ((i & 8) != 0) {
            list2 = null;
        }
        return completeQueries(str, str2, list, list2);
    }

    @JvmStatic
    @Nullable
    public static final String completeQueries(@Nullable String url, @Nullable String queries, @Nullable List<String> allowList, @Nullable List<String> ignoreList) {
        String str;
        String str2;
        if (!TMSConfigUtils.INSTANCE.enableFixQueryEncodeV2()) {
            return INSTANCE.completeQueriesOld(url, queries, allowList, ignoreList);
        }
        if (url == null) {
            return null;
        }
        if (queries == null) {
            return url;
        }
        Uri uri = Uri.parse(url);
        Map<String, String> targetParams = TMSUrlUtils.getUrlParams(url);
        List<String> listSplit$default = StringsKt__StringsKt.split$default((CharSequence) queries, new String[]{"&"}, false, 0, 6, (Object) null);
        int i = 0;
        boolean z = allowList != null;
        for (String str3 : listSplit$default) {
            try {
                Result.Companion companion = Result.INSTANCE;
                List listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) str3, new String[]{"="}, false, 0, 6, (Object) null);
                str = (String) listSplit$default2.get(0);
                str2 = (String) listSplit$default2.get(1);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m87511constructorimpl(ResultKt.createFailure(th));
            }
            if (!z || allowList == null || !allowList.contains(str)) {
                if (!z && (ignoreList == null || !ignoreList.contains(str))) {
                }
                Result.m87511constructorimpl(Unit.INSTANCE);
            }
            Intrinsics.checkNotNullExpressionValue(targetParams, "targetParams");
            targetParams.put(str, str2);
            Result.m87511constructorimpl(Unit.INSTANCE);
        }
        StringBuilder sb = new StringBuilder();
        for (Object obj : targetParams.keySet()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            String str4 = (String) obj;
            if (i == 0) {
                sb.append(str4 + C3734a.f5362h + ((Object) targetParams.get(str4)));
            } else {
                sb.append(Typography.amp + str4 + C3734a.f5362h + ((Object) targetParams.get(str4)));
            }
            i = i2;
        }
        return uri.buildUpon().encodedQuery(sb.toString()).build().toString();
    }

    @NotNull
    public final String getTargetUrlWithQueryPass(@NotNull String url, @Nullable QueryPass queryPass, @Nullable String queries) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (queries == null || StringsKt__StringsJVMKt.isBlank(queries) || queryPass == null) {
            return url;
        }
        List<String> allow = queryPass.getAllow();
        if (allow != null && !allow.isEmpty()) {
            List<String> allow2 = queryPass.getAllow();
            Intrinsics.checkNotNull(allow2);
            if (allow2.contains(AtomString.ATOM__star_)) {
                String strCompleteQueries$default = completeQueries$default(url, queries, null, null, 12, null);
                Intrinsics.checkNotNull(strCompleteQueries$default);
                return strCompleteQueries$default;
            }
            String strCompleteQueries$default2 = completeQueries$default(url, queries, queryPass.getAllow(), null, 8, null);
            Intrinsics.checkNotNull(strCompleteQueries$default2);
            return strCompleteQueries$default2;
        }
        List<String> ignore = queryPass.getIgnore();
        if (ignore == null || ignore.isEmpty()) {
            return url;
        }
        List<String> ignore2 = queryPass.getIgnore();
        Intrinsics.checkNotNull(ignore2);
        if (ignore2.contains(AtomString.ATOM__star_)) {
            return url;
        }
        String strCompleteQueries$default3 = completeQueries$default(url, queries, null, queryPass.getIgnore(), 4, null);
        Intrinsics.checkNotNull(strCompleteQueries$default3);
        return strCompleteQueries$default3;
    }

    @Nullable
    public final String getPageRendererFromQuery(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        String urlParamByKey = TMSUrlUtils.getUrlParamByKey(url, "uniapp_renderer");
        if (urlParamByKey == null) {
            return "web";
        }
        int iHashCode = urlParamByKey.hashCode();
        if (iHashCode != 0) {
            if (iHashCode != 117588) {
                if (iHashCode == 3645441 && urlParamByKey.equals("weex")) {
                    return "weex";
                }
            } else if (urlParamByKey.equals("web")) {
                return "web";
            }
        } else if (urlParamByKey.equals("")) {
            return "web";
        }
        return null;
    }

    public final boolean equal(@NotNull Uri uri, @NotNull Uri uri2) {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        Intrinsics.checkNotNullParameter(uri2, "uri");
        return StringsKt__StringsJVMKt.equals(uri.getHost(), uri2.getHost(), true) && uri.getPort() == uri2.getPort() && StringsKt__StringsJVMKt.equals$default(uri.getPath(), uri2.getPath(), false, 2, null);
    }

    @JvmStatic
    public static final boolean isValidWeexV2URL(@Nullable String bundleUrl) {
        if (TextUtils.isEmpty(bundleUrl)) {
            return false;
        }
        Uri uri = Uri.parse(bundleUrl);
        if (!uri.isHierarchical()) {
            return false;
        }
        String queryParameter = uri.getQueryParameter("weex_mode");
        if (TMSConfigUtils.enableOptimizedWeex()) {
            String queryParameter2 = uri.getQueryParameter("afc_tms_weex");
            String queryParameter3 = uri.getQueryParameter("afc_weex_min_appver");
            String appVersion = ((IEnvironmentService) TMSAdapterManager.getNotNull(IEnvironmentService.class)).getAppVersion();
            if (Intrinsics.areEqual(queryParameter2, "true") && TMSCommonUtils.compareVersion(appVersion, queryParameter3) == 1) {
                return true;
            }
        }
        if (Intrinsics.areEqual(WXDomModule.NAME, queryParameter) || Intrinsics.areEqual("mus", queryParameter)) {
            return (!Intrinsics.areEqual("true", uri.getQueryParameter("wh_weex")) && TextUtils.isEmpty(uri.getQueryParameter("_wx_tpl")) && TextUtils.isEmpty(uri.getQueryParameter("_mus_tpl"))) ? false : true;
        }
        return false;
    }
}
