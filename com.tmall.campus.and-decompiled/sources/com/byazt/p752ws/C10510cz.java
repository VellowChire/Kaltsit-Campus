package com.byazt.p752ws;

import androidx.annotation.NonNull;
import com.byazt.kow.C8668vf;
import com.byazt.ogx.C9285a;
import com.byazt.p271az.C7065cz;
import com.byazt.p271az.C7074f;
import com.byazt.p271az.C7088k;
import com.byazt.p429ia.AbstractC8219i;
import com.byazt.p429ia.C8213cz;
import com.byazt.p429ia.C8232w;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.meishu.sdk.activity.MeishuOpenDeepLinkActivity;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ws.cz */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, TTAdConstant.VALUE_CLICK_AREA_OTHER, MediaPlayer.MEDIA_PLAYER_OPTION_PREPARE_CACHE_MS})
public class C10510cz extends AbstractC8219i<JSONObject, JSONObject> {

    /* JADX INFO: renamed from: vf */
    public C7088k f47983vf;

    public C10510cz(C7088k c7088k) {
        this.f47983vf = c7088k;
    }

    /* JADX INFO: renamed from: vf */
    public static void m51433vf(C8213cz c8213cz, C7088k c7088k) {
        c8213cz.m37276vf("getLiveSaasAuthStatus", (AbstractC8219i<?, ?>) new C10510cz(c7088k));
    }

    @Override // com.byazt.p429ia.AbstractC8219i
    /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public JSONObject mo34650vf(@NonNull JSONObject jSONObject, @NonNull C8232w c8232w) throws Exception {
        C7074f c7074fM27826vf;
        C7088k c7088k;
        JSONObject jSONObject2 = new JSONObject();
        C7065cz c7065cz = null;
        if (jSONObject != null) {
            try {
                c7074fM27826vf = C7074f.m27826vf(jSONObject.optJSONObject("live_info"));
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(MeishuOpenDeepLinkActivity.KEY_DEEP_LINK);
                if (jSONObjectOptJSONObject != null) {
                    c7065cz = new C7065cz(jSONObjectOptJSONObject);
                }
            } catch (Throwable th) {
                C8826qa.m41125dt("glsas", "method:" + th.getMessage());
            }
        } else {
            c7074fM27826vf = null;
        }
        if (c7065cz == null && (c7088k = this.f47983vf) != null) {
            c7065cz = c7088k.mo28227h();
        }
        if (c7074fM27826vf == null) {
            c7074fM27826vf = this.f47983vf.mo28533z();
        }
        jSONObject2.put("has_live_silent_auth", c7074fM27826vf != null && c7074fM27826vf.m27833t());
        jSONObject2.put("has_install_douyin", C8668vf.m40110vf(c7065cz));
        jSONObject2.put("has_live_authed", C9285a.m43852vf().m43858i() == 2);
        boolean z = c7074fM27826vf != null && c7074fM27826vf.m27828dt();
        if (z) {
            z = C9285a.m43852vf().m43861t() == 2;
        }
        jSONObject2.put("has_playable_auth_switch", z);
        JSONObject jSONObject3 = new JSONObject();
        if (c7074fM27826vf != null) {
            jSONObject3.put("aweme_agreements", c7074fM27826vf.m27831i());
            jSONObject3.put("aweme_privacy", c7074fM27826vf.m27835w());
        }
        jSONObject2.put("aweme_auth_protocol", jSONObject3);
        return jSONObject2;
    }
}
