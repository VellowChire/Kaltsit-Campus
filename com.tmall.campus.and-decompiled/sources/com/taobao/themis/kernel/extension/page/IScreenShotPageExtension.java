package com.taobao.themis.kernel.extension.page;

import android.graphics.Bitmap;
import com.taobao.themis.kernel.extension.page.IPageExtension;
import com.taobao.themis.kernel.page.ITMSPage;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: IScreenShotPageExtension.kt */
/* JADX INFO: loaded from: classes7.dex */
public interface IScreenShotPageExtension extends IPageExtension {

    /* JADX INFO: compiled from: IScreenShotPageExtension.kt */
    public interface ScreenShotListener {
        void onScreenShot(@Nullable Bitmap bitmap);
    }

    /* JADX INFO: compiled from: IScreenShotPageExtension.kt */
    public static final class DefaultImpls {
        public static void onBindContext(@NotNull IScreenShotPageExtension iScreenShotPageExtension) {
            Intrinsics.checkNotNullParameter(iScreenShotPageExtension, "this");
            IPageExtension.DefaultImpls.onBindContext(iScreenShotPageExtension);
        }

        public static void onRegister(@NotNull IScreenShotPageExtension iScreenShotPageExtension, @NotNull ITMSPage page) {
            Intrinsics.checkNotNullParameter(iScreenShotPageExtension, "this");
            Intrinsics.checkNotNullParameter(page, "page");
            IPageExtension.DefaultImpls.onRegister(iScreenShotPageExtension, page);
        }

        public static void onUnRegister(@NotNull IScreenShotPageExtension iScreenShotPageExtension) {
            Intrinsics.checkNotNullParameter(iScreenShotPageExtension, "this");
            IPageExtension.DefaultImpls.onUnRegister(iScreenShotPageExtension);
        }
    }
}
