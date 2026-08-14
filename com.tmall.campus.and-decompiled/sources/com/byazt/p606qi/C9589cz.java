package com.byazt.p606qi;

import com.byazt.eoy.InterfaceC7667t;
import com.byazt.p292bz.InterfaceC7306a;
import com.byazt.p292bz.InterfaceC7307vf;
import com.byazt.p632rn.C9785vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p753wt.C10552vf;
import com.byazt.tpb.AbstractC10135fo;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.qi.cz */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC7306a
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_RENDER_STALL, MediaPlayer.MEDIA_PLAYER_OPTION_PREPARE_CACHE_MS})
public class C9589cz implements InterfaceC7667t {

    /* JADX INFO: renamed from: vf */
    @InterfaceC7307vf(m30656vf = "reward_dialog_callback")
    public AbstractC10135fo f43019vf;

    @Override // com.byazt.eoy.InterfaceC7667t
    /* JADX INFO: renamed from: vf */
    public boolean mo33290vf(Map<String, Object> map, Map<String, Object> map2, C10552vf c10552vf) {
        AbstractC10135fo abstractC10135fo = this.f43019vf;
        if (abstractC10135fo == null) {
            c10552vf.m51537vf(map2, (C9785vf) null);
            return true;
        }
        abstractC10135fo.mo30359a();
        c10552vf.m51536vf(map2);
        return true;
    }
}
