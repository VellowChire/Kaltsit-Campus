package com.taobao.themis.kernel.container;

import com.alibaba.fastjson.JSONObject;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.themis.kernel.metaInfo.manifest.AppManifest;
import com.taobao.themis.kernel.metaInfo.manifest.TabBar;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ContainerModel.kt */
/* JADX INFO: loaded from: classes7.dex */
public final class ContainerModel {

    @NotNull
    public final transient List<PageModel> externalRegisteredPages;

    @NotNull
    public final JSONObject extra;

    @Nullable
    public final List<PageModel> pages;

    @Nullable
    public final AppManifest.Performance performance;

    @Nullable
    public final TabBar tabBar;

    @Nullable
    public final Window window;

    public ContainerModel() {
        this(null, null, null, null, 15, null);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ContainerModel)) {
            return false;
        }
        ContainerModel containerModel = (ContainerModel) obj;
        return Intrinsics.areEqual(this.pages, containerModel.pages) && Intrinsics.areEqual(this.performance, containerModel.performance) && Intrinsics.areEqual(this.window, containerModel.window) && Intrinsics.areEqual(this.tabBar, containerModel.tabBar);
    }

    public int hashCode() {
        List<PageModel> list = this.pages;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        AppManifest.Performance performance = this.performance;
        int iHashCode2 = (iHashCode + (performance == null ? 0 : performance.hashCode())) * 31;
        Window window = this.window;
        int iHashCode3 = (iHashCode2 + (window == null ? 0 : window.hashCode())) * 31;
        TabBar tabBar = this.tabBar;
        return iHashCode3 + (tabBar != null ? tabBar.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ContainerModel(pages=" + this.pages + ", performance=" + this.performance + ", window=" + this.window + ", tabBar=" + this.tabBar + DinamicTokenizer.TokenRPR;
    }

    public ContainerModel(@Nullable List<PageModel> list, @Nullable AppManifest.Performance performance, @Nullable Window window, @Nullable TabBar tabBar) {
        this.pages = list;
        this.performance = performance;
        this.window = window;
        this.tabBar = tabBar;
        this.externalRegisteredPages = new CopyOnWriteArrayList();
        this.extra = new JSONObject();
    }

    public /* synthetic */ ContainerModel(List list, AppManifest.Performance performance, Window window, TabBar tabBar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : list, (i & 2) != 0 ? null : performance, (i & 4) != 0 ? null : window, (i & 8) != 0 ? null : tabBar);
    }

    @Nullable
    public final List<PageModel> getPages() {
        return this.pages;
    }

    @Nullable
    public final AppManifest.Performance getPerformance() {
        return this.performance;
    }

    @Nullable
    public final Window getWindow() {
        return this.window;
    }

    @Nullable
    public final TabBar getTabBar() {
        return this.tabBar;
    }

    @NotNull
    public final List<PageModel> getExternalRegisteredPages() {
        return this.externalRegisteredPages;
    }
}
