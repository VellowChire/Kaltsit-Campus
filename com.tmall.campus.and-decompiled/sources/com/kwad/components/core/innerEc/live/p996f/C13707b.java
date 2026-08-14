package com.kwad.components.core.innerEc.live.p996f;

import com.ksad.json.annotation.KsJson;
import com.kwad.components.offline.api.core.utils.JsonHelper;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.p1125a.C15131a;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.innerEc.live.f.b */
/* JADX INFO: loaded from: classes5.dex */
@KsJson
public class C13707b extends C15131a {

    /* JADX INFO: renamed from: XA */
    public boolean f59148XA;

    /* JADX INFO: renamed from: XB */
    public boolean f59149XB;

    /* JADX INFO: renamed from: XC */
    public String f59150XC;

    /* JADX INFO: renamed from: XD */
    public boolean f59151XD;

    /* JADX INFO: renamed from: XE */
    public long f59152XE;

    /* JADX INFO: renamed from: XF */
    public boolean f59153XF;

    /* JADX INFO: renamed from: XG */
    public String f59154XG;

    /* JADX INFO: renamed from: Xv */
    public String f59155Xv;

    /* JADX INFO: renamed from: Xw */
    public long f59156Xw;

    /* JADX INFO: renamed from: Xx */
    public String f59157Xx;

    /* JADX INFO: renamed from: Xy */
    public String f59158Xy;

    /* JADX INFO: renamed from: Xz */
    public Map<String, String> f59159Xz;
    public int action;

    @Override // com.kwad.sdk.core.response.p1125a.C15131a, com.kwad.sdk.core.InterfaceC14555b
    public JSONObject toJson() {
        JSONObject json = super.toJson();
        if (this.f59159Xz != null) {
            try {
                JsonHelper.putValue(json, "throughInfo", new JSONObject((Map<?, ?>) this.f59159Xz));
            } catch (Throwable th) {
                C14994c.printStackTrace(th);
            }
        }
        return json;
    }
}
