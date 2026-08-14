package com.byazt.p714vb;

import android.animation.PropertyValuesHolder;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.view.View;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p505ln.C8826qa;
import com.byazt.p654sj.EnumC9936i;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.vb.t */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1667, 15})
public class C10308t extends AbstractC10309vf {

    /* JADX INFO: renamed from: dt */
    public float f46872dt;

    /* JADX INFO: renamed from: fo */
    public LinearGradient f46873fo;

    /* JADX INFO: renamed from: g */
    public PorterDuffXfermode f46874g;

    /* JADX INFO: renamed from: i */
    public float f46875i;

    /* JADX INFO: renamed from: mj */
    public Paint f46876mj;

    /* JADX INFO: renamed from: t */
    public String f46877t;

    /* JADX INFO: renamed from: w */
    public View f46878w;

    /* JADX INFO: renamed from: y */
    public Paint f46879y;

    /* JADX INFO: renamed from: z */
    public Matrix f46880z;

    public C10308t(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, JSONObject jSONObject) {
        super(abstractViewOnTouchListenerC8137t, jSONObject);
        this.f46878w = this.f46881a.m36677g();
        Paint paint = new Paint();
        this.f46876mj = paint;
        paint.setAntiAlias(true);
        this.f46878w.setLayerType(2, null);
        this.f46874g = new PorterDuffXfermode(PorterDuff.Mode.CLEAR);
        this.f46879y = new Paint();
        this.f46880z = new Matrix();
    }

    @Override // com.byazt.p714vb.AbstractC10309vf
    /* JADX INFO: renamed from: a */
    public void mo50385a() {
        this.f46877t = this.f46883vf.optString("direction", "left");
    }

    @Override // com.byazt.p714vb.AbstractC10309vf
    /* JADX INFO: renamed from: vf */
    public void mo50389vf(Canvas canvas) {
        m50392t(canvas);
    }

