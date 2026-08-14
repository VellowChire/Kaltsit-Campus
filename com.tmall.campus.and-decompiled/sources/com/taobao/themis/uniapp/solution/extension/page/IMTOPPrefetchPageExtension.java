package com.taobao.themis.uniapp.solution.extension.page;

import com.taobao.themis.kernel.extension.page.IPageExtension;
import com.taobao.themis.kernel.page.ITMSPage;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: MtopPrefetchPageExtension.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m86443d2 = {"Lcom/taobao/themis/uniapp/solution/extension/page/IMTOPPrefetchPageExtension;", "Lcom/taobao/themis/kernel/extension/page/IPageExtension;", "themis_uniapp_release"}, m86444k = 1, m86445mv = {1, 6, 0}, m86447xi = 48)
public interface IMTOPPrefetchPageExtension extends IPageExtension {

    /* JADX INFO: compiled from: MtopPrefetchPageExtension.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 6, 0}, m86447xi = 48)
    public static final class DefaultImpls {
        public static void onBindContext(@NotNull IMTOPPrefetchPageExtension iMTOPPrefetchPageExtension) {
            Intrinsics.checkNotNullParameter(iMTOPPrefetchPageExtension, "this");
            IPageExtension.DefaultImpls.onBindContext(iMTOPPrefetchPageExtension);
        }

        public static void onRegister(@NotNull IMTOPPrefetchPageExtension iMTOPPrefetchPageExtension, @NotNull ITMSPage page) {
            Intrinsics.checkNotNullParameter(iMTOPPrefetchPageExtension, "this");
            Intrinsics.checkNotNullParameter(page, "page");
            IPageExtension.DefaultImpls.onRegister(iMTOPPrefetchPageExtension, page);
        }

        public static void onUnRegister(@NotNull IMTOPPrefetchPageExtension iMTOPPrefetchPageExtension) {
            Intrinsics.checkNotNullParameter(iMTOPPrefetchPageExtension, "this");
            IPageExtension.DefaultImpls.onUnRegister(iMTOPPrefetchPageExtension);
        }
    }
}
