package com.byazt.p320dd;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.LongSparseArray;
import com.byazt.p302ci.C7348a;
import com.byazt.p320dd.C7490y;
import com.byazt.p401gx.C8084fo;
import com.byazt.p433if.C8306i;
import com.byazt.p433if.C8317w;
import com.byazt.p433if.C8318y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p764xe.AbstractC10688vf;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.dd.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 59, 71})
public class C7479dt extends AbstractC7487t {

    /* JADX INFO: renamed from: fo */
    public final RectF f31621fo;

    /* JADX INFO: renamed from: g */
    public final RectF f31622g;

    /* JADX INFO: renamed from: l */
    public boolean f31623l;

    /* JADX INFO: renamed from: mj */
    public AbstractC10688vf<Float, Float> f31624mj;

    /* JADX INFO: renamed from: y */
    public final List<AbstractC7487t> f31625y;

    /* JADX INFO: renamed from: z */
    public final Paint f31626z;

    public C7479dt(C8318y c8318y, C7490y c7490y, List<C7490y> list, C8317w c8317w, Context context) {
        int i;
        AbstractC7487t abstractC7487t;
        C7490y.a aVarM32025l;
        int i2;
        super(c8318y, c7490y);
        this.f31625y = new ArrayList();
        this.f31622g = new RectF();
        this.f31621fo = new RectF();
        this.f31626z = new Paint();
        this.f31623l = true;
        C7348a c7348aM32028ot = c7490y.m32028ot();
        if (c7348aM32028ot != null) {
            AbstractC10688vf<Float, Float> abstractC10688vfMo31024vf = c7348aM32028ot.mo31024vf();
            this.f31624mj = abstractC10688vfMo31024vf;
            m31974vf(abstractC10688vfMo31024vf);
            this.f31624mj.m52482vf(this);
        } else {
            this.f31624mj = null;
        }
        LongSparseArray longSparseArray = new LongSparseArray(c8317w.m38057h().size());
        int size = list.size() - 1;
        AbstractC7487t abstractC7487t2 = null;
        while (true) {
            if (size < 0) {
                break;
            }
            C7490y c7490y2 = list.get(size);
            AbstractC7487t abstractC7487tM31952vf = AbstractC7487t.m31952vf(this, c7490y2, c8318y, c8317w, context);
            if (abstractC7487tM31952vf != null) {
                longSparseArray.put(abstractC7487tM31952vf.m31964dt().m32022i(), abstractC7487tM31952vf);
                if (abstractC7487t2 != null) {
                    abstractC7487t2.m31973vf(abstractC7487tM31952vf);
                    abstractC7487t2 = null;
                } else {
                    this.f31625y.add(0, abstractC7487tM31952vf);
                    if (c7490y2 != null && (aVarM32025l = c7490y2.m32025l()) != null && ((i2 = AnonymousClass1.f31627vf[aVarM32025l.ordinal()]) == 1 || i2 == 2)) {
                        abstractC7487t2 = abstractC7487tM31952vf;
                    }
                }
            }
            size--;
        }
        for (i = 0; i < longSparseArray.size(); i++) {
            AbstractC7487t abstractC7487t3 = (AbstractC7487t) longSparseArray.get(longSparseArray.keyAt(i));
            if (abstractC7487t3 != null && (abstractC7487t = (AbstractC7487t) longSparseArray.get(abstractC7487t3.m31964dt().m32024ju())) != null) {
                abstractC7487t3.m31962a(abstractC7487t);
            }
        }
    }

    /* JADX INFO: renamed from: com.byazt.dd.dt$1, reason: invalid class name */
    @InterfaceC10114vf(m49241vf = {0, 1, 59, 22})
    public static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: vf */
        public static final /* synthetic */ int[] f31627vf;

        static {
            int[] iArr = new int[C7490y.a.values().length];
            f31627vf = iArr;
            try {
                iArr[C7490y.a.ADD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f31627vf[C7490y.a.INVERT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m31893a(boolean z) {
        this.f31623l = z;
    }

    @Override // com.byazt.p320dd.AbstractC7487t
    /* JADX INFO: renamed from: vf */
    public void mo31897vf(boolean z) {
        super.mo31897vf(z);
        Iterator<AbstractC7487t> it = this.f31625y.iterator();
        while (it.hasNext()) {
            it.next().mo31897vf(z);
        }
    }

    @Override // com.byazt.p320dd.AbstractC7487t
    /* JADX INFO: renamed from: a */
    public void mo31892a(Canvas canvas, Matrix matrix, int i) {
        super.mo31892a(canvas, matrix, i);
        C8306i.m37978vf("CompositionLayer#draw");
        this.f31621fo.set(0.0f, 0.0f, this.f31700t.m32036y(), this.f31700t.m32020g());
        matrix.mapRect(this.f31621fo);
        boolean z = this.f31676a.m38109fo() && this.f31625y.size() > 1 && i != 255;
        if (z) {
            this.f31626z.setAlpha(i);
            C8084fo.m36272vf(canvas, this.f31621fo, this.f31626z);
        } else {
            canvas.save();
        }
        if (z) {
            i = 255;
        }
        for (int size = this.f31625y.size() - 1; size >= 0; size--) {
            if ((!this.f31623l && "__container".equals(this.f31700t.m32035w())) || this.f31621fo.isEmpty() || canvas.clipRect(this.f31621fo)) {
                this.f31625y.get(size).mo31972vf(canvas, matrix, i);
            }
        }
        canvas.restore();
        C8306i.m37975a("CompositionLayer#draw");
    }

    @Override // com.byazt.p320dd.AbstractC7487t, com.byazt.p527mr.InterfaceC8970i
    /* JADX INFO: renamed from: vf */
    public void mo31896vf(RectF rectF, Matrix matrix, boolean z) {
        super.mo31896vf(rectF, matrix, z);
        for (int size = this.f31625y.size() - 1; size >= 0; size--) {
            this.f31622g.set(0.0f, 0.0f, 0.0f, 0.0f);
            this.f31625y.get(size).mo31896vf(this.f31622g, this.f31703vf, true);
            rectF.union(this.f31622g);
        }
    }

    /* JADX INFO: renamed from: h */
    public List<AbstractC7487t> m31894h() {
        return this.f31625y;
    }

    @Override // com.byazt.p320dd.AbstractC7487t
    /* JADX INFO: renamed from: vf */
    public void mo31895vf(float f) {
        super.mo31895vf(f);
        if (this.f31624mj != null) {
            f = ((this.f31624mj.mo52449mj().floatValue() * this.f31700t.m32033vf().m38060ju()) - this.f31700t.m32033vf().m38074w()) / (this.f31676a.m38135td().m38059jq() + 0.01f);
        }
        if (this.f31624mj == null) {
            f -= this.f31700t.m32031t();
        }
        if (this.f31700t.m32013a() != 0.0f && !"__container".equals(this.f31700t.m32035w())) {
            f /= this.f31700t.m32013a();
        }
        for (int size = this.f31625y.size() - 1; size >= 0; size--) {
            this.f31625y.get(size).mo31895vf(f);
        }
    }
}
