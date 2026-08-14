package com.byazt.p271az;

import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11136po;
import com.byazt.pny.C9503dt;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.az.mg */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 315, 1719})
public class C7094mg {

    /* JADX INFO: renamed from: a */
    public long f29385a;

    /* JADX INFO: renamed from: t */
    public int f29386t;

    /* JADX INFO: renamed from: vf */
    public int f29387vf;

    /* JADX INFO: renamed from: vf */
    public static C7094mg m28578vf(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        C7094mg c7094mg = new C7094mg();
        c7094mg.f29387vf = jSONObject.optInt("refresh_control", 0);
        c7094mg.f29385a = jSONObject.optLong("refresh_imp_max_time", 0L);
        c7094mg.f29386t = jSONObject.optInt("refresh_num", 0);
        return c7094mg;
    }

    /* JADX INFO: renamed from: a */
    public void m28582a(JSONObject jSONObject) {
        try {
            jSONObject.put("refresh_control", this.f29387vf);
            jSONObject.put("refresh_imp_max_time", this.f29385a);
            jSONObject.put("refresh_num", this.f29386t);
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m28579vf(C7088k c7088k) {
        C7094mg c7094mgM28276kw;
        return (c7088k == null || (c7094mgM28276kw = c7088k.m28276kw()) == null || c7094mgM28276kw.m28584vf() != 1) ? false : true;
    }

    /* JADX INFO: renamed from: vf */
    public int m28584vf() {
        return this.f29387vf;
    }

    /* JADX INFO: renamed from: a */
    public long m28581a() {
        return this.f29385a;
    }

    /* JADX INFO: renamed from: t */
    public int m28583t() {
        return this.f29386t;
    }

    /* JADX INFO: renamed from: a */
    public static int m28576a(C7088k c7088k) {
        C7094mg c7094mgM28276kw;
        if (c7088k == null || (c7094mgM28276kw = c7088k.m28276kw()) == null) {
            return 0;
        }
        return c7094mgM28276kw.m28583t();
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m28580vf(List<C7088k> list) {
        Iterator<C7088k> it = list.iterator();
        boolean z = false;
        boolean z2 = false;
        while (it.hasNext()) {
            if (it.next().m28183ej() == 100.0f) {
                z = true;
            } else {
                z2 = true;
            }
        }
        return (z && z2) ? false : true;
    }

    /* JADX INFO: renamed from: t */
    public static boolean m28577t(C7088k c7088k) {
        return C9390c.m44357a().m52317lg(String.valueOf(C11136po.m54514l(c7088k))) && m28579vf(c7088k) && !C9503dt.m45455vf(String.valueOf(C11136po.m54514l(c7088k)));
    }
}
