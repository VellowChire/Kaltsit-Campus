package com.byazt.p720vi;

import android.text.TextUtils;
import com.byazt.p378fv.AbstractC7890cz;
import com.byazt.p378fv.AbstractC7894h;
import com.byazt.p378fv.AbstractC7901qa;
import com.byazt.p378fv.C7892fo;
import com.byazt.p378fv.C7895i;
import com.byazt.p378fv.C7898l;
import com.byazt.p378fv.C7899lg;
import com.byazt.p378fv.C7904w;
import com.byazt.p378fv.InterfaceC7889a;
import com.byazt.p378fv.InterfaceC7902t;
import com.byazt.p505ln.C8826qa;
import com.byazt.p573ou.C9369i;
import com.byazt.p573ou.C9371vf;
import com.byazt.p621rb.C9701fo;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p682tq.AbstractC10149vf;
import com.byazt.p809zf.C11065a;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.vi.i */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 429, 73})
public class C10338i extends AbstractC10337dt {

    /* JADX INFO: renamed from: vf */
    public C7899lg f46975vf;

    public C10338i(C7898l c7898l) {
        super(c7898l);
        this.f46975vf = null;
    }

    /* JADX INFO: renamed from: t */
    public void m50519t(String str) {
        if (TextUtils.isEmpty(str)) {
            str = "{}";
        }
        this.f46975vf = C7899lg.m34945vf(C7892fo.m34904vf("application/json; charset=utf-8"), str);
    }

    /* JADX INFO: renamed from: vf */
    public void m50523vf(JSONObject jSONObject) {
        String string;
        if (jSONObject == null) {
            string = "{}";
        } else {
            string = jSONObject.toString();
        }
        this.f46975vf = C7899lg.m34945vf(C7892fo.m34904vf("application/json; charset=utf-8"), string);
    }

    /* JADX INFO: renamed from: vf */
    public void m50522vf(Map<String, String> map) {
        C7895i.vf vfVar = new C7895i.vf();
        if (map != null && !map.isEmpty()) {
            for (String str : map.keySet()) {
                vfVar.m34930vf(str, map.get(str));
            }
        }
        this.f46975vf = vfVar.m34931vf();
    }

    /* JADX INFO: renamed from: vf */
    public void m50521vf(String str, byte[] bArr) {
        this.f46975vf = C7899lg.m34946vf(C7892fo.m34904vf(str), bArr);
    }

