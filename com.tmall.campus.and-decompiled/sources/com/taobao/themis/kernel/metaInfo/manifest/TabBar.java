package com.taobao.themis.kernel.metaInfo.manifest;

import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AppManifest.kt */
/* JADX INFO: loaded from: classes7.dex */
public final class TabBar implements Serializable {
    private boolean invisible;

    @Nullable
    private List<TabBarItem> items;

    @Nullable
    private String mode;

    @Nullable
    public final List<TabBarItem> getItems() {
        return this.items;
    }

    public final void setItems(@Nullable List<TabBarItem> list) {
        this.items = list;
    }

    public final boolean getInvisible() {
        return this.invisible;
    }

    public final void setInvisible(boolean z) {
        this.invisible = z;
    }

    @Nullable
    public final String getMode() {
        return this.mode;
    }

    public final void setMode(@Nullable String str) {
        this.mode = str;
    }

    public final boolean isBulge() {
        List<TabBarItem> list = this.items;
        return (list == null ? 0 : list.size()) % 2 == 1 && Intrinsics.areEqual(this.mode, "bulge");
    }

    public final boolean isAct() {
        return Intrinsics.areEqual(this.mode, "act");
    }
}
