package com.byazt.p752ws;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.byazt.lrx.SSWebView;
import com.byazt.p399gv.C8075y;
import com.byazt.p429ia.AbstractC8219i;
import com.byazt.p429ia.C8213cz;
import com.byazt.p429ia.C8232w;
import com.byazt.p491kv.InterfaceC8719g;
import com.byazt.p575oy.C9397gn;
import com.byazt.p575oy.C9411r;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ws.yq */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, TTAdConstant.VALUE_CLICK_AREA_OTHER, 737})
public class C10547yq extends AbstractC8219i<JSONObject, JSONObject> {

    /* JADX INFO: renamed from: a */
    public String f48056a;

    /* JADX INFO: renamed from: t */
    public C9397gn f48057t;

    /* JADX INFO: renamed from: vf */
    public SSWebView f48058vf;

    /* JADX INFO: renamed from: vf */
    public static void m51497vf(C8213cz c8213cz, SSWebView sSWebView, C9397gn c9397gn) {
        c8213cz.m37276vf("closeWebview", (AbstractC8219i<?, ?>) new C10547yq(sSWebView, "closeWebview", c9397gn));
        c8213cz.m37276vf("makeVisible", (AbstractC8219i<?, ?>) new C10547yq(sSWebView, "makeVisible", c9397gn));
        c8213cz.m37276vf("getCurrentVisibleState", (AbstractC8219i<?, ?>) new C10547yq(sSWebView, "getCurrentVisibleState", c9397gn));
        c8213cz.m37276vf("changeSize", (AbstractC8219i<?, ?>) new C10547yq(sSWebView, "changeSize", c9397gn));
        c8213cz.m37276vf("changeFrame", (AbstractC8219i<?, ?>) new C10547yq(sSWebView, "changeFrame", c9397gn));
    }

    public C10547yq(SSWebView sSWebView, String str, C9397gn c9397gn) {
        this.f48058vf = sSWebView;
        this.f48056a = str;
        this.f48057t = c9397gn;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.byazt.p429ia.AbstractC8219i
    @Nullable
    /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public JSONObject mo34650vf(@NonNull JSONObject jSONObject, @NonNull C8232w c8232w) throws Exception {
        JSONObject jSONObject2;
        int iOptInt;
        int iOptInt2;
        int iOptInt3;
        jSONObject2 = new JSONObject();
        String str = this.f48056a;
        str.hashCode();
        switch (str) {
            case "changeSize":
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("size");
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() == 2) {
                    int iOptInt4 = jSONArrayOptJSONArray.optInt(0);
                    int iOptInt5 = jSONArrayOptJSONArray.optInt(1);
                    C9397gn c9397gn = this.f48057t;
                    if (c9397gn != null) {
                        c9397gn.m44606vf(iOptInt4, iOptInt5);
                    }
                }
                return jSONObject2;
            case "changeFrame":
                JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("point");
                JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("size");
                int iOptInt6 = Integer.MAX_VALUE;
                if (jSONArrayOptJSONArray2 == null || jSONArrayOptJSONArray2.length() != 2) {
                    iOptInt = Integer.MAX_VALUE;
                    iOptInt2 = Integer.MAX_VALUE;
                } else {
                    iOptInt2 = jSONArrayOptJSONArray2.optInt(0);
                    iOptInt = jSONArrayOptJSONArray2.optInt(1);
                }
                if (jSONArrayOptJSONArray3 == null || jSONArrayOptJSONArray3.length() != 2) {
                    iOptInt3 = Integer.MAX_VALUE;
                } else {
                    iOptInt6 = jSONArrayOptJSONArray3.optInt(0);
                    iOptInt3 = jSONArrayOptJSONArray3.optInt(1);
                }
                C9397gn c9397gn2 = this.f48057t;
                if (c9397gn2 != null) {
                    c9397gn2.m44607vf(iOptInt2, iOptInt, iOptInt6, iOptInt3);
                }
                return jSONObject2;
            case "getCurrentVisibleState":
                jSONObject2.put("visibleState", !C9411r.m44710a(this.f48058vf, 50, 5) ? 1 : 0);
                return jSONObject2;
            case "closeWebview":
                C8075y.m36205vf(new Runnable() { // from class: com.byazt.ws.yq.1
                    @Override // java.lang.Runnable
                    public void run() {
                        C10547yq.this.f48058vf.setVisibility(8);
                    }
                });
                InterfaceC8719g interfaceC8719gM44569t = this.f48057t.m44569t();
                if (interfaceC8719gM44569t != null) {
                    interfaceC8719gM44569t.mo40369a();
                    jSONObject2.put("success", true);
                } else {
                    jSONObject2.put("success", false);
                }
                return jSONObject2;
            case "makeVisible":
                if (this.f48058vf != null) {
                    jSONObject2.put("success", true);
                    C8075y.m36205vf(new Runnable() { // from class: com.byazt.ws.yq.2
                        @Override // java.lang.Runnable
                        public void run() {
                            if (C10547yq.this.f48058vf != null) {
                                C10547yq.this.f48058vf.setVisibility(0);
                            }
                            InterfaceC8719g interfaceC8719gM44569t2 = C10547yq.this.f48057t.m44569t();
                            if (interfaceC8719gM44569t2 != null) {
                                interfaceC8719gM44569t2.mo40368L_();
                            }
                        }
                    });
                } else {
                    jSONObject2.put("success", false);
                }
                return jSONObject2;
            default:
                return jSONObject2;
        }
    }
}
