package com.kwad.sdk.utils.p1172c;

import android.content.Context;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.p1157k.p1158a.C15377d;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.C15631s;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.utils.c.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C15604c extends AbstractC15602a<C15377d, Context> {
    @Override // com.kwad.sdk.utils.p1172c.AbstractC15602a
    public final /* synthetic */ String dataToString(C15377d c15377d) {
        return m71303a(c15377d);
    }

    @Override // com.kwad.sdk.utils.p1172c.AbstractC15602a
    /* JADX INFO: renamed from: iA */
    public final /* synthetic */ C15377d mo71296iA(String str) {
        return m71304iC(str);
    }

    @Override // com.kwad.sdk.utils.p1172c.AbstractC15602a
    /* JADX INFO: renamed from: x */
    public final /* synthetic */ C15377d mo71297x(Context context) {
        return m71302XH();
    }

    public C15604c() {
        super("ksad_env_info");
    }

    /* JADX INFO: renamed from: a */
    private static String m71303a(C15377d c15377d) {
        try {
            return c15377d.toJson().toString();
        } catch (Throwable th) {
            C14994c.printStackTraceOnly(th);
            return "";
        }
    }

    /* JADX INFO: renamed from: iC */
    private static C15377d m71304iC(String str) {
        try {
            C15377d c15377d = new C15377d(ServiceProvider.getContext().getApplicationContext());
            c15377d.parseJson(new JSONObject(str));
            return c15377d;
        } catch (Throwable th) {
            C14994c.printStackTraceOnly(th);
            return null;
        }
    }

    /* JADX INFO: renamed from: XH */
    private static C15377d m71302XH() {
        return C15631s.m71416UE();
    }
}
