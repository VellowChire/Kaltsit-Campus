package com.taobao.themis.kernel.extension.instance;

import com.taobao.themis.kernel.TMSInstance;
import com.taobao.themis.kernel.extension.instance.IDowngradeToWebExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: IDowngradeToWebExtension.kt */
/* JADX INFO: loaded from: classes7.dex */
public abstract class TMSBaseDowngradeToWebExtension implements IDowngradeToWebExtension {
    @Override // com.taobao.themis.kernel.extension.instance.IExtension
    public void onRegister(@NotNull TMSInstance tMSInstance) {
        IDowngradeToWebExtension.DefaultImpls.onRegister(this, tMSInstance);
    }

    @Override // com.taobao.themis.kernel.extension.instance.IExtension
    public void onUnRegister() {
        IDowngradeToWebExtension.DefaultImpls.onUnRegister(this);
    }
}
