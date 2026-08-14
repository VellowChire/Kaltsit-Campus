package com.byazt.p252ab;

import android.text.TextUtils;
import com.byazt.p409hg.C8124vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ab.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1722, 80})
public class C6955w implements InterfaceC6957z {
    @Override // com.byazt.p252ab.InterfaceC6957z
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public String mo26491vf(JSONObject jSONObject, Object[] objArr) {
        if (objArr != null && objArr.length >= 2) {
            String strValueOf = String.valueOf(objArr[0]);
            if (TextUtils.isEmpty(strValueOf)) {
                return null;
            }
            try {
                JSONObject jSONObject2 = new JSONObject(strValueOf);
                String strValueOf2 = String.valueOf(objArr[1]);
                if (TextUtils.isEmpty(strValueOf2)) {
                    return null;
                }
                Object objM36532vf = C8124vf.m36529vf(strValueOf2).m36532vf(jSONObject2);
                if (TextUtils.isEmpty(String.valueOf(objM36532vf))) {
                    if (objArr.length >= 3) {
                        return String.valueOf(objArr[2]);
                    }
                    return null;
                }
                return String.valueOf(objM36532vf);
            } catch (JSONException e) {
                C8826qa.m41139vf(e);
            }
        }
        return null;
    }
}
