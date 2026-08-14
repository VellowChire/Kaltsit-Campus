package com.kwad.sdk.wrapper;

import android.content.Context;
import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.p1125a.C15131a;
import com.kwad.sdk.p1151g.AbstractC15342b;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15530h;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15563ar;
import com.kwad.sdk.utils.C15621i;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.wrapper.l */
/* JADX INFO: loaded from: classes5.dex */
public final class C15667l {
    private static a buc;
    private static final AtomicBoolean mHasInit = new AtomicBoolean(false);

    /* JADX INFO: renamed from: com.kwad.sdk.wrapper.l$a */
    @KsJson
    public static class a extends C15131a {
        public List<String> bue;
        public List<C26174a> bug;

        /* JADX INFO: renamed from: com.kwad.sdk.wrapper.l$a$a, reason: collision with other inner class name */
        @KsJson
        public static class C26174a extends C15131a {
            public String buh;
            public String bui;
        }
    }

    /* JADX INFO: renamed from: eN */
    public static boolean m71581eN(Context context) {
        a aVar = buc;
        if (aVar == null || C15563ar.m71001R(aVar.bue) || C15563ar.m71001R(buc.bug) || !m71579a(context, buc)) {
            return false;
        }
        for (StackTraceElement stackTraceElement : Thread.currentThread().getStackTrace()) {
            if (m71580a(stackTraceElement, buc)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m71579a(Context context, a aVar) {
        String name = context.getClass().getName();
        Iterator it = new CopyOnWriteArrayList(aVar.bue).iterator();
        while (it.hasNext()) {
            if (C15563ar.m71003a((String) it.next(), name)) {
                C14994c.m68247d("WrapperBlackHelper", "isBlackClass");
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m71580a(StackTraceElement stackTraceElement, a aVar) {
        String className = stackTraceElement.getClassName();
        String methodName = stackTraceElement.getMethodName();
        for (a.C26174a c26174a : new CopyOnWriteArrayList(aVar.bug)) {
            String str = c26174a.buh;
            String str2 = c26174a.bui;
            if (C15563ar.m71003a(str, className) && C15563ar.m71003a(str2, methodName)) {
                C14994c.m68247d("WrapperBlackHelper", "isBlackMethod");
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: Ov */
    public static void m71576Ov() {
        if (mHasInit.getAndSet(true)) {
            return;
        }
        C15621i.execute(new AbstractRunnableC15583bi() { // from class: com.kwad.sdk.wrapper.l.1
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                a unused = C15667l.buc = new a();
                try {
                    C15667l.buc.parseJson((JSONObject) ((InterfaceC15530h) ServiceProvider.get(InterfaceC15530h.class)).getAppConfigData(null, new AbstractC15342b<JSONObject, JSONObject>() { // from class: com.kwad.sdk.wrapper.l.1.1
                        @Override // com.kwad.sdk.p1151g.AbstractC15342b
                        public final /* synthetic */ JSONObject apply(JSONObject jSONObject) {
                            return m71582p(jSONObject);
                        }

                        /* JADX INFO: renamed from: p */
                        private static JSONObject m71582p(JSONObject jSONObject) {
                            if (jSONObject == null) {
                                return null;
                            }
                            jSONObject.optJSONObject("wrapperBlackConfig");
                            return null;
                        }
                    }));
                } catch (Throwable unused2) {
                }
            }
        });
    }
}
