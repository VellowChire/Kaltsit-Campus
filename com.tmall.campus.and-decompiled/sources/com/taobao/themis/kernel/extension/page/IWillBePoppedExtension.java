package com.taobao.themis.kernel.extension.page;

import com.taobao.themis.kernel.extension.page.IPageExtension;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: IWillBePoppedExtension.kt */
/* JADX INFO: loaded from: classes7.dex */
public interface IWillBePoppedExtension extends IPageExtension {
    void setWillBePopped();

    boolean willBePopped();

    /* JADX INFO: compiled from: IWillBePoppedExtension.kt */
    public static final class DefaultImpls {
        public static void onBindContext(@NotNull IWillBePoppedExtension iWillBePoppedExtension) {
            Intrinsics.checkNotNullParameter(iWillBePoppedExtension, "this");
            IPageExtension.DefaultImpls.onBindContext(iWillBePoppedExtension);
        }
    }
}
