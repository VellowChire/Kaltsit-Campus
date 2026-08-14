package com.byazt.p758wy;

import android.content.Context;
import android.view.View;
import com.byazt.p265ar.C7047y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 65, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_CODEC_ID})
public class DynamicSplitLineView extends DynamicBaseWidgetImp {
    public DynamicSplitLineView(Context context, DynamicRootView dynamicRootView, C7047y c7047y) {
        super(context, dynamicRootView, c7047y);
        View view = new View(context);
        this.f48222lg = view;
        addView(view, getWidgetLayoutParams());
    }

    @Override // com.byazt.p758wy.DynamicBaseWidgetImp, com.byazt.p758wy.InterfaceC10624dt
    /* JADX INFO: renamed from: y */
    public boolean mo51708y() {
        super.mo51708y();
        this.f48222lg.setBackgroundColor(this.f48221l.m27193yz());
        return true;
    }
}
