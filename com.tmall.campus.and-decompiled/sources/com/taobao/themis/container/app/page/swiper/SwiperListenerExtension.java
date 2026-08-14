package com.taobao.themis.container.app.page.swiper;

import com.taobao.android.weex_framework.common.MUSConfig;
import com.taobao.themis.kernel.TMSInstance;
import com.taobao.themis.kernel.extension.instance.ISwiperListenerExtension;
import com.taobao.themis.kernel.extension.page.swiper.ISwiperSwitchListener;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: SwiperListenerExtension.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m86442d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, m86443d2 = {"Lcom/taobao/themis/container/app/page/swiper/SwiperListenerExtension;", "Lcom/taobao/themis/kernel/extension/instance/ISwiperListenerExtension;", "", "Lcom/taobao/themis/kernel/extension/page/swiper/ISwiperSwitchListener;", "getSwiperListeners", "()Ljava/util/List;", "", "onUnRegister", "()V", "Lcom/taobao/themis/kernel/TMSInstance;", MUSConfig.INSTANCE, "Lcom/taobao/themis/kernel/TMSInstance;", "getInstance", "()Lcom/taobao/themis/kernel/TMSInstance;", "instanceSwiperListeners", "Ljava/util/List;", "<init>", "(Lcom/taobao/themis/kernel/TMSInstance;)V", "themis_container_release"}, m86444k = 1, m86445mv = {1, 6, 0})
public final class SwiperListenerExtension implements ISwiperListenerExtension {

    @NotNull
    public final TMSInstance instance;

    @NotNull
    public List<ISwiperSwitchListener> instanceSwiperListeners;

    public SwiperListenerExtension(@NotNull TMSInstance instance) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        this.instance = instance;
        this.instanceSwiperListeners = new CopyOnWriteArrayList();
    }

    @Override // com.taobao.themis.kernel.extension.instance.IExtension
    public void onRegister(@NotNull TMSInstance tMSInstance) {
        ISwiperListenerExtension.DefaultImpls.onRegister(this, tMSInstance);
    }

    @Override // com.taobao.themis.kernel.extension.instance.ISwiperListenerExtension
    @NotNull
    public List<ISwiperSwitchListener> getSwiperListeners() {
        return this.instanceSwiperListeners;
    }

    @Override // com.taobao.themis.kernel.extension.instance.IExtension
    public void onUnRegister() {
        this.instanceSwiperListeners.clear();
    }
}
