package com.kwad.sdk.core.report;

import android.text.TextUtils;
import com.kwad.sdk.C15352i;
import com.kwad.sdk.core.network.AbstractC15084d;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.utils.C15548ac;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.report.f */
/* JADX INFO: loaded from: classes5.dex */
public final class C15108f extends AbstractC15084d {
    protected String aVj;

    @Override // com.kwad.sdk.core.network.AbstractC15084d
    public final boolean enablePrivateInfoObtain() {
        return true;
    }

    @Override // com.kwad.sdk.core.network.AbstractC15076b, com.kwad.sdk.core.network.InterfaceC15086f
    public final JSONObject getBody() {
        if (encryptDisable() && !TextUtils.isEmpty(this.aVj)) {
            putBody("actionListString", this.aVj);
        }
        return super.getBody();
    }

    @Override // com.kwad.sdk.core.network.AbstractC15076b
    public final String getBodyParamsString() {
        String bodyParamsString = super.getBodyParamsString();
        try {
            if (TextUtils.isEmpty(this.aVj)) {
                return bodyParamsString;
            }
            StringBuilder sb = new StringBuilder(bodyParamsString);
            sb.insert(sb.length() - 1, this.aVj);
            return sb.toString();
        } catch (Exception e) {
            C14994c.printStackTrace(e);
            return bodyParamsString;
        }
    }

    public C15108f(List<C15116n> list) {
        this.aVj = "";
        if (list == null || list.size() <= 0) {
            return;
        }
        JSONArray jSONArray = new JSONArray();
        Iterator<C15116n> it = list.iterator();
        while (it.hasNext()) {
            C15548ac.m70814a(jSONArray, it.next().buildReportData());
        }
        putBody("actionList", jSONArray);
    }

    public C15108f(String str) {
        this.aVj = str;
    }

    @Override // com.kwad.sdk.core.network.AbstractC15076b, com.kwad.sdk.core.network.InterfaceC15086f
    public final String getUrl() {
        return C15352i.m69955EQ();
    }
}
