package com.p1265qm.advlib.trdparty.identifier.bean;

import android.content.Context;
import android.text.TextUtils;
import com.p1265qm.advlib.trdparty.identifier.p1266a.C17346c;
import com.p1265qm.advlib.trdparty.identifier.utils.AppInfomation;
import com.p1265qm.advlib.trdparty.identifier.utils.C17357c;
import com.p1265qm.advlib.trdparty.identifier.utils.C17367m;
import com.p1265qm.advlib.trdparty.identifier.utils.C17369o;
import com.p1265qm.advlib.trdparty.identifier.utils.p1271r.C17373a;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes6.dex */
public class DeviceId extends BaseDevice {
    public String aid;
    public String appsc;

    /* JADX INFO: renamed from: ba */
    public String f64438ba;

    /* JADX INFO: renamed from: bm */
    public String f64439bm;
    public String cpui;
    public String dbt;
    public String did;

    /* JADX INFO: renamed from: ds */
    public String f64440ds;
    public String imei;
    public String imei2;
    public String imsi;
    public String issr;
    public String jclip;
    public String lua;
    public String mac;
    public String meid;
    public String mia;

    /* JADX INFO: renamed from: sc */
    public String f64441sc;
    public String scb;
    public String sdcid;
    public String sdcsd;
    public String sdr;
    public String sens;
    public String sims;

    /* JADX INFO: renamed from: ss */
    public String f64442ss;
    public String usbs;

    /* JADX INFO: renamed from: vo */
    public String f64443vo;

    /* JADX INFO: renamed from: wm */
    public String f64444wm;

    /* JADX INFO: renamed from: wn */
    public String f64445wn;

    public DeviceId(Context context) {
        super(context);
        this.aid = "";
        this.did = "";
        this.imei = "";
        this.imei2 = "";
        this.meid = "";
        this.f64443vo = "";
        loadIdData(context);
    }

    @Override // com.p1265qm.advlib.trdparty.identifier.bean.BaseDevice
    public Object clone() {
        try {
            return (DeviceId) super.clone();
        } catch (Exception e) {
            C17373a.m76069a((Throwable) e);
            return null;
        }
    }

    @Override // com.p1265qm.advlib.trdparty.identifier.bean.BaseDevice
    public String getValue(BaseDevice baseDevice) {
        return super.getValue(baseDevice);
    }

    public void loadIdData(Context context) {
        this.dbt = String.valueOf(AppInfomation.m75896l());
        this.mac = AppInfomation.m75916v();
        this.aid = AppInfomation.m75871a(context);
        this.did = AppInfomation.m75894k(context);
        this.imei = C17367m.m76019a(context).m76026f();
        this.imei2 = C17367m.m76019a(context).m76027g();
        this.meid = C17367m.m76019a(context).m76029i();
        this.imsi = C17367m.m76019a(context).m76028h();
        this.sdcid = AppInfomation.m75923y();
        this.sdcsd = AppInfomation.m75924z();
        this.lua = C17357c.m75960a(context).m75967f();
        this.mia = C17357c.m75960a(context).m75968g();
        this.f64440ds = AppInfomation.m75908r() + SymbolExpUtil.SYMBOL_COMMA + AppInfomation.m75906q();
        this.appsc = C17357c.m75960a(context).m75961a();
        this.f64443vo = AppInfomation.m75913t(context);
        this.cpui = AppInfomation.m75904p();
        this.scb = String.valueOf(AppInfomation.m75888h(context));
        this.sens = AppInfomation.m75925z(context);
        this.f64441sc = AppInfomation.m75905p(context);
        this.f64442ss = AppInfomation.m75903o(context);
        this.f64445wn = AppInfomation.m75892j(context);
        this.f64444wm = AppInfomation.m75890i(context);
        this.usbs = AppInfomation.m75909r(context);
        this.sims = String.valueOf(C17367m.m76019a(context).m76031k());
        this.f64438ba = C17357c.m75960a(context).m75965d();
        this.issr = AppInfomation.m75907q(context);
        this.f64439bm = AppInfomation.m75886g(context);
        if (TextUtils.isEmpty(this.jclip)) {
            this.jclip = C17369o.m76042b(C17346c.m75777k(), "temp_jclip", "");
        }
    }
}
