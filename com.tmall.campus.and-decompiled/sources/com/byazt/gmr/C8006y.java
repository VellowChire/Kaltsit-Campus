package com.byazt.gmr;

import android.content.Context;
import com.byazt.p500lg.AbstractC8789vf;
import com.byazt.p579pc.C9440dt;
import com.byazt.p608qk.InterfaceC9607vf;
import com.byazt.p632rn.C9785vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p753wt.C10552vf;
import com.byazt.p806zc.C11052i;
import com.byazt.uwb.InterfaceC10278fo;
import com.byazt.wuu.C10556t;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.gmr.y */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AE_SRC_PEAK, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public class C8006y implements InterfaceC9607vf {

    /* JADX INFO: renamed from: a */
    public Context f34619a;

    /* JADX INFO: renamed from: dt */
    public String f34620dt;

    /* JADX INFO: renamed from: fo */
    public final boolean f34621fo;

    /* JADX INFO: renamed from: g */
    public C9440dt.vf f34622g;

    /* JADX INFO: renamed from: i */
    public Map<String, Object> f34623i;

    /* JADX INFO: renamed from: mj */
    public int f34624mj;

    /* JADX INFO: renamed from: t */
    public boolean f34625t;

    /* JADX INFO: renamed from: vf */
    public InterfaceC9607vf f34626vf;

    /* JADX INFO: renamed from: w */
    public C10552vf f34627w;

    /* JADX INFO: renamed from: y */
    public final InterfaceC10278fo f34628y;

    public C8006y(InterfaceC10278fo interfaceC10278fo, Context context, boolean z, String str, Map<String, Object> map, C10552vf c10552vf, int i, boolean z2) {
        this.f34628y = interfaceC10278fo;
        this.f34619a = context;
        this.f34625t = z;
        this.f34620dt = str;
        this.f34623i = map;
        this.f34627w = c10552vf;
        this.f34624mj = i;
        this.f34621fo = z2;
    }

    /* JADX INFO: renamed from: vf */
    public void m35815vf(C9440dt.vf vfVar) {
        this.f34622g = vfVar;
    }

    @Override // com.byazt.p608qk.InterfaceC9607vf
    /* JADX INFO: renamed from: vf */
    public boolean mo35721vf(final Map<String, Object> map) {
        boolean z = false;
        boolean zM53952vf = !C11052i.m53944vf() ? new C11052i(this.f34628y, this.f34619a, this.f34621fo).m53950vf(this.f34620dt).m53949vf(this.f34624mj).m53948a(this.f34625t).m53951vf(this.f34623i).m53952vf(new C11052i.vf() { // from class: com.byazt.gmr.y.1
            @Override // com.byazt.p806zc.C11052i.vf
            /* JADX INFO: renamed from: vf */
            public void mo35816vf() {
                if (C8006y.this.f34622g != null) {
                    C8006y.this.f34622g.mo45094vf(true);
                }
            }

            @Override // com.byazt.p806zc.C11052i.vf
            /* JADX INFO: renamed from: vf */
            public void mo35817vf(AbstractC8789vf abstractC8789vf) {
                if (C8006y.this.f34626vf == null || !C8006y.this.f34626vf.mo35721vf(map)) {
                    C10556t.m51587vf((Map<String, Object>) C8006y.this.f34623i, abstractC8789vf);
                    if (C8006y.this.f34621fo) {
                        C8006y.this.f34627w.m51527a(C8006y.this.f34623i, null);
                    } else {
                        C8006y.this.f34627w.m51537vf(C8006y.this.f34623i, (C9785vf) null);
                    }
                }
            }
        }) : false;
        C11052i.m53943vf(false);
        if (zM53952vf) {
            return true;
        }
        InterfaceC9607vf interfaceC9607vf = this.f34626vf;
        if (interfaceC9607vf != null && interfaceC9607vf.mo35721vf(map)) {
            z = true;
        }
        C9440dt.vf vfVar = this.f34622g;
        if (vfVar != null) {
            vfVar.mo45094vf(z);
        }
        return z;
    }
}
