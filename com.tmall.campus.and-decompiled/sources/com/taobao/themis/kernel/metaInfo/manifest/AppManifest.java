package com.taobao.themis.kernel.metaInfo.manifest;

import com.alibaba.fastjson.JSONObject;
import com.taobao.themis.kernel.basic.TMSLogger;
import com.taobao.themis.kernel.utils.JSONExt;
import com.taobao.themis.kernel.utils.TMSConfigUtils;
import java.io.Serializable;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AppManifest.kt */
/* JADX INFO: loaded from: classes7.dex */
public final class AppManifest implements Serializable {

    @Nullable
    private AppInfo appInfo;

    @Nullable
    private Cache cache;

    @Nullable
    private Container container;
    private boolean preset;

    @Nullable
    private Object variables;

    @Nullable
    public final AppInfo getAppInfo() {
        return this.appInfo;
    }

    public final void setAppInfo(@Nullable AppInfo appInfo) {
        this.appInfo = appInfo;
    }

    @Nullable
    public final Container getContainer() {
        return this.container;
    }

    public final void setContainer(@Nullable Container container) {
        this.container = container;
    }

    @Nullable
    public final Cache getCache() {
        return this.cache;
    }

    public final void setCache(@Nullable Cache cache) {
        this.cache = cache;
    }

    @Nullable
    public final Object getVariables() {
        return this.variables;
    }

    public final void setVariables(@Nullable Object obj) {
        this.variables = obj;
    }

    public final boolean getPreset() {
        return this.preset;
    }

    public final void setPreset(boolean z) {
        this.preset = z;
    }

    /* JADX INFO: compiled from: AppManifest.kt */
    public static final class AppInfo implements Serializable {

        @Nullable
        private String appId;

        @Nullable
        private JSONObject bizInfo;

        @Nullable
        private String bizType;

        @Nullable
        private String logo;

        @Nullable
        private String name;

        @Nullable
        private String version;

        @Nullable
        public final String getAppId() {
            return this.appId;
        }

        public final void setAppId(@Nullable String str) {
            this.appId = str;
        }

        @Nullable
        public final String getVersion() {
            return this.version;
        }

        public final void setVersion(@Nullable String str) {
            this.version = str;
        }

        @Nullable
        public final String getName() {
            return this.name;
        }

        public final void setName(@Nullable String str) {
            this.name = str;
        }

        @Nullable
        public final String getLogo() {
            return this.logo;
        }

        public final void setLogo(@Nullable String str) {
            this.logo = str;
        }

        @Nullable
        public final String getBizType() {
            return this.bizType;
        }

        public final void setBizType(@Nullable String str) {
            this.bizType = str;
        }

        @Nullable
        public final JSONObject getBizInfo() {
            return this.bizInfo;
        }

        public final void setBizInfo(@Nullable JSONObject jSONObject) {
            this.bizInfo = jSONObject;
        }
    }

    /* JADX INFO: compiled from: AppManifest.kt */
    public static final class Container implements Serializable {
        private boolean enableFallback;

        @Nullable
        private PageFallbackStrategy fallbackStrategy;

        @Nullable
        private InstanceControl instanceControl;

        @Nullable
        private List<Page> pages;

        @Nullable
        private Performance performance;

        @Nullable
        private Solution solution;

        @Nullable
        private TabBar tabBar;

        @Nullable
        private JSONObject window;

        @Nullable
        public final Solution getSolution() {
            return this.solution;
        }

        public final void setSolution(@Nullable Solution solution) {
            this.solution = solution;
        }

        @Nullable
        public final List<Page> getPages() {
            return this.pages;
        }

        public final void setPages(@Nullable List<Page> list) {
            this.pages = list;
        }

        @Nullable
        public final Performance getPerformance() {
            return this.performance;
        }

        public final void setPerformance(@Nullable Performance performance) {
            this.performance = performance;
        }

        @Nullable
        public final JSONObject getWindow() {
            return this.window;
        }

        public final void setWindow(@Nullable JSONObject jSONObject) {
            this.window = jSONObject;
        }

        @Nullable
        public final TabBar getTabBar() {
            return this.tabBar;
        }

        public final void setTabBar(@Nullable TabBar tabBar) {
            this.tabBar = tabBar;
        }

        public final boolean getEnableFallback() {
            return this.enableFallback;
        }

        public final void setEnableFallback(boolean z) {
            this.enableFallback = z;
        }

        @Nullable
        public final InstanceControl getInstanceControl() {
            return this.instanceControl;
        }

        public final void setInstanceControl(@Nullable InstanceControl instanceControl) {
            this.instanceControl = instanceControl;
        }

        @Nullable
        public final PageFallbackStrategy getFallbackStrategy() {
            return this.fallbackStrategy;
        }

        public final void setFallbackStrategy(@Nullable PageFallbackStrategy pageFallbackStrategy) {
            this.fallbackStrategy = pageFallbackStrategy;
        }
    }

