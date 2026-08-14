package com.byazt.p579pc;

import com.byazt.eoy.InterfaceC7667t;
import com.byazt.gmr.C7999a;
import com.byazt.gmr.C8001i;
import com.byazt.gmr.C8005w;
import com.byazt.ogx.C9285a;
import com.byazt.p500lg.C8786dt;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p753wt.C10552vf;
import com.byazt.uwb.C10280i;
import com.byazt.wuu.C10556t;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.pc.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DISABLE_ACCURATE_START, 15})
public class C9442t implements InterfaceC7667t {

    /* JADX INFO: renamed from: vf */
    public final C10280i f42115vf = new C10280i();

    @Override // com.byazt.eoy.InterfaceC7667t
    /* JADX INFO: renamed from: vf */
    public boolean mo33290vf(Map<String, Object> map, Map<String, Object> map2, C10552vf c10552vf) {
        int iM43861t;
        C10556t.m51582vf(this.f42115vf, c10552vf.m51531t(), map, map2);
        if (!m45097vf(map2)) {
            c10552vf.m51527a(map2, null);
            return true;
        }
        if (this.f42115vf.m50301p() != -1001) {
            iM43861t = this.f42115vf.m50301p();
        } else {
            iM43861t = C9285a.m43852vf().m43861t();
            this.f42115vf.m50303vf(iM43861t);
            C10556t.m51574vf(this.f42115vf, map2).m28167dh(iM43861t);
        }
        map2.put("saas_status_while_click", Integer.valueOf(iM43861t));
        C10280i c10280i = this.f42115vf;
        C8005w c8005w = new C8005w(c10280i, c10280i.getContext(), this.f42115vf.m50298a(), this.f42115vf.m50302t(), map2);
        if (this.f42115vf.m50300mj() != -1) {
            c8005w.m35807a(this.f42115vf.m50300mj());
        }
        c8005w.m35809vf(this.f42115vf.m50304y());
        c8005w.m35808a(this.f42115vf.m50299g());
        if (new C7999a(new C8001i(c8005w, C10556t.m51574vf(this.f42115vf, map2), c10552vf, map2, this.f42115vf.m50298a()), this.f42115vf.getContext(), C10556t.m51574vf(this.f42115vf, map2), this.f42115vf.m50298a(), map2, c10552vf).mo35721vf(new HashMap())) {
            C10556t.m51587vf(map2, C8786dt.f38991t);
            c10552vf.m51526a(map2);
            return false;
        }
        c10552vf.m51527a(map2, null);
        return false;
    }

    /* JADX INFO: renamed from: vf */
    private boolean m45097vf(Map<String, Object> map) {
        return (C10556t.m51574vf(this.f42115vf, map) == null || this.f42115vf.getContext() == null) ? false : true;
    }
}
