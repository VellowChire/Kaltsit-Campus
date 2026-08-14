package com.byazt.opg;

import android.content.Context;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p716vd.InterfaceC10317a;
import com.byazt.p716vd.InterfaceC10318vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SET_AVPH_VIDEO_PROBESIZE, 1454})
public class TTLottieVideoContainer extends FrameLayout implements InterfaceC10317a {

    /* JADX INFO: renamed from: vf */
    public InterfaceC10317a.vf f41334vf;

    public SurfaceHolder getHolder() {
        return null;
    }

    @Override // com.byazt.p716vd.InterfaceC10317a
    public View getView() {
        return this;
    }

    @Override // com.byazt.p716vd.InterfaceC10317a
    /* JADX INFO: renamed from: vf */
    public void mo44079vf(InterfaceC10318vf interfaceC10318vf) {
    }

    public TTLottieVideoContainer(Context context) {
        super(context);
    }

    @Override // com.byazt.p716vd.InterfaceC10317a
    /* JADX INFO: renamed from: vf */
    public void mo44078vf(int i, int i2) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = i2;
        layoutParams.width = i;
        setLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
    }

    public void setWindowVisibilityChangedListener(InterfaceC10317a.vf vfVar) {
        this.f41334vf = vfVar;
    }
}
