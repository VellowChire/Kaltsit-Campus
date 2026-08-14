package com.byazt.p477kd;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import com.byazt.p459jg.C8515a;
import com.byazt.p459jg.C8520vf;
import com.byazt.p459jg.InterfaceC8521w;
import com.byazt.p471jx.InterfaceC8579a;
import com.byazt.p477kd.AbstractC8590g;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.kd.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 322, 63})
public class C8587a extends AbstractC8590g<C8520vf, C8515a> {

    /* JADX INFO: renamed from: fo */
    public final vf f38059fo;

    /* JADX INFO: renamed from: g */
    public final Paint f38060g;

    /* JADX INFO: renamed from: mj */
    public C8515a f38061mj;

    /* JADX INFO: renamed from: y */
    public int f38062y;

    /* JADX INFO: renamed from: com.byazt.kd.a$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 322, 108})
    public static class vf {

        /* JADX INFO: renamed from: a */
        public Rect f38063a;

        /* JADX INFO: renamed from: t */
        public ByteBuffer f38064t;

        /* JADX INFO: renamed from: vf */
        public byte f38065vf;

        private vf() {
            this.f38063a = new Rect();
        }
    }

    public C8587a(InterfaceC8579a interfaceC8579a, AbstractC8590g.vf vfVar) {
        super(interfaceC8579a, vfVar);
        Paint paint = new Paint();
        this.f38060g = paint;
        this.f38059fo = new vf();
        paint.setAntiAlias(true);
    }

    @Override // com.byazt.p477kd.AbstractC8590g
    /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
    public C8515a mo39741dt() {
        if (this.f38061mj == null) {
            this.f38061mj = new C8515a();
        }
        return this.f38061mj;
    }

    @Override // com.byazt.p477kd.AbstractC8590g
    /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
    public C8520vf mo39742t(InterfaceC8521w interfaceC8521w) {
        return new C8520vf(interfaceC8521w);
    }

    @Override // com.byazt.p477kd.AbstractC8590g
    /* JADX INFO: renamed from: a */
    public int mo39739a() {
        return this.f38062y;
    }

    @Override // com.byazt.p477kd.AbstractC8590g
    /* JADX INFO: renamed from: t */
    public void mo39743t() {
        this.f38059fo.f38064t = null;
        this.f38061mj = null;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.byazt.p477kd.AbstractC8590g
    /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
    public Rect mo39740a(C8520vf c8520vf) throws IOException {
        List<C8591i> listM39749vf = C8588dt.m39749vf(c8520vf);
        ArrayList arrayList = new ArrayList();
        byte[] bArr = new byte[0];
        Iterator<C8591i> it = listM39749vf.iterator();
        C8595t c8595t = null;
        boolean z = false;
        int i = 0;
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            C8591i next = it.next();
            if (next instanceof C8596vf) {
                this.f38062y = ((C8596vf) next).f38129t;
                z = true;
            } else if (next instanceof C8597w) {
                c8595t = new C8595t(c8520vf, (C8597w) next);
                c8595t.f38124i = arrayList;
                c8595t.f38125t = bArr;
                this.f38084vf.add(c8595t);
            } else if (next instanceof C8594mj) {
                if (c8595t != null) {
                    c8595t.f38123dt.add(next);
                }
            } else if (next instanceof C8589fo) {
                if (!z) {
                    C8592ju c8592ju = new C8592ju(c8520vf);
                    c8592ju.f38146y = i;
                    c8592ju.f38141g = i2;
                    this.f38084vf.add(c8592ju);
                    this.f38062y = 1;
                    break;
                }
                if (c8595t != null) {
                    c8595t.f38123dt.add(next);
                }
            } else if (next instanceof C8593l) {
                C8593l c8593l = (C8593l) next;
                i = c8593l.f38113a;
                i2 = c8593l.f38114t;
                bArr = c8593l.f38115y;
            } else if (!(next instanceof C8599z)) {
                arrayList.add(next);
            }
        }
        int i3 = i * i2;
        int i4 = this.f38082t;
        this.f38075i = ByteBuffer.allocate(((i3 / (i4 * i4)) + 1) * 4);
        vf vfVar = this.f38059fo;
        int i5 = this.f38082t;
        vfVar.f38064t = ByteBuffer.allocate(((i3 / (i5 * i5)) + 1) * 4);
        return new Rect(0, 0, i, i2);
    }

    @Override // com.byazt.p477kd.AbstractC8590g
    /* JADX INFO: renamed from: vf */
    public void mo39747vf(AbstractC8598y<C8520vf, C8515a> abstractC8598y) {
        if (abstractC8598y == null || this.f38085w == null) {
            return;
        }
        try {
            Bitmap bitmapM39779vf = m39779vf(this.f38085w.width() / this.f38082t, this.f38085w.height() / this.f38082t);
            Canvas canvas = this.f38072dt.get(bitmapM39779vf);
            if (canvas == null) {
                canvas = new Canvas(bitmapM39779vf);
                this.f38072dt.put(bitmapM39779vf, canvas);
            }
            Canvas canvas2 = canvas;
            if (abstractC8598y instanceof C8595t) {
                this.f38075i.rewind();
                bitmapM39779vf.copyPixelsFromBuffer(this.f38075i);
                if (this.f38069a == 0) {
                    canvas2.drawColor(0, PorterDuff.Mode.CLEAR);
                } else {
                    canvas2.save();
                    canvas2.clipRect(this.f38059fo.f38063a);
                    vf vfVar = this.f38059fo;
                    byte b = vfVar.f38065vf;
                    if (b == 1) {
                        canvas2.drawColor(0, PorterDuff.Mode.CLEAR);
                    } else if (b == 2) {
                        vfVar.f38064t.rewind();
                        bitmapM39779vf.copyPixelsFromBuffer(this.f38059fo.f38064t);
                    }
                    canvas2.restore();
                }
                if (((C8595t) abstractC8598y).f38122a == 2) {
                    vf vfVar2 = this.f38059fo;
                    if (vfVar2.f38065vf != 2) {
                        vfVar2.f38064t.rewind();
                        bitmapM39779vf.copyPixelsToBuffer(this.f38059fo.f38064t);
                    }
                }
                this.f38059fo.f38065vf = ((C8595t) abstractC8598y).f38122a;
                canvas2.save();
                if (((C8595t) abstractC8598y).f38126vf == 0) {
                    int i = abstractC8598y.f38140fo;
                    int i2 = this.f38082t;
                    int i3 = abstractC8598y.f38147z;
                    canvas2.clipRect(i / i2, i3 / i2, (i + abstractC8598y.f38146y) / i2, (i3 + abstractC8598y.f38141g) / i2);
                    canvas2.drawColor(0, PorterDuff.Mode.CLEAR);
                }
                Rect rect = this.f38059fo.f38063a;
                int i4 = abstractC8598y.f38140fo;
                int i5 = this.f38082t;
                int i6 = abstractC8598y.f38147z;
                rect.set(i4 / i5, i6 / i5, (i4 + abstractC8598y.f38146y) / i5, (i6 + abstractC8598y.f38141g) / i5);
                canvas2.restore();
            }
            Bitmap bitmapM39779vf2 = m39779vf(abstractC8598y.f38146y, abstractC8598y.f38141g);
            m39781vf(abstractC8598y.mo39793vf(canvas2, this.f38060g, this.f38082t, bitmapM39779vf2, mo39741dt()));
            m39781vf(bitmapM39779vf2);
            this.f38075i.rewind();
            bitmapM39779vf.copyPixelsToBuffer(this.f38075i);
            m39781vf(bitmapM39779vf);
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
    }
}
