package com.byazt.p606qi;

import android.content.Context;
import com.byazt.eoy.InterfaceC7667t;
import com.byazt.p271az.C7071dt;
import com.byazt.p271az.C7088k;
import com.byazt.p292bz.InterfaceC7306a;
import com.byazt.p292bz.InterfaceC7307vf;
import com.byazt.p480kh.AbstractC8614vf;
import com.byazt.p480kh.C8610a;
import com.byazt.p480kh.C8611dt;
import com.byazt.p480kh.C8612i;
import com.byazt.p480kh.C8613t;
import com.byazt.p632rn.C9785vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p753wt.C10552vf;
import com.byazt.yej.InterfaceC10902a;
import com.byazt.yej.InterfaceC10903vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.qi.y */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC7306a
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_RENDER_STALL, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public class C9604y implements InterfaceC7667t {

    /* JADX INFO: renamed from: a */
    @InterfaceC7307vf(m30656vf = AtomString.ATOM_EXT_context)
    public Context f43165a;

    /* JADX INFO: renamed from: dt */
    @InterfaceC7307vf(m30656vf = "is_app_market_convert")
    public boolean f43166dt;

    /* JADX INFO: renamed from: fo */
    @InterfaceC7307vf(m30656vf = "is_from_new_click_event")
    public boolean f43167fo;

    /* JADX INFO: renamed from: g */
    @InterfaceC7307vf(m30656vf = "is_show_download_dialog")
    public boolean f43168g = true;

    /* JADX INFO: renamed from: i */
    @InterfaceC7307vf(m30656vf = "app_manage_model")
    public C7071dt f43169i;

    /* JADX INFO: renamed from: ju */
    @InterfaceC7307vf(m30656vf = "download_dialog_listener")
    public InterfaceC10903vf f43170ju;

    /* JADX INFO: renamed from: l */
    @InterfaceC7307vf(m30656vf = "is_direct_download")
    public boolean f43171l;

    /* JADX INFO: renamed from: mj */
    @InterfaceC7307vf(m30656vf = "download_url")
    public String f43172mj;

    /* JADX INFO: renamed from: t */
    @InterfaceC7307vf(m30656vf = "material_meta")
    public C7088k f43173t;

    /* JADX INFO: renamed from: vf */
    @InterfaceC7307vf(m30656vf = "convert_from_landing_page")
    public boolean f43174vf;

    /* JADX INFO: renamed from: w */
    @InterfaceC7307vf(m30656vf = "event_tag")
    public String f43175w;

    /* JADX INFO: renamed from: y */
    @InterfaceC7307vf(m30656vf = "start_download_listener")
    public InterfaceC10902a f43176y;

    /* JADX INFO: renamed from: z */
    @InterfaceC7307vf(m30656vf = "dynamic_download_dialog_type")
    public int f43177z;

    @Override // com.byazt.eoy.InterfaceC7667t
    /* JADX INFO: renamed from: vf */
    public boolean mo33290vf(Map<String, Object> map, Map<String, Object> map2, C10552vf c10552vf) {
        C8613t c8613t = new C8613t(this.f43165a, this.f43173t);
        c8613t.m39922t(this.f43171l);
        c8613t.m39930vf(this.f43168g);
        c8613t.m39924vf(this.f43177z);
        c8613t.m39919a(this.f43167fo);
        c8613t.m39928vf(this.f43170ju);
        c8613t.m39926vf(m46042vf());
        if (!c8613t.m39920dt(false)) {
            c10552vf.m51537vf(map2, (C9785vf) null);
            return true;
        }
        c8613t.m39925vf(this.f43169i, this.f43175w, this.f43172mj, this.f43176y);
        c10552vf.m51536vf(map2);
        return true;
    }

    /* JADX INFO: renamed from: vf */
    private AbstractC8614vf m46042vf() {
        if (this.f43166dt) {
            return new C8612i();
        }
        if (this.f43174vf) {
            return new C8611dt();
        }
        return new C8610a();
    }
}
