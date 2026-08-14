package com.byazt.p752ws;

import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7116u;
import com.byazt.p429ia.AbstractC8219i;
import com.byazt.p429ia.C8213cz;
import com.byazt.p429ia.C8232w;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.C9397gn;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.taobao.android.dinamicx.eventchain.DXAtomicFTData;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ws.p */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, TTAdConstant.VALUE_CLICK_AREA_OTHER, 751})
public class C10532p extends AbstractC8219i<JSONObject, JSONObject> {

    /* JADX INFO: renamed from: a */
    public final String f48021a;

    /* JADX INFO: renamed from: vf */
    public final WeakReference<C9397gn> f48022vf;

    /* JADX INFO: renamed from: vf */
    public static void m51467vf(C8213cz c8213cz, C9397gn c9397gn) {
        c8213cz.m37276vf("interactiveStart", (AbstractC8219i<?, ?>) new C10532p(c9397gn, "interactiveStart"));
        c8213cz.m37276vf("interactiveFinish", (AbstractC8219i<?, ?>) new C10532p(c9397gn, "interactiveFinish"));
        c8213cz.m37276vf("interactiveEnd", (AbstractC8219i<?, ?>) new C10532p(c9397gn, "interactiveEnd"));
    }

    public C10532p(C9397gn c9397gn, String str) {
        this.f48022vf = new WeakReference<>(c9397gn);
        this.f48021a = str;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.byazt.p429ia.AbstractC8219i
    /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public JSONObject mo34650vf(JSONObject jSONObject, C8232w c8232w) throws Exception {
        C9397gn c9397gn;
        C7088k c7088kM44626y;
        int i;
        boolean z;
        JSONObject jSONObject2 = new JSONObject();
        if (this.f48022vf.get() == null) {
            return jSONObject2;
        }
        c9397gn = this.f48022vf.get();
        c7088kM44626y = c9397gn.m44626y();
        String str = this.f48021a;
        str.hashCode();
        i = 0;
        z = true;
        switch (str) {
            case "interactiveStart":
                c9397gn.m44549jq();
                return jSONObject2;
            case "interactiveEnd":
                c9397gn.m44578tn();
                return jSONObject2;
            case "interactiveFinish":
                try {
                    if (jSONObject.optInt(DXAtomicFTData.FT_ACTION_FINISH, 1) != 1) {
                        z = false;
                    }
                    int iM51466vf = m51466vf(c7088kM44626y, jSONObject.optInt("reduce_duration", -1));
                    if (z) {
                        c9397gn.m44530dt(iM51466vf);
                    } else {
                        i = -1;
                    }
                    jSONObject2.put("code", i);
                    jSONObject2.put("reduce_duration", iM51466vf);
                    break;
                } catch (JSONException e) {
                    C8826qa.m41139vf(e);
                }
                return jSONObject2;
            default:
                return jSONObject2;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static int m51466vf(C7088k c7088k, int i) {
        int iM28134az = c7088k != null ? c7088k.m28134az() : 0;
        if (i >= 0 && iM28134az >= 0) {
            i = Math.min(i, iM28134az);
        } else if (i < 0) {
            i = iM28134az >= 0 ? iM28134az : 0;
        }
        if (C7116u.m28879i(c7088k)) {
            return 0;
        }
        return i;
    }
}
