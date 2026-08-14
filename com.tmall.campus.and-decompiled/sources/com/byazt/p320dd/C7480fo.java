package com.byazt.p320dd;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import com.byazt.p433if.C8317w;
import com.byazt.p433if.C8318y;
import com.byazt.p436ii.C8335fo;
import com.byazt.p448iu.C8441qa;
import com.byazt.p448iu.C8444vf;
import com.byazt.p527mr.C8966dt;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.Collections;

/* JADX INFO: renamed from: com.byazt.dd.fo */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 59, 88})
public class C7480fo extends AbstractC7487t {

    /* JADX INFO: renamed from: mj */
    public final C8966dt f31628mj;

    /* JADX INFO: renamed from: y */
    public final C7479dt f31629y;

    public C7480fo(C8318y c8318y, C7490y c7490y, C7479dt c7479dt, C8317w c8317w) {
        super(c8318y, c7490y);
        this.f31629y = c7479dt;
        C8966dt c8966dt = new C8966dt(c8318y, this, new C8441qa("__container", c7490y.m32021h(), false), c8317w);
        this.f31628mj = c8966dt;
        c8966dt.mo31976vf(Collections.emptyList(), Collections.emptyList());
    }

    @Override // com.byazt.p320dd.AbstractC7487t
    /* JADX INFO: renamed from: a */
    public void mo31892a(Canvas canvas, Matrix matrix, int i) {
        super.mo31892a(canvas, matrix, i);
        this.f31628mj.mo31972vf(canvas, matrix, i);
    }

    @Override // com.byazt.p320dd.AbstractC7487t, com.byazt.p527mr.InterfaceC8970i
    /* JADX INFO: renamed from: vf */
    public void mo31896vf(RectF rectF, Matrix matrix, boolean z) {
        super.mo31896vf(rectF, matrix, z);
        this.f31628mj.mo31896vf(rectF, this.f31703vf, z);
    }

    @Override // com.byazt.p320dd.AbstractC7487t
    /* JADX INFO: renamed from: l */
    public C8444vf mo31899l() {
        C8444vf c8444vfMo31899l = super.mo31899l();
        return c8444vfMo31899l != null ? c8444vfMo31899l : this.f31629y.mo31899l();
    }

    @Override // com.byazt.p320dd.AbstractC7487t
    /* JADX INFO: renamed from: ju */
    public C8335fo mo31898ju() {
        C8335fo c8335foMo31898ju = super.mo31898ju();
        return c8335foMo31898ju != null ? c8335foMo31898ju : this.f31629y.mo31898ju();
    }
}
