package com.p1265qm.advlib.trdparty.identifier.bean;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.p1265qm.advlib.trdparty.identifier.p1266a.C17346c;
import com.p1265qm.advlib.trdparty.identifier.p1267b.C17350a;
import com.p1265qm.advlib.trdparty.identifier.p1267b.C17351b;
import com.p1265qm.advlib.trdparty.identifier.utils.AppInfomation;
import com.p1265qm.advlib.trdparty.identifier.utils.C17357c;
import com.p1265qm.advlib.trdparty.identifier.utils.C17367m;
import com.p1265qm.advlib.trdparty.identifier.utils.C17369o;
import com.p1265qm.advlib.trdparty.identifier.utils.p1271r.C17373a;
import com.taobao.tao.log.TLogConstant;
import java.lang.reflect.Field;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes6.dex */
public class BaseDevice implements Cloneable {
    public static String mycv = "1.0.2";
    public String account;
    public String acid;
    public String act;
    public String appKey;
    public String appsc;

    /* JADX INFO: renamed from: av */
    public String f64422av;
    public String avn;

    /* JADX INFO: renamed from: ba */
    public String f64423ba;

    /* JADX INFO: renamed from: bm */
    public String f64424bm;
    public String cerr;
    public String cid;

    /* JADX INFO: renamed from: cp */
    public String f64425cp;
    public String cpui;
    public String cuid;
    public String dbt;

    /* JADX INFO: renamed from: ds */
    public String f64427ds;
    public String imsi;
    public String issr;
    public String jclip;
    public String lerr;
    public String lua;
    public String mac;
    public String mia;
    public String ncuid;
    public String ncuidsrc;

    /* JADX INFO: renamed from: nt */
    public String f64429nt;
    public String openid;
    public String pidn;
    public String product;

    /* JADX INFO: renamed from: sc */
    public String f64433sc;
    public String scb;
    public String scshot;
    public String sdcid;
    public String sdcsd;
    public String sdr;
    public String sens;
    public String sims;

    /* JADX INFO: renamed from: ss */
    public String f64434ss;
    public String usbs;

    /* JADX INFO: renamed from: wm */
    public String f64436wm;

    /* JADX INFO: renamed from: wn */
    public String f64437wn;

    /* JADX INFO: renamed from: cv */
    public String f64426cv = "1.0.2";

    /* JADX INFO: renamed from: ot */
    private long f64432ot = System.currentTimeMillis();

    /* JADX INFO: renamed from: o */
    private String f64430o = Build.VERSION.RELEASE;

    /* JADX INFO: renamed from: o2 */
    private String f64431o2 = String.valueOf(Build.VERSION.SDK_INT);
    private String brand = Build.BRAND;

    /* JADX INFO: renamed from: mf */
    private String f64428mf = Build.MANUFACTURER;
    private String dme = Build.MODEL;
    private String hardware = Build.HARDWARE;
    public String aid = "";
    public String did = "";
    public String imei = "";
    public String imei2 = "";
    public String meid = "";

    /* JADX INFO: renamed from: vo */
    public String f64435vo = "";

    public BaseDevice(Context context) {
        loadBaseData(context);
    }

    public Object clone() {
        try {
            return (BaseDevice) super.clone();
        } catch (Exception e) {
            C17373a.m76069a((Throwable) e);
            return null;
        }
    }

    public String getValue(BaseDevice baseDevice) {
        Map<String, Boolean> mapM75826p = C17350a.m75826p();
        StringBuilder sb = new StringBuilder();
        try {
            String name = BaseDevice.class.getSuperclass().getName();
            for (Class<?> superclass = baseDevice.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
                if (name.equals(superclass.getName())) {
                    break;
                }
                for (Field field : superclass.getDeclaredFields()) {
                    field.setAccessible(true);
                    try {
                        if (mapM75826p.get(field.getName()) == null && field.get(baseDevice) != null && !"".equals(field.get(baseDevice).toString())) {
                            if (sb.length() > 0) {
                                sb.append((char) 30);
                            }
                            String strReplace = field.get(baseDevice).toString().replace((char) 30, ' ').replace(TLogConstant.CONTENT_FIELD_SEPARATOR, ' ');
                            sb.append(field.getName());
                            sb.append(TLogConstant.CONTENT_FIELD_SEPARATOR);
                            sb.append(strReplace);
                        }
                    } catch (IllegalAccessException e) {
                        C17373a.m76069a((Throwable) e);
                    }
                }
            }
        } catch (Throwable th) {
            C17373a.m76069a(th);
        }
        return sb.toString();
    }

    public boolean isEmpty() {
        return TextUtils.isEmpty(this.ncuid) || TextUtils.isEmpty(this.cuid) || TextUtils.isEmpty(this.cid);
    }

    public void loadBaseData(Context context) {
        this.account = C17346c.m75774h();
        this.product = C17346c.m75783q();
        this.cid = C17346c.m75776j();
        this.appKey = C17346c.m75775i();
        this.f64422av = AppInfomation.m75882e(context);
        this.avn = AppInfomation.m75881d(context);
        this.acid = C17351b.m75855d();
        this.ncuid = AppInfomation.m75917v(context);
        this.ncuidsrc = AppInfomation.m75918w();
        this.cuid = AppInfomation.m75911s(context);
        this.openid = C17351b.m75835a(context);
        this.f64429nt = String.valueOf(System.currentTimeMillis());
        this.pidn = AppInfomation.m75897l(context);
        this.scshot = C17369o.m76042b(C17346c.m75777k(), "inno_scshot", "0");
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
        this.f64427ds = AppInfomation.m75908r() + SymbolExpUtil.SYMBOL_COMMA + AppInfomation.m75906q();
        this.appsc = C17357c.m75960a(context).m75961a();
        this.f64435vo = AppInfomation.m75913t(context);
        this.cpui = AppInfomation.m75904p();
        this.scb = String.valueOf(AppInfomation.m75888h(context));
        this.sens = AppInfomation.m75925z(context);
        this.f64433sc = AppInfomation.m75905p(context);
        this.f64434ss = AppInfomation.m75903o(context);
        this.f64437wn = AppInfomation.m75892j(context);
        this.f64436wm = AppInfomation.m75890i(context);
        this.usbs = AppInfomation.m75909r(context);
        this.sims = String.valueOf(C17367m.m76019a(context).m76031k());
        this.f64423ba = C17357c.m75960a(context).m75965d();
        this.issr = AppInfomation.m75907q(context);
        this.f64424bm = AppInfomation.m75886g(context);
        if (TextUtils.isEmpty(this.jclip)) {
            this.jclip = C17369o.m76042b(C17346c.m75777k(), "temp_jclip", "");
        }
    }

    public void setCp(Map<String, Object> map) {
        if (map != null) {
            try {
                if (map.size() != 0) {
                    StringBuilder sb = new StringBuilder();
                    for (String str : map.keySet()) {
                        sb.append(str);
                        sb.append("=");
                        sb.append(map.get(str));
                        sb.append("&");
                    }
                    String string = sb.toString();
                    this.f64425cp = string;
                    if (string.endsWith("&")) {
                        this.f64425cp = this.f64425cp.substring(0, r6.length() - 1);
                        return;
                    }
                    return;
                }
            } catch (Throwable th) {
                C17373a.m76069a(th);
                return;
            }
        }
        this.f64425cp = "";
    }
}
