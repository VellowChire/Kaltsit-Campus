package com.taobao.themis.kernel.extension.page;

import com.taobao.themis.kernel.extension.page.IPageExtension;
import com.taobao.themis.kernel.page.ITMSPage;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: ITMSErrorMessagePageExtension.kt */
/* JADX INFO: loaded from: classes7.dex */
public interface ITMSErrorMessagePageExtension extends IPageExtension {
    boolean isHitSnapshot();

    void setHitSnapshot(boolean z);

    /* JADX INFO: compiled from: ITMSErrorMessagePageExtension.kt */
    public static final class DefaultImpls {
        public static void onBindContext(@NotNull ITMSErrorMessagePageExtension iTMSErrorMessagePageExtension) {
            Intrinsics.checkNotNullParameter(iTMSErrorMessagePageExtension, "this");
            IPageExtension.DefaultImpls.onBindContext(iTMSErrorMessagePageExtension);
        }

        public static void onRegister(@NotNull ITMSErrorMessagePageExtension iTMSErrorMessagePageExtension, @NotNull ITMSPage page) {
            Intrinsics.checkNotNullParameter(iTMSErrorMessagePageExtension, "this");
            Intrinsics.checkNotNullParameter(page, "page");
            IPageExtension.DefaultImpls.onRegister(iTMSErrorMessagePageExtension, page);
        }

        public static void onUnRegister(@NotNull ITMSErrorMessagePageExtension iTMSErrorMessagePageExtension) {
            Intrinsics.checkNotNullParameter(iTMSErrorMessagePageExtension, "this");
            IPageExtension.DefaultImpls.onUnRegister(iTMSErrorMessagePageExtension);
        }
    }
}
