package com.byazt.p606qi;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.byazt.eoy.InterfaceC7667t;
import com.byazt.fal.InterfaceC7747a;
import com.byazt.p271az.C7088k;
import com.byazt.p292bz.InterfaceC7306a;
import com.byazt.p292bz.InterfaceC7307vf;
import com.byazt.p505ln.C8805a;
import com.byazt.p505ln.C8816jq;
import com.byazt.p505ln.C8826qa;
import com.byazt.p632rn.C9785vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p736wb.C10403a;
import com.byazt.p753wt.C10552vf;
import com.byazt.p794yq.C10944h;
import com.byazt.p817zn.C11136po;
import com.byazt.wuu.C10555a;
import com.byazt.wuu.C10556t;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.qi.fo */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC7306a
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_RENDER_STALL, 88})
public class C9591fo implements InterfaceC7667t {

    /* JADX INFO: renamed from: a */
    @InterfaceC7307vf(m30656vf = AtomString.ATOM_EXT_context)
    public Context f43029a;

    /* JADX INFO: renamed from: dt */
    @InterfaceC7307vf(m30656vf = "interaction_type")
    public int f43030dt;

    /* JADX INFO: renamed from: fo */
    @InterfaceC7307vf(m30656vf = "event_tag")
    public String f43031fo;

    /* JADX INFO: renamed from: g */
    @InterfaceC7307vf(m30656vf = "is_from_video_layout")
    public boolean f43032g;

    /* JADX INFO: renamed from: i */
    @InterfaceC7307vf(m30656vf = "is_open_web_page")
    public boolean f43033i;

    /* JADX INFO: renamed from: mj */
    @InterfaceC7307vf(m30656vf = "pip_controller")
    public InterfaceC7747a f43034mj;

    /* JADX INFO: renamed from: t */
    @InterfaceC7307vf(m30656vf = "url")
    public String f43035t;

    /* JADX INFO: renamed from: vf */
    @InterfaceC7307vf(m30656vf = "material_meta")
    public C7088k f43036vf;

    /* JADX INFO: renamed from: w */
    @InterfaceC7307vf(m30656vf = "convert_from_landing_page")
    public boolean f43037w;

    /* JADX INFO: renamed from: y */
    @InterfaceC7307vf(m30656vf = "open_video_detail_page_direct")
    public boolean f43038y;

    @Override // com.byazt.eoy.InterfaceC7667t
    /* JADX INFO: renamed from: vf */
    public boolean mo33290vf(Map<String, Object> map, final Map<String, Object> map2, final C10552vf c10552vf) {
        if (this.f43033i) {
            return true;
        }
        if (this.f43037w) {
            c10552vf.m51537vf(map2, (C9785vf) null);
            return true;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("ext", this.f43036vf.mo28488w_());
            jSONObject.putOpt("live_interaction_type", Integer.valueOf(this.f43036vf.mo28235i()));
            jSONObject.putOpt("req_id", this.f43036vf.mo28151cp());
            jSONObject.putOpt("uchain", Boolean.TRUE);
        } catch (JSONException unused) {
        }
        C10944h.m53426vf().m53484vf("landing_page", "native", 0, jSONObject);
        if (this.f43030dt == 2) {
            boolean zM45976vf = m45976vf();
            if (zM45976vf) {
                c10552vf.m51536vf(map2);
            } else {
                c10552vf.m51537vf(map2, (C9785vf) null);
            }
            return zM45976vf;
        }
        InterfaceC7747a interfaceC7747a = this.f43034mj;
        if (interfaceC7747a != null && new C10403a(interfaceC7747a).mo35721vf(new HashMap())) {
            c10552vf.m51536vf(map2);
            return true;
        }
        Intent intent = new Intent(this.f43029a, C10555a.m51551vf(this.f43038y, this.f43036vf, this.f43032g, map2));
        if (!(this.f43029a instanceof Activity)) {
            intent.addFlags(268435456);
        }
        intent.putExtra("is_outer_click", true);
        intent.putExtra("event_tag", this.f43031fo);
        C7088k c7088k = this.f43036vf;
        if (c7088k != null) {
            intent.putExtra("get_phone_num_status", c7088k.mo28301mj());
        }
        if (map == null) {
            C8826qa.m41125dt("UChain_LP", "param == null");
            map = new HashMap<>();
        }
        map.putAll(map2);
        map.remove(AtomString.ATOM_EXT_context);
        map.remove("activity_type");
        Object objRemove = map.remove("landing_page_source");
        C11136po.m54566vf(map, this.f43036vf);
        int i = -1;
        if (objRemove != null && !TextUtils.isEmpty(objRemove.toString())) {
            try {
                i = Integer.parseInt(objRemove.toString());
            } catch (Exception unused2) {
            }
        }
        intent.putExtra("landing_page_source", i);
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && !"log_extra".equals(key)) {
                intent.putExtra(key, value.toString());
            }
        }
        intent.putExtra("web_dl_factors", C10556t.m51558a(map2));
        C8805a.m40974vf(this.f43029a, intent, new C8805a.vf() { // from class: com.byazt.qi.fo.1
            @Override // com.byazt.p505ln.C8805a.vf
            /* JADX INFO: renamed from: vf */
            public void mo32159vf() {
                c10552vf.m51536vf(map2);
                map2.put("is_open_web_page", Boolean.TRUE);
            }

            @Override // com.byazt.p505ln.C8805a.vf
            /* JADX INFO: renamed from: vf */
            public void mo32160vf(Throwable th) {
                c10552vf.m51537vf(map2, (C9785vf) null);
            }
        });
        return true;
    }

    /* JADX INFO: renamed from: vf */
    private boolean m45976vf() {
        if (!C8816jq.m41022vf(this.f43035t)) {
            return false;
        }
        Intent intent = new Intent("android.intent.action.VIEW");
        try {
            intent.setData(Uri.parse(this.f43035t));
            if (!(this.f43029a instanceof Activity)) {
                intent.addFlags(268435456);
            }
            C8805a.m40974vf(this.f43029a, intent, null);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
