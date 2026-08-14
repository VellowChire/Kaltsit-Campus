package com.byazt.p606qi;

import android.content.Context;
import android.view.View;
import com.byazt.eoy.InterfaceC7667t;
import com.byazt.gmr.C7999a;
import com.byazt.gmr.C8001i;
import com.byazt.gmr.C8005w;
import com.byazt.ogx.C9285a;
import com.byazt.p271az.C7088k;
import com.byazt.p292bz.InterfaceC7306a;
import com.byazt.p292bz.InterfaceC7307vf;
import com.byazt.p632rn.C9785vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p753wt.C10552vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.qi.z */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC7306a
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_RENDER_STALL, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_OPEN_RESULT})
public class C9605z implements InterfaceC7667t {

    /* JADX INFO: renamed from: a */
    @InterfaceC7307vf(m30656vf = AtomString.ATOM_EXT_context)
    public Context f43178a;

    /* JADX INFO: renamed from: dt */
    @InterfaceC7307vf(m30656vf = "dpa_tag")
    public String f43179dt;

    /* JADX INFO: renamed from: i */
    @InterfaceC7307vf(m30656vf = "live_saas_interaction_type")
    public int f43180i = -1;

    /* JADX INFO: renamed from: mj */
    @InterfaceC7307vf(m30656vf = "handle_chain_data")
    public Map<String, Object> f43181mj;

    /* JADX INFO: renamed from: t */
    @InterfaceC7307vf(m30656vf = "event_tag")
    public String f43182t;

    /* JADX INFO: renamed from: vf */
    @InterfaceC7307vf(m30656vf = "material_meta")
    public C7088k f43183vf;

    /* JADX INFO: renamed from: w */
    @InterfaceC7307vf(m30656vf = "view")
    public View f43184w;

    @Override // com.byazt.eoy.InterfaceC7667t
    /* JADX INFO: renamed from: vf */
    public boolean mo33290vf(Map<String, Object> map, Map<String, Object> map2, C10552vf c10552vf) {
        int iM43861t;
        if (!m46043vf()) {
            c10552vf.m51537vf(map2, (C9785vf) null);
            return true;
        }
        if (this.f43183vf.m28424ve() != -1001) {
            iM43861t = this.f43183vf.m28424ve();
        } else {
            iM43861t = C9285a.m43852vf().m43861t();
            this.f43183vf.m28167dh(iM43861t);
        }
        map2.put("saas_status_while_click", Integer.valueOf(iM43861t));
        C8005w c8005w = new C8005w(this.f43183vf, this.f43178a, this.f43182t, this.f43179dt, map2);
        int i = this.f43180i;
        if (i != -1) {
            c8005w.m35807a(i);
        }
        c8005w.m35809vf(this.f43184w);
        c8005w.m35808a(this.f43181mj);
        if (new C7999a(new C8001i(c8005w, this.f43183vf, c10552vf, map2, this.f43182t), this.f43178a, this.f43183vf, this.f43182t, map2, c10552vf).mo35721vf(new HashMap())) {
            c10552vf.m51536vf(map2);
            return false;
        }
        c10552vf.m51537vf(map2, (C9785vf) null);
        return false;
    }

    /* JADX INFO: renamed from: vf */
    private boolean m46043vf() {
        return (this.f43183vf == null || this.f43178a == null) ? false : true;
    }
}
