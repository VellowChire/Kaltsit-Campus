package com.taobao.themis.kernel.extension.page;

import com.taobao.themis.kernel.adapter.IShareAdapter$ShareConfig;
import com.taobao.themis.kernel.extension.page.IPageExtension;
import com.taobao.themis.kernel.page.ITMSPage;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: ISharePageExtension.kt */
/* JADX INFO: loaded from: classes7.dex */
public interface ISharePageExtension extends IPageExtension {
    void setShareConfig(@NotNull IShareAdapter$ShareConfig iShareAdapter$ShareConfig);

    /* JADX INFO: compiled from: ISharePageExtension.kt */
    public static final class DefaultImpls {
        public static void onBindContext(@NotNull ISharePageExtension iSharePageExtension) {
            Intrinsics.checkNotNullParameter(iSharePageExtension, "this");
            IPageExtension.DefaultImpls.onBindContext(iSharePageExtension);
        }

        public static void onRegister(@NotNull ISharePageExtension iSharePageExtension, @NotNull ITMSPage page) {
            Intrinsics.checkNotNullParameter(iSharePageExtension, "this");
            Intrinsics.checkNotNullParameter(page, "page");
            IPageExtension.DefaultImpls.onRegister(iSharePageExtension, page);
        }

        public static void onUnRegister(@NotNull ISharePageExtension iSharePageExtension) {
            Intrinsics.checkNotNullParameter(iSharePageExtension, "this");
            IPageExtension.DefaultImpls.onUnRegister(iSharePageExtension);
        }
    }
}
