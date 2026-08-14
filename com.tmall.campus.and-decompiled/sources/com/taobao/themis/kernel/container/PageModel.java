package com.taobao.themis.kernel.container;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.annotation.JSONField;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.themis.kernel.metaInfo.manifest.AppManifest;
import com.taobao.themis.kernel.metaInfo.manifest.QueryPass;
import com.taobao.themis.utils.TMSJsonExtKt;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ContainerModel.kt */
/* JADX INFO: loaded from: classes7.dex */
public final class PageModel {
    public boolean autofocus;

    @Nullable
    public List<String> children;
    public boolean enableFallback;
    public final boolean external;

    @Nullable
    public AppManifest.PageFallbackStrategy fallbackStrategy;

    @Nullable
    public JSONObject groupConfig;

    /* JADX INFO: renamed from: id */
    @Nullable
    public final String f71323id;

    @Nullable
    public String pageType;

    @Nullable
    public final QueryPass queryPass;

    @Nullable
    public final String renderer;

    @Nullable
    public String url;

    @Nullable
    public final String version;

    @Nullable
    public Window window;

    public PageModel() {
        this(null, null, null, null, false, null, null, false, null, null, null, null, false, 8191, null);
    }

    @NotNull
    public final PageModel copy(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, boolean z, @Nullable Window window, @Nullable QueryPass queryPass, boolean z2, @Nullable String str5, @Nullable List<String> list, @Nullable JSONObject jSONObject, @Nullable AppManifest.PageFallbackStrategy pageFallbackStrategy, boolean z3) {
        return new PageModel(str, str2, str3, str4, z, window, queryPass, z2, str5, list, jSONObject, pageFallbackStrategy, z3);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PageModel)) {
            return false;
        }
        PageModel pageModel = (PageModel) obj;
        return Intrinsics.areEqual(this.f71323id, pageModel.f71323id) && Intrinsics.areEqual(this.url, pageModel.url) && Intrinsics.areEqual(this.version, pageModel.version) && Intrinsics.areEqual(this.renderer, pageModel.renderer) && this.external == pageModel.external && Intrinsics.areEqual(this.window, pageModel.window) && Intrinsics.areEqual(this.queryPass, pageModel.queryPass) && this.autofocus == pageModel.autofocus && Intrinsics.areEqual(this.pageType, pageModel.pageType) && Intrinsics.areEqual(this.children, pageModel.children) && Intrinsics.areEqual(this.groupConfig, pageModel.groupConfig) && Intrinsics.areEqual(this.fallbackStrategy, pageModel.fallbackStrategy) && this.enableFallback == pageModel.enableFallback;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10, types: [int] */
    /* JADX WARN: Type inference failed for: r2v18, types: [int] */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v39 */
    /* JADX WARN: Type inference failed for: r2v40 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v2 */
    public int hashCode() {
        String str = this.f71323id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.url;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.version;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.renderer;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        boolean z = this.external;
        ?? r2 = z;
        if (z) {
            r2 = 1;
        }
        int i = (iHashCode4 + r2) * 31;
        Window window = this.window;
        int iHashCode5 = (i + (window == null ? 0 : window.hashCode())) * 31;
        QueryPass queryPass = this.queryPass;
        int iHashCode6 = (iHashCode5 + (queryPass == null ? 0 : queryPass.hashCode())) * 31;
        boolean z2 = this.autofocus;
        ?? r22 = z2;
        if (z2) {
            r22 = 1;
        }
        int i2 = (iHashCode6 + r22) * 31;
        String str5 = this.pageType;
        int iHashCode7 = (i2 + (str5 == null ? 0 : str5.hashCode())) * 31;
        List<String> list = this.children;
        int iHashCode8 = (iHashCode7 + (list == null ? 0 : list.hashCode())) * 31;
        JSONObject jSONObject = this.groupConfig;
        int iHashCode9 = (iHashCode8 + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
        AppManifest.PageFallbackStrategy pageFallbackStrategy = this.fallbackStrategy;
        int iHashCode10 = (iHashCode9 + (pageFallbackStrategy != null ? pageFallbackStrategy.hashCode() : 0)) * 31;
        boolean z3 = this.enableFallback;
        return iHashCode10 + (z3 ? 1 : z3);
    }

    @NotNull
    public String toString() {
        return "PageModel(id=" + ((Object) this.f71323id) + ", url=" + ((Object) this.url) + ", version=" + ((Object) this.version) + ", renderer=" + ((Object) this.renderer) + ", external=" + this.external + ", window=" + this.window + ", queryPass=" + this.queryPass + ", autofocus=" + this.autofocus + ", pageType=" + ((Object) this.pageType) + ", children=" + this.children + ", groupConfig=" + this.groupConfig + ", fallbackStrategy=" + this.fallbackStrategy + ", enableFallback=" + this.enableFallback + DinamicTokenizer.TokenRPR;
    }

    public PageModel(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, boolean z, @Nullable Window window, @Nullable QueryPass queryPass, boolean z2, @Nullable String str5, @Nullable List<String> list, @Nullable JSONObject jSONObject, @Nullable AppManifest.PageFallbackStrategy pageFallbackStrategy, boolean z3) {
        this.f71323id = str;
        this.url = str2;
        this.version = str3;
        this.renderer = str4;
        this.external = z;
        this.window = window;
        this.queryPass = queryPass;
        this.autofocus = z2;
        this.pageType = str5;
        this.children = list;
        this.groupConfig = jSONObject;
        this.fallbackStrategy = pageFallbackStrategy;
        this.enableFallback = z3;
    }

    public /* synthetic */ PageModel(String str, String str2, String str3, String str4, boolean z, Window window, QueryPass queryPass, boolean z2, String str5, List list, JSONObject jSONObject, AppManifest.PageFallbackStrategy pageFallbackStrategy, boolean z3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? false : z, (i & 32) != 0 ? null : window, (i & 64) != 0 ? null : queryPass, (i & 128) != 0 ? false : z2, (i & 256) != 0 ? null : str5, (i & 512) != 0 ? null : list, (i & 1024) != 0 ? null : jSONObject, (i & 2048) == 0 ? pageFallbackStrategy : null, (i & 4096) == 0 ? z3 : false);
    }

    @Nullable
    public final String getId() {
        return this.f71323id;
    }

    @Nullable
    public final String getUrl() {
        return this.url;
    }

    @Nullable
    public final String getVersion() {
        return this.version;
    }

    @Nullable
    public final String getRenderer() {
        return this.renderer;
    }

    @Nullable
    public final Window getWindow() {
        return this.window;
    }

    public final void setWindow(@Nullable Window window) {
        this.window = window;
    }

    @Nullable
    public final QueryPass getQueryPass() {
        return this.queryPass;
    }

    public final boolean getAutofocus() {
        return this.autofocus;
    }

    @Nullable
    public final List<String> getChildren() {
        return this.children;
    }

    public final boolean getEnableFallback() {
        return this.enableFallback;
    }

    public final boolean isSwiperEnabled() {
        JSONObject jSONObject = this.groupConfig;
        if (jSONObject == null) {
            return false;
        }
        return TMSJsonExtKt.getBooleanWithDefault(jSONObject, "swiperEnable", false);
    }

    public final boolean isSwiperModel() {
        List<String> list;
        return (!Intrinsics.areEqual(this.pageType, "swiper") || (list = this.children) == null || list.isEmpty()) ? false : true;
    }

    public final int getDefaultIndex() {
        int intValue;
        List<String> list;
        JSONObject jSONObject;
        try {
            jSONObject = this.groupConfig;
        } catch (Exception unused) {
        }
        if (jSONObject != null) {
            intValue = jSONObject.getIntValue("defaultIndex");
            list = this.children;
            if (list != null && intValue >= 0 && intValue < list.size()) {
                return intValue;
            }
            return 0;
        }
        intValue = 0;
        list = this.children;
        if (list != null) {
            return intValue;
        }
        return 0;
    }

    @JSONField(deserialize = false, serialize = false)
    @NotNull
    public final AppManifest.PageFallbackStrategy getOrDefaultFallbackStrategy() {
        AppManifest.PageFallbackStrategy pageFallbackStrategy = this.fallbackStrategy;
        return pageFallbackStrategy == null ? AppManifest.PageFallbackStrategy.Companion.getDEFAULT_PAGE_STRATEGY() : pageFallbackStrategy;
    }
}
