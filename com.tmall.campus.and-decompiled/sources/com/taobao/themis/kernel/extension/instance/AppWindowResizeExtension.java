package com.taobao.themis.kernel.extension.instance;

import com.taobao.themis.kernel.TMSInstance;
import com.taobao.themis.kernel.basic.TMSLogger;
import com.taobao.themis.kernel.extension.instance.IWindowResizeExtension;
import com.taobao.themis.kernel.utils.TMSAssertUtils;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: IWindowResizeExtension.kt */
/* JADX INFO: loaded from: classes7.dex */
public final class AppWindowResizeExtension implements IWindowResizeExtension {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    public final CopyOnWriteArraySet<IWindowResizeExtension.OnWindowResizeListener> listeners = new CopyOnWriteArraySet<>();
    public int oldWindowWidth = -1;
    public int oldWindowHeight = -1;

    public final void onWindowResize(int i, int i2) {
        TMSAssertUtils tMSAssertUtils = TMSAssertUtils.INSTANCE;
        if (this.oldWindowWidth == i && this.oldWindowHeight == i2) {
            TMSLogger.m78606i("AppWindowResizeExtension", "onWindowResize width and height don't change");
            return;
        }
        TMSLogger.m78606i("AppWindowResizeExtension", "onWindowResize newWidth: " + i + " newHeight: " + i2 + "; oldWidth: " + this.oldWindowWidth + " oldHeight: " + this.oldWindowHeight);
        this.oldWindowWidth = i;
        this.oldWindowHeight = i2;
        Iterator<T> it = this.listeners.iterator();
        while (it.hasNext()) {
            ((IWindowResizeExtension.OnWindowResizeListener) it.next()).onWindowResize(i, i2);
        }
    }

    @Override // com.taobao.themis.kernel.extension.instance.IExtension
    public void onUnRegister() {
        IWindowResizeExtension.DefaultImpls.onUnRegister(this);
    }

    @Override // com.taobao.themis.kernel.extension.instance.IExtension
    public void onRegister(@NotNull TMSInstance instance) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        IWindowResizeExtension.DefaultImpls.onRegister(this, instance);
        this.oldWindowWidth = instance.getActivity().getResources().getConfiguration().screenWidthDp;
        this.oldWindowHeight = instance.getActivity().getResources().getConfiguration().screenHeightDp;
    }

    @Override // com.taobao.themis.kernel.extension.instance.IWindowResizeExtension
    public void addOnWindowResizeListener(@NotNull IWindowResizeExtension.OnWindowResizeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listeners.add(listener);
    }

    @Override // com.taobao.themis.kernel.extension.instance.IWindowResizeExtension
    public void removeOnWindowResizeListener(@NotNull IWindowResizeExtension.OnWindowResizeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listeners.remove(listener);
    }

    /* JADX INFO: compiled from: IWindowResizeExtension.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }
    }
}
