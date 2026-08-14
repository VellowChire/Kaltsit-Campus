package com.taobao.themis.kernel.extension.page;

import com.taobao.themis.kernel.TMSContainerType;
import com.taobao.themis.kernel.TMSInstance;
import com.taobao.themis.kernel.solution.TMSSolutionType;
import com.taobao.themis.kernel.utils.TMSConfigUtils;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: TMSReloadExtension.kt */
/* JADX INFO: loaded from: classes7.dex */
public final class TMSReloadExtension implements TMSInstance.LifeCycleListener {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    public static final CopyOnWriteArraySet<Integer> errorCodeList = new CopyOnWriteArraySet<>();

    @NotNull
    public final TMSInstance instance;
    public int retryNumber;

    @Override // com.taobao.themis.kernel.TMSInstance.LifeCycleListener
    public void onPause() {
    }

    @Override // com.taobao.themis.kernel.TMSInstance.LifeCycleListener
    public void onStart() {
    }

    @Override // com.taobao.themis.kernel.TMSInstance.LifeCycleListener
    public void onStop() {
    }

    /* JADX INFO: compiled from: TMSReloadExtension.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @NotNull
        public final CopyOnWriteArraySet<Integer> getErrorCodeList() {
            return TMSReloadExtension.errorCodeList;
        }
    }

    public TMSReloadExtension(@NotNull TMSInstance instance) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        this.instance = instance;
    }

    @Override // com.taobao.themis.kernel.TMSInstance.LifeCycleListener
    public void onResume() {
        boolean z = this.instance.getContainerType() == TMSContainerType.EMBEDDED || this.instance.getSolutionType() == TMSSolutionType.WEB_SINGLE_PAGE || this.instance.getSolutionType() == TMSSolutionType.UNIAPP;
        CopyOnWriteArraySet<Integer> copyOnWriteArraySet = errorCodeList;
        if (copyOnWriteArraySet.isEmpty() || this.retryNumber >= TMSConfigUtils.getIntConfig("themis_common_config", "retryReloadNumber", 0) || !z) {
            return;
        }
        this.instance.reload();
        this.instance.hideErrorView();
        copyOnWriteArraySet.clear();
        this.retryNumber++;
    }
}
