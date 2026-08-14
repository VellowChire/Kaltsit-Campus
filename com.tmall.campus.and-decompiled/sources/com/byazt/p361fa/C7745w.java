package com.byazt.p361fa;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.p505ln.C8811fo;
import com.byazt.p505ln.C8826qa;
import com.byazt.p545nl.C9151a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p691tz.C10182i;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.fa.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 764, 80})
public class C7745w {

    /* JADX INFO: renamed from: vf */
    public static volatile C7745w f33020vf;

    /* JADX INFO: renamed from: dt */
    public Context f33022dt;

    /* JADX INFO: renamed from: i */
    public InterfaceC7743t f33023i;

    /* JADX INFO: renamed from: w */
    public InterfaceC7738a f33026w;

    /* JADX INFO: renamed from: mj */
    public int f33024mj = 30;

    /* JADX INFO: renamed from: y */
    public boolean f33027y = false;

    /* JADX INFO: renamed from: a */
    public final Map<String, List<WeakReference<InterfaceC7742mj>>> f33021a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: t */
    public final Map<String, C7741i> f33025t = new ConcurrentHashMap();

    private C7745w() {
    }

    /* JADX INFO: renamed from: vf */
    public static C7745w m33854vf() {
        if (f33020vf == null) {
            synchronized (C7745w.class) {
                try {
                    if (f33020vf == null) {
                        f33020vf = new C7745w();
                    }
                } finally {
                }
            }
        }
        return f33020vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m33868vf(Context context) {
        if (context == null || this.f33022dt != null) {
            return;
        }
        this.f33022dt = context.getApplicationContext();
        C7746y.m33877vf().m33883vf(context);
        C7746y.m33877vf().m33882vf(this.f33024mj);
        C7744vf.m33846vf().m33851vf(context);
    }

    /* JADX INFO: renamed from: vf */
    public void m33871vf(InterfaceC7743t interfaceC7743t) {
        this.f33023i = interfaceC7743t;
    }

    /* JADX INFO: renamed from: vf */
    public void m33869vf(InterfaceC7738a interfaceC7738a) {
        this.f33026w = interfaceC7738a;
    }

    /* JADX INFO: renamed from: a */
    public InterfaceC7738a m33865a() {
        return this.f33026w;
    }

    /* JADX INFO: renamed from: vf */
    public void m33867vf(int i) {
        if (this.f33024mj == i) {
            return;
        }
        this.f33024mj = i;
        C7746y.m33877vf().m33882vf(i);
    }

    /* JADX INFO: renamed from: vf */
    public void m33872vf(boolean z) {
        this.f33027y = z;
    }

    /* JADX INFO: renamed from: t */
    public boolean m33866t() {
        return this.f33027y;
    }

    /* JADX INFO: renamed from: vf */
    public void m33870vf(final C7739dt c7739dt, final InterfaceC7742mj interfaceC7742mj) {
        if (c7739dt == null || TextUtils.isEmpty(c7739dt.m33830vf())) {
            m33857vf(interfaceC7742mj, c7739dt, 1001, "Invalid zip config");
        } else if (this.f33027y) {
            m33857vf(interfaceC7742mj, c7739dt, 1001, "Zip download is disabled");
        } else {
            C10182i.m49719a(new AbstractRunnableC10183mj("") { // from class: com.byazt.fa.w.1
                @Override // java.lang.Runnable
                public void run() {
                    C7745w.this.m33853a(c7739dt, interfaceC7742mj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m33853a(C7739dt c7739dt, InterfaceC7742mj interfaceC7742mj) {
        final String strM33830vf = c7739dt.m33830vf();
        if (m33864vf(c7739dt)) {
            m33856vf(interfaceC7742mj, c7739dt);
            return;
        }
        synchronized (this) {
            try {
                List<WeakReference<InterfaceC7742mj>> list = this.f33021a.get(strM33830vf);
                if (list != null && !list.isEmpty()) {
                    list.add(new WeakReference<>(interfaceC7742mj));
                    return;
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(new WeakReference(interfaceC7742mj));
                this.f33021a.put(strM33830vf, arrayList);
                C7741i c7741i = new C7741i(this.f33022dt);
                this.f33025t.put(strM33830vf, c7741i);
                final long jCurrentTimeMillis = System.currentTimeMillis();
                c7741i.m33839vf(c7739dt, new InterfaceC7742mj() { // from class: com.byazt.fa.w.2
                    @Override // com.byazt.p361fa.InterfaceC7742mj
                    /* JADX INFO: renamed from: vf */
                    public void mo33842vf(C7739dt c7739dt2) {
                        C7745w.this.m33855vf(c7739dt2, true, System.currentTimeMillis() - jCurrentTimeMillis, 0, (String) null);
                        C7745w.this.m33863vf(strM33830vf, true, c7739dt2, 0, (String) null);
                        C7745w.this.m33862vf(strM33830vf);
                    }

                    @Override // com.byazt.p361fa.InterfaceC7742mj
                    /* JADX INFO: renamed from: vf */
                    public void mo33843vf(C7739dt c7739dt2, int i, String str) {
                        C7745w.this.m33855vf(c7739dt2, false, System.currentTimeMillis() - jCurrentTimeMillis, i, str);
                        C7745w.this.m33863vf(strM33830vf, false, c7739dt2, i, str);
                        C7745w.this.m33862vf(strM33830vf);
                    }
                });
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m33864vf(C7739dt c7739dt) {
        Context context;
        File fileM42943a;
        if (c7739dt == null || TextUtils.isEmpty(c7739dt.m33830vf()) || (context = m33854vf().f33022dt) == null || (fileM42943a = C9151a.m42943a(context)) == null) {
            return false;
        }
        String strM33874dt = C7746y.m33874dt(c7739dt.m33830vf());
        String strM33829t = c7739dt.m33829t();
        if (TextUtils.isEmpty(strM33829t)) {
            strM33829t = "img_0.png";
        }
        StringBuilder sb = new StringBuilder("tt_lottie_imgcac");
        String str = File.separator;
        sb.append(str);
        sb.append(strM33874dt);
        sb.append(str);
        sb.append(strM33829t);
        return new File(fileM42943a, sb.toString()).exists();
    }

    /* JADX INFO: renamed from: vf */
    private void m33856vf(final InterfaceC7742mj interfaceC7742mj, final C7739dt c7739dt) {
        if (interfaceC7742mj != null) {
            C8811fo.m40998a().post(new Runnable() { // from class: com.byazt.fa.w.3
                @Override // java.lang.Runnable
                public void run() {
                    interfaceC7742mj.mo33842vf(c7739dt);
                }
            });
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m33857vf(final InterfaceC7742mj interfaceC7742mj, final C7739dt c7739dt, final int i, final String str) {
        if (interfaceC7742mj != null) {
            C8811fo.m40998a().post(new Runnable() { // from class: com.byazt.fa.w.4
                @Override // java.lang.Runnable
                public void run() {
                    interfaceC7742mj.mo33843vf(c7739dt, i, str);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m33863vf(String str, boolean z, C7739dt c7739dt, int i, String str2) {
        List<WeakReference<InterfaceC7742mj>> listRemove;
        synchronized (this) {
            listRemove = this.f33021a.remove(str);
        }
        if (listRemove == null || listRemove.isEmpty()) {
            return;
        }
        Iterator<WeakReference<InterfaceC7742mj>> it = listRemove.iterator();
        while (it.hasNext()) {
            InterfaceC7742mj interfaceC7742mj = it.next().get();
            if (interfaceC7742mj != null) {
                if (z) {
                    m33856vf(interfaceC7742mj, c7739dt);
                } else {
                    m33857vf(interfaceC7742mj, c7739dt, i, str2);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m33862vf(String str) {
        this.f33025t.remove(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m33855vf(C7739dt c7739dt, boolean z, long j, int i, String str) {
        if (this.f33023i == null || c7739dt == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("success", z);
            jSONObject.put("duration_ms", j);
            jSONObject.put("url", c7739dt.m33830vf());
            if (!z) {
                jSONObject.put("error_code", i);
                jSONObject.put("error_desc", str);
            }
            this.f33023i.mo33844vf("lot_download", jSONObject);
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
    }
}
