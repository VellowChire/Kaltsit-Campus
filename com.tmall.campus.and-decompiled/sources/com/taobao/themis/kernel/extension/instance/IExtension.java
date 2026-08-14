package com.taobao.themis.kernel.extension.instance;

import com.taobao.themis.kernel.TMSInstance;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: IExtension.kt */
/* JADX INFO: loaded from: classes7.dex */
public interface IExtension {

    /* JADX INFO: compiled from: IExtension.kt */
    public static final class DefaultImpls {
        public static void onRegister(@NotNull IExtension iExtension, @NotNull TMSInstance instance) {
            Intrinsics.checkNotNullParameter(iExtension, "this");
            Intrinsics.checkNotNullParameter(instance, "instance");
        }

        public static void onUnRegister(@NotNull IExtension iExtension) {
            Intrinsics.checkNotNullParameter(iExtension, "this");
        }
    }

    void onRegister(@NotNull TMSInstance tMSInstance);

    void onUnRegister();
}
