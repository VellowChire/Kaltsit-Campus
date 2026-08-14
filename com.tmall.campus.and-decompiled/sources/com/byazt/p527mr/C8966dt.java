package com.byazt.p527mr;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import com.byazt.p266as.C7048vf;
import com.byazt.p302ci.C7355l;
import com.byazt.p320dd.AbstractC7487t;
import com.byazt.p401gx.C8084fo;
import com.byazt.p433if.C8317w;
import com.byazt.p433if.C8318y;
import com.byazt.p448iu.C8441qa;
import com.byazt.p448iu.InterfaceC8442t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p764xe.AbstractC10688vf;
import com.byazt.p764xe.C10686qa;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.mr.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AVPTS_DIFF_LIST, 71})
public class C8966dt implements AbstractC10688vf.vf, InterfaceC8970i, InterfaceC8972ju {

    /* JADX INFO: renamed from: a */
    public final RectF f39814a;

    /* JADX INFO: renamed from: dt */
    public final Path f39815dt;

    /* JADX INFO: renamed from: fo */
    public List<InterfaceC8972ju> f39816fo;

    /* JADX INFO: renamed from: g */
    public final C8318y f39817g;

    /* JADX INFO: renamed from: i */
    public final RectF f39818i;

    /* JADX INFO: renamed from: mj */
    public final boolean f39819mj;

    /* JADX INFO: renamed from: t */
    public final Matrix f39820t;

    /* JADX INFO: renamed from: vf */
    public final Paint f39821vf;

    /* JADX INFO: renamed from: w */
    public final String f39822w;

    /* JADX INFO: renamed from: y */
    public final List<InterfaceC8978t> f39823y;

    /* JADX INFO: renamed from: z */
    public C10686qa f39824z;

