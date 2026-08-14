package com.autonavi.aps.amapapi.restruct;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.telephony.CellIdentityCdma;
import android.telephony.CellIdentityGsm;
import android.telephony.CellIdentityLte;
import android.telephony.CellIdentityNr;
import android.telephony.CellIdentityWcdma;
import android.telephony.CellInfo;
import android.telephony.CellInfoCdma;
import android.telephony.CellInfoGsm;
import android.telephony.CellInfoLte;
import android.telephony.CellInfoNr;
import android.telephony.CellInfoWcdma;
import android.telephony.CellLocation;
import android.telephony.PhoneStateListener;
import android.telephony.ServiceState;
import android.telephony.SignalStrength;
import android.telephony.TelephonyManager;
import android.telephony.TelephonyManager$CellInfoCallback;
import android.telephony.cdma.CdmaCellLocation;
import android.telephony.gsm.GsmCellLocation;
import android.text.TextUtils;
import com.amap.api.col.p0933l.AbstractC4082ki;
import com.amap.api.col.p0933l.C4047ja;
import com.amap.api.col.p0933l.C4083kj;
import com.amap.api.col.p0933l.C4084kk;
import com.amap.api.col.p0933l.C4085kl;
import com.amap.api.col.p0933l.C4086km;
import com.autonavi.aps.amapapi.C5603c;
import com.autonavi.aps.amapapi.utils.C5628b;
import com.autonavi.aps.amapapi.utils.C5631e;
import com.autonavi.aps.amapapi.utils.C5635i;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.kuaishou.weapon.p887p0.C12995g;
import com.p1574uc.webview.base.cyclone.BSError;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.autonavi.aps.amapapi.restruct.e */
/* JADX INFO: compiled from: CgiManager.java */
/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"NewApi"})
public final class C5612e {

    /* JADX INFO: renamed from: b */
    TelephonyManager f20639b;

    /* JADX INFO: renamed from: d */
    SignalStrength f20641d;

    /* JADX INFO: renamed from: h */
    private Context f20645h;

    /* JADX INFO: renamed from: m */
    private C5610c f20650m;

    /* JADX INFO: renamed from: q */
    @SuppressLint({"NewApi"})
    private TelephonyManager$CellInfoCallback f20654q;

    /* JADX INFO: renamed from: u */
    private C5603c f20658u;

    /* JADX INFO: renamed from: i */
    private boolean f20646i = false;

    /* JADX INFO: renamed from: j */
    private boolean f20647j = false;

    /* JADX INFO: renamed from: a */
    ArrayList<C5611d> f20638a = new ArrayList<>();

    /* JADX INFO: renamed from: k */
    private String f20648k = null;

    /* JADX INFO: renamed from: l */
    private ArrayList<C5611d> f20649l = new ArrayList<>();

    /* JADX INFO: renamed from: n */
    private long f20651n = 0;

    /* JADX INFO: renamed from: c */
    PhoneStateListener f20640c = null;

    /* JADX INFO: renamed from: o */
    private boolean f20652o = false;

    /* JADX INFO: renamed from: p */
    private Object f20653p = new Object();

    /* JADX INFO: renamed from: r */
    private boolean f20655r = false;

    /* JADX INFO: renamed from: e */
    boolean f20642e = false;

    /* JADX INFO: renamed from: f */
    StringBuilder f20643f = null;

    /* JADX INFO: renamed from: s */
    private String f20656s = null;

    /* JADX INFO: renamed from: t */
    private String f20657t = null;

    /* JADX INFO: renamed from: g */
    String f20644g = null;

    /* JADX INFO: renamed from: a */
    public static boolean m17406a(int i) {
        return i > 0 && i <= 15;
    }

