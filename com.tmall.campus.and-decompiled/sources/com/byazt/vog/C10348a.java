package com.byazt.vog;

import android.text.TextUtils;
import com.anythink.core.common.p117d.C4559i;
import com.byazt.p420hs.C8155a;
import com.byazt.p472jy.C8581vf;
import com.byazt.p483kk.C8653i;
import com.byazt.p505ln.C8826qa;
import com.byazt.p551nt.C9221a;
import com.byazt.p551nt.C9246vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p822zs.C11182dt;
import com.byazt.xlh.InterfaceC10749i;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.vog.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 168, 63})
public class C10348a {

    /* JADX INFO: renamed from: vf */
    public static volatile C10348a f46991vf;

    /* JADX INFO: renamed from: t */
    public int f46998t = -1;

    /* JADX INFO: renamed from: dt */
    public long f46993dt = -1;

    /* JADX INFO: renamed from: i */
    public int f46996i = -1;

    /* JADX INFO: renamed from: w */
    public int f46999w = -1;

    /* JADX INFO: renamed from: mj */
    public int f46997mj = -1;

    /* JADX INFO: renamed from: y */
    public int f47000y = -1;

    /* JADX INFO: renamed from: g */
    public int f46995g = -1;

    /* JADX INFO: renamed from: fo */
    public int f46994fo = -1;

    /* JADX INFO: renamed from: a */
    public InterfaceC10749i f46992a = C8581vf.m39678a();

    private C10348a() {
    }

    /* JADX INFO: renamed from: vf */
    public static C10348a m50529vf() {
        if (f46991vf == null) {
            synchronized (C10348a.class) {
                try {
                    if (f46991vf == null) {
                        f46991vf = new C10348a();
                    }
                } finally {
                }
            }
        }
        return f46991vf;
    }

    /* JADX INFO: renamed from: a */
    private synchronized void m50527a(JSONObject jSONObject) {
        try {
            int iOptInt = jSONObject.optInt("event_batch_size", 100);
            this.f46998t = iOptInt;
            if (iOptInt <= 0 || iOptInt > 1000) {
                this.f46998t = 100;
            }
            long jOptLong = jSONObject.optLong("event_routine_interval", C4559i.l.f11441c);
            this.f46993dt = jOptLong;
            if (jOptLong < 10000 || jOptLong > 300000) {
                this.f46993dt = C4559i.l.f11441c;
            }
            int iOptInt2 = jSONObject.optInt("dynamic_adapter_type", 0);
            this.f46996i = iOptInt2;
            if (iOptInt2 != 0 && iOptInt2 != 1) {
                this.f46996i = 0;
            }
            this.f46997mj = jSONObject.optInt("rv_start_time", 5000);
            int iOptInt3 = jSONObject.optInt("wf_dynamic_adapter_type", 0);
            this.f46999w = iOptInt3;
            if (iOptInt3 != 0 && iOptInt3 != 1) {
                this.f46999w = 0;
            }
            C11182dt.m54866vf().m54886vf(jSONObject.optInt("pre_fetch_count", 20));
            this.f47000y = jSONObject.optInt("adapter_plugin_loader_gdt", -1);
            this.f46995g = jSONObject.optInt("can_log", -1);
            this.f46994fo = jSONObject.optInt("enable_abtest_id", 0);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: g */
    private synchronized JSONObject m50528g() {
        try {
            InterfaceC10749i interfaceC10749i = this.f46992a;
            if (interfaceC10749i == null) {
                return null;
            }
            String string = interfaceC10749i.getString("app_common_config", null);
            if (TextUtils.isEmpty(string)) {
                return null;
            }
            if (!string.startsWith("[") && !string.startsWith("{")) {
                string = C9246vf.m43606a(string, C9221a.m43480vf());
            }
            if (!TextUtils.isEmpty(string)) {
                try {
                    return new JSONObject(string);
                } catch (Throwable th) {
                    C8826qa.m41139vf(th);
                    return null;
                }
            }
            return null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: vf */
    public synchronized void m50536vf(final JSONObject jSONObject) {
        if (jSONObject != null) {
            m50527a(jSONObject);
            if (C8155a.m36855a().m41511t()) {
                C8653i.m40019dt(new Runnable() { // from class: com.byazt.vog.a.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String string = jSONObject.toString();
                        if (TextUtils.isEmpty(string)) {
                            return;
                        }
                        C10348a.this.f46992a.put("app_common_config", string);
                    }
                });
            } else {
                String string = jSONObject.toString();
                if (!TextUtils.isEmpty(string)) {
                    this.f46992a.put("app_common_config", string);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized int m50531a() {
        int i = this.f46998t;
        if (i != -1) {
            return i;
        }
        JSONObject jSONObjectM50528g = m50528g();
        if (jSONObjectM50528g == null) {
            return 100;
        }
        m50527a(jSONObjectM50528g);
        return this.f46998t;
    }

    /* JADX INFO: renamed from: t */
    public synchronized long m50535t() {
        long j = this.f46993dt;
        if (j != -1) {
            return j;
        }
        JSONObject jSONObjectM50528g = m50528g();
        if (jSONObjectM50528g == null) {
            return C4559i.l.f11441c;
        }
        m50527a(jSONObjectM50528g);
        return this.f46993dt;
    }

    /* JADX INFO: renamed from: dt */
    public int m50532dt() {
        int i = this.f46996i;
        if (i != -1) {
            return i;
        }
        JSONObject jSONObjectM50528g = m50528g();
        if (jSONObjectM50528g == null) {
            return 0;
        }
        m50527a(jSONObjectM50528g);
        return this.f46996i;
    }

    /* JADX INFO: renamed from: i */
    public int m50533i() {
        int i = this.f46999w;
        if (i != -1) {
            return i;
        }
        JSONObject jSONObjectM50528g = m50528g();
        if (jSONObjectM50528g == null) {
            return 0;
        }
        m50527a(jSONObjectM50528g);
        return this.f46999w;
    }

    /* JADX INFO: renamed from: w */
    public int m50537w() {
        int i = this.f46997mj;
        if (i != -1) {
            return i;
        }
        JSONObject jSONObjectM50528g = m50528g();
        if (jSONObjectM50528g == null) {
            return 5000;
        }
        m50527a(jSONObjectM50528g);
        return this.f46997mj;
    }

    /* JADX INFO: renamed from: mj */
    public boolean m50534mj() {
        int i = this.f46995g;
        if (i != -1) {
            return i == 1;
        }
        JSONObject jSONObjectM50528g = m50528g();
        if (jSONObjectM50528g != null) {
            m50527a(jSONObjectM50528g);
            if (this.f46995g == 1) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: y */
    public int m50538y() {
        int i = this.f46994fo;
        if (i != -1) {
            return i;
        }
        JSONObject jSONObjectM50528g = m50528g();
        if (jSONObjectM50528g == null) {
            return 0;
        }
        m50527a(jSONObjectM50528g);
        return this.f46994fo;
    }
}
