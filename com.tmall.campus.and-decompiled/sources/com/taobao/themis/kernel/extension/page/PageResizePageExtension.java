package com.taobao.themis.kernel.extension.page;

import android.view.View;
import com.taobao.themis.kernel.basic.TMSLogger;
import com.taobao.themis.kernel.extension.page.IPageResizePageExtension;
import com.taobao.themis.kernel.page.ITMSPage;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: IPageResizePageExtension.kt */
/* JADX INFO: loaded from: classes7.dex */
public final class PageResizePageExtension implements IPageResizePageExtension {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    public final AtomicBoolean hasInit;

    @NotNull
    public final CopyOnWriteArraySet<IPageResizePageExtension.OnPageResizeListener> listeners;

    @NotNull
    public final ITMSPage mPage;

    public PageResizePageExtension(@NotNull ITMSPage mPage) {
        Intrinsics.checkNotNullParameter(mPage, "mPage");
        this.mPage = mPage;
        this.listeners = new CopyOnWriteArraySet<>();
        this.hasInit = new AtomicBoolean(false);
    }

    @Override // com.taobao.themis.kernel.extension.page.IPageExtension
    public void onBindContext() {
        IPageResizePageExtension.DefaultImpls.onBindContext(this);
    }

    @Override // com.taobao.themis.kernel.extension.page.IPageExtension
    public void onRegister(@NotNull ITMSPage iTMSPage) {
        IPageResizePageExtension.DefaultImpls.onRegister(this, iTMSPage);
    }

    @Override // com.taobao.themis.kernel.extension.page.IPageExtension
    public void onUnRegister() {
        IPageResizePageExtension.DefaultImpls.onUnRegister(this);
    }

    @Override // com.taobao.themis.kernel.extension.page.IPageResizePageExtension
    public void addOnPageResizeListener(@NotNull IPageResizePageExtension.OnPageResizeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.hasInit.compareAndSet(false, true)) {
            initPageResizeListener(this.mPage);
        }
        this.listeners.add(listener);
    }

    @Override // com.taobao.themis.kernel.extension.page.IPageResizePageExtension
    public void removeOnPageResizeListener(@NotNull IPageResizePageExtension.OnPageResizeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listeners.remove(listener);
    }

    public final void initPageResizeListener(ITMSPage iTMSPage) {
        View view = iTMSPage.getView();
        if (view == null) {
            return;
        }
        view.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.taobao.themis.kernel.extension.page.PageResizePageExtension.initPageResizeListener.1
            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(@Nullable View view2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                int i9 = i7 - i5;
                int i10 = i8 - i6;
                int i11 = i3 - i;
                int i12 = i4 - i2;
                if (i9 == i11 && i10 == i12) {
                    TMSLogger.m78606i("PageResizePageExtension", "onLayoutChange width and height don't change");
                    return;
                }
                TMSLogger.m78606i("PageResizePageExtension", "PageResizePageExtension onGlobalLayout newWidth: " + i11 + " newHeight: " + i12 + "; oldWidth: " + i9 + " oldHeight: " + i10);
                Iterator it = PageResizePageExtension.this.listeners.iterator();
                while (it.hasNext()) {
                    ((IPageResizePageExtension.OnPageResizeListener) it.next()).onPageResize(i11, i12);
                }
            }
        });
    }

    /* JADX INFO: compiled from: IPageResizePageExtension.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }
    }
}
