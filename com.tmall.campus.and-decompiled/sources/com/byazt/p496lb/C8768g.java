package com.byazt.p496lb;

import android.animation.ObjectAnimator;
import android.view.View;
import androidx.constraintlayout.motion.widget.Key;
import com.byazt.p265ar.C7045vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.lb.g */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 75, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS})
public class C8768g extends AbstractC8766dt {
    public C8768g(View view, C7045vf c7045vf) {
        super(view, c7045vf);
    }

    @Override // com.byazt.p496lb.AbstractC8766dt
    /* JADX INFO: renamed from: vf */
    public List<ObjectAnimator> mo40758vf() {
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.f38890t, Key.ROTATION, 0.0f, 360.0f).setDuration((int) (this.f38888a.m27209fo() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(m40757vf(duration));
        return arrayList;
    }
}
