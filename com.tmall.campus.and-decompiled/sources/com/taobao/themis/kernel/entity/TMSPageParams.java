package com.taobao.themis.kernel.entity;

import com.alibaba.fastjson.JSONObject;
import com.taobao.themis.kernel.container.PageModel;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TMSPageParams.kt */
/* JADX INFO: loaded from: classes7.dex */
public final class TMSPageParams {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    public final JSONObject extraParams;

    @NotNull
    public final PageModel pageModel;

    public TMSPageParams(@NotNull PageModel pageModel, @NotNull JSONObject extraParams) {
        Intrinsics.checkNotNullParameter(pageModel, "pageModel");
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        this.pageModel = pageModel;
        this.extraParams = extraParams;
    }

    @NotNull
    public final JSONObject getExtraParams() {
        return this.extraParams;
    }

    @NotNull
    public final PageModel getPageModel() {
        return this.pageModel;
    }

    public final boolean getIsHomePage() {
        return Companion.convertBoolean(this.extraParams, "isHomePage", false);
    }

    public final boolean isPreRender() {
        return Companion.convertBoolean(this.extraParams, "isPreRender", false);
    }

    public final boolean getStatusBarImmersiveEnable() {
        return Companion.convertBoolean(this.extraParams, "statusBarImmersiveEnable", false);
    }

    @Nullable
    public final Map<String, Object> getPageProps() {
        Object obj = this.extraParams.get("pageProps");
        if (TypeIntrinsics.isMutableMap(obj)) {
            return (Map) obj;
        }
        return null;
    }

    public final boolean isTabItemPage() {
        return Companion.convertBoolean(this.extraParams, "isTabItemPage", false);
    }

    public final boolean isHeaderPage() {
        return Companion.convertBoolean(this.extraParams, "isHeaderPage", false);
    }

    public final boolean isPushPage() {
        return Companion.convertBoolean(this.extraParams, "isPushPage", false);
    }

    public final boolean isVirtualTabPage() {
        return Companion.convertBoolean(this.extraParams, "isVirtualTabPage", false);
    }

    /* JADX INFO: compiled from: TMSPageParams.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        public final boolean convertBoolean(JSONObject jSONObject, String str, boolean z) {
            Boolean boolValueOf = jSONObject == null ? null : Boolean.valueOf(jSONObject.getBooleanValue(str));
            if (boolValueOf == null) {
                return z;
            }
            if (Intrinsics.areEqual("false", boolValueOf.toString())) {
                return false;
            }
            return Intrinsics.areEqual("true", boolValueOf.toString());
        }
    }
}
