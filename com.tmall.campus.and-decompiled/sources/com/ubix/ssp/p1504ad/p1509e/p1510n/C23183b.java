package com.ubix.ssp.p1504ad.p1509e.p1510n;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.text.TextUtils;
import com.ubix.ssp.open.comm.DownloadService;
import com.ubix.ssp.p1504ad.p1509e.p1510n.p1511g.C23188a;
import com.ubix.ssp.p1504ad.p1509e.p1510n.p1511g.C23189b;
import com.ubix.ssp.p1504ad.p1509e.p1510n.p1511g.C23190c;
import com.ubix.ssp.p1504ad.p1509e.p1520r.C23220k;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1527a.C23241a;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23312c;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23315f;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23319j;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23321l;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23329t;
import java.io.File;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import p007cj.mobile.p015wm.permission.androidsupport.FileProvider;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.n.b */
/* JADX INFO: loaded from: classes7.dex */
public class C23183b implements InterfaceC23185d {

    /* JADX INFO: renamed from: a */
    private static volatile InterfaceC23185d f72211a;

    /* JADX INFO: renamed from: b */
    public static volatile HashMap<String, C23241a> f72212b = new HashMap<>();

    /* JADX INFO: renamed from: c */
    private static ConcurrentHashMap<Integer, C23241a> f72213c = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: d */
    private static ConcurrentHashMap<Integer, C23190c> f72214d = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: e */
    private static ConcurrentHashMap<Integer, DownloadService.DownloadBinder> f72215e = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: f */
    private static ConcurrentHashMap<Integer, Integer> f72216f = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: g */
    public String f72217g;

    /* JADX INFO: renamed from: h */
    private C23184c f72218h;

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.n.b$a */
    public class a implements ServiceConnection {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C23190c f72219a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Intent f72220b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ int f72221c;

        public a(C23190c c23190c, Intent intent, int i) {
            this.f72219a = c23190c;
            this.f72220b = intent;
            this.f72221c = i;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            DownloadService.DownloadBinder downloadBinder = (DownloadService.DownloadBinder) iBinder;
            this.f72219a.m79324a(downloadBinder);
            downloadBinder.runTask(this.f72220b);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            C23183b.f72215e.remove(Integer.valueOf(this.f72221c));
        }
    }

    private C23183b() {
        C23184c c23184cM79271a = C23184c.m79271a();
        this.f72218h = c23184cM79271a;
        if (c23184cM79271a != null) {
            c23184cM79271a.m79274a(C23312c.m80008e());
        }
    }

    /* JADX INFO: renamed from: a */
    private C23190c m79256a(String str, File file, String str2, int i, int i2) {
        C23190c c23190c = new C23190c();
        c23190c.m79322a(i);
        c23190c.m79326b(i2);
        c23190c.m79323a(new C23188a(str, file, str2, i));
        return c23190c;
    }

    /* JADX INFO: renamed from: a */
    private void m79258a(Context context, C23190c c23190c, int i, int i2) {
        Intent intent = new Intent(context, (Class<?>) DownloadService.class);
        intent.putExtra("service_intent_notify_id", i);
        intent.putExtra("service_intent_unique_id", i2);
        context.bindService(intent, new a(c23190c, intent, i), 1);
    }

