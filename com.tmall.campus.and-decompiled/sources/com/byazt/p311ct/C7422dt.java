package com.byazt.p311ct;

import com.byazt.p311ct.C7421a;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.ct.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 447, 71})
public final class C7422dt {

    /* JADX INFO: renamed from: a */
    public final C7421a.t f31234a;

    /* JADX INFO: renamed from: cz */
    public int f31235cz;

    /* JADX INFO: renamed from: dt */
    public final float[] f31236dt;

    /* JADX INFO: renamed from: fo */
    public final float[] f31237fo;

    /* JADX INFO: renamed from: g */
    public final float[] f31238g;

    /* JADX INFO: renamed from: h */
    public int f31239h;

    /* JADX INFO: renamed from: i */
    public final float[] f31240i;

    /* JADX INFO: renamed from: jq */
    public int f31241jq;

    /* JADX INFO: renamed from: ju */
    public final int[] f31242ju;

    /* JADX INFO: renamed from: l */
    public final float[] f31243l;

    /* JADX INFO: renamed from: lg */
    public final float[] f31244lg;

    /* JADX INFO: renamed from: mj */
    public final float[] f31245mj;

    /* JADX INFO: renamed from: qa */
    public int f31246qa;

    /* JADX INFO: renamed from: t */
    public final C7421a.dt[] f31247t;

    /* JADX INFO: renamed from: vf */
    public final C7421a f31248vf;

    /* JADX INFO: renamed from: w */
    public final float[] f31249w;

    /* JADX INFO: renamed from: y */
    public final float[] f31250y;

    /* JADX INFO: renamed from: z */
    public final float[] f31251z;

    public C7422dt(C7421a c7421a) {
        this.f31248vf = c7421a;
        this.f31234a = c7421a.m31248vf();
        C7421a.dt[] dtVarArr = (C7421a.dt[]) c7421a.m31246a().toArray(new C7421a.dt[0]);
        this.f31247t = dtVarArr;
        this.f31236dt = new float[600];
        this.f31240i = new float[600];
        this.f31249w = new float[600];
        this.f31245mj = new float[600];
        this.f31250y = new float[600];
        this.f31238g = new float[600];
        this.f31237fo = new float[600];
        this.f31251z = new float[600];
        this.f31243l = new float[600];
        this.f31242ju = new int[600];
        this.f31244lg = new float[dtVarArr.length];
        int iNanoTime = (int) (System.nanoTime() ^ ((long) System.identityHashCode(this)));
        this.f31246qa = iNanoTime == 0 ? 305441741 : iNanoTime;
    }

    /* JADX INFO: renamed from: vf */
    public void m31264vf(int i, int i2) {
        this.f31235cz = i;
        this.f31241jq = i2;
    }

    /* JADX INFO: renamed from: vf */
    public C7421a.dt[] m31266vf() {
        return this.f31247t;
    }

    /* JADX INFO: renamed from: a */
    public C7421a m31263a() {
        return this.f31248vf;
    }

    public void update(float f) {
        if (this.f31235cz <= 0 || this.f31241jq <= 0 || this.f31247t.length == 0) {
            return;
        }
        m31259vf(f);
        m31255a(f);
    }

