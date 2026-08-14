package com.byazt.p446is;

import android.content.Context;
import android.widget.FrameLayout;
import com.byazt.p265ar.C7043mj;
import com.byazt.p395gq.C8046dt;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p758wy.DynamicBaseWidget;
import com.byazt.p797yu.DynamicUnlockView;
import com.byazt.p823zt.C11201y;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.is.jq */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_GET_MASTER_CLOCK_BY_PTS, 181})
public class C8411jq implements InterfaceC8415mj<DynamicUnlockView> {

    /* JADX INFO: renamed from: vf */
    public final DynamicUnlockView f37032vf;

    public C8411jq(Context context, DynamicBaseWidget dynamicBaseWidget, C7043mj c7043mj) {
        int iM27175sh;
        DynamicUnlockView dynamicUnlockView = new DynamicUnlockView(context);
        this.f37032vf = dynamicUnlockView;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 81;
        if (c7043mj.m27175sh() > 0) {
            iM27175sh = c7043mj.m27175sh();
        } else {
            iM27175sh = C8046dt.m36050vf() ? 0 : 120;
        }
        layoutParams.bottomMargin = (int) C11201y.m54956vf(context, iM27175sh);
        dynamicUnlockView.setLayoutParams(layoutParams);
        dynamicUnlockView.setClipChildren(false);
        dynamicUnlockView.setText(c7043mj.m27151jr());
    }

    @Override // com.byazt.p446is.InterfaceC8415mj
    /* JADX INFO: renamed from: vf */
    public void mo38492vf() {
        DynamicUnlockView dynamicUnlockView = this.f37032vf;
        if (dynamicUnlockView != null) {
            dynamicUnlockView.m53613vf();
        }
    }

    @Override // com.byazt.p446is.InterfaceC8415mj
    /* JADX INFO: renamed from: a */
    public void mo38489a() {
        DynamicUnlockView dynamicUnlockView = this.f37032vf;
        if (dynamicUnlockView != null) {
            dynamicUnlockView.m53612a();
        }
    }

    @Override // com.byazt.p446is.InterfaceC8415mj
    /* JADX INFO: renamed from: dt, reason: merged with bridge method [inline-methods] */
    public DynamicUnlockView mo38491t() {
        return this.f37032vf;
    }
}
