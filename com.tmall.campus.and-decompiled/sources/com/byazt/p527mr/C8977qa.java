package com.byazt.p527mr;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import com.byazt.p320dd.AbstractC7487t;
import com.byazt.p401gx.C8085g;
import com.byazt.p433if.C8318y;
import com.byazt.p448iu.C8438l;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p764xe.AbstractC10688vf;
import com.byazt.p764xe.C10686qa;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: renamed from: com.byazt.mr.qa */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AVPTS_DIFF_LIST, 50})
public class C8977qa implements AbstractC10688vf.vf, InterfaceC8967fo, InterfaceC8970i, InterfaceC8972ju, InterfaceC8983z {

    /* JADX INFO: renamed from: dt */
    public final AbstractC7487t f39898dt;

    /* JADX INFO: renamed from: fo */
    public C8966dt f39899fo;

    /* JADX INFO: renamed from: g */
    public final C10686qa f39900g;

    /* JADX INFO: renamed from: i */
    public final String f39901i;

    /* JADX INFO: renamed from: mj */
    public final AbstractC10688vf<Float, Float> f39902mj;

    /* JADX INFO: renamed from: t */
    public final C8318y f39903t;

    /* JADX INFO: renamed from: w */
    public final boolean f39905w;

    /* JADX INFO: renamed from: y */
    public final AbstractC10688vf<Float, Float> f39906y;

    /* JADX INFO: renamed from: vf */
    public final Matrix f39904vf = new Matrix();

    /* JADX INFO: renamed from: a */
    public final Path f39897a = new Path();

    public C8977qa(C8318y c8318y, AbstractC7487t abstractC7487t, C8438l c8438l) {
        this.f39903t = c8318y;
        this.f39898dt = abstractC7487t;
        this.f39901i = c8438l.m38577vf();
        this.f39905w = c8438l.m38575i();
        AbstractC10688vf<Float, Float> abstractC10688vfMo31024vf = c8438l.m38573a().mo31024vf();
        this.f39902mj = abstractC10688vfMo31024vf;
        abstractC7487t.m31974vf(abstractC10688vfMo31024vf);
        abstractC10688vfMo31024vf.m52482vf(this);
        AbstractC10688vf<Float, Float> abstractC10688vfMo31024vf2 = c8438l.m38576t().mo31024vf();
        this.f39906y = abstractC10688vfMo31024vf2;
        abstractC7487t.m31974vf(abstractC10688vfMo31024vf2);
        abstractC10688vfMo31024vf2.m52482vf(this);
        C10686qa c10686qaM31028fo = c8438l.m38574dt().m31028fo();
        this.f39900g = c10686qaM31028fo;
        c10686qaM31028fo.m52472vf(abstractC7487t);
        c10686qaM31028fo.m52473vf(this);
    }

    @Override // com.byazt.p527mr.InterfaceC8967fo
    /* JADX INFO: renamed from: vf */
    public void mo41999vf(ListIterator<InterfaceC8978t> listIterator) {
        if (this.f39899fo != null) {
            return;
        }
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        ArrayList arrayList = new ArrayList();
        while (listIterator.hasPrevious()) {
            arrayList.add(listIterator.previous());
            listIterator.remove();
        }
        Collections.reverse(arrayList);
        this.f39899fo = new C8966dt(this.f39903t, this.f39898dt, "Repeater", this.f39905w, arrayList, null);
    }

    @Override // com.byazt.p527mr.InterfaceC8978t
    /* JADX INFO: renamed from: vf */
    public void mo31976vf(List<InterfaceC8978t> list, List<InterfaceC8978t> list2) {
        this.f39899fo.mo31976vf(list, list2);
    }

    @Override // com.byazt.p527mr.InterfaceC8972ju
    /* JADX INFO: renamed from: dt */
    public Path mo41997dt() {
        Path pathMo41997dt = this.f39899fo.mo41997dt();
        this.f39897a.reset();
        float fFloatValue = this.f39902mj.mo52449mj().floatValue();
        float fFloatValue2 = this.f39906y.mo52449mj().floatValue();
        for (int i = ((int) fFloatValue) - 1; i >= 0; i--) {
            this.f39904vf.set(this.f39900g.m52466a(i + fFloatValue2));
            this.f39897a.addPath(pathMo41997dt, this.f39904vf);
        }
        return this.f39897a;
    }

    @Override // com.byazt.p527mr.InterfaceC8970i
    /* JADX INFO: renamed from: vf */
    public void mo31972vf(Canvas canvas, Matrix matrix, int i) {
        float fFloatValue = this.f39902mj.mo52449mj().floatValue();
        float fFloatValue2 = this.f39906y.mo52449mj().floatValue();
        float fFloatValue3 = this.f39900g.m52467a().mo52449mj().floatValue() / 100.0f;
        float fFloatValue4 = this.f39900g.m52469t().mo52449mj().floatValue() / 100.0f;
        for (int i2 = ((int) fFloatValue) - 1; i2 >= 0; i2--) {
            this.f39904vf.set(matrix);
            float f = i2;
            this.f39904vf.preConcat(this.f39900g.m52466a(f + fFloatValue2));
            this.f39899fo.mo31972vf(canvas, this.f39904vf, (int) (i * C8085g.m36286vf(fFloatValue3, fFloatValue4, f / fFloatValue)));
        }
    }

    @Override // com.byazt.p527mr.InterfaceC8970i
    /* JADX INFO: renamed from: vf */
    public void mo31896vf(RectF rectF, Matrix matrix, boolean z) {
        this.f39899fo.mo31896vf(rectF, matrix, z);
    }

    @Override // com.byazt.p764xe.AbstractC10688vf.vf
    /* JADX INFO: renamed from: vf */
    public void mo31970vf() {
        this.f39903t.invalidateSelf();
    }
}
