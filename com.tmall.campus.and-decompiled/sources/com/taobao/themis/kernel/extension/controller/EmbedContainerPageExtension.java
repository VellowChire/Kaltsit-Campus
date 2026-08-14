package com.taobao.themis.kernel.extension.controller;

import com.taobao.themis.kernel.TMSBackPressedType;
import com.taobao.themis.kernel.extension.page.ICloseAppPageExtension;
import com.taobao.themis.kernel.extension.page.IPageClosePageExtension;
import com.taobao.themis.kernel.extension.page.UniAPIPageCloseInterceptor;
import com.taobao.themis.kernel.page.ITMSPage;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: IContainerExtension.kt */
/* JADX INFO: loaded from: classes7.dex */
public final class EmbedContainerPageExtension implements IControllerExtension, IPageClosePageExtension, ICloseAppPageExtension {

    @Nullable
    public UniAPIPageCloseInterceptor mInterceptor;
    public boolean needInterceptPageClose;

    @NotNull
    public final ITMSPage page;

    @Override // com.taobao.themis.kernel.extension.page.ICloseAppPageExtension
    public void closeApp() {
    }

    @Override // com.taobao.themis.kernel.extension.page.IPageClosePageExtension
    public boolean onBackPressed(@NotNull TMSBackPressedType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return false;
    }

    public EmbedContainerPageExtension(@NotNull ITMSPage page) {
        Intrinsics.checkNotNullParameter(page, "page");
        this.page = page;
    }

    @Override // com.taobao.themis.kernel.extension.page.IPageExtension
    public void onBindContext() {
        IPageClosePageExtension.DefaultImpls.onBindContext(this);
    }

    @Override // com.taobao.themis.kernel.extension.page.IPageExtension
    public void onRegister(@NotNull ITMSPage iTMSPage) {
        IPageClosePageExtension.DefaultImpls.onRegister(this, iTMSPage);
    }

    @Override // com.taobao.themis.kernel.extension.page.IPageExtension
    public void onUnRegister() {
        IPageClosePageExtension.DefaultImpls.onUnRegister(this);
    }

    @Override // com.taobao.themis.kernel.extension.page.IPageClosePageExtension
    public void addPageCloseInterceptor(@NotNull IPageClosePageExtension.PageCloseInterceptor interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        if (interceptor instanceof UniAPIPageCloseInterceptor) {
            this.mInterceptor = (UniAPIPageCloseInterceptor) interceptor;
            this.needInterceptPageClose = true;
        }
    }

    @Override // com.taobao.themis.kernel.extension.page.IPageClosePageExtension
    public void removePageCloseInterceptor(@NotNull IPageClosePageExtension.PageCloseInterceptor interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        if (Intrinsics.areEqual(interceptor, this.mInterceptor)) {
            this.mInterceptor = null;
            this.needInterceptPageClose = false;
        }
    }
}
