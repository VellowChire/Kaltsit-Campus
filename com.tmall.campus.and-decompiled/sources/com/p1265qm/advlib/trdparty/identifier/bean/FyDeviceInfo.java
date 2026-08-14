package com.p1265qm.advlib.trdparty.identifier.bean;

import android.content.Context;
import android.os.Process;
import android.text.TextUtils;
import com.p1265qm.advlib.trdparty.identifier.p1266a.C17344a;
import com.p1265qm.advlib.trdparty.identifier.p1266a.C17346c;
import com.p1265qm.advlib.trdparty.identifier.p1267b.C17350a;
import com.p1265qm.advlib.trdparty.identifier.p1267b.C17351b;
import com.p1265qm.advlib.trdparty.identifier.utils.AppInfomation;
import com.p1265qm.advlib.trdparty.identifier.utils.C17357c;
import com.p1265qm.advlib.trdparty.identifier.utils.C17358d;
import com.p1265qm.advlib.trdparty.identifier.utils.C17361g;
import com.p1265qm.advlib.trdparty.identifier.utils.C17367m;
import com.p1265qm.advlib.trdparty.identifier.utils.C17369o;
import com.p1265qm.advlib.trdparty.identifier.utils.NativeUtils;
import com.p1265qm.advlib.trdparty.identifier.utils.p1271r.C17373a;
import com.p1265qm.advlib.trdparty.identifier.utils.p1272s.C17374a;
import com.p1265qm.advlib.trdparty.identifier.utils.p1273t.C17375a;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes6.dex */
public class FyDeviceInfo extends BaseDevice {
    public String abs;
    public String acidSour;
    public String appsInfo;
    public String appsort;
    public String batter;
    public String bdn;
    public String bid;

    /* JADX INFO: renamed from: bp */
    public String f64448bp;
    public String bpidnv;
    public String buv;

    /* JADX INFO: renamed from: bv */
    public String f64449bv;
    public String cbts;
    public String cpSour;
    public String cpuInfo;
    public String cuidSour;
    public String division;
    public String experiment;
    public String fncuid;
    public String fua;

    /* JADX INFO: renamed from: gi */
    public String f64450gi;
    public String gpsInfo;
    public String gyro;
    public String iccid;
    public String inits;
    public String ip6;
    public String ish;
    public String isou;
    public String isr;
    public String isrr;
    public String iss;
    public String issd;
    public String issn;
    public String issnr;
    public String issr;
    public String isvir;
    public String isvir1;
    public String isvir2;
    public String lpt;
    public String lrt;
    public String mpc;

    /* JADX INFO: renamed from: ms */
    public String f64451ms;
    public String mua;
    public String netStat;

    /* JADX INFO: renamed from: nw */
    public String f64452nw;
    public String ot2;
    public String pid;
    public String pro;
    public String rss;
    public String sav;
    public String sdn;
    public String sdsn;
    public String simuf;

    /* JADX INFO: renamed from: wi */
    public String f64453wi;
    public String xjl;

    public FyDeviceInfo() {
        this(C17346c.m75777k(), "", C17346c.f64365c);
    }

    @Override // com.p1265qm.advlib.trdparty.identifier.bean.BaseDevice
    public Object clone() {
        try {
            return (FyDeviceInfo) super.clone();
        } catch (Exception e) {
            C17373a.m76069a((Throwable) e);
            return null;
        }
    }

    @Override // com.p1265qm.advlib.trdparty.identifier.bean.BaseDevice
    public String getValue(BaseDevice baseDevice) {
        return super.getValue(baseDevice);
    }

