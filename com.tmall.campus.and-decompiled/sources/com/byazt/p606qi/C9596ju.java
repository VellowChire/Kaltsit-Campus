package com.byazt.p606qi;

import android.content.Context;
import com.anythink.core.common.p157m.C4902f;
import com.byazt.eoy.InterfaceC7667t;
import com.byazt.fal.InterfaceC7747a;
import com.byazt.gmr.C8002mj;
import com.byazt.gmr.C8003t;
import com.byazt.p271az.C7065cz;
import com.byazt.p271az.C7088k;
import com.byazt.p292bz.InterfaceC7306a;
import com.byazt.p292bz.InterfaceC7307vf;
import com.byazt.p521mh.InterfaceC8941t;
import com.byazt.p575oy.C9416vf;
import com.byazt.p632rn.C9785vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p753wt.C10552vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.meishu.sdk.activity.MeishuOpenDeepLinkActivity;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.qi.ju */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC7306a
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_RENDER_STALL, 3})
public class C9596ju implements InterfaceC7667t {

    /* JADX INFO: renamed from: a */
    @InterfaceC7307vf(m30656vf = AtomString.ATOM_EXT_context)
    public Context f43108a;

    /* JADX INFO: renamed from: dt */
    @InterfaceC7307vf(m30656vf = MeishuOpenDeepLinkActivity.KEY_DEEP_LINK)
    public JSONObject f43109dt;

    /* JADX INFO: renamed from: fo */
    @InterfaceC7307vf(m30656vf = "pip_controller")
    public InterfaceC7747a f43110fo;

    /* JADX INFO: renamed from: g */
    @InterfaceC7307vf(m30656vf = "convert_tag")
    public String f43111g;

    /* JADX INFO: renamed from: i */
    @InterfaceC7307vf(m30656vf = C4902f.f15186bI)
    public JSONObject f43112i;

    /* JADX INFO: renamed from: mj */
    @InterfaceC7307vf(m30656vf = "convert_from_downloader")
    public boolean f43113mj;

    /* JADX INFO: renamed from: t */
    @InterfaceC7307vf(m30656vf = "event_tag")
    public String f43114t;

    /* JADX INFO: renamed from: vf */
    @InterfaceC7307vf(m30656vf = "material_meta")
    public C7088k f43115vf;

    /* JADX INFO: renamed from: w */
    @InterfaceC7307vf(m30656vf = "convert_from_landing_page")
    public boolean f43116w;

    /* JADX INFO: renamed from: y */
    @InterfaceC7307vf(m30656vf = "download_adapter")
    public InterfaceC8941t f43117y;

    /* JADX INFO: renamed from: z */
    @InterfaceC7307vf(m30656vf = "is_click_button")
    public volatile boolean f43118z;

    @Override // com.byazt.eoy.InterfaceC7667t
    /* JADX INFO: renamed from: vf */
    public boolean mo33290vf(Map<String, Object> map, Map<String, Object> map2, C10552vf c10552vf) {
        C8002mj c8002mj = new C8002mj(C9416vf.m44816a(this.f43112i), this.f43108a, this.f43115vf, map2);
        c8002mj.m35738vf(this.f43114t);
        C8003t c8003t = new C8003t(c8002mj, this.f43115vf, this.f43114t, new C7065cz(this.f43109dt), this.f43108a, map2, false);
        c8003t.m35759a(this.f43113mj);
        c8003t.m35767vf(this.f43116w);
        c8003t.m35764vf(this.f43117y);
        c8003t.m35766vf(this.f43111g);
        c8003t.m35763vf(this.f43110fo);
        c8003t.m35760t(this.f43118z);
        if (c8003t.mo35721vf(map2)) {
            c10552vf.m51536vf(map2);
            return true;
        }
        c10552vf.m51537vf(map2, (C9785vf) null);
        return true;
    }
}
