package com.autonavi.aps.amapapi;

import android.content.Context;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.net.wifi.WifiInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import androidx.core.view.MotionEventCompat;
import com.amap.api.col.p0933l.AbstractC4082ki;
import com.amap.api.col.p0933l.AbstractRunnableC4048jb;
import com.amap.api.col.p0933l.C3945fg;
import com.amap.api.col.p0933l.C3948fj;
import com.amap.api.col.p0933l.C3949fk;
import com.amap.api.col.p0933l.C3957fs;
import com.amap.api.col.p0933l.C3985gt;
import com.amap.api.col.p0933l.C3987gv;
import com.amap.api.col.p0933l.C4002hj;
import com.amap.api.col.p0933l.C4009hq;
import com.amap.api.col.p0933l.C4012ht;
import com.amap.api.col.p0933l.C4021ib;
import com.amap.api.col.p0933l.C4023id;
import com.amap.api.col.p0933l.C4024ie;
import com.amap.api.col.p0933l.C4030ik;
import com.amap.api.col.p0933l.C4040iu;
import com.amap.api.col.p0933l.C4042iw;
import com.amap.api.col.p0933l.C4047ja;
import com.amap.api.col.p0933l.C4056jj;
import com.amap.api.col.p0933l.C4058jl;
import com.amap.api.col.p0933l.C4079kf;
import com.amap.api.col.p0933l.C4088ko;
import com.amap.api.col.p0933l.C4089kp;
import com.amap.api.col.p0933l.C4093kt;
import com.amap.api.col.p0933l.C4094ku;
import com.amap.api.col.p0933l.InterfaceC4095kv;
import com.autonavi.aps.amapapi.restruct.C5612e;
import com.autonavi.aps.amapapi.restruct.C5616i;
import com.autonavi.aps.amapapi.security.C5617a;
import com.autonavi.aps.amapapi.trans.C5622b;
import com.autonavi.aps.amapapi.utils.C5627a;
import com.autonavi.aps.amapapi.utils.C5628b;
import com.autonavi.aps.amapapi.utils.C5635i;
import com.kuaishou.weapon.p887p0.C13009t;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.crypto.KeyGenerator;

