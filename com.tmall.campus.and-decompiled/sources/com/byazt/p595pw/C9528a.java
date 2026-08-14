package com.byazt.p595pw;

import android.text.TextUtils;
import com.byazt.bfq.InterfaceC7192dt;
import com.byazt.p271az.C7058a;
import com.byazt.p271az.C7084if;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7101oi;
import com.byazt.p271az.C7118vf;
import com.byazt.p326dk.C7521vf;
import com.byazt.p364fe.C7762a;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.InterfaceC9408p;
import com.byazt.p587pl.C9491mj;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p682tq.AbstractC10149vf;
import com.byazt.p720vi.AbstractC10337dt;
import com.byazt.p720vi.C10339t;
import com.byazt.p809zf.C11065a;
import com.byazt.p817zn.C11136po;
import java.io.IOException;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.pw.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 34, 63})
public class C9528a {

    /* JADX INFO: renamed from: com.byazt.pw.a$a */
    public interface a {
        /* JADX INFO: renamed from: vf */
        void mo45669vf();

        /* JADX INFO: renamed from: vf */
        void mo45670vf(JSONObject jSONObject);
    }

    /* JADX INFO: renamed from: com.byazt.pw.a$vf */
    public interface vf {
        /* JADX INFO: renamed from: vf */
        void mo44834vf(int i, String str);

        /* JADX INFO: renamed from: vf */
        void mo44835vf(JSONObject jSONObject);
    }

