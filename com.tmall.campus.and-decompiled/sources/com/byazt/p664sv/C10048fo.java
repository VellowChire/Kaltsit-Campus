package com.byazt.p664sv;

import android.view.View;
import com.byazt.p664sv.RecyclerView;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.sv.fo */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEODECODER_FPS, 88})
public class C10048fo {
    /* JADX INFO: renamed from: vf */
    public static int m48834vf(RecyclerView.C10024c c10024c, AbstractC10058y abstractC10058y, View view, View view2, RecyclerView.AbstractC10029g abstractC10029g, boolean z, boolean z2) {
        if (abstractC10029g.m48594tn() == 0 || c10024c.m48508dt() == 0 || view == null || view2 == null) {
            return 0;
        }
        int iMax = z2 ? Math.max(0, (c10024c.m48508dt() - Math.max(abstractC10029g.m48551dt(view), abstractC10029g.m48551dt(view2))) - 1) : Math.max(0, Math.min(abstractC10029g.m48551dt(view), abstractC10029g.m48551dt(view2)));
        if (z) {
            return Math.round((iMax * (Math.abs(abstractC10058y.mo48998a(view2) - abstractC10058y.mo49006vf(view)) / (Math.abs(abstractC10029g.m48551dt(view) - abstractC10029g.m48551dt(view2)) + 1))) + (abstractC10058y.mo49004t() - abstractC10058y.mo49006vf(view)));
        }
        return iMax;
    }

    /* JADX INFO: renamed from: vf */
    public static int m48833vf(RecyclerView.C10024c c10024c, AbstractC10058y abstractC10058y, View view, View view2, RecyclerView.AbstractC10029g abstractC10029g, boolean z) {
        if (abstractC10029g.m48594tn() == 0 || c10024c.m48508dt() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return Math.abs(abstractC10029g.m48551dt(view) - abstractC10029g.m48551dt(view2)) + 1;
        }
        return Math.min(abstractC10058y.mo49009w(), abstractC10058y.mo48998a(view2) - abstractC10058y.mo49006vf(view));
    }

    /* JADX INFO: renamed from: a */
    public static int m48832a(RecyclerView.C10024c c10024c, AbstractC10058y abstractC10058y, View view, View view2, RecyclerView.AbstractC10029g abstractC10029g, boolean z) {
        if (abstractC10029g.m48594tn() == 0 || c10024c.m48508dt() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return c10024c.m48508dt();
        }
        return (int) (((abstractC10058y.mo48998a(view2) - abstractC10058y.mo49006vf(view)) / (Math.abs(abstractC10029g.m48551dt(view) - abstractC10029g.m48551dt(view2)) + 1)) * c10024c.m48508dt());
    }
}
