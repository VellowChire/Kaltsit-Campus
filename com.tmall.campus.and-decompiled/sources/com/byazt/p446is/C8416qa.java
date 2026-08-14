package com.byazt.p446is;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.byazt.p265ar.C7043mj;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p758wy.DynamicBaseWidget;
import com.byazt.p797yu.SlideRightView;
import com.byazt.p823zt.C11201y;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.is.qa */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_GET_MASTER_CLOCK_BY_PTS, 50})
public class C8416qa implements InterfaceC8415mj {

    /* JADX INFO: renamed from: a */
    public Context f37035a;

    /* JADX INFO: renamed from: dt */
    public C7043mj f37036dt;

    /* JADX INFO: renamed from: t */
    public DynamicBaseWidget f37037t;

    /* JADX INFO: renamed from: vf */
    public SlideRightView f37038vf;

    public C8416qa(Context context, DynamicBaseWidget dynamicBaseWidget, C7043mj c7043mj) {
        this.f37035a = context;
        this.f37037t = dynamicBaseWidget;
        this.f37036dt = c7043mj;
        m38508dt();
    }

    /* JADX INFO: renamed from: dt */
    private void m38508dt() {
        this.f37038vf = new SlideRightView(this.f37035a);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, (int) C11201y.m54956vf(this.f37035a, 120.0f));
        layoutParams.gravity = 17;
        this.f37038vf.setLayoutParams(layoutParams);
        this.f37038vf.setClipChildren(false);
        this.f37038vf.setGuideText(this.f37036dt.m27151jr());
        DynamicBaseWidget dynamicBaseWidget = this.f37037t;
        if (dynamicBaseWidget != null) {
            this.f37038vf.setOnClickListener((View.OnClickListener) dynamicBaseWidget.getDynamicClickListener());
        }
    }

    @Override // com.byazt.p446is.InterfaceC8415mj
    /* JADX INFO: renamed from: vf */
    public void mo38492vf() {
        SlideRightView slideRightView = this.f37038vf;
        if (slideRightView != null) {
            slideRightView.m53697vf();
        }
    }

    @Override // com.byazt.p446is.InterfaceC8415mj
    /* JADX INFO: renamed from: a */
    public void mo38489a() {
        SlideRightView slideRightView = this.f37038vf;
        if (slideRightView != null) {
            slideRightView.m53696a();
        }
    }

    @Override // com.byazt.p446is.InterfaceC8415mj
    /* JADX INFO: renamed from: t */
    public ViewGroup mo38491t() {
        return this.f37038vf;
    }
}
