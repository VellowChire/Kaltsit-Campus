package com.byazt.p758wy;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.p265ar.C7046w;
import com.byazt.p265ar.C7047y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p797yu.DynamicLottieView;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 65, 1322})
public class DynamicLottie extends DynamicBaseWidgetImp {

    /* JADX INFO: renamed from: a */
    public C7047y f48271a;

    /* JADX INFO: renamed from: vf */
    public String f48272vf;

    public DynamicLottie(Context context, DynamicRootView dynamicRootView, C7047y c7047y, String str) {
        super(context, dynamicRootView, c7047y);
        this.f48272vf = str;
        this.f48271a = c7047y;
        DynamicLottieView lottieView = getLottieView();
        if (lottieView != null) {
            addView(lottieView, getWidgetLayoutParams());
        }
    }

    private DynamicLottieView getLottieView() {
        String strM27430x;
        C7047y c7047y = this.f48220ju;
        if (c7047y == null || c7047y.m27459fo() == null || this.f48231z == null || TextUtils.isEmpty(this.f48272vf)) {
            return null;
        }
        C7046w c7046wM27112i = this.f48220ju.m27459fo().m27112i();
        if (c7046wM27112i == null) {
            strM27430x = "";
        } else {
            strM27430x = c7046wM27112i.m27430x();
        }
        if (TextUtils.isEmpty(strM27430x)) {
            return null;
        }
        String str = this.f48272vf + "static/lotties/" + strM27430x + ".json";
        DynamicLottieView dynamicLottieView = new DynamicLottieView(this.f48231z);
        dynamicLottieView.setImageLottieTosPath(str);
        dynamicLottieView.m53607y();
        return dynamicLottieView;
    }
}
