package com.byazt.p714vb;

import android.animation.PropertyValuesHolder;
import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import android.text.TextUtils;
import com.byazt.p369fl.C7796vf;
import com.byazt.p369fl.C7798y;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.taobao.android.weex_framework.common.MUSConstants;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.vb.dt */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1667, 71})
public class C10306dt extends AbstractC10309vf {

    /* JADX INFO: renamed from: cz */
    public static final float f46845cz;

    /* JADX INFO: renamed from: h */
    public static final float f46846h;

    /* JADX INFO: renamed from: lg */
    public static final float f46847lg;

    /* JADX INFO: renamed from: qa */
    public static final float f46848qa;

    /* JADX INFO: renamed from: dt */
    public Paint f46849dt;

    /* JADX INFO: renamed from: fo */
    public int f46850fo;

    /* JADX INFO: renamed from: g */
    public float f46851g;

    /* JADX INFO: renamed from: i */
    public Path f46852i;

    /* JADX INFO: renamed from: jq */
    public float f46853jq;

    /* JADX INFO: renamed from: ju */
    public Path f46854ju;

    /* JADX INFO: renamed from: l */
    public boolean f46855l;

    /* JADX INFO: renamed from: mj */
    public int f46856mj;

    /* JADX INFO: renamed from: t */
    public int f46857t;

    /* JADX INFO: renamed from: w */
    public C7796vf.vf f46858w;

    /* JADX INFO: renamed from: y */
    public int f46859y;

    /* JADX INFO: renamed from: z */
    public int f46860z;

    static {
        float radians = (float) Math.toRadians(30.0d);
        f46846h = radians;
        f46847lg = (float) Math.tan(radians);
        f46848qa = (float) Math.cos(radians);
        f46845cz = (float) Math.sin(radians);
    }

    public C10306dt(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, JSONObject jSONObject) {
        super(abstractViewOnTouchListenerC8137t, jSONObject);
        this.f46855l = true;
        Paint paint = new Paint();
        this.f46849dt = paint;
        paint.setAntiAlias(true);
        this.f46852i = new Path();
        this.f46851g = this.f46881a.m36696ot();
        this.f46854ju = new Path();
    }

    @Override // com.byazt.p714vb.AbstractC10309vf
    /* JADX INFO: renamed from: a */
    public void mo50385a() {
        this.f46857t = (int) C7798y.m34335vf(this.f46881a.m36677g().getContext(), this.f46883vf.optInt("shineWidth", 30));
        String strOptString = this.f46883vf.optString("backgroundColor", "linear-gradient(90deg, rgba(255, 255, 255, 0), rgba(255, 255, 255, 0.25) 30%, rgba(255, 255, 255, 0.3) 50%, rgba(255, 255, 255, 0.25) 70%, rgba(255, 255, 255, 0))");
        String str = TextUtils.isEmpty(strOptString) ? "linear-gradient(90deg, rgba(255, 255, 255, 0), rgba(255, 255, 255, 0.25) 30%, rgba(255, 255, 255, 0.3) 50%, rgba(255, 255, 255, 0.25) 70%, rgba(255, 255, 255, 0))" : strOptString;
        if (str.startsWith(MUSConstants.LINEAR)) {
            this.f46858w = C7796vf.m34325a(str);
        } else {
            int iM34329vf = C7796vf.m34329vf(str);
            this.f46856mj = iM34329vf;
            this.f46859y = C7796vf.m34328vf(iM34329vf, 32);
            this.f46855l = false;
        }
        this.f46853jq = f46848qa * this.f46857t;
    }

    @Override // com.byazt.p714vb.AbstractC10309vf
    @SuppressLint({"DrawAllocation"})
    /* JADX INFO: renamed from: vf */
    public void mo50389vf(Canvas canvas) {
        m50390t(canvas);
    }

    @Override // com.byazt.p714vb.AbstractC10309vf
    /* JADX INFO: renamed from: a */
    public void mo50386a(Canvas canvas) {
        m50390t(canvas);
    }

    /* JADX INFO: renamed from: t */
    private void m50390t(Canvas canvas) {
        LinearGradient linearGradient;
        try {
            if (this.f46881a.m36703sh() > 0.0f) {
                int i = this.f46850fo;
                float f = f46847lg;
                float fM36703sh = (i + (i * f)) * this.f46881a.m36703sh();
                this.f46854ju.reset();
                this.f46854ju.moveTo(fM36703sh, 0.0f);
                int i2 = this.f46860z;
                float f2 = fM36703sh - (i2 * f);
                this.f46854ju.lineTo(f2, i2);
                this.f46854ju.lineTo(f2 + this.f46857t, this.f46860z);
                this.f46854ju.lineTo(this.f46857t + fM36703sh, 0.0f);
                this.f46854ju.close();
                float f3 = this.f46853jq;
                float f4 = f46848qa * f3;
                float f5 = f3 * f46845cz;
                if (this.f46855l && this.f46858w != null) {
                    linearGradient = new LinearGradient(fM36703sh, 0.0f, fM36703sh + f4, f5, this.f46858w.f33276a, (float[]) null, Shader.TileMode.CLAMP);
                } else {
                    float f6 = fM36703sh + f4;
                    int i3 = this.f46859y;
                    linearGradient = new LinearGradient(fM36703sh, 0.0f, f6, f5, new int[]{i3, this.f46856mj, i3}, (float[]) null, Shader.TileMode.CLAMP);
                }
                this.f46849dt.setShader(linearGradient);
                Path path = this.f46852i;
                if (path != null) {
                    canvas.clipPath(path, Region.Op.INTERSECT);
                }
                canvas.drawPath(this.f46854ju, this.f46849dt);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.byazt.p714vb.AbstractC10309vf
    /* JADX INFO: renamed from: vf */
    public void mo50388vf(int i, int i2) {
        this.f46850fo = i;
        this.f46860z = i2;
        try {
            RectF rectF = new RectF(0.0f, 0.0f, i, i2);
            Path path = this.f46852i;
            float f = this.f46851g;
            path.addRoundRect(rectF, f, f, Path.Direction.CW);
        } catch (Throwable unused) {
        }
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
