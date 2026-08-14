package com.amap.api.col.p0933l;

import android.app.Application;
import android.app.Notification;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.WebView;
import androidx.core.view.PointerIconCompat;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClientOption;
import com.amap.api.location.AMapLocationListener;
import com.amap.api.location.AMapLocationQualityReport;
import com.amap.api.location.APSService;
import com.amap.api.location.UmidtokenInfo;
import com.amap.api.services.geocoder.GeocodeSearch;
import com.anythink.core.common.p183r.C5084g;
import com.anythink.core.p215e.C5271j;
import com.autonavi.aps.amapapi.C5601a;
import com.autonavi.aps.amapapi.C5602b;
import com.autonavi.aps.amapapi.model.C5607a;
import com.autonavi.aps.amapapi.storage.C5619b;
import com.autonavi.aps.amapapi.utils.C5627a;
import com.autonavi.aps.amapapi.utils.C5628b;
import com.autonavi.aps.amapapi.utils.C5631e;
import com.autonavi.aps.amapapi.utils.C5632f;
import com.autonavi.aps.amapapi.utils.C5633g;
import com.autonavi.aps.amapapi.utils.C5635i;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.p1574uc.webview.export.media.MessageID;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.amap.api.col.3l.d */
/* JADX INFO: compiled from: AmapLocationManager.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3885d {

    /* JADX INFO: renamed from: G */
    public static boolean f6208G = true;

    /* JADX INFO: renamed from: I */
    public static boolean f6209I = false;

    /* JADX INFO: renamed from: J */
    public static AtomicBoolean f6210J = new AtomicBoolean(false);

    /* JADX INFO: renamed from: g */
    public static volatile boolean f6211g = false;

    /* JADX INFO: renamed from: C */
    public Context f6214C;

    /* JADX INFO: renamed from: D */
    public C3965g f6215D;

    /* JADX INFO: renamed from: a */
    public C5607a f6223a;

    /* JADX INFO: renamed from: c */
    public c f6225c;

    /* JADX INFO: renamed from: j */
    public C4046j f6231j;

    /* JADX INFO: renamed from: m */
    public Intent f6234m;

    /* JADX INFO: renamed from: b */
    public AMapLocationClientOption f6224b = new AMapLocationClientOption();

    /* JADX INFO: renamed from: d */
    public C3992h f6226d = null;

    /* JADX INFO: renamed from: E */
    public boolean f6216E = false;

    /* JADX INFO: renamed from: F */
    public volatile boolean f6217F = false;

    /* JADX INFO: renamed from: e */
    public ArrayList<AMapLocationListener> f6227e = new ArrayList<>();

    /* JADX INFO: renamed from: f */
    public boolean f6228f = false;

    /* JADX INFO: renamed from: h */
    public boolean f6229h = true;

    /* JADX INFO: renamed from: i */
    public boolean f6230i = true;

    /* JADX INFO: renamed from: k */
    public Messenger f6232k = null;

    /* JADX INFO: renamed from: l */
    public Messenger f6233l = null;

    /* JADX INFO: renamed from: n */
    public int f6235n = 0;

    /* JADX INFO: renamed from: H */
    public boolean f6218H = true;

    /* JADX INFO: renamed from: o */
    public b f6236o = null;

    /* JADX INFO: renamed from: p */
    public boolean f6237p = false;

    /* JADX INFO: renamed from: q */
    public AMapLocationClientOption.AMapLocationMode f6238q = AMapLocationClientOption.AMapLocationMode.Hight_Accuracy;

    /* JADX INFO: renamed from: r */
    public Object f6239r = new Object();

    /* JADX INFO: renamed from: s */
    public C5633g f6240s = null;

    /* JADX INFO: renamed from: t */
    public boolean f6241t = false;

    /* JADX INFO: renamed from: u */
    public C3911e f6242u = null;

    /* JADX INFO: renamed from: K */
    public AMapLocationClientOption f6219K = new AMapLocationClientOption();

    /* JADX INFO: renamed from: L */
    public C4019i f6220L = null;

    /* JADX INFO: renamed from: v */
    public String f6243v = null;

    /* JADX INFO: renamed from: M */
    public ServiceConnection f6221M = new ServiceConnection() { // from class: com.amap.api.col.3l.d.2
        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            C3885d c3885d = C3885d.this;
            c3885d.f6232k = null;
            c3885d.f6216E = false;
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                C3885d.this.f6232k = new Messenger(iBinder);
                C3885d.this.f6216E = true;
                C3885d.this.f6241t = true;
            } catch (Throwable th) {
                C5628b.m17647a(th, "ALManager", "onServiceConnected");
            }
        }
    };

    /* JADX INFO: renamed from: w */
    public AMapLocationQualityReport f6244w = null;

    /* JADX INFO: renamed from: x */
    public boolean f6245x = false;

    /* JADX INFO: renamed from: y */
    public boolean f6246y = false;

    /* JADX INFO: renamed from: N */
    public volatile boolean f6222N = false;

    /* JADX INFO: renamed from: z */
    public a f6247z = null;

    /* JADX INFO: renamed from: A */
    public String f6212A = null;

    /* JADX INFO: renamed from: B */
    public boolean f6213B = false;

    public C3885d(Context context, Intent intent, Looper looper) {
        this.f6234m = null;
        this.f6214C = context;
        this.f6234m = intent;
        m3791b(looper);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m3788a() {
        return this.f6216E;
    }

    /* JADX INFO: renamed from: a */
    public final void m3775a(int i, Object obj, long j) {
        synchronized (this.f6239r) {
            try {
                if (this.f6247z != null) {
                    Message messageObtain = Message.obtain();
                    messageObtain.what = i;
                    if (obj instanceof Bundle) {
                        messageObtain.setData((Bundle) obj);
                    } else {
                        messageObtain.obj = obj;
                    }
                    this.f6247z.sendMessageDelayed(messageObtain, j);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m3808h() {
        synchronized (this.f6239r) {
            try {
                a aVar = this.f6247z;
                if (aVar != null) {
                    aVar.removeCallbacksAndMessages(null);
                }
                this.f6247z = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m3772a(int i) {
        synchronized (this.f6239r) {
            try {
                a aVar = this.f6247z;
                if (aVar != null) {
                    aVar.removeMessages(i);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final a m3770a(Looper looper) {
        a aVar;
        synchronized (this.f6239r) {
            aVar = new a(looper);
            this.f6247z = aVar;
        }
        return aVar;
    }

    /* JADX INFO: renamed from: a */
    public final void m3784a(AMapLocationClientOption aMapLocationClientOption) {
        try {
            this.f6219K = aMapLocationClientOption.m86939clone();
            m3775a(PointerIconCompat.TYPE_ZOOM_IN, aMapLocationClientOption.m86939clone(), 0L);
        } catch (Throwable th) {
            C5628b.m17647a(th, "ALManager", "setLocationOption");
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m3785a(AMapLocationListener aMapLocationListener) {
        try {
            m3775a(1002, aMapLocationListener, 0L);
        } catch (Throwable th) {
            C5628b.m17647a(th, "ALManager", "setLocationListener");
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m3793b(AMapLocationListener aMapLocationListener) {
        try {
            m3775a(1005, aMapLocationListener, 0L);
        } catch (Throwable th) {
            C5628b.m17647a(th, "ALManager", "unRegisterLocationListener");
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m3790b() {
        c cVar;
        try {
            if (this.f6219K.getCacheCallBack() && (cVar = this.f6225c) != null) {
                cVar.sendEmptyMessageDelayed(13, this.f6219K.getCacheCallBackTime());
            }
        } catch (Throwable unused) {
        }
        try {
            m3775a(1003, (Object) null, 0L);
        } catch (Throwable th) {
            C5628b.m17647a(th, "ALManager", "startLocation");
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m3794c() {
        try {
            m3775a(1004, (Object) null, 0L);
        } catch (Throwable th) {
            C5628b.m17647a(th, "ALManager", "stopLocation");
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m3798d() {
        try {
            C4019i c4019i = this.f6220L;
            if (c4019i != null) {
                c4019i.m5062b();
                this.f6220L = null;
            }
            m3775a(1011, (Object) null, 0L);
            this.f6237p = true;
        } catch (Throwable th) {
            C5628b.m17647a(th, "ALManager", MessageID.onDestroy);
        }
    }

    /* JADX INFO: renamed from: e */
    public final AMapLocation m3802e() {
        AMapLocation aMapLocationM5144b = null;
        try {
            C4046j c4046j = this.f6231j;
            if (c4046j != null && (aMapLocationM5144b = c4046j.m5144b()) != null) {
                aMapLocationM5144b.setTrustedLevel(3);
            }
        } catch (Throwable th) {
            C5628b.m17647a(th, "ALManager", "getLastKnownLocation");
        }
        return aMapLocationM5144b;
    }

    /* JADX INFO: renamed from: a */
    public final void m3780a(WebView webView) {
        if (this.f6220L == null) {
            this.f6220L = new C4019i(this.f6214C, webView);
        }
        this.f6220L.m5060a();
    }

    /* JADX INFO: renamed from: f */
    public final void m3804f() {
        try {
            C4019i c4019i = this.f6220L;
            if (c4019i != null) {
                c4019i.m5062b();
                this.f6220L = null;
            }
        } catch (Throwable th) {
            C5628b.m17647a(th, "ALManager", "stopAssistantLocation");
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m3791b(Looper looper) {
        try {
            if (looper == null) {
                if (Looper.myLooper() == null) {
                    this.f6225c = new c(this.f6214C.getMainLooper());
                } else {
                    this.f6225c = new c();
                }
            } else {
                this.f6225c = new c(looper);
            }
        } catch (Throwable th) {
            C5628b.m17647a(th, "ALManager", "init 1");
        }
        try {
            try {
                this.f6231j = new C4046j(this.f6214C);
            } catch (Throwable th2) {
                C5628b.m17647a(th2, "ALManager", "init 2");
            }
            b bVar = new b("amapLocManagerThread", this);
            this.f6236o = bVar;
            bVar.setPriority(5);
            this.f6236o.start();
            this.f6247z = m3770a(this.f6236o.getLooper());
        } catch (Throwable th3) {
            C5628b.m17647a(th3, "ALManager", "init 5");
        }
        try {
            this.f6226d = new C3992h(this.f6214C, this.f6225c);
            this.f6215D = new C3965g(this.f6214C, this.f6225c);
        } catch (Throwable th4) {
            C5628b.m17647a(th4, "ALManager", "init 3");
        }
        if (this.f6240s == null) {
            this.f6240s = new C5633g();
        }
        m3743a(this.f6214C);
    }

    /* JADX INFO: renamed from: a */
    public static void m3743a(final Context context) {
        if (f6210J.compareAndSet(false, true)) {
            C4047ja.m5149a().m5156a(new AbstractRunnableC4048jb() { // from class: com.amap.api.col.3l.d.1
                @Override // com.amap.api.col.p0933l.AbstractRunnableC4048jb
                public final void runTask() {
                    C3948fj.m4412h();
                    C3948fj.m4391a(context);
                    C3948fj.m4411h(context);
                }
            });
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m3774a(int i, Bundle bundle) {
        if (bundle == null) {
            try {
                bundle = new Bundle();
            } catch (Throwable th) {
                boolean z = (th instanceof IllegalStateException) && th.getMessage().contains("sending message to a Handler on a dead thread");
                if ((th instanceof RemoteException) || z) {
                    this.f6232k = null;
                    this.f6216E = false;
                }
                C5628b.m17647a(th, "ALManager", "sendLocMessage");
                return;
            }
        }
        if (TextUtils.isEmpty(this.f6243v)) {
            this.f6243v = C5628b.m17654b(this.f6214C);
        }
        bundle.putString("c", this.f6243v);
        Message messageObtain = Message.obtain();
        messageObtain.what = i;
        messageObtain.setData(bundle);
        messageObtain.replyTo = this.f6233l;
        Messenger messenger = this.f6232k;
        if (messenger != null) {
            messenger.send(messageObtain);
        }
    }

    /* JADX INFO: renamed from: i */
    public final boolean m3809i() {
        boolean z = false;
        int i = 0;
        while (this.f6232k == null) {
            try {
                Thread.sleep(100L);
                i++;
                if (i >= 50) {
                    break;
                }
            } catch (Throwable th) {
                C5628b.m17647a(th, "ALManager", "checkAPSManager");
            }
        }
        if (this.f6232k == null) {
            Message messageObtain = Message.obtain();
            Bundle bundle = new Bundle();
            AMapLocation aMapLocation = new AMapLocation("");
            aMapLocation.setErrorCode(10);
            if (!C5635i.m17790k(this.f6214C.getApplicationContext())) {
                aMapLocation.setLocationDetail("请检查配置文件是否配置服务，并且manifest中service标签是否配置在application标签内#1003");
            } else {
                aMapLocation.setLocationDetail("启动ApsServcie失败#1001");
            }
            bundle.putParcelable("loc", aMapLocation);
            messageObtain.setData(bundle);
            messageObtain.what = 1;
            this.f6225c.sendMessage(messageObtain);
        } else {
            z = true;
        }
        if (!z) {
            if (!C5635i.m17790k(this.f6214C.getApplicationContext())) {
                C5633g.m17710a((String) null, 2103);
            } else {
                C5633g.m17710a((String) null, 2101);
            }
        }
        return z;
    }

    /* JADX INFO: renamed from: a */
    public final void m3776a(Intent intent) {
        try {
            this.f6214C.bindService(intent, this.f6221M, 1);
        } catch (Throwable th) {
            C5628b.m17647a(th, "ALManager", "startServiceImpl");
        }
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.d$c */
    /* JADX INFO: compiled from: AmapLocationManager.java */
    public class c extends Handler {
        public c(Looper looper) {
            super(looper);
        }

        public c() {
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            c cVar;
            c cVar2;
            try {
                super.handleMessage(message);
                C3885d c3885d = C3885d.this;
                if (c3885d.f6237p) {
                    return;
                }
                int i = message.what;
                if (i == 1) {
                    Message messageObtainMessage = c3885d.f6247z.obtainMessage();
                    messageObtainMessage.what = 11;
                    messageObtainMessage.setData(message.getData());
                    C3885d.this.f6247z.sendMessage(messageObtainMessage);
                    return;
                }
                if (i != 2) {
                    if (i == 13) {
                        C5607a c5607a = c3885d.f6223a;
                        if (c5607a != null) {
                            c3885d.m3781a(c5607a);
                            return;
                        }
                        AMapLocation aMapLocation = new AMapLocation("LBS");
                        aMapLocation.setErrorCode(33);
                        C3885d.this.m3781a(aMapLocation);
                        return;
                    }
                    switch (i) {
                        case 5:
                            Bundle data = message.getData();
                            data.putBundle("optBundle", C5628b.m17640a(C3885d.this.f6224b));
                            C3885d.this.m3774a(10, data);
                            return;
                        case 6:
                            Bundle data2 = message.getData();
                            C3992h c3992h = C3885d.this.f6226d;
                            if (c3992h != null) {
                                c3992h.m4835a(data2);
                                return;
                            }
                            return;
                        case 7:
                            C3885d.this.f6218H = message.getData().getBoolean("ngpsAble");
                            return;
                        case 8:
                            C5633g.m17710a((String) null, 2141);
                            break;
                        case 9:
                            boolean unused = C3885d.f6209I = message.getData().getBoolean("installMockApp");
                            return;
                        case 10:
                            c3885d.m3781a((AMapLocation) message.obj);
                            return;
                        default:
                            switch (i) {
                                case 100:
                                    C5633g.m17710a((String) null, 2155);
                                    break;
                                case 101:
                                    break;
                                case 102:
                                    Bundle data3 = message.getData();
                                    data3.putBundle("optBundle", C5628b.m17640a(C3885d.this.f6224b));
                                    C3885d.this.m3774a(15, data3);
                                    return;
                                case 103:
                                    Bundle data4 = message.getData();
                                    if (C3885d.this.f6215D != null) {
                                        C3885d.this.f6215D.m4623a(data4);
                                        return;
                                    }
                                    return;
                                default:
                                    return;
                            }
                            Message messageObtain = Message.obtain();
                            messageObtain.what = 1028;
                            messageObtain.obj = message.obj;
                            C3885d.this.f6247z.sendMessage(messageObtain);
                            if (C3885d.this.f6219K == null || !C3885d.this.f6219K.getCacheCallBack() || (cVar2 = C3885d.this.f6225c) == null) {
                                return;
                            }
                            cVar2.removeMessages(13);
                            return;
                    }
                }
                Message messageObtain2 = Message.obtain();
                messageObtain2.what = 12;
                messageObtain2.obj = message.obj;
                C3885d.this.f6247z.sendMessage(messageObtain2);
                if (C3885d.this.f6219K == null || !C3885d.this.f6219K.getCacheCallBack() || (cVar = C3885d.this.f6225c) == null) {
                    return;
                }
                cVar.removeMessages(13);
            } catch (Throwable th) {
                C5628b.m17647a(th, "AmapLocationManager$MainHandler", 0 == 0 ? "handleMessage" : null);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m3781a(AMapLocation aMapLocation) {
        try {
            if (aMapLocation.getErrorCode() != 0) {
                aMapLocation.setLocationType(0);
            }
            if (aMapLocation.getErrorCode() == 0) {
                double latitude = aMapLocation.getLatitude();
                double longitude = aMapLocation.getLongitude();
                if ((latitude == 0.0d && longitude == 0.0d) || latitude < -90.0d || latitude > 90.0d || longitude < -180.0d || longitude > 180.0d) {
                    C5633g.m17711a("errorLatLng", aMapLocation.toStr());
                    aMapLocation.setLocationType(0);
                    aMapLocation.setErrorCode(8);
                    aMapLocation.setLocationDetail("LatLng is error#0802");
                }
            }
            if (GeocodeSearch.GPS.equalsIgnoreCase(aMapLocation.getProvider()) || !this.f6226d.m4842b()) {
                aMapLocation.setAltitude(C5635i.m17769c(aMapLocation.getAltitude()));
                aMapLocation.setBearing(C5635i.m17736a(aMapLocation.getBearing()));
                aMapLocation.setSpeed(C5635i.m17736a(aMapLocation.getSpeed()));
                m3796c(aMapLocation);
                m3757b(aMapLocation);
                Iterator<AMapLocationListener> it = this.f6227e.iterator();
                while (it.hasNext()) {
                    try {
                        it.next().onLocationChanged(aMapLocation);
                    } catch (Throwable unused) {
                    }
                }
            }
        } catch (Throwable unused2) {
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m3757b(AMapLocation aMapLocation) {
        if (aMapLocation == null) {
            return;
        }
        try {
            if (2 == aMapLocation.getLocationType() || 4 == aMapLocation.getLocationType()) {
                long time = aMapLocation.getTime();
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis > time) {
                    aMapLocation.setTime(jCurrentTimeMillis);
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m3796c(AMapLocation aMapLocation) {
        StringBuilder sb;
        if (aMapLocation != null) {
            try {
                String locationDetail = aMapLocation.getLocationDetail();
                if (TextUtils.isEmpty(locationDetail)) {
                    sb = new StringBuilder();
                } else {
                    sb = new StringBuilder(locationDetail);
                }
                boolean zM17774c = C5635i.m17774c(this.f6214C, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19XSUZJX1NUQVRF");
                boolean zM17774c2 = C5635i.m17774c(this.f6214C, "WYW5kcm9pZC5wZXJtaXNzaW9uLkNIQU5HRV9XSUZJX1NUQVRF");
                boolean zM17774c3 = C5635i.m17774c(this.f6214C, "WYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19MT0NBVElPTl9FWFRSQV9DT01NQU5EUw==");
                boolean zM17774c4 = C5635i.m17774c(this.f6214C, "EYW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfUEhPTkVfU1RBVEU=");
                boolean zM17774c5 = C5635i.m17774c(this.f6214C, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19GSU5FX0xPQ0FUSU9O");
                boolean zM17774c6 = C5635i.m17774c(this.f6214C, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19DT0FSU0VfTE9DQVRJT04=");
                sb.append(zM17774c ? "#pm1" : "#pm0");
                sb.append(zM17774c2 ? "1" : "0");
                sb.append(zM17774c3 ? "1" : "0");
                sb.append(zM17774c4 ? "1" : "0");
                sb.append(zM17774c5 ? "1" : "0");
                sb.append(zM17774c6 ? "1" : "0");
                aMapLocation.setLocationDetail(sb.toString());
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m3800d(AMapLocation aMapLocation) {
        Message messageObtainMessage = this.f6225c.obtainMessage();
        messageObtainMessage.what = 10;
        messageObtainMessage.obj = aMapLocation;
        this.f6225c.sendMessage(messageObtainMessage);
    }

    /* JADX INFO: renamed from: e */
    public final synchronized void m3803e(AMapLocation aMapLocation) {
        if (aMapLocation == null) {
            try {
                aMapLocation = new AMapLocation("");
                aMapLocation.setErrorCode(8);
                aMapLocation.setLocationDetail("coarse amapLocation is null#2005");
            } catch (Throwable th) {
                C5628b.m17647a(th, "ALManager", "handlerCoarseLocation part2");
                return;
            }
        }
        if (this.f6244w == null) {
            this.f6244w = new AMapLocationQualityReport();
        }
        this.f6244w.setLocationMode(this.f6224b.getLocationMode());
        if (this.f6215D != null) {
            this.f6244w.setGPSSatellites(aMapLocation.getSatellites());
            this.f6244w.setGpsStatus(this.f6215D.m4627b());
        }
        this.f6244w.setWifiAble(C5635i.m17785g(this.f6214C));
        this.f6244w.setNetworkType(C5635i.m17786h(this.f6214C));
        this.f6244w.setNetUseTime(0L);
        this.f6244w.setInstallHighDangerMockApp(f6209I);
        aMapLocation.setLocationQualityReport(this.f6244w);
        try {
            if (this.f6217F) {
                C5633g.m17703a(this.f6214C, aMapLocation);
                m3800d(aMapLocation.m86938clone());
                C5632f.m17690a(this.f6214C).m17695a(aMapLocation);
                C5632f.m17690a(this.f6214C).m17696b();
            }
        } catch (Throwable th2) {
            C5628b.m17647a(th2, "ALManager", "handlerCoarseLocation part");
        }
        if (this.f6237p) {
            return;
        }
        if (this.f6215D != null) {
            m3812l();
        }
        m3774a(14, (Bundle) null);
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m3782a(AMapLocation aMapLocation, C5601a c5601a) {
        if (aMapLocation == null) {
            try {
                aMapLocation = new AMapLocation("");
                aMapLocation.setErrorCode(8);
                aMapLocation.setLocationDetail("amapLocation is null#0801");
            } catch (Throwable th) {
                C5628b.m17647a(th, "ALManager", "handlerLocation part3");
                return;
            }
        }
        if (!GeocodeSearch.GPS.equalsIgnoreCase(aMapLocation.getProvider())) {
            aMapLocation.setProvider("lbs");
        }
        if (this.f6244w == null) {
            this.f6244w = new AMapLocationQualityReport();
        }
        this.f6244w.setLocationMode(this.f6224b.getLocationMode());
        C3992h c3992h = this.f6226d;
        if (c3992h != null) {
            this.f6244w.setGPSSatellites(c3992h.m4848e());
            this.f6244w.setGpsStatus(this.f6226d.m4846d());
        }
        this.f6244w.setWifiAble(C5635i.m17785g(this.f6214C));
        this.f6244w.setNetworkType(C5635i.m17786h(this.f6214C));
        if (aMapLocation.getLocationType() == 1 || GeocodeSearch.GPS.equalsIgnoreCase(aMapLocation.getProvider())) {
            this.f6244w.setNetUseTime(0L);
        }
        if (c5601a != null) {
            this.f6244w.setNetUseTime(c5601a.m17232a());
        }
        this.f6244w.setInstallHighDangerMockApp(f6209I);
        aMapLocation.setLocationQualityReport(this.f6244w);
        try {
            if (this.f6217F) {
                m3783a(aMapLocation, this.f6212A);
                if (c5601a != null) {
                    c5601a.m17242d(C5635i.m17762b());
                }
                C5633g.m17704a(this.f6214C, aMapLocation, c5601a);
                C5633g.m17703a(this.f6214C, aMapLocation);
                m3800d(aMapLocation.m86938clone());
                C5632f.m17690a(this.f6214C).m17695a(aMapLocation);
                C5632f.m17690a(this.f6214C).m17696b();
            }
        } catch (Throwable th2) {
            C5628b.m17647a(th2, "ALManager", "handlerLocation part2");
        }
        if (this.f6237p) {
            return;
        }
        if (this.f6224b.isOnceLocation()) {
            m3812l();
            m3774a(14, (Bundle) null);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m3783a(AMapLocation aMapLocation, String str) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("loc", aMapLocation);
        bundle.putString("lastLocNb", str);
        m3775a(PointerIconCompat.TYPE_HORIZONTAL_DOUBLE_ARROW, bundle, 0L);
    }

    /* JADX INFO: renamed from: a */
    public final void m3779a(Message message) {
        try {
            Bundle data = message.getData();
            AMapLocation aMapLocation = (AMapLocation) data.getParcelable("loc");
            String string = data.getString("lastLocNb");
            m3805f(aMapLocation);
            if (this.f6231j.m5143a(aMapLocation, string)) {
                this.f6231j.m5146d();
            }
        } catch (Throwable th) {
            C5628b.m17647a(th, "ALManager", "doSaveLastLocation");
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m3797c(AMapLocationListener aMapLocationListener) {
        if (aMapLocationListener == null) {
            throw new IllegalArgumentException("listener参数不能为null");
        }
        if (this.f6227e == null) {
            this.f6227e = new ArrayList<>();
        }
        if (this.f6227e.contains(aMapLocationListener)) {
            return;
        }
        this.f6227e.add(aMapLocationListener);
    }

    /* JADX INFO: renamed from: j */
    public final synchronized void m3810j() {
        try {
            int i = Build.VERSION.SDK_INT;
            if (i >= 29 || C5635i.m17774c(this.f6214C, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19DT0FSU0VfTE9DQVRJT04=") || C5635i.m17774c(this.f6214C, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19GSU5FX0xPQ0FUSU9O")) {
                if ((i >= 31 || i < 29 || this.f6214C.getApplicationInfo().targetSdkVersion < 29 || C5635i.m17774c(this.f6214C, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19GSU5FX0xPQ0FUSU9O")) && ((i >= 31 || i < 29 || this.f6214C.getApplicationInfo().targetSdkVersion >= 29 || C5635i.m17774c(this.f6214C, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19DT0FSU0VfTE9DQVRJT04=") || C5635i.m17774c(this.f6214C, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19GSU5FX0xPQ0FUSU9O")) && (i < 31 || C5635i.m17774c(this.f6214C, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19DT0FSU0VfTE9DQVRJT04=") || C5635i.m17774c(this.f6214C, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19GSU5FX0xPQ0FUSU9O")))) {
                    if (this.f6224b == null) {
                        this.f6224b = new AMapLocationClientOption();
                    }
                    if (this.f6217F) {
                        return;
                    }
                    this.f6217F = true;
                    int i2 = AnonymousClass3.f6250a[this.f6224b.getLocationMode().ordinal()];
                    long gpsFirstTimeout = 0;
                    if (i2 == 1) {
                        m3775a(1027, (Object) null, 0L);
                        m3775a(PointerIconCompat.TYPE_TOP_LEFT_DIAGONAL_DOUBLE_ARROW, (Object) null, 0L);
                        m3775a(PointerIconCompat.TYPE_TOP_RIGHT_DIAGONAL_DOUBLE_ARROW, (Object) null, 0L);
                        return;
                    }
                    if (i2 == 2) {
                        if (C5635i.m17792m(this.f6214C)) {
                            m3772a(PointerIconCompat.TYPE_TOP_RIGHT_DIAGONAL_DOUBLE_ARROW);
                            m3775a(PointerIconCompat.TYPE_TOP_LEFT_DIAGONAL_DOUBLE_ARROW, (Object) null, 0L);
                            m3775a(1026, (Object) null, 0L);
                            return;
                        } else {
                            m3772a(PointerIconCompat.TYPE_TOP_RIGHT_DIAGONAL_DOUBLE_ARROW);
                            m3775a(1027, (Object) null, 0L);
                            m3775a(1015, (Object) null, 0L);
                            return;
                        }
                    }
                    if (i2 == 3) {
                        if (C5635i.m17792m(this.f6214C)) {
                            m3772a(PointerIconCompat.TYPE_TOP_RIGHT_DIAGONAL_DOUBLE_ARROW);
                            m3775a(PointerIconCompat.TYPE_TOP_LEFT_DIAGONAL_DOUBLE_ARROW, (Object) null, 0L);
                            m3775a(1026, (Object) null, 0L);
                            return;
                        } else {
                            m3775a(1027, (Object) null, 0L);
                            m3775a(1015, (Object) null, 0L);
                            if (this.f6224b.isGpsFirst() && this.f6224b.isOnceLocation()) {
                                gpsFirstTimeout = this.f6224b.getGpsFirstTimeout();
                            }
                            m3775a(PointerIconCompat.TYPE_TOP_RIGHT_DIAGONAL_DOUBLE_ARROW, (Object) null, gpsFirstTimeout);
                        }
                    }
                    return;
                }
            }
            m3811k();
        } finally {
        }
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.d$3, reason: invalid class name */
    /* JADX INFO: compiled from: AmapLocationManager.java */
    public static /* synthetic */ class AnonymousClass3 {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f6250a;

        static {
            int[] iArr = new int[AMapLocationClientOption.AMapLocationMode.values().length];
            f6250a = iArr;
            try {
                iArr[AMapLocationClientOption.AMapLocationMode.Battery_Saving.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6250a[AMapLocationClientOption.AMapLocationMode.Device_Sensors.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6250a[AMapLocationClientOption.AMapLocationMode.Hight_Accuracy.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m3811k() {
        AMapLocation aMapLocation = new AMapLocation("");
        aMapLocation.setErrorCode(12);
        aMapLocation.setLocationDetail("定位权限被禁用,请授予应用定位权限 #1201");
        if (this.f6244w == null) {
            this.f6244w = new AMapLocationQualityReport();
        }
        AMapLocationQualityReport aMapLocationQualityReport = new AMapLocationQualityReport();
        this.f6244w = aMapLocationQualityReport;
        aMapLocationQualityReport.setGpsStatus(4);
        this.f6244w.setGPSSatellites(0);
        this.f6244w.setLocationMode(this.f6224b.getLocationMode());
        this.f6244w.setWifiAble(C5635i.m17785g(this.f6214C));
        this.f6244w.setNetworkType(C5635i.m17786h(this.f6214C));
        this.f6244w.setNetUseTime(0L);
        aMapLocation.setLocationQualityReport(this.f6244w);
        C5633g.m17710a((String) null, 2121);
        m3800d(aMapLocation);
    }

    /* JADX INFO: renamed from: l */
    public final void m3812l() {
        try {
            m3772a(1025);
            C3992h c3992h = this.f6226d;
            if (c3992h != null) {
                c3992h.m4830a();
            }
            C3965g c3965g = this.f6215D;
            if (c3965g != null) {
                c3965g.m4619a();
            }
            m3772a(PointerIconCompat.TYPE_TOP_RIGHT_DIAGONAL_DOUBLE_ARROW);
            this.f6217F = false;
            this.f6235n = 0;
        } catch (Throwable th) {
            C5628b.m17647a(th, "ALManager", "stopLocation");
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m3801d(AMapLocationListener aMapLocationListener) {
        if (!this.f6227e.isEmpty() && this.f6227e.contains(aMapLocationListener)) {
            this.f6227e.remove(aMapLocationListener);
        }
        if (this.f6227e.isEmpty()) {
            m3812l();
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m3806g() {
        m3774a(12, (Bundle) null);
        this.f6229h = true;
        this.f6230i = true;
        this.f6216E = false;
        this.f6241t = false;
        m3812l();
        C5633g c5633g = this.f6240s;
        if (c5633g != null) {
            c5633g.m17719b(this.f6214C);
        }
        C5632f.m17690a(this.f6214C).m17694a();
        C5633g.m17699a(this.f6214C);
        C3911e c3911e = this.f6242u;
        if (c3911e != null) {
            c3911e.m4021b().sendEmptyMessage(11);
        } else {
            ServiceConnection serviceConnection = this.f6221M;
            if (serviceConnection != null) {
                this.f6214C.unbindService(serviceConnection);
            }
        }
        try {
            if (this.f6213B) {
                this.f6214C.stopService(m3817q());
            }
        } catch (Throwable unused) {
        }
        this.f6213B = false;
        ArrayList<AMapLocationListener> arrayList = this.f6227e;
        if (arrayList != null) {
            arrayList.clear();
            this.f6227e = null;
        }
        this.f6221M = null;
        m3808h();
        b bVar = this.f6236o;
        if (bVar != null) {
            try {
                C5631e.m17684a(bVar, (Class<?>) HandlerThread.class, "quitSafely", new Object[0]);
            } catch (Throwable unused2) {
                this.f6236o.quit();
            }
        }
        this.f6236o = null;
        c cVar = this.f6225c;
        if (cVar != null) {
            cVar.removeCallbacksAndMessages(null);
        }
        C4046j c4046j = this.f6231j;
        if (c4046j != null) {
            c4046j.m5145c();
            this.f6231j = null;
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m3813m() {
        String str;
        C5607a c5607aM3789b = m3789b(new C5602b(true));
        if (m3809i()) {
            Bundle bundle = new Bundle();
            if (c5607aM3789b != null && (c5607aM3789b.getLocationType() == 2 || c5607aM3789b.getLocationType() == 4)) {
                str = "1";
            } else {
                str = "0";
            }
            bundle.putBundle("optBundle", C5628b.m17640a(this.f6224b));
            bundle.putString("isCacheLoc", str);
            m3774a(0, bundle);
            if (this.f6217F) {
                m3774a(13, (Bundle) null);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m3786a(C5602b c5602b, C5601a c5601a) {
        try {
            c5602b.m17277a(this.f6214C);
            c5602b.m17280a(this.f6224b);
            c5602b.m17283b(c5601a);
        } catch (Throwable th) {
            C5628b.m17647a(th, "ALManager", "initApsBase");
        }
    }

    /* JADX INFO: renamed from: a */
    public final C5607a m3771a(C5602b c5602b, boolean z) {
        if (!this.f6224b.isLocationCacheEnable()) {
            return null;
        }
        try {
            return c5602b.m17274a(z);
        } catch (Throwable th) {
            C5628b.m17647a(th, "ALManager", "doFirstCacheLoc");
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m3750a(C5602b c5602b) {
        try {
            c5602b.m17286d();
            c5602b.m17280a(new AMapLocationClientOption().setNeedAddress(false));
            c5602b.m17275a(true, new C5601a());
        } catch (Throwable th) {
            C5628b.m17647a(th, "ALManager", "apsLocation:doFirstNetLocate 2");
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m3751a(C5602b c5602b, C5607a c5607a) {
        if (c5607a != null) {
            try {
                if (c5607a.getErrorCode() == 0) {
                    c5602b.m17284b(c5607a);
                }
            } catch (Throwable th) {
                C5628b.m17647a(th, "ALManager", "apsLocation:doFirstAddCache");
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(23:0|2|(12:122|3|101|4|(1:6)|116|10|(1:12)|16|17|115|18)|(5:20|(1:37)(2:22|(3:25|(2:27|(1:31))|37)(1:24))|103|88|94)(1:34)|38|(5:40|113|41|(2:43|(1:45))|48)(1:53)|(3:111|55|56)(1:59)|107|60|(1:64)|123|68|(1:72)|120|73|(1:75)|78|(1:80)|(1:87)|103|88|94|(3:(0)|(1:106)|(1:119))) */
    /* JADX WARN: Can't wrap try/catch for region: R(34:0|2|122|3|101|4|(1:6)|116|10|(1:12)|16|17|115|18|(5:20|(1:37)(2:22|(3:25|(2:27|(1:31))|37)(1:24))|103|88|94)(1:34)|38|(5:40|113|41|(2:43|(1:45))|48)(1:53)|(3:111|55|56)(1:59)|107|60|(1:64)|123|68|(1:72)|120|73|(1:75)|78|(1:80)|(1:87)|103|88|94|(3:(0)|(1:106)|(1:119))) */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00e7, code lost:
    
        r8 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00e8, code lost:
    
        com.autonavi.aps.amapapi.utils.C5628b.m17647a(r8, "ALManager", "fixLastLocation");
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0119, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0124, code lost:
    
        com.autonavi.aps.amapapi.utils.C5628b.m17647a(r1, "ALManager", "apsLocation:callback");
     */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C5607a m3789b(C5602b c5602b) {
        C5607a c5607a;
        Throwable th;
        boolean zM17631l;
        boolean z;
        C5607a c5607aM17275a;
        boolean z2;
        String strM17355k;
        c cVar;
        C4046j c4046j;
        AMapLocation aMapLocationM86938clone = null;
        this.f6223a = null;
        C5601a c5601a = new C5601a();
        try {
            c5601a.m17239c(C5635i.m17762b());
            try {
                String apikey = AMapLocationClientOption.getAPIKEY();
                if (!TextUtils.isEmpty(apikey)) {
                    C3946fh.m4307a(this.f6214C, apikey);
                }
            } catch (Throwable th2) {
                C5628b.m17647a(th2, "ALManager", "apsLocation setAuthKey");
            }
            try {
                String umidtoken = UmidtokenInfo.getUmidtoken();
                if (!TextUtils.isEmpty(umidtoken)) {
                    C3948fj.m4395a(umidtoken);
                }
            } catch (Throwable th3) {
                C5628b.m17647a(th3, "ALManager", "apsLocation setUmidToken");
            }
            m3786a(c5602b, c5601a);
            zM17631l = C5627a.m17631l();
            z = false;
            try {
            } catch (Throwable th4) {
                C5628b.m17647a(th4, "ALManager", "apscach");
            }
        } catch (Throwable th5) {
            c5607a = null;
            th = th5;
            try {
                C5628b.m17647a(th, "ALManager", "apsLocation");
                return c5607a;
            } finally {
                try {
                    c5602b.m17287e();
                } catch (Throwable unused) {
                }
            }
        }
        if (this.f6219K.getCacheCallBack()) {
            c5607aM17275a = m3771a(c5602b, this.f6219K.getCacheCallBack());
            if (c5607aM17275a == null) {
                c5607aM17275a = null;
            } else if (!C5627a.m17609a(c5607aM17275a.getTime())) {
                if (this.f6219K.getCacheCallBack()) {
                    int cacheTimeOut = this.f6219K.getCacheTimeOut();
                    long jM17741a = C5635i.m17741a() - c5607aM17275a.getTime();
                    if (jM17741a > 0 && jM17741a < cacheTimeOut) {
                        this.f6223a = c5607aM17275a;
                        c5607aM17275a.setLocationType(10);
                    }
                }
                c5607aM17275a = null;
            }
            return c5607a;
        }
        c5607aM17275a = m3771a(c5602b, false);
        if (c5607aM17275a == null) {
            try {
                c5607aM17275a = c5602b.m17275a(!zM17631l, c5601a);
                if (c5607aM17275a != null) {
                    if (c5607aM17275a.getErrorCode() == 0) {
                        z = true;
                    }
                }
            } catch (Throwable th6) {
                try {
                    C5628b.m17647a(th6, "ALManager", "apsLocation:doFirstNetLocate");
                } catch (Throwable th7) {
                    th = th7;
                    c5607a = c5607aM17275a;
                    C5628b.m17647a(th, "ALManager", "apsLocation");
                    return c5607a;
                }
            }
            c5607a = c5607aM17275a;
            z2 = z;
            z = true;
        } else {
            c5607a = c5607aM17275a;
            z2 = false;
        }
        if (c5607a != null) {
            try {
                strM17355k = c5607a.m17355k();
                aMapLocationM86938clone = c5607a.m86938clone();
            } catch (Throwable th8) {
                th = th8;
                C5628b.m17647a(th, "ALManager", "apsLocation");
            }
        } else {
            strM17355k = null;
        }
        if (this.f6224b.isLocationCacheEnable() && (c4046j = this.f6231j) != null) {
            aMapLocationM86938clone = c4046j.m5141a(aMapLocationM86938clone, strM17355k, this.f6224b.getLastLocationLifeCycle());
        }
        if (this.f6219K.getCacheCallBack() && (cVar = this.f6225c) != null) {
            cVar.removeMessages(13);
        }
        Bundle bundle = new Bundle();
        if (aMapLocationM86938clone != null) {
            bundle.putParcelable("loc", aMapLocationM86938clone);
            bundle.putString("nb", c5607a.m17355k());
            bundle.putParcelable("statics", c5601a);
        }
        m3778a(bundle);
        if (z2) {
            m3751a(c5602b, c5607a);
        }
        if (z && zM17631l && !f6211g) {
            f6211g = true;
            m3750a(c5602b);
        }
        return c5607a;
    }

    /* JADX INFO: renamed from: n */
    public final void m3814n() {
        try {
            if (f6208G || (!this.f6241t && !this.f6222N)) {
                f6208G = false;
                this.f6222N = true;
                m3813m();
            } else {
                try {
                    if (this.f6241t && !m3788a() && !this.f6246y) {
                        this.f6246y = true;
                        m3816p();
                    }
                } catch (Throwable th) {
                    this.f6246y = true;
                    C5628b.m17647a(th, "ALManager", "doLBSLocation reStartService");
                }
                if (m3809i()) {
                    this.f6246y = false;
                    Bundle bundle = new Bundle();
                    bundle.putBundle("optBundle", C5628b.m17640a(this.f6224b));
                    bundle.putString("d", UmidtokenInfo.getUmidtoken());
                    if (!this.f6226d.m4842b()) {
                        m3774a(1, bundle);
                    }
                }
            }
        } catch (Throwable th2) {
            try {
                C5628b.m17647a(th2, "ALManager", "doLBSLocation");
                try {
                    if (this.f6224b.isOnceLocation()) {
                        return;
                    }
                    m3815o();
                } catch (Throwable unused) {
                }
            } finally {
                try {
                    if (!this.f6224b.isOnceLocation()) {
                        m3815o();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m3815o() {
        if (this.f6224b.getLocationMode() != AMapLocationClientOption.AMapLocationMode.Device_Sensors) {
            m3775a(PointerIconCompat.TYPE_TOP_RIGHT_DIAGONAL_DOUBLE_ARROW, (Object) null, this.f6224b.getInterval() >= 1000 ? this.f6224b.getInterval() : 1000L);
        }
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.d$b */
    /* JADX INFO: compiled from: AmapLocationManager.java */
    public static class b extends HandlerThread {

        /* JADX INFO: renamed from: a */
        public C3885d f6252a;

        public b(String str, C3885d c3885d) {
            super(str);
            this.f6252a = c3885d;
        }

        @Override // android.os.HandlerThread
        public final void onLooperPrepared() {
            try {
                this.f6252a.f6231j.m5142a();
                C5632f.m17690a(this.f6252a.f6214C);
                this.f6252a.m3816p();
                C3885d c3885d = this.f6252a;
                if (c3885d != null && c3885d.f6214C != null) {
                    C5627a.m17613b(this.f6252a.f6214C);
                    C5627a.m17604a(this.f6252a.f6214C);
                }
                super.onLooperPrepared();
            } catch (Throwable unused) {
            }
        }

        @Override // android.os.HandlerThread, java.lang.Thread, java.lang.Runnable
        public final void run() {
            try {
                super.run();
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m3816p() {
        try {
            if (this.f6233l == null) {
                this.f6233l = new Messenger(this.f6225c);
            }
            m3776a(m3817q());
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: q */
    public final Intent m3817q() {
        String strM4293f;
        if (this.f6234m == null) {
            this.f6234m = new Intent(this.f6214C, (Class<?>) APSService.class);
        }
        try {
            if (!TextUtils.isEmpty(AMapLocationClientOption.getAPIKEY())) {
                strM4293f = AMapLocationClientOption.getAPIKEY();
            } else {
                strM4293f = C3945fg.m4293f(this.f6214C);
            }
        } catch (Throwable th) {
            C5628b.m17647a(th, "ALManager", "startServiceImpl p2");
            strM4293f = "";
        }
        this.f6234m.putExtra("a", strM4293f);
        this.f6234m.putExtra("b", C3945fg.m4290c(this.f6214C));
        this.f6234m.putExtra("d", UmidtokenInfo.getUmidtoken());
        return this.f6234m;
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.d$a */
    /* JADX INFO: compiled from: AmapLocationManager.java */
    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0 */
        /* JADX WARN: Type inference failed for: r0v1 */
        /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r0v7 */
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            ?? r0 = 0;
            try {
                super.handleMessage(message);
                int i = message.what;
                if (i == 11) {
                    C3885d.this.m3778a(message.getData());
                    return;
                }
                if (i == 12) {
                    C3885d.this.m3792b(message);
                    return;
                }
                if (i != 1011) {
                    try {
                        switch (i) {
                            case 1002:
                                C3885d.this.m3797c((AMapLocationListener) message.obj);
                                break;
                            case 1003:
                                C3885d.this.m3810j();
                                C3885d.this.m3774a(13, (Bundle) null);
                                break;
                            case 1004:
                                C3885d.this.m3812l();
                                C3885d.this.m3774a(14, (Bundle) null);
                                break;
                            case 1005:
                                C3885d.this.m3801d((AMapLocationListener) message.obj);
                                break;
                            default:
                                switch (i) {
                                    case PointerIconCompat.TYPE_HORIZONTAL_DOUBLE_ARROW /* 1014 */:
                                        C3885d.this.m3779a(message);
                                        break;
                                    case 1015:
                                        C3885d c3885d = C3885d.this;
                                        c3885d.f6226d.m4838a(c3885d.f6224b);
                                        C3885d.this.m3775a(1025, (Object) null, 300000L);
                                        break;
                                    case PointerIconCompat.TYPE_TOP_RIGHT_DIAGONAL_DOUBLE_ARROW /* 1016 */:
                                        if (C5635i.m17792m(C3885d.this.f6214C)) {
                                            C3885d.this.m3818r();
                                        } else if (C3885d.this.f6226d.m4842b()) {
                                            C3885d.this.m3775a(PointerIconCompat.TYPE_TOP_RIGHT_DIAGONAL_DOUBLE_ARROW, (Object) null, 1000L);
                                        } else {
                                            C3885d.this.m3814n();
                                        }
                                        break;
                                    case PointerIconCompat.TYPE_TOP_LEFT_DIAGONAL_DOUBLE_ARROW /* 1017 */:
                                        C3885d.this.f6226d.m4830a();
                                        C3885d.this.m3772a(1025);
                                        break;
                                    case PointerIconCompat.TYPE_ZOOM_IN /* 1018 */:
                                        C3885d c3885d2 = C3885d.this;
                                        AMapLocationClientOption aMapLocationClientOption = (AMapLocationClientOption) message.obj;
                                        c3885d2.f6224b = aMapLocationClientOption;
                                        if (aMapLocationClientOption != null) {
                                            c3885d2.m3819s();
                                        }
                                        break;
                                    default:
                                        switch (i) {
                                            case 1023:
                                                C3885d.this.m3795c(message);
                                                break;
                                            case 1024:
                                                C3885d.this.m3799d(message);
                                                break;
                                            case 1025:
                                                if (C3885d.this.f6226d.m4851f()) {
                                                    C3885d.this.f6226d.m4830a();
                                                    C3885d c3885d3 = C3885d.this;
                                                    c3885d3.f6226d.m4838a(c3885d3.f6224b);
                                                }
                                                C3885d.this.m3775a(1025, (Object) null, 300000L);
                                                break;
                                            case 1026:
                                                C3885d.this.f6215D.m4626a(C3885d.this.f6224b);
                                                break;
                                            case 1027:
                                                C3885d.this.f6215D.m4619a();
                                                break;
                                            case 1028:
                                                C3885d.this.m3807g((AMapLocation) message.obj);
                                                break;
                                        }
                                        break;
                                }
                                break;
                        }
                    } catch (Throwable th) {
                        r0 = message;
                        th = th;
                        if (r0 == 0) {
                            r0 = "handleMessage";
                        }
                        C5628b.m17647a(th, "AMapLocationManage$MHandlerr", r0);
                        return;
                    }
                }
                C3885d.this.m3774a(14, (Bundle) null);
                C3885d.this.m3806g();
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m3818r() {
        try {
            StringBuilder sb = new StringBuilder();
            new C5601a().m17247f("#2001");
            sb.append("模糊权限下不支持低功耗定位#2001");
            C5633g.m17710a((String) null, 2153);
            C5607a c5607a = new C5607a("");
            c5607a.setErrorCode(20);
            c5607a.setLocationDetail(sb.toString());
            m3807g(c5607a);
        } catch (Throwable th) {
            C5628b.m17647a(th, "ALManager", "apsLocation:callback");
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m3805f(AMapLocation aMapLocation) {
        AMapLocation aMapLocationM17541a;
        if (aMapLocation == null) {
            return;
        }
        try {
            C5619b c5619b = C4046j.f7481b;
            if (c5619b == null) {
                C4046j c4046j = this.f6231j;
                aMapLocationM17541a = c4046j != null ? c4046j.m5144b() : null;
            } else {
                aMapLocationM17541a = c5619b.m17541a();
            }
            C5633g.m17709a(aMapLocationM17541a, aMapLocation);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m3819s() {
        this.f6226d.m4841b(this.f6224b);
        this.f6215D.m4629b(this.f6224b);
        if (this.f6217F && !this.f6224b.getLocationMode().equals(this.f6238q)) {
            m3812l();
            m3810j();
        }
        this.f6238q = this.f6224b.getLocationMode();
        if (this.f6240s != null) {
            if (this.f6224b.isOnceLocation()) {
                this.f6240s.m17717a(this.f6214C, 0);
            } else {
                this.f6240s.m17717a(this.f6214C, 1);
            }
            this.f6240s.m17718a(this.f6214C, this.f6224b);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m3807g(AMapLocation aMapLocation) {
        try {
            if (this.f6230i && this.f6232k != null) {
                Bundle bundle = new Bundle();
                bundle.putBundle("optBundle", C5628b.m17640a(this.f6224b));
                m3774a(0, bundle);
                if (this.f6217F) {
                    m3774a(13, (Bundle) null);
                }
                this.f6230i = false;
            }
            m3803e(aMapLocation);
        } catch (Throwable th) {
            C5628b.m17647a(th, "ALManager", "resultGpsLocationSuccess");
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m3778a(Bundle bundle) {
        C5601a c5601a;
        AMapLocation aMapLocation;
        C3992h c3992h;
        AMapLocation aMapLocationM4829a = null;
        if (bundle != null) {
            try {
                bundle.setClassLoader(AMapLocation.class.getClassLoader());
                aMapLocation = (AMapLocation) bundle.getParcelable("loc");
                this.f6212A = bundle.getString("nb");
                c5601a = (C5601a) bundle.getParcelable("statics");
                if (aMapLocation != null) {
                    try {
                        if (aMapLocation.getErrorCode() == 0 && (c3992h = this.f6226d) != null) {
                            c3992h.m4844c();
                            if (!TextUtils.isEmpty(aMapLocation.getAdCode())) {
                                C3992h.f7155y = aMapLocation;
                            }
                        }
                    } catch (Throwable th) {
                        th = th;
                        C5628b.m17647a(th, "AmapLocationManager", "resultLbsLocationSuccess");
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                c5601a = null;
                C5628b.m17647a(th, "AmapLocationManager", "resultLbsLocationSuccess");
            }
        } else {
            c5601a = null;
            aMapLocation = null;
        }
        C3992h c3992h2 = this.f6226d;
        aMapLocationM4829a = c3992h2 != null ? c3992h2.m4829a(aMapLocation, this.f6212A) : aMapLocation;
        m3782a(aMapLocationM4829a, c5601a);
    }

    /* JADX INFO: renamed from: b */
    public final void m3792b(Message message) {
        try {
            AMapLocation aMapLocation = (AMapLocation) message.obj;
            if (this.f6229h && this.f6232k != null) {
                Bundle bundle = new Bundle();
                bundle.putBundle("optBundle", C5628b.m17640a(this.f6224b));
                m3774a(0, bundle);
                if (this.f6217F) {
                    m3774a(13, (Bundle) null);
                }
                this.f6229h = false;
            }
            m3782a(aMapLocation, (C5601a) null);
            m3772a(1025);
            m3775a(1025, (Object) null, 300000L);
        } catch (Throwable th) {
            C5628b.m17647a(th, "ALManager", "resultGpsLocationSuccess");
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m3773a(int i, Notification notification) {
        if (i == 0 || notification == null) {
            return;
        }
        try {
            Bundle bundle = new Bundle();
            bundle.putInt("i", i);
            bundle.putParcelable(IAdInterListener.AdReqParam.HEIGHT, notification);
            m3775a(1023, bundle, 0L);
        } catch (Throwable th) {
            C5628b.m17647a(th, "ALManager", "disableBackgroundLocation");
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m3795c(Message message) {
        if (message == null) {
            return;
        }
        try {
            Bundle data = message.getData();
            if (data == null) {
                return;
            }
            int i = data.getInt("i", 0);
            Notification notification = (Notification) data.getParcelable(IAdInterListener.AdReqParam.HEIGHT);
            Intent intentM3817q = m3817q();
            intentM3817q.putExtra("i", i);
            intentM3817q.putExtra(IAdInterListener.AdReqParam.HEIGHT, notification);
            intentM3817q.putExtra(C5084g.f16817a, 1);
            m3777a(intentM3817q, true);
        } catch (Throwable th) {
            C5628b.m17647a(th, "ALManager", "doEnableBackgroundLocation");
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m3787a(boolean z) {
        try {
            Bundle bundle = new Bundle();
            bundle.putBoolean(C5271j.f18472a, z);
            m3775a(1024, bundle, 0L);
        } catch (Throwable th) {
            C5628b.m17647a(th, "ALManager", "disableBackgroundLocation");
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m3799d(Message message) {
        if (message == null) {
            return;
        }
        try {
            Bundle data = message.getData();
            if (data == null) {
                return;
            }
            boolean z = data.getBoolean(C5271j.f18472a, true);
            Intent intentM3817q = m3817q();
            intentM3817q.putExtra(C5271j.f18472a, z);
            intentM3817q.putExtra(C5084g.f16817a, 2);
            m3777a(intentM3817q, false);
        } catch (Throwable th) {
            C5628b.m17647a(th, "ALManager", "doDisableBackgroundLocation");
        }
    }

    /* JADX INFO: renamed from: t */
    public final boolean m3820t() {
        if (C5635i.m17789j(this.f6214C)) {
            if (C5631e.m17688b(((Application) this.f6214C.getApplicationContext()).getBaseContext(), "checkSelfPermission", "android.permission.FOREGROUND_SERVICE") != 0) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public final void m3777a(Intent intent, boolean z) {
        Context context = this.f6214C;
        if (context != null) {
            if (z) {
                if (!m3820t()) {
                    Log.e("amapapi", "-------------调用后台定位服务，缺少权限：android.permission.FOREGROUND_SERVICE--------------");
                    return;
                } else {
                    try {
                        this.f6214C.getClass().getMethod("startForegroundService", Intent.class).invoke(this.f6214C, intent);
                    } catch (Throwable unused) {
                        this.f6214C.startService(intent);
                    }
                }
            } else {
                context.startService(intent);
            }
            this.f6213B = true;
        }
    }
}
