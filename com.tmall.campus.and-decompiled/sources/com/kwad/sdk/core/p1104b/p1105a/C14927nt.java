package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.core.response.model.LiveInfo;
import com.kwad.sdk.utils.C15548ac;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.nt */
/* JADX INFO: loaded from: classes5.dex */
public final class C14927nt implements InterfaceC14990d<LiveInfo.User> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67975a((LiveInfo.User) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67976b((LiveInfo.User) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67975a(LiveInfo.User user, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        user.headurls = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("headurls");
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                LiveInfo.User.HeadUrl headUrl = new LiveInfo.User.HeadUrl();
                headUrl.parseJson(jSONArrayOptJSONArray.optJSONObject(i));
                user.headurls.add(headUrl);
            }
        }
        user.user_id = jSONObject.optLong("user_id");
        user.user_name = jSONObject.optString("user_name");
        if (JSONObject.NULL.toString().equals(user.user_name)) {
            user.user_name = "";
        }
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67976b(LiveInfo.User user, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        C15548ac.putValue(jSONObject, "headurls", user.headurls);
        long j = user.user_id;
        if (j != 0) {
            C15548ac.putValue(jSONObject, "user_id", j);
        }
        String str = user.user_name;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "user_name", user.user_name);
        }
        return jSONObject;
    }
}
