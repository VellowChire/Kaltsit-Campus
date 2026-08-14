package com.taobao.themis.kernel.extension.instance;

import com.taobao.themis.kernel.TMSInstance;
import com.taobao.themis.kernel.extension.instance.IExtension;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: IAppLifeCycleExtension.kt */
/* JADX INFO: loaded from: classes7.dex */
public interface IAppLifeCycleExtension extends IExtension {
    void onPause();

    void onResume();

    void onStart();

    void onStop();

    /* JADX INFO: compiled from: IAppLifeCycleExtension.kt */
    public static final class DefaultImpls {
        public static void onRegister(@NotNull IAppLifeCycleExtension iAppLifeCycleExtension, @NotNull TMSInstance instance) {
            Intrinsics.checkNotNullParameter(iAppLifeCycleExtension, "this");
            Intrinsics.checkNotNullParameter(instance, "instance");
            IExtension.DefaultImpls.onRegister(iAppLifeCycleExtension, instance);
        }

        public static void onUnRegister(@NotNull IAppLifeCycleExtension iAppLifeCycleExtension) {
            Intrinsics.checkNotNullParameter(iAppLifeCycleExtension, "this");
            IExtension.DefaultImpls.onUnRegister(iAppLifeCycleExtension);
        }
    }
}
