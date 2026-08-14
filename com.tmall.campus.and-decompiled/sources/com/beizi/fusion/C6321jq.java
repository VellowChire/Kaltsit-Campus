package com.beizi.fusion;

import android.content.Context;
import android.text.TextUtils;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.cfg.root.ConfigResponseModel;
import com.tencent.p1478mm.opensdk.modelbiz.WXLaunchMiniProgram;
import com.tencent.p1478mm.opensdk.modelbiz.WXOpenBusinessView;
import com.tencent.p1478mm.opensdk.openapi.IWXAPI;
import com.tencent.p1478mm.opensdk.openapi.WXAPIFactory;

/* JADX INFO: renamed from: com.beizi.fusion.jq */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6321jq {

    /* JADX INFO: renamed from: e */
    private static volatile C6321jq f24807e;

    /* JADX INFO: renamed from: a */
    private final Context f24808a;

    /* JADX INFO: renamed from: b */
    private String f24809b;

    /* JADX INFO: renamed from: c */
    private Boolean f24810c;

    /* JADX INFO: renamed from: d */
    private volatile IWXAPI f24811d;

    private C6321jq(Context context) {
        this.f24808a = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: a */
    public static C6321jq m22460a(Context context) {
        if (f24807e == null) {
            synchronized (C6321jq.class) {
                try {
                    if (f24807e == null) {
                        f24807e = new C6321jq(context);
                    }
                } finally {
                }
            }
        }
        return f24807e;
    }

    /* JADX INFO: renamed from: b */
    public boolean m22465b(Context context) {
        if (m22468d()) {
            String strM22462a = m22462a();
            if (!TextUtils.isEmpty(strM22462a)) {
                return m22461a(strM22462a).isWXAppInstalled();
            }
        }
        return AbstractC6008al.m19541c(context, "com.tencent.mm");
    }

    /* JADX INFO: renamed from: c */
    public String m22467c() {
        if (!m22468d()) {
            return "";
        }
        String strM22462a = m22462a();
        return !TextUtils.isEmpty(strM22462a) ? String.valueOf(m22461a(strM22462a).getWXAppSupportAPI()) : "";
    }

    /* JADX INFO: renamed from: d */
    public boolean m22468d() {
        if (this.f24810c == null) {
            this.f24810c = Boolean.valueOf(AbstractC6583sl.m24507a("com.tencent.mm.opensdk.openapi.IWXAPI"));
        }
        return this.f24810c.booleanValue();
    }

    /* JADX INFO: renamed from: b */
    public String m22464b() {
        if (m22468d()) {
            try {
                return String.valueOf(638067200);
            } catch (Exception unused) {
                return "";
            }
        }
        return "";
    }

    /* JADX INFO: renamed from: a */
    public String m22462a() {
        ConfigResponseModel configResponseModelM21258a;
        if (m22468d()) {
            if (TextUtils.isEmpty(this.f24809b) && (configResponseModelM21258a = ((C6211g) C6239h.m21589a().m25701b(this.f24808a)).m21258a(false)) != null && configResponseModelM21258a.getExtraConfigModel() != null) {
                String wxOpenApiKey = configResponseModelM21258a.getExtraConfigModel().getWxOpenApiKey();
                if (!TextUtils.isEmpty(wxOpenApiKey)) {
                    this.f24809b = wxOpenApiKey;
                }
            }
            return this.f24809b;
        }
        return "";
    }

    /* JADX INFO: renamed from: b */
    public boolean m22466b(String str) {
        if (m22468d() && !TextUtils.isEmpty(str)) {
            String strM22462a = m22462a();
            if (!TextUtils.isEmpty(strM22462a)) {
                IWXAPI iwxapiM22461a = m22461a(strM22462a);
                WXOpenBusinessView.Req req = new WXOpenBusinessView.Req();
                req.businessType = "nativeOpenAdCanvas";
                req.extInfo = str;
                return iwxapiM22461a.sendReq(req);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private IWXAPI m22461a(String str) {
        if (this.f24811d == null) {
            synchronized (C6321jq.class) {
                try {
                    if (this.f24811d == null) {
                        this.f24811d = WXAPIFactory.createWXAPI(this.f24808a, str);
                    }
                } finally {
                }
            }
        }
        return this.f24811d;
    }

    /* JADX INFO: renamed from: a */
    public boolean m22463a(String str, String str2, String str3) {
        if (m22468d() && !TextUtils.isEmpty(str)) {
            String strM22462a = m22462a();
            if (!TextUtils.isEmpty(strM22462a)) {
                IWXAPI iwxapiM22461a = m22461a(strM22462a);
                WXLaunchMiniProgram.Req req = new WXLaunchMiniProgram.Req();
                req.userName = str;
                if (TextUtils.isEmpty(str2)) {
                    str2 = "";
                }
                req.path = str2;
                if (TextUtils.isEmpty(str3)) {
                    str3 = "";
                }
                req.extData = str3;
                return iwxapiM22461a.sendReq(req);
            }
        }
        return false;
    }
}
