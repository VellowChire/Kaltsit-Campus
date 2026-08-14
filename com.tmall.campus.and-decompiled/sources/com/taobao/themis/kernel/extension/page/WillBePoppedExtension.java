package com.taobao.themis.kernel.extension.page;

import com.taobao.themis.kernel.extension.page.IWillBePoppedExtension;
import com.taobao.themis.kernel.page.ITMSPage;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: IWillBePoppedExtension.kt */
/* JADX INFO: loaded from: classes7.dex */
public final class WillBePoppedExtension implements IWillBePoppedExtension {
    public boolean mWillBePopped;

    @NotNull
    public final ITMSPage page;

    @Override // com.taobao.themis.kernel.extension.page.IPageExtension
    public void onRegister(@NotNull ITMSPage page) {
        Intrinsics.checkNotNullParameter(page, "page");
    }

    @Override // com.taobao.themis.kernel.extension.page.IPageExtension
    public void onUnRegister() {
    }

    public WillBePoppedExtension(@NotNull ITMSPage page) {
        Intrinsics.checkNotNullParameter(page, "page");
        this.page = page;
    }

    @Override // com.taobao.themis.kernel.extension.page.IPageExtension
    public void onBindContext() {
        IWillBePoppedExtension.DefaultImpls.onBindContext(this);
    }

    @Override // com.taobao.themis.kernel.extension.page.IWillBePoppedExtension
    public boolean willBePopped() {
        return this.mWillBePopped;
    }

    @Override // com.taobao.themis.kernel.extension.page.IWillBePoppedExtension
    public void setWillBePopped() {
        this.mWillBePopped = true;
    }
}
