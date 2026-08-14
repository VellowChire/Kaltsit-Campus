package com.anythink.core.bridge;

import com.anythink.core.api.ATAdConst;
import com.anythink.core.api.ATSDKGlobalSetting;
import com.anythink.core.bridge.C4489a;
import com.anythink.core.bridge.entity.C4494a;
import com.anythink.core.bridge.entity.C4496c;
import com.anythink.core.bridge.entity.C4497d;
import com.anythink.core.bridge.entity.C4498e;
import com.anythink.core.bridge.entity.C4499f;
import com.anythink.core.bridge.entity.C4500g;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p121h.C4652bx;
import com.anythink.core.common.p121h.C4682x;
import com.anythink.core.common.p202v.C5198l;
import com.anythink.core.common.p202v.C5201o;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.bridge.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C4492b {

    /* JADX INFO: renamed from: a */
    public static final String f10575a = "lphl";

    /* JADX INFO: renamed from: b */
    public static final String f10576b = "pdf";

    /* JADX INFO: renamed from: c */
    public static final String f10577c = "zlilbqdph";

    /* JADX INFO: renamed from: d */
    public static final String f10578d = "lpvl";

    /* JADX INFO: renamed from: a */
    private static void m7544a(Map<String, Object> map, C4652bx c4652bx, C4682x c4682x, JSONObject jSONObject) {
        try {
            map.put(C4489a.a.f10529d, jSONObject);
            C4569s c4569sM8182b = C4569s.m8182b();
            C4498e c4498e = new C4498e();
            C4500g c4500g = new C4500g(c4682x);
            C4499f c4499f = new C4499f();
            C4496c c4496c = new C4496c();
            if (c4652bx != null && c4652bx.m9612Y() != null) {
                c4496c = c4652bx.m9612Y().m8885z();
            }
            c4498e.m7567a(c4500g);
            c4498e.m7566a(c4499f);
            c4498e.m7565a(c4496c);
            map.put(C4489a.a.f10528c, C4493c.m7545a(c4498e));
            C4497d c4497d = new C4497d();
            c4497d.m7558e(C5198l.m14542i());
            c4497d.m7555b(C5198l.m14496H());
            map.put(C4489a.a.f10526a, C4493c.m7545a(c4497d));
            C4494a c4494a = new C4494a();
            c4494a.m7550a();
            c4494a.m7551a(C5201o.m14605a());
            c4494a.m7552b(C4569s.m8182b().m8334p());
            c4494a.m7553c(C4569s.m8182b().m8337q());
            map.put(C4489a.a.f10527b, C4493c.m7545a(c4494a));
            Object objM8241S = c4569sM8182b.m8241S();
            if (objM8241S != null) {
                map.put(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.ADX_USER_DEVICE_INFO, objM8241S);
            }
            String[] strArrM8316f = c4569sM8182b.m8316f();
            if (strArrM8316f != null && strArrM8316f.length > 0) {
                map.put(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.ADX_DENNY_DEVICE_INFO, strArrM8316f);
            }
            map.put(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.ADX_APP_ID, c4569sM8182b.m8334p());
            map.put(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.ADX_APP_KEY, c4569sM8182b.m8337q());
            map.put(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.ADX_PLACEMENT_ID, c4682x.f13642a);
            map.put(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.ADX_SYSTEM_DEV_FRAMEWORK_TYPE, C5198l.m14550l());
            Object objM8342t = c4569sM8182b.m8342t();
            if (objM8342t != null) {
                map.put(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.ADX_LOCATION, objM8342t);
            }
            map.put(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.ADX_WX_INSTALL_STATUS, Boolean.valueOf(c4569sM8182b.m8341s()));
            map.put(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.ADX_DELAY_INSPECT_TIME, Long.valueOf(ATSDKGlobalSetting.mDelayInspectTime));
            map.put(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.ADX_INSPECT_INTERVAL, Long.valueOf(ATSDKGlobalSetting.mInspectInterval));
            map.put(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.ADX_ENABLE_GET_RUNNING_APP_PROCESSES, Boolean.valueOf(!ATSDKGlobalSetting.isDenyApi_getRunningAppProcesses()));
            map.put(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.ADX_ENABLE_GET_DEVICE_INFO_IN_BG, Boolean.valueOf(ATSDKGlobalSetting.enableGetDeviceInfoInBg));
            map.put(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.ADX_EXCLUDE_PKG_LIST, C4569s.m8182b().m8324k());
        } catch (Throwable unused) {
        }
    }
}
