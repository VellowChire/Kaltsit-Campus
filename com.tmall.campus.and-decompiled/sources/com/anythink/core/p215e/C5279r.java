package com.anythink.core.p215e;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p183r.C5084g;
import com.anythink.core.common.p202v.C5196j;
import com.anythink.core.p215e.C5263b;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.e.r */
/* JADX INFO: loaded from: classes2.dex */
public class C5279r {

    /* JADX INFO: renamed from: a */
    private static final String f18852a = "r";

    /* JADX INFO: renamed from: b */
    private String f18853b;

    /* JADX INFO: renamed from: a */
    public final void m15789a(String str) {
        this.f18853b = str;
    }

    /* JADX INFO: renamed from: b */
    public final C5263b m15790b(String str) {
        Looper.myLooper();
        Looper.getMainLooper();
        try {
            String strM15788c = m15788c(str);
            if (TextUtils.isEmpty(strM15788c)) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(strM15788c);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(C5263b.a.f18369k);
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("st");
            C5084g c5084gM13403a = C5084g.m13403a(jSONObjectOptJSONObject);
            C5263b c5263b = new C5263b();
            if (c5084gM13403a != null) {
                c5084gM13403a.m13419l();
                c5263b.m15204a(c5084gM13403a);
            }
            if (jSONObjectOptJSONObject2 != null) {
                C5263b.m15093a(c5263b, jSONObjectOptJSONObject2);
            }
            return c5263b;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    private String m15788c(String str) {
        try {
            Context contextM8317g = C4569s.m8182b().m8317g();
            if (contextM8317g != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(this.f18853b)) {
                try {
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(contextM8317g.getResources().getAssets().open(this.f18853b + File.separator + str + ".json")));
                    StringBuilder sb = new StringBuilder();
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line != null) {
                            sb.append(line);
                        } else {
                            return C5196j.m14472b(sb.toString());
                        }
                    }
                } catch (IOException unused) {
                }
            }
            return "";
        } catch (Exception e) {
            Log.e(f18852a, "getPreAppStrategyStr() >>> error: " + e.getMessage());
            return "";
        }
    }
}
