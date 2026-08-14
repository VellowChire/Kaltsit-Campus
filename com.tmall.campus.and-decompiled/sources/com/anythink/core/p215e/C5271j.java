package com.anythink.core.p215e;

import android.content.Context;
import com.anythink.core.api.AdError;
import com.anythink.core.common.p121h.C4626ay;
import com.anythink.core.common.p157m.C4911o;
import com.anythink.core.common.p157m.InterfaceC4915s;
import com.anythink.core.p215e.C5270i;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.e.j */
/* JADX INFO: loaded from: classes2.dex */
public class C5271j {

    /* JADX INFO: renamed from: a */
    public static final String f18472a = "j";

    /* JADX INFO: renamed from: b */
    private static volatile C5271j f18473b;

    /* JADX INFO: renamed from: c */
    private Context f18474c;

    /* JADX INFO: renamed from: com.anythink.core.e.j$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo7406a(String str);

        /* JADX INFO: renamed from: a */
        void mo7407a(JSONObject jSONObject);
    }

    private C5271j(Context context) {
        this.f18474c = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: a */
    public static C5271j m15429a(Context context) {
        if (f18473b == null) {
            synchronized (C5271j.class) {
                try {
                    if (f18473b == null) {
                        f18473b = new C5271j(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f18473b;
    }

    /* JADX INFO: renamed from: a */
    private static C5270i m15428a(JSONObject jSONObject) {
        try {
            jSONObject.put(C5270i.b.f18465b, System.currentTimeMillis());
        } catch (Throwable unused) {
        }
        return C5270i.m15409a(jSONObject);
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m15432a(C4626ay c4626ay, final a aVar) {
        new C4911o(this.f18474c, c4626ay).mo7194a(0, new InterfaceC4915s() { // from class: com.anythink.core.e.j.1
            @Override // com.anythink.core.common.p157m.InterfaceC4915s
            public final void onLoadStart(int i) {
            }

            @Override // com.anythink.core.common.p157m.InterfaceC4915s
            public final void onLoadFinish(int i, Object obj) {
                Context unused = C5271j.this.f18474c;
                C5271j.m15430a(obj, aVar);
            }

            @Override // com.anythink.core.common.p157m.InterfaceC4915s
            public final void onLoadError(int i, String str, AdError adError) {
                a aVar2 = aVar;
                if (aVar2 != null) {
                    if (str == null) {
                        str = "Request Strategy error.";
                    }
                    aVar2.mo7406a(str);
                }
            }

            @Override // com.anythink.core.common.p157m.InterfaceC4915s
            public final void onLoadCanceled(int i) {
                a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.mo7406a("Request cancel");
                }
            }
        });
    }

    /* JADX INFO: renamed from: b */
    private static void m15431b(Object obj, a aVar) {
        if (!(obj instanceof JSONObject)) {
            if (aVar != null) {
                aVar.mo7406a("get mediation adapter Strategy error");
            }
        } else {
            JSONObject jSONObject = (JSONObject) obj;
            m15428a(jSONObject);
            if (aVar != null) {
                aVar.mo7407a(jSONObject);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m15430a(Object obj, a aVar) {
        if (!(obj instanceof JSONObject)) {
            if (aVar != null) {
                aVar.mo7406a("get mediation adapter Strategy error");
            }
        } else {
            JSONObject jSONObject = (JSONObject) obj;
            m15428a(jSONObject);
            if (aVar != null) {
                aVar.mo7407a(jSONObject);
            }
        }
    }
}
