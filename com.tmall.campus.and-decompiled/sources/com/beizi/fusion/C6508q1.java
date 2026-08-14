package com.beizi.fusion;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.beizi.fusion.events.EventBean;
import com.beizi.fusion.events.EventCar;
import com.beizi.fusion.model.AdSpacesBean;
import com.beizi.fusion.model.AppEventId;
import com.beizi.fusion.model.RequestInfo;
import com.beizi.fusion.model.ResponseInfo;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import p007cj.mobile.p015wm.permission.RomHelper;

/* JADX INFO: renamed from: com.beizi.fusion.q1 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6508q1 {

    /* JADX INFO: renamed from: t */
    public static String f25813t = null;

    /* JADX INFO: renamed from: u */
    public static String f25814u = "";

    /* JADX INFO: renamed from: v */
    private static String f25815v = "AdManager";

    /* JADX INFO: renamed from: w */
    private static C6508q1 f25816w;

    /* JADX INFO: renamed from: x */
    private static String f25817x;

    /* JADX INFO: renamed from: y */
    private static String f25818y;

    /* JADX INFO: renamed from: z */
    private static String f25819z;

    /* JADX INFO: renamed from: a */
    private Context f25820a;

    /* JADX INFO: renamed from: c */
    private C6249h9 f25822c;

    /* JADX INFO: renamed from: d */
    private C6371lk f25823d;

    /* JADX INFO: renamed from: n */
    private boolean f25833n;

    /* JADX INFO: renamed from: o */
    private boolean f25834o;

    /* JADX INFO: renamed from: p */
    private boolean f25835p;

    /* JADX INFO: renamed from: q */
    private boolean f25836q;

    /* JADX INFO: renamed from: r */
    private boolean f25837r;

    /* JADX INFO: renamed from: s */
    private Map f25838s;

    /* JADX INFO: renamed from: b */
    private boolean f25821b = false;

    /* JADX INFO: renamed from: e */
    private boolean f25824e = false;

    /* JADX INFO: renamed from: f */
    private boolean f25825f = false;

    /* JADX INFO: renamed from: g */
    private boolean f25826g = false;

    /* JADX INFO: renamed from: h */
    private boolean f25827h = false;

    /* JADX INFO: renamed from: i */
    private boolean f25828i = false;

    /* JADX INFO: renamed from: j */
    private boolean f25829j = false;

    /* JADX INFO: renamed from: k */
    private boolean f25830k = true;

    /* JADX INFO: renamed from: l */
    private String f25831l = "0";

    /* JADX INFO: renamed from: m */
    private List f25832m = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: com.beizi.fusion.q1$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C6508q1.this.m23857p();
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.q1$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C6508q1.this.m23853g();
            C6508q1.this.m23856l();
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.q1$d */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            String strM21133a = AbstractC6186f2.m21133a(C6508q1.this.f25820a);
            Log.e(C6508q1.f25815v, "code honor Oaid:" + strM21133a);
            if (!TextUtils.isEmpty(strM21133a)) {
                AbstractC6236go.m21587b(C6508q1.this.f25820a, "__HONOROAID__", strM21133a);
            }
            if (TextUtils.isEmpty(strM21133a) || RequestInfo.getInstance(C6508q1.this.f25820a).getDevInfo() == null) {
                return;
            }
            RequestInfo.getInstance(C6508q1.this.f25820a).getDevInfo().setHonorOaid(strM21133a);
        }
    }

    /* JADX INFO: renamed from: D */
    private void m23845D() {
        try {
            C6249h9.m21790a(this.f25820a).m21805b(5);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public void m23853g() {
        try {
            if (Build.BRAND.equalsIgnoreCase(RomHelper.MANUFACTURER_HONOR)) {
                String str = (String) AbstractC6236go.m21583a(this.f25820a, "__HONOROAID__", (Object) "");
                if (!TextUtils.isEmpty(str) && RequestInfo.getInstance(this.f25820a).getDevInfo() != null) {
                    RequestInfo.getInstance(this.f25820a).getDevInfo().setHonorOaid(str);
                }
                C6677w3.m25192b().m25194a().execute(new d());
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: i */
    public static C6508q1 m23854i() {
        if (f25816w == null) {
            synchronized (C6508q1.class) {
                try {
                    if (f25816w == null) {
                        f25816w = new C6508q1();
                    }
                } finally {
                }
            }
        }
        return f25816w;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public void m23855k() {
        try {
            new C6135d7(AbstractC6315jk.f24799c).m20674b(this.f25820a);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public void m23856l() {
        try {
            if ("0".equals(ResponseInfo.getInstance(this.f25820a).getSmFlag())) {
                int iIntValue = ((Integer) AbstractC6236go.m21583a(this.f25820a, "SM_STATUS", (Object) 0)).intValue();
                if (iIntValue == 1) {
                    AbstractC6236go.m21587b(this.f25820a, "SM_STATUS", 3);
                    AbstractC6236go.m21587b(this.f25820a, "SM_STATUS_EXPIRE_TIME", Long.valueOf(System.currentTimeMillis()));
                    iIntValue = 3;
                }
                if (iIntValue == 0 || iIntValue == 2) {
                    AbstractC6236go.m21587b(this.f25820a, "SM_STATUS", 1);
                } else if (iIntValue == 3) {
                    Long l = (Long) AbstractC6236go.m21583a(this.f25820a, "SM_STATUS_EXPIRE_TIME", (Object) Long.valueOf(Long.parseLong("0")));
                    if (l.longValue() == 0 || System.currentTimeMillis() - l.longValue() <= 864000000) {
                        return;
                    }
                    AbstractC6236go.m21587b(this.f25820a, "SM_STATUS", 0);
                    AbstractC6236go.m21587b(this.f25820a, "SM_STATUS_EXPIRE_TIME", Long.valueOf(Long.parseLong("0")));
                    return;
                }
                if (AbstractC6624u6.m24720a(this.f25820a)) {
                    AbstractC6624u6.m24719a(this.f25820a, new c());
                }
                AbstractC6236go.m21587b(this.f25820a, "SM_STATUS", 2);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public void m23857p() {
        if (!this.f25827h) {
            C6274i6.m22064a().m22070a(this.f25820a);
        }
        ResponseInfo.getInstance(this.f25820a).init();
        if (!this.f25825f) {
            this.f25823d.f25003b.m24361a(1);
            m23860C();
        }
        m23872j();
        if (!this.f25825f) {
            if (this.f25823d.f25003b.m24359a() == 1) {
                this.f25823d.f25003b.m24361a(2);
            } else {
                Log.i("BeiZis", "init status error not kInitStatusBegin");
            }
        }
        m23847a((BeiZiInitCallBack) null);
    }

    /* JADX INFO: renamed from: A */
    public boolean m23858A() {
        return this.f25826g;
    }

    /* JADX INFO: renamed from: B */
    public void m23859B() {
        m23869e();
        if (this.f25825f && this.f25821b && this.f25820a != null && this.f25823d.f25003b.m24359a() == 0) {
            this.f25823d.f25003b.m24361a(1);
            this.f25823d.f25003b.m24361a(2);
        }
    }

    /* JADX INFO: renamed from: C */
    public void m23860C() {
        Context context = this.f25820a;
        if (context != null && this.f25822c == null) {
            if (ResponseInfo.getInstance(context).isInit()) {
                EventCar.getInstance(this.f25820a).goRoad(new EventBean(f25814u, "", "410.000", "", m23854i().m23867c(), "", "", String.valueOf(System.currentTimeMillis()), ""));
                EventCar.getInstance(this.f25820a).goRoad(new EventBean(f25814u, "", "410.200", "", m23854i().m23867c(), "", "", String.valueOf(System.currentTimeMillis()), ""));
            } else {
                EventCar.getInstance(this.f25820a).goRoad(new EventBean(f25814u, "", "410.000", "", m23854i().m23867c(), "", "", String.valueOf(System.currentTimeMillis()), ""));
                EventCar.getInstance(this.f25820a).goRoad(new EventBean(f25814u, "", "410.500", "", m23854i().m23867c(), "", "", String.valueOf(System.currentTimeMillis()), ""));
            }
            C6249h9 c6249h9M21790a = C6249h9.m21790a(this.f25820a);
            this.f25822c = c6249h9M21790a;
            c6249h9M21790a.m21805b(0);
        }
    }

    /* JADX INFO: renamed from: f */
    public Map m23870f() {
        return this.f25838s;
    }

    /* JADX INFO: renamed from: h */
    public C6371lk m23871h() {
        return this.f25823d;
    }

    /* JADX INFO: renamed from: j */
    public void m23872j() {
        if (AbstractC6149dl.m20768c()) {
            if (BeiZis.isLimitPersonalAds()) {
                return;
            }
            if (BeiZis.getCustomController() != null && (BeiZis.getCustomController() == null || !BeiZis.getCustomController().isCanUseOaid())) {
                return;
            }
        }
        String str = (String) AbstractC6236go.m21583a(this.f25820a, "__OAID__", (Object) "");
        if (TextUtils.isEmpty(str) || RequestInfo.getInstance(this.f25820a).getDevInfo() == null) {
            return;
        }
        RequestInfo.getInstance(this.f25820a).getDevInfo().setOaid(str);
    }

    /* JADX INFO: renamed from: m */
    public String m23873m() {
        return f25819z;
    }

    /* JADX INFO: renamed from: n */
    public Context m23874n() {
        return this.f25820a;
    }

    /* JADX INFO: renamed from: o */
    public String m23875o() {
        return this.f25831l;
    }

    /* JADX INFO: renamed from: q */
    public boolean m23876q() {
        return this.f25829j;
    }

    /* JADX INFO: renamed from: r */
    public boolean m23877r() {
        return BeiZis.getCustomController() == null || BeiZis.getCustomController().isCanUseAndroidId();
    }

    /* JADX INFO: renamed from: s */
    public boolean m23878s() {
        return this.f25830k;
    }

    /* JADX INFO: renamed from: t */
    public boolean m23879t() {
        return this.f25836q;
    }

    /* JADX INFO: renamed from: u */
    public boolean m23880u() {
        return this.f25825f;
    }

    /* JADX INFO: renamed from: v */
    public boolean m23881v() {
        return (BeiZis.getCustomController() == null || !BeiZis.getCustomController().forbidSensor() || ResponseInfo.getInstance(this.f25820a).isOpenSensor()) ? false : true;
    }

    /* JADX INFO: renamed from: w */
    public boolean m23882w() {
        return this.f25828i;
    }

    /* JADX INFO: renamed from: x */
    public boolean m23883x() {
        return this.f25835p;
    }

    /* JADX INFO: renamed from: y */
    public boolean m23884y() {
        return this.f25837r;
    }

    /* JADX INFO: renamed from: z */
    public boolean m23885z() {
        return this.f25834o;
    }

    /* JADX INFO: renamed from: b */
    public C6508q1 m23864b(String str) {
        f25817x = str;
        return f25816w;
    }

    /* JADX INFO: renamed from: c */
    public String m23867c() {
        return f25813t;
    }

    /* JADX INFO: renamed from: d */
    public String m23868d() {
        return f25818y;
    }

    /* JADX INFO: renamed from: e */
    public void m23869e() {
        if (this.f25833n) {
            return;
        }
        this.f25833n = true;
        if (AbstractC6149dl.m20768c()) {
            if (BeiZis.isLimitPersonalAds()) {
                return;
            }
            if (BeiZis.getCustomController() != null && (BeiZis.getCustomController() == null || !BeiZis.getCustomController().isCanUseOaid())) {
                return;
            }
        }
        C6677w3.m25192b().m25194a().execute(new b());
    }

    /* JADX INFO: renamed from: a */
    public void m23862a(Context context, String str, String str2, String str3) {
        synchronized (C6508q1.class) {
            try {
                Log.e("BeiZis", "init start applicationCode：" + str);
                if (context != null) {
                    if (!this.f25821b) {
                        this.f25820a = context.getApplicationContext();
                        String strM24326a = AbstractC6558ro.m24326a();
                        f25814u = strM24326a;
                        EventBean eventBean = new EventBean(strM24326a, "", "", "", str, "", "", String.valueOf(System.currentTimeMillis()), "");
                        this.f25823d = new C6371lk(eventBean);
                        Log.d("BeiZis", "SDK_VERSION_MANAGER:5.5.0.3");
                        f25813t = str;
                        f25818y = str2;
                        f25819z = str3;
                        C6371lk c6371lk = this.f25823d;
                        c6371lk.f25003b.addObserver(c6371lk);
                        this.f25823d.m22773a().m24355a(eventBean);
                        AppEventId.getInstance(this.f25820a).setAppStart();
                        AppEventId.getInstance(this.f25820a).setAppSdkInit();
                        C6633uf.m24733a().m24734a(this.f25820a);
                        if (this.f25823d.f25003b.m24359a() == 0) {
                            if (BeiZis.isIsSyncInit()) {
                                m23857p();
                            } else {
                                C6677w3.m25192b().m25194a().execute(new a());
                            }
                            this.f25821b = true;
                        } else {
                            Log.i("BeiZis", "init status error not kInitStatusUnknown");
                        }
                    } else {
                        m23847a((BeiZiInitCallBack) null);
                    }
                    Log.e("BeiZis", "init end");
                } else {
                    throw new IllegalArgumentException("Context cannot be null.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m23866b(BeiZiInitCallBack beiZiInitCallBack) {
        m23847a(beiZiInitCallBack);
    }

    /* JADX INFO: renamed from: b */
    public String m23865b() {
        if (BeiZis.getCustomController() == null) {
            return "";
        }
        return BeiZis.getCustomController().getAndroidId();
    }

    /* JADX INFO: renamed from: com.beizi.fusion.q1$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class c implements InterfaceC6363lc {
        public c() {
        }

        @Override // com.beizi.fusion.InterfaceC6363lc
        /* JADX INFO: renamed from: a */
        public void mo22726a(String str) {
            Log.e(C6508q1.f25815v, "code sm Oaid:" + str);
            if (!TextUtils.isEmpty(str)) {
                AbstractC6236go.m21587b(C6508q1.this.f25820a, "__OAID__", str);
                AbstractC6236go.m21587b(C6508q1.this.f25820a, "__SMOAID__", str);
                if (RequestInfo.getInstance(C6508q1.this.f25820a).getDevInfo() != null) {
                    if (AbstractC6149dl.m20768c() && BeiZis.isLimitPersonalAds()) {
                        return;
                    }
                    RequestInfo.getInstance(C6508q1.this.f25820a).getDevInfo().setOaid(str);
                    RequestInfo.getInstance(C6508q1.this.f25820a).getDevInfo().setSmOaid(str);
                    return;
                }
                return;
            }
            if (Build.BRAND.equalsIgnoreCase(RomHelper.MANUFACTURER_HONOR)) {
                String str2 = (String) AbstractC6236go.m21583a(C6508q1.this.f25820a, "__HONOROAID__", (Object) "");
                if (TextUtils.isEmpty(str2)) {
                    return;
                }
                AbstractC6236go.m21587b(C6508q1.this.f25820a, "__OAID__", str2);
                AbstractC6236go.m21587b(C6508q1.this.f25820a, "__SMOAID__", str2);
                if (RequestInfo.getInstance(C6508q1.this.f25820a).getDevInfo() != null && (!AbstractC6149dl.m20768c() || !BeiZis.isLimitPersonalAds())) {
                    RequestInfo.getInstance(C6508q1.this.f25820a).getDevInfo().setOaid(str2);
                    RequestInfo.getInstance(C6508q1.this.f25820a).getDevInfo().setSmOaid(str2);
                }
            }
            C6508q1.this.m23855k();
        }

        @Override // com.beizi.fusion.InterfaceC6363lc
        /* JADX INFO: renamed from: a */
        public void mo22725a(Exception exc) {
            C6508q1.this.m23855k();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m23863a(Map map) {
        if (map == null) {
            return;
        }
        try {
            this.f25838s = map;
            if (map.containsKey("forbid_config_network")) {
                Object obj = map.get("forbid_config_network");
                if (obj instanceof Boolean) {
                    this.f25825f = ((Boolean) obj).booleanValue();
                }
            }
            if (map.containsKey("speed_first_strategy")) {
                Object obj2 = map.get("speed_first_strategy");
                if (obj2 instanceof Boolean) {
                    this.f25826g = ((Boolean) obj2).booleanValue();
                }
            }
            if (map.containsKey("forbid_collect_crash")) {
                Object obj3 = map.get("forbid_collect_crash");
                if (obj3 instanceof Boolean) {
                    this.f25827h = ((Boolean) obj3).booleanValue();
                }
            }
            if (map.containsKey("forbid_verify_window_focus")) {
                Object obj4 = map.get("forbid_verify_window_focus");
                if (obj4 instanceof Boolean) {
                    this.f25828i = ((Boolean) obj4).booleanValue();
                }
            }
            if (map.containsKey("allow_use_app_status")) {
                Object obj5 = map.get("allow_use_app_status");
                if (obj5 instanceof Boolean) {
                    this.f25829j = ((Boolean) obj5).booleanValue();
                }
            }
            if (map.containsKey("isCanUseSimOperator")) {
                Object obj6 = map.get("isCanUseSimOperator");
                if (obj6 instanceof Boolean) {
                    this.f25830k = ((Boolean) obj6).booleanValue();
                }
            }
            if (map.containsKey("simOperator")) {
                Object obj7 = map.get("simOperator");
                if (obj7 instanceof String) {
                    this.f25831l = (String) obj7;
                }
            }
            if (map.containsKey("open_location_frequency")) {
                Object obj8 = map.get("open_location_frequency");
                if (obj8 instanceof Boolean) {
                    this.f25834o = ((Boolean) obj8).booleanValue();
                }
            }
            if (map.containsKey("limit_location_frequency")) {
                Object obj9 = map.get("limit_location_frequency");
                if (obj9 instanceof Boolean) {
                    this.f25835p = ((Boolean) obj9).booleanValue();
                }
            }
            if (map.containsKey("forbid_collect_store_info")) {
                Object obj10 = map.get("forbid_collect_store_info");
                if (obj10 instanceof Boolean) {
                    this.f25836q = ((Boolean) obj10).booleanValue();
                }
            }
            if (map.containsKey("open_async")) {
                Object obj11 = map.get("open_async");
                if (obj11 instanceof Boolean) {
                    this.f25837r = ((Boolean) obj11).booleanValue();
                }
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public String m23861a(String str) {
        String appId;
        String spaceId;
        try {
            if (TextUtils.isEmpty(str) || this.f25820a == null || !this.f25821b) {
                return null;
            }
            m23869e();
            AdSpacesBean adSpaceBean = ResponseInfo.getInstance(this.f25820a).getAdSpaceBean(str);
            if (adSpaceBean == null) {
                m23845D();
                return AbstractC6801yq.m26188a(this.f25820a, null, null);
            }
            List<AdSpacesBean.BuyerBean> buyer = adSpaceBean.getBuyer();
            if (buyer != null && !buyer.isEmpty()) {
                Iterator<AdSpacesBean.BuyerBean> it = buyer.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        appId = null;
                        spaceId = null;
                        break;
                    }
                    AdSpacesBean.BuyerBean next = it.next();
                    if (next != null && "S2S".equalsIgnoreCase(next.getBidType())) {
                        appId = next.getAppId();
                        spaceId = next.getSpaceId();
                        break;
                    }
                }
                if (!TextUtils.isEmpty(appId) && !TextUtils.isEmpty(spaceId)) {
                    return AbstractC6801yq.m26188a(this.f25820a, appId, spaceId);
                }
                m23845D();
                return AbstractC6801yq.m26188a(this.f25820a, null, null);
            }
            m23845D();
            return AbstractC6801yq.m26188a(this.f25820a, null, null);
        } catch (Exception unused) {
            return AbstractC6801yq.m26188a(this.f25820a, null, null);
        }
    }

    /* JADX INFO: renamed from: a */
    private synchronized void m23847a(BeiZiInitCallBack beiZiInitCallBack) {
        if (BeiZis.isIsSyncInit()) {
            return;
        }
        if (beiZiInitCallBack != null) {
            if (this.f25821b) {
                beiZiInitCallBack.success();
                return;
            } else {
                this.f25832m.add(beiZiInitCallBack);
                return;
            }
        }
        this.f25821b = true;
        Iterator it = this.f25832m.iterator();
        while (it.hasNext()) {
            ((BeiZiInitCallBack) it.next()).success();
        }
        this.f25832m.clear();
    }
}
