package com.amap.api.col.p0933l;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.Process;
import android.text.TextUtils;
import com.alipay.mobile.bqcscanservice.BQCCameraParam;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClientOption;
import com.amap.api.services.geocoder.GeocodeSearch;
import com.anythink.core.common.p157m.C4902f;
import com.autonavi.aps.amapapi.C5601a;
import com.autonavi.aps.amapapi.C5602b;
import com.autonavi.aps.amapapi.model.C5607a;
import com.autonavi.aps.amapapi.utils.C5627a;
import com.autonavi.aps.amapapi.utils.C5628b;
import com.autonavi.aps.amapapi.utils.C5631e;
import com.autonavi.aps.amapapi.utils.C5633g;
import com.autonavi.aps.amapapi.utils.C5635i;
import com.taobao.android.weex_ability.modules.WXAPMModule;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: renamed from: com.amap.api.col.3l.e */
/* JADX INFO: compiled from: ApsManager.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3911e {

    /* JADX INFO: renamed from: g */
    public static boolean f6337g = false;

    /* JADX INFO: renamed from: e */
    public Context f6342e;

    /* JADX INFO: renamed from: w */
    public List<Messenger> f6359w;

    /* JADX INFO: renamed from: o */
    public boolean f6351o = false;

    /* JADX INFO: renamed from: p */
    public boolean f6352p = false;

    /* JADX INFO: renamed from: a */
    public String f6338a = null;

    /* JADX INFO: renamed from: b */
    public b f6339b = null;

    /* JADX INFO: renamed from: q */
    public long f6353q = 0;

    /* JADX INFO: renamed from: r */
    public long f6354r = 0;

    /* JADX INFO: renamed from: s */
    public C5607a f6355s = null;

    /* JADX INFO: renamed from: c */
    public AMapLocation f6340c = null;

    /* JADX INFO: renamed from: t */
    public long f6356t = 0;

    /* JADX INFO: renamed from: u */
    public int f6357u = 0;

    /* JADX INFO: renamed from: d */
    public a f6341d = null;

    /* JADX INFO: renamed from: v */
    public C4046j f6358v = null;

    /* JADX INFO: renamed from: f */
    public C5602b f6343f = null;

    /* JADX INFO: renamed from: h */
    public HashMap<Messenger, Long> f6344h = new HashMap<>();

    /* JADX INFO: renamed from: i */
    public C5633g f6345i = null;

    /* JADX INFO: renamed from: j */
    public long f6346j = 0;

    /* JADX INFO: renamed from: k */
    public long f6347k = 0;

    /* JADX INFO: renamed from: l */
    public String f6348l = null;

    /* JADX INFO: renamed from: x */
    public boolean f6360x = true;

    /* JADX INFO: renamed from: y */
    public String f6361y = "";

    /* JADX INFO: renamed from: m */
    public AMapLocationClientOption f6349m = null;

    /* JADX INFO: renamed from: n */
    public AMapLocationClientOption f6350n = new AMapLocationClientOption();

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ C5607a m4006b(String str) {
        return m3998a(10, str);
    }

    public C3911e(Context context) {
        this.f6342e = null;
        this.f6342e = context;
    }

    /* JADX INFO: renamed from: a */
    public final void m4011a() {
        try {
            this.f6345i = new C5633g();
            b bVar = new b("amapLocCoreThread");
            this.f6339b = bVar;
            bVar.setPriority(5);
            this.f6339b.start();
            this.f6341d = new a(this.f6339b.getLooper());
            this.f6359w = new ArrayList();
        } catch (Throwable th) {
            C5628b.m17647a(th, "ApsServiceCore", "onCreate");
        }
    }

    /* JADX INFO: renamed from: b */
    public final Handler m4021b() {
        return this.f6341d;
    }

    /* JADX INFO: renamed from: a */
    public final void m4012a(Intent intent) {
        a aVar;
        if (!"true".equals(intent.getStringExtra("as")) || (aVar = this.f6341d) == null) {
            return;
        }
        aVar.sendEmptyMessageDelayed(9, 100L);
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.e$b */
    /* JADX INFO: compiled from: ApsManager.java */
    public class b extends HandlerThread {
        public b(String str) {
            super(str);
        }

        @Override // android.os.HandlerThread
        public final void onLooperPrepared() {
            try {
                try {
                    C3911e.this.f6358v = new C4046j(C3911e.this.f6342e);
                } catch (Throwable th) {
                    C5628b.m17647a(th, "APSManager$ActionThread", "init 2");
                }
                try {
                    C5627a.m17613b(C3911e.this.f6342e);
                    C5627a.m17604a(C3911e.this.f6342e);
                } catch (Throwable th2) {
                    C5628b.m17647a(th2, "APSManager$ActionThread", "init 3");
                }
                C3911e.this.f6343f = new C5602b(false);
                super.onLooperPrepared();
            } catch (Throwable th3) {
                C5628b.m17647a(th3, "APSManager$ActionThread", "onLooperPrepared");
            }
        }

        @Override // android.os.HandlerThread, java.lang.Thread, java.lang.Runnable
        public final void run() {
            try {
                super.run();
            } catch (Throwable th) {
                C5628b.m17647a(th, "APSManager$ActionThread", "run");
            }
        }
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.e$a */
    /* JADX INFO: compiled from: ApsManager.java */
    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            Messenger messenger;
            Throwable th;
            Bundle data;
            try {
                data = message.getData();
                try {
                    messenger = message.replyTo;
                    if (data != null) {
                        try {
                            if (!data.isEmpty()) {
                                if (!C3911e.this.m4020a(data.getString("c"))) {
                                    if (message.what == 1) {
                                        C5633g.m17710a((String) null, 2102);
                                        C5607a c5607aM4006b = C3911e.m4006b("invalid handlder scode!!!#1002");
                                        C5601a c5601a = new C5601a();
                                        c5601a.m17247f("#1002");
                                        c5601a.m17245e("conitue");
                                        C3911e.this.m4017a(messenger, c5607aM4006b, c5607aM4006b.m17355k(), c5601a);
                                        return;
                                    }
                                    return;
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            try {
                                C5628b.m17647a(th, "ApsServiceCore", "ActionHandler handlerMessage");
                            } catch (Throwable th3) {
                                C5628b.m17647a(th3, "actionHandler", "handleMessage");
                                return;
                            }
                        }
                    }
                } catch (Throwable th4) {
                    messenger = null;
                    th = th4;
                }
            } catch (Throwable th5) {
                messenger = null;
                th = th5;
                data = null;
            }
            int i = message.what;
            if (i == 0) {
                C3911e.this.m4013a(data);
                C3911e.this.m4015a(messenger, data);
            } else if (i != 1) {
                switch (i) {
                    case 9:
                        C3911e.this.m4013a(data);
                        C3911e.this.m4027f();
                        break;
                    case 10:
                        C3911e.this.m4013a(data);
                        C3911e.this.m4016a(messenger, data, "FINE_LOC");
                        break;
                    case 11:
                        C3911e.this.m4025c();
                        break;
                    case 12:
                        C3911e.this.m4014a(messenger);
                        break;
                    case 13:
                        Messenger messenger2 = message.replyTo;
                        if (messenger2 != null && C3911e.this.f6359w != null && !C3911e.this.f6359w.contains(messenger2)) {
                            C3911e.this.f6359w.add(messenger2);
                            if (C3911e.this.f6359w.size() == 1) {
                                C3911e.this.m4026e();
                            }
                        }
                        break;
                    case 14:
                        Messenger messenger3 = message.replyTo;
                        if (messenger3 != null && C3911e.this.f6359w != null && C3911e.this.f6359w.contains(messenger3)) {
                            C3911e.this.f6359w.remove(messenger3);
                        }
                        if (C3911e.this.f6359w != null && C3911e.this.f6359w.size() == 0) {
                            C3911e.this.f6343f.m17290h();
                        }
                        break;
                    case 15:
                        C3911e.this.m4013a(data);
                        C3911e.this.m4016a(messenger, data, "COARSE_LOC");
                        break;
                }
            } else {
                C3911e.this.m4013a(data);
                C3911e.this.m4024b(messenger, data);
            }
            super.handleMessage(message);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m4014a(Messenger messenger) {
        this.f6344h.remove(messenger);
    }

    /* JADX INFO: renamed from: a */
    public static C5607a m3998a(int i, String str) {
        try {
            C5607a c5607a = new C5607a("");
            c5607a.setErrorCode(i);
            c5607a.setLocationDetail(str);
            return c5607a;
        } catch (Throwable th) {
            C5628b.m17647a(th, "ApsServiceCore", "newInstanceAMapLoc");
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m4023b(Messenger messenger) {
        try {
            this.f6343f.m17288f();
            if (C5627a.m17630k()) {
                Bundle bundle = new Bundle();
                bundle.putBoolean("installMockApp", true);
                m3999a(messenger, 9, bundle);
            }
        } catch (Throwable th) {
            C5628b.m17647a(th, "ApsServiceCore", "initAuth");
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m4013a(Bundle bundle) {
        try {
            if (this.f6351o) {
                C5602b c5602b = this.f6343f;
                if (c5602b != null) {
                    c5602b.m17276a();
                    return;
                }
                return;
            }
            C5628b.m17644a(this.f6342e);
            if (bundle != null) {
                this.f6350n = C5628b.m17642a(bundle.getBundle("optBundle"));
            }
            this.f6343f.m17277a(this.f6342e);
            this.f6343f.m17282b();
            m4019a(this.f6350n);
            this.f6343f.m17285c();
            this.f6351o = true;
            this.f6360x = true;
            this.f6361y = "";
            List<Messenger> list = this.f6359w;
            if (list == null || list.size() <= 0) {
                return;
            }
            m4026e();
        } catch (Throwable th) {
            this.f6360x = false;
            th.printStackTrace();
            this.f6361y = th.getMessage();
            C5628b.m17647a(th, "ApsServiceCore", "init");
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m4019a(AMapLocationClientOption aMapLocationClientOption) {
        try {
            C5602b c5602b = this.f6343f;
            if (c5602b != null) {
                c5602b.m17280a(aMapLocationClientOption);
            }
            if (aMapLocationClientOption != null) {
                f6337g = aMapLocationClientOption.isKillProcess();
                if (this.f6349m != null) {
                    if (aMapLocationClientOption.isOffset() != this.f6349m.isOffset() || aMapLocationClientOption.isNeedAddress() != this.f6349m.isNeedAddress() || aMapLocationClientOption.isLocationCacheEnable() != this.f6349m.isLocationCacheEnable() || this.f6349m.getGeoLanguage() != aMapLocationClientOption.getGeoLanguage()) {
                        this.f6354r = 0L;
                    }
                    if (aMapLocationClientOption.isOffset() != this.f6349m.isOffset() || this.f6349m.getGeoLanguage() != aMapLocationClientOption.getGeoLanguage()) {
                        this.f6340c = null;
                    }
                }
                this.f6349m = aMapLocationClientOption;
            }
        } catch (Throwable th) {
            C5628b.m17647a(th, "ApsServiceCore", "setExtra");
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m4025c() {
        try {
            HashMap<Messenger, Long> map = this.f6344h;
            if (map != null) {
                map.clear();
                this.f6344h = null;
            }
            try {
                List<Messenger> list = this.f6359w;
                if (list != null) {
                    list.clear();
                }
            } catch (Throwable th) {
                C5628b.m17647a(th, WXAPMModule.NAME, "des1");
            }
            C4046j c4046j = this.f6358v;
            if (c4046j != null) {
                c4046j.m5145c();
                this.f6358v = null;
            }
            this.f6351o = false;
            this.f6352p = false;
            this.f6343f.m17287e();
            a aVar = this.f6341d;
            if (aVar != null) {
                aVar.removeCallbacksAndMessages(null);
            }
            this.f6341d = null;
            b bVar = this.f6339b;
            if (bVar != null) {
                try {
                    C5631e.m17684a(bVar, (Class<?>) HandlerThread.class, "quitSafely", new Object[0]);
                } catch (Throwable unused) {
                    this.f6339b.quit();
                }
            }
            this.f6339b = null;
            if (this.f6345i != null && this.f6346j != 0 && this.f6347k != 0) {
                long jM17762b = C5635i.m17762b() - this.f6346j;
                C5633g.m17700a(this.f6342e, this.f6345i.m17720c(this.f6342e), this.f6345i.m17721d(this.f6342e), this.f6347k, jM17762b);
                this.f6345i.m17722e(this.f6342e);
            }
            C5633g.m17699a(this.f6342e);
            C3987gv.m4786b();
            if (f6337g) {
                Process.killProcess(Process.myPid());
            }
        } catch (Throwable th2) {
            C5628b.m17647a(th2, WXAPMModule.NAME, "tdest");
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m4026e() {
        if (C5635i.m17792m(this.f6342e)) {
            return;
        }
        try {
            C5602b c5602b = this.f6343f;
            if (c5602b == null || c5602b == null) {
                return;
            }
            c5602b.m17278a(this.f6341d);
            this.f6343f.m17289g();
        } catch (Throwable th) {
            C5628b.m17647a(th, "ApsServiceCore", "startColl");
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m3999a(Messenger messenger, int i, Bundle bundle) {
        if (messenger != null) {
            try {
                Message messageObtain = Message.obtain();
                messageObtain.setData(bundle);
                messageObtain.what = i;
                messenger.send(messageObtain);
            } catch (Throwable th) {
                C5628b.m17647a(th, "ApsServiceCore", "sendMessage");
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m4015a(Messenger messenger, Bundle bundle) {
        if (bundle != null) {
            try {
                if (bundle.isEmpty() || this.f6352p) {
                    return;
                }
                this.f6352p = true;
                m4023b(messenger);
            } catch (Throwable th) {
                C5628b.m17647a(th, "ApsServiceCore", "doInitAuth");
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m4017a(Messenger messenger, AMapLocation aMapLocation, String str, C5601a c5601a) {
        Bundle bundle = new Bundle();
        bundle.setClassLoader(AMapLocation.class.getClassLoader());
        bundle.putParcelable("loc", aMapLocation);
        bundle.putString("nb", str);
        bundle.putParcelable("statics", c5601a);
        this.f6344h.put(messenger, Long.valueOf(C5635i.m17762b()));
        m3999a(messenger, 1, bundle);
    }

    /* JADX INFO: renamed from: b */
    public static AMapLocationClientOption m4005b(Bundle bundle) {
        AMapLocationClientOption aMapLocationClientOptionM17642a = null;
        try {
            aMapLocationClientOptionM17642a = C5628b.m17642a(bundle.getBundle("optBundle"));
            try {
                String string = bundle.getString("d");
                if (!TextUtils.isEmpty(string)) {
                    C3948fj.m4395a(string);
                }
            } catch (Throwable th) {
                C5628b.m17647a(th, "APSManager", "doLocation setUmidToken");
            }
        } catch (Throwable th2) {
            C5628b.m17647a(th2, "APSManager", "parseBundle");
        }
        return aMapLocationClientOptionM17642a;
    }

    /* JADX INFO: renamed from: b */
    public final void m4024b(Messenger messenger, Bundle bundle) {
        String str;
        C4046j c4046j;
        if (bundle != null) {
            try {
                if (bundle.isEmpty()) {
                    return;
                }
                C5601a c5601a = new C5601a();
                c5601a.m17245e("conitue");
                AMapLocationClientOption aMapLocationClientOptionM4005b = m4005b(bundle);
                m4019a(aMapLocationClientOptionM4005b);
                if (this.f6344h.containsKey(messenger) && !aMapLocationClientOptionM4005b.isOnceLocation()) {
                    if (C5635i.m17762b() - this.f6344h.get(messenger).longValue() < 800) {
                        return;
                    }
                }
                AMapLocation aMapLocationM5141a = null;
                if (!this.f6360x) {
                    this.f6355s = m3998a(9, "init error : " + this.f6361y + "#0901");
                    c5601a.m17247f("#0901");
                    C5607a c5607a = this.f6355s;
                    m4017a(messenger, c5607a, c5607a.m17355k(), c5601a);
                    C5633g.m17710a((String) null, 2091);
                    return;
                }
                long jM17762b = C5635i.m17762b();
                if (C5635i.m17752a(this.f6355s) && jM17762b - this.f6354r < 600) {
                    C5607a c5607a2 = this.f6355s;
                    m4017a(messenger, c5607a2, c5607a2.m17355k(), c5601a);
                    this.f6343f.m17281a(this.f6355s, 3);
                    return;
                }
                c5601a.m17239c(C5635i.m17762b());
                try {
                    C5607a c5607aM17272a = this.f6343f.m17272a(c5601a);
                    this.f6355s = c5607aM17272a;
                    if (c5607aM17272a.getLocationType() == 6 || this.f6355s.getLocationType() == 5) {
                        this.f6343f.m17281a(this.f6355s, 2);
                    } else if (this.f6355s.getLocationType() == 2) {
                        this.f6343f.m17281a(this.f6355s, 3);
                    } else if (this.f6355s.getLocationType() == 4) {
                        this.f6343f.m17281a(this.f6355s, 4);
                    }
                    this.f6355s = this.f6343f.m17273a(this.f6355s);
                } catch (Throwable th) {
                    C5633g.m17710a((String) null, 2081);
                    c5601a.m17247f("#0801");
                    this.f6355s = m3998a(8, "loc error : " + th.getMessage() + "#0801");
                    C5628b.m17647a(th, "ApsServiceCore", "run part2");
                }
                if (C5635i.m17752a(this.f6355s)) {
                    this.f6354r = C5635i.m17762b();
                }
                if (this.f6355s == null) {
                    this.f6355s = m3998a(8, "loc is null#0801");
                    c5601a.m17247f("#0801");
                }
                C5607a c5607a3 = this.f6355s;
                if (c5607a3 != null) {
                    String strM17355k = c5607a3.m17355k();
                    aMapLocationM5141a = this.f6355s.m86938clone();
                    str = strM17355k;
                } else {
                    str = null;
                }
                try {
                    if (aMapLocationClientOptionM4005b.isLocationCacheEnable() && (c4046j = this.f6358v) != null) {
                        aMapLocationM5141a = c4046j.m5141a(aMapLocationM5141a, str, aMapLocationClientOptionM4005b.getLastLocationLifeCycle());
                    }
                } catch (Throwable th2) {
                    C5628b.m17647a(th2, "ApsServiceCore", "fixLastLocation");
                }
                m4017a(messenger, aMapLocationM5141a, str, c5601a);
            } catch (Throwable th3) {
                C5628b.m17647a(th3, "ApsServiceCore", "doLocation");
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m4027f() {
        try {
            C5627a.m17616c(this.f6342e);
        } catch (Throwable th) {
            C5628b.m17647a(th, "ApsServiceCore", "doCallOtherSer");
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m4016a(Messenger messenger, Bundle bundle, String str) {
        AMapLocationClientOption aMapLocationClientOptionM4005b;
        float fM17739a;
        if (bundle != null) {
            try {
                if (bundle.isEmpty()) {
                    return;
                }
                double d = bundle.getDouble("lat");
                double d2 = bundle.getDouble(C4902f.f15101D);
                float f = bundle.getFloat(BQCCameraParam.FOCUS_AREA_RADIUS);
                long j = bundle.getLong("time");
                if ("FINE_LOC".equals(str)) {
                    AMapLocation aMapLocation = new AMapLocation(GeocodeSearch.GPS);
                    aMapLocation.setLatitude(d);
                    aMapLocation.setLocationType(1);
                    aMapLocation.setLongitude(d2);
                    aMapLocation.setAccuracy(f);
                    aMapLocation.setTime(j);
                    this.f6343f.m17279a(aMapLocation);
                }
                if (C5627a.m17627h() && (aMapLocationClientOptionM4005b = m4005b(bundle)) != null && aMapLocationClientOptionM4005b.isNeedAddress()) {
                    m4019a(aMapLocationClientOptionM4005b);
                    AMapLocation aMapLocation2 = this.f6340c;
                    if (aMapLocation2 != null) {
                        fM17739a = C5635i.m17739a(new double[]{d, d2, aMapLocation2.getLatitude(), this.f6340c.getLongitude()});
                        if (fM17739a < C5627a.m17628i() * 3) {
                            m4018a(messenger, str);
                        }
                    } else {
                        fM17739a = -1.0f;
                    }
                    if (fM17739a == -1.0f || fM17739a > C5627a.m17628i()) {
                        m4013a(bundle);
                        C5607a c5607aM17271a = this.f6343f.m17271a(d, d2);
                        this.f6340c = c5607aM17271a;
                        if (c5607aM17271a == null || TextUtils.isEmpty(c5607aM17271a.getAdCode())) {
                            return;
                        }
                        m4018a(messenger, str);
                    }
                }
            } catch (Throwable th) {
                C5628b.m17647a(th, "ApsServiceCore", "doLocationGeo");
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m4018a(Messenger messenger, String str) {
        Bundle bundle = new Bundle();
        bundle.setClassLoader(AMapLocation.class.getClassLoader());
        bundle.putInt("I_MAX_GEO_DIS", C5627a.m17628i() * 3);
        bundle.putInt("I_MIN_GEO_DIS", C5627a.m17628i());
        bundle.putParcelable("loc", this.f6340c);
        if ("COARSE_LOC".equals(str)) {
            m3999a(messenger, 103, bundle);
        } else {
            m3999a(messenger, 6, bundle);
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m4020a(String str) {
        if (TextUtils.isEmpty(this.f6348l)) {
            this.f6348l = C5628b.m17654b(this.f6342e);
        }
        return !TextUtils.isEmpty(str) && str.equals(this.f6348l);
    }

    /* JADX INFO: renamed from: b */
    public final void m4022b(Intent intent) {
        String stringExtra = intent.getStringExtra("a");
        if (!TextUtils.isEmpty(stringExtra)) {
            C3946fh.m4307a(this.f6342e, stringExtra);
        }
        String stringExtra2 = intent.getStringExtra("b");
        this.f6338a = stringExtra2;
        C3945fg.m4286a(stringExtra2);
        String stringExtra3 = intent.getStringExtra("d");
        if (TextUtils.isEmpty(stringExtra3)) {
            return;
        }
        C3948fj.m4395a(stringExtra3);
    }

    /* JADX INFO: renamed from: d */
    public static void m4010d() {
        f6337g = false;
    }
}
