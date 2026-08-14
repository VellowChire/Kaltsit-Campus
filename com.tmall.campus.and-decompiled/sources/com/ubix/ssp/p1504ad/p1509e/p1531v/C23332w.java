package com.ubix.ssp.p1504ad.p1509e.p1531v;

import android.content.Context;
import android.text.TextUtils;
import com.taobao.android.ultron.datamodel.imp.DMRequester;
import com.tencent.p1478mm.opensdk.modelbiz.WXLaunchMiniProgram;
import com.tencent.p1478mm.opensdk.openapi.WXAPIFactory;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1527a.C23241a;
import java.lang.reflect.Method;
import p007cj.mobile.p015wm.permission.androidsupport.FileProvider;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.w */
/* JADX INFO: loaded from: classes7.dex */
public class C23332w {

    /* JADX INFO: renamed from: a */
    private static Object f73010a;

    /* JADX INFO: renamed from: a */
    public static boolean m80238a() {
        return true;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m80239a(Context context, C23241a.a.k kVar) {
        if (kVar == null) {
            return false;
        }
        return m80240a(context, kVar.ubixAppId, kVar.ubixUsername, kVar.ubixPath);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m80240a(Context context, String str, String str2, String str3) {
        boolean z = false;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || !m80242c()) {
            C23329t.m80217b("lanchWXMiniProgram", "暂时不支持小程序 ");
            return false;
        }
        C23329t.m80217b("lanchWXMiniProgram", "isCanSend: false");
        try {
            Method method = WXAPIFactory.class.getMethod("createWXAPI", Context.class, String.class, Boolean.TYPE);
            Object objNewInstance = WXLaunchMiniProgram.Req.class.newInstance();
            WXLaunchMiniProgram.Req.class.getField(DMRequester.KEY_USER_NAME).set(objNewInstance, str2);
            WXLaunchMiniProgram.Req.class.getField(FileProvider.ATTR_PATH).set(objNewInstance, str3);
            f73010a = method.invoke(WXAPIFactory.class, context, str, Boolean.TRUE);
            boolean zBooleanValue = false;
            for (int i = 0; i < f73010a.getClass().getMethods().length; i++) {
                try {
                    Method method2 = f73010a.getClass().getMethods()[i];
                    if (method2.getName().contains("sendReq")) {
                        zBooleanValue = ((Boolean) method2.invoke(f73010a, objNewInstance)).booleanValue();
                        C23329t.m80217b("lanchWXMiniProgram", "sendReq: " + zBooleanValue);
                    }
                } catch (Exception e) {
                    e = e;
                    z = zBooleanValue;
                    e.printStackTrace();
                    return z;
                }
            }
            return zBooleanValue;
        } catch (Exception e2) {
            e = e2;
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m80241b() {
        try {
            return C23324o.m80151a("com.tencent.mm") ? 1 : 2;
        } catch (Exception unused) {
            return 2;
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m80242c() {
        try {
            return C23312c.m80014g("com.tencent.mm");
        } catch (Exception unused) {
            return false;
        }
    }
}
