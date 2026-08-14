package com.byazt.p527mr;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import com.byazt.p320dd.AbstractC7487t;
import com.byazt.p433if.C8318y;
import com.byazt.p448iu.C8436jq;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p764xe.AbstractC10688vf;
import com.byazt.p764xe.C10675a;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.mr.c */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AVPTS_DIFF_LIST, 527})
public class C8964c extends AbstractC8980vf {

    /* JADX INFO: renamed from: dt */
    public final AbstractC7487t f39805dt;

    /* JADX INFO: renamed from: i */
    public final String f39806i;

    /* JADX INFO: renamed from: mj */
    public final AbstractC10688vf<Integer, Integer> f39807mj;

    /* JADX INFO: renamed from: w */
    public final boolean f39808w;

    /* JADX INFO: renamed from: y */
    public AbstractC10688vf<ColorFilter, ColorFilter> f39809y;

    public C8964c(C8318y c8318y, AbstractC7487t abstractC7487t, C8436jq c8436jq) {
        super(c8318y, abstractC7487t, c8436jq.m38564mj().m38570vf(), c8436jq.m38568y().m38569vf(), c8436jq.m38562g(), c8436jq.m38565t(), c8436jq.m38560dt(), c8436jq.m38563i(), c8436jq.m38567w());
        this.f39805dt = abstractC7487t;
        this.f39806i = c8436jq.m38566vf();
        this.f39808w = c8436jq.m38561fo();
        AbstractC10688vf<Integer, Integer> abstractC10688vfMo31024vf = c8436jq.m38559a().mo31024vf();
        this.f39807mj = abstractC10688vfMo31024vf;
        abstractC10688vfMo31024vf.m52482vf(this);
        abstractC7487t.m31974vf(abstractC10688vfMo31024vf);
    }

    @Override // com.byazt.p527mr.AbstractC8980vf, com.byazt.p527mr.InterfaceC8970i
    /* JADX INFO: renamed from: vf */
    public void mo31972vf(Canvas canvas, Matrix matrix, int i) {
        if (this.f39808w) {
            return;
        }
        this.f39907a.setColor(((C10675a) this.f39807mj).m52445g());
        AbstractC10688vf<ColorFilter, ColorFilter> abstractC10688vf = this.f39809y;
        if (abstractC10688vf != null) {
            this.f39907a.setColorFilter(abstractC10688vf.mo52449mj());
        }
        super.mo31972vf(canvas, matrix, i);
    }
}
