package com.taobao.themis.kernel.extension.instance;

import com.taobao.themis.kernel.TMSInstance;
import com.taobao.themis.kernel.extension.instance.IExtension;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: IDowngradeToWebExtension.kt */
/* JADX INFO: loaded from: classes7.dex */
public interface IDowngradeToWebExtension extends IExtension {

    /* JADX INFO: compiled from: IDowngradeToWebExtension.kt */
    public static final class DefaultImpls {
        public static void onRegister(@NotNull IDowngradeToWebExtension iDowngradeToWebExtension, @NotNull TMSInstance instance) {
            Intrinsics.checkNotNullParameter(iDowngradeToWebExtension, "this");
            Intrinsics.checkNotNullParameter(instance, "instance");
            IExtension.DefaultImpls.onRegister(iDowngradeToWebExtension, instance);
        }

        public static void onUnRegister(@NotNull IDowngradeToWebExtension iDowngradeToWebExtension) {
            Intrinsics.checkNotNullParameter(iDowngradeToWebExtension, "this");
            IExtension.DefaultImpls.onUnRegister(iDowngradeToWebExtension);
        }
    }
}
