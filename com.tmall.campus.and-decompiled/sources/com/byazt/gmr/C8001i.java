package com.byazt.gmr;

import com.byazt.ogx.C9285a;
import com.byazt.p419hr.C8154vf;
import com.byazt.p608qk.InterfaceC9607vf;
import com.byazt.p632rn.C9785vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p698uh.C10216t;
import com.byazt.p753wt.C10552vf;
import com.byazt.uwb.InterfaceC10279g;
import com.byazt.zui.InterfaceC11210t;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.gmr.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AE_SRC_PEAK, 73})
public class C8001i implements InterfaceC9607vf {

    /* JADX INFO: renamed from: a */
    public C10552vf f34538a;

    /* JADX INFO: renamed from: dt */
    public String f34539dt;

    /* JADX INFO: renamed from: i */
    public InterfaceC10279g f34540i;

    /* JADX INFO: renamed from: t */
    public Map<String, Object> f34541t;

    /* JADX INFO: renamed from: vf */
    public InterfaceC9607vf f34542vf;

    public C8001i(InterfaceC9607vf interfaceC9607vf, InterfaceC10279g interfaceC10279g, C10552vf c10552vf, Map<String, Object> map, String str) {
        this.f34540i = interfaceC10279g;
        this.f34542vf = interfaceC9607vf;
        this.f34538a = c10552vf;
        this.f34541t = map;
        this.f34539dt = str;
    }

    @Override // com.byazt.p608qk.InterfaceC9607vf
    /* JADX INFO: renamed from: vf */
    public boolean mo35721vf(final Map<String, Object> map) {
        int iM43866vf = C9285a.m43852vf().m43866vf(this.f34540i, new InterfaceC11210t() { // from class: com.byazt.gmr.i.1
            @Override // com.byazt.zui.InterfaceC11210t
            /* JADX INFO: renamed from: vf */
            public void mo35731vf(int i) {
                if (C8001i.this.f34542vf == null || !C8001i.this.f34542vf.mo35721vf(map)) {
                    C8001i.this.f34538a.m51537vf(C8001i.this.f34541t, (C9785vf) null);
                }
            }
        }, this.f34539dt, this.f34541t);
        if (iM43866vf == 1 || iM43866vf == 2) {
            m35730vf();
            return true;
        }
        InterfaceC9607vf interfaceC9607vf = this.f34542vf;
        return interfaceC9607vf != null && interfaceC9607vf.mo35721vf(map);
    }

    /* JADX INFO: renamed from: vf */
    private void m35730vf() {
        Map<String, Object> map;
        Map<String, Object> map2 = this.f34541t;
        if (map2 != null) {
            Object obj = map2.get("click_chain");
            Object obj2 = this.f34541t.get("handle_chain_data");
            if (obj == null || !(obj instanceof C10216t)) {
                return;
            }
            C10216t c10216t = (C10216t) obj;
            C8154vf c8154vf = (C8154vf) c10216t.m49872vf(C8154vf.class);
            if (c8154vf != null) {
                if (obj2 != null && (obj2 instanceof Map)) {
                    map = (Map) obj2;
                } else {
                    map = new HashMap<>();
                }
                c8154vf.mo36836vf(map, c10216t);
            }
        }
    }
}
