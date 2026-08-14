package com.taobao.themis.kernel.page.lifecycle;

import com.taobao.themis.kernel.TMSContainerType;
import com.taobao.themis.kernel.container.Window;
import com.taobao.themis.kernel.extension.page.tab.ITabItemPageExtension;
import com.taobao.themis.kernel.page.ITMSPage;
import com.taobao.themis.kernel.page.PageExtKt;
import com.taobao.themis.kernel.utils.TMSConfigUtils;
import com.taobao.themis.utils.TMSCommonUtils;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: OrientationLifeCycleListener.kt */
/* JADX INFO: loaded from: classes7.dex */
public final class OrientationLifeCycleListener implements ITMSPage.LifeCycleListener {

    /* JADX INFO: compiled from: OrientationLifeCycleListener.kt */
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

    @Override // com.taobao.themis.kernel.page.ITMSPage.LifeCycleListener
    public void onStart(@NotNull ITMSPage iTMSPage) {
        ITMSPage.LifeCycleListener.DefaultImpls.onStart(this, iTMSPage);
    }

    @Override // com.taobao.themis.kernel.page.ITMSPage.LifeCycleListener
    public void onStop(@NotNull ITMSPage iTMSPage) {
        ITMSPage.LifeCycleListener.DefaultImpls.onStop(this, iTMSPage);
    }

    @Override // com.taobao.themis.kernel.page.ITMSPage.LifeCycleListener
    public void onViewAppear(@NotNull ITMSPage iTMSPage) {
        ITMSPage.LifeCycleListener.DefaultImpls.onViewAppear(this, iTMSPage);
    }

    @Override // com.taobao.themis.kernel.page.ITMSPage.LifeCycleListener
    public void onViewDisappear(@NotNull ITMSPage iTMSPage) {
        ITMSPage.LifeCycleListener.DefaultImpls.onViewDisappear(this, iTMSPage);
    }

    @Override // com.taobao.themis.kernel.page.ITMSPage.LifeCycleListener
    public void onResume(@NotNull ITMSPage page) {
        Intrinsics.checkNotNullParameter(page, "page");
        if (preCheck(page)) {
            requestOrientation(page);
        }
    }

    @Override // com.taobao.themis.kernel.page.ITMSPage.LifeCycleListener
    public void onPause(@NotNull ITMSPage page) {
        ITMSPage topPage;
        Intrinsics.checkNotNullParameter(page, "page");
        if (!preCheck(page) || (topPage = page.getInstance().getPageManager().getTopPage()) == null || Intrinsics.areEqual(topPage, page)) {
            return;
        }
        requestOrientation(topPage);
    }

    public final void requestOrientation(ITMSPage iTMSPage) {
        int i = WhenMappings.$EnumSwitchMapping$0[PageExtKt.getOrientation(iTMSPage).ordinal()];
        if (i == 1) {
            iTMSPage.getInstance().getActivity().setRequestedOrientation(1);
        } else {
            if (i != 2) {
                return;
            }
            iTMSPage.getInstance().getActivity().setRequestedOrientation(0);
        }
    }

    public final boolean preCheck(ITMSPage iTMSPage) {
        if (iTMSPage.getExtension(ITabItemPageExtension.class) == null && iTMSPage.getInstance().getContainerType() != TMSContainerType.EMBEDDED) {
            return (TMSConfigUtils.enableFoldOrPadAutoRotation() && TMSCommonUtils.isPadOrFold(iTMSPage.getInstance().getActivity()) && !Intrinsics.areEqual(iTMSPage.getRenderType(), "FANVAS")) ? false : true;
        }
        return false;
    }
}
