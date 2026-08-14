package com.taobao.themis.kernel.extension.page;

import com.taobao.themis.kernel.container.Window;
import com.taobao.themis.kernel.extension.page.IOrientationPageExtension;
import com.taobao.themis.kernel.page.ITMSPage;
import com.taobao.themis.kernel.page.PageExtKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: IOrientationPageExtension.kt */
/* JADX INFO: loaded from: classes7.dex */
public final class OrientationPageExtension implements IOrientationPageExtension {

    @NotNull
    public final Window.Orientation mOriginOrientation;

    @NotNull
    public final ITMSPage page;

    /* JADX INFO: compiled from: IOrientationPageExtension.kt */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Window.Orientation.values().length];
            iArr[Window.Orientation.PORTRAIT.ordinal()] = 1;
            iArr[Window.Orientation.LANDSCAPE.ordinal()] = 2;
            iArr[Window.Orientation.UNSPECIFIED.ordinal()] = 3;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public OrientationPageExtension(@NotNull ITMSPage page) {
        Intrinsics.checkNotNullParameter(page, "page");
        this.page = page;
        this.mOriginOrientation = PageExtKt.getOrientation(page);
    }

    @Override // com.taobao.themis.kernel.extension.page.IPageExtension
    public void onBindContext() {
        IOrientationPageExtension.DefaultImpls.onBindContext(this);
    }

    @Override // com.taobao.themis.kernel.extension.page.IPageExtension
    public void onRegister(@NotNull ITMSPage iTMSPage) {
        IOrientationPageExtension.DefaultImpls.onRegister(this, iTMSPage);
    }

    @Override // com.taobao.themis.kernel.extension.page.IPageExtension
    public void onUnRegister() {
        IOrientationPageExtension.DefaultImpls.onUnRegister(this);
    }

    @Override // com.taobao.themis.kernel.extension.page.IOrientationPageExtension
    public void setOrientation(@Nullable Window.Orientation orientation) {
        if (orientation == null) {
            Window window = this.page.getPageParams().getPageModel().getWindow();
            if (window != null) {
                window.setOrientation(this.mOriginOrientation);
            }
            setOrientationInner(this.mOriginOrientation);
            return;
        }
        Window window2 = this.page.getPageParams().getPageModel().getWindow();
        if (window2 != null) {
            window2.setOrientation(orientation);
        }
        setOrientationInner(orientation);
    }

    public final void setOrientationInner(Window.Orientation orientation) {
        int i = WhenMappings.$EnumSwitchMapping$0[orientation.ordinal()];
        if (i == 1) {
            this.page.getInstance().getActivity().setRequestedOrientation(1);
        } else if (i == 2) {
            this.page.getInstance().getActivity().setRequestedOrientation(0);
        } else {
            if (i != 3) {
                return;
            }
            this.page.getInstance().getActivity().setRequestedOrientation(-1);
        }
    }
}
