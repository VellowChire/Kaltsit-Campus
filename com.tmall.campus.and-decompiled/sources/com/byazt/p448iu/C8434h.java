package com.byazt.p448iu;

import android.graphics.PointF;
import com.byazt.p401gx.C8085g;
import com.byazt.p401gx.C8090w;
import com.byazt.p626rg.C9753vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.iu.h */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1111, 417})
public class C8434h {

    /* JADX INFO: renamed from: a */
    public PointF f37099a;

    /* JADX INFO: renamed from: t */
    public boolean f37100t;

    /* JADX INFO: renamed from: vf */
    public final List<C9753vf> f37101vf;

    public C8434h(PointF pointF, boolean z, List<C9753vf> list) {
        this.f37099a = pointF;
        this.f37100t = z;
        this.f37101vf = new ArrayList(list);
    }

    public C8434h() {
        this.f37101vf = new ArrayList();
    }

    /* JADX INFO: renamed from: vf */
    public void m38548vf(float f, float f2) {
        if (this.f37099a == null) {
            this.f37099a = new PointF();
        }
        this.f37099a.set(f, f2);
    }

    /* JADX INFO: renamed from: vf */
    public PointF m38547vf() {
        return this.f37099a;
    }

    /* JADX INFO: renamed from: vf */
    public void m38550vf(boolean z) {
        this.f37100t = z;
    }

    /* JADX INFO: renamed from: a */
    public boolean m38545a() {
        return this.f37100t;
    }

    /* JADX INFO: renamed from: t */
    public List<C9753vf> m38546t() {
        return this.f37101vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m38549vf(C8434h c8434h, C8434h c8434h2, float f) {
        if (this.f37099a == null) {
            this.f37099a = new PointF();
        }
        this.f37100t = c8434h.m38545a() || c8434h2.m38545a();
        if (c8434h.m38546t().size() != c8434h2.m38546t().size()) {
            C8090w.m36330a("Curves must have the same number of control points. Shape 1: " + c8434h.m38546t().size() + "\tShape 2: " + c8434h2.m38546t().size());
        }
        int iMin = Math.min(c8434h.m38546t().size(), c8434h2.m38546t().size());
        if (this.f37101vf.size() < iMin) {
            for (int size = this.f37101vf.size(); size < iMin; size++) {
                this.f37101vf.add(new C9753vf());
            }
        } else if (this.f37101vf.size() > iMin) {
            for (int size2 = this.f37101vf.size() - 1; size2 >= iMin; size2--) {
                List<C9753vf> list = this.f37101vf;
                list.remove(list.size() - 1);
            }
        }
        PointF pointFM38547vf = c8434h.m38547vf();
        PointF pointFM38547vf2 = c8434h2.m38547vf();
        m38548vf(C8085g.m36286vf(pointFM38547vf.x, pointFM38547vf2.x, f), C8085g.m36286vf(pointFM38547vf.y, pointFM38547vf2.y, f));
        for (int size3 = this.f37101vf.size() - 1; size3 >= 0; size3--) {
            C9753vf c9753vf = c8434h.m38546t().get(size3);
            C9753vf c9753vf2 = c8434h2.m38546t().get(size3);
            PointF pointFM46997vf = c9753vf.m46997vf();
            PointF pointFM46993a = c9753vf.m46993a();
            PointF pointFM46995t = c9753vf.m46995t();
            PointF pointFM46997vf2 = c9753vf2.m46997vf();
            PointF pointFM46993a2 = c9753vf2.m46993a();
            PointF pointFM46995t2 = c9753vf2.m46995t();
            this.f37101vf.get(size3).m46998vf(C8085g.m36286vf(pointFM46997vf.x, pointFM46997vf2.x, f), C8085g.m36286vf(pointFM46997vf.y, pointFM46997vf2.y, f));
            this.f37101vf.get(size3).m46994a(C8085g.m36286vf(pointFM46993a.x, pointFM46993a2.x, f), C8085g.m36286vf(pointFM46993a.y, pointFM46993a2.y, f));
            this.f37101vf.get(size3).m46996t(C8085g.m36286vf(pointFM46995t.x, pointFM46995t2.x, f), C8085g.m36286vf(pointFM46995t.y, pointFM46995t2.y, f));
        }
    }

    public String toString() {
        return "ShapeData{numCurves=" + this.f37101vf.size() + "closed=" + this.f37100t + DinamicTokenizer.TokenRBR;
    }
}
