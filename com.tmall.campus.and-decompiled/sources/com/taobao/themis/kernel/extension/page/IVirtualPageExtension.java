package com.taobao.themis.kernel.extension.page;

import com.taobao.themis.kernel.extension.page.IPageExtension;
import com.taobao.themis.kernel.page.ITMSPage;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: IVirtualPageExtension.kt */
/* JADX INFO: loaded from: classes7.dex */
public interface IVirtualPageExtension extends IPageExtension {

    @NotNull
    public static final Companion Companion = Companion.$$INSTANCE;

    @Nullable
    ITMSPage getCurrentSubPage();

    /* JADX INFO: compiled from: IVirtualPageExtension.kt */
    public static final class DefaultImpls {
        public static void onBindContext(@NotNull IVirtualPageExtension iVirtualPageExtension) {
            Intrinsics.checkNotNullParameter(iVirtualPageExtension, "this");
            IPageExtension.DefaultImpls.onBindContext(iVirtualPageExtension);
        }

        public static void onRegister(@NotNull IVirtualPageExtension iVirtualPageExtension, @NotNull ITMSPage page) {
            Intrinsics.checkNotNullParameter(iVirtualPageExtension, "this");
            Intrinsics.checkNotNullParameter(page, "page");
            IPageExtension.DefaultImpls.onRegister(iVirtualPageExtension, page);
        }
    }

    /* JADX INFO: compiled from: IVirtualPageExtension.kt */
    public static final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @Nullable
        public final ITMSPage getRealPage(@NotNull ITMSPage page) {
            Intrinsics.checkNotNullParameter(page, "page");
            while (true) {
                if ((page == null ? null : (IVirtualPageExtension) page.getExtension(IVirtualPageExtension.class)) == null) {
                    return page;
                }
                IVirtualPageExtension iVirtualPageExtension = (IVirtualPageExtension) page.getExtension(IVirtualPageExtension.class);
                page = iVirtualPageExtension == null ? null : iVirtualPageExtension.getCurrentSubPage();
            }
        }
    }
}
