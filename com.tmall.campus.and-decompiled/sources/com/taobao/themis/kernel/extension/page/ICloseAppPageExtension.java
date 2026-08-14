package com.taobao.themis.kernel.extension.page;

import com.taobao.themis.kernel.extension.page.IPageExtension;
import com.taobao.themis.kernel.page.ITMSPage;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: ICloseAppPageExtension.kt */
/* JADX INFO: loaded from: classes7.dex */
public interface ICloseAppPageExtension extends IPageExtension {
    void closeApp();

    /* JADX INFO: compiled from: ICloseAppPageExtension.kt */
    public static final class DefaultImpls {
        public static void onBindContext(@NotNull ICloseAppPageExtension iCloseAppPageExtension) {
            Intrinsics.checkNotNullParameter(iCloseAppPageExtension, "this");
            IPageExtension.DefaultImpls.onBindContext(iCloseAppPageExtension);
        }

        public static void onRegister(@NotNull ICloseAppPageExtension iCloseAppPageExtension, @NotNull ITMSPage page) {
            Intrinsics.checkNotNullParameter(iCloseAppPageExtension, "this");
            Intrinsics.checkNotNullParameter(page, "page");
            IPageExtension.DefaultImpls.onRegister(iCloseAppPageExtension, page);
        }

        public static void onUnRegister(@NotNull ICloseAppPageExtension iCloseAppPageExtension) {
            Intrinsics.checkNotNullParameter(iCloseAppPageExtension, "this");
            IPageExtension.DefaultImpls.onUnRegister(iCloseAppPageExtension);
        }
    }
}
