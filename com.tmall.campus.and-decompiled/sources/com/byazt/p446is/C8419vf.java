package com.byazt.p446is;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.byazt.p265ar.C7043mj;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p758wy.DynamicBaseWidget;
import com.byazt.p797yu.BluePressInteractView;
import com.byazt.p823zt.C11201y;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.is.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_GET_MASTER_CLOCK_BY_PTS, 16})
public class C8419vf implements InterfaceC8415mj {

    /* JADX INFO: renamed from: vf */
    public BluePressInteractView f37051vf;

    public C8419vf(Context context, DynamicBaseWidget dynamicBaseWidget, C7043mj c7043mj) {
        double dM27134dg = c7043mj.m27134dg();
        dM27134dg = dM27134dg == 0.0d ? 1.0d : dM27134dg;
        double dM27157ls = c7043mj.m27157ls();
        double d = dM27157ls != 0.0d ? dM27157ls : 1.0d;
        int dynamicWidth = (int) (((double) dynamicBaseWidget.getDynamicWidth()) * 0.32d * dM27134dg);
        int dynamicWidth2 = (int) (((double) dynamicBaseWidget.getDynamicWidth()) * 0.32d * d);
        this.f37051vf = new BluePressInteractView(context, dynamicWidth, dynamicWidth2);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(dynamicWidth, dynamicWidth2);
        layoutParams.gravity = 17;
        layoutParams.topMargin = (int) C11201y.m54956vf(context, c7043mj.m27189xp() - 7);
        layoutParams.leftMargin = (int) C11201y.m54956vf(context, c7043mj.m27177tc() - 3);
        this.f37051vf.setLayoutParams(layoutParams);
    }

    @Override // com.byazt.p446is.InterfaceC8415mj
    /* JADX INFO: renamed from: vf */
    public void mo38492vf() {
        this.f37051vf.m53576vf();
    }

    @Override // com.byazt.p446is.InterfaceC8415mj
    /* JADX INFO: renamed from: a */
    public void mo38489a() {
        this.f37051vf.m53575a();
    }

    @Override // com.byazt.p446is.InterfaceC8415mj
    /* JADX INFO: renamed from: t */
    public ViewGroup mo38491t() {
        return this.f37051vf;
    }
}
