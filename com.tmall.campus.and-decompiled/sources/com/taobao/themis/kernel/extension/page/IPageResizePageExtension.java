package com.taobao.themis.kernel.extension.page;

import com.taobao.themis.kernel.extension.page.IPageExtension;
import com.taobao.themis.kernel.page.ITMSPage;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: IPageResizePageExtension.kt */
/* JADX INFO: loaded from: classes7.dex */
public interface IPageResizePageExtension extends IPageExtension {

    /* JADX INFO: compiled from: IPageResizePageExtension.kt */
    public interface OnPageResizeListener {
        void onPageResize(int i, int i2);
    }

    void addOnPageResizeListener(@NotNull OnPageResizeListener onPageResizeListener);

    void removeOnPageResizeListener(@NotNull OnPageResizeListener onPageResizeListener);

    /* JADX INFO: compiled from: IPageResizePageExtension.kt */
    public static final class DefaultImpls {
        public static void onBindContext(@NotNull IPageResizePageExtension iPageResizePageExtension) {
            Intrinsics.checkNotNullParameter(iPageResizePageExtension, "this");
            IPageExtension.DefaultImpls.onBindContext(iPageResizePageExtension);
        }

        public static void onRegister(@NotNull IPageResizePageExtension iPageResizePageExtension, @NotNull ITMSPage page) {
            Intrinsics.checkNotNullParameter(iPageResizePageExtension, "this");
            Intrinsics.checkNotNullParameter(page, "page");
            IPageExtension.DefaultImpls.onRegister(iPageResizePageExtension, page);
        }

        public static void onUnRegister(@NotNull IPageResizePageExtension iPageResizePageExtension) {
            Intrinsics.checkNotNullParameter(iPageResizePageExtension, "this");
            IPageExtension.DefaultImpls.onUnRegister(iPageResizePageExtension);
        }
    }
}
