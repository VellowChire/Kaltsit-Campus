package com.taobao.themis.kernel.extension.page;

import com.taobao.themis.kernel.extension.page.IScreenShotPageExtension;
import com.taobao.themis.kernel.page.ITMSPage;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: IScreenShotPageExtension.kt */
/* JADX INFO: loaded from: classes7.dex */
public final class DefaultScreenShotPageExtension implements IScreenShotPageExtension {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    public final ITMSPage page;

    public DefaultScreenShotPageExtension(@NotNull ITMSPage page) {
        Intrinsics.checkNotNullParameter(page, "page");
        this.page = page;
    }

    @Override // com.taobao.themis.kernel.extension.page.IPageExtension
    public void onBindContext() {
        IScreenShotPageExtension.DefaultImpls.onBindContext(this);
    }

    @Override // com.taobao.themis.kernel.extension.page.IPageExtension
    public void onRegister(@NotNull ITMSPage iTMSPage) {
        IScreenShotPageExtension.DefaultImpls.onRegister(this, iTMSPage);
    }

    @Override // com.taobao.themis.kernel.extension.page.IPageExtension
    public void onUnRegister() {
        IScreenShotPageExtension.DefaultImpls.onUnRegister(this);
    }

    /* JADX INFO: compiled from: IScreenShotPageExtension.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }
    }
}
