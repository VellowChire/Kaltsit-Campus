package com.taobao.themis.kernel.extension.page;

import com.taobao.themis.kernel.TMSBackPressedType;
import com.taobao.themis.kernel.extension.page.IPageExtension;
import com.taobao.themis.kernel.page.ITMSPage;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: IPageClosePageExtension.kt */
/* JADX INFO: loaded from: classes7.dex */
public interface IPageClosePageExtension extends IPageExtension {

    /* JADX INFO: compiled from: IPageClosePageExtension.kt */
    public interface PageCloseInterceptor {
        int getPriority();

        boolean onClose(@NotNull ITMSPage iTMSPage, @NotNull TMSBackPressedType tMSBackPressedType);
    }

    void addPageCloseInterceptor(@NotNull PageCloseInterceptor pageCloseInterceptor);

    boolean onBackPressed(@NotNull TMSBackPressedType tMSBackPressedType);

    void removePageCloseInterceptor(@NotNull PageCloseInterceptor pageCloseInterceptor);

    /* JADX INFO: compiled from: IPageClosePageExtension.kt */
    public static final class DefaultImpls {
        public static void onBindContext(@NotNull IPageClosePageExtension iPageClosePageExtension) {
            Intrinsics.checkNotNullParameter(iPageClosePageExtension, "this");
            IPageExtension.DefaultImpls.onBindContext(iPageClosePageExtension);
        }

        public static void onRegister(@NotNull IPageClosePageExtension iPageClosePageExtension, @NotNull ITMSPage page) {
            Intrinsics.checkNotNullParameter(iPageClosePageExtension, "this");
            Intrinsics.checkNotNullParameter(page, "page");
            IPageExtension.DefaultImpls.onRegister(iPageClosePageExtension, page);
        }

        public static void onUnRegister(@NotNull IPageClosePageExtension iPageClosePageExtension) {
            Intrinsics.checkNotNullParameter(iPageClosePageExtension, "this");
            IPageExtension.DefaultImpls.onUnRegister(iPageClosePageExtension);
        }
    }
}
