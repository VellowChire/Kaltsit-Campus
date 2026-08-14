package com.taobao.themis.kernel.page.lifecycle;

import com.taobao.themis.kernel.page.ITMSPage;
import com.taobao.themis.kernel.utils.TMSSessionContext;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: SessionLifeCycleListener.kt */
/* JADX INFO: loaded from: classes7.dex */
public final class SessionLifeCycleListener implements ITMSPage.LifeCycleListener {
    @Override // com.taobao.themis.kernel.page.ITMSPage.LifeCycleListener
    public void onPause(@NotNull ITMSPage iTMSPage) {
        ITMSPage.LifeCycleListener.DefaultImpls.onPause(this, iTMSPage);
    }

    @Override // com.taobao.themis.kernel.page.ITMSPage.LifeCycleListener
    public void onResume(@NotNull ITMSPage iTMSPage) {
        ITMSPage.LifeCycleListener.DefaultImpls.onResume(this, iTMSPage);
    }

    @Override // com.taobao.themis.kernel.page.ITMSPage.LifeCycleListener
    public void onStart(@NotNull ITMSPage iTMSPage) {
        ITMSPage.LifeCycleListener.DefaultImpls.onStart(this, iTMSPage);
    }

    @Override // com.taobao.themis.kernel.page.ITMSPage.LifeCycleListener
    public void onViewAppear(@NotNull ITMSPage iTMSPage) {
        ITMSPage.LifeCycleListener.DefaultImpls.onViewAppear(this, iTMSPage);
    }

    @Override // com.taobao.themis.kernel.page.ITMSPage.LifeCycleListener
    public void onViewDisappear(@NotNull ITMSPage iTMSPage) {
        ITMSPage.LifeCycleListener.DefaultImpls.onViewDisappear(this, iTMSPage);
    }

    @Override // com.taobao.themis.kernel.page.ITMSPage.LifeCycleListener
    public void onStop(@NotNull ITMSPage page) {
        Intrinsics.checkNotNullParameter(page, "page");
        ITMSPage.LifeCycleListener.DefaultImpls.onStop(this, page);
        TMSSessionContext.clearSessionId();
    }
}
