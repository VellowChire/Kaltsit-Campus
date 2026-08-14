package com.taobao.themis.kernel.extension.page;

import com.taobao.themis.kernel.extension.page.IPageExtension;
import com.taobao.themis.kernel.page.ITMSPage;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: IParentPageExtension.kt */
/* JADX INFO: loaded from: classes7.dex */
public interface IParentPageExtension extends IPageExtension {
    @NotNull
    ITMSPage getParentPage();

    /* JADX INFO: compiled from: IParentPageExtension.kt */
    public static final class DefaultImpls {
        public static void onBindContext(@NotNull IParentPageExtension iParentPageExtension) {
            Intrinsics.checkNotNullParameter(iParentPageExtension, "this");
            IPageExtension.DefaultImpls.onBindContext(iParentPageExtension);
        }

        public static void onRegister(@NotNull IParentPageExtension iParentPageExtension, @NotNull ITMSPage page) {
            Intrinsics.checkNotNullParameter(iParentPageExtension, "this");
            Intrinsics.checkNotNullParameter(page, "page");
            IPageExtension.DefaultImpls.onRegister(iParentPageExtension, page);
        }

        public static void onUnRegister(@NotNull IParentPageExtension iParentPageExtension) {
            Intrinsics.checkNotNullParameter(iParentPageExtension, "this");
            IPageExtension.DefaultImpls.onUnRegister(iParentPageExtension);
        }
    }
}
