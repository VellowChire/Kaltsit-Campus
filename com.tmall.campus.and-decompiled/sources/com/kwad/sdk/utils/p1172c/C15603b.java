package com.kwad.sdk.utils.p1172c;

import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.request.model.C15125b;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.utils.c.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C15603b extends AbstractC15602a<C15125b, a> {

    /* JADX INFO: renamed from: com.kwad.sdk.utils.c.b$a */
    public static class a {
        public int aXf;
        public boolean bsM;
    }

    @Override // com.kwad.sdk.utils.p1172c.AbstractC15602a
    public final /* synthetic */ String dataToString(C15125b c15125b) {
        return m71299a(c15125b);
    }

    @Override // com.kwad.sdk.utils.p1172c.AbstractC15602a
    /* JADX INFO: renamed from: iA */
    public final /* synthetic */ C15125b mo71296iA(String str) {
        return m71301iB(str);
    }

    @Override // com.kwad.sdk.utils.p1172c.AbstractC15602a
    /* JADX INFO: renamed from: x */
    public final /* synthetic */ C15125b mo71297x(a aVar) {
        return m71298a(aVar);
    }

    public C15603b() {
        super("ksad_device_info");
    }

    /* JADX INFO: renamed from: a */
    private static String m71299a(C15125b c15125b) {
        if (c15125b == null) {
            return null;
        }
        try {
            return c15125b.toJson().toString();
        } catch (Exception e) {
            C14994c.printStackTraceOnly(e);
            return null;
        }
    }

    /* JADX INFO: renamed from: iB */
    private static C15125b m71301iB(String str) {
        try {
            C15125b c15125b = new C15125b();
            c15125b.parseJson(new JSONObject(str));
            return c15125b;
        } catch (Exception e) {
            C14994c.printStackTraceOnly(e);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.kwad.sdk.utils.p1172c.AbstractC15602a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void mo71295b(C15125b c15125b, a aVar) {
        super.mo71295b(c15125b, aVar);
        c15125b.m68760i(aVar.bsM, aVar.aXf);
    }

    /* JADX INFO: renamed from: a */
    private static C15125b m71298a(a aVar) {
        if (aVar == null) {
            return null;
        }
        return C15125b.m68759h(aVar.bsM, aVar.aXf);
    }
}
