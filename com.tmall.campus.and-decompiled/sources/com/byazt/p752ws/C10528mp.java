package com.byazt.p752ws;

import androidx.annotation.Nullable;
import com.ali.user.mobile.rpc.ApiConstants;
import com.byazt.p271az.C7088k;
import com.byazt.p429ia.AbstractC8219i;
import com.byazt.p429ia.C8213cz;
import com.byazt.p429ia.C8232w;
import com.byazt.p575oy.C9407ot;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.zjs.C11074a;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ws.mp */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, TTAdConstant.VALUE_CLICK_AREA_OTHER, 1764})
public class C10528mp extends AbstractC8219i<JSONObject, JSONObject> {

    /* JADX INFO: renamed from: vf */
    public C7088k f48017vf;

    /* JADX INFO: renamed from: vf */
    public static void m51460vf(C8213cz c8213cz, C7088k c7088k) {
        c8213cz.m37276vf("sendEventCode", (AbstractC8219i<?, ?>) new C10528mp(c7088k));
    }

    public C10528mp(C7088k c7088k) {
        this.f48017vf = c7088k;
    }

    @Override // com.byazt.p429ia.AbstractC8219i
    @Nullable
    /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public JSONObject mo34650vf(JSONObject jSONObject, C8232w c8232w) throws Exception {
        C11074a c11074a;
        JSONObject jSONObject2 = new JSONObject();
        C7088k c7088k = this.f48017vf;
        if (c7088k != null && (c11074a = (C11074a) C9407ot.m44698vf(c7088k.mo28330ot(), C11074a.class)) != null) {
            HashMap map = new HashMap();
            int iOptInt = jSONObject.optInt("event_code", -1);
            if (iOptInt >= 200) {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(ApiConstants.ApiField.INFO);
                if (jSONObjectOptJSONObject != null) {
                    Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        map.put(next, jSONObjectOptJSONObject.opt(next));
                    }
                }
                c11074a.m54026vf(iOptInt, map);
            }
        }
        return jSONObject2;
    }
}
