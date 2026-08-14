package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.C24355hj;
import com.xiaomi.push.C24364hs;
import com.xiaomi.push.C24377ie;
import com.xiaomi.push.EnumC24351hf;
import com.xiaomi.push.service.C24460au;
import com.xiaomi.push.service.C24482bp;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes8.dex */
public class MiTinyDataClient {

    /* JADX INFO: renamed from: com.xiaomi.mipush.sdk.MiTinyDataClient$a */
    public static class C24114a {

        /* JADX INFO: renamed from: a */
        public static volatile C24114a f75912a;

        /* JADX INFO: renamed from: a */
        public Context f75913a;

        /* JADX INFO: renamed from: a */
        public Boolean f75915a;

        /* JADX INFO: renamed from: a */
        public String f75916a;

        /* JADX INFO: renamed from: a */
        public a f75914a = new a();

        /* JADX INFO: renamed from: a */
        public final ArrayList<C24355hj> f75917a = new ArrayList<>();

        /* JADX INFO: renamed from: com.xiaomi.mipush.sdk.MiTinyDataClient$a$a */
        public class a {

            /* JADX INFO: renamed from: a */
            public ScheduledFuture<?> f75921a;

            /* JADX INFO: renamed from: a */
            public ScheduledThreadPoolExecutor f75922a = new ScheduledThreadPoolExecutor(1);

            /* JADX INFO: renamed from: a */
            public final ArrayList<C24355hj> f75920a = new ArrayList<>();

            /* JADX INFO: renamed from: a */
            public final Runnable f75919a = new RunnableC24117aa(this);

            public a() {
            }

            /* JADX INFO: renamed from: a */
            public final void m83800a() {
                if (this.f75921a == null) {
                    this.f75921a = this.f75922a.scheduleAtFixedRate(this.f75919a, 1000L, 1000L, TimeUnit.MILLISECONDS);
                }
            }

            /* JADX INFO: renamed from: a */
            public void m83801a(C24355hj c24355hj) {
                this.f75922a.execute(new RunnableC24162z(this, c24355hj));
            }

