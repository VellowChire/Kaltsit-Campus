package com.byazt.p606qi;

import android.content.Context;
import com.byazt.eoy.InterfaceC7667t;
import com.byazt.gmr.C8006y;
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
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.qi.l */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC7306a
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_RENDER_STALL, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CHLO_COUNT})
public class C9597l implements InterfaceC7667t {

    /* JADX INFO: renamed from: a */
    @InterfaceC7307vf(m30656vf = AtomString.ATOM_EXT_context)
    public Context f43119a;

    /* JADX INFO: renamed from: dt */
    @InterfaceC7307vf(m30656vf = "event_tag")
    public String f43120dt;

    /* JADX INFO: renamed from: i */
    @InterfaceC7307vf(m30656vf = "wc_miniapp_info")
    public JSONObject f43121i;

    /* JADX INFO: renamed from: t */
    @InterfaceC7307vf(m30656vf = "convert_from_landing_page")
    public boolean f43122t;

    /* JADX INFO: renamed from: vf */
    @InterfaceC7307vf(m30656vf = "material_meta")
    public C7088k f43123vf;

    /* JADX INFO: renamed from: w */
    @InterfaceC7307vf(m30656vf = "landing_page_source")
    public int f43124w;

    @Override // com.byazt.eoy.InterfaceC7667t
    /* JADX INFO: renamed from: vf */
    public boolean mo33290vf(Map<String, Object> map, Map<String, Object> map2, C10552vf c10552vf) {
        if (!m46027vf()) {
            c10552vf.m51537vf(map2, (C9785vf) null);
            return true;
        }
        if (new C8006y(this.f43123vf, this.f43119a, this.f43122t, this.f43120dt, map2, c10552vf, this.f43124w, false).mo35721vf(new HashMap())) {
            c10552vf.m51536vf(map2);
        } else {
            c10552vf.m51537vf(map2, (C9785vf) null);
        }
        return true;
    }

    /* JADX INFO: renamed from: vf */
    private boolean m46027vf() {
        return (this.f43123vf == null || this.f43119a == null || this.f43121i == null) ? false : true;
    }
}
