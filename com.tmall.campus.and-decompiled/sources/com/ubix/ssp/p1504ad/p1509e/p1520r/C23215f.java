package com.ubix.ssp.p1504ad.p1509e.p1520r;

import android.content.Context;
import com.ubix.ssp.p1504ad.p1509e.p1525s.C23239f;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1528b.C23252a;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23312c;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23322m;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23329t;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.Executors;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.r.f */
/* JADX INFO: loaded from: classes7.dex */
public class C23215f implements InterfaceC23214e {

    /* JADX INFO: renamed from: a */
    private static InterfaceC23214e f72439a = null;

    /* JADX INFO: renamed from: b */
    public static int f72440b = 15;

    /* JADX INFO: renamed from: c */
    public static int f72441c = 15;

    /* JADX INFO: renamed from: d */
    public static int f72442d;

    /* JADX INFO: renamed from: e */
    private Context f72443e;

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.r.f$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ HashMap f72444a;

        public a(HashMap map) {
            this.f72444a = map;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f72444a.remove("EVENT_STATUS_CODE");
            this.f72444a.remove("EVENT_STATUS_MSG");
            C23215f.this.m79517a(EnumC23219j.RequestStart, this.f72444a);
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.r.f$b */
    public class b implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ HashMap f72446a;

        public b(HashMap map) {
            this.f72446a = map;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f72446a.remove("EVENT_STATUS_CODE");
            this.f72446a.remove("EVENT_STATUS_MSG");
            C23215f.this.m79517a(EnumC23219j.RequestSuccess, this.f72446a);
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.r.f$c */
    public class c implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ HashMap f72448a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ int f72449b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ String f72450c;

        public c(HashMap map, int i, String str) {
            this.f72448a = map;
            this.f72449b = i;
            this.f72450c = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            HashMap map = this.f72448a;
            StringBuilder sb = new StringBuilder();
            EnumC23219j enumC23219j = EnumC23219j.RequestFail;
            sb.append(enumC23219j.m79536a());
            sb.append(this.f72449b);
            map.put("EVENT_STATUS_CODE", sb.toString());
            this.f72448a.put("EVENT_STATUS_MSG", this.f72450c);
            C23215f.this.m79517a(enumC23219j, this.f72448a);
        }
    }

    private C23215f(Context context) {
        this.f72443e = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC23214e m79515a(Context context) {
        InterfaceC23214e interfaceC23214e = f72439a;
        if (interfaceC23214e != null) {
            return interfaceC23214e;
        }
        C23215f c23215f = new C23215f(context);
        f72439a = c23215f;
        return c23215f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m79517a(EnumC23219j enumC23219j, Map<String, Object> map) {
        Object obj;
        Object obj2;
        Object obj3;
        String strM79536a;
        Object obj4;
        long jCurrentTimeMillis;
        try {
            if (f72442d == 0 || map == null || !m79518a(enumC23219j)) {
                return;
            }
            if (map.containsKey("EVENT_AD_TYPE")) {
                StringBuilder sb = new StringBuilder();
                sb.append("");
                obj = "EVENT_ATTRS";
                sb.append(map.get("EVENT_AD_TYPE"));
                if ("4".equals(sb.toString())) {
                    return;
                }
            } else {
                obj = "EVENT_ATTRS";
            }
            C23252a c23252a = new C23252a();
            try {
                if (map.containsKey("EVENT_TIME")) {
                    jCurrentTimeMillis = Long.parseLong(map.get("EVENT_TIME") + "");
                } else {
                    jCurrentTimeMillis = System.currentTimeMillis();
                }
                obj2 = "EVENT_CODE_ERROR";
                obj3 = "EVENT_CREATIVE_URL";
            } catch (Exception unused) {
                obj2 = "EVENT_CODE_ERROR";
                obj3 = "EVENT_CREATIVE_URL";
            }
            try {
                c23252a.ubixTxEventTime = jCurrentTimeMillis;
            } catch (Exception unused2) {
                c23252a.ubixTxEventTime = System.currentTimeMillis();
            }
            c23252a.ubixTxEventCode = enumC23219j.m79537b();
            c23252a.ubixTxEventGuid = UUID.randomUUID().toString().replace("-", "");
            if (map.containsKey("EVENT_SLOT_ID")) {
                c23252a.ubixTxSlotId = map.get("EVENT_SLOT_ID") + "";
            }
            if (map.containsKey("EVENT_AD_TYPE")) {
                c23252a.ubixTxAdType = map.get("EVENT_AD_TYPE") + "";
            }
            if (map.containsKey("EVENT_REQUEST_ID")) {
                c23252a.ubixTxRequestId = map.get("EVENT_REQUEST_ID") + "";
            }
            if (map.containsKey("EVENT_STATUS_CODE")) {
                strM79536a = map.get("EVENT_STATUS_CODE") + "";
            } else {
                strM79536a = enumC23219j.m79536a();
            }
            c23252a.ubixTxStatusCode = strM79536a;
            if (map.containsKey("EVENT_STATUS_MSG")) {
                c23252a.ubixTxStatusMsg = map.get("EVENT_STATUS_MSG") + "";
            }
            if (enumC23219j.m79539d() && map.containsKey("EVENT_DURATION")) {
                c23252a.ubixTxDuration = map.get("EVENT_DURATION") + "";
            }
            if (map.containsKey("EVENT_BID_CPM")) {
                c23252a.ubixTxBidCpm = map.get("EVENT_BID_CPM") + "";
            }
            if (map.containsKey("EVENT_MATERIAL_ID")) {
                c23252a.ubixTxMaterialId = map.get("EVENT_MATERIAL_ID") + "";
            }
            Object obj5 = obj3;
            if (map.containsKey(obj5)) {
                c23252a.ubixTxCreativeUrl = map.get(obj5) + "";
            }
            if (map.containsKey(obj2)) {
                c23252a.ubixTxCodeError = map.get(obj2) + "";
            }
            Object obj6 = obj;
            if (map.containsKey(obj6) && (obj4 = map.get(obj6)) != null) {
                c23252a.ubixTxAttrs = (Map) obj4;
            }
            C23329t.m80216b("trace eventName=" + enumC23219j.m79537b());
            String strM80138b = C23322m.m80128b().m80138b(AbstractC23259f.toByteArray(c23252a));
            C23329t.m80216b(c23252a.toString());
            C23223n.m79571l().mo79573b(strM80138b);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m79518a(EnumC23219j enumC23219j) {
        if (f72442d == 0) {
            return false;
        }
        int iM79538c = enumC23219j.m79538c();
        return (f72442d & iM79538c) == iM79538c;
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1520r.InterfaceC23214e
    /* JADX INFO: renamed from: a */
    public void mo79491a() {
        C23218i c23218i = new C23218i(C23239f.m79636b());
        c23218i.m79534b();
        c23218i.m79533a(false);
        c23218i.m79531a(f72440b);
        c23218i.m79535b(f72441c * 1000);
        C23223n.m79569b(C23312c.m80008e(), c23218i);
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1520r.InterfaceC23214e
    /* JADX INFO: renamed from: a */
    public void mo79492a(int i, String str) {
        HashMap map = new HashMap();
        StringBuilder sb = new StringBuilder();
        EnumC23219j enumC23219j = EnumC23219j.LaunchNetFail;
        sb.append(enumC23219j.m79536a());
        sb.append(i);
        map.put("EVENT_STATUS_CODE", sb.toString());
        map.put("EVENT_STATUS_MSG", str);
        m79517a(enumC23219j, map);
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1520r.InterfaceC23214e
    /* JADX INFO: renamed from: a */
    public void mo79493a(long j) {
        HashMap map = new HashMap();
        map.put("EVENT_DURATION", Long.valueOf(j));
        m79517a(EnumC23219j.LaunchLocalSuccess, map);
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1520r.InterfaceC23214e
    /* JADX INFO: renamed from: a */
    public void mo79494a(HashMap<String, Object> map) {
        if (C23312c.f72765d == null) {
            C23312c.f72765d = Executors.newFixedThreadPool(1);
        }
        C23312c.f72765d.execute(new a(map));
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1520r.InterfaceC23214e
    /* JADX INFO: renamed from: a */
    public void mo79495a(HashMap<String, Object> map, int i, String str) {
        StringBuilder sb = new StringBuilder();
        EnumC23219j enumC23219j = EnumC23219j.FilledFail;
        sb.append(enumC23219j.m79536a());
        sb.append(i);
        map.put("EVENT_STATUS_CODE", sb.toString());
        map.put("EVENT_STATUS_MSG", str);
        m79517a(enumC23219j, map);
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1520r.InterfaceC23214e
    /* JADX INFO: renamed from: a */
    public void mo79496a(HashMap<String, Object> map, String str, String str2) {
        map.put("EVENT_STATUS_CODE", str);
        map.put("EVENT_STATUS_MSG", str2);
        m79517a(EnumC23219j.Feedback, map);
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1520r.InterfaceC23214e
    /* JADX INFO: renamed from: b */
    public void mo79497b(int i, String str) {
        HashMap map = new HashMap();
        StringBuilder sb = new StringBuilder();
        EnumC23219j enumC23219j = EnumC23219j.LaunchLocalFail;
        sb.append(enumC23219j.m79536a());
        sb.append(i);
        map.put("EVENT_STATUS_CODE", sb.toString());
        map.put("EVENT_STATUS_MSG", str);
        m79517a(enumC23219j, map);
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1520r.InterfaceC23214e
    /* JADX INFO: renamed from: b */
    public void mo79498b(long j) {
        HashMap map = new HashMap();
        map.put("EVENT_TIME", Long.valueOf(j));
        m79517a(EnumC23219j.LaunchStart, map);
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1520r.InterfaceC23214e
    /* JADX INFO: renamed from: b */
    public void mo79499b(HashMap<String, Object> map) {
        EnumC23219j enumC23219j = EnumC23219j.ClickRepeat;
        map.put("EVENT_STATUS_CODE", enumC23219j.m79536a());
        map.put("EVENT_STATUS_MSG", "广告重复点击");
        m79517a(enumC23219j, map);
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1520r.InterfaceC23214e
    /* JADX INFO: renamed from: b */
    public void mo79500b(HashMap<String, Object> map, int i, String str) {
        StringBuilder sb = new StringBuilder();
        EnumC23219j enumC23219j = EnumC23219j.ShowFail;
        sb.append(enumC23219j.m79536a());
        sb.append(i);
        map.put("EVENT_STATUS_CODE", sb.toString());
        map.put("EVENT_STATUS_MSG", str);
        m79517a(enumC23219j, map);
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1520r.InterfaceC23214e
    /* JADX INFO: renamed from: b */
    public void mo79501b(HashMap<String, Object> map, String str, String str2) {
        StringBuilder sb = new StringBuilder();
        EnumC23219j enumC23219j = EnumC23219j.Monitor;
        sb.append(enumC23219j.m79536a());
        sb.append(str);
        map.put("EVENT_STATUS_CODE", sb.toString());
        map.put("EVENT_STATUS_MSG", str2);
        m79517a(enumC23219j, map);
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1520r.InterfaceC23214e
    /* JADX INFO: renamed from: c */
    public void mo79502c(HashMap<String, Object> map) {
        map.remove("EVENT_STATUS_CODE");
        map.remove("EVENT_STATUS_MSG");
        m79517a(EnumC23219j.DetectSuccess, map);
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1520r.InterfaceC23214e
    /* JADX INFO: renamed from: c */
    public void mo79503c(HashMap<String, Object> map, int i, String str) {
        if (C23312c.f72765d == null) {
            C23312c.f72765d = Executors.newFixedThreadPool(1);
        }
        C23312c.f72765d.execute(new c(map, i, str));
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1520r.InterfaceC23214e
    /* JADX INFO: renamed from: d */
    public void mo79504d(HashMap<String, Object> map) {
        map.remove("EVENT_STATUS_CODE");
        map.remove("EVENT_STATUS_MSG");
        m79517a(EnumC23219j.ClickSuccess, map);
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1520r.InterfaceC23214e
    /* JADX INFO: renamed from: d */
    public void mo79505d(HashMap<String, Object> map, int i, String str) {
        StringBuilder sb = new StringBuilder();
        EnumC23219j enumC23219j = EnumC23219j.RenderFail;
        sb.append(enumC23219j.m79536a());
        sb.append(i);
        map.put("EVENT_STATUS_CODE", sb.toString());
        map.put("EVENT_STATUS_MSG", str);
        m79517a(enumC23219j, map);
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1520r.InterfaceC23214e
    /* JADX INFO: renamed from: e */
    public void mo79506e(HashMap<String, Object> map) {
        map.remove("EVENT_STATUS_CODE");
        map.remove("EVENT_STATUS_MSG");
        m79517a(EnumC23219j.ResponseSuccess, map);
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1520r.InterfaceC23214e
    /* JADX INFO: renamed from: e */
    public void mo79507e(HashMap<String, Object> map, int i, String str) {
        StringBuilder sb = new StringBuilder();
        EnumC23219j enumC23219j = EnumC23219j.ResponseFail;
        sb.append(enumC23219j.m79536a());
        sb.append(i);
        map.put("EVENT_STATUS_CODE", sb.toString());
        map.put("EVENT_STATUS_MSG", str);
        m79517a(enumC23219j, map);
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1520r.InterfaceC23214e
    /* JADX INFO: renamed from: f */
    public void mo79508f(HashMap<String, Object> map) {
        map.remove("EVENT_STATUS_CODE");
        map.remove("EVENT_STATUS_MSG");
        m79517a(EnumC23219j.RenderStart, map);
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1520r.InterfaceC23214e
    /* JADX INFO: renamed from: g */
    public void mo79509g(HashMap<String, Object> map) {
        map.remove("EVENT_STATUS_CODE");
        map.remove("EVENT_STATUS_MSG");
        m79517a(EnumC23219j.ShowStart, map);
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1520r.InterfaceC23214e
    /* JADX INFO: renamed from: h */
    public void mo79510h(HashMap<String, Object> map) {
        if (C23312c.f72765d == null) {
            C23312c.f72765d = Executors.newFixedThreadPool(1);
        }
        C23312c.f72765d.execute(new b(map));
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1520r.InterfaceC23214e
    /* JADX INFO: renamed from: i */
    public void mo79511i(HashMap<String, Object> map) {
        map.remove("EVENT_STATUS_CODE");
        map.remove("EVENT_STATUS_MSG");
        m79517a(EnumC23219j.ShowSuccess, map);
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1520r.InterfaceC23214e
    /* JADX INFO: renamed from: j */
    public void mo79512j(HashMap<String, Object> map) {
        m79517a(EnumC23219j.Crash, map);
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1520r.InterfaceC23214e
    /* JADX INFO: renamed from: k */
    public void mo79513k(HashMap<String, Object> map) {
        map.remove("EVENT_STATUS_CODE");
        map.remove("EVENT_STATUS_MSG");
        m79517a(EnumC23219j.FilledSuccess, map);
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1520r.InterfaceC23214e
    /* JADX INFO: renamed from: l */
    public void mo79514l(HashMap<String, Object> map) {
        map.remove("EVENT_STATUS_CODE");
        map.remove("EVENT_STATUS_MSG");
        m79517a(EnumC23219j.RenderSuccess, map);
    }
}
