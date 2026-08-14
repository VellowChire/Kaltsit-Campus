package com.taobao.android.megautils;

import android.view.KeyEvent;
import android.view.Window;
import com.anythink.core.common.p115b.C4541e;
import com.taobao.android.dinamicx.DXMsgConstant;
import com.taobao.android.weex_framework.util.AtomString;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.Delegates;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: KeyHooker.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m86441bv = {1, 0, 3}, m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 \r2\u00020\u0001:\u0004\f\r\u000e\u000fB\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\t\u001a\u00020\nJ\u0006\u0010\u000b\u001a\u00020\nR\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m86443d2 = {"Lcom/taobao/android/megautils/KeyHooker;", "", AtomString.ATOM_EXT_window, "Landroid/view/Window;", "listener", "Lcom/taobao/android/megautils/KeyHooker$IKeyListener;", "(Landroid/view/Window;Lcom/taobao/android/megautils/KeyHooker$IKeyListener;)V", "isListening", "", "startListening", "", DXMsgConstant.DX_MSG_ACTION_STOP_BINDINGX, "CallbackType", "Companion", "DispatchInvoker", "IKeyListener", "megaUtils_release"}, m86444k = 1, m86445mv = {1, 4, 1})
public final class KeyHooker {
    private static final Map<Integer, WeakReference<DispatchInvoker>> hookerMap = new LinkedHashMap();
    private boolean isListening;
    private final IKeyListener listener;
    private final Window window;

    /* JADX INFO: compiled from: KeyHooker.kt */
    @Metadata(m86441bv = {1, 0, 3}, m86442d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bb\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m86443d2 = {"Lcom/taobao/android/megautils/KeyHooker$CallbackType;", "Landroid/view/Window$Callback;", "megaUtils_release"}, m86444k = 1, m86445mv = {1, 4, 1})
    public interface CallbackType extends Window.Callback {
    }

    /* JADX INFO: compiled from: KeyHooker.kt */
    @Metadata(m86441bv = {1, 0, 3}, m86442d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, m86443d2 = {"Lcom/taobao/android/megautils/KeyHooker$IKeyListener;", "", "dispatchKeyEvent", "", C4541e.f11120a, "Landroid/view/KeyEvent;", "megaUtils_release"}, m86444k = 1, m86445mv = {1, 4, 1})
    public interface IKeyListener {
        boolean dispatchKeyEvent(@NotNull KeyEvent e);
    }

    public KeyHooker(@NotNull Window window, @NotNull IKeyListener listener) {
        Intrinsics.checkNotNullParameter(window, "window");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.window = window;
        this.listener = listener;
    }

    /* JADX INFO: compiled from: KeyHooker.kt */
    @Metadata(m86441bv = {1, 0, 3}, m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\b\"\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R+\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0011"}, m86443d2 = {"Lcom/taobao/android/megautils/KeyHooker$DispatchInvoker;", "Ljava/lang/reflect/InvocationHandler;", "()V", "listeners", "Ljava/util/ArrayList;", "Lcom/taobao/android/megautils/KeyHooker$IKeyListener;", "getListeners", "()Ljava/util/ArrayList;", "<set-?>", "", "windowHash", "getWindowHash", "()I", "setWindowHash", "(I)V", "windowHash$delegate", "Lkotlin/properties/ReadWriteProperty;", "megaUtils_release"}, m86444k = 1, m86445mv = {1, 4, 1})
    public static abstract class DispatchInvoker implements InvocationHandler {
        static final /* synthetic */ KProperty[] $$delegatedProperties = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(DispatchInvoker.class, "windowHash", "getWindowHash()I", 0))};

        /* JADX INFO: renamed from: windowHash$delegate, reason: from kotlin metadata */
        @NotNull
        private final ReadWriteProperty windowHash = Delegates.INSTANCE.notNull();

        @NotNull
        private final ArrayList<IKeyListener> listeners = new ArrayList<>(1);

        public final int getWindowHash() {
            return ((Number) this.windowHash.getValue(this, $$delegatedProperties[0])).intValue();
        }

        public final void setWindowHash(int i) {
            this.windowHash.setValue(this, $$delegatedProperties[0], Integer.valueOf(i));
        }

        @NotNull
        public final ArrayList<IKeyListener> getListeners() {
            return this.listeners;
        }
    }

    public final void startListening() {
        if (this.isListening) {
            return;
        }
        final Window.Callback callback = this.window.getCallback();
        Map<Integer, WeakReference<DispatchInvoker>> map = hookerMap;
        WeakReference<DispatchInvoker> weakReference = map.get(Integer.valueOf(this.window.hashCode()));
        DispatchInvoker dispatchInvoker = weakReference != null ? weakReference.get() : null;
        if (dispatchInvoker == null) {
            dispatchInvoker = new DispatchInvoker() { // from class: com.taobao.android.megautils.KeyHooker.startListening.1
                @Override // java.lang.reflect.InvocationHandler
                @Nullable
                public Object invoke(@NotNull Object proxy, @NotNull Method method, @Nullable Object[] args) throws Throwable {
                    Intrinsics.checkNotNullParameter(proxy, "proxy");
                    Intrinsics.checkNotNullParameter(method, "method");
                    if (Intrinsics.areEqual(method.getName(), "dispatchKeyEvent")) {
                        Object obj = args != null ? args[0] : null;
                        KeyEvent keyEvent = (KeyEvent) (obj instanceof KeyEvent ? obj : null);
                        if (keyEvent != null) {
                            Iterator it = CollectionsKt___CollectionsKt.reversed(getListeners()).iterator();
                            while (it.hasNext()) {
                                if (((IKeyListener) it.next()).dispatchKeyEvent(keyEvent)) {
                                    return Boolean.TRUE;
                                }
                            }
                        }
                    } else if (Intrinsics.areEqual(method.getName(), "onDetachedFromWindow")) {
                        KeyHooker.hookerMap.remove(Integer.valueOf(getWindowHash()));
                    }
                    if (args != null) {
                        return method.invoke(callback, Arrays.copyOf(args, args.length));
                    }
                    return method.invoke(callback, new Object[0]);
                }

                public boolean equals(@Nullable Object other) {
                    return super.equals(other);
                }
            };
            dispatchInvoker.setWindowHash(this.window.hashCode());
        }
        dispatchInvoker.getListeners().add(this.listener);
        if (!(callback instanceof CallbackType)) {
            Object objNewProxyInstance = Proxy.newProxyInstance(KeyHooker.class.getClassLoader(), new Class[]{CallbackType.class}, dispatchInvoker);
            Window window = this.window;
            if (objNewProxyInstance == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.Window.Callback");
            }
            window.setCallback((Window.Callback) objNewProxyInstance);
            map.put(Integer.valueOf(dispatchInvoker.getWindowHash()), new WeakReference<>(dispatchInvoker));
        }
        this.isListening = true;
    }

    public final void stop() {
        WeakReference<DispatchInvoker> weakReference;
        DispatchInvoker dispatchInvoker;
        ArrayList<IKeyListener> listeners;
        if (!this.isListening || (weakReference = hookerMap.get(Integer.valueOf(this.window.hashCode()))) == null || (dispatchInvoker = weakReference.get()) == null || (listeners = dispatchInvoker.getListeners()) == null) {
            return;
        }
        listeners.remove(this.listener);
    }
}
