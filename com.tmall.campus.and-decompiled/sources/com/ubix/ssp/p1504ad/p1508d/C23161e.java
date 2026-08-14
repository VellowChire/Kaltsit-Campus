package com.ubix.ssp.p1504ad.p1508d;

import android.text.TextUtils;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.ubix.ssp.p1504ad.p1509e.C23169a;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23312c;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23316g;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23330u;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.C23270b;
import java.io.Serializable;

/* JADX INFO: renamed from: com.ubix.ssp.ad.d.e */
/* JADX INFO: loaded from: classes7.dex */
public class C23161e implements Serializable {

    /* JADX INFO: renamed from: a */
    public String f71819a;

    /* JADX INFO: renamed from: b */
    public String f71820b;

    /* JADX INFO: renamed from: c */
    public String f71821c;

    /* JADX INFO: renamed from: d */
    public String f71822d;

    /* JADX INFO: renamed from: e */
    public String f71823e;

    /* JADX INFO: renamed from: f */
    public String f71824f;

    /* JADX INFO: renamed from: g */
    public String f71825g;

    /* JADX INFO: renamed from: h */
    public String f71826h;

    /* JADX INFO: renamed from: i */
    public String f71827i;

    /* JADX INFO: renamed from: j */
    public String f71828j;

    /* JADX INFO: renamed from: k */
    public String f71829k;

    /* JADX INFO: renamed from: l */
    public String f71830l;

    /* JADX WARN: Removed duplicated region for block: B:21:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C23161e() {
        String androidId;
        String imei = TextUtils.isEmpty(C23158b.m78962a().getImei()) ? "" : C23158b.m78962a().getImei();
        this.f71819a = imei;
        this.f71820b = C23316g.m80083a(imei);
        this.f71821c = "";
        String strM78969c = m78967a() ? m78969c() : !TextUtils.isEmpty(C23158b.m78962a().getOaid()) ? C23158b.m78962a().getOaid() : C23158b.f71786e;
        this.f71822d = strM78969c;
        this.f71823e = C23316g.m80083a(strM78969c);
        if (!C23169a.m79142a("device_android_id")) {
            androidId = C23158b.f71787f;
        } else if (C23158b.m78962a().isCanUseAndroidId()) {
            androidId = m78968b();
        } else if (!TextUtils.isEmpty(C23158b.m78962a().getAndroidId())) {
            androidId = C23158b.m78962a().getAndroidId();
        }
        this.f71824f = androidId;
        this.f71825g = C23316g.m80083a(androidId);
        this.f71826h = "";
        this.f71827i = "";
        this.f71828j = "";
        this.f71829k = "";
        this.f71830l = "";
    }

    /* JADX INFO: renamed from: a */
    private boolean m78967a() {
        if (!C23158b.m78962a().isCanUseOaid() || !C23169a.m79142a("device_oaid")) {
            return false;
        }
        int i = C23158b.f71799r;
        if (i != 1) {
            return i != 2 && C23158b.m78962a().getPersonalizedState() == 0;
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    private String m78968b() {
        if (TextUtils.isEmpty(C23158b.f71787f)) {
            String strM79983a = C23312c.m79983a(C23158b.f71782a.getPrivacyManager().isCanUseAndroidId());
            if (!TextUtils.isEmpty(strM79983a)) {
                C23158b.f71787f = strM79983a;
                return strM79983a;
            }
        } else if (C23158b.f71782a.getPrivacyManager().isCanUseAndroidId()) {
            if (System.currentTimeMillis() > C23330u.m80233c(C23312c.m80008e(), "ubix_sp_seed", "android_id_expired")) {
                String strM79983a2 = C23312c.m79983a(true);
                if (!TextUtils.isEmpty(strM79983a2)) {
                    C23158b.f71787f = strM79983a2;
                    return strM79983a2;
                }
            }
        }
        return C23158b.f71787f;
    }

    /* JADX INFO: renamed from: c */
    private String m78969c() {
        if (TextUtils.isEmpty(C23158b.f71786e)) {
            String strM79844a = C23270b.m79844a(C23312c.m80008e(), C23158b.f71798q);
            C23158b.f71786e = strM79844a;
            return strM79844a;
        }
        if (!C23158b.f71782a.getPrivacyManager().isTrustOaid()) {
            C23270b.m79844a(C23312c.m80008e(), C23158b.f71798q);
            return C23158b.f71786e;
        }
        if (System.currentTimeMillis() > C23330u.m80233c(C23312c.m80008e(), "ubix_sp_seed", "seed_expired")) {
            C23270b.m79844a(C23312c.m80008e(), C23158b.f71798q);
        }
        return C23158b.f71786e;
    }

    public String toString() {
        return "DeviceIdBean{imei='" + this.f71819a + DinamicTokenizer.TokenSQ + ", imei_md5=" + this.f71820b + DinamicTokenizer.TokenSQ + ", android_id=" + this.f71824f + DinamicTokenizer.TokenSQ + ", android_id_md5=" + this.f71825g + DinamicTokenizer.TokenSQ + ", oaid=" + this.f71822d + DinamicTokenizer.TokenSQ + ", mac=" + this.f71826h + DinamicTokenizer.TokenSQ + ", mac_md5=" + this.f71827i + DinamicTokenizer.TokenSQ + ", wifi_mac=" + this.f71828j + DinamicTokenizer.TokenSQ + ", wifi_mac_md5=" + this.f71829k + DinamicTokenizer.TokenSQ + ", ssid=" + this.f71830l + DinamicTokenizer.TokenSQ + ", imsi=" + this.f71821c + DinamicTokenizer.TokenSQ + DinamicTokenizer.TokenRBR;
    }
}