    /* JADX INFO: renamed from: vf */
    private void m31259vf(float f) {
        float[] fArr = this.f31236dt;
        float[] fArr2 = this.f31240i;
        float[] fArr3 = this.f31249w;
        float[] fArr4 = this.f31245mj;
        float[] fArr5 = this.f31250y;
        float[] fArr6 = this.f31238g;
        float[] fArr7 = this.f31251z;
        float[] fArr8 = this.f31243l;
        int i = 0;
        while (i < this.f31239h) {
            float f2 = fArr5[i] + f;
            if (f2 >= fArr6[i]) {
                m31260vf(i);
            } else {
                float f3 = fArr7[i] + (fArr8[i] * f);
                if (f3 <= 0.0f) {
                    m31260vf(i);
                } else {
                    if (f3 > 1.0f) {
                        f3 = 1.0f;
                    }
                    fArr5[i] = f2;
                    fArr7[i] = f3;
                    fArr[i] = fArr[i] + (fArr3[i] * f);
                    fArr2[i] = fArr2[i] + (fArr4[i] * f);
                    i++;
                }
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m31260vf(int i) {
        int i2 = this.f31239h - 1;
        this.f31239h = i2;
        if (i != i2) {
            float[] fArr = this.f31236dt;
            fArr[i] = fArr[i2];
            float[] fArr2 = this.f31240i;
            fArr2[i] = fArr2[i2];
            float[] fArr3 = this.f31249w;
            fArr3[i] = fArr3[i2];
            float[] fArr4 = this.f31245mj;
            fArr4[i] = fArr4[i2];
            float[] fArr5 = this.f31250y;
            fArr5[i] = fArr5[i2];
            float[] fArr6 = this.f31238g;
            fArr6[i] = fArr6[i2];
            float[] fArr7 = this.f31237fo;
            fArr7[i] = fArr7[i2];
            float[] fArr8 = this.f31251z;
            fArr8[i] = fArr8[i2];
            float[] fArr9 = this.f31243l;
            fArr9[i] = fArr9[i2];
            int[] iArr = this.f31242ju;
            iArr[i] = iArr[i2];
        }
    }

    /* JADX INFO: renamed from: a */
    private void m31255a(float f) {
        C7421a.dt[] dtVarArr = this.f31247t;
        float[] fArr = this.f31244lg;
        for (int i = 0; i < dtVarArr.length; i++) {
            C7421a.dt dtVar = dtVarArr[i];
            float f2 = dtVar.f31207a;
            if (f2 > 0.0f) {
                fArr[i] = fArr[i] + (f2 * f);
                while (true) {
                    float f3 = fArr[i];
                    if (f3 < 1.0f || this.f31239h >= 600) {
                        break;
                    }
                    fArr[i] = f3 - 1.0f;
                    m31262vf(i, dtVar);
                }
                if (this.f31239h >= 600) {
                    fArr[i] = 0.0f;
                }
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m31262vf(int i, C7421a.dt dtVar) {
        int i2 = this.f31239h;
        this.f31239h = i2 + 1;
        float fM31258vf = m31258vf(dtVar.f31214t, dtVar.f31208dt);
        if (fM31258vf < 0.01f) {
            fM31258vf = 0.01f;
        }
        float fM31258vf2 = m31258vf(dtVar.f31211i, dtVar.f31216w);
        if (fM31258vf2 < 0.0f) {
            fM31258vf2 = 0.0f;
        }
        float fM31258vf3 = m31258vf(dtVar.f31213mj, dtVar.f31217y);
        if (fM31258vf3 < 0.0f) {
            fM31258vf3 = 0.0f;
        }
        float fM31257t = m31257t() * 6.2831855f;
        float radians = (float) Math.toRadians(dtVar.f31210g);
        if (radians > 0.0f) {
            fM31257t += (m31257t() - 0.5f) * radians;
        }
        float fM31257t2 = 1.0f - (dtVar.f31209fo > 0.0f ? m31257t() * dtVar.f31209fo : 0.0f);
        if (fM31257t2 < 0.0f) {
            fM31257t2 = 0.0f;
        }
        this.f31250y[i2] = 0.0f;
        this.f31238g[i2] = fM31258vf;
        this.f31237fo[i2] = fM31258vf2;
        double d = fM31257t;
        this.f31249w[i2] = ((float) Math.cos(d)) * fM31258vf3;
        this.f31245mj[i2] = ((float) Math.sin(d)) * fM31258vf3;
        this.f31251z[i2] = fM31257t2;
        this.f31243l[i2] = dtVar.f31218z;
        this.f31242ju[i2] = i;
        m31256a(i2);
    }

    /* JADX INFO: renamed from: a */
    private void m31256a(int i) {
        float fM31250vf = this.f31234a.f31222g.m31250vf(this.f31235cz);
        float fM31250vf2 = this.f31234a.f31221fo.m31250vf(this.f31241jq);
        float f = fM31250vf < 0.0f ? 0.0f : fM31250vf;
        float f2 = fM31250vf2 < 0.0f ? 0.0f : fM31250vf2;
        float fM31250vf3 = this.f31234a.f31224mj.m31250vf(this.f31235cz);
        float fM31250vf4 = this.f31234a.f31228y.m31250vf(this.f31241jq);
        float f3 = f / 2.0f;
        float f4 = fM31250vf3 - f3;
        float f5 = f2 / 2.0f;
        float f6 = fM31250vf4 - f5;
        C7421a.t tVar = this.f31234a;
        int i2 = tVar.f31220dt;
        int i3 = tVar.f31223i;
        if (i2 == 2) {
            if (i3 == 1) {
                m31261vf(i, f4, f6, f, f2);
                return;
            } else {
                this.f31236dt[i] = f4 + (m31257t() * f);
                this.f31240i[i] = f6 + (m31257t() * f2);
                return;
            }
        }
        if (i2 == 3 || i2 == 4) {
            float fM31257t = m31257t() * 6.2831855f;
            float fSqrt = i3 == 1 ? 1.0f : (float) Math.sqrt(m31257t());
            double d = fM31257t;
            this.f31236dt[i] = fM31250vf3 + (((float) Math.cos(d)) * f3 * fSqrt);
            this.f31240i[i] = fM31250vf4 + (((float) Math.sin(d)) * f5 * fSqrt);
            return;
        }
        if (i2 == 1) {
            this.f31236dt[i] = f4 + (m31257t() * f);
            this.f31240i[i] = fM31250vf4;
        } else {
            this.f31236dt[i] = fM31250vf3;
            this.f31240i[i] = fM31250vf4;
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m31261vf(int i, float f, float f2, float f3, float f4) {
        float f5 = f3 + f4;
        float f6 = f5 * 2.0f;
        if (f6 <= 0.0f) {
            this.f31236dt[i] = f;
            this.f31240i[i] = f2;
            return;
        }
        float fM31257t = m31257t() * f6;
        if (fM31257t < f3) {
            this.f31236dt[i] = f + fM31257t;
            this.f31240i[i] = f2;
            return;
        }
        if (fM31257t < f5) {
            this.f31236dt[i] = f + f3;
            this.f31240i[i] = f2 + (fM31257t - f3);
            return;
        }
        float f7 = 2.0f * f3;
        if (fM31257t < f7 + f4) {
            this.f31236dt[i] = (f + f3) - ((fM31257t - f3) - f4);
            this.f31240i[i] = f2 + f4;
        } else {
            this.f31236dt[i] = f;
            this.f31240i[i] = (f2 + f4) - ((fM31257t - f7) - f4);
        }
    }

    /* JADX INFO: renamed from: vf */
    private float m31258vf(float f, float f2) {
        return f2 <= 0.0f ? f : f + (((m31257t() * 2.0f) - 1.0f) * f2);
    }

    /* JADX INFO: renamed from: t */
    private float m31257t() {
        int i = this.f31246qa;
        int i2 = i ^ (i << 13);
        int i3 = i2 ^ (i2 >>> 17);
        int i4 = i3 ^ (i3 << 5);
        if (i4 == 0) {
            i4 = -1640531527;
        }
        this.f31246qa = i4;
        return (i4 >>> 8) * 5.9604645E-8f;
    }

    /* JADX INFO: renamed from: vf */
    public void m31265vf(C7426w c7426w) {
        int i = this.f31239h;
        c7426w.m31323vf(600);
        c7426w.f31300vf = i;
        System.arraycopy(this.f31236dt, 0, c7426w.f31299t, 0, i);
        System.arraycopy(this.f31240i, 0, c7426w.f31295dt, 0, i);
        System.arraycopy(this.f31237fo, 0, c7426w.f31297i, 0, i);
        System.arraycopy(this.f31251z, 0, c7426w.f31301w, 0, i);
        System.arraycopy(this.f31250y, 0, c7426w.f31298mj, 0, i);
        System.arraycopy(this.f31242ju, 0, c7426w.f31302y, 0, i);
        c7426w.f31294a = this.f31234a.f31227w;
    }
}
