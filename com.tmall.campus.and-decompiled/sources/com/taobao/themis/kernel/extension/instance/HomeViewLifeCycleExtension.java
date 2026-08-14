package com.taobao.themis.kernel.extension.instance;

import com.p1574uc.webview.export.media.MessageID;
import com.taobao.themis.kernel.TMSInstance;
import com.taobao.themis.kernel.extension.instance.IAppLifeCycleExtension;
import com.taobao.themis.kernel.page.ITMSPage;
import com.taobao.themis.kernel.utils.TMSConfigUtils;
import com.taobao.themis.kernel.utils.TMSInstanceExtKt;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: HomeViewLifeCycleExtension.kt */
/* JADX INFO: loaded from: classes7.dex */
public final class HomeViewLifeCycleExtension implements IAppLifeCycleExtension {

    @NotNull
    public final AtomicBoolean hasAttach;

    @NotNull
    public final TMSInstance instance;

    @NotNull
    public final List<String> mStickyList;

    public HomeViewLifeCycleExtension(@NotNull TMSInstance instance) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        this.instance = instance;
        this.mStickyList = new ArrayList();
        this.hasAttach = new AtomicBoolean(false);
    }

    @Override // com.taobao.themis.kernel.extension.instance.IExtension
    public void onUnRegister() {
        IAppLifeCycleExtension.DefaultImpls.onUnRegister(this);
    }

    @Override // com.taobao.themis.kernel.extension.instance.IExtension
    public void onRegister(@NotNull TMSInstance instance) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        IAppLifeCycleExtension.DefaultImpls.onRegister(this, instance);
        if (!TMSInstanceExtKt.enableLaunchNG(instance) || getHomeViewPage() == null) {
            return;
        }
        this.hasAttach.set(true);
    }

    @Override // com.taobao.themis.kernel.extension.instance.IAppLifeCycleExtension
    public void onStart() {
        if (!this.hasAttach.get()) {
            this.mStickyList.add("onStart");
            return;
        }
        ITMSPage homeViewPage = getHomeViewPage();
        if (homeViewPage == null) {
            return;
        }
        homeViewPage.onStart();
    }

    @Override // com.taobao.themis.kernel.extension.instance.IAppLifeCycleExtension
    public void onResume() {
        if (!this.hasAttach.get()) {
            this.mStickyList.add("onResume");
            return;
        }
        ITMSPage homeViewPage = getHomeViewPage();
        if (homeViewPage == null) {
            return;
        }
        homeViewPage.onResume();
    }

    @Override // com.taobao.themis.kernel.extension.instance.IAppLifeCycleExtension
    public void onPause() {
        if (!this.hasAttach.get()) {
            this.mStickyList.add(MessageID.onPause);
            return;
        }
        ITMSPage homeViewPage = getHomeViewPage();
        if (homeViewPage == null) {
            return;
        }
        homeViewPage.onPause();
    }

    @Override // com.taobao.themis.kernel.extension.instance.IAppLifeCycleExtension
    public void onStop() {
        if (!this.hasAttach.get()) {
            this.mStickyList.add(MessageID.onStop);
            return;
        }
        ITMSPage homeViewPage = getHomeViewPage();
        if (homeViewPage == null) {
            return;
        }
        homeViewPage.onStop();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void handleHomePageStickyLifeCycle(@NotNull ITMSPage page) {
        Intrinsics.checkNotNullParameter(page, "page");
        for (String str : this.mStickyList) {
            switch (str.hashCode()) {
                case -1340212393:
                    if (str.equals(MessageID.onPause)) {
                        page.onPause();
                    }
                    break;
                case -1336895037:
                    if (str.equals("onStart")) {
                        page.onStart();
                    }
                    break;
                case -1012956543:
                    if (str.equals(MessageID.onStop)) {
                        page.onStop();
                    }
                    break;
                case 1463983852:
                    if (str.equals("onResume")) {
                        page.onResume();
                    }
                    break;
            }
        }
        this.hasAttach.set(true);
    }

    public final ITMSPage getHomeViewPage() {
        if (TMSConfigUtils.enableFixLifeCycle()) {
            if (this.instance.getPageManager().getAlivePageCount() == 1) {
                return this.instance.getPageManager().getPageByIndex(0);
            }
            return null;
        }
        return this.instance.getPageManager().getTopPage();
    }
}
