package com.taobao.themis.kernel.extension.page;

import com.taobao.themis.kernel.page.ITMSPage;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: IPageExtension.kt */
/* JADX INFO: loaded from: classes7.dex */
public interface IPageExtension {

    /* JADX INFO: compiled from: IPageExtension.kt */
    public static final class DefaultImpls {
        public static void onBindContext(@NotNull IPageExtension iPageExtension) {
            Intrinsics.checkNotNullParameter(iPageExtension, "this");
        }

        public static void onRegister(@NotNull IPageExtension iPageExtension, @NotNull ITMSPage page) {
            Intrinsics.checkNotNullParameter(iPageExtension, "this");
            Intrinsics.checkNotNullParameter(page, "page");
        }

        public static void onUnRegister(@NotNull IPageExtension iPageExtension) {
            Intrinsics.checkNotNullParameter(iPageExtension, "this");
        }
    }

    void onBindContext();

    void onRegister(@NotNull ITMSPage iTMSPage);

    void onUnRegister();
}
