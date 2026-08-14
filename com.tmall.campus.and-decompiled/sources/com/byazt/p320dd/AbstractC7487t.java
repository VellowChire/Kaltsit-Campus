package com.byazt.p320dd;

import android.content.Context;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import com.byazt.p266as.C7048vf;
import com.byazt.p320dd.C7490y;
import com.byazt.p401gx.C8084fo;
import com.byazt.p401gx.C8090w;
import com.byazt.p433if.C8304g;
import com.byazt.p433if.C8306i;
import com.byazt.p433if.C8317w;
import com.byazt.p433if.C8318y;
import com.byazt.p436ii.C8335fo;
import com.byazt.p448iu.C8434h;
import com.byazt.p448iu.C8444vf;
import com.byazt.p448iu.C8446y;
import com.byazt.p527mr.InterfaceC8970i;
import com.byazt.p527mr.InterfaceC8978t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p764xe.AbstractC10688vf;
import com.byazt.p764xe.C10677dt;
import com.byazt.p764xe.C10686qa;
import com.byazt.p764xe.C10690y;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.dd.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 59, 15})
public abstract class AbstractC7487t implements AbstractC10688vf.vf, InterfaceC8970i {

    /* JADX INFO: renamed from: a */
    public final C8318y f31676a;

    /* JADX INFO: renamed from: c */
    public final RectF f31677c;

    /* JADX INFO: renamed from: cp */
    public final String f31678cp;

    /* JADX INFO: renamed from: cz */
    public final RectF f31679cz;

    /* JADX INFO: renamed from: dt */
    public final C10686qa f31680dt;

    /* JADX INFO: renamed from: e */
    public C10677dt f31681e;

    /* JADX INFO: renamed from: gn */
    public boolean f31684gn;

    /* JADX INFO: renamed from: h */
    public final Paint f31685h;

    /* JADX INFO: renamed from: i */
    public float f31686i;

    /* JADX INFO: renamed from: jq */
    public final RectF f31687jq;

    /* JADX INFO: renamed from: ju */
    public final Paint f31688ju;

    /* JADX INFO: renamed from: lg */
    public final Paint f31690lg;

    /* JADX INFO: renamed from: mg */
    public boolean f31691mg;

    /* JADX INFO: renamed from: n */
    public Paint f31693n;

    /* JADX INFO: renamed from: ot */
    public final RectF f31694ot;

    /* JADX INFO: renamed from: p */
    public C10690y f31695p;

    /* JADX INFO: renamed from: pw */
    public AbstractC7487t f31696pw;

    /* JADX INFO: renamed from: qa */
    public final Paint f31697qa;

    /* JADX INFO: renamed from: r */
    public final Matrix f31698r;

    /* JADX INFO: renamed from: s */
    public float f31699s;

    /* JADX INFO: renamed from: t */
    public final C7490y f31700t;

    /* JADX INFO: renamed from: td */
    public List<AbstractC7487t> f31701td;

    /* JADX INFO: renamed from: tn */
    public final RectF f31702tn;

    /* JADX INFO: renamed from: vf */
    public final Matrix f31703vf;

    /* JADX INFO: renamed from: w */
    public BlurMaskFilter f31704w;

    /* JADX INFO: renamed from: ww */
    public AbstractC7487t f31705ww;

    /* JADX INFO: renamed from: y */
    public boolean f31706y;

    /* JADX INFO: renamed from: yz */
    public final List<AbstractC10688vf<?, ?>> f31707yz;

    /* JADX INFO: renamed from: mj */
    public final Handler f31692mj = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: g */
    public final Path f31683g = new Path();

    /* JADX INFO: renamed from: fo */
    public final Matrix f31682fo = new Matrix();

    /* JADX INFO: renamed from: z */
    public final Matrix f31708z = new Matrix();

    /* JADX INFO: renamed from: l */
    public final Paint f31689l = new C7048vf(1);

    @Override // com.byazt.p527mr.InterfaceC8978t
    /* JADX INFO: renamed from: vf */
    public void mo31976vf(List<InterfaceC8978t> list, List<InterfaceC8978t> list2) {
    }

    /* JADX INFO: renamed from: a */
    public boolean m31963a() {
        return this.f31706y;
    }

