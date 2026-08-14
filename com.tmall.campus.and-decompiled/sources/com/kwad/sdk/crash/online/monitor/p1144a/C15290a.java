package com.kwad.sdk.crash.online.monitor.p1144a;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.response.p1125a.C15131a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.crash.online.monitor.a.a */
/* JADX INFO: loaded from: classes5.dex */
@KsJson
public class C15290a extends C15131a {
    public double aJV;
    public List<String> bfn = new ArrayList();
    public List<String> bfo = new ArrayList();
    public List<String> bfp = new ArrayList();
    public List<String> bfq = new ArrayList();
    public List<C15291b> bfr = new ArrayList();
    public Map<String, C15291b> bfs = new HashMap();
    public int bft;
    public int bfu;
    public int bfv;

    @Override // com.kwad.sdk.core.response.p1125a.C15131a
    public void afterParseJson(JSONObject jSONObject) {
        super.afterParseJson(jSONObject);
        List<C15291b> list = this.bfr;
        if (list != null) {
            for (C15291b c15291b : list) {
                this.bfs.put(c15291b.appId, c15291b);
            }
            this.bfr.clear();
        }
    }

    /* JADX INFO: renamed from: QC */
    public final boolean m69725QC() {
        return (this.bfv & 4) != 0;
    }

    /* JADX INFO: renamed from: QD */
    public final boolean m69726QD() {
        return (this.bfv & 1) != 0;
    }

    /* JADX INFO: renamed from: QE */
    public final boolean m69727QE() {
        return (this.bfv & 2) != 0;
    }

    /* JADX INFO: renamed from: QF */
    public final boolean m69728QF() {
        return this.bfv == 0;
    }

    @Nullable
    /* JADX INFO: renamed from: gB */
    public final C15291b m69729gB(String str) {
        if (this.bfs == null) {
            return null;
        }
        C15291b c15291b = TextUtils.isEmpty(str) ? null : this.bfs.get(str);
        return c15291b == null ? this.bfs.get("000000000") : c15291b;
    }
}
