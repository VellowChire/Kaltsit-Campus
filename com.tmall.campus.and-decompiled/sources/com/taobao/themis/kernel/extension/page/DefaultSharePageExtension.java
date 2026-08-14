package com.taobao.themis.kernel.extension.page;

import com.taobao.themis.kernel.adapter.IGlobalMenuAdapter;
import com.taobao.themis.kernel.adapter.IShareAdapter$ShareConfig;
import com.taobao.themis.kernel.container.p1474ui.titlebar.TMSMenuItemTypeConstant;
import com.taobao.themis.kernel.extension.page.ISharePageExtension;
import com.taobao.themis.kernel.manager.TMSAdapterManager;
import com.taobao.themis.kernel.page.ITMSPage;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ISharePageExtension.kt */
/* JADX INFO: loaded from: classes7.dex */
public class DefaultSharePageExtension implements ISharePageExtension {

    @NotNull
    public final AtomicBoolean mHasAddShareItem;

    @Nullable
    public IShareAdapter$ShareConfig mShareConfig;

    @NotNull
    public final ITMSPage page;

    public DefaultSharePageExtension(@NotNull ITMSPage page) {
        Intrinsics.checkNotNullParameter(page, "page");
        this.page = page;
        this.mHasAddShareItem = new AtomicBoolean(false);
    }

    @Override // com.taobao.themis.kernel.extension.page.IPageExtension
    public void onBindContext() {
        ISharePageExtension.DefaultImpls.onBindContext(this);
    }

    @Override // com.taobao.themis.kernel.extension.page.IPageExtension
    public void onRegister(@NotNull ITMSPage iTMSPage) {
        ISharePageExtension.DefaultImpls.onRegister(this, iTMSPage);
    }

    @Override // com.taobao.themis.kernel.extension.page.IPageExtension
    public void onUnRegister() {
        ISharePageExtension.DefaultImpls.onUnRegister(this);
    }

    @Override // com.taobao.themis.kernel.extension.page.ISharePageExtension
    public void setShareConfig(@NotNull IShareAdapter$ShareConfig params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.mShareConfig = params;
        if (this.mHasAddShareItem.get()) {
            return;
        }
        this.mHasAddShareItem.set(true);
        IGlobalMenuAdapter iGlobalMenuAdapter = (IGlobalMenuAdapter) TMSAdapterManager.get(IGlobalMenuAdapter.class);
        if (iGlobalMenuAdapter == null) {
            return;
        }
        iGlobalMenuAdapter.m87167createMenuItemvVa9PYU(this.page, TMSMenuItemTypeConstant.INSTANCE.m87169getSHAREKDUzzLI());
    }
}
