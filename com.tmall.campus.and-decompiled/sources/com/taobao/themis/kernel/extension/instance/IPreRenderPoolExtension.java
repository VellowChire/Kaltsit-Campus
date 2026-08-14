package com.taobao.themis.kernel.extension.instance;

import com.taobao.themis.kernel.page.ITMSPage;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: IPreRenderPoolExtension.kt */
/* JADX INFO: loaded from: classes7.dex */
public interface IPreRenderPoolExtension extends IExtension {
    boolean canIPreRenderSubPage();

    @Nullable
    ITMSPage getAndRemovePreRenderSubPage(@NotNull String str);

    boolean startSubPagePreRender(@NotNull ITMSPage iTMSPage);

    void subPagePreRenderSuccess(@NotNull ITMSPage iTMSPage);
}
