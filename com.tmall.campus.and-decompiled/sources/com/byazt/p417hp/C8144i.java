package com.byazt.p417hp;

import android.text.TextUtils;
import com.byazt.cxp.C7465w;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7118vf;
import com.byazt.p364fe.C7762a;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9394e;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p794yq.C10944h;
import com.byazt.p814zk.C11079i;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.hp.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 100, 73})
public class C8144i {
    /* JADX INFO: renamed from: vf */
    public static boolean m36770vf(C7762a c7762a, C7088k c7088k, boolean z) {
        if (!C9390c.m44357a().m52216a(c7762a.mo28810dt())) {
            return true;
        }
        if (c7088k == null) {
            C10944h.m53426vf().m53437a(3);
            return false;
        }
        String strMo28821ot = c7762a.mo28821ot();
        long jM28131au = c7088k.m28131au();
        String strM28327or = c7088k.m28327or();
        try {
            if (TextUtils.isEmpty(strMo28821ot)) {
                C10944h.m53426vf().m53437a(1);
                return false;
            }
            JSONObject jSONObjectM31840vf = C7465w.m31840vf(new JSONObject(strMo28821ot), false, true);
            if (jSONObjectM31840vf == null) {
                C10944h.m53426vf().m53437a(1);
                return false;
            }
            C9394e.vf vfVarM44472vf = C9394e.vf.m44472vf(jSONObjectM31840vf, c7762a, null);
            C7118vf c7118vf = vfVarM44472vf.f41742y;
            if (c7118vf == null) {
                C10944h.m53426vf().m53437a(1);
                return false;
            }
            c7118vf.m28923vf(jSONObjectM31840vf);
            List<C7088k> listM28914a = vfVarM44472vf.f41742y.m28914a();
            if (listM28914a == null) {
                C10944h.m53426vf().m53437a(1);
                return false;
            }
            for (C7088k c7088k2 : listM28914a) {
                if (TextUtils.isEmpty(c7088k2.m28327or())) {
                    C10944h.m53426vf().m53437a(2);
                    return false;
                }
                if (!c7088k2.m28522yf()) {
                    C10944h.m53426vf().m53437a(5);
                    return false;
                }
                if (TextUtils.equals(c7088k2.m28327or(), strM28327or)) {
                    c7088k.m28317n(c7088k2.m28246ig());
                    if (c7088k.m28234hz() + jM28131au >= System.currentTimeMillis()) {
                        return true;
                    }
                    C11079i.m54043vf(z ? 7 : 8).m54053vf(c7762a.mo28810dt());
                    C10944h.m53426vf().m53437a(4);
                    return false;
                }
            }
            C10944h.m53426vf().m53437a(3);
            return false;
        } catch (Exception e) {
            C10944h.m53426vf().m53437a(1000);
            C8826qa.m41139vf(e);
            return false;
        }
    }
}
