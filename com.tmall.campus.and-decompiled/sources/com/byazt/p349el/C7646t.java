package com.byazt.p349el;

import android.app.Activity;
import android.content.Context;
import android.media.AudioManager;
import android.text.TextUtils;
import android.view.Window;
import com.byazt.efs.C7628a;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7104ox;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9420y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p686tu.C10155a;
import com.byazt.p817zn.C11136po;
import com.byazt.p817zn.C11144vf;
import com.byazt.p817zn.DeviceUtils;
import com.bytedance.pangle.annotations.ForbidWrapParam;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.el.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 950, 15})
public class C7646t {

    /* JADX INFO: renamed from: vf */
    public static final C7646t f32574vf = new C7646t();

    /* JADX INFO: renamed from: i */
    public volatile boolean f32579i;

    /* JADX INFO: renamed from: mj */
    public C7088k f32582mj;

    /* JADX INFO: renamed from: w */
    public volatile boolean f32584w;

    /* JADX INFO: renamed from: y */
    public C10155a f32585y;

    /* JADX INFO: renamed from: z */
    public volatile boolean f32586z;

    /* JADX INFO: renamed from: a */
    public float f32575a = -2.0f;

    /* JADX INFO: renamed from: t */
    public float f32583t = -2.0f;

    /* JADX INFO: renamed from: dt */
    public double f32576dt = -2.0d;

    /* JADX INFO: renamed from: g */
    public AtomicInteger f32578g = new AtomicInteger();

    /* JADX INFO: renamed from: fo */
    public AtomicInteger f32577fo = new AtomicInteger();

    /* JADX INFO: renamed from: l */
    public ConcurrentHashMap<Window, C7628a> f32581l = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: ju */
    public ConcurrentHashMap<Window, C10155a> f32580ju = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: vf */
    public static C7646t m33134vf() {
        return f32574vf;
    }

