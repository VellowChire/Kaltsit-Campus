package com.amap.api.col.p0933l;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import com.amap.api.fence.GeoFence;
import com.amap.api.fence.GeoFenceListener;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClient;
import com.amap.api.location.AMapLocationClientOption;
import com.amap.api.location.AMapLocationListener;
import com.amap.api.location.DPoint;
import com.amap.api.services.district.DistrictSearchQuery;
import com.autonavi.aps.amapapi.utils.C5628b;
import com.autonavi.aps.amapapi.utils.C5633g;
import com.autonavi.aps.amapapi.utils.C5635i;
import com.p1574uc.webview.export.extension.UCExtension;
import com.taobao.android.abilitykit.AKAbilityErrorCode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;
import p007cj.mobile.adsdk.lib.constants.PtgErrorCode;

/* JADX INFO: renamed from: com.amap.api.col.3l.a */
/* JADX INFO: compiled from: GeoFenceManager.java */
/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"NewApi"})
public final class C3805a {

    /* JADX INFO: renamed from: A */
    public static boolean f5749A = false;

    /* JADX INFO: renamed from: b */
    public Context f5751b;

    /* JADX INFO: renamed from: a */
    public C5633g f5750a = null;

    /* JADX INFO: renamed from: c */
    public PendingIntent f5752c = null;

    /* JADX INFO: renamed from: d */
    public String f5753d = null;

    /* JADX INFO: renamed from: e */
    public GeoFenceListener f5754e = null;

    /* JADX INFO: renamed from: z */
    public Object f5775z = new Object();

    /* JADX INFO: renamed from: f */
    public volatile int f5755f = 1;

    /* JADX INFO: renamed from: g */
    public ArrayList<GeoFence> f5756g = new ArrayList<>();

    /* JADX INFO: renamed from: h */
    public c f5757h = null;

    /* JADX INFO: renamed from: i */
    public Object f5758i = new Object();

    /* JADX INFO: renamed from: j */
    public Object f5759j = new Object();

    /* JADX INFO: renamed from: k */
    public a f5760k = null;

    /* JADX INFO: renamed from: l */
    public b f5761l = null;

    /* JADX INFO: renamed from: m */
    public volatile boolean f5762m = false;

    /* JADX INFO: renamed from: n */
    public volatile boolean f5763n = false;

    /* JADX INFO: renamed from: o */
    public volatile boolean f5764o = false;

    /* JADX INFO: renamed from: p */
    public C3832b f5765p = null;

    /* JADX INFO: renamed from: q */
    public C3859c f5766q = null;

    /* JADX INFO: renamed from: r */
    public AMapLocationClient f5767r = null;

    /* JADX INFO: renamed from: s */
    public volatile AMapLocation f5768s = null;

    /* JADX INFO: renamed from: t */
    public long f5769t = 0;

    /* JADX INFO: renamed from: u */
    public AMapLocationClientOption f5770u = null;

    /* JADX INFO: renamed from: v */
    public int f5771v = 0;