    /* JADX INFO: renamed from: vf */
    public void m50520vf(final AbstractC10149vf abstractC10149vf) {
        try {
            AbstractC7894h.vf vfVar = new AbstractC7894h.vf();
            if (TextUtils.isEmpty(this.f46974w)) {
                abstractC10149vf.mo28624vf(this, new IOException("Url is Empty"));
                return;
            }
            vfVar.m34927vf(this.f46974w);
            if (this.f46975vf == null) {
                if (abstractC10149vf != null) {
                    abstractC10149vf.mo28624vf(this, new IOException("RequestBody is null, content type is not support!!"));
                }
            } else {
                m50509vf(vfVar);
                vfVar.m34926vf((Object) m50502a());
                this.f46972t.mo34934vf(vfVar.m34922vf(this.f46975vf).m34920a()).mo34894vf(new InterfaceC7902t() { // from class: com.byazt.vi.i.1
                    @Override // com.byazt.p378fv.InterfaceC7902t
                    public void onFailure(InterfaceC7889a interfaceC7889a, IOException iOException) {
                        AbstractC10149vf abstractC10149vf2 = abstractC10149vf;
                        if (abstractC10149vf2 != null) {
                            abstractC10149vf2.mo28624vf(C10338i.this, iOException);
                        }
                    }

                    /* JADX WARN: Type inference fix 'apply assigned field type' failed
                    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
                    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                     */
                    @Override // com.byazt.p378fv.InterfaceC7902t
                    public void onResponse(InterfaceC7889a interfaceC7889a, AbstractC7901qa abstractC7901qa) throws IOException {
                        C11065a c11065a;
                        HashMap map;
                        AbstractC10149vf abstractC10149vf2 = abstractC10149vf;
                        if (abstractC10149vf2 != null) {
                            if (abstractC7901qa == null) {
                                abstractC10149vf2.mo28624vf(C10338i.this, new IOException("No response"));
                                return;
                            }
                            C11065a c11065a2 = null;
                            IOException iOException = null;
                            try {
                                map = new HashMap();
                                C7904w c7904wMo34992mj = abstractC7901qa.mo34992mj();
                                if (c7904wMo34992mj != null) {
                                    for (int i = 0; i < c7904wMo34992mj.m35003vf(); i++) {
                                        String strM35004vf = c7904wMo34992mj.m35004vf(i);
                                        String strM35001a = c7904wMo34992mj.m35001a(i);
                                        map.put(strM35004vf, strM35001a);
                                        if (strM35004vf != null && strM35004vf.equalsIgnoreCase("content-type")) {
                                            map.put("content-type", strM35001a == null ? "" : strM35001a.toLowerCase());
                                        }
                                    }
                                }
                            } catch (Throwable th) {
                                th = th;
                            }
                            try {
                                if (C9371vf.m44283vf(map)) {
                                    byte[] bArrMo34896dt = abstractC7901qa.mo34997w().mo34896dt();
                                    c11065a = new C11065a(abstractC7901qa.mo34990dt(), abstractC7901qa.mo34993t(), abstractC7901qa.mo34991i(), map, null, abstractC7901qa.mo34989a(), abstractC7901qa.mo34994vf());
                                    c11065a.m53985vf(bArrMo34896dt);
                                } else if (C10338i.this.f46971mj) {
                                    byte[] bArrMo34896dt2 = abstractC7901qa.mo34997w().mo34896dt();
                                    C10338i c10338i = C10338i.this;
                                    c11065a = new C11065a(abstractC7901qa.mo34990dt(), abstractC7901qa.mo34993t(), abstractC7901qa.mo34991i(), map, new String(bArrMo34896dt2, c10338i.m50514vf(c10338i.m50512vf(abstractC7901qa.mo34997w()))), abstractC7901qa.mo34989a(), abstractC7901qa.mo34994vf());
                                    c11065a.m53985vf(bArrMo34896dt2);
                                } else {
                                    c11065a = new C11065a(abstractC7901qa.mo34990dt(), abstractC7901qa.mo34993t(), abstractC7901qa.mo34991i(), map, abstractC7901qa.mo34997w().mo34895a(), abstractC7901qa.mo34989a(), abstractC7901qa.mo34994vf());
                                }
                                C10338i.this.m50517vf(c11065a, abstractC7901qa);
                            } catch (Throwable th2) {
                                th = th2;
                                c11065a2 = c11065a;
                                c11065a = c11065a2;
                                iOException = new IOException(th);
                            }
                            if (c11065a != null) {
                                abstractC10149vf.mo28623vf(C10338i.this, c11065a);
                                return;
                            }
                            AbstractC10149vf abstractC10149vf3 = abstractC10149vf;
                            C10338i c10338i2 = C10338i.this;
                            if (iOException == null) {
                                iOException = new IOException("Unexpected exception");
                            }
                            abstractC10149vf3.mo28624vf(c10338i2, iOException);
                        }
                    }
                });
            }
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
            abstractC10149vf.mo28624vf(this, new IOException(th.getMessage()));
        }
    }

