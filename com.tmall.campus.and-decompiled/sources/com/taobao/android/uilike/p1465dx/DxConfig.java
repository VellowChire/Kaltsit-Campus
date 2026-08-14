package com.taobao.android.uilike.p1465dx;

import com.alibaba.fastjson.JSONObject;
import com.taobao.android.abilitykit.utils.JsonUtil;
import com.taobao.android.dinamicx.template.download.DXTemplateItem;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: DxConfig.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class DxConfig {
    private boolean downloadFirst;
    private boolean enableTextStrategy;
    private boolean isDowngradeOnce;
    private boolean shareEngine;

    @NotNull
    private final DXTemplateItem templateItem;

    @NotNull
    public final DXTemplateItem getTemplateItem() {
        return this.templateItem;
    }

    public final boolean getDownloadFirst() {
        return this.downloadFirst;
    }

    public final void setDownloadFirst(boolean z) {
        this.downloadFirst = z;
    }

    public final boolean getShareEngine() {
        return this.shareEngine;
    }

    public final void setShareEngine(boolean z) {
        this.shareEngine = z;
    }

    public final boolean isDowngradeOnce() {
        return this.isDowngradeOnce;
    }

    public final void setDowngradeOnce(boolean z) {
        this.isDowngradeOnce = z;
    }

    public final boolean getEnableTextStrategy() {
        return this.enableTextStrategy;
    }

    public final void setEnableTextStrategy(boolean z) {
        this.enableTextStrategy = z;
    }

    public DxConfig(@NotNull String pName, long j, @NotNull String pUrl) {
        Intrinsics.checkNotNullParameter(pName, "pName");
        Intrinsics.checkNotNullParameter(pUrl, "pUrl");
        this.shareEngine = true;
        DXTemplateItem dXTemplateItem = new DXTemplateItem();
        dXTemplateItem.name = pName;
        dXTemplateItem.version = j;
        dXTemplateItem.templateUrl = pUrl;
        Unit unit = Unit.INSTANCE;
        this.templateItem = dXTemplateItem;
    }

    public DxConfig(@Nullable JSONObject jSONObject) {
        this.shareEngine = true;
        DXTemplateItem dXTemplateItem = new DXTemplateItem();
        JSONObject jSONObject2 = JsonUtil.getJSONObject(jSONObject, "template", null);
        if (jSONObject2 != null) {
            dXTemplateItem.name = jSONObject2.getString("name");
            Long l = jSONObject2.getLong("version");
            Intrinsics.checkNotNullExpressionValue(l, "it.getLong(\"version\")");
            dXTemplateItem.version = l.longValue();
            dXTemplateItem.templateUrl = jSONObject2.getString("url");
        }
        Unit unit = Unit.INSTANCE;
        this.templateItem = dXTemplateItem;
        this.shareEngine = JsonUtil.getBoolean(jSONObject, "sharedEngine", true);
        JSONObject jSONObject3 = JsonUtil.getJSONObject(jSONObject, "engineConfig", null);
        if (jSONObject3 != null) {
            this.isDowngradeOnce = Intrinsics.areEqual("useCache", JsonUtil.getString(jSONObject3, "downgradeType", null));
            this.enableTextStrategy = JsonUtil.getBoolean(jSONObject3, "enableStrategy", false);
        }
        this.downloadFirst = Intrinsics.areEqual("downloadFirst", JsonUtil.getString(jSONObject, "refreshType", null));
    }
}
