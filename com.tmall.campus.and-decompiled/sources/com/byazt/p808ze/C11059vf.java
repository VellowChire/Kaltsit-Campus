package com.byazt.p808ze;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.internal.view.SupportMenu;
import com.byazt.p265ar.C7043mj;
import com.byazt.p650sf.C9914vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p758wy.DynamicImageView;
import com.byazt.p823zt.C11201y;
import com.bytedance.sdk.openadsdk.TTAdConstant;

/* JADX INFO: renamed from: com.byazt.ze.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, TTAdConstant.STYLE_SIZE_RADIO_2_3, 16})
public class C11059vf {

    /* JADX INFO: renamed from: dt */
    public int f50724dt;

    /* JADX INFO: renamed from: i */
    public int f50725i;

    /* JADX INFO: renamed from: vf */
    public Paint f50727vf;

    /* JADX INFO: renamed from: w */
    public int f50728w;

    /* JADX INFO: renamed from: a */
    public Path f50723a = new Path();

    /* JADX INFO: renamed from: t */
    public Path f50726t = new Path();

    public C11059vf() {
        Paint paint = new Paint();
        this.f50727vf = paint;
        paint.setAntiAlias(true);
    }

    /* JADX INFO: renamed from: vf */
    public void m53971vf(Canvas canvas, InterfaceC11058a interfaceC11058a, View view) {
        int iIntValue;
        String str;
        float[] fArrM27120a;
        int iIntValue2 = 0;
        if (interfaceC11058a.getRippleValue() != 0.0f) {
            if (C9914vf.m47892vf().m47896t() != null) {
                try {
                    str = (String) view.getTag(2097610712);
                    try {
                        fArrM27120a = C7043mj.m27120a(str);
                    } catch (Exception unused) {
                        fArrM27120a = null;
                    }
                } catch (Exception unused2) {
                    str = "";
                }
                if (str.startsWith("#")) {
                    this.f50727vf.setColor(Color.parseColor(str));
                    this.f50727vf.setAlpha(90);
                } else if (fArrM27120a != null) {
                    this.f50727vf.setColor(C11201y.m54957vf(fArrM27120a[3] * (1.0f - interfaceC11058a.getRippleValue()), fArrM27120a[0] / 256.0f, fArrM27120a[1] / 256.0f, fArrM27120a[2] / 256.0f));
                }
            }
            ((ViewGroup) view.getParent()).setClipChildren(true);
            canvas.drawCircle(this.f50724dt, this.f50725i, Math.min(r1, r4) * 2 * interfaceC11058a.getRippleValue(), this.f50727vf);
        }
        if (interfaceC11058a.getShineValue() != 0.0f) {
            if (view.getParent() != null) {
                ((ViewGroup) view.getParent()).setClipChildren(true);
            }
            if (view.getParent().getParent() != null) {
                ((ViewGroup) view.getParent().getParent()).setClipChildren(true);
            }
            this.f50723a.reset();
            try {
                iIntValue = ((Integer) view.getTag(2097610711)).intValue();
            } catch (Exception unused3) {
                iIntValue = 0;
            }
            if (iIntValue >= 0) {
                int shineValue = ((int) ((((this.f50724dt * 4) + (iIntValue * 2)) + (this.f50725i * 2)) * interfaceC11058a.getShineValue())) - ((this.f50725i * 2) + iIntValue);
                float f = shineValue;
                int i = this.f50725i;
                this.f50727vf.setShader(new LinearGradient(f, 0.0f, ((iIntValue + i) / 2) + shineValue, i / 2, new int[]{Color.parseColor("#20ffffff"), Color.parseColor("#60ffffff"), Color.parseColor("#65ffffff")}, (float[]) null, Shader.TileMode.MIRROR));
                this.f50727vf.setStrokeWidth(this.f50724dt * 2);
                Path path = this.f50726t;
                if (path != null) {
                    canvas.clipPath(path, Region.Op.INTERSECT);
                }
                int i2 = shineValue + iIntValue;
                canvas.drawLine(f, 0.0f, i2 + r1, this.f50725i, this.f50727vf);
            }
        }
        if (interfaceC11058a.getMarqueeValue() != 0.0f) {
            try {
                iIntValue2 = ((Integer) view.getTag(2097610709)).intValue();
            } catch (Exception unused4) {
            }
            if (iIntValue2 >= 0) {
                this.f50723a.reset();
                this.f50723a.moveTo(0.0f, 0.0f);
                this.f50723a.lineTo(this.f50724dt * 2, 0.0f);
                this.f50723a.lineTo(this.f50724dt * 2, this.f50725i * 2);
                this.f50723a.lineTo(0.0f, this.f50725i * 2);
                this.f50723a.lineTo(0.0f, 0.0f);
                this.f50727vf.setShader(new LinearGradient(0.0f, 0.0f, this.f50724dt * 2, this.f50725i * 2, new int[]{(int) (interfaceC11058a.getMarqueeValue() * (-65536.0f)), (int) ((1.0f - interfaceC11058a.getMarqueeValue()) * (-65536.0f))}, (float[]) null, Shader.TileMode.CLAMP));
                this.f50727vf.setColor(SupportMenu.CATEGORY_MASK);
                this.f50727vf.setStyle(Paint.Style.STROKE);
                this.f50727vf.setStrokeWidth(iIntValue2);
                canvas.drawPath(this.f50723a, this.f50727vf);
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m53972vf(View view, float f) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = (int) (this.f50728w * f);
        view.setTranslationX((r1 - r6) / 2);
        if (view instanceof DynamicImageView) {
            int i = 0;
            while (true) {
                ViewGroup viewGroup = (ViewGroup) view;
                if (i >= viewGroup.getChildCount()) {
                    break;
                }
                viewGroup.getChildAt(i).setTranslationX((-(this.f50728w - layoutParams.width)) / 2);
                i++;
            }
        }
        view.setLayoutParams(layoutParams);
    }

    /* JADX INFO: renamed from: vf */
    public void m53973vf(View view, int i, int i2) {
        String str;
        this.f50724dt = i / 2;
        this.f50725i = i2 / 2;
        if (this.f50728w == 0 && view.getLayoutParams().width > 0) {
            this.f50728w = view.getLayoutParams().width;
        }
        try {
            str = (String) view.getTag(2097610710);
            try {
                this.f50726t.addRoundRect(new RectF(0.0f, 0.0f, i, i2), i2 / 2, i2 / 2, Path.Direction.CW);
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
            str = "";
        }
        if ("right".equals(str)) {
            view.setPivotX(this.f50724dt * 2);
            view.setPivotY(this.f50725i);
        } else if ("left".equals(str)) {
            view.setPivotX(0.0f);
            view.setPivotY(this.f50725i);
        } else {
            view.setPivotX(this.f50724dt);
            view.setPivotY(this.f50725i);
        }
    }
}
