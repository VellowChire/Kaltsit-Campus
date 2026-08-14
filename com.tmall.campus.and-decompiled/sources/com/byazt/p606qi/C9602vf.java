package com.byazt.p606qi;

import android.content.Context;
import com.byazt.eoy.InterfaceC7667t;
import com.byazt.p292bz.InterfaceC7306a;
import com.byazt.p292bz.InterfaceC7307vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p753wt.C10552vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.core.activity.base.TTDelegateActivity;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.qi.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC7306a
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_RENDER_STALL, 16})
public class C9602vf implements InterfaceC7667t {

    /* JADX INFO: renamed from: a */
    @InterfaceC7307vf(m30656vf = "title")
    public String f43158a;

    /* JADX INFO: renamed from: t */
    @InterfaceC7307vf(m30656vf = AtomString.ATOM_EXT_context)
    public Context f43159t;

    /* JADX INFO: renamed from: vf */
    @InterfaceC7307vf(m30656vf = "url")
    public String f43160vf;

    @Override // com.byazt.eoy.InterfaceC7667t
    /* JADX INFO: renamed from: vf */
    public boolean mo33290vf(Map<String, Object> map, Map<String, Object> map2, C10552vf c10552vf) {
        TTDelegateActivity.m55471dt(this.f43159t, this.f43160vf, this.f43158a);
        c10552vf.m51536vf(map2);
        return true;
    }
}
