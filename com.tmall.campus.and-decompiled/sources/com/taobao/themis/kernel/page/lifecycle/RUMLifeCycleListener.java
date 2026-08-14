package com.taobao.themis.kernel.page.lifecycle;

import com.taobao.themis.kernel.extension.page.rum.IRUMPageExtension;
import com.taobao.themis.kernel.page.ITMSPage;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: RUMLifeCycleListener.kt */
/* JADX INFO: loaded from: classes7.dex */
public final class RUMLifeCycleListener implements ITMSPage.LifeCycleListener {
    @Override // com.taobao.themis.kernel.page.ITMSPage.LifeCycleListener
    public void onResume(@NotNull ITMSPage iTMSPage) {
        ITMSPage.LifeCycleListener.DefaultImpls.onResume(this, iTMSPage);
    }

    @Override // com.taobao.themis.kernel.page.ITMSPage.LifeCycleListener
    public void onPause(@NotNull ITMSPage page) {
        Intrinsics.checkNotNullParameter(page, "page");
        ITMSPage.LifeCycleListener.DefaultImpls.onPause(this, page);
        IRUMPageExtension iRUMPageExtension = (IRUMPageExtension) page.getExtension(IRUMPageExtension.class);
        if (iRUMPageExtension != null) {
            iRUMPageExtension.allowFinishSpanInPause(true);
        }
        IRUMPageExtension iRUMPageExtension2 = (IRUMPageExtension) page.getExtension(IRUMPageExtension.class);
        if (iRUMPageExtension2 == null) {
            return;
        }
        iRUMPageExtension2.commitPageRUM();
    }

    @Override // com.taobao.themis.kernel.page.ITMSPage.LifeCycleListener
    public void onViewAppear(@NotNull ITMSPage page) {
        Intrinsics.checkNotNullParameter(page, "page");
        ITMSPage.LifeCycleListener.DefaultImpls.onViewAppear(this, page);
        IRUMPageExtension iRUMPageExtension = (IRUMPageExtension) page.getExtension(IRUMPageExtension.class);
        if (iRUMPageExtension == null) {
            return;
        }
        iRUMPageExtension.onViewAppear();
    }

    @Override // com.taobao.themis.kernel.page.ITMSPage.LifeCycleListener
    public void onStart(@NotNull ITMSPage page) {
        Intrinsics.checkNotNullParameter(page, "page");
        ITMSPage.LifeCycleListener.DefaultImpls.onStart(this, page);
        IRUMPageExtension iRUMPageExtension = (IRUMPageExtension) page.getExtension(IRUMPageExtension.class);
        if (iRUMPageExtension != null) {
            iRUMPageExtension.onViewAppear();
        }
        IRUMPageExtension iRUMPageExtension2 = (IRUMPageExtension) page.getExtension(IRUMPageExtension.class);
        if (iRUMPageExtension2 == null) {
            return;
        }
        iRUMPageExtension2.getPageSpan();
    }

    @Override // com.taobao.themis.kernel.page.ITMSPage.LifeCycleListener
    public void onViewDisappear(@NotNull ITMSPage page) {
        Intrinsics.checkNotNullParameter(page, "page");
        ITMSPage.LifeCycleListener.DefaultImpls.onViewDisappear(this, page);
        IRUMPageExtension iRUMPageExtension = (IRUMPageExtension) page.getExtension(IRUMPageExtension.class);
        if (iRUMPageExtension != null) {
            iRUMPageExtension.allowFinishSpanInPause(true);
        }
        IRUMPageExtension iRUMPageExtension2 = (IRUMPageExtension) page.getExtension(IRUMPageExtension.class);
        if (iRUMPageExtension2 == null) {
            return;
        }
        iRUMPageExtension2.commitPageRUM();
    }

    @Override // com.taobao.themis.kernel.page.ITMSPage.LifeCycleListener
    public void onStop(@NotNull ITMSPage page) {
        Intrinsics.checkNotNullParameter(page, "page");
        ITMSPage.LifeCycleListener.DefaultImpls.onStop(this, page);
        IRUMPageExtension iRUMPageExtension = (IRUMPageExtension) page.getExtension(IRUMPageExtension.class);
        if (iRUMPageExtension == null) {
            return;
        }
        iRUMPageExtension.commitPopFinish();
    }
}
