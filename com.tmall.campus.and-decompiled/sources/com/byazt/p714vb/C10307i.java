package com.byazt.p714vb;

import android.animation.PropertyValuesHolder;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.vb.i */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1667, 73})
public class C10307i extends AbstractC10309vf {

    /* JADX INFO: renamed from: dt */
    public float f46861dt;

    /* JADX INFO: renamed from: fo */
    public Path f46862fo;

    /* JADX INFO: renamed from: g */
    public boolean f46863g;

    /* JADX INFO: renamed from: i */
    public Paint f46864i;

    /* JADX INFO: renamed from: ju */
    public PorterDuffXfermode f46865ju;

    /* JADX INFO: renamed from: l */
    public Path f46866l;

    /* JADX INFO: renamed from: mj */
    public String f46867mj;

    /* JADX INFO: renamed from: t */
    public float f46868t;

    /* JADX INFO: renamed from: w */
    public float f46869w;

    /* JADX INFO: renamed from: y */
    public boolean f46870y;

    /* JADX INFO: renamed from: z */
    public Path f46871z;

    public C10307i(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, JSONObject jSONObject) {
        super(abstractViewOnTouchListenerC8137t, jSONObject);
        this.f46870y = true;
        this.f46863g = true;
        Paint paint = new Paint();
        this.f46864i = paint;
        paint.setAntiAlias(true);
        this.f46881a.m36677g().setLayerType(2, null);
        this.f46865ju = new PorterDuffXfermode(PorterDuff.Mode.CLEAR);
        this.f46862fo = new Path();
        this.f46871z = new Path();
        this.f46866l = new Path();
        this.f46864i.setXfermode(this.f46865ju);
    }

    @Override // com.byazt.p714vb.AbstractC10309vf
    /* JADX INFO: renamed from: a */
    public void mo50385a() {
        this.f46869w = (float) this.f46883vf.optDouble("start", 0.0d);
        this.f46867mj = this.f46883vf.optString("direction", "center");
    }

    @Override // com.byazt.p714vb.AbstractC10309vf
    /* JADX INFO: renamed from: vf */
    public void mo50389vf(Canvas canvas) {
        m50391t(canvas);
    }

    @Override // com.byazt.p714vb.AbstractC10309vf
    /* JADX INFO: renamed from: a */
    public void mo50386a(Canvas canvas) {
        m50391t(canvas);
    }

    /* JADX INFO: renamed from: t */
    private void m50391t(Canvas canvas) {
        int iM36736yq;
        int iM36736yq2;
        if (this.f46881a.m36736yq() > 0.0f) {
            iM36736yq = (int) (this.f46868t * this.f46881a.m36736yq());
            iM36736yq2 = (int) (this.f46861dt * this.f46881a.m36736yq());
            this.f46864i.setXfermode(this.f46865ju);
            String str = this.f46867mj;
            str.hashCode();
            switch (str) {
                case "bottom":
                    canvas.drawRect(0.0f, iM36736yq2, this.f46868t, this.f46861dt, this.f46864i);
                    break;
                case "center":
                    this.f46862fo.reset();
                    this.f46871z.reset();
                    this.f46866l.reset();
                    Path.Direction direction = Path.Direction.CW;
                    this.f46862fo.addCircle(this.f46868t / 2.0f, this.f46861dt / 2.0f, iM36736yq, direction);
                    Path path = this.f46871z;
                    float f = this.f46868t;
                    path.addRect(f / 2.0f, 0.0f, f, this.f46861dt, direction);
                    Path path2 = this.f46871z;
                    Path path3 = this.f46862fo;
                    Path.Op op = Path.Op.DIFFERENCE;
                    path2.op(path3, op);
                    this.f46866l.addRect(0.0f, 0.0f, this.f46868t / 2.0f, this.f46861dt, direction);
                    this.f46866l.op(this.f46862fo, op);
                    canvas.drawPath(this.f46871z, this.f46864i);
                    canvas.drawPath(this.f46866l, this.f46864i);
                    break;
                case "top":
                    canvas.drawRect(0.0f, 0.0f, this.f46868t, this.f46861dt - iM36736yq2, this.f46864i);
                    break;
                case "left":
                    canvas.drawRect(0.0f, 0.0f, this.f46868t - iM36736yq, this.f46861dt, this.f46864i);
                    break;
                case "right":
                    canvas.drawRect(iM36736yq, 0.0f, this.f46868t, this.f46861dt, this.f46864i);
                    break;
            }
            return;
        }
        this.f46864i.setXfermode(this.f46865ju);
        canvas.drawRect(0.0f, 0.0f, this.f46868t, this.f46861dt, this.f46864i);
    }

    @Override // com.byazt.p714vb.AbstractC10309vf
    /* JADX INFO: renamed from: vf */
    public void mo50388vf(int i, int i2) {
        if (i > 0 && this.f46870y) {
            this.f46868t = i;
            this.f46870y = false;
        }
        if (i2 <= 0 || !this.f46863g) {
            return;
        }
        this.f46861dt = i2;
        this.f46863g = false;
    }

    @Override // com.byazt.p714vb.AbstractC10309vf
    /* JADX INFO: renamed from: t */
    public List<PropertyValuesHolder> mo50387t() {
        PropertyValuesHolder propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat(m50393dt(), this.f46869w, 1.0f);
        ArrayList arrayList = new ArrayList();
        arrayList.add(propertyValuesHolderOfFloat);
        return arrayList;
    }
}
