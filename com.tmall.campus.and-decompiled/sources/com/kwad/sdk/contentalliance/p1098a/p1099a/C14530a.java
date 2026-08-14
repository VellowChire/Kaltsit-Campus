package com.kwad.sdk.contentalliance.p1098a.p1099a;

import androidx.annotation.NonNull;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.C15627o;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.contentalliance.a.a.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C14530a {
    public long adStyle;
    public long clickTime;
    public int contentType;
    public long photoId;

    public C14530a() {
        this.clickTime = -1L;
    }

    public C14530a(@NonNull AdTemplate adTemplate, long j) {
        this.clickTime = -1L;
        this.photoId = C15136e.m69174eU(adTemplate);
        this.clickTime = j;
        this.adStyle = C15136e.m69163eJ(adTemplate);
        this.contentType = C15136e.m69164eK(adTemplate);
    }

    @NonNull
    /* JADX INFO: renamed from: cm */
    public static C14530a m67005cm(@NonNull AdTemplate adTemplate) {
        return new C14530a(adTemplate, C15627o.m71409fs(adTemplate));
    }

    /* JADX INFO: renamed from: IF */
    public final String m67006IF() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("contentType", this.contentType);
            jSONObject.put("adStyle", this.adStyle);
        } catch (JSONException e) {
            C14994c.printStackTrace(e);
        }
        return jSONObject.toString();
    }
}