    /* JADX INFO: renamed from: vf */
    public static void m45666vf(C7521vf c7521vf, a aVar) {
        if (c7521vf != null) {
            m45668vf(c7521vf.m32186t(), c7521vf.m32188vf(), c7521vf.m32183a(), aVar);
        } else if (aVar != null) {
            aVar.mo45669vf();
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m45668vf(String str, final String str2, final String str3, final a aVar) {
        if (TextUtils.isEmpty(str)) {
            if (aVar != null) {
                aVar.mo45669vf();
            }
        } else {
            C10339t c10339tM53994t = C9530i.m45672vf().m45673a().m53994t();
            c10339tM53994t.m50510vf(str);
            c10339tM53994t.m50524vf(new AbstractC10149vf() { // from class: com.byazt.pw.a.1
                @Override // com.byazt.p682tq.AbstractC10149vf
                /* JADX INFO: renamed from: vf */
                public void mo28623vf(AbstractC10337dt abstractC10337dt, C11065a c11065a) {
                    if (c11065a == null) {
                        return;
                    }
                    if (c11065a.m53977g()) {
                        String strM53978i = c11065a.m53978i();
                        C9491mj.m45394vf().m45397vf(str2, str3, strM53978i);
                        if (aVar != null) {
                            try {
                                aVar.mo45670vf(new JSONObject(strM53978i));
                                return;
                            } catch (JSONException e) {
                                C8826qa.m41139vf(e);
                                aVar.mo45669vf();
                                return;
                            }
                        }
                        return;
                    }
                    a aVar2 = aVar;
                    if (aVar2 != null) {
                        aVar2.mo45669vf();
                    }
                }

                @Override // com.byazt.p682tq.AbstractC10149vf
                /* JADX INFO: renamed from: vf */
                public void mo28624vf(AbstractC10337dt abstractC10337dt, IOException iOException) {
                    a aVar2 = aVar;
                    if (aVar2 != null) {
                        aVar2.mo45669vf();
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m45665vf(C7088k c7088k, JSONObject jSONObject, final InterfaceC7192dt interfaceC7192dt, C7762a c7762a) {
        if (interfaceC7192dt == null) {
            return;
        }
        if (c7088k != null) {
            try {
                if (!TextUtils.isEmpty(c7088k.mo28488w_())) {
                    int iM54586z = C11136po.m54586z(c7088k);
                    C7762a c7762aM28208fy = c7088k.m28208fy();
                    if (c7762aM28208fy != null) {
                        c7762a = c7762aM28208fy;
                    }
                    C7101oi c7101oi = new C7101oi();
                    c7101oi.f29434i = 2;
                    if (C7084if.m28068w(c7088k) != null) {
                        c7101oi.f29439mj = 2;
                    }
                    JSONObject jSONObjectM28256jg = c7088k.m28256jg();
                    JSONObject jSONObject2 = new JSONObject();
                    if (jSONObjectM28256jg != null) {
                        try {
                            Iterator<String> itKeys = jSONObjectM28256jg.keys();
                            while (itKeys.hasNext()) {
                                String next = itKeys.next();
                                jSONObject2.put(next, jSONObjectM28256jg.opt(next));
                            }
                        } catch (JSONException e) {
                            C8826qa.m41139vf(e);
                        }
                    }
                    if (jSONObject != null) {
                        Iterator<String> itKeys2 = jSONObject.keys();
                        while (itKeys2.hasNext()) {
                            String next2 = itKeys2.next();
                            jSONObject2.put(next2, jSONObject.opt(next2));
                        }
                    }
                    c7101oi.f29436ju = jSONObject2;
                    C9390c.m44358vf().mo44458vf(c7762a, c7101oi, iM54586z, new InterfaceC9408p.a() { // from class: com.byazt.pw.a.2
                        @Override // com.byazt.p575oy.InterfaceC9408p.a
                        /* JADX INFO: renamed from: vf */
                        public void mo38803vf(int i, String str, C7058a c7058a) {
                            interfaceC7192dt.mo29481vf(false, null, false);
                            c7058a.m27567vf(i);
                            C7058a.m27551vf(c7058a);
                        }

                        @Override // com.byazt.p575oy.InterfaceC9408p.a
                        /* JADX INFO: renamed from: vf */
                        public void mo38804vf(C7118vf c7118vf, C7058a c7058a) {
                            if (c7118vf.m28914a() != null && !c7118vf.m28914a().isEmpty()) {
                                interfaceC7192dt.mo29481vf(true, c7118vf.m28914a(), false);
                                return;
                            }
                            interfaceC7192dt.mo29481vf(false, null, false);
                            c7058a.m27567vf(-3);
                            C7058a.m27551vf(c7058a);
                        }
                    });
                    return;
                }
            } catch (Exception e2) {
                C8826qa.m41128t("PageNetUtils", "get ads error", e2);
                return;
            }
        }
        interfaceC7192dt.mo29481vf(false, null, false);
    }

    /* JADX INFO: renamed from: vf */
    public static void m45667vf(String str, final vf vfVar) {
        C10339t c10339tM53994t = C9530i.m45672vf().m45673a().m53994t();
        c10339tM53994t.m50510vf(str);
        c10339tM53994t.m50524vf(new AbstractC10149vf() { // from class: com.byazt.pw.a.3
            @Override // com.byazt.p682tq.AbstractC10149vf
            /* JADX INFO: renamed from: vf */
            public void mo28623vf(AbstractC10337dt abstractC10337dt, C11065a c11065a) {
                if (c11065a != null && c11065a.m53977g()) {
                    try {
                        JSONObject jSONObject = new JSONObject(c11065a.m53978i());
                        vf vfVar2 = vfVar;
                        if (vfVar2 != null) {
                            vfVar2.mo44835vf(jSONObject);
                            return;
                        }
                        return;
                    } catch (JSONException e) {
                        C8826qa.m41139vf(e);
                        return;
                    }
                }
                vf vfVar3 = vfVar;
                if (vfVar3 == null || c11065a == null) {
                    return;
                }
                vfVar3.mo44834vf(c11065a.m53974a(), c11065a.m53981t());
            }

            @Override // com.byazt.p682tq.AbstractC10149vf
            /* JADX INFO: renamed from: vf */
            public void mo28624vf(AbstractC10337dt abstractC10337dt, IOException iOException) {
                vf vfVar2 = vfVar;
                if (vfVar2 != null) {
                    vfVar2.mo44834vf(601, iOException.getMessage());
                }
            }
        });
    }
}