    /* JADX INFO: renamed from: t */
    public void m31969t() {
        this.f31706y = true;
    }

    /* JADX INFO: renamed from: vf */
    public void m31975vf(Runnable runnable) {
        this.f31692mj.post(runnable);
    }

    /* JADX INFO: renamed from: vf */
    public static AbstractC7487t m31952vf(C7479dt c7479dt, C7490y c7490y, C8318y c8318y, C8317w c8317w, Context context) {
        switch (AnonymousClass2.f31711vf[c7490y.m32037z().ordinal()]) {
            case 1:
                return new C7480fo(c8318y, c7490y, c7479dt, c8317w);
            case 2:
                return new C7479dt(c8318y, c7490y, c8317w.m38051a(c7490y.m32027mj()), c8317w, context);
            case 3:
                return new C7491z(c8318y, c7490y);
            case 4:
                if (m31960vf(c8318y, c7490y, "text:")) {
                    return new C7489w(c8318y, c7490y, context);
                }
                if (m31960vf(c8318y, c7490y, "videoview:")) {
                    C8304g.vf vfVarM31953vf = m31953vf(c8318y, c7490y);
                    if (vfVarM31953vf != null) {
                        C8304g.vf.C25993vf c25993vf = vfVarM31953vf.f36570vf;
                        if (c25993vf != null && c25993vf.f36571vf > 0.0f) {
                            return new C7483i(c8318y, c7490y, context, c25993vf);
                        }
                        if (vfVarM31953vf.f36569a) {
                            return new C7478a(c8318y, c7490y, context);
                        }
                        return new C7482h(c8318y, c7490y, context);
                    }
                    return new C7482h(c8318y, c7490y, context);
                }
                if (m31960vf(c8318y, c7490y, "animview:")) {
                    return new C7488vf(c8318y, c7490y, context);
                }
                if (m31960vf(c8318y, c7490y, "view:")) {
                    return new C7484ju(c8318y, c7490y, context);
                }
                C7486mj c7486mj = new C7486mj(c8318y, c7490y);
                c7486mj.m31939h();
                return c7486mj;
            case 5:
                return new C7481g(c8318y, c7490y);
            case 6:
                return new C7485l(c8318y, c7490y);
            default:
                C8090w.m36330a("Unknown layer type " + c7490y.m32037z());
                return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    private static C8304g.vf m31953vf(C8318y c8318y, C7490y c7490y) {
        C8304g c8304gM38156w;
        if (c8318y == null || c7490y == null || (c8304gM38156w = c8318y.m38156w(c7490y.m32027mj())) == null) {
            return null;
        }
        return c8304gM38156w.m37952fo();
    }

    /* JADX INFO: renamed from: vf */
    private static boolean m31960vf(C8318y c8318y, C7490y c7490y, String str) {
        C8304g c8304gM38156w;
        if (c8318y == null || c7490y == null || str == null || (c8304gM38156w = c8318y.m38156w(c7490y.m32027mj())) == null) {
            return false;
        }
        return str.equals(c8304gM38156w.m37954h());
    }

    public AbstractC7487t(C8318y c8318y, C7490y c7490y) {
        PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
        this.f31688ju = new C7048vf(1, mode);
        PorterDuff.Mode mode2 = PorterDuff.Mode.DST_OUT;
        this.f31685h = new C7048vf(1, mode2);
        C7048vf c7048vf = new C7048vf(1);
        this.f31690lg = c7048vf;
        this.f31697qa = new C7048vf(PorterDuff.Mode.CLEAR);
        this.f31679cz = new RectF();
        this.f31687jq = new RectF();
        this.f31702tn = new RectF();
        this.f31677c = new RectF();
        this.f31694ot = new RectF();
        this.f31703vf = new Matrix();
        this.f31707yz = new ArrayList();
        this.f31691mg = true;
        this.f31686i = 0.0f;
        this.f31698r = new Matrix();
        this.f31699s = 1.0f;
        this.f31676a = c8318y;
        this.f31700t = c7490y;
        this.f31678cp = c7490y.m32035w() + "#draw";
        if (c7490y.m32025l() == C7490y.a.INVERT) {
            c7048vf.setXfermode(new PorterDuffXfermode(mode2));
        } else {
            c7048vf.setXfermode(new PorterDuffXfermode(mode));
        }
        C10686qa c10686qaM31028fo = c7490y.m32026lg().m31028fo();
        this.f31680dt = c10686qaM31028fo;
        c10686qaM31028fo.m52473vf((AbstractC10688vf.vf) this);
        if (c7490y.m32019fo() != null && !c7490y.m32019fo().isEmpty()) {
            C10690y c10690y = new C10690y(c7490y.m32019fo());
            this.f31695p = c10690y;
            Iterator<AbstractC10688vf<C8434h, Path>> it = c10690y.m52494a().iterator();
            while (it.hasNext()) {
                it.next().m52482vf(this);
            }
            for (AbstractC10688vf<Integer, Integer> abstractC10688vf : this.f31695p.m52495t()) {
                m31974vf(abstractC10688vf);
                abstractC10688vf.m52482vf(this);
            }
        }
        m31945h();
    }

    /* JADX INFO: renamed from: vf */
    public void mo31897vf(boolean z) {
        if (z && this.f31693n == null) {
            this.f31693n = new C7048vf();
        }
        this.f31684gn = z;
    }

    @Override // com.byazt.p764xe.AbstractC10688vf.vf
    /* JADX INFO: renamed from: vf */
    public void mo31970vf() {
        m31947lg();
    }

    /* JADX INFO: renamed from: dt */
    public C7490y m31964dt() {
        return this.f31700t;
    }

    /* JADX INFO: renamed from: vf */
    public void m31973vf(AbstractC7487t abstractC7487t) {
        this.f31696pw = abstractC7487t;
    }

    /* JADX INFO: renamed from: i */
    public boolean m31967i() {
        return this.f31696pw != null;
    }

    /* JADX INFO: renamed from: a */
    public void m31962a(AbstractC7487t abstractC7487t) {
        this.f31705ww = abstractC7487t;
    }

    /* JADX INFO: renamed from: h */
    private void m31945h() {
        if (!this.f31700t.m32017dt().isEmpty()) {
            C10677dt c10677dt = new C10677dt(this.f31700t.m32017dt());
            this.f31681e = c10677dt;
            c10677dt.m52481vf();
            this.f31681e.m52482vf(new AbstractC10688vf.vf() { // from class: com.byazt.dd.t.1
                @Override // com.byazt.p764xe.AbstractC10688vf.vf
                /* JADX INFO: renamed from: vf */
                public void mo31970vf() {
                    AbstractC7487t abstractC7487t = AbstractC7487t.this;
                    abstractC7487t.m31942a(abstractC7487t.f31681e.m52453g() == 1.0f);
                }
            });
            m31942a(this.f31681e.mo52449mj().floatValue() == 1.0f);
            m31974vf(this.f31681e);
            return;
        }
        m31942a(true);
    }

    /* JADX INFO: renamed from: lg */
    private void m31947lg() {
        this.f31676a.invalidateSelf();
    }

    /* JADX INFO: renamed from: vf */
    public void m31974vf(AbstractC10688vf<?, ?> abstractC10688vf) {
        if (abstractC10688vf == null) {
            return;
        }
        this.f31707yz.add(abstractC10688vf);
    }

    /* JADX INFO: renamed from: w */
    public Matrix m31977w() {
        return this.f31698r;
    }

    /* JADX INFO: renamed from: mj */
    public String m31968mj() {
        C7490y c7490y = this.f31700t;
        if (c7490y != null) {
            return c7490y.m32027mj();
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public void mo31896vf(RectF rectF, Matrix matrix, boolean z) {
        this.f31679cz.set(0.0f, 0.0f, 0.0f, 0.0f);
        m31943cz();
        this.f31703vf.set(matrix);
        if (z) {
            List<AbstractC7487t> list = this.f31701td;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.f31703vf.preConcat(this.f31701td.get(size).f31680dt.m52468dt());
                }
            } else {
                AbstractC7487t abstractC7487t = this.f31705ww;
                if (abstractC7487t != null) {
                    this.f31703vf.preConcat(abstractC7487t.f31680dt.m52468dt());
                }
            }
        }
        this.f31703vf.preConcat(this.f31680dt.m52468dt());
    }

    @Override // com.byazt.p527mr.InterfaceC8970i
    /* JADX INFO: renamed from: vf */
    public void mo31972vf(Canvas canvas, Matrix matrix, int i) {
        Paint paint;
        Integer numMo52449mj;
        C8306i.m37978vf(this.f31678cp);
        if (!this.f31691mg || this.f31700t.m32015cp()) {
            C8306i.m37975a(this.f31678cp);
            return;
        }
        m31943cz();
        C8306i.m37978vf("Layer#parentMatrix");
        this.f31698r.set(matrix);
        this.f31682fo.reset();
        this.f31682fo.set(matrix);
        for (int size = this.f31701td.size() - 1; size >= 0; size--) {
            this.f31682fo.preConcat(this.f31701td.get(size).f31680dt.m52468dt());
        }
        C8306i.m37975a("Layer#parentMatrix");
        AbstractC10688vf<?, Integer> abstractC10688vfM52470vf = this.f31680dt.m52470vf();
        int iIntValue = (int) ((((i / 255.0f) * ((abstractC10688vfM52470vf == null || (numMo52449mj = abstractC10688vfM52470vf.mo52449mj()) == null) ? 100 : numMo52449mj.intValue())) / 100.0f) * 255.0f);
        if (!m31967i() && !m31966g()) {
            this.f31682fo.preConcat(this.f31680dt.m52468dt());
            C8306i.m37978vf("Layer#drawLayer");
            mo31892a(canvas, this.f31682fo, iIntValue);
            C8306i.m37975a("Layer#drawLayer");
            m31950t(C8306i.m37975a(this.f31678cp));
            return;
        }
        C8306i.m37978vf("Layer#computeBounds");
        mo31896vf(this.f31679cz, this.f31682fo, false);
        m31941a(this.f31679cz, matrix);
        this.f31682fo.preConcat(this.f31680dt.m52468dt());
        m31958vf(this.f31679cz, this.f31682fo);
        this.f31687jq.set(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight());
        canvas.getMatrix(this.f31708z);
        if (!this.f31708z.isIdentity()) {
            Matrix matrix2 = this.f31708z;
            matrix2.invert(matrix2);
            this.f31708z.mapRect(this.f31687jq);
        }
        if (!this.f31679cz.intersect(this.f31687jq)) {
            this.f31679cz.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
        C8306i.m37975a("Layer#computeBounds");
        if (this.f31679cz.width() >= 1.0f && this.f31679cz.height() >= 1.0f) {
            C8306i.m37978vf("Layer#saveLayer");
            this.f31689l.setAlpha(255);
            C8084fo.m36272vf(canvas, this.f31679cz, this.f31689l);
            C8306i.m37975a("Layer#saveLayer");
            m31954vf(canvas);
            C8306i.m37978vf("Layer#drawLayer");
            mo31892a(canvas, this.f31682fo, iIntValue);
            C8306i.m37975a("Layer#drawLayer");
            if (m31966g()) {
                m31955vf(canvas, this.f31682fo);
            }
            if (m31967i()) {
                C8306i.m37978vf("Layer#drawMatte");
                C8306i.m37978vf("Layer#saveLayer");
                C8084fo.m36273vf(canvas, this.f31679cz, this.f31690lg, 19);
                C8306i.m37975a("Layer#saveLayer");
                m31954vf(canvas);
                this.f31696pw.mo31972vf(canvas, matrix, iIntValue);
                C8306i.m37978vf("Layer#restoreLayer");
                canvas.restore();
                C8306i.m37975a("Layer#restoreLayer");
                C8306i.m37975a("Layer#drawMatte");
            }
            C8306i.m37978vf("Layer#restoreLayer");
            canvas.restore();
            C8306i.m37975a("Layer#restoreLayer");
        }
        if (this.f31684gn && (paint = this.f31693n) != null) {
            paint.setStyle(Paint.Style.STROKE);
            this.f31693n.setColor(-251901);
            this.f31693n.setStrokeWidth(4.0f);
            canvas.drawRect(this.f31679cz, this.f31693n);
            this.f31693n.setStyle(Paint.Style.FILL);
            this.f31693n.setColor(1357638635);
            canvas.drawRect(this.f31679cz, this.f31693n);
        }
        m31950t(C8306i.m37975a(this.f31678cp));
    }

    /* JADX INFO: renamed from: t */
    private void m31950t(float f) {
        this.f31676a.m38135td().m38065t().m37980vf(this.f31700t.m32035w(), f);
    }

    /* JADX INFO: renamed from: vf */
    private void m31954vf(Canvas canvas) {
        C8306i.m37978vf("Layer#clearLayer");
        RectF rectF = this.f31679cz;
        canvas.drawRect(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f, this.f31697qa);
        C8306i.m37975a("Layer#clearLayer");
    }

    /* JADX INFO: renamed from: vf */
    private void m31958vf(RectF rectF, Matrix matrix) {
        this.f31702tn.set(0.0f, 0.0f, 0.0f, 0.0f);
        if (m31966g()) {
            int size = this.f31695p.m52496vf().size();
            for (int i = 0; i < size; i++) {
                C8446y c8446y = this.f31695p.m52496vf().get(i);
                Path pathMo52449mj = this.f31695p.m52494a().get(i).mo52449mj();
                if (pathMo52449mj != null) {
                    this.f31683g.set(pathMo52449mj);
                    this.f31683g.transform(matrix);
                    int i2 = AnonymousClass2.f31710a[c8446y.m38609vf().ordinal()];
                    if (i2 == 1 || i2 == 2) {
                        return;
                    }
                    if ((i2 == 3 || i2 == 4) && c8446y.m38607dt()) {
                        return;
                    }
                    this.f31683g.computeBounds(this.f31694ot, false);
                    if (i == 0) {
                        this.f31702tn.set(this.f31694ot);
                    } else {
                        RectF rectF2 = this.f31702tn;
                        rectF2.set(Math.min(rectF2.left, this.f31694ot.left), Math.min(this.f31702tn.top, this.f31694ot.top), Math.max(this.f31702tn.right, this.f31694ot.right), Math.max(this.f31702tn.bottom, this.f31694ot.bottom));
                    }
                }
            }
            if (rectF.intersect(this.f31702tn)) {
                return;
            }
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    /* JADX INFO: renamed from: com.byazt.dd.t$2, reason: invalid class name */
    @InterfaceC10114vf(m49241vf = {0, 1, 59, 200})
    public static /* synthetic */ class AnonymousClass2 {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f31710a;

        /* JADX INFO: renamed from: vf */
        public static final /* synthetic */ int[] f31711vf;

        static {
            int[] iArr = new int[C8446y.vf.values().length];
            f31710a = iArr;
            try {
                iArr[C8446y.vf.MASK_MODE_NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f31710a[C8446y.vf.MASK_MODE_SUBTRACT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f31710a[C8446y.vf.MASK_MODE_INTERSECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f31710a[C8446y.vf.MASK_MODE_ADD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[C7490y.vf.values().length];
            f31711vf = iArr2;
            try {
                iArr2[C7490y.vf.SHAPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f31711vf[C7490y.vf.PRE_COMP.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f31711vf[C7490y.vf.SOLID.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f31711vf[C7490y.vf.IMAGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f31711vf[C7490y.vf.NULL.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f31711vf[C7490y.vf.TEXT.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f31711vf[C7490y.vf.UNKNOWN.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m31941a(RectF rectF, Matrix matrix) {
        if (m31967i() && this.f31700t.m32025l() != C7490y.a.INVERT) {
            this.f31677c.set(0.0f, 0.0f, 0.0f, 0.0f);
            this.f31696pw.mo31896vf(this.f31677c, matrix, true);
            if (rectF.intersect(this.f31677c)) {
                return;
            }
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    /* JADX INFO: renamed from: y */
    public float m31978y() {
        return this.f31699s;
    }

    /* JADX INFO: renamed from: vf */
    public void m31971vf(int i) {
        this.f31699s = ((this.f31680dt.m52470vf() != null ? this.f31680dt.m52470vf().mo52449mj().intValue() : 100) / 100.0f) * (i / 255.0f);
    }

    /* JADX INFO: renamed from: a */
    public void mo31892a(Canvas canvas, Matrix matrix, int i) {
        m31971vf(i);
    }

    /* JADX INFO: renamed from: vf */
    private void m31955vf(Canvas canvas, Matrix matrix) {
        C8306i.m37978vf("Layer#saveLayer");
        C8084fo.m36273vf(canvas, this.f31679cz, this.f31688ju, 19);
        if (Build.VERSION.SDK_INT < 28) {
            m31954vf(canvas);
        }
        C8306i.m37975a("Layer#saveLayer");
        for (int i = 0; i < this.f31695p.m52496vf().size(); i++) {
            C8446y c8446y = this.f31695p.m52496vf().get(i);
            AbstractC10688vf<C8434h, Path> abstractC10688vf = this.f31695p.m52494a().get(i);
            AbstractC10688vf<Integer, Integer> abstractC10688vf2 = this.f31695p.m52495t().get(i);
            int i2 = AnonymousClass2.f31710a[c8446y.m38609vf().ordinal()];
            if (i2 != 1) {
                if (i2 == 2) {
                    if (i == 0) {
                        this.f31689l.setColor(-16777216);
                        this.f31689l.setAlpha(255);
                        canvas.drawRect(this.f31679cz, this.f31689l);
                    }
                    if (c8446y.m38607dt()) {
                        m31951t(canvas, matrix, abstractC10688vf, abstractC10688vf2);
                    } else {
                        m31956vf(canvas, matrix, abstractC10688vf);
                    }
                } else if (i2 != 3) {
                    if (i2 == 4) {
                        if (c8446y.m38607dt()) {
                            m31940a(canvas, matrix, abstractC10688vf, abstractC10688vf2);
                        } else {
                            m31957vf(canvas, matrix, abstractC10688vf, abstractC10688vf2);
                        }
                    }
                } else if (c8446y.m38607dt()) {
                    m31946i(canvas, matrix, abstractC10688vf, abstractC10688vf2);
                } else {
                    m31944dt(canvas, matrix, abstractC10688vf, abstractC10688vf2);
                }
            } else if (m31948qa()) {
                this.f31689l.setAlpha(255);
                canvas.drawRect(this.f31679cz, this.f31689l);
            }
        }
        C8306i.m37978vf("Layer#restoreLayer");
        canvas.restore();
        C8306i.m37975a("Layer#restoreLayer");
    }

    /* JADX INFO: renamed from: qa */
    private boolean m31948qa() {
        if (this.f31695p.m52494a().isEmpty()) {
            return false;
        }
        for (int i = 0; i < this.f31695p.m52496vf().size(); i++) {
            if (this.f31695p.m52496vf().get(i).m38609vf() != C8446y.vf.MASK_MODE_NONE) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: vf */
    private void m31957vf(Canvas canvas, Matrix matrix, AbstractC10688vf<C8434h, Path> abstractC10688vf, AbstractC10688vf<Integer, Integer> abstractC10688vf2) {
        this.f31683g.set(abstractC10688vf.mo52449mj());
        this.f31683g.transform(matrix);
        this.f31689l.setAlpha((int) (abstractC10688vf2.mo52449mj().intValue() * 2.55f));
        canvas.drawPath(this.f31683g, this.f31689l);
    }

    /* JADX INFO: renamed from: a */
    private void m31940a(Canvas canvas, Matrix matrix, AbstractC10688vf<C8434h, Path> abstractC10688vf, AbstractC10688vf<Integer, Integer> abstractC10688vf2) {
        C8084fo.m36272vf(canvas, this.f31679cz, this.f31689l);
        canvas.drawRect(this.f31679cz, this.f31689l);
        this.f31683g.set(abstractC10688vf.mo52449mj());
        this.f31683g.transform(matrix);
        this.f31689l.setAlpha((int) (abstractC10688vf2.mo52449mj().intValue() * 2.55f));
        canvas.drawPath(this.f31683g, this.f31685h);
        canvas.restore();
    }

    /* JADX INFO: renamed from: vf */
    private void m31956vf(Canvas canvas, Matrix matrix, AbstractC10688vf<C8434h, Path> abstractC10688vf) {
        this.f31683g.set(abstractC10688vf.mo52449mj());
        this.f31683g.transform(matrix);
        canvas.drawPath(this.f31683g, this.f31685h);
    }

    /* JADX INFO: renamed from: t */
    private void m31951t(Canvas canvas, Matrix matrix, AbstractC10688vf<C8434h, Path> abstractC10688vf, AbstractC10688vf<Integer, Integer> abstractC10688vf2) {
        C8084fo.m36272vf(canvas, this.f31679cz, this.f31685h);
        canvas.drawRect(this.f31679cz, this.f31689l);
        this.f31685h.setAlpha((int) (abstractC10688vf2.mo52449mj().intValue() * 2.55f));
        this.f31683g.set(abstractC10688vf.mo52449mj());
        this.f31683g.transform(matrix);
        canvas.drawPath(this.f31683g, this.f31685h);
        canvas.restore();
    }

    /* JADX INFO: renamed from: dt */
    private void m31944dt(Canvas canvas, Matrix matrix, AbstractC10688vf<C8434h, Path> abstractC10688vf, AbstractC10688vf<Integer, Integer> abstractC10688vf2) {
        C8084fo.m36272vf(canvas, this.f31679cz, this.f31688ju);
        this.f31683g.set(abstractC10688vf.mo52449mj());
        this.f31683g.transform(matrix);
        this.f31689l.setAlpha((int) (abstractC10688vf2.mo52449mj().intValue() * 2.55f));
        canvas.drawPath(this.f31683g, this.f31689l);
        canvas.restore();
    }

    /* JADX INFO: renamed from: i */
    private void m31946i(Canvas canvas, Matrix matrix, AbstractC10688vf<C8434h, Path> abstractC10688vf, AbstractC10688vf<Integer, Integer> abstractC10688vf2) {
        C8084fo.m36272vf(canvas, this.f31679cz, this.f31688ju);
        canvas.drawRect(this.f31679cz, this.f31689l);
        this.f31685h.setAlpha((int) (abstractC10688vf2.mo52449mj().intValue() * 2.55f));
        this.f31683g.set(abstractC10688vf.mo52449mj());
        this.f31683g.transform(matrix);
        canvas.drawPath(this.f31683g, this.f31685h);
        canvas.restore();
    }

    /* JADX INFO: renamed from: g */
    public boolean m31966g() {
        C10690y c10690y = this.f31695p;
        return (c10690y == null || c10690y.m52494a().isEmpty()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m31942a(boolean z) {
        if (z != this.f31691mg) {
            this.f31691mg = z;
            m31947lg();
        }
    }

    /* JADX INFO: renamed from: fo */
    public boolean m31965fo() {
        return this.f31691mg;
    }

    /* JADX INFO: renamed from: vf */
    public void mo31895vf(float f) {
        this.f31680dt.m52471vf(f);
        if (this.f31695p != null) {
            for (int i = 0; i < this.f31695p.m52494a().size(); i++) {
                this.f31695p.m52494a().get(i).mo52450vf(f);
            }
        }
        C10677dt c10677dt = this.f31681e;
        if (c10677dt != null) {
            c10677dt.mo52450vf(f);
        }
        AbstractC7487t abstractC7487t = this.f31696pw;
        if (abstractC7487t != null) {
            abstractC7487t.mo31895vf(f);
        }
        for (int i2 = 0; i2 < this.f31707yz.size(); i2++) {
            this.f31707yz.get(i2).mo52450vf(f);
        }
    }

    /* JADX INFO: renamed from: cz */
    private void m31943cz() {
        if (this.f31701td != null) {
            return;
        }
        if (this.f31705ww == null) {
            this.f31701td = Collections.emptyList();
            return;
        }
        this.f31701td = new ArrayList();
        for (AbstractC7487t abstractC7487t = this.f31705ww; abstractC7487t != null; abstractC7487t = abstractC7487t.f31705ww) {
            this.f31701td.add(abstractC7487t);
        }
    }

    /* JADX INFO: renamed from: z */
    public String m31979z() {
        return this.f31700t.m32035w();
    }

    /* JADX INFO: renamed from: l */
    public C8444vf mo31899l() {
        return this.f31700t.m32029p();
    }

    /* JADX INFO: renamed from: a */
    public BlurMaskFilter m31961a(float f) {
        if (this.f31686i == f) {
            return this.f31704w;
        }
        BlurMaskFilter blurMaskFilter = new BlurMaskFilter(f / 2.0f, BlurMaskFilter.Blur.NORMAL);
        this.f31704w = blurMaskFilter;
        this.f31686i = f;
        return blurMaskFilter;
    }

    /* JADX INFO: renamed from: ju */
    public C8335fo mo31898ju() {
        return this.f31700t.m32018e();
    }
}
