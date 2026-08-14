package com.smartdigimkt.p1442y4;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.smartdigimkt.p1367m3.C18238a;
import com.smartdigimkt.sdk.api.SDMSDK;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.y4.v */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC19258v implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C18238a f71036a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f71037b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f71038c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f71039d;

    public RunnableC19258v(C18238a c18238a, String str, String str2, String str3) {
        this.f71036a = c18238a;
        this.f71037b = str;
        this.f71038c = str2;
        this.f71039d = str3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        JSONObject jSONObject = new JSONObject();
        try {
            if (this.f71036a == null) {
                jSONObject.put("action", this.f71037b);
                jSONObject.put("result", this.f71038c);
                jSONObject.put("isHB", 1);
                jSONObject.put("msg", this.f71039d);
            } else {
                if (TextUtils.equals(this.f71037b, "click") && this.f71036a.f67679A) {
                    return;
                }
                C18238a c18238a = this.f71036a;
                int i = c18238a.f67693O;
                jSONObject.put("placementId", c18238a.f67705a);
                String str2 = this.f71036a.f67709c;
                str2.getClass();
                switch (str2) {
                    case "0":
                        str = "native";
                        break;
                    case "1":
                        str = "reward";
                        break;
                    case "2":
                        str = "banner";
                        break;
                    case "3":
                        str = "inter";
                        break;
                    case "4":
                        str = MediationConstant.RIT_TYPE_SPLASH;
                        break;
                    case "50":
                        str = "media_video";
                        break;
                    default:
                        str = "none";
                        break;
                }
                jSONObject.put("adType", str);
                jSONObject.put("action", this.f71037b);
                jSONObject.put("result", this.f71038c);
                jSONObject.put("adSourceId", this.f71036a.f67694P);
                jSONObject.put("networkFirmId", i);
                jSONObject.put("networkName", this.f71036a.f67690L);
                jSONObject.put("networkVersion", this.f71036a.f67689K);
                jSONObject.put("networkUnit", this.f71036a.f67692N);
                jSONObject.put("isHB", 1);
                jSONObject.put("msg", this.f71039d);
            }
        } catch (Throwable unused) {
        }
        String string = jSONObject.toString();
        if (SDMSDK.getInstance().isNetworkLogDebug()) {
            AbstractC19259w.m78358a(0, "sdm_".concat("sdk"), string);
        }
    }
}
