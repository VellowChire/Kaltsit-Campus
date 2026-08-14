package com.meishu.sdk.platform.p1179ms.splash;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.meishu.sdk.core.AdSdk;
import com.meishu.sdk.core.domain.MeishuAdInfo;
import com.meishu.sdk.core.utils.C16115r0;
import com.meishu.sdk.core.utils.C16127v0;
import com.meishu.sdk.core.utils.SdkHandler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class ShakeUtil {

    /* JADX INFO: renamed from: c */
    public SensorManager f61409c;

    /* JADX INFO: renamed from: e */
    public float f61411e;

    /* JADX INFO: renamed from: h */
    public String f61414h;

    /* JADX INFO: renamed from: i */
    public long f61415i;
    public int indexLocal;

    /* JADX INFO: renamed from: j */
    public MeishuAdInfo.DClickData f61416j;

    /* JADX INFO: renamed from: k */
    public Sensor f61417k;

    /* JADX INFO: renamed from: l */
    public Sensor f61418l;

    /* JADX INFO: renamed from: m */
    public Sensor f61419m;

    /* JADX INFO: renamed from: n */
    public boolean f61420n;

    /* JADX INFO: renamed from: x */
    public List<C16513d> f61430x;

    /* JADX INFO: renamed from: y */
    public List<C16513d> f61431y;

    /* JADX INFO: renamed from: z */
    public List<C16513d> f61432z;

    /* JADX INFO: renamed from: a */
    public int f61407a = 1;

    /* JADX INFO: renamed from: b */
    public long f61408b = 500;

    /* JADX INFO: renamed from: d */
    public boolean f61410d = false;

    /* JADX INFO: renamed from: f */
    public float[] f61412f = new float[3];

    /* JADX INFO: renamed from: g */
    public List<C16512c> f61413g = new ArrayList();

    /* JADX INFO: renamed from: o */
    public SensorEventListener f61421o = new C16507a();

    /* JADX INFO: renamed from: p */
    public float f61422p = 0.0f;

    /* JADX INFO: renamed from: q */
    public float f61423q = 0.0f;

    /* JADX INFO: renamed from: r */
    public float f61424r = 0.0f;

    /* JADX INFO: renamed from: s */
    public float f61425s = 0.0f;

    /* JADX INFO: renamed from: t */
    public float f61426t = 0.0f;

    /* JADX INFO: renamed from: u */
    public float f61427u = 0.0f;

    /* JADX INFO: renamed from: v */
    public final float[] f61428v = new float[3];

    /* JADX INFO: renamed from: w */
    public int f61429w = 0;

    /* JADX INFO: renamed from: com.meishu.sdk.platform.ms.splash.ShakeUtil$a */
    public class C16507a implements SensorEventListener {
        public C16507a() {
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            try {
                if (sensorEvent.sensor.getType() == 4) {
                    ShakeUtil shakeUtil = ShakeUtil.this;
                    shakeUtil.getClass();
                    try {
                        float f = shakeUtil.f61411e;
                        if (f != 0.0f && shakeUtil.f61410d) {
                            float f2 = sensorEvent.timestamp;
                            if ((f2 - f) * 1.0E-9f >= 10.0f) {
                                shakeUtil.f61411e = f2;
                            }
                            float f3 = (f2 - shakeUtil.f61411e) * 1.0E-9f;
                            float[] fArr = sensorEvent.values;
                            shakeUtil.m72281a(fArr[0], fArr[1], fArr[2], f3);
                        }
                        shakeUtil.f61411e = sensorEvent.timestamp;
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
                if (sensorEvent.sensor.getType() == 1 || sensorEvent.sensor.getType() == 4 || sensorEvent.sensor.getType() == 9) {
                    ShakeUtil.m72277a(ShakeUtil.this, sensorEvent);
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.platform.ms.splash.ShakeUtil$b */
    public static class C16508b {

        /* JADX INFO: renamed from: a */
        public static ShakeUtil f61434a = new ShakeUtil();
    }

    /* JADX INFO: renamed from: com.meishu.sdk.platform.ms.splash.ShakeUtil$c */
    public interface InterfaceC16509c {
        void onShake(int i, boolean z, int i2, ShakeResult shakeResult);
    }

    public ShakeUtil() {
        new ArrayList();
        new ArrayList();
        new ArrayList();
        this.f61430x = new ArrayList();
        this.f61431y = new ArrayList();
        this.f61432z = new ArrayList();
    }

    /* JADX INFO: renamed from: a */
    public static void m72277a(ShakeUtil shakeUtil, SensorEvent sensorEvent) {
        shakeUtil.getClass();
        try {
            if (shakeUtil.f61410d) {
                int type = sensorEvent.sensor.getType();
                if (type != 1) {
                    if (type != 4) {
                        if (type != 9) {
                            return;
                        }
                        float[] fArr = sensorEvent.values;
                        shakeUtil.f61425s = fArr[0];
                        shakeUtil.f61426t = fArr[1];
                        shakeUtil.f61427u = fArr[2];
                        return;
                    }
                    for (C16512c c16512c : shakeUtil.f61413g) {
                        int i = c16512c.f61452f;
                        if (i == 1 || i == 3 || i == 4 || i == 5) {
                            if (c16512c.f61453g && c16512c.f61454h == 1 && c16512c.f61448b != null && (i == 4 || i == 5)) {
                                if (c16512c.f61465s) {
                                    float[] fArr2 = sensorEvent.values;
                                    float f = fArr2[0];
                                    float f2 = fArr2[1];
                                    float f3 = fArr2[2];
                                    if (Math.abs(f) > 2.0f || Math.abs(f2) > 2.0f || Math.abs(f3) > 2.0f) {
                                        shakeUtil.f61430x.add(new C16513d(f, f2, f3, System.currentTimeMillis()));
                                    }
                                }
                            }
                        }
                    }
                    return;
                }
                float[] fArr3 = sensorEvent.values;
                float f4 = fArr3[0];
                shakeUtil.f61422p = f4;
                float f5 = fArr3[1];
                shakeUtil.f61423q = f5;
                float f6 = fArr3[2];
                shakeUtil.f61424r = f6;
                try {
                    float[] fArr4 = shakeUtil.f61428v;
                    float f7 = fArr4[0];
                    if (f7 == 0.0f && fArr4[1] == 0.0f && fArr4[2] == 0.0f) {
                        fArr4[0] = f4;
                        fArr4[1] = f5;
                        fArr4[2] = f6;
                        return;
                    }
                    shakeUtil.f61429w = 0;
                    if (f7 == f4) {
                        shakeUtil.f61429w = 1;
                    }
                    if (fArr4[1] == f5) {
                        shakeUtil.f61429w++;
                    }
                    if (fArr4[2] == f6) {
                        shakeUtil.f61429w++;
                    }
                    if (shakeUtil.f61429w >= 2) {
                        fArr4[0] = f4;
                        fArr4[1] = f5;
                        fArr4[2] = f6;
                        return;
                    }
                    fArr4[0] = f4;
                    fArr4[1] = f5;
                    fArr4[2] = f6;
                    float f8 = f4 - shakeUtil.f61425s;
                    float f9 = f5 - shakeUtil.f61426t;
                    float f10 = f6 - shakeUtil.f61427u;
                    float f11 = f10 * f10;
                    double dSqrt = Math.sqrt(f11 + (f9 * f9) + (f8 * f8));
                    if ((shakeUtil.f61425s == 0.0f && shakeUtil.f61426t == 0.0f && shakeUtil.f61427u == 0.0f) || (shakeUtil.f61422p == 0.0f && shakeUtil.f61423q == 0.0f && shakeUtil.f61424r == 0.0f)) {
                        dSqrt -= 9.8d;
                    }
                    double dAtan = (dSqrt * 100.0d) / 30.0d;
                    if (80.0d < dAtan) {
                        dAtan = (((Math.atan((dAtan - 80.0d) / 30.0d) * 20.0d) * 2.0d) / 3.141592653589793d) + 80.0d;
                    }
                    shakeUtil.m72280a(dAtan, shakeUtil.f61422p, shakeUtil.f61423q, shakeUtil.f61424r, sensorEvent);
                } catch (Throwable th) {
                    float[] fArr5 = shakeUtil.f61428v;
                    float[] fArr6 = sensorEvent.values;
                    fArr5[0] = fArr6[0];
                    fArr5[1] = fArr6[1];
                    fArr5[2] = fArr6[2];
                    throw th;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static ShakeUtil getInstance() {
        return C16508b.f61434a;
    }

    /* JADX INFO: renamed from: b */
    public final void m72290b(C16512c c16512c, boolean z, int i, float f, float f2, float f3) {
        try {
            this.f61410d = false;
            this.f61411e = 0.0f;
            float[] fArr = this.f61412f;
            fArr[0] = 0.0f;
            fArr[1] = 0.0f;
            fArr[2] = 0.0f;
            ShakeResult shakeResult = new ShakeResult();
            shakeResult.setTurnX(f);
            shakeResult.setTurnY(f2);
            shakeResult.setTurnZ(f3);
            int i2 = c16512c.f61452f;
            if (i2 == 6 || i2 == 7 || i2 == 8) {
                c16512c.f61448b.onShake(256, z, i, shakeResult);
            } else {
                c16512c.f61448b.onShake(8, z, i, shakeResult);
            }
            this.f61413g.remove(c16512c);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m72291c() {
        float f;
        try {
            float fMax = 0.0f;
            float fMax2 = 0.0f;
            float fMax3 = 0.0f;
            for (C16513d c16513d : this.f61430x) {
                fMax = Math.max(fMax, Math.abs(c16513d.f61468a));
                fMax2 = Math.max(fMax2, Math.abs(c16513d.f61469b));
                fMax3 = Math.max(fMax3, Math.abs(c16513d.f61470c));
            }
            char c = (fMax < fMax2 || fMax < fMax3) ? (fMax2 < fMax || fMax2 < fMax3) ? 'Z' : 'Y' : 'X';
            boolean z = false;
            boolean z2 = false;
            for (C16513d c16513d2 : this.f61430x) {
                switch (c) {
                    case 'X':
                        f = c16513d2.f61468a;
                        break;
                    case 'Y':
                        f = c16513d2.f61469b;
                        break;
                    case 'Z':
                        f = c16513d2.f61470c;
                        break;
                    default:
                        f = 0.0f;
                        break;
                }
                if (f > 0.0f) {
                    z = true;
                }
                if (f < 0.0f) {
                    z2 = true;
                }
                if (z && z2) {
                    return true;
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public final void m72292d() {
        C16127v0.a aVar = C16127v0.f60328a.get(this.f61414h + this.f61415i);
        if (aVar == null) {
            aVar = new C16127v0.a();
            aVar.f60331a = true;
            C16127v0.m71994a(this.f61414h, 5);
            C16127v0.m71994a(this.f61414h, 7);
        } else if (!aVar.f60332b) {
            C16127v0.m71994a(this.f61414h, 5);
            C16127v0.m71994a(this.f61414h, 7);
        }
        C16127v0.f60328a.put(this.f61414h + this.f61415i, aVar);
    }

    /* JADX INFO: renamed from: e */
    public void m72293e() {
        this.f61420n = true;
        SensorManager sensorManager = this.f61409c;
        if (sensorManager != null) {
            sensorManager.unregisterListener(this.f61421o);
        }
    }

    /* JADX INFO: renamed from: f */
    public void m72294f() {
        try {
            this.f61420n = false;
            SensorManager sensorManager = this.f61409c;
            if (sensorManager != null) {
                this.f61409c.registerListener(this.f61421o, sensorManager.getDefaultSensor(4), 2);
                this.f61409c.registerListener(this.f61421o, this.f61409c.getDefaultSensor(9), 1);
                this.f61409c.registerListener(this.f61421o, this.f61409c.getDefaultSensor(1), 2);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: b */
    public int m72289b() {
        return (int) (((Math.random() * 9.0d) + 1.0d) * 1.0E7d);
    }

    /* JADX INFO: renamed from: a */
    public void m72283a(int i, int i2, int i3, long j, int i4, int i5, int i6, InterfaceC16509c interfaceC16509c) {
        try {
            AdSdk.getContext();
            this.f61408b = j;
            float[] fArr = this.f61412f;
            fArr[0] = 0.0f;
            fArr[1] = 0.0f;
            fArr[2] = 0.0f;
            float[] fArr2 = this.f61428v;
            fArr2[0] = 0.0f;
            fArr2[1] = 0.0f;
            fArr2[2] = 0.0f;
            this.f61422p = 0.0f;
            this.f61423q = 0.0f;
            this.f61424r = 0.0f;
            this.f61425s = 0.0f;
            this.f61426t = 0.0f;
            this.f61427u = 0.0f;
            this.f61407a = i3;
            C16512c c16512c = new C16512c();
            c16512c.f61454h = 1;
            c16512c.f61455i = this.f61414h;
            c16512c.f61457k = this.f61416j;
            c16512c.f61456j = this.f61415i;
            c16512c.f61459m = i4;
            c16512c.f61447a = i5;
            c16512c.f61449c = i6;
            c16512c.f61448b = interfaceC16509c;
            c16512c.f61450d = i2;
            if (i2 >= 1 && i2 <= 100) {
                double d = (((double) i2) * 90.0d) / 100.0d;
                c16512c.f61463q = d;
                if (d < 2.0d) {
                    c16512c.f61463q = 2.0d;
                }
            } else {
                c16512c.f61450d = 50;
                c16512c.f61463q = 20.0d;
            }
            if (i <= 0 || i > 100) {
                i = c16512c.f61450d;
            }
            c16512c.f61451e = i;
            c16512c.f61452f = i3;
            c16512c.f61453g = true;
            c16512c.m72298b();
            this.f61413g.add(c16512c);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        this.f61420n = false;
    }

    /* JADX INFO: renamed from: a */
    public final void m72280a(double d, float f, float f2, float f3, SensorEvent sensorEvent) {
        try {
            List<C16512c> list = this.f61413g;
            if (list == null || list.size() <= 0) {
                return;
            }
            for (C16512c c16512c : this.f61413g) {
                int i = c16512c.f61452f;
                if (i == 1 || i == 3 || i == 4 || i == 5 || i == 7) {
                    if (c16512c.f61453g && c16512c.f61454h == 1 && c16512c.f61448b != null) {
                        if (i == 4 || i == 5) {
                            long j = C16115r0.f60272g;
                            if (j <= 0) {
                                j = 2000;
                            }
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            if (jCurrentTimeMillis - c16512c.f61467u > j) {
                                this.f61430x.clear();
                                this.f61431y.clear();
                                c16512c.f61466t = false;
                                c16512c.f61465s = false;
                            }
                            if (!c16512c.f61465s) {
                                if (d < c16512c.f61450d) {
                                    return;
                                }
                                c16512c.f61465s = true;
                                c16512c.f61467u = jCurrentTimeMillis;
                            }
                            if (!c16512c.f61466t) {
                                if (m72291c() || m72288a(f, f2, f3)) {
                                    c16512c.f61466t = true;
                                    this.f61430x.clear();
                                    this.f61431y.clear();
                                    return;
                                }
                                return;
                            }
                            if (d >= c16512c.f61451e) {
                                c16512c.m72299c();
                                if (c16512c.f61460n > c16512c.f61459m) {
                                    m72285a(c16512c, false, (int) d, f, f2, f3);
                                }
                            } else if (c16512c.m72297a() && d >= c16512c.f61461o) {
                                c16512c.m72299c();
                                if (c16512c.f61460n > c16512c.f61459m) {
                                    m72285a(c16512c, true, (int) d, f, f2, f3);
                                }
                            }
                            this.f61431y.clear();
                            this.f61430x.clear();
                        } else if (d >= c16512c.f61450d) {
                            c16512c.m72299c();
                            if (c16512c.f61460n > c16512c.f61459m) {
                                m72285a(c16512c, false, (int) d, f, f2, f3);
                            }
                        } else if (c16512c.m72297a() && d >= c16512c.f61461o) {
                            c16512c.m72299c();
                            if (c16512c.f61460n > c16512c.f61459m) {
                                m72285a(c16512c, true, (int) d, f, f2, f3);
                            }
                        }
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m72288a(float f, float f2, float f3) {
        if (this.f61431y.size() == 0) {
            this.f61431y.add(new C16513d(f - this.f61425s, f2 - this.f61426t, f3 - this.f61427u, System.currentTimeMillis()));
        } else {
            List<C16513d> list = this.f61431y;
            C16513d c16513d = list.get(list.size() - 1);
            float f4 = c16513d.f61468a;
            float f5 = c16513d.f61469b;
            float f6 = c16513d.f61470c;
            float f7 = f - this.f61425s;
            float f8 = f2 - this.f61426t;
            float f9 = f3 - this.f61427u;
            if ((((Math.abs(f4) >= 2.0f || Math.abs(f5) >= 2.0f || Math.abs(f6) >= 2.0f) && (Math.abs(f7) >= 2.0f || Math.abs(f8) >= 2.0f || Math.abs(f9) >= 2.0f)) ? (float) (Math.acos(((double) ((f6 * f9) + ((f5 * f8) + (f4 * f7)))) / (Math.sqrt(Math.pow(f6, 2.0d) + (Math.pow(f5, 2.0d) + Math.pow(f4, 2.0d))) * Math.sqrt(Math.pow(f9, 2.0d) + (Math.pow(f8, 2.0d) + Math.pow(f7, 2.0d))))) * 57.29577951308232d) : 0.0f) > 60.0f) {
                this.f61431y.add(new C16513d(f - this.f61425s, f2 - this.f61426t, f3 - this.f61427u, System.currentTimeMillis()));
            }
        }
        long j = C16115r0.f60272g;
        if (j <= 0) {
            j = 2000;
        }
        if (this.f61431y.size() <= 0) {
            return false;
        }
        Iterator<C16513d> it = this.f61431y.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (System.currentTimeMillis() - it.next().f61471d > j) {
                it.remove();
            } else {
                i++;
            }
        }
        return i >= 5;
    }

    /* JADX INFO: renamed from: a */
    public final void m72285a(C16512c c16512c, boolean z, int i, float f, float f2, float f3) {
        if (z) {
            try {
                m72292d();
            } catch (Throwable th) {
                th.printStackTrace();
                return;
            }
        }
        this.f61410d = false;
        this.f61422p = 0.0f;
        this.f61423q = 0.0f;
        this.f61424r = 0.0f;
        this.f61425s = 0.0f;
        this.f61426t = 0.0f;
        this.f61427u = 0.0f;
        ShakeResult shakeResult = new ShakeResult();
        shakeResult.setShakeX(f);
        shakeResult.setShakeY(f2);
        shakeResult.setShakeZ(f3);
        int i2 = c16512c.f61452f;
        if (i2 != 4 && i2 != 5) {
            c16512c.f61448b.onShake(4, z, i, shakeResult);
        } else {
            c16512c.f61448b.onShake(64, z, i, shakeResult);
        }
        this.f61413g.remove(c16512c);
    }

    /* JADX INFO: renamed from: a */
    public final void m72281a(float f, float f2, float f3, float f4) {
        float degrees;
        float degrees2;
        float degrees3;
        List<C16512c> list = this.f61413g;
        if (list == null || list.size() <= 0) {
            return;
        }
        for (C16512c c16512c : this.f61413g) {
            int i = c16512c.f61452f;
            if (i == 2 || i == 3 || i == 5 || i == 6 || i == 7 || i == 8) {
                if (c16512c.f61453g && c16512c.f61454h == 1 && c16512c.f61448b != null) {
                    double d = c16512c.f61463q;
                    int i2 = 0;
                    if (i != 6 && i != 7 && i != 8) {
                        float[] fArr = this.f61412f;
                        float f5 = (f * f4) + fArr[0];
                        fArr[0] = f5;
                        fArr[1] = (f2 * f4) + fArr[1];
                        fArr[2] = (f3 * f4) + fArr[2];
                        degrees = (float) Math.toDegrees(f5);
                        degrees3 = (float) Math.toDegrees(this.f61412f[1]);
                        degrees2 = (float) Math.toDegrees(this.f61412f[2]);
                    } else {
                        long j = C16115r0.f60272g;
                        if (j <= 0) {
                            j = C3774b.f5560a;
                        }
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        if (jCurrentTimeMillis - c16512c.f61467u > j) {
                            this.f61432z.clear();
                            c16512c.f61467u = jCurrentTimeMillis;
                            c16512c.f61466t = false;
                            c16512c.f61465s = false;
                            float[] fArr2 = this.f61412f;
                            fArr2[0] = 0.0f;
                            fArr2[1] = 0.0f;
                            fArr2[2] = 0.0f;
                        }
                        float[] fArr3 = this.f61412f;
                        float f6 = (f * f4) + fArr3[0];
                        fArr3[0] = f6;
                        if (f6 * f < 0.0f) {
                            fArr3[0] = 0.0f;
                        }
                        float f7 = (f2 * f4) + fArr3[1];
                        fArr3[1] = f7;
                        if (f7 * f2 < 0.0f) {
                            fArr3[1] = 0.0f;
                        }
                        float f8 = (f3 * f4) + fArr3[2];
                        fArr3[2] = f8;
                        if (f8 * f3 < 0.0f) {
                            fArr3[2] = 0.0f;
                        }
                        float degrees4 = (float) Math.toDegrees(fArr3[0]);
                        float degrees5 = (float) Math.toDegrees(this.f61412f[1]);
                        float degrees6 = (float) Math.toDegrees(this.f61412f[2]);
                        c16512c.m72297a();
                        double d2 = c16512c.f61463q;
                        double d3 = c16512c.f61451e;
                        if (Math.abs(degrees4) > 2.0f || Math.abs(degrees5) > 2.0f || Math.abs(degrees6) > 2.0f) {
                            this.f61432z.add(new C16513d(degrees4, degrees5, degrees6, System.currentTimeMillis()));
                        }
                        if (this.f61432z.isEmpty()) {
                            return;
                        }
                        long j2 = C16115r0.f60272g;
                        long j3 = j2 > 0 ? j2 : C3774b.f5560a;
                        Iterator<C16513d> it = this.f61432z.iterator();
                        double d4 = d2;
                        double d5 = d4;
                        double d6 = d5;
                        int i3 = 0;
                        int i4 = 0;
                        while (it.hasNext()) {
                            C16513d next = it.next();
                            float f9 = degrees5;
                            if (System.currentTimeMillis() - next.f61471d > j3) {
                                it.remove();
                                degrees5 = f9;
                            } else {
                                float f10 = next.f61468a;
                                float f11 = next.f61469b;
                                float f12 = next.f61470c;
                                float f13 = degrees6;
                                if (Math.abs(f10) > d4) {
                                    i2 = f10 > 0.0f ? i2 | 1 : i2 | 2;
                                    d4 = d3;
                                }
                                if (Math.abs(f11) > d5) {
                                    i3 = f11 > 0.0f ? i3 | 1 : i3 | 2;
                                    d5 = d3;
                                }
                                if (Math.abs(f12) > d6) {
                                    i4 = f12 > 0.0f ? i4 | 1 : i4 | 2;
                                    d6 = d3;
                                }
                                if (i2 == 3 || i3 == 3 || i4 == 3) {
                                    d = c16512c.f61451e;
                                    this.f61432z.clear();
                                    degrees = degrees4;
                                    degrees2 = f13;
                                    degrees3 = f9;
                                } else {
                                    degrees6 = f13;
                                    degrees5 = f9;
                                }
                            }
                        }
                        return;
                    }
                    int iMax = Math.max((int) Math.abs(degrees), Math.max((int) Math.abs(degrees3), (int) Math.abs(degrees2)));
                    double d7 = iMax;
                    if (d7 >= d) {
                        c16512c.m72299c();
                        if (c16512c.f61460n > c16512c.f61459m) {
                            m72290b(c16512c, false, (iMax * 100) / 90, degrees, degrees3, degrees2);
                        }
                    } else if (c16512c.m72297a()) {
                        if (d7 >= c16512c.f61462p) {
                            c16512c.m72299c();
                        }
                        if (c16512c.f61460n > c16512c.f61459m) {
                            m72292d();
                            m72290b(c16512c, true, (iMax * 100) / 90, degrees, degrees3, degrees2);
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m72287a(boolean z) {
        this.f61410d = z;
        try {
            new Handler().postDelayed(new C16514e(this), this.f61408b);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m72284a(int i, boolean z) {
        List<C16512c> list = this.f61413g;
        if (list == null || list.size() == 0) {
            return;
        }
        boolean z2 = true;
        for (C16512c c16512c : this.f61413g) {
            if (i == c16512c.f61447a) {
                c16512c.f61453g = z;
            }
            if (c16512c.f61453g) {
                z2 = false;
            }
        }
        if (z2) {
            m72293e();
        } else {
            m72294f();
        }
        SdkHandler.getInstance().postDelay(new C16515f(this), 1000L);
    }

    /* JADX INFO: renamed from: a */
    public void m72282a(int i) {
        List<C16512c> list = this.f61413g;
        if (list != null && list.size() != 0) {
            Iterator<C16512c> it = this.f61413g.iterator();
            while (it.hasNext()) {
                if (i == it.next().f61447a) {
                    it.remove();
                }
            }
            SdkHandler.getInstance().postDelay(new C16515f(this), 1000L);
            return;
        }
        m72279a();
    }

    /* JADX INFO: renamed from: a */
    public void m72279a() {
        this.f61410d = false;
        this.f61420n = false;
        float[] fArr = this.f61412f;
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        fArr[2] = 0.0f;
        this.f61411e = 0.0f;
        List<C16513d> list = this.f61430x;
        if (list != null) {
            list.clear();
        }
        List<C16513d> list2 = this.f61432z;
        if (list2 != null) {
            list2.clear();
        }
        List<C16513d> list3 = this.f61431y;
        if (list3 != null) {
            list3.clear();
        }
        SensorManager sensorManager = this.f61409c;
        if (sensorManager != null) {
            sensorManager.unregisterListener(this.f61421o);
            this.f61409c = null;
            this.f61418l = null;
            this.f61419m = null;
            this.f61417k = null;
        }
        List<C16512c> list4 = this.f61413g;
        if (list4 != null) {
            list4.clear();
        }
        float[] fArr2 = this.f61428v;
        fArr2[0] = 0.0f;
        fArr2[1] = 0.0f;
        fArr2[2] = 0.0f;
    }

    /* JADX INFO: renamed from: a */
    public void m72286a(String str, long j, MeishuAdInfo.DClickData dClickData) {
        this.f61414h = str;
        this.f61415i = j;
        this.f61416j = dClickData;
    }
}