    /* JADX INFO: renamed from: vf */
    private static List<InterfaceC8978t> m41995vf(C8318y c8318y, C8317w c8317w, AbstractC7487t abstractC7487t, List<InterfaceC8442t> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            InterfaceC8978t interfaceC8978tMo31034vf = list.get(i).mo31034vf(c8318y, c8317w, abstractC7487t);
            if (interfaceC8978tMo31034vf != null) {
                arrayList.add(interfaceC8978tMo31034vf);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: vf */
    public static C7355l m41994vf(List<InterfaceC8442t> list) {
        for (int i = 0; i < list.size(); i++) {
            InterfaceC8442t interfaceC8442t = list.get(i);
            if (interfaceC8442t instanceof C7355l) {
                return (C7355l) interfaceC8442t;
            }
        }
        return null;
    }

    public C8966dt(C8318y c8318y, AbstractC7487t abstractC7487t, C8441qa c8441qa, C8317w c8317w) {
        this(c8318y, abstractC7487t, c8441qa.m38585vf(), c8441qa.m38584t(), m41995vf(c8318y, c8317w, abstractC7487t, c8441qa.m38583a()), m41994vf(c8441qa.m38583a()));
    }

    public C8966dt(C8318y c8318y, AbstractC7487t abstractC7487t, String str, boolean z, List<InterfaceC8978t> list, C7355l c7355l) {
        this.f39821vf = new C7048vf();
        this.f39814a = new RectF();
        this.f39820t = new Matrix();
        this.f39815dt = new Path();
        this.f39818i = new RectF();
        this.f39822w = str;
        this.f39817g = c8318y;
        this.f39819mj = z;
        this.f39823y = list;
        if (c7355l != null) {
            C10686qa c10686qaM31028fo = c7355l.m31028fo();
            this.f39824z = c10686qaM31028fo;
            c10686qaM31028fo.m52472vf(abstractC7487t);
            this.f39824z.m52473vf(this);
        }
        ArrayList arrayList = new ArrayList();
        for (int size = list.size() - 1; size >= 0; size--) {
            InterfaceC8978t interfaceC8978t = list.get(size);
            if (interfaceC8978t instanceof InterfaceC8967fo) {
                arrayList.add((InterfaceC8967fo) interfaceC8978t);
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            ((InterfaceC8967fo) arrayList.get(size2)).mo41999vf(list.listIterator(list.size()));
        }
    }

    @Override // com.byazt.p764xe.AbstractC10688vf.vf
    /* JADX INFO: renamed from: vf */
    public void mo31970vf() {
        this.f39817g.invalidateSelf();
    }

    @Override // com.byazt.p527mr.InterfaceC8978t
    /* JADX INFO: renamed from: vf */
    public void mo31976vf(List<InterfaceC8978t> list, List<InterfaceC8978t> list2) {
        ArrayList arrayList = new ArrayList(list.size() + this.f39823y.size());
        arrayList.addAll(list);
        for (int size = this.f39823y.size() - 1; size >= 0; size--) {
            InterfaceC8978t interfaceC8978t = this.f39823y.get(size);
            interfaceC8978t.mo31976vf(arrayList, this.f39823y.subList(0, size));
            arrayList.add(interfaceC8978t);
        }
    }

    /* JADX INFO: renamed from: a */
    public List<InterfaceC8972ju> m41996a() {
        if (this.f39816fo == null) {
            this.f39816fo = new ArrayList();
            for (int i = 0; i < this.f39823y.size(); i++) {
                InterfaceC8978t interfaceC8978t = this.f39823y.get(i);
                if (interfaceC8978t instanceof InterfaceC8972ju) {
                    this.f39816fo.add((InterfaceC8972ju) interfaceC8978t);
                }
            }
        }
        return this.f39816fo;
    }

    /* JADX INFO: renamed from: t */
    public Matrix m41998t() {
        C10686qa c10686qa = this.f39824z;
        if (c10686qa != null) {
            return c10686qa.m52468dt();
        }
        this.f39820t.reset();
        return this.f39820t;
    }

    @Override // com.byazt.p527mr.InterfaceC8972ju
    /* JADX INFO: renamed from: dt */
    public Path mo41997dt() {
        this.f39820t.reset();
        C10686qa c10686qa = this.f39824z;
        if (c10686qa != null) {
            this.f39820t.set(c10686qa.m52468dt());
        }
        this.f39815dt.reset();
        if (this.f39819mj) {
            return this.f39815dt;
        }
        for (int size = this.f39823y.size() - 1; size >= 0; size--) {
            InterfaceC8978t interfaceC8978t = this.f39823y.get(size);
            if (interfaceC8978t instanceof InterfaceC8972ju) {
                this.f39815dt.addPath(((InterfaceC8972ju) interfaceC8978t).mo41997dt(), this.f39820t);
            }
        }
        return this.f39815dt;
    }

    @Override // com.byazt.p527mr.InterfaceC8970i
    /* JADX INFO: renamed from: vf */
    public void mo31972vf(Canvas canvas, Matrix matrix, int i) {
        if (this.f39819mj) {
            return;
        }
        this.f39820t.set(matrix);
        C10686qa c10686qa = this.f39824z;
        if (c10686qa != null) {
            this.f39820t.preConcat(c10686qa.m52468dt());
            i = (int) (((((this.f39824z.m52470vf() == null ? 100 : this.f39824z.m52470vf().mo52449mj().intValue()) / 100.0f) * i) / 255.0f) * 255.0f);
        }
        boolean z = this.f39817g.m38109fo() && m41993i() && i != 255;
        if (z) {
            this.f39814a.set(0.0f, 0.0f, 0.0f, 0.0f);
            mo31896vf(this.f39814a, this.f39820t, true);
            this.f39821vf.setAlpha(i);
            C8084fo.m36272vf(canvas, this.f39814a, this.f39821vf);
        }
        if (z) {
            i = 255;
        }
        for (int size = this.f39823y.size() - 1; size >= 0; size--) {
            InterfaceC8978t interfaceC8978t = this.f39823y.get(size);
            if (interfaceC8978t instanceof InterfaceC8970i) {
                ((InterfaceC8970i) interfaceC8978t).mo31972vf(canvas, this.f39820t, i);
            }
        }
        if (z) {
            canvas.restore();
        }
    }

    /* JADX INFO: renamed from: i */
    private boolean m41993i() {
        int i = 0;
        for (int i2 = 0; i2 < this.f39823y.size(); i2++) {
            if ((this.f39823y.get(i2) instanceof InterfaceC8970i) && (i = i + 1) >= 2) {
                return true;
            }
        }
        return false;
    }

    @Override // com.byazt.p527mr.InterfaceC8970i
    /* JADX INFO: renamed from: vf */
    public void mo31896vf(RectF rectF, Matrix matrix, boolean z) {
        this.f39820t.set(matrix);
        C10686qa c10686qa = this.f39824z;
        if (c10686qa != null) {
            this.f39820t.preConcat(c10686qa.m52468dt());
        }
        this.f39818i.set(0.0f, 0.0f, 0.0f, 0.0f);
        for (int size = this.f39823y.size() - 1; size >= 0; size--) {
            InterfaceC8978t interfaceC8978t = this.f39823y.get(size);
            if (interfaceC8978t instanceof InterfaceC8970i) {
                ((InterfaceC8970i) interfaceC8978t).mo31896vf(this.f39818i, this.f39820t, z);
                rectF.union(this.f39818i);
            }
        }
    }
}
