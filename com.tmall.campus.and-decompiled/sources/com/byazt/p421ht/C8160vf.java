package com.byazt.p421ht;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.SparseArray;
import com.anythink.core.common.p120g.C4598c;
import com.byazt.p350em.C7649a;
import com.byazt.p350em.C7650dt;
import com.byazt.p350em.InterfaceC7652t;
import com.byazt.p350em.InterfaceC7653vf;
import com.byazt.p505ln.C8807cp;
import com.byazt.p505ln.C8826qa;
import com.byazt.p610qo.ATSKeep;
import com.byazt.p610qo.C9619dt;
import com.byazt.p634rp.InterfaceC9811ju;
import com.byazt.p634rp.InterfaceC9825td;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p765xf.InterfaceC10701t;
import com.byazt.p765xf.InterfaceC10702vf;
import com.byazt.p766xg.C10714a;
import com.byazt.p766xg.C10716fo;
import com.byazt.p766xg.C10717g;
import com.byazt.p766xg.C10719mj;
import com.byazt.p766xg.C10720t;
import com.byazt.p766xg.C10721vf;
import com.byazt.p766xg.C10722w;
import com.byazt.p766xg.C10724z;
import com.byazt.p766xg.DeviceInfoUtils;
import java.text.DecimalFormat;
import java.util.Formatter;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.ht.vf */
/* JADX INFO: loaded from: classes3.dex */
@ATSKeep
@InterfaceC10114vf(m49241vf = {0, 1, 483, 16})
public class C8160vf implements InterfaceC9811ju, Function {
    public static final int DEVICE_OS_ANDROID_TYPE = 1;
    public static final int MAIN_VERSION = 7600;
    public static AtomicBoolean mIsNeedUpdateIp = new AtomicBoolean(false);

    /* JADX INFO: renamed from: vf */
    public static volatile boolean f35552vf;

    /* JADX INFO: renamed from: a */
    public volatile String f35553a;

    /* JADX INFO: renamed from: c */
    public volatile String f35554c;

    /* JADX INFO: renamed from: cp */
    public String f35555cp;

    /* JADX INFO: renamed from: cz */
    public volatile String f35556cz;

    /* JADX INFO: renamed from: dt */
    public volatile String f35557dt = "";

    /* JADX INFO: renamed from: e */
    public volatile String f35558e;

    /* JADX INFO: renamed from: fo */
    public volatile String f35559fo;

    /* JADX INFO: renamed from: g */
    public volatile String f35560g;

    /* JADX INFO: renamed from: h */
    public volatile String f35561h;

    /* JADX INFO: renamed from: i */
    public volatile String f35562i;

    /* JADX INFO: renamed from: jq */
    public volatile String f35563jq;

    /* JADX INFO: renamed from: ju */
    public volatile String f35564ju;

    /* JADX INFO: renamed from: l */
    public volatile String f35565l;

    /* JADX INFO: renamed from: lg */
    public volatile String f35566lg;

    /* JADX INFO: renamed from: mj */
    public volatile String f35567mj;

    /* JADX INFO: renamed from: ot */
    public volatile String f35568ot;

    /* JADX INFO: renamed from: p */
    public volatile String f35569p;

    /* JADX INFO: renamed from: pw */
    public volatile long f35570pw;

    /* JADX INFO: renamed from: qa */
    public volatile String f35571qa;

    /* JADX INFO: renamed from: t */
    public volatile String f35572t;

    /* JADX INFO: renamed from: td */
    public Context f35573td;

    /* JADX INFO: renamed from: tn */
    public volatile String f35574tn;

    /* JADX INFO: renamed from: w */
    public volatile String f35575w;

    /* JADX INFO: renamed from: ww */
    public InterfaceC7652t f35576ww;

    /* JADX INFO: renamed from: y */
    public volatile String f35577y;

    /* JADX INFO: renamed from: yz */
    public InterfaceC10701t f35578yz;

