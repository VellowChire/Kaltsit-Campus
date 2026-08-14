package com.taobao.themis.kernel.extension.page;

import com.taobao.android.abilityidl.ability.IContainerPageCloseEvents;
import com.taobao.themis.kernel.TMSBackPressedType;
import com.taobao.themis.kernel.extension.page.IAPIPageCloseInterceptor;
import com.taobao.themis.kernel.page.ITMSPage;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: IAPIPageCloseInterceptor.kt */
/* JADX INFO: loaded from: classes7.dex */
public final class UniAPIPageCloseInterceptor implements IAPIPageCloseInterceptor {

    @NotNull
    public final AtomicBoolean hasRegister;

    @NotNull
    public final CopyOnWriteArraySet<IContainerPageCloseEvents> listeners;

    @NotNull
    public final ITMSPage page;

    @NotNull
    public final HashMap<TMSBackPressedType, CopyOnWriteArraySet<IContainerPageCloseEvents>> typeListenerMap;

    @Override // com.taobao.themis.kernel.extension.page.IPageClosePageExtension.PageCloseInterceptor
    public int getPriority() {
        return 1;
    }

    public UniAPIPageCloseInterceptor(@NotNull ITMSPage page) {
        Intrinsics.checkNotNullParameter(page, "page");
        this.page = page;
        this.hasRegister = new AtomicBoolean(false);
        this.listeners = new CopyOnWriteArraySet<>();
        this.typeListenerMap = new HashMap<>();
    }

    @Override // com.taobao.themis.kernel.extension.page.IPageExtension
    public void onBindContext() {
        IAPIPageCloseInterceptor.DefaultImpls.onBindContext(this);
    }

    @Override // com.taobao.themis.kernel.extension.page.IPageExtension
    public void onRegister(@NotNull ITMSPage iTMSPage) {
        IAPIPageCloseInterceptor.DefaultImpls.onRegister(this, iTMSPage);
    }

    @Override // com.taobao.themis.kernel.extension.page.IAPIPageCloseInterceptor
    public void addPageCloseListener(@Nullable TMSBackPressedType tMSBackPressedType, @NotNull IContainerPageCloseEvents listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        IPageClosePageExtension iPageClosePageExtension = (IPageClosePageExtension) this.page.getExtension(IPageClosePageExtension.class);
        if (iPageClosePageExtension != null && this.hasRegister.compareAndSet(false, true)) {
            iPageClosePageExtension.addPageCloseInterceptor(this);
        }
        if (tMSBackPressedType == null) {
            this.listeners.add(listener);
            return;
        }
        if (!this.typeListenerMap.containsKey(tMSBackPressedType)) {
            this.typeListenerMap.put(tMSBackPressedType, new CopyOnWriteArraySet<>());
        }
        CopyOnWriteArraySet<IContainerPageCloseEvents> copyOnWriteArraySet = this.typeListenerMap.get(tMSBackPressedType);
        if (copyOnWriteArraySet == null) {
            return;
        }
        copyOnWriteArraySet.add(listener);
    }

    @Override // com.taobao.themis.kernel.extension.page.IAPIPageCloseInterceptor
    public void disablePageCloseListener() {
        this.listeners.clear();
        this.typeListenerMap.clear();
    }

    @Override // com.taobao.themis.kernel.extension.page.IPageExtension
    public void onUnRegister() {
        IAPIPageCloseInterceptor.DefaultImpls.onUnRegister(this);
        IPageClosePageExtension iPageClosePageExtension = (IPageClosePageExtension) this.page.getExtension(IPageClosePageExtension.class);
        if (iPageClosePageExtension != null) {
            iPageClosePageExtension.removePageCloseInterceptor(this);
        }
        this.listeners.clear();
        this.typeListenerMap.clear();
    }

    @Override // com.taobao.themis.kernel.extension.page.IPageClosePageExtension.PageCloseInterceptor
    public boolean onClose(@NotNull ITMSPage page, @NotNull TMSBackPressedType type) {
        CopyOnWriteArraySet<IContainerPageCloseEvents> copyOnWriteArraySet;
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(type, "type");
        if (this.listeners.isEmpty() && ((copyOnWriteArraySet = this.typeListenerMap.get(type)) == null || copyOnWriteArraySet.isEmpty())) {
            return false;
        }
        Iterator<IContainerPageCloseEvents> it = this.listeners.iterator();
        while (it.hasNext()) {
            it.next().onClose();
        }
        CopyOnWriteArraySet<IContainerPageCloseEvents> copyOnWriteArraySet2 = this.typeListenerMap.get(type);
        if (copyOnWriteArraySet2 == null) {
            return true;
        }
        Iterator<T> it2 = copyOnWriteArraySet2.iterator();
        while (it2.hasNext()) {
            ((IContainerPageCloseEvents) it2.next()).onClose();
        }
        return true;
    }
}
