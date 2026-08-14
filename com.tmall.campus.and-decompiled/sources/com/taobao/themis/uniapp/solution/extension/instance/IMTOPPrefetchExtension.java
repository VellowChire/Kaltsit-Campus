package com.taobao.themis.uniapp.solution.extension.instance;

import com.p1580ut.mini.behavior.edgecomputing.datacollector.core.UTDataCollectorNodeColumn;
import com.taobao.themis.kernel.TMSInstance;
import com.taobao.themis.kernel.extension.instance.IExtension;
import com.taobao.themis.kernel.page.ITMSPage;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: IMTOPPrefetchExtension.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m86443d2 = {"Lcom/taobao/themis/uniapp/solution/extension/instance/IMTOPPrefetchExtension;", "Lcom/taobao/themis/kernel/extension/instance/IExtension;", "Lcom/taobao/themis/kernel/page/ITMSPage;", UTDataCollectorNodeColumn.PAGE, "", "prefetch", "(Lcom/taobao/themis/kernel/page/ITMSPage;)V", "themis_uniapp_release"}, m86444k = 1, m86445mv = {1, 6, 0})
public interface IMTOPPrefetchExtension extends IExtension {
    void prefetch(@NotNull ITMSPage page);

    /* JADX INFO: compiled from: IMTOPPrefetchExtension.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 6, 0}, m86447xi = 48)
    public static final class DefaultImpls {
        public static void onRegister(@NotNull IMTOPPrefetchExtension iMTOPPrefetchExtension, @NotNull TMSInstance instance) {
            Intrinsics.checkNotNullParameter(iMTOPPrefetchExtension, "this");
            Intrinsics.checkNotNullParameter(instance, "instance");
            IExtension.DefaultImpls.onRegister(iMTOPPrefetchExtension, instance);
        }

        public static void onUnRegister(@NotNull IMTOPPrefetchExtension iMTOPPrefetchExtension) {
            Intrinsics.checkNotNullParameter(iMTOPPrefetchExtension, "this");
            IExtension.DefaultImpls.onUnRegister(iMTOPPrefetchExtension);
        }
    }
}
