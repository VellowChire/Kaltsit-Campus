package com.byazt.p606qi;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.eoy.InterfaceC7667t;
import com.byazt.fal.InterfaceC7747a;
import com.byazt.gmr.AbstractC8004vf;
import com.byazt.gmr.C8000dt;
import com.byazt.p271az.C7063c;
import com.byazt.p271az.C7083i;
import com.byazt.p271az.C7088k;
import com.byazt.p292bz.InterfaceC7306a;
import com.byazt.p292bz.InterfaceC7307vf;
import com.byazt.p347ei.DownloadStatusChangeListener;
import com.byazt.p480kh.C8613t;
import com.byazt.p575oy.C9416vf;
import com.byazt.p608qk.InterfaceC9607vf;
import com.byazt.p632rn.C9785vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p736wb.C10403a;
import com.byazt.p753wt.C10552vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.qi.mj */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC7306a
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_RENDER_STALL, 120})
public class C9599mj implements InterfaceC7667t {

    /* JADX INFO: renamed from: a */
    @InterfaceC7307vf(m30656vf = AtomString.ATOM_EXT_context)
    public Context f43128a;

    /* JADX INFO: renamed from: dt */
    @InterfaceC7307vf(m30656vf = "event_tag")
    public String f43129dt;

    /* JADX INFO: renamed from: fo */
    @InterfaceC7307vf(m30656vf = "download_url")
    public String f43130fo;

    /* JADX INFO: renamed from: g */
    @InterfaceC7307vf(m30656vf = "is_click_button")
    public volatile boolean f43131g;

    /* JADX INFO: renamed from: h */
    @InterfaceC7307vf(m30656vf = "pip_controller")
    public InterfaceC7747a f43132h;

    /* JADX INFO: renamed from: i */
    @InterfaceC7307vf(m30656vf = "download_status_listener")
    public DownloadStatusChangeListener f43133i;

    /* JADX INFO: renamed from: ju */
    @InterfaceC7307vf(m30656vf = "dialog_to_landing_page_convert")
    public InterfaceC9607vf f43134ju;

    /* JADX INFO: renamed from: l */
    @InterfaceC7307vf(m30656vf = "app")
    public JSONObject f43135l;

    /* JADX INFO: renamed from: lg */
    @InterfaceC7307vf(m30656vf = "enable_update_download_model")
    public boolean f43136lg;

    /* JADX INFO: renamed from: vf */
    @InterfaceC7307vf(m30656vf = "material_meta")
    public C7088k f43139vf;

    /* JADX INFO: renamed from: w */
    @InterfaceC7307vf(m30656vf = "download_popup_manager")
    public C8613t f43140w;

    /* JADX INFO: renamed from: y */
    @InterfaceC7307vf(m30656vf = "is_open_market_intercept_for_dsp")
    public volatile boolean f43141y;

    /* JADX INFO: renamed from: z */
    @InterfaceC7307vf(m30656vf = "download_conf")
    public JSONObject f43142z;

    /* JADX INFO: renamed from: t */
    @InterfaceC7307vf(m30656vf = "convert_from_landing_page")
    public volatile boolean f43138t = false;

    /* JADX INFO: renamed from: mj */
    @InterfaceC7307vf(m30656vf = "need_check_compliance")
    public int f43137mj = 0;

    @Override // com.byazt.eoy.InterfaceC7667t
    /* JADX INFO: renamed from: vf */
    public boolean mo33290vf(Map<String, Object> map, Map<String, Object> map2, C10552vf c10552vf) {
        if (!m46030vf()) {
            c10552vf.m51537vf(map2, (C9785vf) null);
            return true;
        }
        int iM35774dt = AbstractC8004vf.m35774dt(map2);
        C8000dt c8000dt = new C8000dt(this.f43139vf, this.f43128a, this.f43129dt, this.f43140w, this.f43130fo, this.f43136lg, map2, false);
        c8000dt.m35789a(this.f43131g);
        c8000dt.m35798vf(this.f43141y, iM35774dt);
        c8000dt.m35795vf(this.f43133i);
        c8000dt.m35797vf(this.f43138t);
        c8000dt.m35792vf(this.f43137mj);
        c8000dt.m35796vf(this.f43134ju);
        c8000dt.m35793vf(new C7063c(this.f43142z));
        if (new C10403a(c8000dt, this.f43132h).mo35721vf(map2)) {
            c10552vf.m51536vf(map2);
        } else {
            c10552vf.m51537vf(map2, (C9785vf) null);
        }
        return true;
    }

    /* JADX INFO: renamed from: vf */
    private boolean m46030vf() {
        if (this.f43139vf == null || this.f43128a == null) {
            return false;
        }
        if (TextUtils.isEmpty(this.f43130fo)) {
            C7083i c7083iM44816a = C9416vf.m44816a(this.f43135l);
            if (c7083iM44816a != null) {
                this.f43130fo = c7083iM44816a.m28034a();
            }
            if (TextUtils.isEmpty(this.f43130fo)) {
                return false;
            }
        }
        return (TextUtils.isEmpty(this.f43129dt) || this.f43140w == null) ? false : true;
    }
}
