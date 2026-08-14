package com.byazt.p644rz;

import android.content.Context;
import android.content.SharedPreferences;
import android.location.Address;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.amap.api.services.district.DistrictSearchQuery;
import com.anythink.core.common.p117d.C4559i;
import com.byazt.p403ha.C8097dt;
import com.byazt.p505ln.C8806c;
import com.byazt.p505ln.C8826qa;
import com.byazt.p545nl.C9151a;
import com.byazt.p573ou.C9370t;
import com.byazt.p573ou.C9372w;
import com.byazt.p610qo.C9619dt;
import com.byazt.p634rp.InterfaceC9804fj;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p682tq.AbstractC10149vf;
import com.byazt.p691tz.ThreadFactoryC10187y;
import com.byazt.p720vi.AbstractC10337dt;
import com.byazt.p720vi.C10339t;
import com.byazt.p809zf.C11065a;
import com.byazt.p809zf.C11066vf;
import com.kuaishou.weapon.p887p0.C12930bg;
import com.ubixnow.ooooo.oO00OOOo;
import java.io.IOException;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.rz.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 150, 16})
public class C9860vf implements InterfaceC9804fj.vf {

    /* JADX INFO: renamed from: g */
    public static ThreadPoolExecutor f44290g;

    /* JADX INFO: renamed from: y */
    public static boolean f44291y;

    /* JADX INFO: renamed from: a */
    public final boolean f44292a;

    /* JADX INFO: renamed from: h */
    public int f44295h;

    /* JADX INFO: renamed from: ju */
    public C11066vf f44297ju;

    /* JADX INFO: renamed from: z */
    public final Context f44303z;

    /* JADX INFO: renamed from: t */
    public volatile boolean f44300t = false;

    /* JADX INFO: renamed from: dt */
    public boolean f44293dt = true;

    /* JADX INFO: renamed from: i */
    public boolean f44296i = false;

    /* JADX INFO: renamed from: w */
    public long f44302w = 0;

    /* JADX INFO: renamed from: mj */
    public long f44299mj = 0;

    /* JADX INFO: renamed from: fo */
    public AtomicBoolean f44294fo = new AtomicBoolean(false);

    /* JADX INFO: renamed from: l */
    public volatile boolean f44298l = false;

    /* JADX INFO: renamed from: vf */
    public final Handler f44301vf = ((InterfaceC9804fj) C9619dt.getService("thread_service")).getIOHandler();

    public C9860vf(Context context, int i) {
        this.f44303z = context;
        this.f44292a = C8806c.m40980vf(context);
        this.f44295h = i;
    }

    /* JADX INFO: renamed from: vf */
    public void m47410vf() {
        m47411vf(false);
    }

