package com.taobao.themis.kernel.extension.page;

import com.taobao.themis.kernel.extension.page.IParentPageExtension;
import com.taobao.themis.kernel.page.ITMSPage;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: IParentPageExtension.kt */
/* JADX INFO: loaded from: classes7.dex */
public final class ParentPageExtension implements IParentPageExtension {

    @NotNull
    public final ITMSPage page;

    @NotNull
    public final ITMSPage parentPage;

    public ParentPageExtension(@NotNull ITMSPage page, @NotNull ITMSPage parentPage) {
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(parentPage, "parentPage");
        this.page = page;
        this.parentPage = parentPage;
    }

    @Override // com.taobao.themis.kernel.extension.page.IPageExtension
    public void onBindContext() {
        IParentPageExtension.DefaultImpls.onBindContext(this);
    }

    @Override // com.taobao.themis.kernel.extension.page.IPageExtension
    public void onRegister(@NotNull ITMSPage iTMSPage) {
        IParentPageExtension.DefaultImpls.onRegister(this, iTMSPage);
    }

    @Override // com.taobao.themis.kernel.extension.page.IPageExtension
    public void onUnRegister() {
        IParentPageExtension.DefaultImpls.onUnRegister(this);
    }

    @Override // com.taobao.themis.kernel.extension.page.IParentPageExtension
    @NotNull
    public ITMSPage getParentPage() {
        return this.parentPage;
    }
}
