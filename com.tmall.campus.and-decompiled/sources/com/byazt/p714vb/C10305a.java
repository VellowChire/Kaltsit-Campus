package com.byazt.p714vb;

import android.animation.PropertyValuesHolder;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.ViewGroup;
import com.byazt.p369fl.C7796vf;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.vb.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1667, 63})
public class C10305a extends AbstractC10309vf {

    /* JADX INFO: renamed from: dt */
    public int f46841dt;

    /* JADX INFO: renamed from: i */
    public int f46842i;

    /* JADX INFO: renamed from: t */
    public int f46843t;

    /* JADX INFO: renamed from: w */
    public Paint f46844w;

    public C10305a(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, JSONObject jSONObject) {
        super(abstractViewOnTouchListenerC8137t, jSONObject);
        Paint paint = new Paint();
        this.f46844w = paint;
        paint.setAntiAlias(true);
    }

    @Override // com.byazt.p714vb.AbstractC10309vf
    /* JADX INFO: renamed from: a */
    public void mo50385a() {
        this.f46843t = C7796vf.m34331vf(this.f46883vf.optString("backgroundColor"), -1);
    }

    @Override // com.byazt.p714vb.AbstractC10309vf
    /* JADX INFO: renamed from: vf */
    public void mo50389vf(Canvas canvas) {
        m50384t(canvas);
    }

    @Override // com.byazt.p714vb.AbstractC10309vf
    /* JADX INFO: renamed from: a */
    public void mo50386a(Canvas canvas) {
        m50384t(canvas);
    }

    /* JADX INFO: renamed from: t */
    private void m50384t(Canvas canvas) {
        try {
            if (this.f46881a.m36695oi() > 0.0f) {
                this.f46844w.setColor(this.f46843t);
                this.f46844w.setAlpha((int) ((1.0f - this.f46881a.m36695oi()) * 255.0f));
                ((ViewGroup) this.f46881a.m36677g().getParent()).setClipChildren(true);
                canvas.drawCircle(this.f46841dt, this.f46842i, Math.min(r0, r2) * 2 * this.f46881a.m36695oi(), this.f46844w);
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // com.byazt.p714vb.AbstractC10309vf
    /* JADX INFO: renamed from: vf */
    public void mo50388vf(int i, int i2) {
        this.f46841dt = i / 2;
        this.f46842i = i2 / 2;
    }

    @Override // com.byazt.p714vb.AbstractC10309vf
    /* JADX INFO: renamed from: t */
    public List<PropertyValuesHolder> mo50387t() {
        PropertyValuesHolder propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat(m50393dt(), 0.0f, 1.0f);
        ArrayList arrayList = new ArrayList();
        arrayList.add(propertyValuesHolderOfFloat);
        return arrayList;
    }
}