/* JADX INFO: renamed from: com.autonavi.aps.amapapi.c */
/* JADX INFO: compiled from: CollectionManager.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C5603c implements InterfaceC4095kv {

    /* JADX INFO: renamed from: k */
    private static long f20534k;

    /* JADX INFO: renamed from: a */
    Context f20535a;

    /* JADX INFO: renamed from: d */
    C4079kf f20538d;

    /* JADX INFO: renamed from: e */
    C4023id f20539e;

    /* JADX INFO: renamed from: g */
    private Handler f20541g;

    /* JADX INFO: renamed from: h */
    private LocationManager f20542h;

    /* JADX INFO: renamed from: i */
    private a f20543i;

    /* JADX INFO: renamed from: f */
    private ArrayList<C4058jl> f20540f = new ArrayList<>();

    /* JADX INFO: renamed from: b */
    C5616i f20536b = null;

    /* JADX INFO: renamed from: c */
    C5612e f20537c = null;

    /* JADX INFO: renamed from: j */
    private volatile boolean f20544j = false;

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ byte[] m17303f() {
        return m17296a(128);
    }

    public C5603c(Context context) {
        this.f20535a = null;
        this.f20535a = context;
        C4023id c4023id = new C4023id();
        this.f20539e = c4023id;
        C4030ik.m5104a(this.f20535a, c4023id, C3985gt.f7105k, 100, 1024000, "0");
        C4023id c4023id2 = this.f20539e;
        int i = C5627a.f20835g;
        boolean z = C5627a.f20833e;
        int i2 = C5627a.f20834f;
        c4023id2.f7392f = new C4042iw(context, i, "kKey", new C4040iu(context, z, i2, i2 * 10, "carrierLocKey"));
        this.f20539e.f7391e = new C4002hj();
    }

    /* JADX INFO: renamed from: com.autonavi.aps.amapapi.c$a */
    /* JADX INFO: compiled from: CollectionManager.java */
    public static class a implements LocationListener {

        /* JADX INFO: renamed from: a */
        private C5603c f20546a;

        @Override // android.location.LocationListener
        public final void onProviderDisabled(String str) {
        }

        @Override // android.location.LocationListener
        public final void onProviderEnabled(String str) {
        }

        @Override // android.location.LocationListener
        public final void onStatusChanged(String str, int i, Bundle bundle) {
        }

        public a(C5603c c5603c) {
            this.f20546a = c5603c;
        }

        /* JADX INFO: renamed from: a */
        public final void m17313a(C5603c c5603c) {
            this.f20546a = c5603c;
        }

        /* JADX INFO: renamed from: a */
        public final void m17312a() {
            this.f20546a = null;
        }

        @Override // android.location.LocationListener
        public final void onLocationChanged(Location location) {
            try {
                C5603c c5603c = this.f20546a;
                if (c5603c != null) {
                    c5603c.m17306a(location);
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m17305a() {
        LocationManager locationManager;
        if (C5635i.m17792m(this.f20535a)) {
            return;
        }
        try {
            a aVar = this.f20543i;
            if (aVar != null && (locationManager = this.f20542h) != null) {
                locationManager.removeUpdates(aVar);
            }
            a aVar2 = this.f20543i;
            if (aVar2 != null) {
                aVar2.m17312a();
            }
            if (this.f20544j) {
                m17304g();
                this.f20536b.m17485a((C5603c) null);
                this.f20537c.m17421a((C5603c) null);
                this.f20537c = null;
                this.f20536b = null;
                this.f20541g = null;
                this.f20544j = false;
            }
        } catch (Throwable th) {
            C5628b.m17647a(th, "clm", "stc");
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m17307a(C5612e c5612e, C5616i c5616i, Handler handler) {
        LocationManager locationManager;
        if (this.f20544j || c5612e == null || c5616i == null || handler == null || C5635i.m17792m(this.f20535a)) {
            return;
        }
        this.f20544j = true;
        this.f20537c = c5612e;
        this.f20536b = c5616i;
        c5616i.m17485a(this);
        this.f20537c.m17421a(this);
        this.f20541g = handler;
        try {
            if (this.f20542h == null) {
                this.f20542h = (LocationManager) this.f20535a.getSystemService("location");
            }
            if (this.f20543i == null) {
                this.f20543i = new a(this);
            }
            this.f20543i.m17313a(this);
            a aVar = this.f20543i;
            if (aVar != null && (locationManager = this.f20542h) != null) {
                locationManager.requestLocationUpdates("passive", 1000L, -1.0f, aVar);
            }
            if (this.f20538d == null) {
                C4079kf c4079kf = new C4079kf("6.2.0", C3945fg.m4293f(this.f20535a), "S128DF1572465B890OE3F7A13167KLEI", C3945fg.m4290c(this.f20535a), this);
                this.f20538d = c4079kf;
                c4079kf.m5354a(C3948fj.m4409g()).m5355b(C3948fj.m4411h(this.f20535a)).m5356c(C3948fj.m4391a(this.f20535a)).m5357d(C3948fj.m4410g(this.f20535a)).m5358e(C3948fj.m4430w(this.f20535a)).m5359f(C3948fj.m4414i(this.f20535a)).m5360g(Build.MODEL).m5361h(Build.MANUFACTURER).m5362i(Build.BRAND).m5352a(Build.VERSION.SDK_INT).m5363j(Build.VERSION.RELEASE).m5353a(C4089kp.m5375a(C3948fj.m4404d())).m5364k(C3948fj.m4404d());
                C4079kf.m5350b();
            }
        } catch (Throwable th) {
            C5628b.m17647a(th, "col", "init");
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m17308b() {
        try {
            Handler handler = this.f20541g;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.autonavi.aps.amapapi.c.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        C5616i c5616i;
                        try {
                            C5603c c5603c = C5603c.this;
                            if (c5603c.f20538d == null || (c5616i = c5603c.f20536b) == null) {
                                return;
                            }
                            C4079kf.m5351b(c5616i.m17484a());
                        } catch (Throwable th) {
                            C5628b.m17647a(th, "cl", "upwr");
                        }
                    }
                });
            }
        } catch (Throwable th) {
            C5628b.m17647a(th, "cl", "upw");
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m17309c() {
        C5612e c5612e;
        try {
            if (this.f20538d == null || (c5612e = this.f20537c) == null) {
                return;
            }
            C4079kf.m5346a(c5612e.m17420a());
        } catch (Throwable th) {
            C5628b.m17647a(th, "cl", "upc");
        }
    }

    /* JADX INFO: renamed from: com.autonavi.aps.amapapi.c$b */
    /* JADX INFO: compiled from: CollectionManager.java */
    public class b extends AbstractRunnableC4048jb {

        /* JADX INFO: renamed from: b */
        private int f20548b;

        /* JADX INFO: renamed from: c */
        private Location f20549c;

        public b(int i) {
            this.f20548b = i;
        }

        public b(C5603c c5603c, Location location) {
            this(1);
            this.f20549c = location;
        }

        /* JADX INFO: renamed from: a */
        private void m17314a() {
            try {
                if (this.f20549c == null || !C5603c.this.f20544j || C5635i.m17792m(C5603c.this.f20535a)) {
                    return;
                }
                Bundle extras = this.f20549c.getExtras();
                int i = extras != null ? extras.getInt("satellites") : 0;
                if (C5635i.m17750a(this.f20549c, i)) {
                    return;
                }
                C5616i c5616i = C5603c.this.f20536b;
                if (c5616i != null && !c5616i.f20703s) {
                    c5616i.m17494f();
                }
                ArrayList<C4089kp> arrayListM17484a = C5603c.this.f20536b.m17484a();
                List<AbstractC4082ki> listM17420a = C5603c.this.f20537c.m17420a();
                C4056jj.a aVar = new C4056jj.a();
                C4088ko c4088ko = new C4088ko();
                c4088ko.f7623i = this.f20549c.getAccuracy();
                c4088ko.f7620f = this.f20549c.getAltitude();
                c4088ko.f7618d = this.f20549c.getLatitude();
                c4088ko.f7622h = this.f20549c.getBearing();
                c4088ko.f7619e = this.f20549c.getLongitude();
                c4088ko.f7624j = this.f20549c.isFromMockProvider();
                c4088ko.f7615a = this.f20549c.getProvider();
                c4088ko.f7621g = this.f20549c.getSpeed();
                c4088ko.f7626l = (byte) i;
                c4088ko.f7616b = System.currentTimeMillis();
                c4088ko.f7617c = this.f20549c.getTime();
                c4088ko.f7625k = this.f20549c.getTime();
                aVar.f7521a = c4088ko;
                aVar.f7522b = arrayListM17484a;
                WifiInfo wifiInfoM17490c = C5603c.this.f20536b.m17490c();
                if (wifiInfoM17490c != null) {
                    aVar.f7523c = C4089kp.m5375a(wifiInfoM17490c.getBSSID());
                }
                aVar.f7524d = C5616i.f20677A;
                aVar.f7526f = this.f20549c.getTime();
                aVar.f7527g = (byte) C3948fj.m4421m(C5603c.this.f20535a);
                aVar.f7528h = C3948fj.m4425r(C5603c.this.f20535a);
                aVar.f7525e = C5603c.this.f20536b.m17499k();
                aVar.f7530j = C5635i.m17748a(C5603c.this.f20535a);
                aVar.f7529i = listM17420a;
                C4058jl c4058jlM5345a = C4079kf.m5345a(aVar);
                if (c4058jlM5345a == null) {
                    return;
                }
                synchronized (C5603c.this.f20540f) {
                    try {
                        C5603c.this.f20540f.add(c4058jlM5345a);
                        if (C5603c.this.f20540f.size() >= 5) {
                            C5603c.this.m17311e();
                        }
                    } finally {
                    }
                }
                C5603c.this.m17310d();
            } catch (Throwable th) {
                C5628b.m17647a(th, "cl", "coll");
            }
        }

        /* JADX INFO: renamed from: b */
        private void m17315b() {
            if (C5635i.m17792m(C5603c.this.f20535a)) {
                return;
            }
            C4009hq c4009hqM4907a = null;
            try {
                long unused = C5603c.f20534k = System.currentTimeMillis();
                if (C5603c.this.f20539e.f7392f.m5115d()) {
                    c4009hqM4907a = C4009hq.m4907a(new File(C5603c.this.f20539e.f7387a), C5603c.this.f20539e.f7388b);
                    ArrayList arrayList = new ArrayList();
                    byte[] bArrM17303f = C5603c.m17303f();
                    if (bArrM17303f != null) {
                        List listM17298b = C5603c.m17298b(c4009hqM4907a, C5603c.this.f20539e, arrayList, bArrM17303f);
                        if (listM17298b != null && listM17298b.size() != 0) {
                            C5603c.this.f20539e.f7392f.mo5114a_(true);
                            if (C4079kf.m5347a(C3957fs.m4542b(C4079kf.m5349a(C5617a.m17508a(bArrM17303f), C3949fk.m4448b(bArrM17303f, C4079kf.m5348a(), C3957fs.m4544c()), listM17298b)))) {
                                C5603c.m17299b(c4009hqM4907a, arrayList);
                            }
                        }
                        try {
                            c4009hqM4907a.close();
                            return;
                        } catch (Throwable unused2) {
                            return;
                        }
                    }
                    try {
                        c4009hqM4907a.close();
                        return;
                    } catch (Throwable unused3) {
                        return;
                    }
                }
                if (c4009hqM4907a != null) {
                    try {
                        c4009hqM4907a.close();
                    } catch (Throwable unused4) {
                    }
                }
            } catch (Throwable th) {
                try {
                    C3987gv.m4789b(th, "leg", "uts");
                    if (c4009hqM4907a != null) {
                        try {
                            c4009hqM4907a.close();
                        } catch (Throwable unused5) {
                        }
                    }
                } catch (Throwable th2) {
                    if (c4009hqM4907a != null) {
                        try {
                            c4009hqM4907a.close();
                        } catch (Throwable unused6) {
                        }
                    }
                    throw th2;
                }
            }
        }

        @Override // com.amap.api.col.p0933l.AbstractRunnableC4048jb
        public final void runTask() {
            int i = this.f20548b;
            if (i == 1) {
                m17314a();
            } else if (i == 2) {
                m17315b();
            } else if (i == 3) {
                C5603c.this.m17304g();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m17306a(Location location) {
        try {
            Handler handler = this.f20541g;
            if (handler != null) {
                handler.post(new b(this, location));
            }
        } catch (Throwable th) {
            C3987gv.m4789b(th, "cl", "olcc");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public void m17304g() {
        ArrayList<C4058jl> arrayList;
        try {
            if (!C5635i.m17792m(this.f20535a) && (arrayList = this.f20540f) != null && arrayList.size() != 0) {
                ArrayList<C4058jl> arrayList2 = new ArrayList();
                synchronized (this.f20540f) {
                    arrayList2.addAll(this.f20540f);
                    this.f20540f.clear();
                }
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] bArrM17296a = m17296a(256);
                if (bArrM17296a == null) {
                    return;
                }
                byteArrayOutputStream.write(m17302c(bArrM17296a.length));
                byteArrayOutputStream.write(bArrM17296a);
                for (C4058jl c4058jl : arrayList2) {
                    byte[] bArrM5193b = c4058jl.m5193b();
                    if (bArrM5193b.length >= 10 && bArrM5193b.length <= 65535) {
                        byte[] bArrM4448b = C3949fk.m4448b(bArrM17296a, bArrM5193b, C3957fs.m4544c());
                        byteArrayOutputStream.write(m17302c(bArrM4448b.length));
                        byteArrayOutputStream.write(bArrM4448b);
                        byteArrayOutputStream.write(m17300b(c4058jl.m5192a()));
                    }
                }
                C4024ie.m5074a(Long.toString(System.currentTimeMillis()), byteArrayOutputStream.toByteArray(), this.f20539e);
            }
        } catch (Throwable th) {
            C5628b.m17647a(th, "clm", "wtD");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static void m17299b(C4009hq c4009hq, List<String> list) {
        if (c4009hq != null) {
            try {
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    c4009hq.m4930c(it.next());
                }
                c4009hq.close();
            } catch (Throwable th) {
                C3987gv.m4789b(th, C13009t.f54755p, "dlo");
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m17310d() {
        try {
            if (!C5635i.m17792m(this.f20535a) && System.currentTimeMillis() - f20534k >= 60000) {
                C4047ja.m5149a().m5156a(new b(2));
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m17311e() {
        try {
            C4047ja.m5149a().m5156a(new b(3));
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(9:14|89|15|16|79|17|(1:(0))(3:103|22|(1:(2:101|25))(3:27|28|(10:33|(7:93|36|37|85|38|39|34)|114|42|99|43|44|91|45|(6:95|50|105|51|113|63)(0))(0)))|107|20) */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00cb, code lost:
    
        r7.close();
     */
    /* JADX WARN: Removed duplicated region for block: B:105:0x00d5 A[EXC_TOP_SPLITTER, PHI: r5 r9 r16
  0x00d5: PHI (r5v3 int) = (r5v4 int), (r5v5 int), (r5v5 int) binds: [B:60:0x00f7, B:75:0x00d5, B:50:0x00d2] A[DONT_GENERATE, DONT_INLINE]
  0x00d5: PHI (r9v1 com.amap.api.col.3l.hq$b) = (r9v2 com.amap.api.col.3l.hq$b), (r9v3 com.amap.api.col.3l.hq$b), (r9v3 com.amap.api.col.3l.hq$b) binds: [B:60:0x00f7, B:75:0x00d5, B:50:0x00d2] A[DONT_GENERATE, DONT_INLINE]
  0x00d5: PHI (r16v3 java.lang.String[]) = (r16v4 java.lang.String[]), (r16v6 java.lang.String[]), (r16v6 java.lang.String[]) binds: [B:60:0x00f7, B:75:0x00d5, B:50:0x00d2] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x00fe A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x00f4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static List<C4058jl> m17298b(C4009hq c4009hq, C4023id c4023id, List<String> list, byte[] bArr) {
        String[] list2;
        String[] strArr;
        C4009hq.b bVarM4924a;
        String str;
        ArrayList arrayList = new ArrayList();
        try {
            File fileM4928b = c4009hq.m4928b();
            if (fileM4928b == null || !fileM4928b.exists() || (list2 = fileM4928b.list()) == null) {
                return arrayList;
            }
            int length = list2.length;
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                String str2 = list2[i2];
                if (str2.contains(".0")) {
                    InputStream inputStreamM4946a = null;
                    try {
                        str = str2.split("\\.")[i];
                        try {
                            bVarM4924a = c4009hq.m4924a(str);
                        } catch (Throwable unused) {
                            strArr = list2;
                            bVarM4924a = null;
                            if (inputStreamM4946a != null) {
                                try {
                                    inputStreamM4946a.close();
                                } catch (Throwable unused2) {
                                }
                            }
                            if (bVarM4924a != null) {
                                try {
                                    bVarM4924a.close();
                                } catch (Throwable unused3) {
                                }
                            }
                            i2++;
                            list2 = strArr;
                            i = 0;
                        }
                    } catch (Throwable unused4) {
                    }
                    if (bVarM4924a != null) {
                        try {
                            inputStreamM4946a = bVarM4924a.m4946a();
                        } catch (Throwable unused5) {
                            strArr = list2;
                        }
                        if (inputStreamM4946a != null) {
                            byte[] bArr2 = new byte[2];
                            inputStreamM4946a.read(bArr2);
                            int iM17761b = C5635i.m17761b(bArr2);
                            if (iM17761b != 0 && iM17761b <= 65535) {
                                byte[] bArr3 = new byte[iM17761b];
                                inputStreamM4946a.read(bArr3);
                                byte[] bArr4 = new byte[2];
                                int length2 = i;
                                while (inputStreamM4946a.read(bArr4) >= 0) {
                                    try {
                                        byte[] bArr5 = new byte[C5635i.m17761b(bArr4)];
                                        inputStreamM4946a.read(bArr5);
                                        byte[] bArrM4445a = C3949fk.m4445a(bArr3, bArr5, C3957fs.m4544c());
                                        length2 += bArrM4445a.length;
                                        byte[] bArr6 = new byte[4];
                                        inputStreamM4946a.read(bArr6);
                                        strArr = list2;
                                        try {
                                            arrayList.add(new C4058jl(m17291a(bArr6), C3949fk.m4448b(bArr, C3957fs.m4542b(bArrM4445a), C3957fs.m4544c())));
                                            list2 = strArr;
                                        } catch (Throwable unused6) {
                                            if (inputStreamM4946a != null) {
                                            }
                                            if (bVarM4924a != null) {
                                            }
                                            i2++;
                                            list2 = strArr;
                                            i = 0;
                                        }
                                    } catch (Throwable unused7) {
                                        strArr = list2;
                                    }
                                }
                                strArr = list2;
                                i3 += length2;
                                try {
                                    list.add(str);
                                    try {
                                    } catch (Throwable unused8) {
                                        if (inputStreamM4946a != null) {
                                        }
                                        if (bVarM4924a != null) {
                                        }
                                        i2++;
                                        list2 = strArr;
                                        i = 0;
                                    }
                                } catch (Throwable unused9) {
                                }
                                if (i3 <= c4023id.f7392f.mo4678a()) {
                                    try {
                                        inputStreamM4946a.close();
                                    } catch (Throwable unused10) {
                                    }
                                    bVarM4924a.close();
                                    i2++;
                                    list2 = strArr;
                                    i = 0;
                                }
                            }
                        } else if (inputStreamM4946a != null) {
                            try {
                                inputStreamM4946a.close();
                            } catch (Throwable unused11) {
                            }
                        }
                    } else if (bVarM4924a != null) {
                    }
                    bVarM4924a.close();
                }
                strArr = list2;
                i2++;
                list2 = strArr;
                i = 0;
            }
            return arrayList;
        } catch (Throwable th) {
            C3987gv.m4789b(th, C13009t.f54755p, "upc");
        }
        return arrayList;
        try {
            bVarM4924a.close();
            break;
        } catch (Throwable unused12) {
        }
        return arrayList;
    }

    @Override // com.amap.api.col.p0933l.InterfaceC4095kv
    /* JADX INFO: renamed from: a */
    public final C4094ku mo5431a(C4093kt c4093kt) {
        try {
            C5622b c5622b = new C5622b();
            c5622b.m17569a(c4093kt.f7657b);
            c5622b.m17568a(c4093kt.f7656a);
            c5622b.m17570a(c4093kt.f7659d);
            C4012ht.m4964a();
            C4021ib c4021ibM4966a = C4012ht.m4966a(c5622b);
            C4094ku c4094ku = new C4094ku();
            c4094ku.f7663c = c4021ibM4966a.f7381a;
            c4094ku.f7662b = c4021ibM4966a.f7382b;
            c4094ku.f7661a = 200;
            return c4094ku;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private static byte[] m17296a(int i) {
        try {
            KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
            if (keyGenerator == null) {
                return null;
            }
            keyGenerator.init(i);
            return keyGenerator.generateKey().getEncoded();
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private static int m17291a(byte[] bArr) {
        return ((bArr[0] & 255) << 24) | (bArr[3] & 255) | ((bArr[2] & 255) << 8) | ((bArr[1] & 255) << 16);
    }

    /* JADX INFO: renamed from: b */
    private static byte[] m17300b(int i) {
        return new byte[]{(byte) ((i >> 24) & 255), (byte) ((i >> 16) & 255), (byte) ((i >> 8) & 255), (byte) (i & 255)};
    }

    /* JADX INFO: renamed from: c */
    private static byte[] m17302c(int i) {
        return new byte[]{(byte) ((i & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8), (byte) (i & 255)};
    }
}