    /* JADX INFO: compiled from: AppManifest.kt */
    public static final class Page implements Serializable {
        private boolean autofocus;

        @Nullable
        private List<String> children;
        private boolean external;

        @Nullable
        private JSONObject fallbackStrategy;

        @Nullable
        private JSONObject groupConfig;

        /* JADX INFO: renamed from: id */
        @Nullable
        private String f71328id;

        @Nullable
        private String pageType;

        @Nullable
        private QueryPass queryPass;

        @Nullable
        private String renderer;

        @Nullable
        private String url;

        @Nullable
        private String version;

        @Nullable
        private JSONObject window;

        @Nullable
        public final String getId() {
            return this.f71328id;
        }

        public final void setId(@Nullable String str) {
            this.f71328id = str;
        }

        @Nullable
        public final String getUrl() {
            return this.url;
        }

        public final void setUrl(@Nullable String str) {
            this.url = str;
        }

        @Nullable
        public final String getVersion() {
            return this.version;
        }

        public final void setVersion(@Nullable String str) {
            this.version = str;
        }

        @Nullable
        public final String getRenderer() {
            return this.renderer;
        }

        public final void setRenderer(@Nullable String str) {
            this.renderer = str;
        }

        public final boolean getExternal() {
            return this.external;
        }

        public final void setExternal(boolean z) {
            this.external = z;
        }

        @Nullable
        public final JSONObject getWindow() {
            return this.window;
        }

        public final void setWindow(@Nullable JSONObject jSONObject) {
            this.window = jSONObject;
        }

        public final boolean getAutofocus() {
            return this.autofocus;
        }

        public final void setAutofocus(boolean z) {
            this.autofocus = z;
        }

        @Nullable
        public final String getPageType() {
            return this.pageType;
        }

        public final void setPageType(@Nullable String str) {
            this.pageType = str;
        }

        @Nullable
        public final List<String> getChildren() {
            return this.children;
        }

        public final void setChildren(@Nullable List<String> list) {
            this.children = list;
        }

        @Nullable
        public final JSONObject getGroupConfig() {
            return this.groupConfig;
        }

        public final void setGroupConfig(@Nullable JSONObject jSONObject) {
            this.groupConfig = jSONObject;
        }

        @Nullable
        public final QueryPass getQueryPass() {
            return this.queryPass;
        }

        public final void setQueryPass(@Nullable QueryPass queryPass) {
            this.queryPass = queryPass;
        }

        @Nullable
        public final JSONObject getFallbackStrategy() {
            return this.fallbackStrategy;
        }

        public final void setFallbackStrategy(@Nullable JSONObject jSONObject) {
            this.fallbackStrategy = jSONObject;
        }
    }

    /* JADX INFO: compiled from: AppManifest.kt */
    public static final class PageFallbackStrategy implements Serializable {

        @NotNull
        public static final Companion Companion = new Companion(null);

        @NotNull
        private static final PageFallbackStrategy DEFAULT_PAGE_STRATEGY = new PageFallbackStrategy();

        @Nullable
        private String fallbackPage;
        private int minDocumentSize = TMSConfigUtils.getFallBackDefaultDocumentSize();

        @NotNull
        private List<String> requiredElementsDetection = TMSConfigUtils.getFallBackDefaultRequiredElements();

        public final int getMinDocumentSize() {
            return this.minDocumentSize;
        }

        public final void setMinDocumentSize(int i) {
            this.minDocumentSize = i;
        }

        @NotNull
        public final List<String> getRequiredElementsDetection() {
            return this.requiredElementsDetection;
        }

        public final void setRequiredElementsDetection(@NotNull List<String> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.requiredElementsDetection = list;
        }

        @Nullable
        public final String getFallbackPage() {
            return this.fallbackPage;
        }

        public final void setFallbackPage(@Nullable String str) {
            this.fallbackPage = str;
        }

        /* JADX INFO: compiled from: AppManifest.kt */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public Companion() {
            }

            @NotNull
            public final PageFallbackStrategy getDEFAULT_PAGE_STRATEGY() {
                return PageFallbackStrategy.DEFAULT_PAGE_STRATEGY;
            }

