package com.byazt.p814zk;

import android.text.TextUtils;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7125y;
import com.byazt.p364fe.C7762a;
import com.byazt.p505ln.C8831vf;
import com.byazt.p575oy.C9416vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p814zk.C11080mj;
import com.byazt.p817zn.C11136po;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.zk.i */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1663, 73})
public class C11079i {

    /* JADX INFO: renamed from: g */
    public final C11080mj f50804g;

    /* JADX INFO: renamed from: vf */
    public static final C11079i f50801vf = new C11079i(7);

    /* JADX INFO: renamed from: a */
    public static final C11079i f50796a = new C11079i(8);

    /* JADX INFO: renamed from: t */
    public static final C11079i f50800t = new C11079i(3);

    /* JADX INFO: renamed from: dt */
    public static final C11079i f50797dt = new C11079i(1);

    /* JADX INFO: renamed from: i */
    public static final C11079i f50798i = new C11079i(5);

    /* JADX INFO: renamed from: w */
    public static final C11079i f50802w = new C11079i(9);

    /* JADX INFO: renamed from: mj */
    public static final C11079i f50799mj = new C11079i(6);

    /* JADX INFO: renamed from: y */
    public static final C11079i f50803y = new C11079i(0);

    private C11079i(int i) {
        this.f50804g = new C11080mj(i);
    }

    /* JADX INFO: renamed from: vf */
    public static C11079i m54043vf(int i) {
        if (i == 1) {
            return f50797dt;
        }
        if (i != 3) {
            switch (i) {
                case 5:
                    return f50798i;
                case 6:
                    return f50799mj;
                case 7:
                    return f50801vf;
                case 8:
                    return f50796a;
                case 9:
                    return f50802w;
                default:
                    return f50803y;
            }
        }
        return f50800t;
    }

    /* JADX INFO: renamed from: vf */
    public void m54052vf(C7762a c7762a, C7088k c7088k, boolean z) {
        if (c7762a == null || c7088k == null) {
            return;
        }
        c7762a.mo28810dt();
        if (C7125y.m29028vf(C11136po.m54586z(c7088k)).m29092vf("forbid_save_cache", new C7125y.a.vf().m29043vf(c7762a).m29042vf(c7088k).m29046vf())) {
            return;
        }
        if (c7088k.m28164df() == null || c7088k.m28164df().optInt("save_type") != 1) {
            String strMo28810dt = c7762a.mo28810dt();
            String strM41160a = C8831vf.m41160a(c7088k.m28288ll().toString());
            long jCurrentTimeMillis = ((((System.currentTimeMillis() / 1000) / 60) / 60) / 3) + ((long) C11136po.m54508jq(c7088k));
            long jM28411ty = c7088k.m28411ty();
            int iM28149cj = c7088k.m28149cj();
            if (c7088k.m28199fm() > 0) {
                jM28411ty = Math.min(jM28411ty, c7088k.m28199fm());
            }
            this.f50804g.m54067vf(strMo28810dt, new C11080mj.a(strM41160a, c7088k.m28181ed(), jM28411ty * 1000, c7088k.m28420uz()), z, jCurrentTimeMillis, iM28149cj);
        }
    }

    /* JADX INFO: renamed from: vf */
    public C7088k m54049vf(String str, boolean z, long j) {
        C11080mj.a aVarM54062vf = this.f50804g.m54062vf(str, z, j);
        if (aVarM54062vf == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(C8831vf.m41161t(aVarM54062vf.f50813t));
            if (C7125y.m29028vf(this.f50804g.f50807vf.m54074a()).m29092vf("forbid_read_cache", new C7125y.a.vf().m29044vf(jSONObject).m29046vf())) {
                this.f50804g.m54068vf(str, aVarM54062vf.f50812i);
                return null;
            }
            C7088k c7088kM44827vf = C9416vf.m44827vf(jSONObject);
            c7088kM44827vf.m28205fo(true);
            c7088kM44827vf.m28303mj(aVarM54062vf.f50814vf);
            c7088kM44827vf.m28403td(aVarM54062vf.f50812i);
            c7088kM44827vf.m28192fa().m27612a(2);
            return c7088kM44827vf;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public List<C7088k> m54050vf(String str, boolean z, long j, int i, double d) {
        System.currentTimeMillis();
        List<C11080mj.a> listM54063vf = this.f50804g.m54063vf(str, z, j, i, d);
        if (listM54063vf == null || listM54063vf.isEmpty()) {
            return Collections.emptyList();
        }
        listM54063vf.size();
        System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        for (C11080mj.a aVar : listM54063vf) {
            try {
                JSONObject jSONObject = new JSONObject(C8831vf.m41161t(aVar.f50813t));
                if (C7125y.m29028vf(this.f50804g.f50807vf.m54074a()).m29092vf("forbid_read_cache", new C7125y.a.vf().m29044vf(jSONObject).m29046vf())) {
                    this.f50804g.m54068vf(str, aVar.f50812i);
                } else {
                    C7088k c7088kM44827vf = C9416vf.m44827vf(jSONObject);
                    c7088kM44827vf.m28205fo(true);
                    c7088kM44827vf.m28303mj(aVar.f50814vf);
                    c7088kM44827vf.m28403td(aVar.f50812i);
                    c7088kM44827vf.m28192fa().m27612a(2);
                    arrayList.add(c7088kM44827vf);
                }
            } catch (Exception unused) {
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: vf */
    public void m54053vf(String str) {
        this.f50804g.m54066vf(str);
    }

    /* JADX INFO: renamed from: a */
    public void m54045a(String str) {
        this.f50804g.m54058a(str);
    }

    /* JADX INFO: renamed from: t */
    public void m54048t(String str) {
        this.f50804g.m54060t(str);
    }

    /* JADX INFO: renamed from: vf */
    public void m54054vf(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        this.f50804g.m54068vf(str, str2);
    }

    /* JADX INFO: renamed from: dt */
    public boolean m54046dt(String str) {
        return this.f50804g.m54059dt(str);
    }

    /* JADX INFO: renamed from: i */
    public long m54047i(String str) {
        C11080mj.a aVarM54062vf = this.f50804g.m54062vf(str, false, 0L);
        if (aVarM54062vf == null || !aVarM54062vf.m54071vf()) {
            return 0L;
        }
        long jCurrentTimeMillis = aVarM54062vf.f50810a - System.currentTimeMillis();
        if (jCurrentTimeMillis <= 0) {
            return 0L;
        }
        return jCurrentTimeMillis / 1000;
    }

    /* JADX INFO: renamed from: vf */
    public void m54055vf(String str, String str2, boolean z) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        this.f50804g.m54069vf(str, str2, z);
    }

    /* JADX INFO: renamed from: vf */
    public void m54051vf() {
        this.f50804g.m54064vf();
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m54044vf(C7088k c7088k) {
        if (c7088k == null) {
            return false;
        }
        return c7088k.m28164df() == null || c7088k.m28164df().optInt("save_type") != 1;
    }

    /* JADX INFO: renamed from: a */
    public static void m54042a(int i) {
        m54043vf(i).f50804g.m54065vf(i);
    }
}
