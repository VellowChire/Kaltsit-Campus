package com.byazt.mad;

import android.content.Context;
import android.os.Environment;
import android.text.TextUtils;
import com.byazt.cxp.C7464vf;
import com.byazt.p350em.InterfaceC7653vf;
import com.byazt.p364fe.C7763dt;
import com.byazt.p505ln.C8821mj;
import com.byazt.p505ln.C8826qa;
import com.byazt.p505ln.C8832w;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9414td;
import com.byazt.p610qo.C9619dt;
import com.byazt.p634rp.InterfaceC9811ju;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p763xd.C10670t;
import com.byazt.p817zn.C11125jq;
import com.byazt.p817zn.DeviceUtils;
import com.kuaishou.weapon.p887p0.C12995g;
import com.meishu.sdk.core.view.DownloadView;
import com.ubixnow.ooooo.o0O0o;
import java.io.File;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.mad.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 478, 63})
public class C8890a {

    /* JADX INFO: renamed from: vf */
    public static String f39301vf;

    /* JADX INFO: renamed from: vf */
    public static void m41316vf(JSONObject jSONObject) {
        if (C9414td.f41937y.equals(DownloadView.CLICK_DOWNLOAD_INFO_TYPE_PRIVACY)) {
            return;
        }
        try {
            InterfaceC7653vf location = ((InterfaceC9811ju) C9619dt.getService("device_info_new")).getLocation(!C7464vf.m31825a());
            float longitude = 0.0f;
            float latitude = location == null ? 0.0f : location.getLatitude();
            if (location != null) {
                longitude = location.getLongitude();
            }
            jSONObject.put("latitude", latitude);
            jSONObject.put("longitude", longitude);
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m41314vf(C7763dt c7763dt, List<String> list) {
        if (C9414td.f41937y.equals(DownloadView.CLICK_DOWNLOAD_INFO_TYPE_PRIVACY) || !c7763dt.isCanUseLocation()) {
            return;
        }
        list.add(C12995g.f54647h);
        list.add(C12995g.f54646g);
    }

    /* JADX INFO: renamed from: a */
    public static void m41308a(JSONObject jSONObject) {
        InterfaceC7653vf location;
        if (C9414td.f41937y.equals(DownloadView.CLICK_DOWNLOAD_INFO_TYPE_PRIVACY) || (location = ((InterfaceC9811ju) C9619dt.getService("device_info_new")).getLocation(!C7464vf.m31825a())) == null) {
            return;
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("latitude", location.getLatitude());
            jSONObject2.put("longitude", location.getLongitude());
            jSONObject.put("geo", jSONObject2);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: t */
    public static void m41310t(JSONObject jSONObject) {
        try {
            if (C9414td.f41937y.equals(DownloadView.CLICK_DOWNLOAD_INFO_TYPE_PRIVACY)) {
                jSONObject.put("imei_md5", m41306a());
            } else {
                jSONObject.put("imei", DeviceUtils.m54189vf((Boolean) null));
            }
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m41306a() {
        if (TextUtils.isEmpty(f39301vf)) {
            String strM54189vf = DeviceUtils.m54189vf((Boolean) null);
            if (!TextUtils.isEmpty(strM54189vf)) {
                f39301vf = C8832w.m41168a(strM54189vf);
            }
        }
        return f39301vf;
    }

    /* JADX INFO: renamed from: vf */
    public static void m41313vf(Context context, JSONObject jSONObject) {
        try {
            if (C9414td.f41937y.equals(DownloadView.CLICK_DOWNLOAD_INFO_TYPE_PRIVACY)) {
                jSONObject.put("udid_md5", m41306a());
                return;
            }
            InterfaceC9811ju interfaceC9811ju = (InterfaceC9811ju) C9619dt.getService("device_info_new");
            jSONObject.put("udid", DeviceUtils.m54189vf((Boolean) null));
            jSONObject.put("mc", interfaceC9811ju.getMacAddress(null));
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m41307a(Context context, JSONObject jSONObject) {
        if (C9414td.f41937y.equals(DownloadView.CLICK_DOWNLOAD_INFO_TYPE_PRIVACY)) {
            return;
        }
        try {
            JSONArray jSONArrayM54396vf = C11125jq.m54396vf(context);
            if (jSONArrayM54396vf != null) {
                jSONObject.put(o0O0o.o00Oo0O0, jSONArrayM54396vf);
            }
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m41311vf() {
        if (C9414td.f41937y.equals(DownloadView.CLICK_DOWNLOAD_INFO_TYPE_PRIVACY)) {
            return;
        }
        ((InterfaceC9811ju) C9619dt.getService("device_info_new")).getLocation(!C7464vf.m31825a());
    }

    /* JADX INFO: renamed from: vf */
    public static void m41315vf(String str) {
        if (C9414td.f41937y.equals(DownloadView.CLICK_DOWNLOAD_INFO_TYPE_PRIVACY)) {
            return;
        }
        C10670t.m52128a().m52138vf(str);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m41309a(String str) {
        if (C9414td.f41937y.equals(DownloadView.CLICK_DOWNLOAD_INFO_TYPE_PRIVACY)) {
            return false;
        }
        return C11125jq.m54398vf(str);
    }

    /* JADX INFO: renamed from: vf */
    public static void m41312vf(Context context) {
        if (C9414td.f41937y.equals(DownloadView.CLICK_DOWNLOAD_INFO_TYPE_PRIVACY) || (C9390c.m44357a().m52337nx() & 8) != 0) {
            return;
        }
        C8893vf.m41344vf(context);
    }

    /* JADX INFO: renamed from: a */
    public static File m41305a(Context context) {
        if (C9414td.f41937y.equals(DownloadView.CLICK_DOWNLOAD_INFO_TYPE_PRIVACY)) {
            return C8821mj.m41058vf(context, "Download/Pangolin", false, null);
        }
        return C8821mj.m41058vf(context, Environment.DIRECTORY_DOWNLOADS, false, null);
    }
}
