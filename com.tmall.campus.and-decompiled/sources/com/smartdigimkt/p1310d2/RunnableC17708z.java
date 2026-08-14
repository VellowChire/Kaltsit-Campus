package com.smartdigimkt.p1310d2;

import android.text.TextUtils;
import android.view.View;
import android.widget.RelativeLayout;
import com.smartdigimkt.p1419v.AbstractC19080z;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.BaseG2CV2View;
import com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.ChopOnceG2CV2View;
import com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.FingerG2CV2View;
import com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.FingerNewG2CV2View;
import com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.FingerSlideUpG2CV2View;
import com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.FullOrientationG2CV2View;
import com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.GestureG2CV2View;
import com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.GestureNewG2CV2View;
import com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.HintTextG2CV2View;
import com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.JumpConfirmG2CV2View;
import com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.LuckyBagG2CV2View;
import com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.PicVerifyG2CV2View;
import com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.PuzzleV2G2CV2View;
import com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.QuestionDialogG2CV2View;

/* JADX INFO: renamed from: com.smartdigimkt.d2.z */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC17708z implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f65561a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C17663e0 f65562b;

    public RunnableC17708z(C17663e0 c17663e0, int i) {
        this.f65562b = c17663e0;
        this.f65561a = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BaseG2CV2View baseG2CV2View;
        BaseG2CV2View baseG2CV2View2;
        C17663e0 c17663e0 = this.f65562b;
        if (c17663e0.f65500i == null) {
            int i = c17663e0.f65498g;
            int i2 = 502;
            switch (i) {
                case 1:
                    GestureG2CV2View gestureG2CV2View = new GestureG2CV2View(c17663e0.f65492a);
                    gestureG2CV2View.setLayoutParams(c17663e0.m76613a(i));
                    gestureG2CV2View.setVerticalLandscape(c17663e0.f65496e == null);
                    baseG2CV2View2 = gestureG2CV2View;
                    break;
                case 2:
                    PicVerifyG2CV2View picVerifyG2CV2View = new PicVerifyG2CV2View(c17663e0.f65492a);
                    picVerifyG2CV2View.loadImage(c17663e0.f65493b.f66774f);
                    picVerifyG2CV2View.setLayoutParams(c17663e0.m76613a(i));
                    baseG2CV2View2 = picVerifyG2CV2View;
                    break;
                case 3:
                    QuestionDialogG2CV2View questionDialogG2CV2View = new QuestionDialogG2CV2View(c17663e0.f65492a);
                    questionDialogG2CV2View.setLayoutParams(c17663e0.m76613a(i));
                    questionDialogG2CV2View.setQuestionAnswer(!TextUtils.isEmpty(c17663e0.f65493b.f66769c) ? c17663e0.f65493b.f66769c : !TextUtils.isEmpty(c17663e0.f65493b.f66771d) ? c17663e0.f65493b.f66771d : "", c17663e0.f65504m);
                    baseG2CV2View2 = questionDialogG2CV2View;
                    break;
                case 4:
                    HintTextG2CV2View hintTextG2CV2View = new HintTextG2CV2View(c17663e0.f65492a);
                    hintTextG2CV2View.setLayoutParams(c17663e0.m76613a(i));
                    baseG2CV2View2 = hintTextG2CV2View;
                    break;
                case 5:
                    JumpConfirmG2CV2View jumpConfirmG2CV2View = new JumpConfirmG2CV2View(c17663e0.f65492a);
                    jumpConfirmG2CV2View.setLayoutParams(c17663e0.m76613a(i));
                    baseG2CV2View2 = jumpConfirmG2CV2View;
                    break;
                case 6:
                    FingerG2CV2View fingerG2CV2View = new FingerG2CV2View(c17663e0.f65492a);
                    switch (c17663e0.f65497f) {
                        case 1:
                        default:
                            i2 = 501;
                            break;
                        case 2:
                            if (c17663e0.f65496e == null) {
                                i2 = 503;
                            }
                            break;
                        case 3:
                            i2 = 507;
                            break;
                        case 4:
                            c17663e0.f65495d.post(new RunnableC17651a0(c17663e0, fingerG2CV2View));
                            i2 = 505;
                            break;
                        case 5:
                        case 6:
                            i2 = 504;
                            break;
                    }
                    fingerG2CV2View.setFingerViewMode(i2);
                    fingerG2CV2View.setLayoutParams(c17663e0.m76613a(i));
                    baseG2CV2View = fingerG2CV2View;
                    baseG2CV2View2 = baseG2CV2View;
                    break;
                case 7:
                    FullOrientationG2CV2View fullOrientationG2CV2View = new FullOrientationG2CV2View(c17663e0.f65492a);
                    switch (c17663e0.f65497f) {
                        case 1:
                        default:
                            i2 = 501;
                            break;
                        case 2:
                            break;
                        case 3:
                            i2 = 507;
                            break;
                        case 4:
                            c17663e0.f65495d.post(new RunnableC17654b0(c17663e0, fullOrientationG2CV2View));
                            i2 = 505;
                            break;
                        case 5:
                        case 6:
                            c17663e0.f65495d.post(new RunnableC17654b0(c17663e0, fullOrientationG2CV2View));
                            i2 = 504;
                            break;
                    }
                    fullOrientationG2CV2View.setViewMode(i2);
                    fullOrientationG2CV2View.setLayoutParams(c17663e0.m76613a(i));
                    baseG2CV2View = fullOrientationG2CV2View;
                    baseG2CV2View2 = baseG2CV2View;
                    break;
                case 8:
                    LuckyBagG2CV2View luckyBagG2CV2View = new LuckyBagG2CV2View(c17663e0.f65492a);
                    luckyBagG2CV2View.setLayoutParams(c17663e0.m76613a(i));
                    baseG2CV2View2 = luckyBagG2CV2View;
                    break;
                case 9:
                    ChopOnceG2CV2View chopOnceG2CV2View = new ChopOnceG2CV2View(c17663e0.f65492a);
                    chopOnceG2CV2View.setLayoutParams(c17663e0.m76613a(i));
                    baseG2CV2View2 = chopOnceG2CV2View;
                    break;
                case 10:
                    PuzzleV2G2CV2View puzzleV2G2CV2View = new PuzzleV2G2CV2View(c17663e0.f65492a);
                    puzzleV2G2CV2View.setLayoutParams(c17663e0.m76613a(i));
                    baseG2CV2View2 = puzzleV2G2CV2View;
                    break;
                case 11:
                    GestureNewG2CV2View gestureNewG2CV2View = new GestureNewG2CV2View(c17663e0.f65492a);
                    gestureNewG2CV2View.setLayoutParams(c17663e0.m76613a(i));
                    baseG2CV2View2 = gestureNewG2CV2View;
                    break;
                case 12:
                    FingerNewG2CV2View fingerNewG2CV2View = new FingerNewG2CV2View(c17663e0.f65492a);
                    fingerNewG2CV2View.setLayoutParams(c17663e0.m76613a(i));
                    baseG2CV2View2 = fingerNewG2CV2View;
                    break;
                case 13:
                    FingerSlideUpG2CV2View fingerSlideUpG2CV2View = new FingerSlideUpG2CV2View(c17663e0.f65492a);
                    fingerSlideUpG2CV2View.setLayoutParams(c17663e0.m76613a(i));
                    baseG2CV2View2 = fingerSlideUpG2CV2View;
                    if (c17663e0.f65497f == 2) {
                        baseG2CV2View2 = fingerSlideUpG2CV2View;
                        if (!AbstractC19080z.m77988a(c17663e0.f65493b)) {
                            fingerSlideUpG2CV2View.updateIsEmptyHalfInterLayout();
                            baseG2CV2View2 = fingerSlideUpG2CV2View;
                        }
                    }
                    break;
                default:
                    baseG2CV2View2 = null;
                    break;
            }
            int i3 = c17663e0.f65497f;
            if (i3 == 5 || i3 == 6) {
                baseG2CV2View2.setVisibility(4);
                c17663e0.f65495d.post(new RunnableC17657c0(c17663e0, i, baseG2CV2View2));
            }
            c17663e0.f65500i = baseG2CV2View2;
            C17663e0 c17663e02 = this.f65562b;
            if (c17663e02.f65500i != null) {
                c17663e02.f65510s = System.currentTimeMillis();
                C17663e0 c17663e03 = this.f65562b;
                c17663e03.f65500i.init(c17663e03.f65503l, this.f65561a, c17663e03.f65505n, c17663e03.f65506o, c17663e03.f65499h);
                C17663e0 c17663e04 = this.f65562b;
                RelativeLayout relativeLayout = c17663e04.f65495d;
                if (relativeLayout != null) {
                    relativeLayout.addView(c17663e04.f65500i);
                }
                C17663e0 c17663e05 = this.f65562b;
                int i4 = c17663e05.f65498g;
                if (i4 == 3 || i4 == 4 || i4 == 6 || i4 == 13) {
                    View view = c17663e05.f65496e;
                    if (view != null) {
                        if (i4 == 13) {
                            view.setBackgroundResource(AbstractC19247k.m78322a(c17663e05.f65492a, "myoffer_mask_half_shadow_bg", "drawable"));
                        }
                        c17663e05.f65496e.setVisibility(0);
                    }
                } else {
                    View view2 = c17663e05.f65496e;
                    if (view2 != null) {
                        view2.setVisibility(8);
                    }
                }
            }
        }
        this.f65562b.f65500i.resumeAnimPlay();
    }
}
