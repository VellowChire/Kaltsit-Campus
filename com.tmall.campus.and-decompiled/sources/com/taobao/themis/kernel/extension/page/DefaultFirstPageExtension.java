package com.taobao.themis.kernel.extension.page;

import com.taobao.themis.kernel.extension.page.ITMSFirstPageExtension;
import com.taobao.themis.kernel.page.ITMSPage;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: ITMSFirstPageExtension.kt */
/* JADX INFO: loaded from: classes7.dex */
public final class DefaultFirstPageExtension implements ITMSFirstPageExtension {
    public boolean mIsFirstPage;

    @NotNull
    public final ITMSPage page;

    public DefaultFirstPageExtension(@NotNull ITMSPage page) {
        Intrinsics.checkNotNullParameter(page, "page");
        this.page = page;
        this.mIsFirstPage = true;
    }

    @Override // com.taobao.themis.kernel.extension.page.IPageExtension
    public void onBindContext() {
        ITMSFirstPageExtension.DefaultImpls.onBindContext(this);
    }

    @Override // com.taobao.themis.kernel.extension.page.IPageExtension
    public void onRegister(@NotNull ITMSPage iTMSPage) {
        ITMSFirstPageExtension.DefaultImpls.onRegister(this, iTMSPage);
    }

    @Override // com.taobao.themis.kernel.extension.page.IPageExtension
    public void onUnRegister() {
        ITMSFirstPageExtension.DefaultImpls.onUnRegister(this);
    }

    @Override // com.taobao.themis.kernel.extension.page.ITMSFirstPageExtension
    public boolean isFirstPage() {
        return this.mIsFirstPage;
    }

    @Override // com.taobao.themis.kernel.extension.page.ITMSFirstPageExtension
    public void setFirstPage(boolean z) {
        this.mIsFirstPage = z;
    }
}
