package com.xiaomi.push;

import android.content.Context;
import android.content.pm.ServiceInfo;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.service.XMJobService;

/* JADX INFO: renamed from: com.xiaomi.push.er */
/* JADX INFO: loaded from: classes8.dex */
public final class C24283er {

    /* JADX INFO: renamed from: a */
    public static a f76511a;

    /* JADX INFO: renamed from: a */
    public static final String f76512a = XMJobService.class.getCanonicalName();

    /* JADX INFO: renamed from: a */
    public static int f76510a = 0;

    /* JADX INFO: renamed from: com.xiaomi.push.er$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo84767a();

        /* JADX INFO: renamed from: a */
        void mo84768a(boolean z);

        /* JADX INFO: renamed from: a */
        boolean mo84769a();
    }

    /* JADX INFO: renamed from: a */
    public static synchronized void m84762a() {
        if (f76511a == null) {
            return;
        }
        AbstractC24090b.m83717c("stop alarm.");
        f76511a.mo84767a();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0093 A[EDGE_INSN: B:49:0x0093->B:33:0x0093 BREAK  A[LOOP:0: B:11:0x002f->B:30:0x0076], SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m84763a(Context context) {
        C24284es c24284es;
        ServiceInfo[] serviceInfoArr;
        Context applicationContext = context.getApplicationContext();
        if ("com.xiaomi.xmsf".equals(applicationContext.getPackageName())) {
            c24284es = new C24284es(applicationContext);
        } else {
            int i = 0;
            try {
                serviceInfoArr = applicationContext.getPackageManager().getPackageInfo(applicationContext.getPackageName(), 4).services;
            } catch (Exception e) {
                e = e;
            }
            if (serviceInfoArr != null) {
                int length = serviceInfoArr.length;
                int i2 = 0;
                while (i < length) {
                    try {
                        ServiceInfo serviceInfo = serviceInfoArr[i];
                        if ("android.permission.BIND_JOB_SERVICE".equals(serviceInfo.permission)) {
                            String str = f76512a;
                            if (str.equals(serviceInfo.name)) {
                                i2 = 1;
                                if (i2 == 1) {
                                    break;
                                }
                            } else {
                                try {
                                    if (str.equals(C24526t.m86352a(applicationContext, serviceInfo.name).getSuperclass().getCanonicalName())) {
                                    }
                                } catch (Exception unused) {
                                }
                                if (i2 == 1) {
                                }
                            }
                        }
                        if (f76512a.equals(serviceInfo.name) && "android.permission.BIND_JOB_SERVICE".equals(serviceInfo.permission)) {
                            break;
                        } else {
                            i++;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        i = i2;
                        AbstractC24090b.m83710a("check service err : " + e.getMessage());
                        i2 = i;
                    }
                }
                if (i2 == 0) {
                    if (C24526t.m86357a(applicationContext)) {
                        throw new RuntimeException("Should export service: " + f76512a + " with permission android.permission.BIND_JOB_SERVICE in AndroidManifest.xml file");
                    }
                }
            }
            c24284es = new C24284es(applicationContext);
        }
        f76511a = c24284es;
    }

    /* JADX INFO: renamed from: a */
    public static synchronized void m84764a(Context context, int i) {
        try {
            int i2 = f76510a;
            if (!"com.xiaomi.xmsf".equals(context.getPackageName())) {
                if (i == 2) {
                    f76510a = 2;
                } else {
                    f76510a = 0;
                }
            }
            int i3 = f76510a;
            if (i2 != i3 && i3 == 2) {
                m84762a();
                f76511a = new C24285eu(context);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public static synchronized void m84765a(boolean z) {
        if (f76511a == null) {
            AbstractC24090b.m83710a("timer is not initialized");
            return;
        }
        AbstractC24090b.m83717c("register alarm. (" + z + ")");
        f76511a.mo84768a(z);
    }

    /* JADX INFO: renamed from: a */
    public static synchronized boolean m84766a() {
        a aVar = f76511a;
        if (aVar == null) {
            return false;
        }
        return aVar.mo84769a();
    }
}