    @Override // com.byazt.p714vb.AbstractC10309vf
    /* JADX INFO: renamed from: a */
    public void mo50386a(Canvas canvas) {
        m50392t(canvas);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0060  */
    /* JADX INFO: renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m50392t(Canvas canvas) {
        byte b;
        try {
            if (this.f46881a.m36673em() > 0.0f) {
                int iM36673em = (int) (this.f46872dt * this.f46881a.m36673em());
                int iM36673em2 = (int) (this.f46875i * this.f46881a.m36673em());
                this.f46876mj.setXfermode(this.f46874g);
                String str = this.f46877t;
                switch (str.hashCode()) {
                    case -1383228885:
                        b = !str.equals("bottom") ? (byte) -1 : (byte) 2;
                        break;
                    case 115029:
                        if (str.equals("top")) {
                            b = 3;
                            break;
                        }
                        break;
                    case 3317767:
                        if (str.equals("left")) {
                            b = 1;
                            break;
                        }
                        break;
                    case 108511772:
                        if (str.equals("right")) {
                            b = 0;
                            break;
                        }
                        break;
                    default:
                        break;
                }
                if (b == 0) {
                    float f = iM36673em;
                    canvas.drawRect(f, 0.0f, this.f46872dt, this.f46875i, this.f46876mj);
                    this.f46880z.setTranslate(f, this.f46875i);
                    this.f46873fo.setLocalMatrix(this.f46880z);
                    this.f46879y.setShader(this.f46873fo);
                    if (this.f46881a.m36673em() <= 1.0f && this.f46881a.m36673em() > 0.9f) {
                        this.f46879y.setAlpha((int) (255.0f - (this.f46881a.m36673em() * 255.0f)));
                    }
                    canvas.drawRect(0.0f, 0.0f, f, this.f46875i, this.f46879y);
                    return;
                }
                if (b == 1) {
                    float f2 = iM36673em;
                    canvas.drawRect(0.0f, 0.0f, this.f46872dt - f2, this.f46875i, this.f46876mj);
                    this.f46880z.setTranslate(this.f46872dt - f2, 0.0f);
                    this.f46873fo.setLocalMatrix(this.f46880z);
                    this.f46879y.setShader(this.f46873fo);
                    if (this.f46881a.m36673em() <= 1.0f && this.f46881a.m36673em() > 0.9f) {
                        this.f46879y.setAlpha((int) (255.0f - (this.f46881a.m36673em() * 255.0f)));
                    }
                    float f3 = this.f46872dt;
                    canvas.drawRect(f3, this.f46875i, f3 - f2, 0.0f, this.f46879y);
                    return;
                }
                if (b == 2) {
                    float f4 = iM36673em2;
                    canvas.drawRect(0.0f, f4, this.f46872dt, this.f46875i, this.f46876mj);
                    this.f46880z.setTranslate(0.0f, f4);
                    this.f46873fo.setLocalMatrix(this.f46880z);
                    this.f46879y.setShader(this.f46873fo);
                    if (this.f46881a.m36673em() <= 1.0f && this.f46881a.m36673em() > 0.9f) {
                        this.f46879y.setAlpha((int) (255.0f - (this.f46881a.m36673em() * 255.0f)));
                    }
                    canvas.drawRect(0.0f, 0.0f, this.f46872dt, f4, this.f46879y);
                    return;
                }
                if (b != 3) {
                    return;
                }
                float f5 = iM36673em2;
                canvas.drawRect(0.0f, 0.0f, this.f46872dt, this.f46875i - f5, this.f46876mj);
                this.f46880z.setTranslate(0.0f, this.f46875i - f5);
                this.f46873fo.setLocalMatrix(this.f46880z);
                this.f46879y.setShader(this.f46873fo);
                if (this.f46881a.m36673em() <= 1.0f && this.f46881a.m36673em() > 0.9f) {
                    this.f46879y.setAlpha((int) (255.0f - (this.f46881a.m36673em() * 255.0f)));
                }
                float f6 = this.f46872dt;
                float f7 = this.f46875i;
                canvas.drawRect(f6, f7, 0.0f, f7 - f5, this.f46879y);
                return;
            }
            this.f46876mj.setXfermode(this.f46874g);
            canvas.drawRect(0.0f, 0.0f, this.f46872dt, this.f46875i, this.f46876mj);
        } catch (Throwable th) {
            C8826qa.m41125dt("BaseEffectWrapper", th.getMessage());
        }
    }

    @Override // com.byazt.p714vb.AbstractC10309vf
    /* JADX INFO: renamed from: vf */
    public void mo50388vf(int i, int i2) {
        this.f46872dt = i;
        this.f46875i = i2;
        String str = this.f46877t;
        str.hashCode();
        switch (str) {
            case "bottom":
                this.f46873fo = new LinearGradient(0.0f, -this.f46875i, 0.0f, 0.0f, 0, -1, Shader.TileMode.CLAMP);
                break;
            case "top":
                this.f46873fo = new LinearGradient(0.0f, this.f46875i, 0.0f, 0.0f, 0, -1, Shader.TileMode.CLAMP);
                break;
            case "left":
                this.f46873fo = new LinearGradient(this.f46872dt, 0.0f, 0.0f, 0.0f, 0, -1, Shader.TileMode.CLAMP);
                break;
            case "right":
                this.f46873fo = new LinearGradient(-this.f46872dt, 0.0f, 0.0f, this.f46875i, 0, -1, Shader.TileMode.CLAMP);
                break;
        }
    }

    @Override // com.byazt.p714vb.AbstractC10309vf
    /* JADX INFO: renamed from: t */
    public List<PropertyValuesHolder> mo50387t() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(PropertyValuesHolder.ofFloat("rubIn", 0.0f, 1.0f));
        arrayList.add(PropertyValuesHolder.ofFloat(EnumC9936i.ALPHA.m47936a(), 0.0f, 1.0f));
        return arrayList;
    }
}
