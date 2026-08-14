package com.byazt.p752ws;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.byazt.p271az.C7088k;
import com.byazt.p429ia.AbstractC8219i;
import com.byazt.p429ia.C8213cz;
import com.byazt.p429ia.C8232w;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.core.activity.base.TTDelegateActivity;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ws.td */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, TTAdConstant.VALUE_CLICK_AREA_OTHER, 84})
public class C10540td extends AbstractC8219i<JSONObject, JSONObject> {

    /* JADX INFO: renamed from: a */
    public C7088k f48032a;

    /* JADX INFO: renamed from: vf */
    public Context f48033vf;

    public C10540td(Context context, C7088k c7088k) {
        this.f48033vf = context;
        this.f48032a = c7088k;
    }

    /* JADX INFO: renamed from: vf */
    public static void m51483vf(C8213cz c8213cz, Context context, C7088k c7088k) {
        c8213cz.m37276vf("openNewCommonWebPage", (AbstractC8219i<?, ?>) new C10540td(context, c7088k));
    }

    @Override // com.byazt.p429ia.AbstractC8219i
    /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public JSONObject mo34650vf(@NonNull JSONObject jSONObject, @NonNull C8232w c8232w) throws Exception {
        try {
            String strOptString = jSONObject.optString("web_url");
            String strOptString2 = jSONObject.optString("web_title");
            if (TextUtils.isEmpty(strOptString)) {
                return null;
            }
            if (TextUtils.isEmpty(strOptString2)) {
                strOptString2 = "";
            }
            TTDelegateActivity.m55471dt(this.f48033vf, strOptString, strOptString2);
            return null;
        } catch (Throwable th) {
            C8826qa.m41125dt("OpenNewWebPageMethod", "method:" + th.getMessage());
            return null;
        }
    }
}
