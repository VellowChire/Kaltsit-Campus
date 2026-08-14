package com.taobao.themis.kernel.extension.page.swiper;

import com.taobao.themis.kernel.extension.page.IVirtualPageExtension;
import com.taobao.themis.kernel.page.ITMSPage;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: ISwiperPageExtension.kt */
/* JADX INFO: loaded from: classes7.dex */
public interface ISwiperPageExtension extends IVirtualPageExtension {
    boolean addSwiperItem(int i, @NotNull String str);

    boolean hideSwiperHeader();

    boolean removeSwiperItem(int i);

    void setSwiperEnable(boolean z);

    boolean showSwiperHeader(@NotNull String str, double d);

    boolean slideTo(int i);

    /* JADX INFO: compiled from: ISwiperPageExtension.kt */
    public static final class DefaultImpls {
        public static void onBindContext(@NotNull ISwiperPageExtension iSwiperPageExtension) {
            Intrinsics.checkNotNullParameter(iSwiperPageExtension, "this");
            IVirtualPageExtension.DefaultImpls.onBindContext(iSwiperPageExtension);
        }

        public static void onRegister(@NotNull ISwiperPageExtension iSwiperPageExtension, @NotNull ITMSPage page) {
            Intrinsics.checkNotNullParameter(iSwiperPageExtension, "this");
            Intrinsics.checkNotNullParameter(page, "page");
            IVirtualPageExtension.DefaultImpls.onRegister(iSwiperPageExtension, page);
        }
    }
}
