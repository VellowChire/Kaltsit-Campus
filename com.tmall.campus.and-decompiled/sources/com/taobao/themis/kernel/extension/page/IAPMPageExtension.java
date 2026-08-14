package com.taobao.themis.kernel.extension.page;

import com.taobao.monitor.procedure.IProcedure;
import com.taobao.themis.kernel.extension.page.IPageExtension;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: IAPMPageExtension.kt */
/* JADX INFO: loaded from: classes7.dex */
public interface IAPMPageExtension extends IPageExtension {
    void commitPageAPM();

    @Nullable
    IProcedure getProcedure();

    /* JADX INFO: compiled from: IAPMPageExtension.kt */
    public static final class DefaultImpls {
        public static void onBindContext(@NotNull IAPMPageExtension iAPMPageExtension) {
            Intrinsics.checkNotNullParameter(iAPMPageExtension, "this");
            IPageExtension.DefaultImpls.onBindContext(iAPMPageExtension);
        }
    }
}
