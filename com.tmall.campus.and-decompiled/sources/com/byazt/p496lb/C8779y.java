package com.byazt.p496lb;

import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.view.View;
import android.view.ViewGroup;
import com.byazt.p265ar.C7045vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.lb.y */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 75, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public class C8779y extends AbstractC8766dt {
    public C8779y(View view, C7045vf c7045vf) {
        super(view, c7045vf);
    }

    @Override // com.byazt.p496lb.AbstractC8766dt
    @SuppressLint({"ObjectAnimatorBinding"})
    /* JADX INFO: renamed from: vf */
    public List<ObjectAnimator> mo40758vf() {
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.f38890t, "rippleValue", 0.0f, 1.0f).setDuration((int) (this.f38888a.m27209fo() * 1000.0d));
        ((ViewGroup) this.f38890t.getParent()).setClipChildren(false);
        ((ViewGroup) this.f38890t.getParent().getParent()).setClipChildren(false);
        ((ViewGroup) this.f38890t.getParent().getParent().getParent()).setClipChildren(false);
        this.f38890t.setTag(2097610712, this.f38888a.m27238y());
        ArrayList arrayList = new ArrayList();
        arrayList.add(m40757vf(duration));
        return arrayList;
    }
}
