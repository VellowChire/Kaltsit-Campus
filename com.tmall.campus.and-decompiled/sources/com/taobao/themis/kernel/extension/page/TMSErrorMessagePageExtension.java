package com.taobao.themis.kernel.extension.page;

import com.taobao.themis.kernel.extension.page.ITMSErrorMessagePageExtension;
import com.taobao.themis.kernel.page.ITMSPage;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: ITMSErrorMessagePageExtension.kt */
/* JADX INFO: loaded from: classes7.dex */
public final class TMSErrorMessagePageExtension implements ITMSErrorMessagePageExtension {
    public boolean isHitSnapShot;

    public TMSErrorMessagePageExtension(@NotNull ITMSPage mPage) {
        Intrinsics.checkNotNullParameter(mPage, "mPage");
    }

    @Override // com.taobao.themis.kernel.extension.page.IPageExtension
    public void onBindContext() {
        ITMSErrorMessagePageExtension.DefaultImpls.onBindContext(this);
    }

    @Override // com.taobao.themis.kernel.extension.page.IPageExtension
    public void onRegister(@NotNull ITMSPage iTMSPage) {
        ITMSErrorMessagePageExtension.DefaultImpls.onRegister(this, iTMSPage);
    }

    @Override // com.taobao.themis.kernel.extension.page.IPageExtension
    public void onUnRegister() {
        ITMSErrorMessagePageExtension.DefaultImpls.onUnRegister(this);
    }

    @Override // com.taobao.themis.kernel.extension.page.ITMSErrorMessagePageExtension
    public void setHitSnapshot(boolean z) {
        this.isHitSnapShot = z;
    }

    @Override // com.taobao.themis.kernel.extension.page.ITMSErrorMessagePageExtension
    public boolean isHitSnapshot() {
        return this.isHitSnapShot;
    }
}
