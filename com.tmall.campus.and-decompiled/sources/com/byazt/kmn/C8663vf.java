package com.byazt.kmn;

import android.content.Context;
import com.byazt.mad.C8892t;
import com.byazt.p323dg.C7503a;
import com.byazt.p333ds.C7552vf;
import com.byazt.p378fv.AbstractC7894h;
import com.byazt.p378fv.AbstractC7901qa;
import com.byazt.p378fv.C7898l;
import com.byazt.p378fv.C7904w;
import com.byazt.p388gh.C7971i;
import com.byazt.p399gv.C8076z;
import com.byazt.p505ln.C8826qa;
import com.byazt.p547nn.C9188dt;
import com.byazt.p547nn.C9189i;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9414td;
import com.byazt.p575oy.C9420y;
import com.byazt.p595pw.C9530i;
import com.byazt.p634rp.InterfaceC9827vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.C10182i;
import com.byazt.p765xf.InterfaceC10701t;
import com.byazt.p772xn.InterfaceC10788i;
import com.byazt.p772xn.InterfaceC10805tn;
import com.byazt.p772xn.InterfaceC10807w;
import com.byazt.xjb.C10735vf;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.kmn.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1046, 16})
public class C8663vf {
    public static Context getContext() {
        return C9390c.getContext();
    }

    /* JADX INFO: renamed from: vf */
    public static InterfaceC10701t m40088vf() {
        return new InterfaceC10701t() { // from class: com.byazt.kmn.vf.1
            @Override // com.byazt.p765xf.InterfaceC10701t
            /* JADX INFO: renamed from: a */
            public int mo40089a() {
                return 7611;
            }

            @Override // com.byazt.p765xf.InterfaceC10701t
            /* JADX INFO: renamed from: y */
            public boolean mo40096y() {
                return false;
            }

            @Override // com.byazt.p765xf.InterfaceC10701t
            /* JADX INFO: renamed from: vf */
            public InterfaceC9827vf mo40094vf() {
                return C10735vf.m52727i();
            }

            @Override // com.byazt.p765xf.InterfaceC10701t
            /* JADX INFO: renamed from: t */
            public int mo40093t() {
                return C9414td.f41929dt;
            }

            @Override // com.byazt.p765xf.InterfaceC10701t
            /* JADX INFO: renamed from: dt */
            public boolean mo40090dt() {
                return C9420y.m44864qa().m44899gn();
            }

            @Override // com.byazt.p765xf.InterfaceC10701t
            /* JADX INFO: renamed from: i */
            public boolean mo40091i() {
                return C9390c.m44357a().m52325mi();
            }

            @Override // com.byazt.p765xf.InterfaceC10701t
            /* JADX INFO: renamed from: w */
            public boolean mo40095w() {
                return C9414td.f41934t;
            }

            @Override // com.byazt.p765xf.InterfaceC10701t
            /* JADX INFO: renamed from: mj */
            public Map<String, Object> mo40092mj() {
                return C8892t.m41319fo();
            }
        };
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC10805tn m40087a() {
        return new C7971i.vf().m35567vf(new C7552vf(Math.max(Math.min(Long.valueOf(Runtime.getRuntime().maxMemory()).intValue() / 16, 10485760), 5242880), 524288, 41943040L, true, true, new File(C8076z.m36219w()))).m35569vf(C10182i.m49726vf()).m35568vf(new InterfaceC10788i() { // from class: com.byazt.kmn.vf.2
            @Override // com.byazt.p772xn.InterfaceC10788i
            public C9188dt call(InterfaceC10807w interfaceC10807w) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                C7898l c7898lM53998w = C9530i.m45672vf().m45673a().m53998w();
                AbstractC7894h abstractC7894hM34920a = new AbstractC7894h.vf().m34927vf(interfaceC10807w.mo43265vf()).m34921vf().m34929vf("csj_client_source_from", "2").m34920a();
                AbstractC7901qa abstractC7901qa = null;
                C9189i c9189i = interfaceC10807w.mo43264t() ? new C9189i() : null;
                if (c9189i != null) {
                    c9189i.m43261vf(jCurrentTimeMillis);
                }
                try {
                    AbstractC7901qa abstractC7901qaMo34890a = c7898lM53998w.mo34934vf(abstractC7894hM34920a).mo34890a();
                    if (c9189i != null) {
                        try {
                            c9189i.m43259a(System.currentTimeMillis());
                        } catch (Throwable th) {
                            th = th;
                            abstractC7901qa = abstractC7901qaMo34890a;
                            try {
                                return m40097vf(c9189i, th);
                            } finally {
                                C7503a.m32099vf(abstractC7901qa);
                            }
                        }
                    }
                    if (interfaceC10807w.mo43263dt() != null) {
                        interfaceC10807w.mo43263dt().onStep(3, null);
                    }
                    Map<String, String> mapM40098vf = m40098vf(interfaceC10807w, abstractC7901qaMo34890a);
                    byte[] bArrMo34896dt = abstractC7901qaMo34890a.mo34997w().mo34896dt();
                    mapM40098vf.put("image_size", String.valueOf(bArrMo34896dt == null ? 0 : bArrMo34896dt.length));
                    C9188dt c9188dt = new C9188dt(abstractC7901qaMo34890a.mo34993t(), bArrMo34896dt, "", mapM40098vf);
                    if (c9189i != null) {
                        c9189i.m43260t(System.currentTimeMillis());
                    }
                    c9188dt.m43258vf(c9189i);
                    C7503a.m32099vf(abstractC7901qaMo34890a);
                    return c9188dt;
                } catch (Throwable th2) {
                    th = th2;
                }
            }

            /* JADX INFO: renamed from: vf */
            private Map<String, String> m40098vf(InterfaceC10807w interfaceC10807w, AbstractC7901qa abstractC7901qa) {
                HashMap map = new HashMap();
                if (interfaceC10807w.mo43262a()) {
                    C7904w c7904wMo34992mj = abstractC7901qa.mo34992mj();
                    int iM35003vf = c7904wMo34992mj.m35003vf();
                    for (int i = 0; i < iM35003vf; i++) {
                        String strM35004vf = c7904wMo34992mj.m35004vf(i);
                        String strM35001a = c7904wMo34992mj.m35001a(i);
                        if (strM35004vf != null) {
                            map.put(strM35004vf, strM35001a);
                        }
                    }
                }
                return map;
            }

            /* JADX INFO: renamed from: vf */
            private C9188dt m40097vf(C9189i c9189i, Throwable th) {
                C8826qa.m41121a("ImageConfig", th.getMessage());
                if (c9189i != null) {
                    c9189i.m43260t(System.currentTimeMillis());
                }
                C9188dt c9188dt = new C9188dt(0, th, "net failed");
                c9188dt.m43258vf(c9189i);
                return c9188dt;
            }
        }).m35570vf();
    }
}
