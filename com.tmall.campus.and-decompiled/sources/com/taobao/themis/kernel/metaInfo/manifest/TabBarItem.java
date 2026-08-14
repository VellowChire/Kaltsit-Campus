package com.taobao.themis.kernel.metaInfo.manifest;

import java.io.Serializable;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AppManifest.kt */
/* JADX INFO: loaded from: classes7.dex */
public final class TabBarItem implements Serializable {

    @Nullable
    private transient String badgeText;

    @Nullable
    private String iconNormal;

    @Nullable
    private String iconSelected;

    @Nullable
    private String label;

    @Nullable
    private String pageId;

    @Nullable
    private QueryPass queryPass;

    @Nullable
    public final String getPageId() {
        return this.pageId;
    }

    public final void setPageId(@Nullable String str) {
        this.pageId = str;
    }

    @Nullable
    public final String getIconNormal() {
        return this.iconNormal;
    }

    public final void setIconNormal(@Nullable String str) {
        this.iconNormal = str;
    }

    @Nullable
    public final String getIconSelected() {
        return this.iconSelected;
    }

    public final void setIconSelected(@Nullable String str) {
        this.iconSelected = str;
    }

    @Nullable
    public final QueryPass getQueryPass() {
        return this.queryPass;
    }

    public final void setQueryPass(@Nullable QueryPass queryPass) {
        this.queryPass = queryPass;
    }

    @Nullable
    public final String getBadgeText() {
        return this.badgeText;
    }

    public final void setBadgeText(@Nullable String str) {
        this.badgeText = str;
    }

    @Nullable
    public final String getLabel() {
        return this.label;
    }

    public final void setLabel(@Nullable String str) {
        this.label = str;
    }
}
