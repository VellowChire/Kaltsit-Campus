package com.taobao.themis.kernel.extension.page.tab;

import com.taobao.themis.kernel.extension.page.IPageExtension;
import com.taobao.themis.kernel.page.ITMSPage;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: ITabItemPageExtension.kt */
/* JADX INFO: loaded from: classes7.dex */
public interface ITabItemPageExtension extends IPageExtension {
    int getTabItemIndex();

    @NotNull
    ITMSPage getTabPage();

    /* JADX INFO: compiled from: ITabItemPageExtension.kt */
    public static final class DefaultImpls {
        public static void onBindContext(@NotNull ITabItemPageExtension iTabItemPageExtension) {
            Intrinsics.checkNotNullParameter(iTabItemPageExtension, "this");
            IPageExtension.DefaultImpls.onBindContext(iTabItemPageExtension);
        }
    }
}