    public void loadFyData(Context context) {
        try {
            this.mua = C17357c.m75960a(context).m75969h();
            this.fua = C17357c.m75960a(context).m75966e();
            this.appsInfo = C17357c.m75960a(context).m75962b();
            this.appsort = C17357c.m75960a(context).m75964c();
            this.rss = AppInfomation.m75901n(context);
            this.f64451ms = AppInfomation.m75865D() + SymbolExpUtil.SYMBOL_COMMA + AppInfomation.m75885f(context);
            this.f64453wi = AppInfomation.m75915u(context);
            this.bid = AppInfomation.m75877c(context);
            this.pid = String.valueOf(Process.myPid());
            this.iccid = C17367m.m76019a(context).m76025e();
            this.f64449bv = C17350a.m75829s();
            this.buv = C17350a.m75828r();
            this.bpidnv = C17350a.m75831u();
            this.sav = C17350a.m75834x();
            if (AppInfomation.checkSimulator(context).booleanValue()) {
                this.iss = "1";
                this.issd = C17361g.m75983a(context).m75990e();
                this.issnr = C17375a.m76096o().m76099n();
            } else {
                this.issn = String.valueOf(C17375a.m76096o().m76100p());
                this.issnr = C17375a.m76096o().m76101q();
            }
            this.issr = AppInfomation.m75907q(context);
            this.division = C17374a.m76073a(context).m76080f();
            this.simuf = C17375a.m76096o().m76098m();
            this.abs = C17374a.m76073a(context).m76079b();
            this.bdn = AppInfomation.m75875b(context);
            this.mpc = C17367m.m76019a(context).m76030j();
            this.f64452nw = "";
            this.sdn = AppInfomation.m75862A();
            this.sdsn = AppInfomation.m75863B();
            if (AppInfomation.m75866E() || (!TextUtils.isEmpty(this.appsInfo) && this.appsInfo.toLowerCase().contains("supersu"))) {
                this.isr = "1";
            }
            if (AppInfomation.m75919w(context)) {
                this.ish = "1";
            }
            this.isrr = AppInfomation.m75910s();
            this.f64450gi = C17367m.m76019a(context).m76024d();
            this.cpuInfo = AppInfomation.m75900n();
            String strM75899m = AppInfomation.m75899m(context);
            this.pro = strM75899m;
            this.f64448bp = AppInfomation.m75872a(strM75899m, C17350a.m75825o());
            if (C17358d.m75974b()) {
                this.isvir = "1";
            } else {
                this.isvir = "";
            }
            String str = this.cid;
            if (str != null && AppInfomation.m75879c(str)) {
                this.isvir1 = "1";
            }
            if (this.pro.toLowerCase().contains("xposed")) {
                this.ish = "1";
            }
            if (AppInfomation.m75864C().toLowerCase().contains("xposed")) {
                this.ish = "1";
            }
            if (AppInfomation.m75912t().toLowerCase().contains("xposed")) {
                this.ish = "1";
            }
            if (TextUtils.isEmpty(this.f64448bp)) {
                this.pro = null;
            }
            if (AppInfomation.m75921x(context)) {
                this.isou = "1";
            }
            this.cuidSour = C17369o.m76042b(C17346c.m75777k(), "inno_cuidSour", "0");
            this.acidSour = C17369o.m76042b(C17346c.m75777k(), "inno_acidSour", "0");
            this.cpSour = C17369o.m76042b(C17346c.m75777k(), "inno_cpSour", "0");
            this.ip6 = C17369o.m76038a(C17346c.m75777k(), "inno_ipv6", "");
            String strM75815i = C17350a.m75815i();
            if (strM75815i.endsWith("|")) {
                strM75815i = strM75815i.substring(0, strM75815i.length() - 1);
            }
            this.batter = strM75815i;
            this.xjl = C17350a.m75824n();
            if (TextUtils.isEmpty(NativeUtils.f64473a)) {
                NativeUtils.m75927a();
            }
            this.fncuid = NativeUtils.f64473a;
            if (C17344a.m75739a()) {
                this.experiment = "1";
            } else {
                this.experiment = "0";
            }
        } catch (Exception e) {
            C17373a.m76069a((Throwable) e);
        }
    }

    public void reloadSomeData() {
        if (TextUtils.isEmpty(this.acid)) {
            this.acid = C17351b.m75855d();
        }
        if (TextUtils.isEmpty(this.ncuid)) {
            this.ncuid = AppInfomation.m75917v(C17346c.m75777k());
            this.ncuidsrc = AppInfomation.m75918w();
        }
        if (TextUtils.isEmpty(this.openid)) {
            this.openid = C17351b.m75835a(C17346c.m75777k());
        }
    }

    public FyDeviceInfo(String str) {
        this(C17346c.m75777k(), str, C17346c.f64365c);
    }

    public FyDeviceInfo(Context context, String str, Map<String, Object> map) {
        super(context);
        this.f64453wi = "";
        this.pro = "";
        this.f64452nw = "";
        this.cuidSour = "";
        this.acidSour = "";
        this.cpSour = "";
        this.ip6 = "";
        this.pid = "";
        this.bpidnv = "";
        this.division = "";
        this.act = str;
        setCp(map);
    }
}
