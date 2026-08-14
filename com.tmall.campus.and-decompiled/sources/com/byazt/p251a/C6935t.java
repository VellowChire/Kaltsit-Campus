package com.byazt.p251a;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.byazt.p425hx.C8187vf;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.a.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 63, 15})
public class C6935t extends AbstractC6936vf {

    /* JADX INFO: renamed from: dt */
    public final JSONObject f28118dt;

    public C6935t(Context context, C8187vf c8187vf, String str, JSONObject jSONObject) {
        super(context, c8187vf, str);
        this.f28118dt = jSONObject;
    }

    @Override // com.byazt.p251a.InterfaceC6931i
    /* JADX INFO: renamed from: a */
    public Intent mo26484a() {
        String strOptString = this.f28118dt.optString("action");
        String strOptString2 = this.f28118dt.optString("category");
        int iOptInt = this.f28118dt.optInt("flags", 1342210048);
        String strOptString3 = this.f28118dt.optString("path_extra_key");
        String strOptString4 = this.f28118dt.optString("path_data_key");
        JSONObject jSONObjectOptJSONObject = this.f28118dt.optJSONObject("extra");
        JSONObject jSONObjectOptJSONObject2 = this.f28118dt.optJSONObject("extra_type");
        if (TextUtils.isEmpty(strOptString)) {
            return null;
        }
        Intent intent = new Intent(strOptString);
        if (!TextUtils.isEmpty(strOptString2)) {
            intent.addCategory(strOptString2);
        }
        if (!TextUtils.isEmpty(strOptString4)) {
            try {
                intent.setData(Uri.parse(String.format(strOptString4, this.f28120t)));
            } catch (Throwable unused) {
            }
        }
        intent.setFlags(iOptInt);
        if (!TextUtils.isEmpty(strOptString3)) {
            intent.putExtra(strOptString3, this.f28120t);
        }
        m26488vf(intent, jSONObjectOptJSONObject, jSONObjectOptJSONObject2);
        return intent;
    }

    /* JADX INFO: renamed from: vf */
    private static void m26488vf(@NonNull Intent intent, JSONObject jSONObject, JSONObject jSONObject2) {
        Iterator<String> itKeys;
        if (jSONObject == null || jSONObject2 == null || jSONObject.length() != jSONObject2.length() || intent == null || (itKeys = jSONObject.keys()) == null) {
            return;
        }
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String strOptString = jSONObject2.optString(next);
            if (strOptString != null) {
                m26489vf(jSONObject, next, strOptString, intent);
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private static void m26489vf(JSONObject jSONObject, String str, String str2, Intent intent) {
        str2.hashCode();
        switch (str2) {
            case "double":
                intent.putExtra(str, jSONObject.optDouble(str));
                break;
            case "string":
                intent.putExtra(str, jSONObject.optString(str));
                break;
            case "int":
                intent.putExtra(str, jSONObject.optInt(str));
                break;
            case "long":
                intent.putExtra(str, jSONObject.optLong(str));
                break;
            case "boolean":
                intent.putExtra(str, jSONObject.optBoolean(str));
                break;
        }
    }
}
