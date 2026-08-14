package com.byazt.p496lb;

import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.view.View;
import com.byazt.p265ar.C7045vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p823zt.C11198t;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.lb.l */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 75, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CHLO_COUNT})
public class C8772l extends AbstractC8766dt {
    public C8772l(View view, C7045vf c7045vf) {
        super(view, c7045vf);
    }

    @Override // com.byazt.p496lb.AbstractC8766dt
    @SuppressLint({"ObjectAnimatorBinding"})
    /* JADX INFO: renamed from: vf */
    public List<ObjectAnimator> mo40758vf() {
        int i;
        int i2;
        this.f38890t.setTag(2097610711, Integer.valueOf(this.f38888a.m27205dt()));
        View view = this.f38890t;
        if (view == null || !C11198t.m54938vf(view.getContext())) {
            i = 0;
            i2 = 1;
        } else {
            i2 = 0;
            i = 1;
        }
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.f38890t, "shineValue", i, i2).setDuration((int) (this.f38888a.m27209fo() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(m40757vf(duration));
        return arrayList;
    }
}
