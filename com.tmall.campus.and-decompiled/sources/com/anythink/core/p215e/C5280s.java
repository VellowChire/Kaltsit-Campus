package com.anythink.core.p215e;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p157m.C4902f;
import com.anythink.core.common.p191u.C5160f;
import com.anythink.core.common.p202v.C5196j;
import com.anythink.core.common.p202v.C5201o;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.e.s */
/* JADX INFO: loaded from: classes2.dex */
public final class C5280s {

    /* JADX INFO: renamed from: a */
    private static final String f18854a = "PrePlacementStrategy";

    /* JADX INFO: renamed from: b */
    private String f18855b;

    /* JADX INFO: renamed from: a */
    public final void m15792a(String str) {
        this.f18855b = str;
    }

    /* JADX INFO: renamed from: b */
    public final C5273l m15793b(String str) {
        String strM15791c = m15791c(str);
        if (TextUtils.isEmpty(strM15791c)) {
            return null;
        }
        try {
            C5273l c5273lM15459a = C5273l.m15459a(str, new JSONObject(strM15791c));
            c5273lM15459a.m15628a(1);
            return c5273lM15459a;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    private String m15791c(String str) {
        int i;
        int i2;
        Context contextM8317g = C4569s.m8182b().m8317g();
        if (contextM8317g != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(this.f18855b)) {
            try {
                try {
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(contextM8317g.getResources().getAssets().open(this.f18855b + File.separator + str + ".json")));
                    StringBuilder sb = new StringBuilder();
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        sb.append(line);
                    }
                    JSONObject jSONObject = new JSONObject(C5196j.m14472b(sb.toString()));
                    int iOptInt = jSONObject.optInt(C4902f.f15110M, 0);
                    if (iOptInt != 0) {
                        C5160f.m14180b("pre_s_cus_code_error", "sdk_cus_code = 0 strategy_cus_code = ".concat(String.valueOf(iOptInt)), C4569s.m8182b().m8338r());
                        return "";
                    }
                    if (!jSONObject.isNull("sdk_ver")) {
                        String string = jSONObject.getString("sdk_ver");
                        if (!TextUtils.isEmpty(string) && (i2 = Integer.parseInt(C5201o.m14605a().replace("UA_", "").replace(".", ""))) < (i = Integer.parseInt(string.replace(".", "")))) {
                            Log.e(f18854a, String.format("The sdk version(%s) must be greater than or equal to the version(%s) in the placement strategy.", Integer.valueOf(i2), Integer.valueOf(i)));
                            return "";
                        }
                    }
                    if (!jSONObject.isNull(C4902f.f15217bn)) {
                        String string2 = jSONObject.getString(C4902f.f15217bn);
                        if (!TextUtils.isEmpty(string2) && !str.equals(string2)) {
                            return "";
                        }
                    }
                    if (!jSONObject.isNull("pl_data")) {
                        return jSONObject.getJSONObject("pl_data").toString();
                    }
                } catch (IOException unused) {
                    return "";
                }
            } catch (Throwable th) {
                Log.e(f18854a, "Get pre placement strategy failed: " + th.getMessage());
            }
        }
        return "";
    }
}
