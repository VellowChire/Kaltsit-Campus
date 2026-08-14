package com.xiaomi.push.service;

import android.content.SharedPreferences;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.C24176am;
import com.xiaomi.push.C24190b;
import com.xiaomi.push.C24217c;
import com.xiaomi.push.C24333go;
import com.xiaomi.push.C24372i;
import com.xiaomi.push.C24526t;
import com.xiaomi.push.C24532z;
import com.xiaomi.push.dt$a;
import com.xiaomi.push.du$b;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.xiaomi.push.service.bl */
/* JADX INFO: loaded from: classes8.dex */
public class C24478bl {

    /* JADX INFO: renamed from: a */
    public static C24478bl f78041a = new C24478bl();

    /* JADX INFO: renamed from: a */
    public static String f78042a;

    /* JADX INFO: renamed from: a */
    public C24176am.b f78043a;

    /* JADX INFO: renamed from: a */
    public dt$a f78044a;

    /* JADX INFO: renamed from: a */
    public List<a> f78045a = new ArrayList();

    /* JADX INFO: renamed from: com.xiaomi.push.service.bl$a */
    public static abstract class a {
        /* JADX INFO: renamed from: a */
        public void mo86158a(dt$a dt_a) {
        }

        /* JADX INFO: renamed from: a */
        public void mo85099a(du$b du_b) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static C24478bl m86182a() {
        return f78041a;
    }

    /* JADX INFO: renamed from: a */
    public static synchronized String m86183a() {
        try {
            if (f78042a == null) {
                SharedPreferences sharedPreferences = C24526t.m86351a().getSharedPreferences("XMPushServiceConfig", 0);
                String string = sharedPreferences.getString("DeviceUUID", null);
                f78042a = string;
                if (string == null) {
                    String strM85420a = C24372i.m85420a(C24526t.m86351a(), false);
                    f78042a = strM85420a;
                    if (strM85420a != null) {
                        sharedPreferences.edit().putString("DeviceUUID", f78042a).commit();
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return f78042a;
    }

    /* JADX INFO: renamed from: a */
    public int m86186a() throws Throwable {
        m86191b();
        dt$a dt_a = this.f78044a;
        if (dt_a != null) {
            return dt_a.m84474c();
        }
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public dt$a m86187a() throws Throwable {
        m86191b();
        return this.f78044a;
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m86188a() {
        this.f78045a.clear();
    }

    /* JADX INFO: renamed from: a */
    public void m86189a(du$b du_b) {
        a[] aVarArr;
        if (du_b.m84525d() && du_b.m84524d() > m86186a()) {
            m86192c();
        }
        synchronized (this) {
            List<a> list = this.f78045a;
            aVarArr = (a[]) list.toArray(new a[list.size()]);
        }
        for (a aVar : aVarArr) {
            aVar.mo85099a(du_b);
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m86190a(a aVar) {
        this.f78045a.add(aVar);
    }

    /* JADX INFO: renamed from: b */
    public final void m86191b() throws Throwable {
        if (this.f78044a == null) {
            m86193d();
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m86192c() {
        if (this.f78043a != null) {
            return;
        }
        C24479bm c24479bm = new C24479bm(this);
        this.f78043a = c24479bm;
        C24333go.m85054a(c24479bm);
    }

    /* JADX INFO: renamed from: d */
    public final void m86193d() throws Throwable {
        BufferedInputStream bufferedInputStream;
        Throwable th;
        Exception e;
        try {
            try {
                bufferedInputStream = new BufferedInputStream(C24526t.m86351a().openFileInput("XMCloudCfg"));
                try {
                    this.f78044a = dt$a.m84461b(C24190b.m84107a(bufferedInputStream));
                    bufferedInputStream.close();
                } catch (Exception e2) {
                    e = e2;
                    AbstractC24090b.m83710a("load config failure: " + e.getMessage());
                }
            } catch (Throwable th2) {
                th = th2;
                C24532z.m86369a(bufferedInputStream);
                throw th;
            }
        } catch (Exception e3) {
            bufferedInputStream = null;
            e = e3;
        } catch (Throwable th3) {
            bufferedInputStream = null;
            th = th3;
            C24532z.m86369a(bufferedInputStream);
            throw th;
        }
        C24532z.m86369a(bufferedInputStream);
        if (this.f78044a == null) {
            this.f78044a = new dt$a();
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m86194e() {
        try {
            if (this.f78044a != null) {
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(C24526t.m86351a().openFileOutput("XMCloudCfg", 0));
                C24217c c24217cM84247a = C24217c.m84247a(bufferedOutputStream);
                this.f78044a.mo84468a(c24217cM84247a);
                c24217cM84247a.m84258a();
                bufferedOutputStream.close();
            }
        } catch (Exception e) {
            AbstractC24090b.m83710a("save config failure: " + e.getMessage());
        }
    }
}
