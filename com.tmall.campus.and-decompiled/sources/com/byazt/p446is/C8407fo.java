package com.byazt.p446is;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.byazt.p265ar.C7043mj;
import com.byazt.p395gq.C8046dt;
import com.byazt.p505ln.C8822n;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p758wy.DynamicBaseWidget;
import com.byazt.p797yu.DynamicLottieView;
import com.byazt.p823zt.C11201y;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: renamed from: com.byazt.is.fo */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_GET_MASTER_CLOCK_BY_PTS, 88})
public class C8407fo implements InterfaceC8415mj<ViewGroup> {

    /* JADX INFO: renamed from: a */
    public final FrameLayout f37020a;

    /* JADX INFO: renamed from: vf */
    public final DynamicLottieView f37021vf;

    public C8407fo(Context context, DynamicBaseWidget dynamicBaseWidget, C7043mj c7043mj, String str, String str2) {
        int iM27175sh;
        DynamicLottieView dynamicLottieView = new DynamicLottieView(context);
        this.f37021vf = dynamicLottieView;
        dynamicLottieView.setAnimationsLoop(true);
        dynamicLottieView.setOnlyLoadNetImage(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.f37020a = frameLayout;
        frameLayout.addView(dynamicLottieView, new FrameLayout.LayoutParams(-2, -2));
        double dM27134dg = c7043mj.m27134dg();
        dM27134dg = dM27134dg == 0.0d ? 1.0d : dM27134dg;
        double dM27157ls = c7043mj.m27157ls();
        double d = dM27157ls != 0.0d ? dM27157ls : 1.0d;
        if (AgooConstants.REPORT_NOT_ENCRYPT.equals(str2)) {
            dynamicLottieView.setImageLottieTosPath(TextUtils.isEmpty(str) ? "https://sf3-fe-tos.pglstatp-toutiao.com/obj/csj-sdk-static/csj_assets/swiper_up_star.json" : str);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, (int) C11201y.m54956vf(context, 250.0f));
            layoutParams.gravity = 81;
            layoutParams.bottomMargin = (int) C11201y.m54956vf(context, 120.0f);
            frameLayout.setLayoutParams(layoutParams);
            return;
        }
        if ("20".equals(str2)) {
            dynamicLottieView.setImageLottieTosPath(TextUtils.isEmpty(str) ? "https://sf3-fe-tos.pglstatp-toutiao.com/obj/csj-sdk-static/csj_assets/brush_mask.json" : str);
            m38496vf(context, frameLayout, c7043mj);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
            layoutParams2.gravity = 81;
            if (c7043mj.m27175sh() > 0) {
                iM27175sh = c7043mj.m27175sh();
            } else {
                iM27175sh = C8046dt.m36050vf() ? 0 : 120;
            }
            layoutParams2.bottomMargin = (int) C11201y.m54956vf(context, iM27175sh);
            frameLayout.setLayoutParams(layoutParams2);
            frameLayout.setClipChildren(false);
            return;
        }
        dynamicLottieView.setImageLottieTosPath(str);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams((int) (((double) dynamicBaseWidget.getDynamicWidth()) * 0.32d * dM27134dg), (int) (((double) dynamicBaseWidget.getDynamicWidth()) * 0.32d * d));
        layoutParams3.gravity = 17;
        frameLayout.setLayoutParams(layoutParams3);
    }

    /* JADX INFO: renamed from: vf */
    private void m38496vf(Context context, FrameLayout frameLayout, C7043mj c7043mj) {
        LinearLayout linearLayout = new LinearLayout(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        layoutParams.setMargins(0, -C8822n.m41060vf(context, 5.0f), 0, 0);
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        textView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        textView.setText("滑动或者点击擦亮");
        textView.setTextColor(-1);
        textView.setTextSize(2, 20.0f);
        TextView textView2 = new TextView(context);
        textView2.setId(2097610738);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.setMargins(0, C8822n.m41060vf(context, 5.0f), 0, 0);
        textView2.setLayoutParams(layoutParams2);
        textView2.setText("跳转详情页或第三方应用");
        if (c7043mj != null && !TextUtils.isEmpty(c7043mj.m27151jr())) {
            textView2.setText(c7043mj.m27151jr());
        }
        textView2.setTextColor(-1);
        textView2.setTextSize(2, 14.0f);
        linearLayout.addView(textView);
        linearLayout.addView(textView2);
        frameLayout.addView(linearLayout);
    }

    @Override // com.byazt.p446is.InterfaceC8415mj
    /* JADX INFO: renamed from: vf */
    public void mo38492vf() {
        DynamicLottieView dynamicLottieView = this.f37021vf;
        if (dynamicLottieView != null) {
            dynamicLottieView.m53607y();
        }
    }

    @Override // com.byazt.p446is.InterfaceC8415mj
    /* JADX INFO: renamed from: a */
    public void mo38489a() {
        try {
            this.f37021vf.m37929mj();
            ViewParent parent = this.f37020a.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f37020a);
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.byazt.p446is.InterfaceC8415mj
    /* JADX INFO: renamed from: t */
    public ViewGroup mo38491t() {
        return this.f37020a;
    }
}