    private C7646t() {
        C11144vf c11144vfM44932t = C9420y.m44864qa().m44932t();
        if (c11144vfM44932t == null) {
            return;
        }
        c11144vfM44932t.m54659a(new C11144vf.t() { // from class: com.byazt.el.t.1
            @Override // com.byazt.p817zn.C11144vf.t, com.byazt.p817zn.C11144vf.vf
            /* JADX INFO: renamed from: vf */
            public void mo33154vf(String str, Window window) {
                super.mo33154vf(str, window);
                if (!TextUtils.isEmpty(str) && str.contains("com.byted.live.lite")) {
                    C7646t c7646t = C7646t.this;
                    c7646t.m33149vf(window, c7646t.f32582mj, C7646t.this.f32586z);
                }
            }

            @Override // com.byazt.p817zn.C11144vf.t, com.byazt.p817zn.C11144vf.vf
            /* JADX INFO: renamed from: a */
            public void mo33153a(String str, Window window) {
                super.mo33153a(str, window);
                if (!TextUtils.isEmpty(str) && str.contains("com.byted.live.lite")) {
                    C7646t c7646t = C7646t.this;
                    c7646t.m33141a(window, c7646t.f32582mj, false);
                }
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public void m33150vf(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        double dOptDouble = jSONObject.optDouble("day_factor", 0.0d);
        double dOptDouble2 = jSONObject.optDouble("week_factor", 0.0d);
        double dOptDouble3 = jSONObject.optDouble("battery_factor", 0.0d);
        this.f32576dt = AbstractC7647vf.m33156vf(((((double) (C7645a.m33125vf() ? 1 : -1)) * dOptDouble2) + (((double) (C7645a.m33124t() ? 1 : -1)) * dOptDouble) + (((double) (DeviceUtils.C11110vf.m54201a(C9390c.getContext()) >= 50.0f ? 1 : -1)) * dOptDouble3)) * jSONObject.optDouble("factor", 0.0d), jSONObject);
    }

    /* JADX INFO: renamed from: a */
    public double m33138a() {
        return this.f32576dt;
    }

    /* JADX INFO: renamed from: t */
    public boolean m33144t() {
        return this.f32579i;
    }

    /* JADX INFO: renamed from: vf */
    public void m33151vf(boolean z) {
        this.f32579i = z;
    }

    /* JADX INFO: renamed from: vf */
    public void m33146vf(float f) {
        this.f32575a = f;
    }

    /* JADX INFO: renamed from: a */
    public void m33139a(float f) {
        this.f32583t = f;
    }

    /* JADX INFO: renamed from: dt */
    public boolean m33142dt() {
        return this.f32584w;
    }

    /* JADX INFO: renamed from: i */
    public float m33143i() {
        return this.f32575a;
    }

    /* JADX INFO: renamed from: w */
    public float m33152w() {
        if (this.f32583t == -2.0f) {
            if (((AudioManager) C9390c.getContext().getSystemService("audio")) == null) {
                return 0.0f;
            }
            this.f32583t = r0.getStreamVolume(3);
        }
        return this.f32583t;
    }

    /* JADX INFO: renamed from: vf */
    public void m33148vf(Context context, C7088k c7088k, boolean z) {
        Window window = context instanceof Activity ? ((Activity) context).getWindow() : null;
        this.f32586z = z;
        m33149vf(window, c7088k, z);
    }

    /* JADX INFO: renamed from: vf */
    private void m33135vf(Window window, C7088k c7088k) {
        if (C11136po.m54578w(c7088k)) {
            this.f32582mj = c7088k;
            C7628a c7628a = new C7628a(window);
            boolean zM33160t = c7628a.m33160t(C11136po.m54586z(c7088k));
            if (window == null || !zM33160t) {
                return;
            }
            m33129g();
            this.f32581l.put(window, c7628a);
        }
    }

    /* JADX INFO: renamed from: mj */
    private void m33130mj() {
        if (C11136po.m54540t(this.f32582mj)) {
            this.f32577fo.incrementAndGet();
        }
    }

    /* JADX INFO: renamed from: y */
    private void m33137y() {
        if (this.f32577fo.get() > 0 && C11136po.m54540t(this.f32582mj)) {
            this.f32577fo.decrementAndGet();
        }
    }

    /* JADX INFO: renamed from: g */
    private void m33129g() {
        if (C11136po.m54540t(this.f32582mj)) {
            this.f32578g.incrementAndGet();
        }
    }

    /* JADX INFO: renamed from: fo */
    private void m33128fo() {
        if (this.f32578g.get() > 0 && C11136po.m54540t(this.f32582mj)) {
            this.f32578g.decrementAndGet();
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m33136vf(boolean z, C7088k c7088k, Window window) {
        if (!z && C11136po.m54507i(c7088k)) {
            this.f32582mj = c7088k;
            C10155a c10155a = new C10155a();
            this.f32585y = c10155a;
            c10155a.m49504vf(C7104ox.m28720mj(c7088k));
            this.f32585y.m49505vf(C11136po.m54543td(c7088k));
            boolean zM33160t = this.f32585y.m33160t(C11136po.m54586z(c7088k));
            if (window == null || !zM33160t) {
                return;
            }
            m33130mj();
            this.f32580ju.put(window, this.f32585y);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m33149vf(Window window, C7088k c7088k, boolean z) {
        if (window == null) {
            return;
        }
        m33135vf(window, c7088k);
        m33136vf(z, c7088k, window);
    }

    /* JADX INFO: renamed from: vf */
    private Window m33132vf(Context context) {
        if (context instanceof Activity) {
            return ((Activity) context).getWindow();
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public void m33140a(@ForbidWrapParam Context context, C7088k c7088k, boolean z) {
        m33141a(m33132vf(context), c7088k, z);
    }

    /* JADX INFO: renamed from: a */
    public void m33141a(Window window, C7088k c7088k, boolean z) {
        if (C11136po.m54578w(c7088k) && z) {
            m33126a(window, c7088k);
        }
        if (C11136po.m54507i(c7088k)) {
            m33131t(window, c7088k);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m33126a(Window window, C7088k c7088k) {
        if (window == null) {
            return;
        }
        C7628a c7628a = this.f32581l.get(window);
        if (c7628a != null) {
            boolean zM54540t = C11136po.m54540t(c7088k);
            int iM54586z = C11136po.m54586z(c7088k);
            if (zM54540t) {
                m33128fo();
                if (this.f32578g.get() != 0) {
                    return;
                }
            }
            c7628a.m33159i(iM54586z);
        }
        this.f32581l.remove(window);
    }

    /* JADX INFO: renamed from: t */
    private void m33131t(Window window, C7088k c7088k) {
        if (window == null) {
            return;
        }
        C10155a c10155a = this.f32580ju.get(window);
        if (c10155a != null) {
            int iM54586z = C11136po.m54586z(c7088k);
            if (C11136po.m54540t(c7088k)) {
                m33137y();
                if (this.f32577fo.get() != 0) {
                    return;
                }
            }
            c10155a.m33159i(iM54586z);
        }
        this.f32580ju.remove(window);
    }

    /* JADX INFO: renamed from: vf */
    public int m33145vf(int i, C7088k c7088k) {
        JSONObject jSONObjectM52322lz;
        JSONArray jSONArrayOptJSONArray;
        int i2;
        int iM54586z = C11136po.m54586z(c7088k);
        if ((iM54586z == 9 || iM54586z == 5) && (jSONObjectM52322lz = C9390c.m44357a().m52322lz()) != null) {
            int iOptInt = jSONObjectM52322lz.optInt("enable");
            double dOptDouble = jSONObjectM52322lz.optDouble("value");
            if (iOptInt == 1 && (jSONArrayOptJSONArray = jSONObjectM52322lz.optJSONArray("valid_type")) != null && jSONArrayOptJSONArray.length() != 0) {
                boolean z = false;
                for (int i3 = 0; i3 < jSONArrayOptJSONArray.length(); i3++) {
                    if (iM54586z == jSONArrayOptJSONArray.optInt(i3)) {
                        z = true;
                    }
                }
                if (z && (i2 = (int) (dOptDouble * 100.0d)) >= 0 && i2 <= 100) {
                    return i2;
                }
            }
        }
        return i;
    }

    /* JADX INFO: renamed from: vf */
    public void m33147vf(int i) {
        C10155a c10155a = this.f32585y;
        if (c10155a != null) {
            int iM49502i = c10155a.m49502i();
            if (this.f32584w) {
                return;
            }
            this.f32584w = iM49502i != i;
            return;
        }
        this.f32584w = true;
    }
}
