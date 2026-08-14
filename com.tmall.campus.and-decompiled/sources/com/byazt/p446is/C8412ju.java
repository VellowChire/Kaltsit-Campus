package com.byazt.p446is;

import android.content.Context;
import android.widget.FrameLayout;
import com.byazt.p265ar.C7043mj;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p758wy.DynamicBaseWidget;
import com.byazt.p797yu.PressInteractView;
import com.byazt.p823zt.C11201y;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.is.ju */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_GET_MASTER_CLOCK_BY_PTS, 3})
public class C8412ju implements InterfaceC8415mj<PressInteractView> {

    /* JADX INFO: renamed from: vf */
    public PressInteractView f37033vf;

    public C8412ju(Context context, DynamicBaseWidget dynamicBaseWidget, C7043mj c7043mj) {
        this.f37033vf = new PressInteractView(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) C11201y.m54956vf(context, 180.0f), (int) C11201y.m54956vf(context, 180.0f));
        layoutParams.gravity = 17;
        layoutParams.leftMargin = (int) C11201y.m54956vf(context, 20.0f);
        this.f37033vf.setLayoutParams(layoutParams);
        this.f37033vf.setGuideText(c7043mj.m27151jr());
    }

    @Override // com.byazt.p446is.InterfaceC8415mj
    /* JADX INFO: renamed from: vf */
    public void mo38492vf() {
        this.f37033vf.m53675vf();
    }

    @Override // com.byazt.p446is.InterfaceC8415mj
    /* JADX INFO: renamed from: a */
    public void mo38489a() {
        this.f37033vf.m53674a();
    }

    @Override // com.byazt.p446is.InterfaceC8415mj
    /* JADX INFO: renamed from: dt, reason: merged with bridge method [inline-methods] */
    public PressInteractView mo38491t() {
        return this.f37033vf;
    }
}
