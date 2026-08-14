package com.byazt.p598pz;

import android.content.Context;
import com.byazt.p265ar.C7047y;
import com.byazt.p395gq.C8046dt;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p758wy.DynamicBaseInternalScrollWidgetImp;
import com.byazt.p758wy.DynamicBaseScrollWidgetImp;
import com.byazt.p758wy.DynamicBaseWidget;
import com.byazt.p758wy.DynamicBaseWidgetImp;
import com.byazt.p758wy.DynamicButton;
import com.byazt.p758wy.DynamicClose;
import com.byazt.p758wy.DynamicDislike;
import com.byazt.p758wy.DynamicDislikeFeedBack;
import com.byazt.p758wy.DynamicImageFlipSlide;
import com.byazt.p758wy.DynamicImageView;
import com.byazt.p758wy.DynamicLeisureWidget;
import com.byazt.p758wy.DynamicLogoAd;
import com.byazt.p758wy.DynamicLogoUnion;
import com.byazt.p758wy.DynamicLottie;
import com.byazt.p758wy.DynamicMutedView;
import com.byazt.p758wy.DynamicPrivacyView;
import com.byazt.p758wy.DynamicRoot;
import com.byazt.p758wy.DynamicRootView;
import com.byazt.p758wy.DynamicSkipCountDown;
import com.byazt.p758wy.DynamicSkipCountDownBtn;
import com.byazt.p758wy.DynamicSkipCountDownContainer;
import com.byazt.p758wy.DynamicSplitLineView;
import com.byazt.p758wy.DynamicStarView;
import com.byazt.p758wy.DynamicTextView;
import com.byazt.p758wy.DynamicTimeOuter;
import com.byazt.p758wy.DynamicTimeOuterContainerWidgetImp;
import com.byazt.p758wy.DynamicTimeOuterRewardFullSkip;
import com.byazt.p758wy.DynamicTimeOuterSkip;
import com.byazt.p758wy.DynamicUnKnowView;
import com.byazt.p758wy.DynamicVerticalScrollWidgetImp;
import com.byazt.p758wy.DynamicVideoView;
import com.byazt.p762xc.C10653ju;

