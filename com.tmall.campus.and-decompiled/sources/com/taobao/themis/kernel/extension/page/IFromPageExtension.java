package com.taobao.themis.kernel.extension.page;

import com.taobao.themis.kernel.extension.page.IPageExtension;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: IFromPageExtension.kt */
/* JADX INFO: loaded from: classes7.dex */
public interface IFromPageExtension extends IPageExtension {
    @Nullable
    String getFromPageUrl();

    void setFromPageUrl(@Nullable String str);

    /* JADX INFO: compiled from: IFromPageExtension.kt */
    public static final class DefaultImpls {
        public static void onBindContext(@NotNull IFromPageExtension iFromPageExtension) {
            Intrinsics.checkNotNullParameter(iFromPageExtension, "this");
            IPageExtension.DefaultImpls.onBindContext(iFromPageExtension);
        }
    }
}