    /* JADX INFO: renamed from: vf */
    public synchronized void m47411vf(boolean z) {
        if (this.f44292a) {
            m47391dt(z);
            return;
        }
        if (this.f44302w <= 0) {
            try {
                m47393mj().execute(new Runnable() { // from class: com.byazt.rz.vf.1
                    @Override // java.lang.Runnable
                    public void run() {
                        C9860vf.this.m47405a();
                    }
                });
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m47390a(boolean z) {
        f44291y = z;
    }

    public Context getContext() {
        return this.f44303z;
    }

    /* JADX INFO: renamed from: vf */
    public static void m47398vf(Context context, int i) {
        C9860vf c9860vfM47386vf;
        if (f44291y && (c9860vfM47386vf = C9858mj.m47384vf().m47386vf(i, context)) != null) {
            if (C8806c.m40980vf(context)) {
                c9860vfM47386vf.m47411vf(true);
            } else {
                c9860vfM47386vf.m47410vf();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m47405a() {
        if (System.currentTimeMillis() - this.f44302w > C12930bg.f54279s) {
            this.f44302w = System.currentTimeMillis();
            try {
                if (C9858mj.m47384vf().m47385vf(this.f44295h).m47383y() != null) {
                    C9858mj.m47384vf().m47385vf(this.f44295h).m47383y().m47354a();
                }
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: dt */
    private void m47391dt(boolean z) {
        if (this.f44296i) {
            return;
        }
        if (this.f44293dt) {
            this.f44293dt = false;
            this.f44302w = 0L;
            this.f44299mj = 0L;
        }
        long j = z ? 360000L : 43200000L;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f44302w > j) {
            if (jCurrentTimeMillis - this.f44299mj > C4559i.l.f11441c || !this.f44298l) {
                m47409t();
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public boolean m47409t() {
        C9370t.m44279a("TNCManager", "doRefresh: updating state " + this.f44294fo.get());
        m47393mj().execute(new Runnable() { // from class: com.byazt.rz.vf.2
            @Override // java.lang.Runnable
            public void run() {
                boolean zM44286vf = C9372w.m44286vf(C9860vf.this.f44303z);
                if (zM44286vf) {
                    C9860vf.this.f44299mj = System.currentTimeMillis();
                    if (!C9860vf.this.f44294fo.compareAndSet(false, true)) {
                        C9370t.m44279a("TNCManager", "doRefresh, already running");
                    } else {
                        C9860vf.this.m47408t(zM44286vf);
                    }
                }
            }
        });
        return true;
    }

    @Override // com.byazt.p634rp.InterfaceC9804fj.vf
    public void handleMsg(Message message) {
        int i = message.what;
        if (i == 101) {
            this.f44296i = false;
            this.f44302w = System.currentTimeMillis();
            C9370t.m44279a("TNCManager", "doRefresh, succ");
            if (this.f44293dt) {
                m47410vf();
            }
            this.f44294fo.set(false);
            return;
        }
        if (i != 102) {
            return;
        }
        this.f44296i = false;
        if (this.f44293dt) {
            m47410vf();
        }
        C9370t.m44279a("TNCManager", "doRefresh, error");
        this.f44294fo.set(false);
    }

    /* JADX INFO: renamed from: dt */
    public synchronized void m47406dt() {
        if (this.f44298l) {
            return;
        }
        this.f44298l = true;
        long j = C9151a.m42942a(this.f44303z, "ss_app_config", 0).getLong("last_refresh_time", 0L);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (j > jCurrentTimeMillis) {
            j = jCurrentTimeMillis;
        }
        this.f44302w = j;
        try {
            if (C9858mj.m47384vf().m47385vf(this.f44295h).m47383y() != null) {
                C9858mj.m47384vf().m47385vf(this.f44295h).m47383y().m47356vf();
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: i */
    public void m47407i() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        try {
            if (this.f44292a) {
                m47406dt();
            } else {
                m47405a();
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: t */
    public void m47408t(boolean z) {
        C9370t.m44279a("TNCManager", "doRefresh, actual request");
        m47406dt();
        this.f44296i = true;
        if (!z) {
            this.f44301vf.sendEmptyMessage(102);
            return;
        }
        try {
            m47404y();
        } catch (Exception unused) {
            this.f44294fo.set(false);
        }
    }

    /* JADX INFO: renamed from: w */
    public String[] m47412w() {
        String[] strArrMo42512w = C9858mj.m47384vf().m47385vf(this.f44295h).m47371dt() != null ? C9858mj.m47384vf().m47385vf(this.f44295h).m47371dt().mo42512w() : null;
        return (strArrMo42512w == null || strArrMo42512w.length <= 0) ? new String[0] : strArrMo42512w;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public boolean m47403vf(Object obj) throws Exception {
        JSONObject jSONObject;
        if (obj instanceof String) {
            String str = (String) obj;
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            jSONObject = new JSONObject(str);
            if (!"success".equals(jSONObject.getString("message"))) {
                return false;
            }
        } else {
            jSONObject = obj instanceof JSONObject ? (JSONObject) obj : null;
        }
        if (jSONObject == null) {
            return false;
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject("data");
        synchronized (this) {
            SharedPreferences.Editor editorEdit = C9151a.m42942a(this.f44303z, "ss_app_config", 0).edit();
            editorEdit.putLong("last_refresh_time", System.currentTimeMillis());
            editorEdit.apply();
        }
        if (C9858mj.m47384vf().m47385vf(this.f44295h).m47383y() == null) {
            return true;
        }
        C9858mj.m47384vf().m47385vf(this.f44295h).m47383y().m47357vf(jSONObject2);
        return true;
    }

    /* JADX INFO: renamed from: y */
    private boolean m47404y() {
        String[] strArrM47412w = m47412w();
        if (strArrM47412w != null && strArrM47412w.length != 0) {
            m47397vf(0);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m47397vf(final int i) {
        String[] strArrM47412w = m47412w();
        if (strArrM47412w == null || strArrM47412w.length <= i) {
            m47388a(102);
            return;
        }
        String str = strArrM47412w[i];
        if (TextUtils.isEmpty(str)) {
            m47388a(102);
            return;
        }
        try {
            String strM47396vf = m47396vf(str);
            if (TextUtils.isEmpty(strM47396vf)) {
                m47388a(102);
                return;
            }
            C10339t c10339tM53994t = m47392g().m53994t();
            c10339tM53994t.m50510vf(strM47396vf);
            m47400vf(c10339tM53994t);
            c10339tM53994t.m50524vf(new AbstractC10149vf() { // from class: com.byazt.rz.vf.3
                @Override // com.byazt.p682tq.AbstractC10149vf
                /* JADX INFO: renamed from: vf */
                public void mo28623vf(AbstractC10337dt abstractC10337dt, C11065a c11065a) {
                    JSONObject jSONObject;
                    if (c11065a == null || !c11065a.m53977g()) {
                        C9860vf.this.m47397vf(i + 1);
                        return;
                    }
                    String string = null;
                    try {
                        jSONObject = new JSONObject(c11065a.m53978i());
                    } catch (Exception unused) {
                        jSONObject = null;
                    }
                    if (jSONObject == null) {
                        C9860vf.this.m47397vf(i + 1);
                        return;
                    }
                    try {
                        string = jSONObject.getString("message");
                    } catch (Exception unused2) {
                    }
                    if (!"success".equals(string)) {
                        C9860vf.this.m47397vf(i + 1);
                        return;
                    }
                    try {
                        if (C9860vf.this.m47403vf(jSONObject)) {
                            C9860vf.this.m47388a(101);
                        } else {
                            C9860vf.this.m47397vf(i + 1);
                        }
                    } catch (Exception unused3) {
                    }
                }

                @Override // com.byazt.p682tq.AbstractC10149vf
                /* JADX INFO: renamed from: vf */
                public void mo28624vf(AbstractC10337dt abstractC10337dt, IOException iOException) {
                    C9860vf.this.m47397vf(i + 1);
                }
            });
        } catch (Throwable th) {
            C9370t.m44279a("AppConfig", "try app config exception: ".concat(String.valueOf(th)));
        }
    }

    /* JADX INFO: renamed from: g */
    private C11066vf m47392g() {
        if (this.f44297ju == null) {
            C11066vf.vf vfVar = new C11066vf.vf();
            TimeUnit timeUnit = TimeUnit.SECONDS;
            this.f44297ju = vfVar.m54005vf(10L, timeUnit).m54003a(10L, timeUnit).m54004t(10L, timeUnit).m54009vf();
        }
        return this.f44297ju;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m47388a(int i) {
        Handler handler = this.f44301vf;
        if (handler != null) {
            handler.sendEmptyMessage(i);
        }
    }

    /* JADX INFO: renamed from: vf */
    private String m47396vf(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return "https://" + str + "/get_domains/v4/";
    }

    /* JADX INFO: renamed from: vf */
    private void m47400vf(C10339t c10339t) {
        if (c10339t == null) {
            return;
        }
        Address addressMo42509vf = C9858mj.m47384vf().m47385vf(this.f44295h).m47371dt() != null ? C9858mj.m47384vf().m47385vf(this.f44295h).m47371dt().mo42509vf(this.f44303z) : null;
        if (addressMo42509vf != null && addressMo42509vf.hasLatitude() && addressMo42509vf.hasLongitude()) {
            StringBuilder sb = new StringBuilder();
            sb.append(addressMo42509vf.getLatitude());
            c10339t.m50525vf("latitude", sb.toString());
            StringBuilder sb2 = new StringBuilder();
            sb2.append(addressMo42509vf.getLongitude());
            c10339t.m50525vf("longitude", sb2.toString());
            String locality = addressMo42509vf.getLocality();
            if (!TextUtils.isEmpty(locality)) {
                c10339t.m50525vf(DistrictSearchQuery.KEYWORDS_CITY, Uri.encode(locality));
            }
        }
        if (this.f44300t) {
            c10339t.m50525vf("force", "1");
        }
        try {
            c10339t.m50525vf("abi", Build.SUPPORTED_ABIS[0]);
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
        if (C9858mj.m47384vf().m47385vf(this.f44295h).m47371dt() != null) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(C9858mj.m47384vf().m47385vf(this.f44295h).m47371dt().mo42508vf());
            c10339t.m50525vf(oO00OOOo.OooO0OO, sb3.toString());
            c10339t.m50525vf("device_platform", C9858mj.m47384vf().m47385vf(this.f44295h).m47371dt().mo42507t());
            c10339t.m50525vf("channel", C9858mj.m47384vf().m47385vf(this.f44295h).m47371dt().mo42504a());
            StringBuilder sb4 = new StringBuilder();
            sb4.append(C9858mj.m47384vf().m47385vf(this.f44295h).m47371dt().mo42505dt());
            c10339t.m50525vf("version_code", sb4.toString());
            c10339t.m50525vf("custom_info_1", C9858mj.m47384vf().m47385vf(this.f44295h).m47371dt().mo42506i());
        }
    }

    /* JADX INFO: renamed from: mj */
    public static ThreadPoolExecutor m47393mj() {
        if (f44290g == null) {
            synchronized (C9860vf.class) {
                try {
                    if (f44290g == null) {
                        C8097dt c8097dt = new C8097dt(2, 2, 20L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC10187y("tnc/AppConfig"));
                        f44290g = c8097dt;
                        c8097dt.allowCoreThreadTimeOut(true);
                    }
                } finally {
                }
            }
        }
        return f44290g;
    }

    /* JADX INFO: renamed from: vf */
    public static void m47401vf(ThreadPoolExecutor threadPoolExecutor) {
        f44290g = threadPoolExecutor;
    }
}
