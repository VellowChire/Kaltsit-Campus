package com.kwad.components.core.innerEc.followuser;

import androidx.annotation.NonNull;
import com.kwad.components.core.innerEc.C13637f;
import com.kwad.components.offline.api.core.adInnerEc.Callback;
import com.kwad.sdk.core.network.AbstractC15096l;
import com.kwad.sdk.core.network.InterfaceC15086f;
import com.kwad.sdk.core.network.InterfaceC15087g;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.model.BaseResultData;
import com.kwad.sdk.utils.C15599by;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.innerEc.followuser.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C13641d {
    /* JADX INFO: renamed from: a */
    public static void m63473a(String str, final Callback callback) {
        final Map<String, String> mapM63463rj = C13637f.m63463rj();
        if (mapM63463rj == null) {
            m63472a(callback, "-100", "user not login");
            return;
        }
        C13639b c13639bM63474aA = m63474aA(str);
        if (c13639bM63474aA == null) {
            m63472a(callback, "-101", "params from h5 not legal: " + str);
        } else {
            final C13638a c13638aM63467az = C13638a.m63467az(c13639bM63474aA.f58850Ti);
            new AbstractC15096l<C13640c, FollowUserResultData>() { // from class: com.kwad.components.core.innerEc.followuser.d.1
                @Override // com.kwad.sdk.core.network.AbstractC15096l
                @NonNull
                public final /* synthetic */ BaseResultData parseData(String str2) {
                    return m63477aB(str2);
                }

                @NonNull
                /* JADX INFO: renamed from: aB */
                private static FollowUserResultData m63477aB(String str2) {
                    FollowUserResultData followUserResultData = new FollowUserResultData();
                    followUserResultData.parseJson(new JSONObject(str2));
                    return followUserResultData;
                }

                /* JADX INFO: Access modifiers changed from: private */
                @Override // com.kwad.sdk.core.network.AbstractC15071a
                @NonNull
                /* JADX INFO: renamed from: rq, reason: merged with bridge method [inline-methods] */
                public C13640c createRequest() {
                    return new C13640c(mapM63463rj, c13638aM63467az);
                }
            }.request(new InterfaceC15087g<C13640c, FollowUserResultData>() { // from class: com.kwad.components.core.innerEc.followuser.d.2
                @Override // com.kwad.sdk.core.network.InterfaceC15087g
                public final /* synthetic */ void onError(@NonNull InterfaceC15086f interfaceC15086f, int i, String str2) {
                    m63480m(i, str2);
                }

                @Override // com.kwad.sdk.core.network.InterfaceC15087g
                public final /* synthetic */ void onStartRequest(@NonNull InterfaceC15086f interfaceC15086f) {
                    m63479a((C13640c) interfaceC15086f);
                }

                @Override // com.kwad.sdk.core.network.InterfaceC15087g
                public final /* synthetic */ void onSuccess(@NonNull InterfaceC15086f interfaceC15086f, @NonNull BaseResultData baseResultData) {
                    m63481rr();
                }

                /* JADX INFO: renamed from: a */
                private static void m63479a(@NonNull C13640c c13640c) {
                    C14994c.m68256w("FollowUserRequestHelper", "onStartRequest: " + c13640c.getUrl());
                }

                /* JADX INFO: renamed from: rr */
                private void m63481rr() {
                    C13641d.m63471a(callback, "success");
                }

                /* JADX INFO: renamed from: m */
                private void m63480m(int i, String str2) {
                    Callback callback2 = callback;
                    StringBuilder sb = new StringBuilder();
                    sb.append(i);
                    C13641d.m63472a(callback2, sb.toString(), str2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static void m63472a(final Callback callback, final String str, final String str2) {
        C14994c.m68256w("FollowUserRequestHelper", "notifyError errorCode: " + str + ", errorMsg: " + str2);
        if (callback != null) {
            C15599by.postOnUiThread(new Runnable() { // from class: com.kwad.components.core.innerEc.followuser.d.3
                @Override // java.lang.Runnable
                public final void run() {
                    callback.onFail(str, str2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static void m63471a(final Callback callback, final String str) {
        C14994c.m68256w("FollowUserRequestHelper", "notifySuccess: ");
        if (callback != null) {
            C15599by.postOnUiThread(new Runnable() { // from class: com.kwad.components.core.innerEc.followuser.d.4
                @Override // java.lang.Runnable
                public final void run() {
                    callback.onSuccess(str);
                }
            });
        }
    }

    /* JADX INFO: renamed from: aA */
    private static C13639b m63474aA(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            C13639b c13639b = new C13639b();
            c13639b.parseJson(jSONObject);
            return c13639b;
        } catch (JSONException e) {
            C14994c.printStackTraceOnly(e);
            return null;
        }
    }
}
