package com.beizi.fusion;

import android.content.Context;
import android.text.TextUtils;
import com.beizi.fusion.asnp.common.analyse2.p245db.AnalyseEventDBModel;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.beizi.fusion.r2 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
final class RunnableC6536r2 implements Runnable {

    /* JADX INFO: renamed from: a */
    private final InterfaceC6361la f25981a;

    /* JADX INFO: renamed from: b */
    private final C6509q2 f25982b;

    /* JADX INFO: renamed from: c */
    private final Context f25983c;

    /* JADX INFO: renamed from: d */
    private List f25984d;

    /* JADX INFO: renamed from: e */
    private List f25985e;

    /* JADX INFO: renamed from: f */
    private String f25986f;

    /* JADX INFO: renamed from: g */
    private String f25987g;

    /* JADX INFO: renamed from: h */
    private String f25988h;

    /* JADX INFO: renamed from: i */
    private List f25989i;

    /* JADX INFO: renamed from: j */
    private b f25990j;

    /* JADX INFO: renamed from: k */
    private List f25991k;

    /* JADX INFO: renamed from: com.beizi.fusion.r2$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo24070a();
    }

    /* JADX INFO: renamed from: com.beizi.fusion.r2$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class c extends AbstractC6073b1 {

        /* JADX INFO: renamed from: a */
        private AnalyseEventDBModel f25992a;

        /* JADX INFO: renamed from: a */
        private void m24071a() {
            AnalyseEventDBModel analyseEventDBModel;
            if (RunnableC6536r2.this.f25981a == null || (analyseEventDBModel = this.f25992a) == null || analyseEventDBModel.m20057f()) {
                return;
            }
            this.f25992a.m20052b();
            RunnableC6536r2.this.f25981a.mo22719a(this.f25992a);
        }

        /* JADX INFO: renamed from: b */
        private void m24072b(InterfaceC6600ta interfaceC6600ta) {
            if (interfaceC6600ta == null || interfaceC6600ta.mo23289a() != 200 || !m24073c(interfaceC6600ta) || RunnableC6536r2.this.f25990j == null) {
                return;
            }
            RunnableC6536r2.this.f25990j.mo24070a();
        }

        /* JADX INFO: renamed from: c */
        private boolean m24073c(InterfaceC6600ta interfaceC6600ta) {
            JSONObject jSONObjectM23793c;
            JSONObject jSONObjectM23791b;
            String strMo23290b = interfaceC6600ta.mo23290b();
            return (TextUtils.isEmpty(strMo23290b) || (jSONObjectM23793c = AbstractC6495pg.m23793c(strMo23290b)) == null || AbstractC6495pg.m23769a(jSONObjectM23793c, "code", 0) != 200 || (jSONObjectM23791b = AbstractC6495pg.m23791b(jSONObjectM23793c, "data")) == null || 1 != AbstractC6495pg.m23769a(jSONObjectM23791b, "isUpdate", 0)) ? false : true;
        }

        private c(AnalyseEventDBModel analyseEventDBModel) {
            this.f25992a = analyseEventDBModel;
        }

        @Override // com.beizi.fusion.AbstractC6073b1
        /* JADX INFO: renamed from: a */
        public void mo19409a(InterfaceC6600ta interfaceC6600ta) {
            AnalyseEventDBModel analyseEventDBModel = this.f25992a;
            if (analyseEventDBModel != null && analyseEventDBModel.m20057f()) {
                RunnableC6536r2.this.f25981a.mo22717a(AnalyseEventDBModel.class, this.f25992a.getPrimaryID());
            }
            m24072b(interfaceC6600ta);
            this.f25992a = null;
        }

        @Override // com.beizi.fusion.InterfaceC6628ua
        /* JADX INFO: renamed from: a */
        public void mo19408a(InterfaceC6491pc interfaceC6491pc) {
            m24071a();
            this.f25992a = null;
        }
    }

    public RunnableC6536r2(Context context, InterfaceC6361la interfaceC6361la, C6509q2 c6509q2) {
        this.f25981a = interfaceC6361la;
        this.f25982b = c6509q2;
        this.f25983c = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: c */
    public void m24068c(List list) {
        this.f25985e = list;
    }

    /* JADX INFO: renamed from: d */
    public void m24069d(List list) {
        this.f25984d = list;
    }

    @Override // java.lang.Runnable
    public void run() {
        InterfaceC6325k2 interfaceC6325k2M24963b;
        AnalyseEventDBModel analyseEventDBModelM22887b;
        AnalyseEventDBModel analyseEventDBModelM22884a;
        if (m24063a(this.f25985e)) {
            Iterator it = this.f25985e.iterator();
            while (it.hasNext()) {
                m24062a((AnalyseEventDBModel) it.next());
            }
        }
        if (m24063a(this.f25984d) || m24063a(this.f25989i)) {
            InterfaceC6789ye interfaceC6789ye = (InterfaceC6789ye) C6095bn.m20268a().m25701b(this.f25983c);
            if (interfaceC6789ye instanceof C6653v7) {
                interfaceC6325k2M24963b = ((C6653v7) interfaceC6789ye).m24963b(this.f25988h);
                List list = this.f25991k;
                String[] strArr = list != null ? (String[]) list.toArray(new String[0]) : new String[0];
                if (interfaceC6325k2M24963b != null) {
                    interfaceC6325k2M24963b.mo20035a(strArr);
                }
            } else {
                interfaceC6325k2M24963b = null;
            }
            if (interfaceC6325k2M24963b != null) {
                if (m24063a(this.f25989i) && (analyseEventDBModelM22884a = AbstractC6381m2.m22884a(this.f25983c, this.f25986f, this.f25987g, interfaceC6325k2M24963b, this.f25989i)) != null) {
                    m24062a(analyseEventDBModelM22884a);
                }
                if (!m24063a(this.f25984d) || (analyseEventDBModelM22887b = AbstractC6381m2.m22887b(this.f25983c, this.f25986f, this.f25987g, interfaceC6325k2M24963b, this.f25984d)) == null) {
                    return;
                }
                m24062a(analyseEventDBModelM22887b);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m24066a(String str, String str2, List list, String str3) {
        this.f25986f = str;
        this.f25987g = str2;
        this.f25988h = str3;
        this.f25991k = list;
    }

    /* JADX INFO: renamed from: b */
    public void m24067b(List list) {
        this.f25989i = list;
    }

    /* JADX INFO: renamed from: a */
    public void m24065a(b bVar) {
        this.f25990j = bVar;
    }

    /* JADX INFO: renamed from: a */
    private boolean m24063a(List list) {
        return (list == null || list.isEmpty()) ? false : true;
    }

    /* JADX INFO: renamed from: a */
    private void m24062a(AnalyseEventDBModel analyseEventDBModel) {
        if (analyseEventDBModel != null) {
            String strM20056e = analyseEventDBModel.m20056e();
            String strM20054c = analyseEventDBModel.m20054c();
            c cVar = new c(analyseEventDBModel);
            byte[] bArrM20055d = analyseEventDBModel.m20055d();
            if (bArrM20055d != null) {
                this.f25982b.m23886a(strM20056e, strM20054c, bArrM20055d, cVar);
            }
        }
    }
}
