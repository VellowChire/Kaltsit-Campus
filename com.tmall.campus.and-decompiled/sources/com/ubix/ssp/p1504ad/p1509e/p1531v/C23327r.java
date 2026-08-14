package com.ubix.ssp.p1504ad.p1509e.p1531v;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.ImageView;
import androidx.constraintlayout.motion.widget.Key;
import com.alipay.sdk.p048m.p087u.C3781i;
import com.ubixnow.ooooo.o0O0o;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.r */
/* JADX INFO: loaded from: classes7.dex */
public class C23327r implements SensorEventListener {

    /* JADX INFO: renamed from: a */
    public static ScheduledExecutorService f72937a;

    /* JADX INFO: renamed from: A */
    float f72938A;

    /* JADX INFO: renamed from: B */
    float f72939B;

    /* JADX INFO: renamed from: C */
    float f72940C;

    /* JADX INFO: renamed from: D */
    private float f72941D;

    /* JADX INFO: renamed from: E */
    private float f72942E;

    /* JADX INFO: renamed from: F */
    private float f72943F;

    /* JADX INFO: renamed from: G */
    private b f72944G;

    /* JADX INFO: renamed from: H */
    private boolean f72945H;

    /* JADX INFO: renamed from: I */
    boolean f72946I;

    /* JADX INFO: renamed from: J */
    private float f72947J;

    /* JADX INFO: renamed from: K */
    private float f72948K;

    /* JADX INFO: renamed from: L */
    private float f72949L;

    /* JADX INFO: renamed from: M */
    private float f72950M;

    /* JADX INFO: renamed from: N */
    private float f72951N;

    /* JADX INFO: renamed from: O */
    private float f72952O;

    /* JADX INFO: renamed from: P */
    private float f72953P;

    /* JADX INFO: renamed from: Q */
    private float f72954Q;

    /* JADX INFO: renamed from: R */
    private float f72955R;

    /* JADX INFO: renamed from: S */
    private boolean f72956S;

    /* JADX INFO: renamed from: T */
    private boolean f72957T;

    /* JADX INFO: renamed from: b */
    private Context f72958b;

    /* JADX INFO: renamed from: c */
    private SensorManager f72959c;

    /* JADX INFO: renamed from: d */
    private Sensor f72960d;

    /* JADX INFO: renamed from: e */
    private Sensor f72961e;

    /* JADX INFO: renamed from: f */
    private float f72962f;

    /* JADX INFO: renamed from: g */
    private float f72963g;

    /* JADX INFO: renamed from: h */
    private float f72964h;

    /* JADX INFO: renamed from: i */
    private boolean f72965i;

    /* JADX INFO: renamed from: j */
    private boolean f72966j;

    /* JADX INFO: renamed from: k */
    private boolean f72967k;

    /* JADX INFO: renamed from: l */
    long f72968l;

    /* JADX INFO: renamed from: m */
    public double f72969m;

    /* JADX INFO: renamed from: n */
    public int f72970n;

    /* JADX INFO: renamed from: o */
    private d f72971o;

    /* JADX INFO: renamed from: p */
    private ObjectAnimator f72972p;

    /* JADX INFO: renamed from: q */
    int[] f72973q;

    /* JADX INFO: renamed from: r */
    boolean f72974r;

    /* JADX INFO: renamed from: s */
    private long f72975s;

    /* JADX INFO: renamed from: t */
    c[] f72976t;

    /* JADX INFO: renamed from: u */
    long f72977u;

    /* JADX INFO: renamed from: v */
    boolean f72978v;

    /* JADX INFO: renamed from: w */
    float f72979w;

    /* JADX INFO: renamed from: x */
    private int f72980x;

    /* JADX INFO: renamed from: y */
    private double f72981y;

    /* JADX INFO: renamed from: z */
    private long f72982z;

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.r$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ImageView f72983a;