/* JADX INFO: renamed from: com.byazt.pz.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 302, 63})
public class C9540a {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0111  */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static DynamicBaseWidget m45733vf(Context context, DynamicRootView dynamicRootView, C7047y c7047y) {
        DynamicBaseWidget dynamicUnKnowView = null;
        if (context != null && dynamicRootView != null && c7047y != null && c7047y.m27459fo() != null) {
            switch (c7047y.m27459fo().m27116vf()) {
                case -1:
                    dynamicUnKnowView = new DynamicUnKnowView(context, dynamicRootView, c7047y);
                    if (dynamicUnKnowView != null && dynamicRootView.getRenderRequest() != null) {
                        dynamicUnKnowView.setCanUseSensor(dynamicRootView.getRenderRequest().m51998g());
                    }
                    break;
                case 0:
                    dynamicUnKnowView = new DynamicTextView(context, dynamicRootView, c7047y);
                    if (dynamicUnKnowView != null) {
                        dynamicUnKnowView.setCanUseSensor(dynamicRootView.getRenderRequest().m51998g());
                    }
                    break;
                case 1:
                    dynamicUnKnowView = new DynamicImageView(context, dynamicRootView, c7047y);
                    if (dynamicUnKnowView != null) {
                    }
                    break;
                case 2:
                    dynamicUnKnowView = new DynamicButton(context, dynamicRootView, c7047y);
                    if (dynamicUnKnowView != null) {
                    }
                    break;
                case 3:
                    dynamicUnKnowView = new DynamicDislike(context, dynamicRootView, c7047y);
                    if (dynamicUnKnowView != null) {
                    }
                    break;
                case 4:
                    dynamicUnKnowView = new DynamicLogoAd(context, dynamicRootView, c7047y);
                    if (dynamicUnKnowView != null) {
                    }
                    break;
                case 5:
                    dynamicUnKnowView = new DynamicLogoUnion(context, dynamicRootView, c7047y);
                    if (dynamicUnKnowView != null) {
                    }
                    break;
                case 6:
                case 9:
                case 17:
                    dynamicUnKnowView = new DynamicBaseWidgetImp(context, dynamicRootView, c7047y);
                    if (dynamicUnKnowView != null) {
                    }
                    break;
                case 7:
                    dynamicUnKnowView = new DynamicVideoView(context, dynamicRootView, c7047y);
                    if (dynamicUnKnowView != null) {
                    }
                    break;
                case 8:
                    dynamicUnKnowView = new DynamicRoot(context, dynamicRootView, c7047y);
                    if (dynamicUnKnowView != null) {
                    }
                    break;
                case 10:
                    dynamicUnKnowView = new DynamicMutedView(context, dynamicRootView, c7047y);
                    if (dynamicUnKnowView != null) {
                    }
                    break;
                case 11:
                    dynamicUnKnowView = new DynamicStarView(context, dynamicRootView, c7047y);
                    if (dynamicUnKnowView != null) {
                    }
                    break;
                case 12:
                    dynamicUnKnowView = new DynamicDislikeFeedBack(context, dynamicRootView, c7047y);
                    if (dynamicUnKnowView != null) {
                    }
                    break;
                case 13:
                    dynamicUnKnowView = new DynamicTimeOuter(context, dynamicRootView, c7047y);
                    if (dynamicUnKnowView != null) {
                    }
                    break;
                case 14:
                    dynamicUnKnowView = new DynamicTimeOuterContainerWidgetImp(context, dynamicRootView, c7047y);
                    if (dynamicUnKnowView != null) {
                    }
                    break;
                case 15:
                    if (C8046dt.m36050vf()) {
                        dynamicUnKnowView = new DynamicTimeOuterRewardFullSkip(context, dynamicRootView, c7047y);
                    } else {
                        dynamicUnKnowView = new DynamicTimeOuterSkip(context, dynamicRootView, c7047y);
                    }
                    if (dynamicUnKnowView != null) {
                    }
                    break;
                case 16:
                    dynamicUnKnowView = new DynamicImageView(context, dynamicRootView, c7047y);
                    if (dynamicUnKnowView != null) {
                    }
                    break;
                case 18:
                    dynamicUnKnowView = new DynamicSplitLineView(context, dynamicRootView, c7047y);
                    if (dynamicUnKnowView != null) {
                    }
                    break;
                case 19:
                    dynamicUnKnowView = new DynamicSkipCountDownContainer(context, dynamicRootView, c7047y);
                    if (dynamicUnKnowView != null) {
                    }
                    break;
                case 20:
                    dynamicUnKnowView = new DynamicSkipCountDown(context, dynamicRootView, c7047y);
                    if (dynamicUnKnowView != null) {
                    }
                    break;
                case 21:
                    dynamicUnKnowView = new DynamicSkipCountDownBtn(context, dynamicRootView, c7047y);
                    if (dynamicUnKnowView != null) {
                    }
                    break;
                case 22:
                    dynamicUnKnowView = new DynamicClose(context, dynamicRootView, c7047y);
                    if (dynamicUnKnowView != null) {
                    }
                    break;
                case 23:
                    dynamicUnKnowView = new DynamicPrivacyView(context, dynamicRootView, c7047y);
                    if (dynamicUnKnowView != null) {
                    }
                    break;
                case 24:
                    dynamicUnKnowView = new DynamicBaseScrollWidgetImp(context, dynamicRootView, c7047y);
                    if (dynamicUnKnowView != null) {
                    }
                    break;
                case 25:
                    dynamicUnKnowView = new DynamicLeisureWidget(context, dynamicRootView, c7047y);
                    if (dynamicUnKnowView != null) {
                    }
                    break;
                case 26:
                    if ("vertical".equals(c7047y.m27459fo().m27112i().m27408vc())) {
                        dynamicUnKnowView = new DynamicVerticalScrollWidgetImp(context, dynamicRootView, c7047y);
                    } else {
                        dynamicUnKnowView = new DynamicBaseInternalScrollWidgetImp(context, dynamicRootView, c7047y);
                    }
                    if (dynamicUnKnowView != null) {
                    }
                    break;
                case 27:
                    dynamicUnKnowView = new DynamicTimeOuterSkip(context, dynamicRootView, c7047y);
                    if (dynamicUnKnowView != null) {
                    }
                    break;
                case 28:
                    if (C8046dt.m36050vf()) {
                        C10653ju renderRequest = dynamicRootView.getRenderRequest();
                        if (renderRequest == null) {
                            return null;
                        }
                        dynamicUnKnowView = new DynamicLottie(context, dynamicRootView, c7047y, renderRequest.m52017ww());
                    }
                    if (dynamicUnKnowView != null) {
                    }
                    break;
                case 29:
                    dynamicUnKnowView = new DynamicImageFlipSlide(context, dynamicRootView, c7047y);
                    if (dynamicUnKnowView != null) {
                    }
                    break;
                default:
                    if (dynamicUnKnowView != null) {
                    }
                    break;
            }
        }
        return dynamicUnKnowView;
    }
}