            @NotNull
            public final PageFallbackStrategy fromJson(@Nullable JSONObject jSONObject, @NotNull PageFallbackStrategy fallbackStrategy) {
                Object objM87511constructorimpl;
                int iIntValue;
                Intrinsics.checkNotNullParameter(fallbackStrategy, "fallbackStrategy");
                PageFallbackStrategy pageFallbackStrategy = new PageFallbackStrategy();
                try {
                    Result.Companion companion = Result.INSTANCE;
                    String string = null;
                    Integer integerSafely = jSONObject == null ? null : JSONExt.INSTANCE.getIntegerSafely(jSONObject, "minDocumentSize");
                    if (integerSafely != null) {
                        iIntValue = integerSafely.intValue();
                    } else {
                        iIntValue = fallbackStrategy.getMinDocumentSize();
                    }
                    pageFallbackStrategy.setMinDocumentSize(iIntValue);
                    List<String> stringListSafely = jSONObject == null ? null : JSONExt.INSTANCE.getStringListSafely(jSONObject, "requiredElementsDetection");
                    if (stringListSafely == null) {
                        stringListSafely = fallbackStrategy.getRequiredElementsDetection();
                    }
                    pageFallbackStrategy.setRequiredElementsDetection(stringListSafely);
                    if (jSONObject != null) {
                        string = jSONObject.getString("fallbackPage");
                    }
                    if (string == null) {
                        string = fallbackStrategy.getFallbackPage();
                    }
                    pageFallbackStrategy.setFallbackPage(string);
                    objM87511constructorimpl = Result.m87511constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM87511constructorimpl = Result.m87511constructorimpl(ResultKt.createFailure(th));
                }
                Throwable thM87514exceptionOrNullimpl = Result.m87514exceptionOrNullimpl(objM87511constructorimpl);
                if (thM87514exceptionOrNullimpl != null) {
                    TMSLogger.m78604e("PageFallbackStrategy", "parse fallbackStrategy error", thM87514exceptionOrNullimpl);
                }
                return pageFallbackStrategy;
            }
        }
    }

    /* JADX INFO: compiled from: AppManifest.kt */
    public static final class Solution implements Serializable {

        @Nullable
        private String type;

        @Nullable
        public final String getType() {
            return this.type;
        }

        public final void setType(@Nullable String str) {
            this.type = str;
        }
    }

    /* JADX INFO: compiled from: AppManifest.kt */
    public static final class Performance implements Serializable {

        @Nullable
        private List<DataPrefetch> dataPrefetch;

        @Nullable
        private OfflineResource offlineResource;

        @Nullable
        private List<String> prerenderSubPageWhiteList;

        @Nullable
        private List<ResourcePrefetch> resourcePrefetch;

        @Nullable
        public final List<DataPrefetch> getDataPrefetch() {
            return this.dataPrefetch;
        }

        public final void setDataPrefetch(@Nullable List<DataPrefetch> list) {
            this.dataPrefetch = list;
        }

        @Nullable
        public final OfflineResource getOfflineResource() {
            return this.offlineResource;
        }

        public final void setOfflineResource(@Nullable OfflineResource offlineResource) {
            this.offlineResource = offlineResource;
        }

        @Nullable
        public final List<ResourcePrefetch> getResourcePrefetch() {
            return this.resourcePrefetch;
        }

        public final void setResourcePrefetch(@Nullable List<ResourcePrefetch> list) {
            this.resourcePrefetch = list;
        }

        @Nullable
        public final List<String> getPrerenderSubPageWhiteList() {
            return this.prerenderSubPageWhiteList;
        }

        public final void setPrerenderSubPageWhiteList(@Nullable List<String> list) {
            this.prerenderSubPageWhiteList = list;
        }
    }

    /* JADX INFO: compiled from: AppManifest.kt */
    public static final class InstanceControl implements Serializable {

        @Nullable
        private Boolean singletonApp = Boolean.FALSE;

        @Nullable
        public final Boolean getSingletonApp() {
            return this.singletonApp;
        }

        public final void setSingletonApp(@Nullable Boolean bool) {
            this.singletonApp = bool;
        }
    }

    /* JADX INFO: compiled from: AppManifest.kt */
    public static final class OfflineResource implements Serializable {

        @NotNull
        public static final Companion Companion = new Companion(null);

        @NotNull
        public static final String PRELOAD_STRATEGY = "preload";

        @Nullable
        private List<MatchRule> matchRules;

        @Nullable
        private String resourceManifestUrl;

        @Nullable
        private String strategy;

        @Nullable
        public final List<MatchRule> getMatchRules() {
            return this.matchRules;
        }

        public final void setMatchRules(@Nullable List<MatchRule> list) {
            this.matchRules = list;
        }

        @Nullable
        public final String getStrategy() {
            return this.strategy;
        }

        public final void setStrategy(@Nullable String str) {
            this.strategy = str;
        }

        @Nullable
        public final String getResourceManifestUrl() {
            return this.resourceManifestUrl;
        }

        public final void setResourceManifestUrl(@Nullable String str) {
            this.resourceManifestUrl = str;
        }

        /* JADX INFO: compiled from: AppManifest.kt */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public Companion() {
            }
        }
    }

    /* JADX INFO: compiled from: AppManifest.kt */
    public static final class MatchRule implements Serializable {

        @NotNull
        public static final Companion Companion = new Companion(null);

        @NotNull
        public static final String PREFIX_TYPE = "prefix";

        @Nullable
        private String type;

        @Nullable
        private String value;

        @Nullable
        public final String getType() {
            return this.type;
        }

        public final void setType(@Nullable String str) {
            this.type = str;
        }

        @Nullable
        public final String getValue() {
            return this.value;
        }

        public final void setValue(@Nullable String str) {
            this.value = str;
        }

        /* JADX INFO: compiled from: AppManifest.kt */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public Companion() {
            }
        }
    }
}
