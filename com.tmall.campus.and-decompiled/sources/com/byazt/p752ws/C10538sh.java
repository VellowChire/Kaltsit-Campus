package com.byazt.p752ws;

import com.byazt.p429ia.AbstractC8219i;
import com.byazt.p429ia.C8213cz;
import com.byazt.p429ia.C8232w;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p703uo.C10247mj;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ws.sh */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, TTAdConstant.VALUE_CLICK_AREA_OTHER, MediaPlayer.MEIDA_PLAYER_OPTION_IGNORE_DIRECTLY_BUFFERING})
public class C10538sh extends AbstractC8219i<JSONObject, JSONObject> {

    /* JADX INFO: renamed from: vf */
    public C10247mj.vf f48029vf;

    /* JADX INFO: renamed from: vf */
    public static void m51478vf(C8213cz c8213cz, C10247mj.vf vfVar) {
        c8213cz.m37276vf("UgenDownloadDialogInteraction", (AbstractC8219i<?, ?>) new C10538sh(vfVar));
    }

    @Override // com.byazt.p429ia.AbstractC8219i
    /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public JSONObject mo34650vf(JSONObject jSONObject, C8232w c8232w) throws Exception {
        m51479vf(jSONObject);
        return m51480t();
    }

    /* JADX INFO: renamed from: vf */
    private void m51479vf(JSONObject jSONObject) {
        if (jSONObject == null || this.f48029vf == null) {
            return;
        }
        int iOptInt = jSONObject.optInt("InteractionType");
        if (iOptInt == 1) {
            this.f48029vf.mo50059t(null);
            return;
        }
        if (iOptInt == 2) {
            this.f48029vf.mo50061vf(null);
            return;
        }
        if (iOptInt == 3) {
            this.f48029vf.mo50060vf();
        } else if (iOptInt == 4) {
            this.f48029vf.mo50057a(null);
        } else {
            if (iOptInt != 5) {
                return;
            }
            this.f48029vf.mo50058dt(null);
        }
    }

    public C10538sh(C10247mj.vf vfVar) {
        this.f48029vf = vfVar;
    }

    /* JADX INFO: renamed from: t */
    public JSONObject m51480t() {
        return new JSONObject();
    }
}
