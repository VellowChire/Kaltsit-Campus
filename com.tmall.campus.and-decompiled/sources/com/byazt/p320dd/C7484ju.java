package com.byazt.p320dd;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.view.View;
import com.byazt.p401gx.C8084fo;
import com.byazt.p433if.C8312ot;
import com.byazt.p433if.C8318y;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.dd.ju */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 59, 3})
public class C7484ju extends C7486mj {

    /* JADX INFO: renamed from: fo */
    public final Map<String, Object> f31639fo;

    /* JADX INFO: renamed from: g */
    public int f31640g;

    /* JADX INFO: renamed from: y */
    public int f31641y;

    public C7484ju(C8318y c8318y, C7490y c7490y, Context context) {
        super(c8318y, c7490y);
        this.f31641y = -1;
        this.f31640g = -1;
        HashMap map = new HashMap();
        this.f31639fo = map;
        if (((C7486mj) this).f31673mj != null) {
            float fM36265vf = C8084fo.m36265vf();
            this.f31641y = (int) (((C7486mj) this).f31673mj.m37962vf() * fM36265vf);
            this.f31640g = (int) (((C7486mj) this).f31673mj.m37950a() * fM36265vf);
            map.put("ugen_url", ((C7486mj) this).f31673mj.m37951dt());
            map.put("ugen_md5", ((C7486mj) this).f31673mj.m37955i());
            map.put("ugen_v", ((C7486mj) this).f31673mj.m37964w());
            map.put("ugen_w", Integer.valueOf(this.f31641y));
            map.put("ugen_h", Integer.valueOf(this.f31640g));
        }
    }

    @Override // com.byazt.p320dd.C7486mj, com.byazt.p320dd.AbstractC7487t
    /* JADX INFO: renamed from: a */
    public void mo31892a(Canvas canvas, Matrix matrix, int i) {
        C8312ot c8312otM38139vf = this.f31676a.m38139vf();
        View viewMo30648vf = c8312otM38139vf != null ? c8312otM38139vf.mo30648vf("view:", this.f31639fo) : null;
        if (this.f31641y <= 0 || viewMo30648vf == null) {
            return;
        }
        canvas.save();
        canvas.concat(matrix);
        m31971vf(i);
        float fM31978y = m31978y();
        m31905vf(viewMo30648vf, this.f31641y, this.f31640g);
        viewMo30648vf.setAlpha(fM31978y);
        viewMo30648vf.draw(canvas);
        canvas.restore();
    }

    /* JADX INFO: renamed from: vf */
    private static void m31905vf(View view, int i, int i2) {
        view.layout(0, 0, i, i2);
        view.measure(View.MeasureSpec.makeMeasureSpec(i, 1073741824), View.MeasureSpec.makeMeasureSpec(i2, 1073741824));
        view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
    }
}
