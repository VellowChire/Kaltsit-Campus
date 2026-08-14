package com.beizi.fusion;

import android.content.Context;
import com.beizi.fusion.C6211g;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.cfg.root.ConfigResponseModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.cfg.root.beta.BetaPlanModel;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.beizi.fusion.f */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6183f {

    /* JADX INFO: renamed from: e */
    private static volatile C6183f f23939e;

    /* JADX INFO: renamed from: f */
    public static final List f23940f;

    /* JADX INFO: renamed from: a */
    private final Context f23941a;

    /* JADX INFO: renamed from: b */
    private final C6211g f23942b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC6463oc f23943c = new b();

    /* JADX INFO: renamed from: d */
    private final Set f23944d = new HashSet();

    /* JADX INFO: renamed from: com.beizi.fusion.f$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class b implements InterfaceC6463oc {
        private b() {
        }

        @Override // com.beizi.fusion.InterfaceC6463oc
        /* JADX INFO: renamed from: a */
        public void mo19381a(ConfigResponseModel configResponseModel, C6211g.a aVar, boolean z) {
            if (configResponseModel == null || !C6211g.a.VALID.equals(aVar)) {
                return;
            }
            InterfaceC6390mb interfaceC6390mb = (InterfaceC6390mb) C6650v4.m24948a().m25701b(C6183f.this.f23941a);
            BetaPlanModel betaPlanModel = configResponseModel.getBetaPlanModel();
            if (betaPlanModel == null || betaPlanModel.getUnitTestModelList() == null) {
                return;
            }
            interfaceC6390mb.mo23002a(AbstractC6379m0.m22882e(), betaPlanModel.getRelease(), new ArrayList(betaPlanModel.getUnitTestModelList()));
        }
    }

    static {
        ArrayList arrayList = new ArrayList();
        f23940f = arrayList;
        arrayList.add("4dcfae5406670c0ebd29c13c287229d7");
    }

    private C6183f(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f23941a = applicationContext;
        this.f23942b = (C6211g) C6239h.m21589a().m25701b(applicationContext);
    }

    /* JADX INFO: renamed from: b */
    public void m21128b() {
        C6211g c6211g = this.f23942b;
        if (c6211g != null) {
            c6211g.m21264a(this.f23943c);
        }
    }

    /* JADX INFO: renamed from: a */
    public JSONArray m21126a() {
        JSONArray jSONArrayM23776a;
        synchronized (this.f23944d) {
            try {
                jSONArrayM23776a = AbstractC6495pg.m23776a();
                if (!this.f23944d.isEmpty()) {
                    Iterator it = this.f23944d.iterator();
                    while (it.hasNext()) {
                        jSONArrayM23776a.put((String) it.next());
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return jSONArrayM23776a;
    }

    /* JADX INFO: renamed from: a */
    public void m21127a(String str) {
        synchronized (this.f23944d) {
            this.f23944d.add(str);
        }
    }

    /* JADX INFO: renamed from: a */
    public static C6183f m21125a(Context context) {
        if (f23939e == null) {
            synchronized (C6183f.class) {
                try {
                    if (f23939e == null) {
                        f23939e = new C6183f(context);
                    }
                } finally {
                }
            }
        }
        return f23939e;
    }
}