            /* JADX INFO: renamed from: b */
            public final void m83802b() {
                C24355hj c24355hjRemove = this.f75920a.remove(0);
                for (C24377ie c24377ie : C24482bp.m86205a(Arrays.asList(c24355hjRemove), C24114a.this.f75913a.getPackageName(), C24138b.m83918a(C24114a.this.f75913a).m83920a(), 30720)) {
                    AbstractC24090b.m83717c("MiTinyDataClient Send item by PushServiceClient.sendMessage(XmActionNotification)." + c24355hjRemove.m85172d());
                    C24129an.m83860a(C24114a.this.f75913a).m83880a(c24377ie, EnumC24351hf.Notification, true, (C24364hs) null);
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public static C24114a m83787a() {
            if (f75912a == null) {
                synchronized (C24114a.class) {
                    try {
                        if (f75912a == null) {
                            f75912a = new C24114a();
                        }
                    } finally {
                    }
                }
            }
            return f75912a;
        }

        /* JADX INFO: renamed from: a */
        public void m83788a(Context context) {
            if (context == null) {
                AbstractC24090b.m83710a("context is null, MiTinyDataClientImp.init() failed.");
                return;
            }
            this.f75913a = context;
            this.f75915a = Boolean.valueOf(m83791a(context));
            m83793b("com.xiaomi.xmpushsdk.tinydataPending.init");
        }

        /* JADX INFO: renamed from: a */
        public final void m83789a(C24355hj c24355hj) {
            synchronized (this.f75917a) {
                try {
                    if (!this.f75917a.contains(c24355hj)) {
                        this.f75917a.add(c24355hj);
                        if (this.f75917a.size() > 100) {
                            this.f75917a.remove(0);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public boolean m83790a() {
            return this.f75913a != null;
        }

        /* JADX INFO: renamed from: a */
        public final boolean m83791a(Context context) {
            if (!C24129an.m83860a(context).m83890a()) {
                return true;
            }
            try {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo("com.xiaomi.xmsf", 4);
                if (packageInfo == null) {
                    return false;
                }
                return packageInfo.versionCode >= 108;
            } catch (Exception unused) {
                return false;
            }
        }

        /* JADX INFO: renamed from: a */
        public synchronized boolean m83792a(C24355hj c24355hj) {
            String str;
            if (c24355hj == null) {
                return false;
            }
            try {
                if (C24482bp.m86207a(c24355hj, true)) {
                    return false;
                }
                boolean z = TextUtils.isEmpty(c24355hj.m85155a()) && TextUtils.isEmpty(this.f75916a);
                boolean z2 = !m83790a();
                Context context = this.f75913a;
                boolean z3 = context == null || m83794b(context);
                if (!z2 && !z && !z3) {
                    AbstractC24090b.m83717c("MiTinyDataClient Send item immediately." + c24355hj.m85172d());
                    if (TextUtils.isEmpty(c24355hj.m85172d())) {
                        c24355hj.m85177f(C24460au.m86117a());
                    }
                    if (TextUtils.isEmpty(c24355hj.m85155a())) {
                        c24355hj.m85152a(this.f75916a);
                    }
                    if (TextUtils.isEmpty(c24355hj.m85168c())) {
                        c24355hj.m85174e(this.f75913a.getPackageName());
                    }
                    if (c24355hj.m85150a() <= 0) {
                        c24355hj.m85162b(System.currentTimeMillis());
                    }
                    return m83795b(c24355hj);
                }
                if (z) {
                    str = "MiTinyDataClient Pending " + c24355hj.m85164b() + " reason is com.xiaomi.xmpushsdk.tinydataPending.channel";
                } else {
                    if (!z2) {
                        if (z3) {
                            str = "MiTinyDataClient Pending " + c24355hj.m85164b() + " reason is com.xiaomi.xmpushsdk.tinydataPending.appId";
                        }
                        m83789a(c24355hj);
                        return true;
                    }
                    str = "MiTinyDataClient Pending " + c24355hj.m85164b() + " reason is com.xiaomi.xmpushsdk.tinydataPending.init";
                }
                AbstractC24090b.m83717c(str);
                m83789a(c24355hj);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }

        /* JADX INFO: renamed from: b */
        public void m83793b(String str) {
            AbstractC24090b.m83717c("MiTinyDataClient.processPendingList(" + str + ")");
            ArrayList arrayList = new ArrayList();
            synchronized (this.f75917a) {
                arrayList.addAll(this.f75917a);
                this.f75917a.clear();
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                m83792a((C24355hj) it.next());
            }
        }

        /* JADX INFO: renamed from: b */
        public final boolean m83794b(Context context) {
            return C24138b.m83918a(context).m83920a() == null && !m83791a(this.f75913a);
        }

        /* JADX INFO: renamed from: b */
        public final boolean m83795b(C24355hj c24355hj) {
            if (C24482bp.m86207a(c24355hj, false)) {
                return false;
            }
            if (!this.f75915a.booleanValue()) {
                this.f75914a.m83801a(c24355hj);
                return true;
            }
            AbstractC24090b.m83717c("MiTinyDataClient Send item by PushServiceClient.sendTinyData(ClientUploadDataItem)." + c24355hj.m85172d());
            C24129an.m83860a(this.f75913a).m83875a(c24355hj);
            return true;
        }
    }

    public static boolean upload(Context context, C24355hj c24355hj) {
        AbstractC24090b.m83717c("MiTinyDataClient.upload " + c24355hj.m85172d());
        if (!C24114a.m83787a().m83790a()) {
            C24114a.m83787a().m83788a(context);
        }
        return C24114a.m83787a().m83792a(c24355hj);
    }

    public static boolean upload(String str, String str2, long j, String str3) {
        C24355hj c24355hj = new C24355hj();
        c24355hj.m85171d(str);
        c24355hj.m85167c(str2);
        c24355hj.m85151a(j);
        c24355hj.m85163b(str3);
        return C24114a.m83787a().m83792a(c24355hj);
    }
}