        public a(ImageView imageView) {
            this.f72983a = imageView;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f72983a.setPivotX(r0.getWidth());
            this.f72983a.setPivotY(r0.getWidth());
            C23327r.this.f72972p = ObjectAnimator.ofFloat(this.f72983a, Key.ROTATION, 0.0f, 2.0f, -6.0f, 6.0f, -6.0f, 3.0f, 0.0f);
            C23327r.this.f72972p.setStartDelay(500L);
            C23327r.this.f72972p.setDuration(1800L);
            C23327r.this.f72972p.setInterpolator(new AccelerateDecelerateInterpolator());
            C23327r.this.f72972p.setRepeatCount(-1);
            C23327r.this.f72972p.start();
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.r$b */
    public class b implements Runnable {

        /* JADX INFO: renamed from: a */
        private String f72985a;

        public b(String str) {
            this.f72985a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (C23327r.this.f72956S && C23327r.this.f72957T && TextUtils.isEmpty(this.f72985a)) {
                    return;
                }
                Bundle bundleM80179a = C23327r.this.m80179a(this.f72985a, "{\"acc\":" + C23327r.this.f72956S + ",\"angle\":" + C23327r.this.f72957T + C3781i.f5608d);
                if (C23327r.this.f72971o != null) {
                    C23327r.this.f72971o.mo80144a(bundleM80179a);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.r$c */
    public class c {

        /* JADX INFO: renamed from: d */
        private float f72990d;

        /* JADX INFO: renamed from: e */
        private long[] f72991e;

        /* JADX INFO: renamed from: f */
        private int[] f72992f;

        /* JADX INFO: renamed from: g */
        private float[] f72993g;

        /* JADX INFO: renamed from: h */
        private boolean f72994h;

        /* JADX INFO: renamed from: i */
        private int f72995i;

        /* JADX INFO: renamed from: a */
        private float f72987a = 0.0f;

        /* JADX INFO: renamed from: b */
        private float f72988b = 0.0f;

        /* JADX INFO: renamed from: c */
        private float f72989c = 0.0f;

        /* JADX INFO: renamed from: j */
        private long f72996j = 0;

        /* JADX INFO: renamed from: k */
        private int f72997k = 0;

        /* JADX INFO: renamed from: l */
        private float f72998l = 0.0f;

        /* JADX INFO: renamed from: m */
        private float f72999m = 0.0f;

        public c(int i, float f) {
            this.f72990d = f;
            this.f72991e = new long[i];
            this.f72992f = new int[i];
            this.f72993g = new float[i];
        }

        /* JADX INFO: renamed from: a */
        private int m80195a(boolean z) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (z) {
                return 1;
            }
            long j = this.f72991e[0];
            if (j == 0 || jCurrentTimeMillis - j <= C23327r.this.f72980x) {
                return this.f72995i;
            }
            return 1;
        }

        /* JADX INFO: renamed from: a */
        private void m80196a(float f) {
            float fAbs = Math.abs(f - this.f72988b);
            int[] iArr = C23327r.this.f72973q;
            int i = this.f72997k;
            if (fAbs <= iArr[i] || f - this.f72988b >= 0.0f) {
                this.f72988b = (int) Math.max(this.f72988b, f);
                return;
            }
            if (i >= iArr.length) {
                this.f72997k = 0;
            } else {
                this.f72997k = i + 1;
            }
            long[] jArr = this.f72991e;
            long[] jArrCopyOfRange = Arrays.copyOfRange(jArr, jArr.length != 1 ? 1 : 0, jArr.length);
            if (jArrCopyOfRange.length != 0) {
                long[] jArrCopyOf = Arrays.copyOf(jArrCopyOfRange, C23327r.this.f72973q.length);
                this.f72991e = jArrCopyOf;
                jArrCopyOf[jArrCopyOf.length - 1] = System.currentTimeMillis();
            }
            boolean z = !this.f72994h;
            this.f72994h = z;
            int[] iArr2 = this.f72992f;
            int[] iArr3 = C23327r.this.f72973q;
            iArr2[iArr3.length - 1] = z ? 1 : -1;
            this.f72993g[iArr3.length - 1] = Math.abs(f - this.f72988b) * (this.f72994h ? 1 : -1);
            this.f72989c = 0.0f;
            this.f72988b = 0.0f;
            this.f72987a = 0.0f;
        }

        /* JADX INFO: renamed from: b */
        private void m80197b(float f) {
            float fAbs = Math.abs(f - this.f72989c);
            int[] iArr = C23327r.this.f72973q;
            int i = this.f72997k;
            if (fAbs <= iArr[i] || f - this.f72989c <= 0.0f) {
                this.f72989c = (int) Math.min(this.f72989c, f);
                return;
            }
            if (i >= iArr.length) {
                this.f72997k = 0;
            } else {
                this.f72997k = i + 1;
            }
            long[] jArr = this.f72991e;
            long[] jArrCopyOfRange = Arrays.copyOfRange(jArr, jArr.length != 1 ? 1 : 0, jArr.length);
            if (jArrCopyOfRange.length != 0) {
                long[] jArrCopyOf = Arrays.copyOf(jArrCopyOfRange, C23327r.this.f72973q.length);
                this.f72991e = jArrCopyOf;
                jArrCopyOf[jArrCopyOf.length - 1] = System.currentTimeMillis();
            }
            boolean z = !this.f72994h;
            this.f72994h = z;
            int[] iArr2 = this.f72992f;
            int[] iArr3 = C23327r.this.f72973q;
            iArr2[iArr3.length - 1] = z ? 1 : -1;
            this.f72993g[iArr3.length - 1] = Math.abs(f - this.f72989c) * (this.f72994h ? 1 : -1);
            this.f72989c = 0.0f;
            this.f72988b = 0.0f;
            this.f72987a = 0.0f;
        }

        /* JADX INFO: renamed from: c */
        private void m80198c(float f) {
            float fAbs = Math.abs(f - this.f72988b);
            int[] iArr = C23327r.this.f72973q;
            int i = this.f72995i;
            if (fAbs <= iArr[i] || f - this.f72988b >= 0.0f) {
                this.f72988b = (int) Math.max(this.f72988b, f);
                return;
            }
            this.f72991e[i] = System.currentTimeMillis();
            boolean z = !this.f72994h;
            this.f72994h = z;
            int[] iArr2 = this.f72992f;
            int i2 = this.f72995i;
            iArr2[i2] = z ? 1 : -1;
            this.f72993g[i2] = Math.abs(f - this.f72988b) * (this.f72994h ? 1 : -1);
            this.f72995i++;
            long[] jArrCopyOfRange = Arrays.copyOfRange(this.f72991e, m80195a(false), this.f72995i);
            if (jArrCopyOfRange.length != 0) {
                this.f72991e = Arrays.copyOf(jArrCopyOfRange, C23327r.this.f72973q.length);
                this.f72995i--;
            }
            this.f72989c = 0.0f;
            this.f72988b = 0.0f;
            this.f72987a = 0.0f;
        }

        /* JADX INFO: renamed from: d */
        private void m80199d(float f) {
            float fAbs = Math.abs(f - this.f72989c);
            int[] iArr = C23327r.this.f72973q;
            int i = this.f72995i;
            if (fAbs <= iArr[i] || f - this.f72989c <= 0.0f) {
                this.f72989c = (int) Math.min(this.f72989c, f);
                return;
            }
            this.f72991e[i] = System.currentTimeMillis();
            boolean z = !this.f72994h;
            this.f72994h = z;
            int[] iArr2 = this.f72992f;
            int i2 = this.f72995i;
            iArr2[i2] = z ? 1 : -1;
            this.f72993g[i2] = Math.abs(f - this.f72989c) * (this.f72994h ? 1 : -1);
            this.f72995i++;
            long[] jArrCopyOfRange = Arrays.copyOfRange(this.f72991e, m80195a(false), this.f72995i);
            if (jArrCopyOfRange.length != 0) {
                this.f72991e = Arrays.copyOf(jArrCopyOfRange, C23327r.this.f72973q.length);
                this.f72995i--;
            }
            this.f72989c = 0.0f;
            this.f72988b = 0.0f;
            this.f72987a = 0.0f;
        }

        /* JADX INFO: renamed from: a */
        public void m80200a(float f, float f2) {
            try {
                float f3 = f2 * f;
                float f4 = this.f72998l + f3;
                this.f72998l = f4;
                this.f72999m = (float) Math.toDegrees(f4);
                float f5 = this.f72987a + f3;
                this.f72987a = f5;
                float degrees = (float) Math.toDegrees(f5);
                int i = this.f72995i;
                if (i == 0) {
                    this.f72989c = (int) Math.min(this.f72989c, degrees);
                    float fMax = (int) Math.max(this.f72988b, degrees);
                    this.f72988b = fMax;
                    float f6 = fMax - this.f72989c;
                    int[] iArr = C23327r.this.f72973q;
                    int i2 = this.f72995i;
                    if (f6 > iArr[i2]) {
                        this.f72991e[i2] = System.currentTimeMillis();
                        boolean z = degrees > 0.0f;
                        this.f72994h = z;
                        int[] iArr2 = this.f72992f;
                        int i3 = this.f72995i;
                        iArr2[i3] = z ? 1 : -1;
                        this.f72993g[i3] = (this.f72988b - this.f72989c) * (z ? 1 : -1);
                        this.f72995i = i3 + 1;
                        this.f72989c = 0.0f;
                        this.f72988b = 0.0f;
                        this.f72987a = 0.0f;
                    }
                } else if (i < C23327r.this.f72973q.length) {
                    if (this.f72994h) {
                        m80198c(degrees);
                    } else {
                        m80199d(degrees);
                    }
                } else if (this.f72994h) {
                    m80196a(degrees);
                } else {
                    m80197b(degrees);
                }
            } catch (Exception unused) {
                this.f72995i = 0;
                this.f72989c = 0.0f;
                this.f72988b = 0.0f;
                this.f72987a = 0.0f;
            }
        }

        /* JADX INFO: renamed from: a */
        public int[] m80201a() {
            return this.f72992f;
        }

        /* JADX INFO: renamed from: b */
        public long m80202b() {
            try {
                return this.f72991e[0];
            } catch (Exception e) {
                e.printStackTrace();
                return 0L;
            }
        }

        /* JADX INFO: renamed from: c */
        public float m80203c() {
            return this.f72999m;
        }

        /* JADX INFO: renamed from: d */
        public float m80204d() {
            float f = this.f72999m % 360.0f;
            return f >= 0.0f ? f > 180.0f ? f - 360.0f : f : Math.abs(f) > 180.0f ? f + 360.0f : f;
        }

        /* JADX INFO: renamed from: e */
        public long[] m80205e() {
            return this.f72991e;
        }

        /* JADX INFO: renamed from: f */
        public boolean m80206f() {
            long[] jArr = this.f72991e;
            if (jArr.length == 1 && jArr[0] > 0) {
                return true;
            }
            long j = jArr[jArr.length - 1] - jArr[0];
            return j > 0 && j < ((long) C23327r.this.f72980x);
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.r$d */
    public interface d {
        /* JADX INFO: renamed from: a */
        void mo80143a(float f, float f2);

        /* JADX INFO: renamed from: a */
        void mo80144a(Bundle bundle);
    }

    public C23327r(Context context, double d2, int i, double d3) {
        this.f72965i = false;
        this.f72966j = true;
        this.f72967k = true;
        this.f72969m = 3.0d;
        this.f72970n = 5;
        this.f72973q = new int[]{35, 35};
        this.f72974r = false;
        this.f72975s = 0L;
        this.f72976t = new c[3];
        this.f72977u = 0L;
        this.f72978v = false;
        this.f72980x = 5000;
        this.f72982z = 0L;
        this.f72945H = false;
        this.f72946I = true;
        this.f72958b = context;
        this.f72981y = d3;
        if (d2 <= 0.0d) {
            this.f72969m = 3.0d;
        } else {
            this.f72969m = d2;
        }
        if (i > 0) {
            this.f72970n = i;
        }
    }

    public C23327r(Context context, double d2, int[] iArr, int i, double d3) {
        this.f72965i = false;
        this.f72966j = true;
        this.f72967k = true;
        this.f72969m = 3.0d;
        this.f72970n = 5;
        this.f72973q = new int[]{35, 35};
        this.f72975s = 0L;
        this.f72976t = new c[3];
        this.f72977u = 0L;
        this.f72978v = false;
        this.f72980x = 5000;
        this.f72982z = 0L;
        this.f72945H = false;
        this.f72946I = true;
        this.f72958b = context;
        this.f72974r = true;
        this.f72981y = d3;
        if (d2 <= 0.0d) {
            this.f72969m = 3.0d;
        } else {
            this.f72969m = d2;
        }
        if (iArr.length > 0) {
            this.f72973q = iArr;
        }
        if (i > 0) {
            this.f72980x = i;
        } else {
            this.f72980x = 5000;
        }
    }

    /* JADX INFO: renamed from: a */
    private float m80175a(float f, float f2) {
        return Math.abs(f2) > Math.abs(f) ? f2 : f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public Bundle m80179a(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putInt("__SENSOR_INFO_TYPE__", 0);
        bundle.putString("__SENSOR_UN_RECEIVE__", str2);
        bundle.putString("__SENSOR_UN_SUPPORT_LIST__", str);
        return bundle;
    }

    /* JADX INFO: renamed from: a */
    private void m80180a(SensorEvent sensorEvent) {
        Bundle bundleM80182b;
        d dVar;
        this.f72968l = System.currentTimeMillis();
        if (sensorEvent.sensor.getType() == 1) {
            this.f72956S = true;
            float[] fArr = sensorEvent.values;
            this.f72941D = fArr[0];
            this.f72942E = fArr[1];
            this.f72943F = fArr[2];
            float fAbs = Math.abs((float) (Math.sqrt(((r0 * r0) + (r4 * r4)) + (r15 * r15)) - 9.81d));
            this.f72938A = m80175a(this.f72938A, this.f72941D);
            this.f72939B = m80175a(this.f72939B, this.f72942E);
            this.f72940C = m80175a(this.f72940C, this.f72943F);
            if (fAbs <= this.f72969m) {
                return;
            }
            this.f72978v = true;
            this.f72975s = System.currentTimeMillis();
            if (!this.f72966j) {
                C23329t.m80217b("ShakeSensor ", "shake trigger： " + fAbs + " server load value ： " + this.f72969m);
                if (this.f72971o == null) {
                    return;
                }
            } else {
                if (!this.f72965i) {
                    return;
                }
                long jMax = 0;
                for (c cVar : this.f72976t) {
                    if (cVar != null) {
                        jMax = Math.max(jMax, cVar.m80202b());
                    }
                }
                if (this.f72975s - jMax >= this.f72980x) {
                    return;
                }
                C23329t.m80217b("ShakeSensor ", "shake trigger： " + fAbs + " server load value ： " + this.f72969m);
                if (this.f72971o == null) {
                    return;
                }
            }
            Bundle bundleM80182b2 = m80182b();
            m80190e();
            this.f72979w = Math.round(fAbs * 100.0f) / 100.0f;
            this.f72971o.mo80144a(bundleM80182b2);
        } else {
            if (sensorEvent.sensor.getType() != 4) {
                return;
            }
            float f = this.f72962f;
            if (f == 0.0f && this.f72963g == 0.0f && this.f72964h == 0.0f) {
                if (this.f72946I) {
                    this.f72946I = false;
                    return;
                }
                int i = 0;
                while (true) {
                    c[] cVarArr = this.f72976t;
                    if (i >= cVarArr.length) {
                        float[] fArr2 = sensorEvent.values;
                        this.f72962f = fArr2[0];
                        this.f72963g = fArr2[1];
                        this.f72964h = fArr2[2];
                        this.f72977u = sensorEvent.timestamp;
                        this.f72982z = System.currentTimeMillis();
                        return;
                    }
                    cVarArr[i] = new c(this.f72973q.length, sensorEvent.values[i]);
                    i++;
                }
            } else {
                if (Math.abs(sensorEvent.values[0] - f) > 180.0f) {
                    Math.abs(sensorEvent.values[0] - this.f72962f);
                }
                Math.abs(this.f72964h - sensorEvent.values[2]);
                this.f72957T = true;
                this.f72976t[0].m80200a((sensorEvent.timestamp - this.f72977u) * 1.0E-9f, sensorEvent.values[0]);
                this.f72976t[1].m80200a((sensorEvent.timestamp - this.f72977u) * 1.0E-9f, sensorEvent.values[1]);
                this.f72976t[2].m80200a((sensorEvent.timestamp - this.f72977u) * 1.0E-9f, sensorEvent.values[2]);
                if (C23329t.m80214a()) {
                    C23329t.m80217b("ShakeSensor111 ", String.format("event=%s,;Azimuth=%.2f,;Pitch=%.2f,;Roll=%.2f", Integer.valueOf(sensorEvent.sensor.getType()), Float.valueOf(sensorEvent.values[0]), Float.valueOf(sensorEvent.values[1]), Float.valueOf(sensorEvent.values[2])));
                    C23329t.m80217b("ShakeSensor222 ", "event=" + sensorEvent.sensor.getType() + ";x=" + (sensorEvent.values[0] - this.f72962f) + ";y=" + sensorEvent.values[1] + ";z=" + (this.f72964h - sensorEvent.values[2]));
                    StringBuilder sb = new StringBuilder();
                    sb.append("event=");
                    sb.append(this.f72976t[0].m80206f());
                    sb.append(";dir=");
                    sb.append(Arrays.toString(this.f72976t[0].m80201a()));
                    sb.append(";time=");
                    sb.append(Arrays.toString(this.f72976t[0].m80205e()));
                    C23329t.m80217b("ShakeSensor333 ", sb.toString());
                    C23329t.m80217b("ShakeSensor444 ", "event=" + this.f72976t[2].m80206f() + ";dir=" + Arrays.toString(this.f72976t[2].m80201a()) + ";time=" + Arrays.toString(this.f72976t[2].m80205e()));
                    Float fValueOf = Float.valueOf(((float) (sensorEvent.timestamp - this.f72977u)) * 1.0E-9f);
                    float f2 = this.f72947J + (sensorEvent.values[0] * ((float) (sensorEvent.timestamp - this.f72977u)) * 1.0E-9f);
                    this.f72947J = f2;
                    Double dValueOf = Double.valueOf(Math.toDegrees((double) f2));
                    float f3 = this.f72948K + (sensorEvent.values[1] * ((float) (sensorEvent.timestamp - this.f72977u)) * 1.0E-9f);
                    this.f72948K = f3;
                    Double dValueOf2 = Double.valueOf(Math.toDegrees((double) f3));
                    float f4 = this.f72949L + (sensorEvent.values[2] * (sensorEvent.timestamp - this.f72977u) * 1.0E-9f);
                    this.f72949L = f4;
                    C23329t.m80217b("ShakeSensor555 ", String.format("event=%s,;Azimuth=%.2f,;Pitch=%.2f,;Roll=%.2f", fValueOf, dValueOf, dValueOf2, Double.valueOf(Math.toDegrees(f4))));
                    C23329t.m80217b("ShakeSensor666 ", "yv=" + m80181a(this.f72976t[1], this.f72975s) + " ;zv=" + m80181a(this.f72976t[1], this.f72975s));
                    C23329t.m80217b("ShakeSensor777 ", "rrX=" + this.f72976t[0].m80204d() + " ;rrY=" + this.f72976t[1].m80204d() + " ;rrZ=" + this.f72976t[2].m80204d());
                }
                this.f72977u = sensorEvent.timestamp;
                if (Math.abs(this.f72976t[0].m80204d()) < 5.0f && Math.abs(this.f72976t[1].m80204d()) < 5.0f && Math.abs(this.f72976t[2].m80204d()) < 5.0f) {
                    this.f72982z = System.currentTimeMillis();
                }
                if (!this.f72976t[1].m80206f() && !this.f72976t[2].m80206f()) {
                    return;
                }
                this.f72965i = true;
                if (!this.f72967k) {
                    bundleM80182b = m80182b();
                    m80190e();
                    dVar = this.f72971o;
                    if (dVar == null) {
                        return;
                    }
                } else {
                    if (!m80181a(this.f72976t[1], this.f72975s) && !m80181a(this.f72976t[2], this.f72975s)) {
                        return;
                    }
                    bundleM80182b = m80182b();
                    m80190e();
                    dVar = this.f72971o;
                    if (dVar == null) {
                        return;
                    }
                }
                dVar.mo80144a(bundleM80182b);
            }
        }
        this.f72971o.mo80143a(this.f72979w, (float) this.f72969m);
    }

    /* JADX INFO: renamed from: a */
    private boolean m80181a(c cVar, long j) {
        try {
            if (cVar.m80206f()) {
                return Math.abs(j - cVar.m80202b()) < ((long) this.f72980x);
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    private Bundle m80182b() {
        Bundle bundle = new Bundle();
        bundle.putInt("__SENSOR_INFO_TYPE__", 1);
        if (this.f72976t[1].m80206f()) {
            bundle.putInt("__UBIX_TURN_TARGET__", 1);
        } else {
            bundle.putInt("__UBIX_TURN_TARGET__", 2);
        }
        bundle.putFloat("__UBIX_ACC_X__", this.f72941D);
        bundle.putFloat("__UBIX_ACC_Y__", this.f72942E);
        bundle.putFloat("__UBIX_ACC_Z__", this.f72943F);
        bundle.putFloat("__X_MAX_ACC__", this.f72938A);
        bundle.putFloat("__Y_MAX_ACC__", this.f72939B);
        bundle.putFloat("__Z_MAX_ACC__", this.f72940C);
        bundle.putLong("__TURN_TIME__", System.currentTimeMillis() - this.f72982z);
        bundle.putFloat("__TURN_X__", this.f72976t[0].m80203c());
        bundle.putFloat("__TURN_Y__", this.f72976t[1].m80203c());
        bundle.putFloat("__TURN_Z__", this.f72976t[2].m80203c());
        return bundle;
    }

    /* JADX INFO: renamed from: b */
    private void m80183b(SensorEvent sensorEvent) {
        this.f72968l = System.currentTimeMillis();
        if (sensorEvent.sensor.getType() == 1) {
            this.f72956S = true;
            float[] fArr = sensorEvent.values;
            this.f72941D = fArr[0];
            this.f72942E = fArr[1];
            this.f72943F = fArr[2];
            float fAbs = Math.abs((float) (Math.sqrt(((r0 * r0) + (r2 * r2)) + (r15 * r15)) - 9.81d));
            this.f72938A = m80175a(this.f72938A, this.f72941D);
            this.f72939B = m80175a(this.f72939B, this.f72942E);
            this.f72940C = m80175a(this.f72940C, this.f72943F);
            if (fAbs > this.f72969m) {
                if (!this.f72966j || this.f72965i) {
                    C23329t.m80217b("ShakeSensor ", "shake trigger： " + fAbs + " server load value ： " + this.f72969m);
                    if (this.f72971o != null) {
                        Bundle bundleM80185c = m80185c();
                        m80190e();
                        this.f72971o.mo80144a(bundleM80185c);
                        this.f72971o.mo80143a(Math.round(fAbs * 100.0f) / 100.0f, (float) this.f72969m);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (sensorEvent.sensor.getType() == 3) {
            float f = this.f72962f;
            if (f == 0.0f && this.f72963g == 0.0f && this.f72964h == 0.0f) {
                if (this.f72946I) {
                    this.f72946I = false;
                    return;
                }
                float[] fArr2 = sensorEvent.values;
                this.f72962f = fArr2[0];
                this.f72963g = fArr2[1];
                this.f72964h = fArr2[2];
                this.f72982z = System.currentTimeMillis();
                return;
            }
            this.f72957T = true;
            float fAbs2 = Math.abs(sensorEvent.values[0] - f);
            this.f72950M = fAbs2;
            if (fAbs2 > 180.0f) {
                this.f72950M = 360.0f - Math.abs(sensorEvent.values[0] - this.f72962f);
            }
            this.f72952O = Math.abs(this.f72964h - sensorEvent.values[2]);
            this.f72951N = Math.abs(this.f72963g - sensorEvent.values[1]);
            if (C23329t.m80214a()) {
                C23329t.m80217b("ShakeSensor111 ", "event=" + sensorEvent.sensor.getType() + ";x=" + sensorEvent.values[1] + ";y=" + sensorEvent.values[2] + ";z=" + (Math.abs(Math.abs(sensorEvent.values[0]) - 180.0f) - Math.abs(Math.abs(this.f72962f) - 180.0f)));
                C23329t.m80217b("ShakeSensor222 ", "event=" + sensorEvent.sensor.getType() + ";x=" + ((sensorEvent.values[0] - 180.0f) - (this.f72962f - 180.0f)) + ";y=" + (sensorEvent.values[1] - this.f72963g) + ";z=" + (sensorEvent.values[2] - this.f72964h));
                C23329t.m80217b("ShakeSensor333 ", "event=" + sensorEvent.sensor.getType() + ";x=" + ((sensorEvent.values[1] - this.f72963g) * (-1.0f)) + ";y=" + ((sensorEvent.values[2] - this.f72964h) * (-1.0f)) + ";z=" + (((sensorEvent.values[0] - 180.0f) - (this.f72962f - 180.0f)) * (-1.0f)));
                StringBuilder sb = new StringBuilder();
                sb.append("event=");
                sb.append(sensorEvent.sensor.getType());
                sb.append(";x=");
                sb.append(sensorEvent.values[1]);
                sb.append(";y=");
                sb.append(sensorEvent.values[2]);
                sb.append(";z=");
                sb.append(this.f72950M * (sensorEvent.values[0] - this.f72962f > 0.0f ? 1 : -1));
                C23329t.m80217b("ShakeSensor444 ", sb.toString());
                C23329t.m80217b("ShakeSensor555 ", "event=" + sensorEvent.sensor.getType() + ";x=" + sensorEvent.values[1] + ";y=" + sensorEvent.values[2] + ";z=" + sensorEvent.values[0]);
                C23329t.m80217b("ShakeSensor666 ", "event=" + sensorEvent.sensor.getType() + ";x=" + sensorEvent.values[0] + ";y=" + sensorEvent.values[2] + ";z=" + sensorEvent.values[1]);
            }
            if (this.f72950M < 5.0f && this.f72951N < 5.0f && this.f72952O < 5.0f) {
                this.f72982z = System.currentTimeMillis();
            }
            float f2 = this.f72950M;
            float f3 = this.f72970n;
            if (f2 <= f3 && this.f72952O <= f3) {
                this.f72965i = false;
                return;
            }
            float[] fArr3 = sensorEvent.values;
            this.f72953P = (fArr3[1] - this.f72963g) * (-1.0f);
            this.f72954Q = (fArr3[2] - this.f72964h) * (-1.0f);
            this.f72955R = f2 * (fArr3[0] - this.f72962f > 0.0f ? 1 : -1);
            this.f72965i = true;
        }
    }

    /* JADX INFO: renamed from: c */
    private Bundle m80185c() {
        Bundle bundle = new Bundle();
        bundle.putInt("__SENSOR_INFO_TYPE__", 1);
        bundle.putInt("__UBIX_TURN_TARGET__", this.f72950M > ((float) this.f72970n) ? 0 : 2);
        bundle.putLong("__TURN_TIME__", System.currentTimeMillis() - this.f72982z);
        bundle.putFloat("__TURN_X__", this.f72953P);
        bundle.putFloat("__TURN_Y__", this.f72954Q);
        bundle.putFloat("__TURN_Z__", this.f72955R);
        bundle.putFloat("__X_MAX_ACC__", this.f72938A);
        bundle.putFloat("__Y_MAX_ACC__", this.f72939B);
        bundle.putFloat("__Z_MAX_ACC__", this.f72940C);
        bundle.putFloat("__UBIX_ACC_X__", this.f72941D);
        bundle.putFloat("__UBIX_ACC_Y__", this.f72942E);
        bundle.putFloat("__UBIX_ACC_Z__", this.f72943F);
        bundle.putFloat("__TURN_INIT_X__", this.f72962f);
        bundle.putFloat("__TURN_INIT_Y__", this.f72963g);
        bundle.putFloat("__TURN_INIT_Z__", this.f72964h);
        return bundle;
    }

    /* JADX INFO: renamed from: d */
    private void m80188d() {
        String string;
        StringBuilder sb;
        try {
            if (this.f72960d == null || this.f72959c == null) {
                SensorManager sensorManager = (SensorManager) this.f72958b.getSystemService(o0O0o.o00OoO0o);
                this.f72959c = sensorManager;
                int i = this.f72974r ? 4 : 3;
                List<Sensor> sensorList = sensorManager.getSensorList(1);
                if (sensorList == null || sensorList.isEmpty()) {
                    this.f72967k = false;
                    string = "1";
                } else {
                    this.f72960d = this.f72959c.getDefaultSensor(1);
                    string = "";
                }
                List<Sensor> sensorList2 = this.f72959c.getSensorList(i);
                if (sensorList2 == null || sensorList2.isEmpty()) {
                    if (string.isEmpty()) {
                        sb = new StringBuilder();
                        sb.append(i);
                        sb.append("");
                    } else {
                        sb = new StringBuilder();
                        sb.append(string);
                        sb.append(SymbolExpUtil.SYMBOL_COMMA);
                        sb.append(i);
                    }
                    string = sb.toString();
                    double d2 = this.f72981y;
                    if (d2 <= 0.0d) {
                        this.f72969m = 1.0d;
                    } else {
                        this.f72969m = d2;
                    }
                    this.f72966j = false;
                } else {
                    this.f72961e = this.f72959c.getDefaultSensor(i);
                }
                this.f72968l = System.currentTimeMillis();
            } else {
                string = "";
            }
            if (this.f72960d != null) {
                C23329t.m80216b("reg shakeSensor " + this.f72959c.registerListener(this, this.f72960d, 1));
            }
            if (this.f72961e != null) {
                C23329t.m80216b("reg rotateSensor " + this.f72959c.registerListener(this, this.f72961e, 1));
            }
            try {
                if (!this.f72967k && !this.f72966j) {
                    Bundle bundleM80179a = m80179a(string, "");
                    d dVar = this.f72971o;
                    if (dVar != null) {
                        dVar.mo80144a(bundleM80179a);
                        return;
                    }
                    return;
                }
                if (this.f72945H) {
                    return;
                }
                this.f72945H = true;
                ScheduledExecutorService scheduledExecutorService = f72937a;
                if (scheduledExecutorService == null || scheduledExecutorService.isTerminated()) {
                    f72937a = Executors.newScheduledThreadPool(5);
                }
                b bVar = new b(string);
                this.f72944G = bVar;
                f72937a.schedule(bVar, 1L, TimeUnit.SECONDS);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: e */
    private void m80190e() {
        this.f72955R = 0.0f;
        this.f72954Q = 0.0f;
        this.f72953P = 0.0f;
        this.f72952O = 0.0f;
        this.f72951N = 0.0f;
        this.f72950M = 0.0f;
        this.f72964h = 0.0f;
        this.f72963g = 0.0f;
        this.f72962f = 0.0f;
        this.f72940C = 0.0f;
        this.f72939B = 0.0f;
        this.f72938A = 0.0f;
        this.f72965i = false;
    }

    /* JADX INFO: renamed from: a */
    public void m80191a() {
    }

    /* JADX INFO: renamed from: a */
    public void m80192a(ImageView imageView) {
        if (imageView == null) {
            return;
        }
        try {
            if (this.f72972p != null) {
                return;
            }
            imageView.post(new a(imageView));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m80193a(d dVar) {
        this.f72971o = dVar;
        m80188d();
    }

    /* JADX INFO: renamed from: f */
    public void m80194f() {
        try {
            synchronized (this) {
                try {
                    SensorManager sensorManager = this.f72959c;
                    if (sensorManager != null) {
                        Sensor sensor = this.f72960d;
                        if (sensor != null) {
                            sensorManager.unregisterListener(this, sensor);
                            this.f72960d = null;
                        }
                        Sensor sensor2 = this.f72961e;
                        if (sensor2 != null) {
                            this.f72959c.unregisterListener(this, sensor2);
                            this.f72961e = null;
                        }
                        this.f72959c = null;
                        m80190e();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Exception unused) {
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        try {
            if (this.f72974r) {
                m80180a(sensorEvent);
            } else {
                m80183b(sensorEvent);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
