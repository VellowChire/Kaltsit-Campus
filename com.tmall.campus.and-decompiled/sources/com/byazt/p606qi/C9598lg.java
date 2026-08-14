package com.byazt.p606qi;

import android.text.TextUtils;
import com.byazt.eoy.InterfaceC7667t;
import com.byazt.p271az.C7088k;
import com.byazt.p292bz.InterfaceC7306a;
import com.byazt.p292bz.InterfaceC7307vf;
import com.byazt.p468js.C8567dt;
import com.byazt.p505ln.C8826qa;
import com.byazt.p632rn.C9785vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p753wt.C10552vf;
import com.byazt.p817zn.C11136po;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.HashSet;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.qi.lg */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC7306a
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_RENDER_STALL, 68})
public class C9598lg implements InterfaceC7667t {

    /* JADX INFO: renamed from: a */
    @InterfaceC7307vf(m30656vf = "log_extra")
    public String f43125a;

    /* JADX INFO: renamed from: t */
    @InterfaceC7307vf(m30656vf = "material_meta")
    public C7088k f43126t;

    /* JADX INFO: renamed from: vf */
    @InterfaceC7307vf(m30656vf = "label")
    public String f43127vf;

    @Override // com.byazt.eoy.InterfaceC7667t
    /* JADX INFO: renamed from: vf */
    public boolean mo33290vf(Map<String, Object> map, Map<String, Object> map2, C10552vf c10552vf) {
        if (!m46029vf()) {
            C8826qa.m41125dt("UChain_ReportEventAction", "ifHasAllRequiredParam = false");
            c10552vf.m51537vf(map2, (C9785vf) null);
            return false;
        }
        JSONObject jSONObjectM46028vf = m46028vf(map);
        C8567dt.m39456a(this.f43126t, C11136po.m54473a(this.f43126t), this.f43127vf, jSONObjectM46028vf);
        c10552vf.m51536vf(map2);
        return true;
    }

    /* JADX INFO: renamed from: vf */
    private JSONObject m46028vf(Map<String, Object> map) {
        JSONObject jSONObject = new JSONObject();
        try {
            HashSet hashSet = new HashSet();
            hashSet.add("label");
            hashSet.add(MediationConstant.EXTRA_ADID);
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
    private boolean m46029vf() {
        return (TextUtils.isEmpty(this.f43127vf) || TextUtils.isEmpty(this.f43125a) || this.f43126t == null) ? false : true;
    }
}
