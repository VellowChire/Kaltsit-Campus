package com.beizi.fusion;

import android.content.Context;
import android.text.TextUtils;
import com.beizi.fusion.model.ResponseInfo;
import com.tencent.p1478mm.opensdk.modelbiz.WXLaunchMiniProgram;
import com.tencent.p1478mm.opensdk.modelbiz.WXOpenBusinessView;
import com.tencent.p1478mm.opensdk.openapi.IWXAPI;
import com.tencent.p1478mm.opensdk.openapi.WXAPIFactory;

/* JADX INFO: renamed from: com.beizi.fusion.kq */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6349kq {
    /* JADX INFO: renamed from: a */
    public static String m22620a() {
        try {
            Context contextM23874n = C6508q1.m23854i().m23874n();
            if (contextM23874n == null) {
                return null;
            }
            String openSDKAppId = ResponseInfo.getInstance(contextM23874n).getOpenSDKAppId();
            if (TextUtils.isEmpty(openSDKAppId)) {
                return null;
            }
            return openSDKAppId;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m22623b() {
        try {
            return C6076b4.m20076j().m20100q() ? String.valueOf(638067200) : "";
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m22624c() {
        Context contextM23874n;
        IWXAPI iwxapiCreateWXAPI;
        try {
            if (!C6076b4.m20076j().m20100q() || (contextM23874n = C6508q1.m23854i().m23874n()) == null) {
                return null;
            }
            String strM22620a = m22620a();
            if (TextUtils.isEmpty(strM22620a) || (iwxapiCreateWXAPI = WXAPIFactory.createWXAPI(contextM23874n, strM22620a)) == null) {
                return null;
            }
            return String.valueOf(iwxapiCreateWXAPI.getWXAppSupportAPI());
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public static boolean m22625d() {
        try {
            return AbstractC6670vo.m25102a("com.tencent.mm.opensdk.openapi.IWXAPI");
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m22622a(Context context, String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            try {
                if (!C6076b4.m20076j().m20100q()) {
                    return false;
                }
                String strM22620a = m22620a();
                if (TextUtils.isEmpty(strM22620a)) {
                    return false;
                }
                IWXAPI iwxapiCreateWXAPI = WXAPIFactory.createWXAPI(context, strM22620a);
                WXLaunchMiniProgram.Req req = new WXLaunchMiniProgram.Req();
                req.userName = str;
                req.path = str2;
                if (!TextUtils.isEmpty(str3)) {
                    req.extData = str3;
                }
                return iwxapiCreateWXAPI.sendReq(req);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m22621a(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            if (!C6076b4.m20076j().m20100q()) {
                return false;
            }
            String strM22620a = m22620a();
            if (TextUtils.isEmpty(strM22620a)) {
                return false;
            }
            IWXAPI iwxapiCreateWXAPI = WXAPIFactory.createWXAPI(context, strM22620a);
            WXOpenBusinessView.Req req = new WXOpenBusinessView.Req();
            req.businessType = "nativeOpenAdCanvas";
            req.extInfo = str;
            if (iwxapiCreateWXAPI == null) {
                return false;
            }
            return iwxapiCreateWXAPI.sendReq(req);
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }
}
