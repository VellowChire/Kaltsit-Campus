package com.byazt.p606qi;

import android.text.TextUtils;
import com.byazt.eoy.InterfaceC7667t;
import com.byazt.p271az.C7088k;
import com.byazt.p292bz.InterfaceC7306a;
import com.byazt.p292bz.InterfaceC7307vf;
import com.byazt.p331dq.InterfaceC7545vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p632rn.C9785vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p753wt.C10552vf;
import com.byazt.p794yq.C10944h;
import com.byazt.p817zn.C11136po;
import com.byazt.yly.C10935a;
import com.byazt.yly.InterfaceC10936vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.HashSet;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.qi.qa */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC7306a
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_RENDER_STALL, 50})
public class C9600qa implements InterfaceC7667t {

    /* JADX INFO: renamed from: a */
    @InterfaceC7307vf(m30656vf = "log_extra")
    public String f43143a;

    /* JADX INFO: renamed from: t */
    @InterfaceC7307vf(m30656vf = "material_meta")
    public C7088k f43144t;

    /* JADX INFO: renamed from: vf */
    @InterfaceC7307vf(m30656vf = "type")
    public String f43145vf;

    @Override // com.byazt.eoy.InterfaceC7667t
    /* JADX INFO: renamed from: vf */
    public boolean mo33290vf(Map<String, Object> map, Map<String, Object> map2, C10552vf c10552vf) {
        if (!m46034vf()) {
            C8826qa.m41125dt("UChain_ReportStatsAction", "ifHasAllRequiredParam = false");
            c10552vf.m51537vf(map2, (C9785vf) null);
            return false;
        }
        final JSONObject jSONObjectM46033vf = m46033vf(map);
        final int iM54586z = C11136po.m54586z(this.f43144t);
        C10944h.m53426vf().m53441a(new InterfaceC7545vf() { // from class: com.byazt.qi.qa.1
            @Override // com.byazt.p331dq.InterfaceC7545vf
            /* JADX INFO: renamed from: vf */
            public InterfaceC10936vf mo27576vf() throws Exception {
                return C10935a.m53374a().m53397vf(C9600qa.this.f43145vf).m53401y(C9600qa.this.f43143a).m53395vf(iM54586z).m53378a(jSONObjectM46033vf.toString());
            }
        }, this.f43145vf);
        c10552vf.m51536vf(map2);
        return true;
    }

    /* JADX INFO: renamed from: vf */
    private JSONObject m46033vf(Map<String, Object> map) {
        JSONObject jSONObject = new JSONObject();
        try {
            HashSet hashSet = new HashSet();
            hashSet.add("type");
            hashSet.add("log_extra");
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                if (!hashSet.contains(entry.getKey())) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
            }
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: vf */
    private boolean m46034vf() {
        return (TextUtils.isEmpty(this.f43145vf) || TextUtils.isEmpty(this.f43143a)) ? false : true;
    }
}