    /* JADX INFO: renamed from: z */
    public volatile String f35579z;

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        SparseArray sparseArray = (SparseArray) obj;
        switch (((Integer) sparseArray.get(0)).intValue()) {
            case -3:
                ats_setAtsField((SparseArray) sparseArray.get(1));
                return null;
            case -2:
                return ats_getAtsField();
            case -1:
                release();
                return null;
            case 0:
            default:
                return null;
            case 1:
                return getAndroidId();
            case 2:
                return getDeviceModel();
            case 3:
                return getDeviceName();
            case 4:
                return getLanguage();
            case 5:
                return getLocalLanguage();
            case 6:
                return getMcc();
            case 7:
                return getMnc();
            case 8:
                return Integer.valueOf(getOs());
            case 9:
                return getOsVersion();
            case 10:
                return getTimeZone();
            case 11:
                return getVendor();
            case 12:
                return getBoot();
            case 13:
                return getCarrierName();
            case 14:
                return getCompilingTime();
            case 15:
                return getBuildSerial();
            case 16:
                return getUserAgent();
            case 17:
                return getRom();
            case 18:
                return Integer.valueOf(getTimeZoneInt());
            case 19:
                return Integer.valueOf(getDeviceType(((Boolean) sparseArray.get(1)).booleanValue()));
            case 20:
                return getWebViewUA(((Boolean) sparseArray.get(1)).booleanValue());
            case 21:
                return getNewIpAddrs(((Boolean) sparseArray.get(1)).booleanValue());
            case 22:
                return getWifiMac((Boolean) sparseArray.get(1));
            case 23:
                InterfaceC7653vf location = getLocation(((Boolean) sparseArray.get(1)).booleanValue());
                return location != null ? new C7649a(location) : location;
            case 24:
                return getImei((Boolean) sparseArray.get(1));
            case 25:
                return getMacAddress((Boolean) sparseArray.get(1));
            case 26:
                return getSSID((Boolean) sparseArray.get(1));
            case 27:
                return getImsi((Boolean) sparseArray.get(1));
            case 28:
                return getRomInfo();
            case 29:
                return Integer.valueOf(getDisplayDpi());
            case 30:
                return Integer.valueOf(getScreenHeight());
            case 31:
                return Integer.valueOf(getScreenWidth());
            case 32:
                return getMcc2();
            case 33:
                return getMnc2();
            case 34:
                return getAsyncWifiMac();
            case 35:
                return getSimOperator();
            case 36:
                return Integer.valueOf(getRealNetworkType(((Long) sparseArray.get(1)).longValue()));
            case 37:
                Object c7650dt = sparseArray.get(1);
                if (c7650dt != null) {
                    c7650dt = new C7650dt((Function) c7650dt);
                }
                registerNetworkMonitor((InterfaceC7652t) c7650dt);
                return null;
            case 38:
                Object c7650dt2 = sparseArray.get(1);
                if (c7650dt2 != null) {
                    c7650dt2 = new C7650dt((Function) c7650dt2);
                }
                removeNetworkMonitor((InterfaceC7652t) c7650dt2);
                return null;
            case 39:
                return getEmuiInfo();
            case 40:
                return Boolean.valueOf(isScreenOn());
            case 41:
                return Float.valueOf(getScreenBright());
            case 42:
                return getIpInfoMap(((Boolean) sparseArray.get(1)).booleanValue());
            case 43:
                return getNetworkSignalType(((Integer) sparseArray.get(1)).intValue());
            case 44:
                return getActiveSimOperatorStr();
            case 45:
                return getSimOperatorCode();
            case 46:
                return Long.valueOf(getUnlockTime());
        }
    }

    public SparseArray ats_getAtsField() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(1, this.f35553a);
        sparseArray.put(2, this.f35572t);
        sparseArray.put(3, this.f35557dt);
        sparseArray.put(4, this.f35562i);
        sparseArray.put(5, this.f35575w);
        sparseArray.put(6, this.f35567mj);
        sparseArray.put(7, this.f35577y);
        sparseArray.put(8, this.f35560g);
        sparseArray.put(9, this.f35559fo);
        sparseArray.put(10, this.f35579z);
        sparseArray.put(11, this.f35565l);
        sparseArray.put(12, this.f35564ju);
        sparseArray.put(13, this.f35561h);
        sparseArray.put(14, this.f35566lg);
        sparseArray.put(15, this.f35571qa);
        sparseArray.put(16, this.f35556cz);
        sparseArray.put(18, this.f35563jq);
        sparseArray.put(19, this.f35574tn);
        sparseArray.put(20, this.f35554c);
        sparseArray.put(21, this.f35568ot);
        sparseArray.put(24, this.f35555cp);
        sparseArray.put(25, mIsNeedUpdateIp);
        sparseArray.put(26, this.f35569p);
        sparseArray.put(27, this.f35558e);
        sparseArray.put(28, Long.valueOf(this.f35570pw));
        return sparseArray;
    }

    public void ats_setAtsField(SparseArray sparseArray) {
        Object obj = sparseArray.get(1);
        if (obj != null) {
            this.f35553a = (String) obj;
        }
        Object obj2 = sparseArray.get(2);
        if (obj2 != null) {
            this.f35572t = (String) obj2;
        }
        Object obj3 = sparseArray.get(3);
        if (obj3 != null) {
            this.f35557dt = (String) obj3;
        }
        Object obj4 = sparseArray.get(4);
        if (obj4 != null) {
            this.f35562i = (String) obj4;
        }
        Object obj5 = sparseArray.get(5);
        if (obj5 != null) {
            this.f35575w = (String) obj5;
        }
        Object obj6 = sparseArray.get(6);
        if (obj6 != null) {
            this.f35567mj = (String) obj6;
        }
        Object obj7 = sparseArray.get(7);
        if (obj7 != null) {
            this.f35577y = (String) obj7;
        }
        Object obj8 = sparseArray.get(8);
        if (obj8 != null) {
            this.f35560g = (String) obj8;
        }
        Object obj9 = sparseArray.get(9);
        if (obj9 != null) {
            this.f35559fo = (String) obj9;
        }
        Object obj10 = sparseArray.get(10);
        if (obj10 != null) {
            this.f35579z = (String) obj10;
        }
        Object obj11 = sparseArray.get(11);
        if (obj11 != null) {
            this.f35565l = (String) obj11;
        }
        Object obj12 = sparseArray.get(12);
        if (obj12 != null) {
            this.f35564ju = (String) obj12;
        }
        Object obj13 = sparseArray.get(13);
        if (obj13 != null) {
            this.f35561h = (String) obj13;
        }
        Object obj14 = sparseArray.get(14);
        if (obj14 != null) {
            this.f35566lg = (String) obj14;
        }
        Object obj15 = sparseArray.get(15);
        if (obj15 != null) {
            this.f35571qa = (String) obj15;
        }
        Object obj16 = sparseArray.get(16);
        if (obj16 != null) {
            this.f35556cz = (String) obj16;
        }
        Object obj17 = sparseArray.get(18);
        if (obj17 != null) {
            this.f35563jq = (String) obj17;
        }
        Object obj18 = sparseArray.get(19);
        if (obj18 != null) {
            this.f35574tn = (String) obj18;
        }
        Object obj19 = sparseArray.get(20);
        if (obj19 != null) {
            this.f35554c = (String) obj19;
        }
        Object obj20 = sparseArray.get(21);
        if (obj20 != null) {
            this.f35568ot = (String) obj20;
        }
        Object obj21 = sparseArray.get(24);
        if (obj21 != null) {
            this.f35555cp = (String) obj21;
        }
        Object obj22 = sparseArray.get(25);
        if (obj22 != null) {
            mIsNeedUpdateIp = (AtomicBoolean) obj22;
        }
        Object obj23 = sparseArray.get(26);
        if (obj23 != null) {
            this.f35569p = (String) obj23;
        }
        Object obj24 = sparseArray.get(27);
        if (obj24 != null) {
            this.f35558e = (String) obj24;
        }
        Object obj25 = sparseArray.get(28);
        if (obj25 != null) {
            this.f35570pw = ((Long) obj25).longValue();
        }
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public int getOs() {
        return 1;
    }

    public C8160vf(Context context, InterfaceC10701t interfaceC10701t) {
        this.f35573td = context;
        this.f35578yz = interfaceC10701t;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.USER_PRESENT");
        DeviceInfoUtils.m52562vf(this.f35573td, new DeviceInfoUtils.ScreenStatusReceiver(this.f35578yz), intentFilter);
        DeviceInfoUtils.C10713vf c10713vf = new DeviceInfoUtils.C10713vf(this.f35578yz);
        this.f35576ww = c10713vf;
        C10717g.m52617vf(c10713vf, this.f35573td);
        if (Build.VERSION.SDK_INT >= 29) {
            try {
                C8807cp.m40981vf();
                C10717g.m52615vf(new C8159a());
            } catch (Exception unused) {
            }
        }
        C10714a.m52584vf(new C10714a.vf() { // from class: com.byazt.ht.vf.1
            @Override // com.byazt.p766xg.C10714a.vf
            /* JADX INFO: renamed from: vf */
            public void mo36951vf(String str) {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                C8160vf.this.f35569p = str;
            }

            @Override // com.byazt.p766xg.C10714a.vf
            /* JADX INFO: renamed from: a */
            public void mo36950a(String str) {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                C8160vf.this.f35558e = str;
            }
        });
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public String getAndroidId() {
        InterfaceC9825td interfaceC9825tdM36943a;
        if (m36947t() && (interfaceC9825tdM36943a = m36943a()) != null) {
            return interfaceC9825tdM36943a.getAndroidId();
        }
        if (!TextUtils.isEmpty(this.f35553a)) {
            return this.f35553a;
        }
        InterfaceC10702vf customController = this.f35578yz.mo40094vf().getCustomController();
        if (customController != null && !customController.isCanUseAndroidId()) {
            return customController.getAndroidId();
        }
        if (f35552vf) {
            return this.f35553a;
        }
        synchronized (this) {
            try {
                if (f35552vf) {
                    return this.f35553a;
                }
                this.f35553a = C10720t.m52638t(this.f35573td);
                f35552vf = true;
                return this.f35553a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public String getDeviceModel() {
        InterfaceC9825td interfaceC9825tdM36943a;
        if (m36947t() && (interfaceC9825tdM36943a = m36943a()) != null) {
            return interfaceC9825tdM36943a.getDeviceModel();
        }
        if (TextUtils.isEmpty(this.f35572t)) {
            this.f35572t = Build.MODEL;
        }
        return this.f35572t;
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public String getDeviceName() {
        InterfaceC9825td interfaceC9825tdM36943a;
        if (m36947t() && (interfaceC9825tdM36943a = m36943a()) != null) {
            return interfaceC9825tdM36943a.getDeviceName();
        }
        if (this.f35573td == null) {
            return "";
        }
        if (!TextUtils.isEmpty(this.f35557dt)) {
            return this.f35557dt;
        }
        this.f35557dt = Settings.Global.getString(this.f35573td.getContentResolver(), "device_name");
        return this.f35557dt;
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public String getLanguage() {
        return Locale.getDefault().getLanguage();
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public String getLocalLanguage() {
        String languageTag = Locale.getDefault().toLanguageTag();
        return !TextUtils.isEmpty(languageTag) ? languageTag : "";
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public String getMcc() {
        InterfaceC9825td interfaceC9825tdM36943a;
        if (m36947t() && (interfaceC9825tdM36943a = m36943a()) != null) {
            return interfaceC9825tdM36943a.getMcc();
        }
        if (TextUtils.isEmpty(this.f35562i)) {
            this.f35562i = C10720t.m52633i(this.f35578yz.mo40094vf(), this.f35573td);
        }
        return this.f35562i;
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public String getMnc() {
        InterfaceC9825td interfaceC9825tdM36943a;
        if (m36947t() && (interfaceC9825tdM36943a = m36943a()) != null) {
            return interfaceC9825tdM36943a.getMnc();
        }
        if (TextUtils.isEmpty(this.f35575w)) {
            this.f35575w = C10720t.m52636mj(this.f35578yz.mo40094vf(), this.f35573td);
        }
        return this.f35575w;
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public String getOsVersion() {
        InterfaceC9825td interfaceC9825tdM36943a;
        if (m36947t() && (interfaceC9825tdM36943a = m36943a()) != null) {
            return interfaceC9825tdM36943a.getOsVersion();
        }
        if (TextUtils.isEmpty(this.f35571qa)) {
            this.f35571qa = Build.VERSION.RELEASE;
        }
        return this.f35571qa;
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public String getTimeZone() {
        try {
            return TimeZone.getDefault().getDisplayName(false, 0);
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
            return "";
        }
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public String getVendor() {
        InterfaceC9825td interfaceC9825tdM36943a;
        if (m36947t() && (interfaceC9825tdM36943a = m36943a()) != null) {
            return interfaceC9825tdM36943a.getVendor();
        }
        if (TextUtils.isEmpty(this.f35556cz)) {
            this.f35556cz = Build.MANUFACTURER;
        }
        return this.f35556cz;
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public String getBoot() {
        String string;
        double dCurrentTimeMillis = (System.currentTimeMillis() - SystemClock.elapsedRealtime()) / 1000.0d;
        try {
            string = new Formatter().format("%.6f", Double.valueOf(dCurrentTimeMillis)).toString();
        } catch (Exception unused) {
            string = "";
        }
        if (!TextUtils.isEmpty(string)) {
            return string;
        }
        try {
            return new DecimalFormat("#0.000000").format(dCurrentTimeMillis);
        } catch (Exception unused2) {
            return string;
        }
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public String getCarrierName() {
        InterfaceC9825td interfaceC9825tdM36943a;
        if (m36947t() && (interfaceC9825tdM36943a = m36943a()) != null) {
            return interfaceC9825tdM36943a.getCarrierName();
        }
        if (TextUtils.isEmpty(this.f35561h)) {
            this.f35561h = C10720t.m52632g(this.f35578yz.mo40094vf(), this.f35573td);
        }
        return this.f35561h;
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public String getCompilingTime() {
        InterfaceC9825td interfaceC9825tdM36943a;
        if (m36947t() && (interfaceC9825tdM36943a = m36943a()) != null) {
            return interfaceC9825tdM36943a.getCompilingTime();
        }
        if (TextUtils.isEmpty(this.f35566lg)) {
            this.f35566lg = String.valueOf(Build.TIME);
        }
        return this.f35566lg;
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public String getBuildSerial() {
        InterfaceC9825td interfaceC9825tdM36943a;
        if (m36947t() && (interfaceC9825tdM36943a = m36943a()) != null) {
            return interfaceC9825tdM36943a.getBuildSerial();
        }
        if (TextUtils.isEmpty(this.f35564ju)) {
            this.f35564ju = C10720t.m52645vf(this.f35578yz.mo40094vf());
        }
        return this.f35564ju;
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public String getUserAgent() {
        InterfaceC9825td interfaceC9825tdM36943a;
        if (m36947t() && (interfaceC9825tdM36943a = m36943a()) != null) {
            return interfaceC9825tdM36943a.getUserAgent();
        }
        if (TextUtils.isEmpty(this.f35563jq)) {
            this.f35563jq = C10716fo.m52598vf();
        }
        return this.f35563jq;
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public String getRom() {
        InterfaceC9825td interfaceC9825tdM36943a;
        if (m36947t() && (interfaceC9825tdM36943a = m36943a()) != null) {
            return interfaceC9825tdM36943a.getRom();
        }
        if (TextUtils.isEmpty(this.f35574tn)) {
            this.f35574tn = C10722w.m52685vf(this.f35578yz.mo40094vf());
        }
        return this.f35574tn;
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public int getTimeZoneInt() {
        return DeviceInfoUtils.m52558vf();
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public int getDeviceType(boolean z) {
        InterfaceC9825td interfaceC9825tdM36943a;
        if (m36945dt() && m36947t() && (interfaceC9825tdM36943a = m36943a()) != null) {
            return interfaceC9825tdM36943a.getDeviceType(z);
        }
        return DeviceInfoUtils.m52559vf(this.f35573td, z, this.f35578yz.mo40094vf(), this.f35578yz.mo40089a());
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public String getWebViewUA(boolean z) {
        InterfaceC9825td interfaceC9825tdM36943a;
        if (m36945dt() && m36947t() && (interfaceC9825tdM36943a = m36943a()) != null && !z) {
            return interfaceC9825tdM36943a.getWebViewUA();
        }
        if (TextUtils.isEmpty(this.f35554c)) {
            this.f35554c = C10716fo.m52599vf(this.f35573td, this.f35578yz.mo40094vf(), z, this.f35578yz.mo40096y(), this.f35578yz.mo40089a());
        }
        return this.f35554c;
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public String[] getNewIpAddrs(boolean z) {
        InterfaceC9825td interfaceC9825tdM36943a;
        if (m36945dt() && m36947t() && (interfaceC9825tdM36943a = m36943a()) != null) {
            return interfaceC9825tdM36943a.getNewIpAddrs(z);
        }
        if (m36949vf()) {
            return new String[]{this.f35569p, this.f35558e};
        }
        String[] strArrM52591vf = C10714a.m52591vf(z, mIsNeedUpdateIp, this.f35578yz.mo40094vf(), this.f35578yz.mo40091i(), this.f35578yz.mo40089a(), this.f35578yz);
        this.f35570pw = System.currentTimeMillis();
        if (strArrM52591vf.length >= 2) {
            this.f35569p = strArrM52591vf[0];
            this.f35558e = strArrM52591vf[1];
        }
        return strArrM52591vf;
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public InterfaceC7653vf getLocation(boolean z) {
        InterfaceC9825td interfaceC9825tdM36943a;
        if (m36945dt() && m36947t() && (interfaceC9825tdM36943a = m36943a()) != null) {
            return interfaceC9825tdM36943a.getLocation();
        }
        return C10721vf.m52669vf(this.f35573td, z, this.f35578yz.mo40094vf(), this.f35578yz.mo40089a());
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public String getWifiMac(Boolean bool) {
        InterfaceC9825td interfaceC9825tdM36943a;
        if (m36945dt() && m36947t() && (interfaceC9825tdM36943a = m36943a()) != null) {
            return interfaceC9825tdM36943a.getWifiMac(bool);
        }
        if (TextUtils.isEmpty(this.f35579z)) {
            this.f35579z = C10720t.m52630dt(bool, this.f35578yz.mo40094vf(), this.f35573td);
        }
        return this.f35579z;
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public String getImei(Boolean bool) {
        InterfaceC9825td interfaceC9825tdM36943a;
        if (m36945dt() && m36947t() && (interfaceC9825tdM36943a = m36943a()) != null) {
            return interfaceC9825tdM36943a.getImei(bool);
        }
        if (TextUtils.isEmpty(this.f35560g)) {
            this.f35560g = C10720t.m52647vf(bool, this.f35578yz.mo40094vf(), this.f35573td);
        }
        return this.f35560g;
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public String getMacAddress(Boolean bool) {
        InterfaceC9825td interfaceC9825tdM36943a;
        if (m36945dt() && m36947t() && (interfaceC9825tdM36943a = m36943a()) != null) {
            return interfaceC9825tdM36943a.getMacAddress(bool);
        }
        if (TextUtils.isEmpty(this.f35568ot)) {
            this.f35568ot = C10720t.m52648vf(bool, this.f35578yz.mo40094vf(), this.f35578yz.mo40091i(), this.f35578yz.mo40089a(), this.f35578yz);
        }
        return this.f35568ot;
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public String getSSID(Boolean bool) {
        InterfaceC9825td interfaceC9825tdM36943a;
        if (m36945dt() && m36947t() && (interfaceC9825tdM36943a = m36943a()) != null) {
            return interfaceC9825tdM36943a.getSSID(bool);
        }
        if (TextUtils.isEmpty(this.f35559fo)) {
            this.f35559fo = C10720t.m52641t(bool, this.f35578yz.mo40094vf(), this.f35573td);
        }
        return this.f35559fo;
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public String getImsi(Boolean bool) {
        InterfaceC9825td interfaceC9825tdM36943a;
        if (m36945dt() && m36947t() && (interfaceC9825tdM36943a = m36943a()) != null) {
            return interfaceC9825tdM36943a.getImsi(bool);
        }
        if (TextUtils.isEmpty(this.f35565l)) {
            this.f35565l = C10720t.m52626a(bool, this.f35578yz.mo40094vf(), this.f35573td);
        }
        return this.f35565l;
    }

    public void release() {
        DeviceInfoUtils.m52557t(this.f35573td);
        DeviceInfoUtils.m52553dt(this.f35573td);
        DeviceInfoUtils.m52554i(this.f35573td);
        C10714a.m52584vf((C10714a.vf) null);
        C10717g.m52616vf(this.f35576ww);
        this.f35576ww = null;
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public String getRomInfo() {
        if (TextUtils.isEmpty(this.f35555cp)) {
            this.f35555cp = C10722w.m52683t();
        }
        return this.f35555cp;
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public int getDisplayDpi() {
        return C10724z.m52700a(this.f35573td);
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public int getScreenHeight() {
        return C10724z.m52701dt(this.f35573td);
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public int getScreenWidth() {
        return C10724z.m52702t(this.f35573td);
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public String getMcc2() {
        InterfaceC9825td interfaceC9825tdM36943a;
        if (m36946i() && m36947t() && (interfaceC9825tdM36943a = m36943a()) != null) {
            return interfaceC9825tdM36943a.getMcc2();
        }
        if (TextUtils.isEmpty(this.f35567mj)) {
            this.f35567mj = C10720t.m52653w(this.f35578yz.mo40094vf(), this.f35573td);
        }
        return this.f35567mj;
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public String getMnc2() {
        InterfaceC9825td interfaceC9825tdM36943a;
        if (m36946i() && m36947t() && (interfaceC9825tdM36943a = m36943a()) != null) {
            return interfaceC9825tdM36943a.getMnc2();
        }
        if (TextUtils.isEmpty(this.f35577y)) {
            this.f35577y = C10720t.m52654y(this.f35578yz.mo40094vf(), this.f35573td);
        }
        return this.f35577y;
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public String getAsyncWifiMac() {
        return C10720t.m52624a(this.f35578yz.mo40094vf(), this.f35573td);
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public String getSimOperator() {
        return C10720t.m52629dt(this.f35578yz.mo40094vf(), this.f35573td);
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public int getRealNetworkType(long j) {
        return C10717g.m52612vf(this.f35573td, j);
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public void registerNetworkMonitor(InterfaceC7652t interfaceC7652t) {
        C10717g.m52617vf(interfaceC7652t, this.f35573td);
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public void removeNetworkMonitor(InterfaceC7652t interfaceC7652t) {
        C10717g.m52616vf(interfaceC7652t);
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public String getEmuiInfo() {
        return C10722w.m52678a(this.f35578yz.mo40094vf());
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public boolean isScreenOn() {
        return DeviceInfoUtils.m52566w(this.f35573td);
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public float getScreenBright() {
        return DeviceInfoUtils.m52555mj(this.f35573td);
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public Map<String, String> getIpInfoMap(boolean z) {
        return C10714a.m52583vf(z, this.f35578yz.mo40094vf(), this.f35578yz.mo40091i(), this.f35578yz.mo40089a(), this.f35578yz);
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public String getNetworkSignalType(int i) {
        return DeviceInfoUtils.m52561vf(i, this.f35578yz.mo40094vf(), this.f35573td);
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public String getActiveSimOperatorStr() {
        return C10719mj.m52621vf(this.f35573td, this.f35578yz.mo40094vf());
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public String getSimOperatorCode() {
        return C10719mj.m52622vf(this.f35578yz.mo40094vf(), this.f35573td);
    }

    @Override // com.byazt.p634rp.InterfaceC9811ju
    public long getUnlockTime() {
        return DeviceInfoUtils.m52549a();
    }

    /* JADX INFO: renamed from: vf */
    private boolean m36949vf() {
        return (mIsNeedUpdateIp.get() || DeviceInfoUtils.m52563vf(this.f35570pw, C4598c.f12292a) || TextUtils.isEmpty(this.f35569p)) ? false : true;
    }

    /* JADX INFO: renamed from: a */
    private InterfaceC9825td m36943a() {
        return (InterfaceC9825td) C9619dt.getService("device_info");
    }

    /* JADX INFO: renamed from: t */
    private boolean m36947t() {
        return this.f35578yz.mo40095w() && this.f35578yz.mo40093t() < 7600;
    }

    /* JADX INFO: renamed from: dt */
    private boolean m36945dt() {
        return this.f35578yz.mo40095w() && this.f35578yz.mo40093t() >= 7100;
    }

    /* JADX INFO: renamed from: i */
    private boolean m36946i() {
        return this.f35578yz.mo40095w() && this.f35578yz.mo40093t() >= 7500;
    }
}
