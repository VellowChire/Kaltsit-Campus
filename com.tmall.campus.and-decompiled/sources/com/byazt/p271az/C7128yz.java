package com.byazt.p271az;

import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.byazt.az.yz */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 315, 434})
public class C7128yz {

    /* JADX INFO: renamed from: vf */
    public List<C7097mq> f29789vf;

    public C7128yz(JSONArray jSONArray) {
        if (jSONArray == null) {
            return;
        }
        this.f29789vf = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            this.f29789vf.add(new C7097mq(jSONArray.optJSONObject(i), 4));
        }
    }

    /* JADX INFO: renamed from: vf */
    public static List<C7097mq> m29121vf(C7088k c7088k) {
        C7128yz c7128yzM28142bv;
        if (c7088k == null || (c7128yzM28142bv = c7088k.m28142bv()) == null) {
            return null;
        }
        return c7128yzM28142bv.f29789vf;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m29117a(C7088k c7088k) {
        C7128yz c7128yzM28142bv;
        List<C7097mq> list;
        return (c7088k == null || (c7128yzM28142bv = c7088k.m28142bv()) == null || (list = c7128yzM28142bv.f29789vf) == null || list.isEmpty()) ? false : true;
    }

    /* JADX INFO: renamed from: t */
    public static C7097mq m29120t(C7088k c7088k) {
        List<C7097mq> listM29121vf;
        if (m29117a(c7088k) && (listM29121vf = m29121vf(c7088k)) != null && !listM29121vf.isEmpty()) {
            for (C7097mq c7097mq : listM29121vf) {
                if (c7097mq != null && c7097mq.m28607l()) {
                    boolean z = c7097mq.mo28097dt() == 1;
                    if (1 == c7097mq.m28608mj() && z) {
                        return c7097mq;
                    }
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: dt */
    public static List<C7097mq> m29118dt(C7088k c7088k) {
        List<C7097mq> listM29121vf;
        if (!m29117a(c7088k) || (listM29121vf = m29121vf(c7088k)) == null || listM29121vf.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (C7097mq c7097mq : listM29121vf) {
            if (c7097mq != null && c7097mq.m28607l() && c7097mq.m28608mj() == 0) {
                arrayList.add(c7097mq);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m29119i(C7088k c7088k) {
        return (c7088k == null || C7088k.m28108t(c7088k) || C9390c.m44357a().m52321lw() || !m29117a(c7088k) || m29120t(c7088k) == null) ? false : true;
    }
}
