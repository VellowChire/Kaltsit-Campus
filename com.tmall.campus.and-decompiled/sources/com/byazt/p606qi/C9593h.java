package com.byazt.p606qi;

import android.content.Context;
import com.byazt.eoy.InterfaceC7667t;
import com.byazt.p271az.C7088k;
import com.byazt.p292bz.InterfaceC7306a;
import com.byazt.p292bz.InterfaceC7307vf;
import com.byazt.p632rn.C9785vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p753wt.C10552vf;
import com.byazt.p817zn.C11124i;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.qi.h */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC7306a
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_RENDER_STALL, 417})
public class C9593h implements InterfaceC7667t {

    /* JADX INFO: renamed from: a */
    @InterfaceC7307vf(m30656vf = AtomString.ATOM_EXT_context)
    public Context f43096a;

    /* JADX INFO: renamed from: vf */
    @InterfaceC7307vf(m30656vf = "material_meta")
    public C7088k f43097vf;

    @Override // com.byazt.eoy.InterfaceC7667t
    /* JADX INFO: renamed from: vf */
    public boolean mo33290vf(Map<String, Object> map, Map<String, Object> map2, C10552vf c10552vf) {
        Context context;
        C7088k c7088k = this.f43097vf;
        if (c7088k == null || (context = this.f43096a) == null) {
            c10552vf.m51537vf(map2, (C9785vf) null);
            return true;
        }
        C11124i.m54369vf(context, c7088k);
        c10552vf.m51536vf(map2);
        return true;
    }
}
