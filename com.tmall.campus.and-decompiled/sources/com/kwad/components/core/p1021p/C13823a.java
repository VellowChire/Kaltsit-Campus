package com.kwad.components.core.p1021p;

import android.content.Context;
import androidx.annotation.NonNull;
import com.kwad.components.core.proxy.p1031a.C13910b;
import com.kwad.components.offline.api.BuildConfig;
import com.kwad.sdk.collector.C14455f;
import com.kwad.sdk.components.C14513d;
import com.kwad.sdk.components.InterfaceC14525p;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.report.C15109g;
import com.kwad.sdk.core.report.C15116n;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.internal.api.SceneImpl;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15548ac;
import com.kwad.sdk.utils.C15621i;
import com.kwad.sdk.utils.C15627o;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.p.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13823a {
    private static boolean ajy = false;

    /* JADX INFO: renamed from: com.kwad.components.core.p.a$a */
    public static final class a {
        private static final C13823a ajA = new C13823a();
    }

    /* JADX INFO: renamed from: vL */
    public static C13823a m64115vL() {
        return a.ajA;
    }

    /* JADX INFO: renamed from: S */
    public static C15116n m64112S(long j) {
        return new C15116n(j);
    }

    /* JADX INFO: renamed from: b */
    private static C15116n m64114b(long j, AdTemplate adTemplate) {
        return new C15116n(j, adTemplate);
    }

    /* JADX INFO: renamed from: a */
    private static C15116n m64113a(long j, AdTemplate adTemplate, String str) {
        return new C15116n(j, adTemplate, str);
    }

    /* JADX INFO: renamed from: vM */
    public final void m64144vM() {
        if (ajy) {
            return;
        }
        ajy = true;
        C15621i.execute(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.p.a.1
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C15116n c15116nM64112S = C13823a.m64112S(8L);
                c15116nM64112S.aWm = C14455f.m66698Ia();
                C15109g.m68717a(c15116nM64112S);
            }
        });
    }

    /* JADX INFO: renamed from: aL */
    public final void m64123aL(Context context) {
        C15116n c15116nM64112S = m64112S(11L);
        InterfaceC14525p interfaceC14525p = (InterfaceC14525p) C14513d.m67002f(InterfaceC14525p.class);
        if (interfaceC14525p != null) {
            JSONArray[] jSONArrayArrMo60090b = interfaceC14525p.mo60090b(context, C14969e.m68084FL());
            c15116nM64112S.aVE = jSONArrayArrMo60090b[0];
            c15116nM64112S.aVF = jSONArrayArrMo60090b[1];
            C15109g.m68717a(c15116nM64112S);
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m64141l(@NonNull AdTemplate adTemplate, int i, int i2) {
        C15116n c15116nM64114b = m64114b(12006L, adTemplate);
        c15116nM64114b.aqR = i;
        c15116nM64114b.aMA = i2;
        C15109g.m68717a(c15116nM64114b);
    }

    /* JADX INFO: renamed from: a */
    public final void m64120a(@NonNull AdTemplate adTemplate, String str, String str2) {
        C15116n c15116nM64114b = m64114b(10003L, adTemplate);
        c15116nM64114b.aVL = str;
        c15116nM64114b.errorMsg = str2;
        C15109g.m68717a(c15116nM64114b);
    }

    /* JADX INFO: renamed from: m */
    public final void m64142m(@NonNull AdTemplate adTemplate, int i, int i2) {
        C15116n c15116nM64114b = m64114b(10002L, adTemplate);
        c15116nM64114b.m68730Nd();
        if (C15136e.m69160eG(adTemplate)) {
            c15116nM64114b.aVL = C15132a.m68775M(C15136e.m69168eO(adTemplate));
        } else {
            c15116nM64114b.aVL = C15136e.m69170eQ(adTemplate);
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("what", i);
            jSONObject.put("extra", i2);
            c15116nM64114b.errorMsg = jSONObject.toString();
        } catch (JSONException e) {
            C14994c.printStackTraceOnly(e);
        }
        C15109g.m68717a(c15116nM64114b);
    }

    /* JADX INFO: renamed from: b */
    public final void m64124b(@NonNull AdTemplate adTemplate, String str, String str2) {
        C15116n c15116nM64114b = m64114b(10005L, adTemplate);
        if (C15136e.m69160eG(adTemplate)) {
            c15116nM64114b.aVL = C15132a.m68775M(C15136e.m69168eO(adTemplate));
        } else {
            c15116nM64114b.aVL = C15136e.m69170eQ(adTemplate);
        }
        c15116nM64114b.aVL = str;
        c15116nM64114b.errorMsg = str2;
        C15109g.m68717a(c15116nM64114b);
    }

    /* JADX INFO: renamed from: bd */
    public final void m64127bd(@NonNull AdTemplate adTemplate) {
        C15109g.m68717a(m64114b(10007L, adTemplate));
    }

    /* JADX INFO: renamed from: c */
    public final void m64131c(@NonNull JSONArray jSONArray) {
        C15116n c15116nM64112S = m64112S(10200L);
        c15116nM64112S.aVQ = jSONArray;
        C15109g.m68717a(c15116nM64112S);
    }

    /* JADX INFO: renamed from: e */
    public final void m64133e(@NonNull JSONObject jSONObject, int i) {
        C15116n c15116nM64112S = m64112S(10201L);
        C15548ac.putValue(jSONObject, "appChangeType", i);
        c15116nM64112S.aVP = jSONObject;
        C15109g.m68717a(c15116nM64112S);
    }

    /* JADX INFO: renamed from: vN */
    public final void m64145vN() {
        C15109g.m68717a(m64112S(10101L));
    }

    /* JADX INFO: renamed from: bQ */
    public final void m64125bQ(int i) {
        C15116n c15116nM64112S = m64112S(10104L);
        c15116nM64112S.aVM = i;
        C15109g.m68717a(c15116nM64112S);
    }

    /* JADX INFO: renamed from: a */
    public final void m64116a(int i, @NonNull AdTemplate adTemplate, String str) {
        C15109g.m68717a(m64113a(i, adTemplate, str));
    }

    /* JADX INFO: renamed from: vO */
    public final void m64146vO() {
        C15109g.m68717a(m64112S(10106L));
    }

    /* JADX INFO: renamed from: bR */
    public final void m64126bR(int i) {
        C15116n c15116nM64112S = m64112S(10107L);
        c15116nM64112S.aVN = i;
        C15109g.m68717a(c15116nM64112S);
    }

    /* JADX INFO: renamed from: i */
    public final void m64137i(AdTemplate adTemplate, int i) {
        C15116n c15116nM64114b = m64114b(10108L, adTemplate);
        c15116nM64114b.aVN = i;
        C15109g.m68717a(c15116nM64114b);
    }

    /* JADX INFO: renamed from: g */
    public final void m64134g(AdTemplate adTemplate, int i, String str) {
        C15116n c15116nM64114b = m64114b(10109L, adTemplate);
        c15116nM64114b.aVN = 1;
        c15116nM64114b.aVO = str;
        C15109g.m68717a(c15116nM64114b);
    }

    /* JADX INFO: renamed from: a */
    public final void m64119a(@NonNull AdTemplate adTemplate, long j, long j2, int i) {
        C15116n c15116nM64114b = m64114b(10203L, adTemplate);
        c15116nM64114b.apv = j;
        c15116nM64114b.blockDuration = j2;
        c15116nM64114b.aVB = i;
        C15109g.m68717a(c15116nM64114b);
    }

    /* JADX INFO: renamed from: h */
    public final void m64136h(@NonNull AdTemplate adTemplate, long j) {
        C15116n c15116nM64114b = m64114b(10202L, adTemplate);
        c15116nM64114b.aVU = j;
        C15109g.m68717a(c15116nM64114b);
    }

    /* JADX INFO: renamed from: a */
    public final void m64122a(boolean z, List<Integer> list) {
        C15116n c15116nM64112S = m64112S(10204L);
        c15116nM64112S.aVW = z;
        if (list.size() > 0) {
            JSONArray jSONArray = new JSONArray();
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next());
            }
            c15116nM64112S.aVV = jSONArray;
        }
        C15109g.m68717a(c15116nM64112S);
    }

    /* JADX INFO: renamed from: a */
    public final void m64121a(SceneImpl sceneImpl, boolean z, String str) {
        C15116n c15116nM64112S = m64112S(10216L);
        c15116nM64112S.aVW = z;
        c15116nM64112S.aVX = str;
        c15116nM64112S.adScene = sceneImpl;
        C15109g.m68717a(c15116nM64112S);
    }

    /* JADX INFO: renamed from: i */
    public final void m64138i(AdTemplate adTemplate, long j) {
        C15116n c15116nM64114b = m64114b(10206L, adTemplate);
        c15116nM64114b.aWk = j;
        C15109g.m68717a(c15116nM64114b);
    }

    /* JADX INFO: renamed from: j */
    public final void m64140j(AdTemplate adTemplate, long j) {
        C15116n c15116nM64114b = m64114b(10207L, adTemplate);
        c15116nM64114b.aWl = j;
        C15109g.m68717a(c15116nM64114b);
    }

    /* JADX INFO: renamed from: be */
    public final void m64128be(@NonNull AdTemplate adTemplate) {
        C15109g.m68717a(m64114b(10208L, adTemplate));
    }

    /* JADX INFO: renamed from: bf */
    public final void m64129bf(@NonNull AdTemplate adTemplate) {
        C15109g.m68717a(m64114b(10209L, adTemplate));
    }

    /* JADX INFO: renamed from: h */
    public final void m64135h(@NonNull AdTemplate adTemplate, int i, String str) {
        C15116n c15116nM64114b = m64114b(107L, adTemplate);
        c15116nM64114b.errorCode = i;
        c15116nM64114b.errorMsg = str;
        C15109g.m68717a(c15116nM64114b);
    }

    /* JADX INFO: renamed from: a */
    public final void m64118a(@NonNull AdTemplate adTemplate, long j, int i) {
        C15116n c15116nM64114b = m64114b(104L, adTemplate);
        c15116nM64114b.clickTime = C15627o.m71409fs(adTemplate);
        c15116nM64114b.aWa = j;
        c15116nM64114b.aWb = i;
        C15109g.m68717a(c15116nM64114b);
    }

    /* JADX INFO: renamed from: a */
    public final void m64117a(C13910b c13910b) {
        C15116n c15116nM64112S = m64112S(10215L);
        c15116nM64112S.ajo = c13910b.ajo;
        c15116nM64112S.ajv = c13910b.ajv;
        c15116nM64112S.ajw = c13910b.ajw;
        c15116nM64112S.ajx = c13910b.ajx;
        C15109g.m68717a(c15116nM64112S);
    }

    /* JADX INFO: renamed from: e */
    public final void m64132e(String str, String str2, boolean z) {
        C15109g.m68718a(m64143o(str, str2), z);
    }

    /* JADX INFO: renamed from: o */
    public final C15116n m64143o(String str, String str2) {
        C15116n c15116nM64112S = m64112S(12200L);
        c15116nM64112S.aWt = str;
        c15116nM64112S.aWu = str2;
        return c15116nM64112S;
    }

    /* JADX INFO: renamed from: c */
    public final void m64130c(long j, int i) {
        if (C14969e.m68191Kq()) {
            C15116n c15116nM64112S = m64112S(20000L);
            c15116nM64112S.timestamp = System.currentTimeMillis();
            c15116nM64112S.aWv = i;
            c15116nM64112S.posId = j;
            c15116nM64112S.aWw = BuildConfig.VERSION_CODE;
            C15109g.m68717a(c15116nM64112S);
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m64139j(@NonNull AdTemplate adTemplate, int i) {
        if (C14969e.m68191Kq()) {
            AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
            C15116n c15116nM64112S = m64112S(20000L);
            c15116nM64112S.timestamp = System.currentTimeMillis();
            c15116nM64112S.aWv = i;
            c15116nM64112S.trace = adInfoM69168eO.trace;
            c15116nM64112S.aWw = BuildConfig.VERSION_CODE;
            c15116nM64112S.posId = C15136e.m69161eH(adTemplate);
            C15109g.m68717a(c15116nM64112S);
        }
    }
}