    /* JADX INFO: renamed from: b */
    private static int m17407b(int i) {
        return (i * 2) + BSError.BSDIFF_OLD_FILE_SIZE_MISMATCA;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ boolean m17409b(C5612e c5612e) {
        c5612e.f20655r = true;
        return true;
    }

    /* JADX INFO: renamed from: a */
    public final List<AbstractC4082ki> m17420a() {
        ArrayList arrayList = new ArrayList();
        List<CellInfo> allCellInfo = this.f20639b.getAllCellInfo();
        if (allCellInfo != null) {
            for (CellInfo cellInfo : allCellInfo) {
                if (cellInfo instanceof CellInfoCdma) {
                    CellInfoCdma cellInfoCdma = (CellInfoCdma) cellInfo;
                    CellIdentityCdma cellIdentity = cellInfoCdma.getCellIdentity();
                    C4083kj c4083kj = new C4083kj(cellInfo.isRegistered(), true);
                    c4083kj.f7598m = cellIdentity.getLatitude();
                    c4083kj.f7599n = cellIdentity.getLongitude();
                    c4083kj.f7595j = cellIdentity.getSystemId();
                    c4083kj.f7596k = cellIdentity.getNetworkId();
                    c4083kj.f7597l = cellIdentity.getBasestationId();
                    c4083kj.f7589d = cellInfoCdma.getCellSignalStrength().getAsuLevel();
                    c4083kj.f7588c = cellInfoCdma.getCellSignalStrength().getCdmaDbm();
                    arrayList.add(c4083kj);
                } else if (cellInfo instanceof CellInfoGsm) {
                    CellInfoGsm cellInfoGsm = (CellInfoGsm) cellInfo;
                    CellIdentityGsm cellIdentity2 = cellInfoGsm.getCellIdentity();
                    C4084kk c4084kk = new C4084kk(cellInfo.isRegistered(), true);
                    c4084kk.f7586a = String.valueOf(cellIdentity2.getMcc());
                    c4084kk.f7587b = String.valueOf(cellIdentity2.getMnc());
                    c4084kk.f7600j = cellIdentity2.getLac();
                    c4084kk.f7601k = cellIdentity2.getCid();
                    c4084kk.f7588c = cellInfoGsm.getCellSignalStrength().getDbm();
                    c4084kk.f7589d = cellInfoGsm.getCellSignalStrength().getAsuLevel();
                    c4084kk.f7603m = cellIdentity2.getArfcn();
                    c4084kk.f7604n = cellIdentity2.getBsic();
                    arrayList.add(c4084kk);
                } else if (cellInfo instanceof CellInfoLte) {
                    CellInfoLte cellInfoLte = (CellInfoLte) cellInfo;
                    CellIdentityLte cellIdentity3 = cellInfoLte.getCellIdentity();
                    C4085kl c4085kl = new C4085kl(cellInfo.isRegistered());
                    c4085kl.f7586a = String.valueOf(cellIdentity3.getMcc());
                    c4085kl.f7587b = String.valueOf(cellIdentity3.getMnc());
                    c4085kl.f7608l = cellIdentity3.getPci();
                    c4085kl.f7589d = cellInfoLte.getCellSignalStrength().getAsuLevel();
                    c4085kl.f7607k = cellIdentity3.getCi();
                    c4085kl.f7606j = cellIdentity3.getTac();
                    c4085kl.f7610n = cellInfoLte.getCellSignalStrength().getTimingAdvance();
                    c4085kl.f7588c = cellInfoLte.getCellSignalStrength().getDbm();
                    c4085kl.f7609m = cellIdentity3.getEarfcn();
                    arrayList.add(c4085kl);
                } else if (cellInfo instanceof CellInfoWcdma) {
                    CellInfoWcdma cellInfoWcdma = (CellInfoWcdma) cellInfo;
                    CellIdentityWcdma cellIdentity4 = cellInfoWcdma.getCellIdentity();
                    C4086km c4086km = new C4086km(cellInfo.isRegistered(), true);
                    c4086km.f7586a = String.valueOf(cellIdentity4.getMcc());
                    c4086km.f7587b = String.valueOf(cellIdentity4.getMnc());
                    c4086km.f7611j = cellIdentity4.getLac();
                    c4086km.f7612k = cellIdentity4.getCid();
                    c4086km.f7613l = cellIdentity4.getPsc();
                    c4086km.f7589d = cellInfoWcdma.getCellSignalStrength().getAsuLevel();
                    c4086km.f7588c = cellInfoWcdma.getCellSignalStrength().getDbm();
                    c4086km.f7614m = cellIdentity4.getUarfcn();
                    arrayList.add(c4086km);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public final void m17424a(boolean z, boolean z2) {
        try {
            this.f20642e = C5635i.m17748a(this.f20645h);
            if (m17417s()) {
                m17408b(z, z2);
                m17404a(m17418t());
                m17422a(m17419u());
            }
            if (this.f20642e) {
                m17433j();
            }
        } catch (SecurityException e) {
            this.f20644g = e.getMessage();
        } catch (Throwable th) {
            C5628b.m17647a(th, "CgiManager", "refresh");
        }
    }

    /* JADX INFO: renamed from: o */
    private void m17413o() {
        if (this.f20639b == null) {
            return;
        }
        m17414p();
    }

    /* JADX INFO: renamed from: b */
    public final void m17425b() {
        String str;
        String str2;
        try {
            if (Build.VERSION.SDK_INT >= 31) {
                if (this.f20645h.checkSelfPermission(C12995g.f54646g) == 0) {
                    str = "hasFineLocPerm";
                } else {
                    str = "hasNoFineLocPerm";
                }
                if (this.f20645h.checkSelfPermission("android.permission.READ_PHONE_STATE") == 0) {
                    str2 = "hasReadPhoneStatePerm";
                } else {
                    str2 = "hasNoReadPhoneStatePerm";
                }
                boolean z = (TextUtils.isEmpty(this.f20657t) || this.f20657t.equals(str)) ? false : true;
                if ((TextUtils.isEmpty(this.f20656s) || this.f20656s.equals(str2)) && !z) {
                    return;
                }
                m17414p();
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: p */
    private void m17414p() {
        try {
            if (this.f20640c == null) {
                this.f20640c = new b();
            }
            int i = Build.VERSION.SDK_INT;
            int i2 = MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEO_DEVICE_WAIT_START_TIME;
            if (i >= 31) {
                if (this.f20645h.checkSelfPermission(C12995g.f54646g) == 0) {
                    this.f20657t = "hasFineLocPerm";
                } else {
                    this.f20657t = "hasNoFineLocPerm";
                    i2 = 320;
                }
            }
            if (i >= 31) {
                boolean z = this.f20645h.checkSelfPermission("android.permission.READ_PHONE_STATE") == 0;
                boolean z2 = this.f20645h.checkSelfPermission(C12995g.f54646g) == 0;
                if (z && z2) {
                    i2 |= 1024;
                }
                this.f20656s = z ? "hasReadPhoneStatePerm" : "hasNoReadPhoneStatePerm";
                this.f20657t = z2 ? "hasFineLocPerm" : "hasNoFineLocPerm";
            } else {
                i2 |= 1024;
            }
            PhoneStateListener phoneStateListener = this.f20640c;
            if (phoneStateListener != null) {
                this.f20639b.listen(phoneStateListener, i2);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public C5612e(Context context, Handler handler) {
        this.f20639b = null;
        this.f20650m = null;
        this.f20645h = context;
        this.f20639b = (TelephonyManager) C5635i.m17742a(context, "phone");
        m17413o();
        C5610c c5610c = new C5610c(context, "cellAge", handler);
        this.f20650m = c5610c;
        c5610c.m17368a();
    }

    /* JADX INFO: renamed from: c */
    public final synchronized ArrayList<C5611d> m17426c() {
        ArrayList<C5611d> arrayList;
        arrayList = new ArrayList<>();
        ArrayList<C5611d> arrayList2 = this.f20638a;
        if (arrayList2 != null) {
            Iterator<C5611d> it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().clone());
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: d */
    public final synchronized ArrayList<C5611d> m17427d() {
        ArrayList<C5611d> arrayList;
        arrayList = new ArrayList<>();
        ArrayList<C5611d> arrayList2 = this.f20649l;
        if (arrayList2 != null) {
            Iterator<C5611d> it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().clone());
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    public final synchronized C5611d m17428e() {
        if (this.f20642e) {
            return null;
        }
        ArrayList<C5611d> arrayList = this.f20638a;
        if (arrayList.size() <= 0) {
            return null;
        }
        return arrayList.get(0).clone();
    }

    /* JADX INFO: renamed from: f */
    public final synchronized C5611d m17429f() {
        if (this.f20642e) {
            return null;
        }
        ArrayList<C5611d> arrayList = this.f20649l;
        if (arrayList.size() <= 0) {
            return null;
        }
        for (C5611d c5611d : arrayList) {
            if (c5611d.f20631n) {
                return c5611d.clone();
            }
        }
        return arrayList.get(0).clone();
    }

    /* JADX INFO: renamed from: g */
    public final int m17430g() {
        return m17415q() | (this.f20646i ? 4 : 0) | (this.f20647j ? 8 : 0);
    }

    /* JADX INFO: renamed from: q */
    private int m17415q() {
        C5611d c5611dM17428e = m17428e();
        if (c5611dM17428e != null) {
            return c5611dM17428e.f20629l;
        }
        return 0;
    }

    /* JADX INFO: renamed from: h */
    public final int m17431h() {
        return m17415q() & 3;
    }

    /* JADX INFO: renamed from: r */
    private CellLocation m17416r() {
        TelephonyManager telephonyManager = this.f20639b;
        if (telephonyManager != null) {
            try {
                CellLocation cellLocation = telephonyManager.getCellLocation();
                this.f20644g = null;
                return cellLocation;
            } catch (SecurityException e) {
                this.f20644g = e.getMessage();
            } catch (Throwable th) {
                this.f20644g = null;
                C5628b.m17647a(th, "CgiManager", "getCellLocation");
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public final TelephonyManager m17432i() {
        return this.f20639b;
    }

    /* JADX INFO: renamed from: s */
    private boolean m17417s() {
        return !this.f20642e && C5635i.m17762b() - this.f20651n >= 45000;
    }

    /* JADX INFO: renamed from: a */
    public final void m17423a(boolean z) {
        PhoneStateListener phoneStateListener;
        this.f20650m.m17372a(z);
        this.f20651n = 0L;
        synchronized (this.f20653p) {
            this.f20652o = true;
        }
        TelephonyManager telephonyManager = this.f20639b;
        if (telephonyManager != null && (phoneStateListener = this.f20640c) != null) {
            try {
                telephonyManager.listen(phoneStateListener, 0);
            } catch (Throwable th) {
                C5628b.m17647a(th, "CgiManager", "destroy");
            }
        }
        this.f20640c = null;
        this.f20641d = null;
        this.f20639b = null;
    }

    /* JADX INFO: renamed from: com.autonavi.aps.amapapi.restruct.e$a */
    /* JADX INFO: compiled from: CgiManager.java */
    @SuppressLint({"NewApi"})
    public class a extends TelephonyManager$CellInfoCallback {
        public a() {
        }

        public final void onCellInfo(List<CellInfo> list) {
            try {
                if (C5635i.m17762b() - C5612e.this.f20651n < 500) {
                    return;
                }
                C5612e.m17409b(C5612e.this);
                C5612e.this.m17404a(C5612e.this.m17418t());
                C5612e.this.m17422a(list);
                C5612e.this.f20651n = C5635i.m17762b();
            } catch (SecurityException e) {
                C5612e.this.f20644g = e.getMessage();
            } catch (Throwable th) {
                C5628b.m17647a(th, "Cgi", "cellInfo");
            }
        }
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: b */
    private void m17408b(boolean z, boolean z2) {
        if (!this.f20642e && this.f20639b != null && Build.VERSION.SDK_INT >= 29 && this.f20645h.getApplicationInfo().targetSdkVersion >= 29) {
            if (this.f20654q == null) {
                this.f20654q = new a();
            }
            this.f20639b.requestCellInfoUpdate(C4047ja.m5149a().m5160d(), this.f20654q);
            if (z2 || z) {
                for (int i = 0; !this.f20655r && i < 20; i++) {
                    try {
                        Thread.sleep(5L);
                    } catch (Throwable unused) {
                    }
                }
            }
        }
        this.f20647j = false;
        TelephonyManager telephonyManager = this.f20639b;
        if (telephonyManager != null) {
            String networkOperator = telephonyManager.getNetworkOperator();
            this.f20648k = networkOperator;
            if (!TextUtils.isEmpty(networkOperator)) {
                this.f20647j = true;
            }
        }
        this.f20651n = C5635i.m17762b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public CellLocation m17418t() {
        if (this.f20639b == null) {
            return null;
        }
        return m17416r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public synchronized void m17404a(CellLocation cellLocation) {
        try {
            String[] strArrM17759a = C5635i.m17759a(this.f20639b);
            this.f20638a.clear();
            if (cellLocation instanceof GsmCellLocation) {
                GsmCellLocation gsmCellLocation = (GsmCellLocation) cellLocation;
                C5611d c5611d = new C5611d(1, true);
                c5611d.f20618a = C5635i.m17779e(strArrM17759a[0]);
                c5611d.f20619b = C5635i.m17779e(strArrM17759a[1]);
                c5611d.f20620c = gsmCellLocation.getLac();
                c5611d.f20621d = gsmCellLocation.getCid();
                SignalStrength signalStrength = this.f20641d;
                if (signalStrength != null) {
                    int gsmSignalStrength = signalStrength.getGsmSignalStrength();
                    c5611d.f20636s = gsmSignalStrength == 99 ? Integer.MAX_VALUE : m17407b(gsmSignalStrength);
                }
                c5611d.f20635r = false;
                this.f20650m.m17369a(c5611d);
                this.f20638a.add(c5611d);
                return;
            }
            if (cellLocation instanceof CdmaCellLocation) {
                CdmaCellLocation cdmaCellLocation = (CdmaCellLocation) cellLocation;
                C5611d c5611d2 = new C5611d(2, true);
                c5611d2.f20618a = Integer.parseInt(strArrM17759a[0]);
                c5611d2.f20619b = Integer.parseInt(strArrM17759a[1]);
                c5611d2.f20623f = cdmaCellLocation.getBaseStationLatitude();
                c5611d2.f20624g = cdmaCellLocation.getBaseStationLongitude();
                c5611d2.f20625h = cdmaCellLocation.getSystemId();
                c5611d2.f20626i = cdmaCellLocation.getNetworkId();
                c5611d2.f20627j = cdmaCellLocation.getBaseStationId();
                SignalStrength signalStrength2 = this.f20641d;
                if (signalStrength2 != null) {
                    c5611d2.f20636s = signalStrength2.getCdmaDbm();
                }
                c5611d2.f20635r = false;
                this.f20650m.m17369a(c5611d2);
                this.f20638a.add(c5611d2);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: u */
    public List<CellInfo> m17419u() {
        TelephonyManager telephonyManager;
        List<CellInfo> allCellInfo;
        try {
            if (C5635i.m17771c() < 18 || (telephonyManager = this.f20639b) == null) {
                return null;
            }
            try {
                allCellInfo = telephonyManager.getAllCellInfo();
                try {
                    this.f20644g = null;
                } catch (SecurityException e) {
                    e = e;
                    this.f20644g = e.getMessage();
                }
            } catch (SecurityException e2) {
                e = e2;
                allCellInfo = null;
            }
            return allCellInfo;
        } catch (Throwable th) {
            C5628b.m17647a(th, "Cgi", "getNewCells");
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m17422a(List<CellInfo> list) {
        C5611d c5611dM17402a;
        try {
            ArrayList<C5611d> arrayList = this.f20649l;
            if (arrayList != null) {
                arrayList.clear();
            }
            if (list != null && list.size() > 0) {
                for (int i = 0; i < list.size(); i++) {
                    CellInfo cellInfo = list.get(i);
                    if (cellInfo != null) {
                        boolean zIsRegistered = cellInfo.isRegistered();
                        if (cellInfo instanceof CellInfoCdma) {
                            c5611dM17402a = m17399a((CellInfoCdma) cellInfo, zIsRegistered);
                        } else if (cellInfo instanceof CellInfoGsm) {
                            c5611dM17402a = m17400a((CellInfoGsm) cellInfo, zIsRegistered);
                        } else if (cellInfo instanceof CellInfoWcdma) {
                            c5611dM17402a = m17403a((CellInfoWcdma) cellInfo, zIsRegistered);
                        } else if (cellInfo instanceof CellInfoLte) {
                            c5611dM17402a = m17401a((CellInfoLte) cellInfo, zIsRegistered);
                        } else {
                            c5611dM17402a = (Build.VERSION.SDK_INT < 29 || !e$$ExternalSyntheticApiModelOutline0.m17438m(cellInfo)) ? null : m17402a(e$$ExternalSyntheticApiModelOutline1.m17439m(cellInfo), zIsRegistered);
                        }
                        if (c5611dM17402a != null) {
                            this.f20650m.m17369a(c5611dM17402a);
                            c5611dM17402a.f20630m = (short) Math.min(65535L, this.f20650m.m17378e(c5611dM17402a));
                            c5611dM17402a.f20635r = true;
                            this.f20649l.add(c5611dM17402a);
                        }
                    }
                }
                this.f20646i = false;
                ArrayList<C5611d> arrayList2 = this.f20649l;
                if (arrayList2 != null && arrayList2.size() > 0) {
                    this.f20646i = true;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: j */
    public final synchronized void m17433j() {
        this.f20644g = null;
        this.f20638a.clear();
        this.f20649l.clear();
        this.f20646i = false;
        this.f20647j = false;
    }

    /* JADX INFO: renamed from: k */
    public final String m17434k() {
        return this.f20644g;
    }

    /* JADX INFO: renamed from: l */
    public final String m17435l() {
        return this.f20648k;
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: a */
    private static C5611d m17400a(CellInfoGsm cellInfoGsm, boolean z) {
        if (cellInfoGsm == null || cellInfoGsm.getCellIdentity() == null) {
            return null;
        }
        CellIdentityGsm cellIdentity = cellInfoGsm.getCellIdentity();
        C5611d c5611dM17398a = m17398a(1, z, cellIdentity.getMcc(), cellIdentity.getMnc(), cellIdentity.getLac(), cellIdentity.getCid(), cellInfoGsm.getCellSignalStrength().getDbm());
        c5611dM17398a.f20632o = cellInfoGsm.getCellIdentity().getBsic();
        c5611dM17398a.f20633p = cellInfoGsm.getCellIdentity().getArfcn();
        c5611dM17398a.f20634q = cellInfoGsm.getCellSignalStrength().getTimingAdvance();
        c5611dM17398a.f20636s = cellInfoGsm.getCellSignalStrength().getDbm();
        return c5611dM17398a;
    }

    /* JADX INFO: renamed from: a */
    private static C5611d m17403a(CellInfoWcdma cellInfoWcdma, boolean z) {
        if (cellInfoWcdma == null || cellInfoWcdma.getCellIdentity() == null) {
            return null;
        }
        CellIdentityWcdma cellIdentity = cellInfoWcdma.getCellIdentity();
        C5611d c5611dM17398a = m17398a(4, z, cellIdentity.getMcc(), cellIdentity.getMnc(), cellIdentity.getLac(), cellIdentity.getCid(), cellInfoWcdma.getCellSignalStrength().getDbm());
        c5611dM17398a.f20632o = cellIdentity.getPsc();
        c5611dM17398a.f20633p = cellInfoWcdma.getCellIdentity().getUarfcn();
        c5611dM17398a.f20636s = cellInfoWcdma.getCellSignalStrength().getDbm();
        return c5611dM17398a;
    }

    /* JADX INFO: renamed from: a */
    private static C5611d m17401a(CellInfoLte cellInfoLte, boolean z) {
        if (cellInfoLte == null || cellInfoLte.getCellIdentity() == null) {
            return null;
        }
        CellIdentityLte cellIdentity = cellInfoLte.getCellIdentity();
        C5611d c5611dM17398a = m17398a(3, z, cellIdentity.getMcc(), cellIdentity.getMnc(), cellIdentity.getTac(), cellIdentity.getCi(), cellInfoLte.getCellSignalStrength().getDbm());
        c5611dM17398a.f20632o = cellIdentity.getPci();
        c5611dM17398a.f20633p = cellIdentity.getEarfcn();
        c5611dM17398a.f20634q = cellInfoLte.getCellSignalStrength().getTimingAdvance();
        c5611dM17398a.f20636s = cellInfoLte.getCellSignalStrength().getDbm();
        return c5611dM17398a;
    }

    /* JADX INFO: renamed from: a */
    private static C5611d m17402a(CellInfoNr cellInfoNr, boolean z) {
        int i;
        if (cellInfoNr == null || cellInfoNr.getCellIdentity() == null) {
            return null;
        }
        CellIdentityNr cellIdentityNrM17450m = e$$ExternalSyntheticApiModelOutline8.m17450m(cellInfoNr.getCellIdentity());
        int tac = cellIdentityNrM17450m.getTac();
        int i2 = 0;
        if (tac == Integer.MAX_VALUE && "HUAWEI".equals(Build.MANUFACTURER)) {
            try {
                tac = C5631e.m17688b(cellIdentityNrM17450m, "getHwTac", new Object[0]);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        long nci = cellIdentityNrM17450m.getNci();
        try {
            i = Integer.parseInt(cellIdentityNrM17450m.getMccString());
            try {
                i2 = Integer.parseInt(cellIdentityNrM17450m.getMncString());
            } catch (Throwable th2) {
                th = th2;
                th.printStackTrace();
            }
        } catch (Throwable th3) {
            th = th3;
            i = 0;
        }
        C5611d c5611dM17398a = m17398a(5, z, i, i2, cellIdentityNrM17450m.getTac(), 0, e$$ExternalSyntheticApiModelOutline12.m17442m(cellInfoNr.getCellSignalStrength()).getSsRsrp());
        c5611dM17398a.f20622e = nci;
        if (tac > 16777215) {
            c5611dM17398a.f20620c = 65535;
        } else if (tac > 65535) {
            c5611dM17398a.f20620c = 65535;
            c5611dM17398a.f20634q = tac;
        } else {
            c5611dM17398a.f20620c = tac;
        }
        c5611dM17398a.f20632o = cellIdentityNrM17450m.getPci();
        c5611dM17398a.f20633p = cellIdentityNrM17450m.getNrarfcn();
        c5611dM17398a.f20636s = cellInfoNr.getCellSignalStrength().getDbm();
        return c5611dM17398a;
    }

    /* JADX INFO: renamed from: a */
    private C5611d m17399a(CellInfoCdma cellInfoCdma, boolean z) {
        int i;
        if (cellInfoCdma != null && cellInfoCdma.getCellIdentity() != null) {
            CellIdentityCdma cellIdentity = cellInfoCdma.getCellIdentity();
            if (cellIdentity.getSystemId() > 0 && cellIdentity.getNetworkId() >= 0 && cellIdentity.getBasestationId() >= 0) {
                CellIdentityCdma cellIdentity2 = cellInfoCdma.getCellIdentity();
                String[] strArrM17759a = C5635i.m17759a(this.f20639b);
                int i2 = 0;
                try {
                    i = Integer.parseInt(strArrM17759a[0]);
                    try {
                        i2 = Integer.parseInt(strArrM17759a[1]);
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    i = 0;
                }
                C5611d c5611dM17398a = m17398a(2, z, i, i2, 0, 0, cellInfoCdma.getCellSignalStrength().getCdmaDbm());
                c5611dM17398a.f20625h = cellIdentity2.getSystemId();
                c5611dM17398a.f20626i = cellIdentity2.getNetworkId();
                c5611dM17398a.f20627j = cellIdentity2.getBasestationId();
                c5611dM17398a.f20623f = cellIdentity2.getLatitude();
                c5611dM17398a.f20624g = cellIdentity2.getLongitude();
                c5611dM17398a.f20636s = cellInfoCdma.getCellSignalStrength().getCdmaDbm();
                return c5611dM17398a;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private static C5611d m17398a(int i, boolean z, int i2, int i3, int i4, int i5, int i6) {
        C5611d c5611d = new C5611d(i, z);
        c5611d.f20618a = i2;
        c5611d.f20619b = i3;
        c5611d.f20620c = i4;
        c5611d.f20621d = i5;
        c5611d.f20628k = i6;
        return c5611d;
    }

    /* JADX INFO: renamed from: m */
    public final synchronized String m17436m() {
        try {
            if (this.f20642e) {
                m17433j();
            }
            StringBuilder sb = this.f20643f;
            if (sb == null) {
                this.f20643f = new StringBuilder();
            } else {
                sb.delete(0, sb.length());
            }
            if (m17431h() == 1) {
                for (int i = 1; i < this.f20638a.size(); i++) {
                    StringBuilder sb2 = this.f20643f;
                    sb2.append("#");
                    sb2.append(this.f20638a.get(i).f20619b);
                    StringBuilder sb3 = this.f20643f;
                    sb3.append("|");
                    sb3.append(this.f20638a.get(i).f20620c);
                    StringBuilder sb4 = this.f20643f;
                    sb4.append("|");
                    sb4.append(this.f20638a.get(i).f20621d);
                }
            }
            for (int i2 = 1; i2 < this.f20649l.size(); i2++) {
                C5611d c5611d = this.f20649l.get(i2);
                int i3 = c5611d.f20629l;
                if (i3 == 1 || i3 == 3 || i3 == 4 || i3 == 5) {
                    StringBuilder sb5 = this.f20643f;
                    sb5.append("#");
                    sb5.append(c5611d.f20629l);
                    StringBuilder sb6 = this.f20643f;
                    sb6.append("|");
                    sb6.append(c5611d.f20618a);
                    StringBuilder sb7 = this.f20643f;
                    sb7.append("|");
                    sb7.append(c5611d.f20619b);
                    StringBuilder sb8 = this.f20643f;
                    sb8.append("|");
                    sb8.append(c5611d.f20620c);
                    StringBuilder sb9 = this.f20643f;
                    sb9.append("|");
                    sb9.append(c5611d.m17392a());
                } else if (i3 == 2) {
                    StringBuilder sb10 = this.f20643f;
                    sb10.append("#");
                    sb10.append(c5611d.f20629l);
                    StringBuilder sb11 = this.f20643f;
                    sb11.append("|");
                    sb11.append(c5611d.f20618a);
                    StringBuilder sb12 = this.f20643f;
                    sb12.append("|");
                    sb12.append(c5611d.f20625h);
                    StringBuilder sb13 = this.f20643f;
                    sb13.append("|");
                    sb13.append(c5611d.f20626i);
                    StringBuilder sb14 = this.f20643f;
                    sb14.append("|");
                    sb14.append(c5611d.f20627j);
                }
            }
            if (this.f20643f.length() > 0) {
                this.f20643f.deleteCharAt(0);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f20643f.toString();
    }

    /* JADX INFO: renamed from: n */
    public final boolean m17437n() {
        try {
            TelephonyManager telephonyManager = this.f20639b;
            if (telephonyManager != null) {
                if (!TextUtils.isEmpty(telephonyManager.getSimOperator())) {
                    return true;
                }
                if (!TextUtils.isEmpty(this.f20639b.getSimCountryIso())) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        try {
            int iM17740a = C5635i.m17740a(C5635i.m17772c(this.f20645h));
            return iM17740a == 0 || iM17740a == 4 || iM17740a == 2 || iM17740a == 5 || iM17740a == 3;
        } catch (Throwable unused2) {
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m17421a(C5603c c5603c) {
        this.f20658u = c5603c;
    }

    /* JADX INFO: renamed from: com.autonavi.aps.amapapi.restruct.e$b */
    /* JADX INFO: compiled from: CgiManager.java */
    public class b extends PhoneStateListener {
        public b() {
        }

        @Override // android.telephony.PhoneStateListener
        public final void onCellLocationChanged(CellLocation cellLocation) {
            if (C5635i.m17762b() - C5612e.this.f20651n < 500) {
                return;
            }
            try {
                C5612e.this.m17404a(cellLocation);
                C5612e.this.m17422a(C5612e.this.m17419u());
                C5612e.this.f20651n = C5635i.m17762b();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }

        @Override // android.telephony.PhoneStateListener
        public final void onDataConnectionStateChanged(int i) {
            super.onDataConnectionStateChanged(i);
        }

        @Override // android.telephony.PhoneStateListener
        public final void onSignalStrengthChanged(int i) {
            super.onSignalStrengthChanged(i);
        }

        @Override // android.telephony.PhoneStateListener
        public final void onSignalStrengthsChanged(SignalStrength signalStrength) {
            if (signalStrength == null) {
                return;
            }
            C5612e c5612e = C5612e.this;
            c5612e.f20641d = signalStrength;
            try {
                if (c5612e.f20658u != null) {
                    C5612e.this.f20658u.m17309c();
                }
            } catch (Throwable unused) {
            }
        }

        @Override // android.telephony.PhoneStateListener
        public final void onCellInfoChanged(List<CellInfo> list) {
            try {
                if (C5612e.this.f20658u != null) {
                    C5612e.this.f20658u.m17309c();
                }
                if (C5635i.m17762b() - C5612e.this.f20651n < 500) {
                    return;
                }
                C5612e.this.m17404a(C5612e.this.m17418t());
                C5612e.this.m17422a(list);
                C5612e.this.f20651n = C5635i.m17762b();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }

        @Override // android.telephony.PhoneStateListener
        public final void onServiceStateChanged(ServiceState serviceState) {
            try {
                int state = serviceState.getState();
                if (state == 0) {
                    C5612e.this.m17424a(false, false);
                } else {
                    if (state != 1) {
                        return;
                    }
                    C5612e.this.m17433j();
                }
            } catch (Throwable unused) {
            }
        }
    }
}
