package com.taobao.themis.kernel.extension.instance;

import com.taobao.themis.kernel.TMSInstance;
import com.taobao.themis.kernel.extension.instance.IExtension;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: IWindowResizeExtension.kt */
/* JADX INFO: loaded from: classes7.dex */
public interface IWindowResizeExtension extends IExtension {

    /* JADX INFO: compiled from: IWindowResizeExtension.kt */
    public interface OnWindowResizeListener {
        void onWindowResize(int i, int i2);
    }

    void addOnWindowResizeListener(@NotNull OnWindowResizeListener onWindowResizeListener);

    void removeOnWindowResizeListener(@NotNull OnWindowResizeListener onWindowResizeListener);

    /* JADX INFO: compiled from: IWindowResizeExtension.kt */
    public static final class DefaultImpls {
        public static void onRegister(@NotNull IWindowResizeExtension iWindowResizeExtension, @NotNull TMSInstance instance) {
            Intrinsics.checkNotNullParameter(iWindowResizeExtension, "this");
            Intrinsics.checkNotNullParameter(instance, "instance");
            IExtension.DefaultImpls.onRegister(iWindowResizeExtension, instance);
        }

        public static void onUnRegister(@NotNull IWindowResizeExtension iWindowResizeExtension) {
            Intrinsics.checkNotNullParameter(iWindowResizeExtension, "this");
            IExtension.DefaultImpls.onUnRegister(iWindowResizeExtension);
        }
    }
}
