package com.byazt.p527mr;

import android.graphics.Path;
import com.byazt.p401gx.C8084fo;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.mr.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AVPTS_DIFF_LIST, 63})
public class C8963a {

    /* JADX INFO: renamed from: vf */
    public final List<C8976ot> f39804vf = new ArrayList();

    /* JADX INFO: renamed from: vf */
    public void m41987vf(C8976ot c8976ot) {
        this.f39804vf.add(c8976ot);
    }

    /* JADX INFO: renamed from: vf */
    public void m41986vf(Path path) {
        for (int size = this.f39804vf.size() - 1; size >= 0; size--) {
            C8084fo.m36275vf(path, this.f39804vf.get(size));
        }
    }
}