    /* JADX INFO: renamed from: w */
    public AMapLocationListener f5772w = new AMapLocationListener() { // from class: com.amap.api.col.3l.a.1
        /* JADX WARN: Removed duplicated region for block: B:17:0x005e A[Catch: all -> 0x009a, TryCatch #0 {all -> 0x009a, blocks: (B:2:0x0000, B:5:0x0007, B:8:0x000e, B:10:0x001b, B:12:0x0025, B:17:0x005e, B:19:0x0067, B:21:0x0072, B:22:0x0084, B:24:0x008e, B:13:0x0035), top: B:27:0x0000 }] */
        /* JADX WARN: Removed duplicated region for block: B:19:0x0067 A[Catch: all -> 0x009a, TryCatch #0 {all -> 0x009a, blocks: (B:2:0x0000, B:5:0x0007, B:8:0x000e, B:10:0x001b, B:12:0x0025, B:17:0x005e, B:19:0x0067, B:21:0x0072, B:22:0x0084, B:24:0x008e, B:13:0x0035), top: B:27:0x0000 }] */
        @Override // com.amap.api.location.AMapLocationListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void onLocationChanged(AMapLocation aMapLocation) {
            int errorCode;
            boolean z;
            try {
                if (C3805a.this.f5774y || !C3805a.this.f5764o) {
                    return;
                }
                C3805a.this.f5768s = aMapLocation;
                if (aMapLocation != null) {
                    errorCode = aMapLocation.getErrorCode();
                    if (aMapLocation.getErrorCode() == 0) {
                        C3805a.this.f5769t = C5635i.m17762b();
                        C3805a.this.m3178a(5, (Bundle) null, 0L);
                        z = true;
                        if (!z) {
                            C3805a c3805a = C3805a.this;
                            c3805a.f5771v = 0;
                            c3805a.m3178a(6, (Bundle) null, 0L);
                            return;
                        }
                        Bundle bundle = new Bundle();
                        if (!C3805a.this.f5762m) {
                            C3805a.this.m3190b(7);
                            bundle.putLong("interval", 2000L);
                            C3805a.this.m3178a(8, bundle, 2000L);
                        }
                        C3805a c3805a2 = C3805a.this;
                        int i = c3805a2.f5771v + 1;
                        c3805a2.f5771v = i;
                        if (i >= 3) {
                            bundle.putInt(GeoFence.BUNDLE_KEY_LOCERRORCODE, errorCode);
                            C3805a.this.m3177a(1002, bundle);
                            return;
                        }
                        return;
                    }
                    C3805a.m3162a("定位失败", aMapLocation.getErrorCode(), aMapLocation.getErrorInfo(), "locationDetail:" + aMapLocation.getLocationDetail());
                } else {
                    errorCode = 8;
                }
                z = false;
                if (!z) {
                }
            } catch (Throwable unused) {
            }
        }
    };

    /* JADX INFO: renamed from: x */
    public final int f5773x = 3;

    /* JADX INFO: renamed from: y */
    public volatile boolean f5774y = false;

    public C3805a(Context context) {
        this.f5751b = null;
        try {
            this.f5751b = context.getApplicationContext();
            m3211j();
        } catch (Throwable th) {
            C5628b.m17647a(th, "GeoFenceManger", "<init>");
        }
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x002c -> B:39:0x0031). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: j */
    public final void m3211j() {
        if (!this.f5764o) {
            this.f5764o = true;
        }
        if (this.f5763n) {
            return;
        }
        try {
            if (Looper.myLooper() == null) {
                this.f5757h = new c(this.f5751b.getMainLooper());
            } else {
                this.f5757h = new c();
            }
        } catch (Throwable th) {
            C5628b.m17647a(th, "GeoFenceManger", "init 1");
        }
        try {
            b bVar = new b("fenceActionThread");
            this.f5761l = bVar;
            bVar.setPriority(5);
            this.f5761l.start();
            this.f5760k = new a(this.f5761l.getLooper());
        } catch (Throwable th2) {
            C5628b.m17647a(th2, "GeoFenceManger", "init 2");
        }
        try {
            this.f5765p = new C3832b(this.f5751b);
            this.f5766q = new C3859c();
            this.f5770u = new AMapLocationClientOption();
            this.f5767r = new AMapLocationClient(this.f5751b);
            this.f5770u.setLocationCacheEnable(true);
            this.f5770u.setNeedAddress(false);
            this.f5767r.setLocationListener(this.f5772w);
            if (this.f5750a == null) {
                this.f5750a = new C5633g();
            }
        } catch (Throwable th3) {
            C5628b.m17647a(th3, "GeoFenceManger", "initBase");
        }
        this.f5763n = true;
        try {
            String str = this.f5753d;
            if (str != null && this.f5752c == null) {
                m3173a(str);
            }
        } catch (Throwable th4) {
            C5628b.m17647a(th4, "GeoFenceManger", "init 4");
        }
        if (f5749A) {
            return;
        }
        f5749A = true;
        C5633g.m17708a(this.f5751b, "O020", (JSONObject) null);
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.a$b */
    /* JADX INFO: compiled from: GeoFenceManager.java */
    public static class b extends HandlerThread {
        public b(String str) {
            super(str);
        }

        @Override // android.os.HandlerThread, java.lang.Thread, java.lang.Runnable
        public final void run() {
            try {
                super.run();
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.a$a */
    /* JADX INFO: compiled from: GeoFenceManager.java */
    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            try {
                switch (message.what) {
                    case 0:
                        C3805a.this.m3192b(message.getData());
                        break;
                    case 1:
                        C3805a.this.m3197c(message.getData());
                        break;
                    case 2:
                        C3805a.this.m3202e(message.getData());
                        break;
                    case 3:
                        C3805a.this.m3199d(message.getData());
                        break;
                    case 4:
                        C3805a.this.m3204f(message.getData());
                        break;
                    case 5:
                        C3805a.this.m3201e();
                        break;
                    case 6:
                        C3805a c3805a = C3805a.this;
                        c3805a.m3181a(c3805a.f5768s);
                        break;
                    case 7:
                        C3805a.this.m3198d();
                        break;
                    case 8:
                        C3805a.this.m3212j(message.getData());
                        break;
                    case 9:
                        C3805a.this.m3179a(message.getData());
                        break;
                    case 10:
                        C3805a.this.m3195c();
                        break;
                    case 11:
                        C3805a.this.m3208h(message.getData());
                        break;
                    case 12:
                        C3805a.this.m3206g(message.getData());
                        break;
                    case 13:
                        C3805a.this.m3205g();
                        break;
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.a$c */
    /* JADX INFO: compiled from: GeoFenceManager.java */
    public class c extends Handler {
        public c(Looper looper) {
            super(looper);
        }

        public c() {
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            try {
                Bundle data = message.getData();
                switch (message.what) {
                    case 1000:
                        C3805a.this.m3209i(data);
                        return;
                    case 1001:
                        try {
                            C3805a.this.m3193b((GeoFence) data.getParcelable("geoFence"));
                            return;
                        } catch (Throwable th) {
                            th.printStackTrace();
                            return;
                        }
                    case 1002:
                        try {
                            C3805a.this.m3196c(data.getInt(GeoFence.BUNDLE_KEY_LOCERRORCODE));
                            return;
                        } catch (Throwable th2) {
                            th2.printStackTrace();
                            return;
                        }
                    default:
                        return;
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final PendingIntent m3173a(String str) {
        ArrayList<GeoFence> arrayList;
        synchronized (this.f5775z) {
            try {
                Intent intent = new Intent(str);
                intent.setPackage(C3945fg.m4290c(this.f5751b));
                if (Build.VERSION.SDK_INT >= 31 && this.f5751b.getApplicationInfo().targetSdkVersion >= 31) {
                    this.f5752c = PendingIntent.getBroadcast(this.f5751b, 0, intent, UCExtension.EXTEND_INPUT_TYPE_IDCARD);
                } else {
                    this.f5752c = PendingIntent.getBroadcast(this.f5751b, 0, intent, 0);
                }
                this.f5753d = str;
                arrayList = this.f5756g;
            } finally {
            }
            if (arrayList != null && !arrayList.isEmpty()) {
                for (GeoFence geoFence : this.f5756g) {
                    geoFence.setPendingIntent(this.f5752c);
                    geoFence.setPendingIntentAction(this.f5753d);
                }
            }
        }
        return this.f5752c;
    }

    /* JADX INFO: renamed from: a */
    public final void m3176a(int i) {
        try {
            m3211j();
            if (i > 7 || i <= 0) {
                i = 1;
            }
            Bundle bundle = new Bundle();
            bundle.putInt("activatesAction", i);
            m3178a(9, bundle, 0L);
        } catch (Throwable th) {
            C5628b.m17647a(th, "GeoFenceManager", "setActivateAction");
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m3179a(Bundle bundle) {
        int i = 1;
        if (bundle != null) {
            try {
                i = bundle.getInt("activatesAction", 1);
            } catch (Throwable th) {
                C5628b.m17647a(th, "GeoFenceManager", "doSetActivatesAction");
                return;
            }
        }
        if (this.f5755f != i) {
            ArrayList<GeoFence> arrayList = this.f5756g;
            if (arrayList != null && !arrayList.isEmpty()) {
                for (GeoFence geoFence : this.f5756g) {
                    geoFence.setStatus(0);
                    geoFence.setEnterTime(-1L);
                }
            }
            m3216n();
        }
        this.f5755f = i;
    }

    /* JADX INFO: renamed from: a */
    public final void m3180a(GeoFenceListener geoFenceListener) {
        try {
            this.f5754e = geoFenceListener;
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m3182a(DPoint dPoint, float f, String str) {
        try {
            m3211j();
            Bundle bundle = new Bundle();
            bundle.putParcelable("centerPoint", dPoint);
            bundle.putFloat("fenceRadius", f);
            bundle.putString(GeoFence.BUNDLE_KEY_CUSTOMID, str);
            m3178a(0, bundle, 0L);
        } catch (Throwable th) {
            C5628b.m17647a(th, "GeoFenceManager", "addRoundGeoFence");
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m3192b(Bundle bundle) {
        String string;
        try {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
            String str = "";
            int iM3194c = 1;
            if (bundle == null || bundle.isEmpty()) {
                string = str;
            } else {
                DPoint dPoint = (DPoint) bundle.getParcelable("centerPoint");
                string = bundle.getString(GeoFence.BUNDLE_KEY_CUSTOMID);
                if (dPoint == null) {
                    str = string;
                    string = str;
                } else if (dPoint.getLatitude() > 90.0d || dPoint.getLatitude() < -90.0d || dPoint.getLongitude() > 180.0d || dPoint.getLongitude() < -180.0d) {
                    m3162a("添加围栏失败", 1, "经纬度错误，传入的纬度：" + dPoint.getLatitude() + "传入的经度:" + dPoint.getLongitude(), new String[0]);
                } else {
                    GeoFence geoFenceM3174a = m3174a(bundle, false);
                    iM3194c = m3194c(geoFenceM3174a);
                    if (iM3194c == 0) {
                        arrayList.add(geoFenceM3174a);
                    }
                }
            }
            Bundle bundle2 = new Bundle();
            bundle2.putInt("errorCode", iM3194c);
            bundle2.putParcelableArrayList("resultList", arrayList);
            bundle2.putString(GeoFence.BUNDLE_KEY_CUSTOMID, string);
            m3177a(1000, bundle2);
        } catch (Throwable th) {
            C5628b.m17647a(th, "GeoFenceManager", "doAddGeoFenceRound");
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m3187a(List<DPoint> list, String str) {
        try {
            m3211j();
            Bundle bundle = new Bundle();
            bundle.putParcelableArrayList("pointList", new ArrayList<>(list));
            bundle.putString(GeoFence.BUNDLE_KEY_CUSTOMID, str);
            m3178a(1, bundle, 0L);
        } catch (Throwable th) {
            C5628b.m17647a(th, "GeoFenceManager", "addPolygonGeoFence");
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m3197c(Bundle bundle) {
        GeoFence geoFenceM3174a;
        try {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
            String str = "";
            int iM3194c = 1;
            if (bundle != null && !bundle.isEmpty()) {
                ArrayList parcelableArrayList = bundle.getParcelableArrayList("pointList");
                String string = bundle.getString(GeoFence.BUNDLE_KEY_CUSTOMID);
                if (parcelableArrayList != null && parcelableArrayList.size() > 2 && (iM3194c = m3194c((geoFenceM3174a = m3174a(bundle, true)))) == 0) {
                    arrayList.add(geoFenceM3174a);
                }
                str = string;
            }
            Bundle bundle2 = new Bundle();
            bundle2.putString(GeoFence.BUNDLE_KEY_CUSTOMID, str);
            bundle2.putInt("errorCode", iM3194c);
            bundle2.putParcelableArrayList("resultList", arrayList);
            m3177a(1000, bundle2);
        } catch (Throwable th) {
            C5628b.m17647a(th, "GeoFenceManager", "doAddGeoFencePolygon");
        }
    }

    /* JADX INFO: renamed from: a */
    public final GeoFence m3174a(Bundle bundle, boolean z) {
        GeoFence geoFence = new GeoFence();
        ArrayList arrayList = new ArrayList();
        DPoint dPoint = new DPoint();
        if (z) {
            geoFence.setType(1);
            arrayList = bundle.getParcelableArrayList("pointList");
            if (arrayList != null) {
                dPoint = m3168b(arrayList);
            }
            geoFence.setMaxDis2Center(m3167b(dPoint, arrayList));
            geoFence.setMinDis2Center(m3160a(dPoint, arrayList));
        } else {
            geoFence.setType(0);
            dPoint = (DPoint) bundle.getParcelable("centerPoint");
            if (dPoint != null) {
                arrayList.add(dPoint);
            }
            float f = bundle.getFloat("fenceRadius", 1000.0f);
            float f2 = f > 0.0f ? f : 1000.0f;
            geoFence.setRadius(f2);
            geoFence.setMinDis2Center(f2);
            geoFence.setMaxDis2Center(f2);
        }
        geoFence.setActivatesAction(this.f5755f);
        geoFence.setCustomId(bundle.getString(GeoFence.BUNDLE_KEY_CUSTOMID));
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(arrayList);
        geoFence.setPointList(arrayList2);
        geoFence.setCenter(dPoint);
        geoFence.setPendingIntentAction(this.f5753d);
        geoFence.setExpiration(-1L);
        geoFence.setPendingIntent(this.f5752c);
        StringBuilder sb = new StringBuilder();
        sb.append(C3859c.m3633a());
        geoFence.setFenceId(sb.toString());
        C5633g c5633g = this.f5750a;
        if (c5633g != null) {
            c5633g.m17717a(this.f5751b, 2);
        }
        return geoFence;
    }

    /* JADX INFO: renamed from: a */
    public final void m3184a(String str, String str2, DPoint dPoint, float f, int i, String str3) {
        try {
            m3211j();
            if (f <= 0.0f || f > 50000.0f) {
                f = 3000.0f;
            }
            if (i <= 0) {
                i = 10;
            }
            if (i > 25) {
                i = 25;
            }
            Bundle bundle = new Bundle();
            bundle.putString("keyWords", str);
            bundle.putString("poiType", str2);
            bundle.putParcelable("centerPoint", dPoint);
            bundle.putFloat("aroundRadius", f);
            bundle.putInt("searchSize", i);
            bundle.putString(GeoFence.BUNDLE_KEY_CUSTOMID, str3);
            m3178a(3, bundle, 0L);
        } catch (Throwable th) {
            C5628b.m17647a(th, "GeoFenceManager", "addNearbyGeoFence");
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m3199d(Bundle bundle) {
        m3191b(2, bundle);
    }

    /* JADX INFO: renamed from: a */
    public final void m3185a(String str, String str2, String str3, int i, String str4) {
        try {
            m3211j();
            if (i <= 0) {
                i = 10;
            }
            if (i > 25) {
                i = 25;
            }
            Bundle bundle = new Bundle();
            bundle.putString("keyWords", str);
            bundle.putString("poiType", str2);
            bundle.putString(DistrictSearchQuery.KEYWORDS_CITY, str3);
            bundle.putInt("searchSize", i);
            bundle.putString(GeoFence.BUNDLE_KEY_CUSTOMID, str4);
            m3178a(2, bundle, 0L);
        } catch (Throwable th) {
            C5628b.m17647a(th, "GeoFenceManager", "addKeywordGeoFence");
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m3202e(Bundle bundle) {
        m3191b(1, bundle);
    }

    /* JADX INFO: renamed from: a */
    public final void m3183a(String str, String str2) {
        try {
            m3211j();
            Bundle bundle = new Bundle();
            bundle.putString("keyWords", str);
            bundle.putString(GeoFence.BUNDLE_KEY_CUSTOMID, str2);
            m3178a(4, bundle, 0L);
        } catch (Throwable th) {
            C5628b.m17647a(th, "GeoFenceManager", "addDistricetGeoFence");
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m3204f(Bundle bundle) {
        m3191b(3, bundle);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m3163a(int i, String str, String str2, DPoint dPoint) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (i != 1) {
            if (i == 2) {
                if (dPoint == null) {
                    return false;
                }
                if (dPoint.getLatitude() > 90.0d || dPoint.getLatitude() < -90.0d || dPoint.getLongitude() > 180.0d || dPoint.getLongitude() < -180.0d) {
                    m3162a("添加围栏失败", 0, "经纬度错误，传入的纬度：" + dPoint.getLatitude() + "传入的经度:" + dPoint.getLongitude(), new String[0]);
                    return false;
                }
            }
        } else if (TextUtils.isEmpty(str2)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0153  */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m3191b(int i, Bundle bundle) {
        String str;
        int iM3172a;
        String str2;
        int i2;
        int i3;
        int i4;
        String strM3479a;
        int iM3171d;
        Bundle bundle2 = new Bundle();
        try {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
            if (bundle != null) {
                try {
                    if (bundle.isEmpty()) {
                        str2 = "errorCode";
                        i2 = 1;
                    } else {
                        List<GeoFence> arrayList2 = new ArrayList<>();
                        String string = bundle.getString(GeoFence.BUNDLE_KEY_CUSTOMID);
                        String string2 = bundle.getString("keyWords");
                        String string3 = bundle.getString(DistrictSearchQuery.KEYWORDS_CITY);
                        String string4 = bundle.getString("poiType");
                        DPoint dPoint = (DPoint) bundle.getParcelable("centerPoint");
                        int i5 = bundle.getInt("searchSize", 10);
                        float f = bundle.getFloat("aroundRadius", 3000.0f);
                        if (!m3163a(i, string2, string4, dPoint)) {
                            str2 = "errorCode";
                            iM3172a = 1;
                        } else {
                            Bundle bundle3 = new Bundle();
                            bundle3.putString(GeoFence.BUNDLE_KEY_CUSTOMID, string);
                            bundle3.putString("pendingIntentAction", this.f5753d);
                            bundle3.putLong("expiration", -1L);
                            bundle3.putInt("activatesAction", this.f5755f);
                            try {
                                if (i == 1) {
                                    str2 = "errorCode";
                                    i3 = 2;
                                    i4 = 3;
                                    bundle3.putFloat("fenceRadius", 1000.0f);
                                    strM3479a = this.f5765p.m3479a(this.f5751b, "http://restsdk.amap.com/v3/place/text?", string2, string4, string3, String.valueOf(i5));
                                } else if (i == 2) {
                                    double dM17760b = C5635i.m17760b(dPoint.getLatitude());
                                    double dM17760b2 = C5635i.m17760b(dPoint.getLongitude());
                                    int iIntValue = Float.valueOf(f).intValue();
                                    bundle3.putFloat("fenceRadius", 200.0f);
                                    str2 = "errorCode";
                                    i3 = 2;
                                    strM3479a = this.f5765p.m3480a(this.f5751b, "http://restsdk.amap.com/v3/place/around?", string2, string4, String.valueOf(i5), String.valueOf(dM17760b), String.valueOf(dM17760b2), String.valueOf(iIntValue));
                                    i4 = 3;
                                } else {
                                    strM3479a = i != 3 ? null : this.f5765p.m3478a(this.f5751b, "http://restsdk.amap.com/v3/config/district?", string2);
                                    str2 = "errorCode";
                                    i3 = 2;
                                    i4 = 3;
                                }
                                if (strM3479a != null) {
                                    int iM3632a = 1 == i ? C3859c.m3632a(strM3479a, arrayList2, bundle3) : 0;
                                    if (i3 == i) {
                                        iM3632a = C3859c.m3634b(strM3479a, arrayList2, bundle3);
                                    }
                                    if (i4 == i) {
                                        iM3632a = this.f5766q.m3636c(strM3479a, arrayList2, bundle3);
                                    }
                                    if (iM3632a == 10000) {
                                        if (arrayList2.isEmpty()) {
                                            iM3171d = 16;
                                        } else {
                                            iM3172a = m3172a(arrayList2);
                                            if (iM3172a == 0) {
                                                try {
                                                    arrayList.addAll(arrayList2);
                                                } catch (Throwable th) {
                                                    th = th;
                                                    str = str2;
                                                    try {
                                                        C5628b.m17647a(th, "GeoFenceManager", "doAddGeoFenceNearby");
                                                        bundle2.putInt(str, 8);
                                                        m3177a(1000, bundle2);
                                                        return;
                                                    } catch (Throwable th2) {
                                                        bundle2.putInt(str, iM3172a);
                                                        m3177a(1000, bundle2);
                                                        throw th2;
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        iM3171d = m3171d(iM3632a);
                                    }
                                    iM3172a = iM3171d;
                                } else {
                                    iM3172a = 4;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                str = "errorCode";
                                iM3172a = 0;
                                C5628b.m17647a(th, "GeoFenceManager", "doAddGeoFenceNearby");
                                bundle2.putInt(str, 8);
                                m3177a(1000, bundle2);
                                return;
                            }
                        }
                        bundle2.putString(GeoFence.BUNDLE_KEY_CUSTOMID, string);
                        bundle2.putParcelableArrayList("resultList", arrayList);
                        i2 = iM3172a;
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            }
            bundle2.putInt(str2, i2);
            m3177a(1000, bundle2);
        } catch (Throwable th5) {
            th = th5;
            str = "errorCode";
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m3175a() {
        try {
            this.f5764o = false;
            m3178a(10, (Bundle) null, 0L);
        } catch (Throwable th) {
            C5628b.m17647a(th, "GeoFenceManager", "removeGeoFence");
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m3188a(GeoFence geoFence) {
        try {
            ArrayList<GeoFence> arrayList = this.f5756g;
            if (arrayList != null && !arrayList.isEmpty()) {
                if (!this.f5756g.contains(geoFence)) {
                    return false;
                }
                if (this.f5756g.size() == 1) {
                    this.f5764o = false;
                }
                Bundle bundle = new Bundle();
                bundle.putParcelable("fc", geoFence);
                m3178a(11, bundle, 0L);
                return true;
            }
            this.f5764o = false;
            m3178a(10, (Bundle) null, 0L);
            return true;
        } catch (Throwable th) {
            C5628b.m17647a(th, "GeoFenceManager", "removeGeoFence(GeoFence)");
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m3186a(String str, boolean z) {
        try {
            m3211j();
            Bundle bundle = new Bundle();
            bundle.putString("fid", str);
            bundle.putBoolean("ab", z);
            m3178a(12, bundle, 0L);
        } catch (Throwable th) {
            C5628b.m17647a(th, "GeoFenceManager", "setGeoFenceAble");
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m3206g(Bundle bundle) {
        if (bundle != null) {
            try {
                if (bundle.isEmpty()) {
                    return;
                }
                String string = bundle.getString("fid");
                if (TextUtils.isEmpty(string)) {
                    return;
                }
                boolean z = bundle.getBoolean("ab", true);
                ArrayList<GeoFence> arrayList = this.f5756g;
                if (arrayList != null && !arrayList.isEmpty()) {
                    Iterator<GeoFence> it = this.f5756g.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        GeoFence next = it.next();
                        if (next.getFenceId().equals(string)) {
                            next.setAble(z);
                            break;
                        }
                    }
                }
                if (!z) {
                    if (m3213k()) {
                        m3205g();
                        return;
                    }
                    return;
                }
                m3216n();
            } catch (Throwable th) {
                C5628b.m17647a(th, "GeoFenceManager", "doSetGeoFenceAble");
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public final boolean m3213k() {
        ArrayList<GeoFence> arrayList = this.f5756g;
        if (arrayList == null || arrayList.isEmpty()) {
            return true;
        }
        Iterator<GeoFence> it = this.f5756g.iterator();
        while (it.hasNext()) {
            if (it.next().isAble()) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public final List<GeoFence> m3189b() {
        try {
            if (this.f5756g == null) {
                this.f5756g = new ArrayList<>();
            }
            return (ArrayList) this.f5756g.clone();
        } catch (Throwable unused) {
            return new ArrayList();
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m3208h(Bundle bundle) {
        try {
            if (this.f5756g != null) {
                GeoFence geoFence = (GeoFence) bundle.getParcelable("fc");
                if (this.f5756g.contains(geoFence)) {
                    this.f5756g.remove(geoFence);
                }
                if (this.f5756g.size() <= 0) {
                    m3195c();
                } else {
                    m3216n();
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m3195c() {
        try {
            if (!this.f5763n) {
                return;
            }
            ArrayList<GeoFence> arrayList = this.f5756g;
            if (arrayList != null) {
                arrayList.clear();
                this.f5756g = null;
            }
            if (this.f5764o) {
                return;
            }
            m3215m();
            AMapLocationClient aMapLocationClient = this.f5767r;
            if (aMapLocationClient != null) {
                aMapLocationClient.stopLocation();
                this.f5767r.onDestroy();
            }
            this.f5767r = null;
            b bVar = this.f5761l;
            if (bVar != null) {
                bVar.quitSafely();
            }
            this.f5761l = null;
            this.f5765p = null;
            synchronized (this.f5775z) {
                try {
                    PendingIntent pendingIntent = this.f5752c;
                    if (pendingIntent != null) {
                        pendingIntent.cancel();
                    }
                    this.f5752c = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
            m3214l();
            C5633g c5633g = this.f5750a;
            if (c5633g != null) {
                c5633g.m17719b(this.f5751b);
            }
        } catch (Throwable unused) {
        }
        this.f5762m = false;
        this.f5763n = false;
    }

    /* JADX INFO: renamed from: l */
    public final void m3214l() {
        try {
            synchronized (this.f5759j) {
                try {
                    c cVar = this.f5757h;
                    if (cVar != null) {
                        cVar.removeCallbacksAndMessages(null);
                    }
                    this.f5757h = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            C5628b.m17647a(th2, "GeoFenceManager", "destroyResultHandler");
        }
    }

    /* JADX INFO: renamed from: c */
    public final int m3194c(GeoFence geoFence) {
        try {
            if (this.f5756g == null) {
                this.f5756g = new ArrayList<>();
            }
            if (this.f5756g.contains(geoFence)) {
                return 17;
            }
            this.f5756g.add(geoFence);
            return 0;
        } catch (Throwable th) {
            C5628b.m17647a(th, "GeoFenceManager", "addGeoFence2List");
            m3162a("添加围栏失败", 8, th.getMessage(), new String[0]);
            return 8;
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m3172a(List<GeoFence> list) {
        try {
            if (this.f5756g == null) {
                this.f5756g = new ArrayList<>();
            }
            Iterator<GeoFence> it = list.iterator();
            while (it.hasNext()) {
                m3194c(it.next());
            }
            return 0;
        } catch (Throwable th) {
            C5628b.m17647a(th, "GeoFenceManager", "addGeoFenceList");
            m3162a("添加围栏失败", 8, th.getMessage(), new String[0]);
            return 8;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m3178a(int i, Bundle bundle, long j) {
        try {
            synchronized (this.f5758i) {
                try {
                    a aVar = this.f5760k;
                    if (aVar != null) {
                        Message messageObtainMessage = aVar.obtainMessage();
                        messageObtainMessage.what = i;
                        messageObtainMessage.setData(bundle);
                        this.f5760k.sendMessageDelayed(messageObtainMessage, j);
                    }
                } finally {
                }
            }
        } catch (Throwable th) {
            C5628b.m17647a(th, "GeoFenceManager", "sendActionHandlerMessage");
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m3190b(int i) {
        try {
            synchronized (this.f5758i) {
                try {
                    a aVar = this.f5760k;
                    if (aVar != null) {
                        aVar.removeMessages(i);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            C5628b.m17647a(th2, "GeoFenceManager", "removeActionHandlerMessage");
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m3215m() {
        try {
            synchronized (this.f5758i) {
                try {
                    a aVar = this.f5760k;
                    if (aVar != null) {
                        aVar.removeCallbacksAndMessages(null);
                    }
                    this.f5760k = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            C5628b.m17647a(th2, "GeoFenceManager", "destroyActionHandler");
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m3177a(int i, Bundle bundle) {
        try {
            synchronized (this.f5759j) {
                try {
                    c cVar = this.f5757h;
                    if (cVar != null) {
                        Message messageObtainMessage = cVar.obtainMessage();
                        messageObtainMessage.what = i;
                        messageObtainMessage.setData(bundle);
                        this.f5757h.sendMessage(messageObtainMessage);
                    }
                } finally {
                }
            }
        } catch (Throwable th) {
            C5628b.m17647a(th, "GeoFenceManager", "sendResultHandlerMessage");
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m3209i(Bundle bundle) {
        if (bundle != null) {
            try {
                if (bundle.isEmpty()) {
                    return;
                }
                int i = bundle.getInt("errorCode");
                ArrayList parcelableArrayList = bundle.getParcelableArrayList("resultList");
                if (parcelableArrayList == null) {
                    parcelableArrayList = new ArrayList();
                }
                String string = bundle.getString(GeoFence.BUNDLE_KEY_CUSTOMID);
                if (string == null) {
                    string = "";
                }
                GeoFenceListener geoFenceListener = this.f5754e;
                if (geoFenceListener != null) {
                    geoFenceListener.onGeoFenceCreateFinished((ArrayList) parcelableArrayList.clone(), i, string);
                }
                if (i == 0) {
                    m3216n();
                }
            } catch (Throwable th) {
                C5628b.m17647a(th, "GeoFenceManager", "resultAddGeoFenceFinished");
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m3216n() {
        if (this.f5774y || this.f5760k == null) {
            return;
        }
        if (m3218p()) {
            m3178a(6, (Bundle) null, 0L);
            m3178a(5, (Bundle) null, 0L);
        } else {
            m3190b(7);
            m3178a(7, (Bundle) null, 0L);
        }
    }

    /* JADX INFO: renamed from: a */
    public static Bundle m3161a(GeoFence geoFence, String str, String str2, int i, int i2) {
        Bundle bundle = new Bundle();
        if (str == null) {
            str = "";
        }
        bundle.putString(GeoFence.BUNDLE_KEY_FENCEID, str);
        bundle.putString(GeoFence.BUNDLE_KEY_CUSTOMID, str2);
        bundle.putInt("event", i);
        bundle.putInt(GeoFence.BUNDLE_KEY_LOCERRORCODE, i2);
        bundle.putParcelable(GeoFence.BUNDLE_KEY_FENCE, geoFence);
        return bundle;
    }

    /* JADX INFO: renamed from: c */
    public final void m3196c(int i) {
        try {
            if (this.f5751b != null) {
                synchronized (this.f5775z) {
                    try {
                        if (this.f5752c == null) {
                            return;
                        }
                        Intent intent = new Intent();
                        intent.putExtras(m3161a((GeoFence) null, (String) null, (String) null, 4, i));
                        this.f5752c.send(this.f5751b, 0, intent);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        } catch (Throwable th2) {
            C5628b.m17647a(th2, "GeoFenceManager", "resultRemindLocationError");
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m3193b(GeoFence geoFence) {
        try {
            synchronized (this.f5775z) {
                try {
                    if (this.f5751b != null) {
                        if (this.f5752c == null && geoFence.getPendingIntent() == null) {
                            return;
                        }
                        Intent intent = new Intent();
                        intent.putExtras(m3161a(geoFence, geoFence.getFenceId(), geoFence.getCustomId(), geoFence.getStatus(), 0));
                        String str = this.f5753d;
                        if (str != null) {
                            intent.setAction(str);
                        }
                        intent.setPackage(C3945fg.m4290c(this.f5751b));
                        if (geoFence.getPendingIntent() != null) {
                            geoFence.getPendingIntent().send(this.f5751b, 0, intent);
                        } else {
                            this.f5752c.send(this.f5751b, 0, intent);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            C5628b.m17647a(th2, "GeoFenceManager", "resultTriggerGeoFence");
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m3181a(AMapLocation aMapLocation) {
        ArrayList<GeoFence> arrayList;
        try {
            if (this.f5774y || (arrayList = this.f5756g) == null || arrayList.isEmpty() || aMapLocation == null || aMapLocation.getErrorCode() != 0) {
                return;
            }
            for (GeoFence geoFence : this.f5756g) {
                if (geoFence.isAble() && m3169b(aMapLocation, geoFence) && m3164a(geoFence, this.f5755f)) {
                    geoFence.setCurrentLocation(aMapLocation);
                    m3200d(geoFence);
                }
            }
        } catch (Throwable th) {
            C5628b.m17647a(th, "GeoFenceManager", "doCheckFence");
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m3200d(GeoFence geoFence) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("geoFence", geoFence);
        m3177a(1001, bundle);
    }

    /* JADX INFO: renamed from: d */
    public final void m3198d() {
        try {
            if (this.f5767r != null) {
                m3217o();
                this.f5770u.setOnceLocation(true);
                this.f5767r.setLocationOption(this.f5770u);
                this.f5767r.startLocation();
            }
        } catch (Throwable th) {
            C5628b.m17647a(th, "GeoFenceManager", "doStartOnceLocation");
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m3217o() {
        try {
            if (this.f5762m) {
                m3190b(8);
            }
            AMapLocationClient aMapLocationClient = this.f5767r;
            if (aMapLocationClient != null) {
                aMapLocationClient.stopLocation();
            }
            this.f5762m = false;
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m3212j(Bundle bundle) {
        try {
            if (this.f5767r != null) {
                long j = 2000;
                if (bundle != null && !bundle.isEmpty()) {
                    j = bundle.getLong("interval", 2000L);
                }
                this.f5770u.setOnceLocation(false);
                this.f5770u.setInterval(j);
                this.f5767r.setLocationOption(this.f5770u);
                if (this.f5762m) {
                    return;
                }
                this.f5767r.stopLocation();
                this.f5767r.startLocation();
                this.f5762m = true;
            }
        } catch (Throwable th) {
            C5628b.m17647a(th, "GeoFenceManager", "doStartContinueLocation");
        }
    }

    /* JADX INFO: renamed from: p */
    public final boolean m3218p() {
        return this.f5768s != null && C5635i.m17751a(this.f5768s) && C5635i.m17762b() - this.f5769t < 10000;
    }

    /* JADX INFO: renamed from: e */
    public final void m3201e() {
        try {
            if (!this.f5774y && C5635i.m17751a(this.f5768s)) {
                float fM3159a = m3159a(this.f5768s, this.f5756g);
                if (fM3159a == Float.MAX_VALUE) {
                    return;
                }
                if (fM3159a < 1000.0f) {
                    m3190b(7);
                    Bundle bundle = new Bundle();
                    bundle.putLong("interval", 2000L);
                    m3178a(8, bundle, 500L);
                    return;
                }
                if (fM3159a < 5000.0f) {
                    m3217o();
                    m3190b(7);
                    m3178a(7, (Bundle) null, 10000L);
                } else {
                    m3217o();
                    m3190b(7);
                    m3178a(7, (Bundle) null, (long) (((fM3159a - 4000.0f) / 100.0f) * 1000.0f));
                }
            }
        } catch (Throwable th) {
            C5628b.m17647a(th, "GeoFenceManager", "doCheckLocationPolicy");
        }
    }

    /* JADX INFO: renamed from: b */
    public static DPoint m3168b(List<DPoint> list) {
        DPoint dPoint = new DPoint();
        if (list == null) {
            return dPoint;
        }
        try {
            double latitude = 0.0d;
            double longitude = 0.0d;
            for (DPoint dPoint2 : list) {
                latitude += dPoint2.getLatitude();
                longitude += dPoint2.getLongitude();
            }
            return new DPoint(C5635i.m17760b(latitude / ((double) list.size())), C5635i.m17760b(longitude / ((double) list.size())));
        } catch (Throwable th) {
            C5628b.m17647a(th, "GeoFenceUtil", "getPolygonCenter");
            return dPoint;
        }
    }

    /* JADX INFO: renamed from: a */
    public static float m3159a(AMapLocation aMapLocation, List<GeoFence> list) {
        float fMin = Float.MAX_VALUE;
        if (aMapLocation != null && aMapLocation.getErrorCode() == 0 && list != null && !list.isEmpty()) {
            DPoint dPoint = new DPoint(aMapLocation.getLatitude(), aMapLocation.getLongitude());
            for (GeoFence geoFence : list) {
                if (geoFence.isAble()) {
                    float fM17738a = C5635i.m17738a(dPoint, geoFence.getCenter());
                    if (fM17738a > geoFence.getMinDis2Center() && fM17738a < geoFence.getMaxDis2Center()) {
                        return 0.0f;
                    }
                    if (fM17738a > geoFence.getMaxDis2Center()) {
                        fMin = Math.min(fMin, fM17738a - geoFence.getMaxDis2Center());
                    }
                    if (fM17738a < geoFence.getMinDis2Center()) {
                        fMin = Math.min(fMin, geoFence.getMinDis2Center() - fM17738a);
                    }
                }
            }
        }
        return fMin;
    }

    /* JADX INFO: renamed from: a */
    public static float m3160a(DPoint dPoint, List<DPoint> list) {
        float fMin = Float.MAX_VALUE;
        if (dPoint != null && list != null && !list.isEmpty()) {
            Iterator<DPoint> it = list.iterator();
            while (it.hasNext()) {
                fMin = Math.min(fMin, C5635i.m17738a(dPoint, it.next()));
            }
        }
        return fMin;
    }

    /* JADX INFO: renamed from: b */
    public static float m3167b(DPoint dPoint, List<DPoint> list) {
        float fMax = Float.MIN_VALUE;
        if (dPoint != null && list != null && !list.isEmpty()) {
            Iterator<DPoint> it = list.iterator();
            while (it.hasNext()) {
                fMax = Math.max(fMax, C5635i.m17738a(dPoint, it.next()));
            }
        }
        return fMax;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m3166a(AMapLocation aMapLocation, DPoint dPoint, float f) {
        return C5635i.m17739a(new double[]{dPoint.getLatitude(), dPoint.getLongitude(), aMapLocation.getLatitude(), aMapLocation.getLongitude()}) <= f;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m3170b(AMapLocation aMapLocation, List<DPoint> list) {
        if (list.size() < 3) {
            return false;
        }
        return C5628b.m17651a(new DPoint(aMapLocation.getLatitude(), aMapLocation.getLongitude()), list);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0029 A[Catch: all -> 0x0045, TryCatch #0 {all -> 0x0045, blocks: (B:3:0x0001, B:6:0x0009, B:8:0x000f, B:10:0x0019, B:18:0x0029, B:19:0x0031, B:21:0x0037, B:26:0x0047), top: B:32:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047 A[Catch: all -> 0x0045, TRY_LEAVE, TryCatch #0 {all -> 0x0045, blocks: (B:3:0x0001, B:6:0x0009, B:8:0x000f, B:10:0x0019, B:18:0x0029, B:19:0x0031, B:21:0x0037, B:26:0x0047), top: B:32:0x0001 }] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m3165a(AMapLocation aMapLocation, GeoFence geoFence) {
        boolean z = false;
        try {
            if (C5635i.m17751a(aMapLocation) && geoFence != null && geoFence.getPointList() != null && !geoFence.getPointList().isEmpty()) {
                int type = geoFence.getType();
                if (type == 0) {
                    if (m3166a(aMapLocation, geoFence.getCenter(), geoFence.getRadius())) {
                        return true;
                    }
                } else if (type == 1) {
                    Iterator<List<DPoint>> it = geoFence.getPointList().iterator();
                    while (it.hasNext()) {
                        if (m3170b(aMapLocation, it.next())) {
                            z = true;
                        }
                    }
                } else if (type != 2) {
                    if (type != 3) {
                    }
                }
            }
        } catch (Throwable th) {
            C5628b.m17647a(th, "Utils", "isInGeoFence");
        }
        return z;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m3169b(AMapLocation aMapLocation, GeoFence geoFence) {
        boolean z = false;
        try {
            if (m3165a(aMapLocation, geoFence)) {
                if (geoFence.getEnterTime() == -1) {
                    if (geoFence.getStatus() != 1) {
                        geoFence.setEnterTime(C5635i.m17762b());
                        geoFence.setStatus(1);
                        return true;
                    }
                } else if (geoFence.getStatus() != 3 && C5635i.m17762b() - geoFence.getEnterTime() > 600000) {
                    geoFence.setStatus(3);
                    return true;
                }
            } else if (geoFence.getStatus() != 2) {
                try {
                    geoFence.setStatus(2);
                    geoFence.setEnterTime(-1L);
                    z = true;
                } catch (Throwable th) {
                    th = th;
                    z = true;
                    C5628b.m17647a(th, "Utils", "isFenceStatusChanged");
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0030  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m3164a(GeoFence geoFence, int i) {
        boolean z;
        boolean z2 = false;
        if ((i & 1) == 1) {
            try {
                if (geoFence.getStatus() == 1) {
                    z2 = true;
                }
            } catch (Throwable th) {
                C5628b.m17647a(th, "Utils", "remindStatus");
                return z2;
            }
        }
        if ((i & 2) == 2 && geoFence.getStatus() == 2) {
            z2 = true;
        }
        if ((i & 4) == 4) {
            z = geoFence.getStatus() != 3 ? z2 : true;
        }
        return z;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:17:0x001d A[PHI: r2
  0x001d: PHI (r2v3 int) = (r2v2 int), (r2v4 int) binds: [B:14:0x0015, B:16:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m3171d(int i) {
        if (i != 1) {
            int i2 = 7;
            if (i != 7 && i != 4 && i != 5 && i != 16 && i != 17) {
                switch (i) {
                    case 10000:
                        i = 0;
                        break;
                    case 10001:
                    case 10002:
                    case 10007:
                    case 10008:
                    case AKAbilityErrorCode.ABILITY_ERROR_CODE_ENGINE_STORAGE_SET_ERROR /* 10009 */:
                    case 10012:
                    case 10013:
                        i = i2;
                        break;
                    case 10003:
                    case 10004:
                    case 10005:
                    case 10006:
                    case 10010:
                    case 10011:
                    case 10014:
                    case AKAbilityErrorCode.ABILITY_ERROR_CODE_INVALID_PARAM_ERROR /* 10015 */:
                    case 10016:
                    case PtgErrorCode.SDK_RESOURCE_ERROR /* 10017 */:
                        i = 4;
                        break;
                    default:
                        i2 = 8;
                        switch (i) {
                            case 20000:
                            case 20001:
                            case 20002:
                                i = 1;
                                break;
                        }
                        break;
                }
            }
        }
        if (i != 0) {
            m3162a("添加围栏失败", i, "searchErrCode is ".concat(String.valueOf(i)), new String[0]);
        }
        return i;
    }

    /* JADX INFO: renamed from: a */
    public static void m3162a(String str, int i, String str2, String... strArr) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("===========================================\n");
        stringBuffer.append("              " + str + "                ");
        stringBuffer.append("\n");
        stringBuffer.append("-------------------------------------------\n");
        stringBuffer.append("errorCode:".concat(String.valueOf(i)));
        stringBuffer.append("\n");
        stringBuffer.append("错误信息:".concat(String.valueOf(str2)));
        stringBuffer.append("\n");
        if (strArr.length > 0) {
            for (String str3 : strArr) {
                stringBuffer.append(str3);
                stringBuffer.append("\n");
            }
        }
        stringBuffer.append("===========================================\n");
        Log.i("fenceErrLog", stringBuffer.toString());
    }

    /* JADX INFO: renamed from: f */
    public final void m3203f() {
        try {
            m3211j();
            this.f5774y = true;
            m3178a(13, (Bundle) null, 0L);
        } catch (Throwable th) {
            C5628b.m17647a(th, "GeoFenceManager", "pauseGeoFence");
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m3205g() {
        try {
            m3190b(7);
            m3190b(8);
            AMapLocationClient aMapLocationClient = this.f5767r;
            if (aMapLocationClient != null) {
                aMapLocationClient.stopLocation();
            }
            this.f5762m = false;
        } catch (Throwable th) {
            C5628b.m17647a(th, "GeoFenceManager", "doPauseGeoFence");
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m3207h() {
        try {
            m3211j();
            if (this.f5774y) {
                this.f5774y = false;
                m3216n();
            }
        } catch (Throwable th) {
            C5628b.m17647a(th, "GeoFenceManager", "resumeGeoFence");
        }
    }

    /* JADX INFO: renamed from: i */
    public final boolean m3210i() {
        return this.f5774y;
    }
}