    /* JADX INFO: renamed from: a */
    private void m79259a(Context context, String str, File file, String str2, int i) {
        try {
            int iHashCode = str.hashCode();
            C23190c c23190c = f72214d.get(Integer.valueOf(str.hashCode()));
            f72216f.put(Integer.valueOf(i), Integer.valueOf(iHashCode));
            if (c23190c == null) {
                C23190c c23190cM79256a = m79256a(str, file, str2, i, iHashCode);
                f72214d.put(Integer.valueOf(str.hashCode()), c23190cM79256a);
                m79258a(context, c23190cM79256a, i, iHashCode);
            } else {
                if (c23190c.m79321a() == null) {
                    m79258a(context, c23190c, i, iHashCode);
                    return;
                }
                Intent intent = new Intent(context, (Class<?>) DownloadService.class);
                intent.putExtra("service_intent_notify_id", i);
                intent.putExtra("service_intent_unique_id", iHashCode);
                intent.putExtra("service_intent_fellow_notify_ids", iHashCode);
                if (c23190c.m79325b().m79301b().m79310b() == 46) {
                    intent.setAction("ACTION_COMPLETE");
                } else {
                    if (c23190c.m79325b().m79301b().m79310b() != 44) {
                        c23190c.m79321a().runTask(intent);
                    }
                    intent.setAction("ACTION_BIND");
                }
                C23321l.m80121a(context).m80125a(intent);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC23185d m79260b() {
        if (f72211a == null) {
            synchronized (C23183b.class) {
                try {
                    if (f72211a == null) {
                        f72211a = new C23183b();
                    }
                } finally {
                }
            }
        }
        return f72211a;
    }

    /* JADX INFO: renamed from: c */
    public static ConcurrentHashMap<Integer, C23241a> m79261c() {
        return f72213c;
    }

    /* JADX INFO: renamed from: d */
    private int m79262d(int i) {
        Integer num;
        ConcurrentHashMap<Integer, Integer> concurrentHashMap = f72216f;
        if (concurrentHashMap == null || !concurrentHashMap.containsKey(Integer.valueOf(i)) || (num = f72216f.get(Integer.valueOf(i))) == null) {
            return -1;
        }
        return num.intValue();
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1510n.InterfaceC23185d
    /* JADX INFO: renamed from: a */
    public C23190c mo79263a(int i) {
        if (i == -1) {
            return null;
        }
        try {
            Integer num = f72216f.get(Integer.valueOf(i));
            if (num != null) {
                return f72214d.get(num);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1510n.InterfaceC23185d
    /* JADX INFO: renamed from: a */
    public void mo79264a(Context context, int i) {
        C23190c c23190cMo79263a;
        try {
            int iM79262d = m79262d(i);
            if (iM79262d == -1 || (c23190cMo79263a = mo79263a(i)) == null) {
                return;
            }
            c23190cMo79263a.m79321a().pauseTask(i, iM79262d);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1510n.InterfaceC23185d
    /* JADX INFO: renamed from: a */
    public void mo79265a(Context context, C23189b c23189b, int i) {
        C23329t.m80216b("dealInstall" + i);
        try {
            if (TextUtils.isEmpty(C23312c.m79980a(context, c23189b.m79318e()))) {
                C23329t.m80212a("file is not a valid apk");
                return;
            }
            if (c23189b.m79310b() == 46) {
                C23241a c23241a = m79261c().get(Integer.valueOf(i));
                String strM79980a = C23312c.m79980a(context, c23189b.m79318e());
                if (!"UNKNOW".equals(strM79980a)) {
                    f72212b.put(C23312c.m79980a(context, c23189b.m79318e()), c23241a);
                }
                Intent intent = new Intent();
                intent.setComponent(new ComponentName(context.getPackageName(), "com.ubix.ssp.open.comm.AdActivity"));
                intent.addFlags(268435456);
                intent.putExtra("pkg", strM79980a);
                intent.putExtra(FileProvider.ATTR_PATH, c23189b.m79318e());
                context.startActivity(intent);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1510n.InterfaceC23185d
    /* JADX INFO: renamed from: a */
    public void mo79266a(Context context, String str, C23241a c23241a) {
        if (c23241a != null && c23241a.ubixCreative != null) {
            HashMap<String, String> map = new HashMap<>();
            C23241a.a aVar = c23241a.ubixCreative;
            if (aVar.ubixTargetUrlType == 1 && aVar.ubixInteractionType == 4) {
                map.put("__CLICK_ID__", this.f72217g);
            }
            C23220k.m79541a(context).m79560a(c23241a.ubixCreative, map, 304);
        }
        if (c23241a != null) {
            try {
                C23241a.a aVar2 = c23241a.ubixCreative;
                if (aVar2 == null || !TextUtils.isEmpty(aVar2.ubixDeeplinkUrl)) {
                    C23312c.m79990a(str, C23312c.m79981a(c23241a.ubixStrategy));
                } else {
                    new C23315f(new HashMap()).m80082a(c23241a);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1510n.InterfaceC23185d
    /* JADX INFO: renamed from: a */
    public void mo79267a(Context context, String str, String str2, C23241a c23241a, int i) {
        if (str == null) {
            str = "";
        }
        String str3 = str;
        try {
            C23241a.a aVar = c23241a.ubixCreative;
            if (aVar.ubixTargetUrlType == 1 && aVar.ubixInteractionType == 4) {
                this.f72217g = str3;
            }
            File file = new File(C23319j.m80105c(context), str2.hashCode() + ".apk");
            f72213c.put(Integer.valueOf(i), c23241a);
            m79259a(context, str2, file, str3, i);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1510n.InterfaceC23185d
    /* JADX INFO: renamed from: b */
    public int mo79268b(int i) {
        C23188a c23188aMo79270c;
        if (i == -1 || (c23188aMo79270c = mo79270c(i)) == null || c23188aMo79270c.m79301b() == null) {
            return -1;
        }
        return c23188aMo79270c.m79301b().m79310b();
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1510n.InterfaceC23185d
    /* JADX INFO: renamed from: b */
    public void mo79269b(Context context, int i) {
        C23190c c23190cMo79263a;
        int iM79262d = m79262d(i);
        if (iM79262d == -1 || (c23190cMo79263a = mo79263a(i)) == null) {
            return;
        }
        Intent intent = new Intent(context, (Class<?>) DownloadService.class);
        intent.putExtra("service_intent_notify_id", i);
        intent.putExtra("service_intent_unique_id", iM79262d);
        c23190cMo79263a.m79321a().runTask(intent);
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1510n.InterfaceC23185d
    /* JADX INFO: renamed from: c */
    public C23188a mo79270c(int i) {
        if (i == -1) {
            return null;
        }
        try {
            C23190c c23190cMo79263a = mo79263a(i);
            if (c23190cMo79263a != null) {
                return c23190cMo79263a.m79325b();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}
