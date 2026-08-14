package com.byazt.p579pc;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.byazt.eoy.InterfaceC7667t;
import com.byazt.p500lg.C8788t;
import com.byazt.p505ln.C8805a;
import com.byazt.p505ln.C8816jq;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p736wb.C10403a;
import com.byazt.p753wt.C10552vf;
import com.byazt.p794yq.C10944h;
import com.byazt.p817zn.C11136po;
import com.byazt.uwb.C10282t;
import com.byazt.wuu.C10555a;
import com.byazt.wuu.C10556t;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.pc.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DISABLE_ACCURATE_START, 63})
public class C9439a implements InterfaceC7667t {

    /* JADX INFO: renamed from: vf */
    public final C10282t f42103vf = new C10282t();

    @Override // com.byazt.eoy.InterfaceC7667t
    /* JADX INFO: renamed from: vf */
    public boolean mo33290vf(Map<String, Object> map, final Map<String, Object> map2, final C10552vf c10552vf) {
        C10556t.m51582vf(this.f42103vf, c10552vf.m51531t(), map, map2);
        if (this.f42103vf.m50311z()) {
            return true;
        }
        if (this.f42103vf.m50308l()) {
            c10552vf.m51527a(map2, null);
            return true;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("ext", this.f42103vf.mo28488w_());
            jSONObject.putOpt("live_interaction_type", Integer.valueOf(this.f42103vf.mo28235i()));
            jSONObject.putOpt("req_id", this.f42103vf.mo28151cp());
            jSONObject.putOpt("uchain", Boolean.TRUE);
        } catch (JSONException unused) {
        }
        C10944h.m53426vf().m53484vf("landing_page", "native", 0, jSONObject);
        if (this.f42103vf.mo28209g() == 2) {
            boolean zM45091vf = m45091vf();
            if (zM45091vf) {
                C10556t.m51587vf(map2, C8788t.f39001t);
                c10552vf.m51526a(map2);
            } else {
                c10552vf.m51527a(map2, null);
            }
            return zM45091vf;
        }
        if (this.f42103vf.m50307ju() != null && new C10403a(this.f42103vf.m50307ju()).mo35721vf(new HashMap())) {
            C10556t.m51587vf(map2, C8788t.f39001t);
            c10552vf.m51526a(map2);
            return true;
        }
        Intent intent = new Intent(this.f42103vf.getContext(), C10555a.m51551vf(this.f42103vf.m50310qa(), C10556t.m51574vf(this.f42103vf, map2), this.f42103vf.m50305cz(), map2));
        if (!(this.f42103vf.getContext() instanceof Activity)) {
            intent.addFlags(268435456);
        }
        intent.putExtra("is_outer_click", true);
        intent.putExtra("get_phone_num_status", this.f42103vf.mo28301mj());
        intent.putExtra("event_tag", this.f42103vf.m50306h());
        if (map == null) {
            C8826qa.m41125dt("UChain_LP", "param == null");
            map = new HashMap<>();
        }
        map.putAll(map2);
        map.remove(AtomString.ATOM_EXT_context);
        Object objRemove = map.remove("landing_page_source");
        C11136po.m54566vf(map, C10556t.m51574vf(this.f42103vf, map2));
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
        C8805a.m40974vf(this.f42103vf.getContext(), intent, new C8805a.vf() { // from class: com.byazt.pc.a.1
            @Override // com.byazt.p505ln.C8805a.vf
            /* JADX INFO: renamed from: vf */
            public void mo32159vf() {
                C10556t.m51587vf((Map<String, Object>) map2, C8788t.f39001t);
                c10552vf.m51526a(map2);
                map2.put("is_open_web_page", Boolean.TRUE);
            }

            @Override // com.byazt.p505ln.C8805a.vf
            /* JADX INFO: renamed from: vf */
            public void mo32160vf(Throwable th) {
                c10552vf.m51527a(map2, null);
            }
        });
        return true;
    }

    /* JADX INFO: renamed from: vf */
    private boolean m45091vf() {
        if (!C8816jq.m41022vf(this.f42103vf.m50309lg())) {
            return false;
        }
        Intent intent = new Intent("android.intent.action.VIEW");
        try {
            intent.setData(Uri.parse(this.f42103vf.m50309lg()));
            if (!(this.f42103vf.getContext() instanceof Activity)) {
                intent.addFlags(268435456);
            }
            C8805a.m40974vf(this.f42103vf.getContext(), intent, null);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
