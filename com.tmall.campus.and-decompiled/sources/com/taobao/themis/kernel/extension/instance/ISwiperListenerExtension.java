package com.taobao.themis.kernel.extension.instance;

import com.taobao.themis.kernel.TMSInstance;
import com.taobao.themis.kernel.extension.instance.IExtension;
import com.taobao.themis.kernel.extension.page.swiper.ISwiperSwitchListener;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: ISwiperListenerExtension.kt */
/* JADX INFO: loaded from: classes7.dex */
public interface ISwiperListenerExtension extends IExtension {
    @NotNull
    List<ISwiperSwitchListener> getSwiperListeners();

    /* JADX INFO: compiled from: ISwiperListenerExtension.kt */
    public static final class DefaultImpls {
        public static void onRegister(@NotNull ISwiperListenerExtension iSwiperListenerExtension, @NotNull TMSInstance instance) {
            Intrinsics.checkNotNullParameter(iSwiperListenerExtension, "this");
            Intrinsics.checkNotNullParameter(instance, "instance");
            IExtension.DefaultImpls.onRegister(iSwiperListenerExtension, instance);
        }
    }
}
