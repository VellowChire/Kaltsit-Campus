package com.byazt.p752ws;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7108qa;
import com.byazt.p429ia.AbstractC8219i;
import com.byazt.p429ia.C8213cz;
import com.byazt.p429ia.C8232w;
import com.byazt.p491kv.InterfaceC8719g;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.C9397gn;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ws.fo */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, TTAdConstant.VALUE_CLICK_AREA_OTHER, 88})
public class C10515fo extends AbstractC8219i<JSONObject, JSONObject> {

    /* JADX INFO: renamed from: a */
    public C9397gn f47995a;

    /* JADX INFO: renamed from: t */
    public String f47996t;

    /* JADX INFO: renamed from: vf */
    public C7088k f47997vf;

    /* JADX INFO: renamed from: vf */
    public static void m51445vf(C8213cz c8213cz, C7088k c7088k, C9397gn c9397gn) {
        c8213cz.m37276vf("getEstimatedInteractionAreaInfo", (AbstractC8219i<?, ?>) new C10515fo(c7088k, c9397gn, "getEstimatedInteractionAreaInfo"));
        c8213cz.m37276vf("interactionAreaInfo", (AbstractC8219i<?, ?>) new C10515fo(c7088k, c9397gn, "interactionAreaInfo"));
    }

    public C10515fo(C7088k c7088k, C9397gn c9397gn, String str) {
        this.f47997vf = c7088k;
        this.f47995a = c9397gn;
        this.f47996t = str;
    }

    @Override // com.byazt.p429ia.AbstractC8219i
    @Nullable
    /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public JSONObject mo34650vf(@NonNull JSONObject jSONObject, @NonNull C8232w c8232w) throws Exception {
        C7108qa c7108qaM28747vf;
        C7108qa c7108qaM28747vf2;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        InterfaceC8719g interfaceC8719gM44569t = this.f47995a.m44569t();
        String str = this.f47996t;
        str.hashCode();
        if (str.equals("interactionAreaInfo")) {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("areas");
            if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0 || (jSONObject3 = jSONArrayOptJSONArray.getJSONObject(0)) == null) {
                c7108qaM28747vf = null;
                c7108qaM28747vf2 = null;
            } else {
                c7108qaM28747vf = C7108qa.m28747vf(jSONObject3);
                if (interfaceC8719gM44569t != null) {
                    interfaceC8719gM44569t.setEasyPlayInteractionAreaInfo(c7108qaM28747vf);
                    c7108qaM28747vf2 = C7108qa.m28747vf(interfaceC8719gM44569t.getEstimatedInteractionAreaInfo());
                } else {
                    c7108qaM28747vf2 = null;
                }
            }
            if (c7108qaM28747vf2 == null) {
                if (interfaceC8719gM44569t != null) {
                    interfaceC8719gM44569t.mo40376vf(C7108qa.m28745a(null, c7108qaM28747vf), 1.0d);
                    this.f47995a.mo41240a("canMakeVisiable", (JSONObject) null);
                }
            } else if (c7108qaM28747vf == null) {
                interfaceC8719gM44569t.mo40376vf(null, -1.0d);
                interfaceC8719gM44569t.mo40373t();
                this.f47995a.mo41240a("expressWebviewRecycle", (JSONObject) null);
            } else {
                double dM28746vf = C7108qa.m28746vf(c7108qaM28747vf2, c7108qaM28747vf);
                double d = c7108qaM28747vf.f29497t * c7108qaM28747vf.f29496dt;
                double d2 = c7108qaM28747vf2.f29497t * c7108qaM28747vf2.f29496dt;
                if (d2 == 0.0d) {
                    interfaceC8719gM44569t.mo40376vf(C7108qa.m28745a(c7108qaM28747vf2, c7108qaM28747vf), 1.0d);
                    jSONObject2 = null;
                    this.f47995a.mo41240a("canMakeVisiable", (JSONObject) null);
                } else {
                    jSONObject2 = null;
                    if (d == 0.0d) {
                        interfaceC8719gM44569t.mo40376vf(null, -1.0d);
                        interfaceC8719gM44569t.mo40373t();
                        this.f47995a.mo41240a("expressWebviewRecycle", (JSONObject) null);
                    } else {
                        double d3 = dM28746vf / d;
                        boolean z = d3 >= 0.8d;
                        C8826qa.m41136vf("xeasy", "A:" + d2 + " B:" + d + " o:" + dM28746vf + " R:" + d3);
                        if (!z) {
                            interfaceC8719gM44569t.mo40376vf(null, -1.0d);
                            interfaceC8719gM44569t.mo40373t();
                            this.f47995a.mo41240a("expressWebviewRecycle", (JSONObject) null);
                            return null;
                        }
                        interfaceC8719gM44569t.mo40376vf(C7108qa.m28745a(c7108qaM28747vf2, c7108qaM28747vf), (dM28746vf - d2) / d2);
                        this.f47995a.mo41240a("canMakeVisiable", (JSONObject) null);
                        return null;
                    }
                }
                return jSONObject2;
            }
        } else if (str.equals("getEstimatedInteractionAreaInfo") && interfaceC8719gM44569t != null) {
            return interfaceC8719gM44569t.getEstimatedInteractionAreaInfo();
        }
        return null;
    }
}