    @Override // com.byazt.p720vi.AbstractC10337dt
    /* JADX INFO: renamed from: vf */
    public C11065a mo50499vf() {
        C11065a c11065a;
        try {
            AbstractC7894h.vf vfVar = new AbstractC7894h.vf();
            if (TextUtils.isEmpty(this.f46974w)) {
                C9369i.m44277vf("PostExecutor", "execute: Url is Empty");
                return new C11065a(false, 5000, "URL_NULL_MSG", null, "URL_NULL_BODY", 1L, 1L);
            }
            vfVar.m34927vf(this.f46974w);
            if (this.f46975vf == null) {
                C9369i.m44277vf("PostExecutor", "RequestBody is null, content type is not support!!");
                return new C11065a(false, 5000, "BODY_NULL_MSG", null, "BODY_NULL_BODY", 1L, 1L);
            }
            m50509vf(vfVar);
            vfVar.m34926vf((Object) m50502a());
            AbstractC7901qa abstractC7901qaMo34890a = this.f46972t.mo34934vf(vfVar.m34922vf(this.f46975vf).m34920a()).mo34890a();
            if (abstractC7901qaMo34890a == null) {
                return null;
            }
            HashMap map = new HashMap();
            C7904w c7904wMo34992mj = abstractC7901qaMo34890a.mo34992mj();
            if (c7904wMo34992mj != null) {
                for (int i = 0; i < c7904wMo34992mj.m35003vf(); i++) {
                    String strM35004vf = c7904wMo34992mj.m35004vf(i);
                    String strM35001a = c7904wMo34992mj.m35001a(i);
                    map.put(strM35004vf, strM35001a);
                    if (strM35004vf != null && strM35004vf.equalsIgnoreCase("content-type")) {
                        map.put("content-type", strM35001a == null ? "" : strM35001a.toLowerCase());
                    }
                }
            }
            if (C9371vf.m44283vf(map)) {
                byte[] bArrMo34896dt = abstractC7901qaMo34890a.mo34997w().mo34896dt();
                c11065a = new C11065a(abstractC7901qaMo34890a.mo34990dt(), abstractC7901qaMo34890a.mo34993t(), abstractC7901qaMo34890a.mo34991i(), map, null, abstractC7901qaMo34890a.mo34989a(), abstractC7901qaMo34890a.mo34994vf());
                c11065a.m53985vf(bArrMo34896dt);
            } else if (this.f46971mj) {
                byte[] bArrMo34896dt2 = abstractC7901qaMo34890a.mo34997w().mo34896dt();
                c11065a = new C11065a(abstractC7901qaMo34890a.mo34990dt(), abstractC7901qaMo34890a.mo34993t(), abstractC7901qaMo34890a.mo34991i(), map, new String(bArrMo34896dt2, m50514vf(m50512vf(abstractC7901qaMo34890a.mo34997w()))), abstractC7901qaMo34890a.mo34989a(), abstractC7901qaMo34890a.mo34994vf());
                c11065a.m53985vf(bArrMo34896dt2);
            } else {
                c11065a = new C11065a(abstractC7901qaMo34890a.mo34990dt(), abstractC7901qaMo34890a.mo34993t(), abstractC7901qaMo34890a.mo34991i(), map, abstractC7901qaMo34890a.mo34997w().mo34895a(), abstractC7901qaMo34890a.mo34989a(), abstractC7901qaMo34890a.mo34994vf());
            }
            m50517vf(c11065a, abstractC7901qaMo34890a);
            return c11065a;
        } catch (Throwable th) {
            return new C11065a(false, 5001, th.getMessage(), null, "BODY_NULL_BODY", 1L, 1L);
        }
    }

    /* JADX INFO: renamed from: i */
    public C7899lg m50518i() {
        return this.f46975vf;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public Charset m50514vf(C7892fo c7892fo) {
        try {
            return c7892fo != null ? c7892fo.m34908vf(C9701fo.f43590vf) : C9701fo.f43590vf;
        } catch (Exception unused) {
            return C9701fo.f43590vf;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public C7892fo m50512vf(AbstractC7890cz abstractC7890cz) {
        try {
            return abstractC7890cz.mo34897i();
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m50517vf(C11065a c11065a, AbstractC7901qa abstractC7901qa) {
        if (c11065a == null || abstractC7901qa == null) {
            return;
        }
        c11065a.m53983vf(abstractC7901qa.mo34998y());
    }
}
