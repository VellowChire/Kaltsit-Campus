package com.smartdigimkt.p1300c;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.smartdigimkt.p1338h4.InterfaceC18021b;
import com.smartdigimkt.p1440y2.C19229g;
import java.io.File;
import java.util.ArrayList;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.c.r */
/* JADX INFO: loaded from: classes6.dex */
public final class C17580r {

    /* JADX INFO: renamed from: f */
    public static volatile C17580r f65224f;

    /* JADX INFO: renamed from: a */
    public C17581s f65225a;

    /* JADX INFO: renamed from: d */
    public Context f65228d;

    /* JADX INFO: renamed from: c */
    public int f65227c = 0;

    /* JADX INFO: renamed from: e */
    public boolean f65229e = false;

    /* JADX INFO: renamed from: b */
    public final ArrayList f65226b = new ArrayList();

    /* JADX INFO: renamed from: a */
    public final void m76548a(C17579q c17579q) {
        C17581s c17581s;
        if (c17579q != null) {
            this.f65226b.add(c17579q);
        } else {
            this.f65227c--;
        }
        if (this.f65226b.size() != this.f65227c || (c17581s = this.f65225a) == null) {
            return;
        }
        ArrayList arrayList = this.f65226b;
        if (arrayList != null) {
            C17583u.m76553a(c17581s.f65230a, arrayList);
        } else {
            C17583u.m76553a(c17581s.f65230a, new ArrayList());
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m76547a() {
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (this.f65229e) {
                return;
            }
            this.f65229e = true;
            new C17573k(new C17574l(C19229g.m78213f().m78214a(), C19229g.m78213f().m78222b())).mo76528a(0, (InterfaceC18021b) new C17577o(this, jElapsedRealtime));
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m76549a(JSONObject jSONObject) {
        try {
            C17579q c17579q = new C17579q(jSONObject);
            if (TextUtils.isEmpty(c17579q.f65221f) || !C17583u.m76551a().f65232a.contains(c17579q.f65221f)) {
                c17579q = null;
            }
            if (c17579q != null && c17579q.f65222g == 2) {
                c17579q.toString();
                File fileM76524a = AbstractC17572j.m76524a(this.f65228d, c17579q.f65221f);
                if (fileM76524a != null) {
                    if (new File(fileM76524a.getAbsolutePath(), c17579q.f65216a + ".jar").exists()) {
                        c17579q.toString();
                        m76548a(c17579q);
                        return;
                    }
                    File file = new File(fileM76524a.getAbsolutePath(), c17579q.f65216a + ".tmp");
                    if (file.exists()) {
                        file.getName();
                        file.delete();
                    }
                    try {
                        if (TextUtils.isEmpty(c17579q.f65217b)) {
                            return;
                        }
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        C17576n c17576n = new C17576n(c17579q.f65217b, file, c17579q);
                        c17576n.f65210e = new C17578p(this, jElapsedRealtime);
                        c17576n.m77576b();
                        return;
                    } catch (Throwable th) {
                        th.printStackTrace();
                        return;
                    }
                }
            }
            m76548a((C17579q) null);
        } catch (Throwable unused) {
        }
    }
}
