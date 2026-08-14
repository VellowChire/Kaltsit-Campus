package com.taobao.themis.kernel.extension.instance;

import com.taobao.themis.kernel.TMSInstance;
import com.taobao.themis.kernel.extension.instance.IExtension;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: IUTExtension.kt */
/* JADX INFO: loaded from: classes7.dex */
public interface IUTExtension extends IExtension {

    /* JADX INFO: compiled from: IUTExtension.kt */
    public static final class DefaultImpls {
        public static void onRegister(@NotNull IUTExtension iUTExtension, @NotNull TMSInstance instance) {
            Intrinsics.checkNotNullParameter(iUTExtension, "this");
            Intrinsics.checkNotNullParameter(instance, "instance");
            IExtension.DefaultImpls.onRegister(iUTExtension, instance);
        }

        public static void onUnRegister(@NotNull IUTExtension iUTExtension) {
            Intrinsics.checkNotNullParameter(iUTExtension, "this");
            IExtension.DefaultImpls.onUnRegister(iUTExtension);
        }
    }
}
