package com.taobao.themis.kernel.extension.page;

import com.taobao.android.abilityidl.ability.IContainerPageCloseEvents;
import com.taobao.themis.kernel.TMSBackPressedType;
import com.taobao.themis.kernel.extension.page.IPageClosePageExtension;
import com.taobao.themis.kernel.extension.page.IPageExtension;
import com.taobao.themis.kernel.page.ITMSPage;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: IAPIPageCloseInterceptor.kt */
/* JADX INFO: loaded from: classes7.dex */
public interface IAPIPageCloseInterceptor extends IPageExtension, IPageClosePageExtension.PageCloseInterceptor {
    void addPageCloseListener(@Nullable TMSBackPressedType tMSBackPressedType, @NotNull IContainerPageCloseEvents iContainerPageCloseEvents);

    void disablePageCloseListener();

    /* JADX INFO: compiled from: IAPIPageCloseInterceptor.kt */
    public static final class DefaultImpls {
        public static void onBindContext(@NotNull IAPIPageCloseInterceptor iAPIPageCloseInterceptor) {
            Intrinsics.checkNotNullParameter(iAPIPageCloseInterceptor, "this");
            IPageExtension.DefaultImpls.onBindContext(iAPIPageCloseInterceptor);
        }

        public static void onRegister(@NotNull IAPIPageCloseInterceptor iAPIPageCloseInterceptor, @NotNull ITMSPage page) {
            Intrinsics.checkNotNullParameter(iAPIPageCloseInterceptor, "this");
            Intrinsics.checkNotNullParameter(page, "page");
            IPageExtension.DefaultImpls.onRegister(iAPIPageCloseInterceptor, page);
        }

        public static void onUnRegister(@NotNull IAPIPageCloseInterceptor iAPIPageCloseInterceptor) {
            Intrinsics.checkNotNullParameter(iAPIPageCloseInterceptor, "this");
            IPageExtension.DefaultImpls.onUnRegister(iAPIPageCloseInterceptor);
        }
    }
}
