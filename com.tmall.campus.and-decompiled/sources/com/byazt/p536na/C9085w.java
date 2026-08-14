package com.byazt.p536na;

import android.os.Bundle;
import com.byazt.p303cj.C7367g;
import com.byazt.p303cj.C7381y;
import com.byazt.p479kg.C8607vf;
import com.byazt.p600qa.C9549fo;
import com.byazt.p600qa.C9552ju;
import com.byazt.p656sl.C9946a;
import com.byazt.p656sl.C9948vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p742wi.C10448a;
import com.byazt.p742wi.C10457y;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.na.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 465, 80})
public class C9085w extends AbstractC9079a {

    /* JADX INFO: renamed from: a */
    public static final long[] f40264a = {60000};

    /* JADX INFO: renamed from: dt */
    public boolean f40265dt;

    /* JADX INFO: renamed from: t */
    public long f40266t;

    /* JADX INFO: renamed from: vf */
    public void m42599vf(boolean z) {
        this.f40265dt = z;
    }

    public C9085w(C9080dt c9080dt) {
        super(c9080dt);
        this.f40265dt = true;
    }

    @Override // com.byazt.p536na.AbstractC9079a
    /* JADX INFO: renamed from: vf */
    public long mo42567vf() {
        long jM31083e = this.f40228vf.m42583t().m31083e();
        if (jM31083e > 60000 || jM31083e <= 0) {
            jM31083e = 60000;
        }
        f40264a[0] = jM31083e;
        return this.f40266t + jM31083e;
    }

    @Override // com.byazt.p536na.AbstractC9079a
    /* JADX INFO: renamed from: a */
    public long[] mo42562a() {
        return f40264a;
    }

    @Override // com.byazt.p536na.AbstractC9079a
    /* JADX INFO: renamed from: t */
    public boolean mo42566t() {
        Bundle bundleM42595vf;
        long jCurrentTimeMillis = System.currentTimeMillis();
        C9082mj c9082mjM42586w = this.f40228vf.m42586w();
        if (c9082mjM42586w != null && (bundleM42595vf = c9082mjM42586w.m42595vf(jCurrentTimeMillis, 50000L)) != null) {
            C8607vf.m39847vf("play_session", bundleM42595vf, 1);
            C8607vf.m39830a();
        }
        C10448a c10448aM42578a = this.f40228vf.m42578a();
        C7367g c7367gM42579dt = this.f40228vf.m42579dt();
        if (c7367gM42579dt.m31060l() != 0) {
            JSONObject jSONObjectM45800t = C9552ju.m45800t(c7367gM42579dt.m31064vf());
            if (jSONObjectM45800t != null) {
                m42598vf(c10448aM42578a.m51020vf(jSONObjectM45800t));
                this.f40266t = System.currentTimeMillis();
                return true;
            }
            C9549fo.m45783a((Throwable) null);
        }
        return false;
    }

    /* JADX INFO: renamed from: vf */
    private void m42598vf(ArrayList<C10457y> arrayList) {
        int iM48026vf;
        C10448a c10448aM42578a = this.f40228vf.m42578a();
        ArrayList<C10457y> arrayList2 = new ArrayList<>();
        ArrayList<C10457y> arrayList3 = new ArrayList<>();
        C7381y c7381yM42583t = this.f40228vf.m42583t();
        ArrayList arrayList4 = new ArrayList();
        if (!arrayList.isEmpty()) {
            arrayList4.addAll(arrayList);
        }
        ArrayList<C10457y> arrayListM51019vf = c10448aM42578a.m51019vf();
        if (!arrayListM51019vf.isEmpty()) {
            arrayList4.addAll(arrayListM51019vf);
        }
        if (arrayList4.size() > 0) {
            Iterator it = arrayList4.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                C10457y c10457y = (C10457y) it.next();
                byte[] bArr = c10457y.f47590l;
                if (bArr == null || bArr.length <= 0) {
                    arrayList2.add(c10457y);
                } else {
                    if (this.f40265dt) {
                        C9080dt c9080dt = this.f40228vf;
                        iM48026vf = C9948vf.m48026vf(C9946a.m48018vf(c9080dt, c9080dt.getContext(), this.f40228vf.m42579dt().m31064vf()), c10457y.f47590l, c7381yM42583t);
                    } else {
                        iM48026vf = 200;
                    }
                    if (C9948vf.m48034vf(iM48026vf)) {
                        if (arrayList.contains(c10457y)) {
                            c10457y.f47587h = iM48026vf;
                            arrayList3.add(c10457y);
                        }
                    } else if (iM48026vf == 200) {
                        arrayList2.add(c10457y);
                    } else {
                        c10457y.f47587h = iM48026vf;
                        arrayList3.add(c10457y);
                    }
                }
            }
            if (arrayList2.size() > 0 || arrayList3.size() > 0) {
                c10448aM42578a.setResult(arrayList2, arrayList3, arrayList);
            }
            C9549fo.m45784dt(mo42563dt() + TextNode.PADDING_TEXT + arrayList2.size() + TextNode.PADDING_TEXT + arrayList4.size(), null);
        }
    }

    @Override // com.byazt.p536na.AbstractC9079a
    /* JADX INFO: renamed from: dt */
    public String mo42563dt() {
        return "s";
    }
}
