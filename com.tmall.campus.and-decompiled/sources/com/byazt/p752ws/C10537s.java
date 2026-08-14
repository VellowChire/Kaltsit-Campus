package com.byazt.p752ws;

import com.byazt.p429ia.AbstractC8219i;
import com.byazt.p429ia.C8213cz;
import com.byazt.p429ia.C8232w;
import com.byazt.p587pl.InterfaceC9486a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.p1574uc.crashsdk.export.LogType;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ws.s */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, TTAdConstant.VALUE_CLICK_AREA_OTHER, LogType.UNEXP_OTHER})
public class C10537s extends AbstractC8219i<JSONObject, JSONObject> {

    /* JADX INFO: renamed from: vf */
    public InterfaceC9486a f48028vf;

    /* JADX INFO: renamed from: vf */
    public static void m51475vf(C8213cz c8213cz, InterfaceC9486a interfaceC9486a) {
        c8213cz.m37276vf("RendUgenDownloadDialogState", (AbstractC8219i<?, ?>) new C10537s(interfaceC9486a));
    }

    @Override // com.byazt.p429ia.AbstractC8219i
    /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public JSONObject mo34650vf(JSONObject jSONObject, C8232w c8232w) throws Exception {
        m51476vf(jSONObject);
        return m51477t();
    }

    /* JADX INFO: renamed from: vf */
    private void m51476vf(JSONObject jSONObject) {
        if (jSONObject == null || this.f48028vf == null) {
            return;
        }
        int iOptInt = jSONObject.optInt("code");
        if (iOptInt == 200) {
            this.f48028vf.mo45349vf();
        } else {
            this.f48028vf.mo45350vf(iOptInt, jSONObject.optString(MediationConstant.KEY_ERROR_MSG));
        }
    }

    public C10537s(InterfaceC9486a interfaceC9486a) {
        this.f48028vf = interfaceC9486a;
    }

    /* JADX INFO: renamed from: t */
    public JSONObject m51477t() {
        return new JSONObject();
    }
}
