package com.taobao.themis.kernel.extension.page;

import com.taobao.themis.kernel.container.Window;
import com.taobao.themis.kernel.extension.page.IPageExtension;
import com.taobao.themis.kernel.page.ITMSPage;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: IOrientationPageExtension.kt */
/* JADX INFO: loaded from: classes7.dex */
public interface IOrientationPageExtension extends IPageExtension {
    void setOrientation(@Nullable Window.Orientation orientation);

    /* JADX INFO: compiled from: IOrientationPageExtension.kt */
    public static final class DefaultImpls {
        public static void onBindContext(@NotNull IOrientationPageExtension iOrientationPageExtension) {
            Intrinsics.checkNotNullParameter(iOrientationPageExtension, "this");
            IPageExtension.DefaultImpls.onBindContext(iOrientationPageExtension);
        }

        public static void onRegister(@NotNull IOrientationPageExtension iOrientationPageExtension, @NotNull ITMSPage page) {
            Intrinsics.checkNotNullParameter(iOrientationPageExtension, "this");
            Intrinsics.checkNotNullParameter(page, "page");
            IPageExtension.DefaultImpls.onRegister(iOrientationPageExtension, page);
        }

        public static void onUnRegister(@NotNull IOrientationPageExtension iOrientationPageExtension) {
            Intrinsics.checkNotNullParameter(iOrientationPageExtension, "this");
            IPageExtension.DefaultImpls.onUnRegister(iOrientationPageExtension);
        }
    }
}
