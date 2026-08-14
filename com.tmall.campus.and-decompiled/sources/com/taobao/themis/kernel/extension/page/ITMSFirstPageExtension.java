package com.taobao.themis.kernel.extension.page;

import com.taobao.themis.kernel.extension.page.IPageExtension;
import com.taobao.themis.kernel.page.ITMSPage;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: ITMSFirstPageExtension.kt */
/* JADX INFO: loaded from: classes7.dex */
public interface ITMSFirstPageExtension extends IPageExtension {
    boolean isFirstPage();

    void setFirstPage(boolean z);

    /* JADX INFO: compiled from: ITMSFirstPageExtension.kt */
    public static final class DefaultImpls {
        public static void onBindContext(@NotNull ITMSFirstPageExtension iTMSFirstPageExtension) {
            Intrinsics.checkNotNullParameter(iTMSFirstPageExtension, "this");
            IPageExtension.DefaultImpls.onBindContext(iTMSFirstPageExtension);
        }

        public static void onRegister(@NotNull ITMSFirstPageExtension iTMSFirstPageExtension, @NotNull ITMSPage page) {
            Intrinsics.checkNotNullParameter(iTMSFirstPageExtension, "this");
            Intrinsics.checkNotNullParameter(page, "page");
            IPageExtension.DefaultImpls.onRegister(iTMSFirstPageExtension, page);
        }

        public static void onUnRegister(@NotNull ITMSFirstPageExtension iTMSFirstPageExtension) {
            Intrinsics.checkNotNullParameter(iTMSFirstPageExtension, "this");
            IPageExtension.DefaultImpls.onUnRegister(iTMSFirstPageExtension);
        }
    }
}
