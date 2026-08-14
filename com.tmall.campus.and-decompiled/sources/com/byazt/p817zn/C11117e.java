package com.byazt.p817zn;

import android.content.Context;
import android.hardware.usb.UsbAccessory;
import android.hardware.usb.UsbManager;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import android.view.MotionEvent;
import com.byazt.dht.C7509t;
import com.byazt.ens.C7656vf;
import com.byazt.orr.C9359a;
import com.byazt.p271az.C7079gq;
import com.byazt.p331dq.InterfaceC7545vf;
import com.byazt.p481ki.AbstractC8627y;
import com.byazt.p481ki.C8618fo;
import com.byazt.p481ki.C8619g;
import com.byazt.p481ki.InterfaceC8624t;
import com.byazt.p505ln.C8826qa;
import com.byazt.p562oh.C9288a;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9420y;
import com.byazt.p610qo.C9619dt;
import com.byazt.p634rp.InterfaceC9809i;
import com.byazt.p634rp.InterfaceC9811ju;
import com.byazt.p667sy.C10075vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p691tz.C10182i;
import com.byazt.p794yq.C10944h;
import com.byazt.yly.C10935a;
import com.byazt.yly.InterfaceC10936vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import com.bytedance.pangle.provider.ContentProviderManager;
import com.bytedance.sdk.openadsdk.TTFileProvider;
import com.kuaishou.weapon.p887p0.C12995g;
import com.mobile.auth.gatewayauth.Constant;
import com.taobao.accs.common.Constants;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;

/* JADX INFO: renamed from: com.byazt.zn.e */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 104, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_INIT_MTU})
public class C11117e {

    /* JADX INFO: renamed from: a */
    public static int f50970a = 1;

    /* JADX INFO: renamed from: dt */
    public static int f50971dt = 300;

    /* JADX INFO: renamed from: i */
    public static volatile InterfaceC9809i.vf f50972i = null;

    /* JADX INFO: renamed from: t */
    public static int f50973t = 2;

    /* JADX INFO: renamed from: vf */
    public static int f50974vf;

    /* JADX INFO: renamed from: vf */
    public static void m54326vf() {
        m54316fo();
        m54334w();
        if (C9390c.m44357a().m52238da()) {
            m54321mj();
            m54318i();
            m54317g();
            m54320l();
        }
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC9809i m54313a() {
        return (InterfaceC9809i) C9619dt.getService("armor_service");
    }

    /* JADX INFO: renamed from: t */
    public static void m54322t() {
        InterfaceC9809i interfaceC9809iM54313a = m54313a();
        if (interfaceC9809iM54313a != null) {
            interfaceC9809iM54313a.initPglArmorCallApi(new vf());
        }
    }

    /* JADX INFO: renamed from: com.byazt.zn.e$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 104, 675})
    public static class vf implements InterfaceC9809i.a {
        @Override // com.byazt.p634rp.InterfaceC9809i.a
        public void setCryptInitStatus(long j, boolean z) {
            C10944h.m53426vf().m53459vf(10001, j, Boolean.valueOf(z), (String) null);
        }

        @Override // com.byazt.p634rp.InterfaceC9809i.a
        public void reportSoftDecData(String str, JSONObject jSONObject) {
            if (TextUtils.isEmpty(str) || jSONObject == null || jSONObject.length() <= 0) {
                return;
            }
            C11117e.m54331vf(jSONObject.toString(), str);
        }

        @Override // com.byazt.p634rp.InterfaceC9809i.a
        public long getArmorFlags() {
            return C11141t.m54627t();
        }
    }

    /* JADX INFO: renamed from: dt */
    public static JSONArray m54315dt() {
        UsbAccessory[] accessoryList = ((UsbManager) C9390c.getContext().getSystemService("usb")).getAccessoryList();
        JSONArray jSONArray = new JSONArray();
        if (accessoryList != null) {
            for (UsbAccessory usbAccessory : accessoryList) {
                if (usbAccessory != null) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("manufacturer", usbAccessory.getManufacturer());
                        jSONObject.put("model", usbAccessory.getModel());
                        jSONObject.put("desc", usbAccessory.getDescription());
                        jSONObject.put(ContentProviderManager.PROVIDER_URI, usbAccessory.getUri());
                        jSONArray.put(jSONObject);
                    } catch (JSONException e) {
                        C8826qa.m41139vf(e);
                    }
                }
            }
        }
        return jSONArray;
    }

    /* JADX INFO: renamed from: i */
    public static void m54318i() {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArrayM54315dt = m54315dt();
            if (jSONArrayM54315dt.length() > 0) {
                jSONObject.put("usb", jSONArrayM54315dt);
            }
            JSONObject jSONObject2 = new JSONObject();
            int i = TTFileProvider.$r8$clinit;
            ClassLoader classLoader = TTFileProvider.class.getClassLoader();
            if (classLoader != null) {
                jSONObject2.put("loader", classLoader.getClass().getName());
                Class<? super Object> superclass = classLoader.getClass().getSuperclass();
                while (true) {
                    if (superclass == null || superclass.getName().equals("java.lang.Object")) {
                        break;
                    }
                    if (superclass.getName().equals("dalvik.system.BaseDexClassLoader")) {
                        m54330vf(classLoader, superclass, jSONObject2);
                        break;
                    }
                    superclass = superclass.getSuperclass();
                }
            }
            jSONObject.put(Constants.KEY_CONTROL, jSONObject2);
        } catch (Throwable unused) {
        }
        if (jSONObject.length() > 0) {
            m54331vf(jSONObject.toString(), "pangle_check");
        }
    }

    /* JADX INFO: renamed from: vf */
    private static void m54330vf(ClassLoader classLoader, Class<?> cls, JSONObject jSONObject) throws Exception {
        Field declaredField = cls.getDeclaredField("pathList");
        declaredField.setAccessible(true);
        Object obj = declaredField.get(classLoader);
        if (obj != null) {
            Field declaredField2 = obj.getClass().getDeclaredField("dexElements");
            declaredField2.setAccessible(true);
            Object[] objArr = (Object[]) declaredField2.get(obj);
            if (objArr != null) {
                jSONObject.put("size", objArr.length);
                StringBuilder sb = new StringBuilder();
                for (Object obj2 : objArr) {
                    Field declaredField3 = obj2.getClass().getDeclaredField("dexFile");
                    declaredField3.setAccessible(true);
                    Object obj3 = declaredField3.get(obj2);
                    if (obj3 != null && !obj3.toString().startsWith("/data/app")) {
                        sb.append(obj3);
                        sb.append(";");
                    }
                }
                jSONObject.put("dexPathList", sb);
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m54331vf(final String str, final String str2) {
        C10944h.m53426vf().m53441a(new InterfaceC7545vf() { // from class: com.byazt.zn.e.1
            @Override // com.byazt.p331dq.InterfaceC7545vf
            /* JADX INFO: renamed from: vf */
            public InterfaceC10936vf mo27576vf() {
                return C10935a.m53374a().m53397vf(str2).m53378a(str);
            }
        }, str2);
    }

    /* JADX INFO: renamed from: w */
    public static String m54334w() {
        try {
            return m54313a().getSoftChara();
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
            return m54325vf(th);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m54329vf(MotionEvent motionEvent) {
        try {
            m54313a().pglArmorCallApi2c(motionEvent);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    public static String m54324vf(String str, long j, int i, boolean z) {
        try {
            return m54313a().pglArmorCallApi2ccc(str, j, i, z);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m54328vf(long j, int i) {
        try {
            m54313a().pglArmorCallApi2src(j, i);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    public static int m54323vf(String str) {
        int i = f50974vf;
        if (str == null || str.isEmpty()) {
            return f50973t;
        }
        int iIndexOf = str.indexOf("_");
        if (iIndexOf <= 0) {
            return f50973t;
        }
        String strSubstring = str.substring(0, iIndexOf);
        String strSubstring2 = str.substring(iIndexOf + 1);
        int iIndexOf2 = strSubstring2.indexOf("_");
        if (iIndexOf2 <= 0) {
            return f50973t;
        }
        String strSubstring3 = strSubstring2.substring(0, iIndexOf2);
        String strSubstring4 = strSubstring2.substring(iIndexOf2 + 1);
        long jLongValue = Long.valueOf(strSubstring).longValue() - Long.valueOf(strSubstring3).longValue();
        try {
            InterfaceC9809i interfaceC9809iM54313a = m54313a();
            if (interfaceC9809iM54313a != null) {
                if (!interfaceC9809iM54313a.signVerifyMD5withRSA(strSubstring3 + "_" + C11128lg.m54407vf(), strSubstring4)) {
                    return f50973t;
                }
            }
            if (Math.abs(jLongValue) > f50971dt) {
                i = f50970a;
            }
            return i;
        } catch (Throwable unused) {
            return f50974vf;
        }
    }

    /* JADX INFO: renamed from: mj */
    public static void m54321mj() {
        String[] strArrM52273gd = C9390c.m44357a().m52273gd();
        if (strArrM52273gd == null || strArrM52273gd.length <= 0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : strArrM52273gd) {
            try {
                Class.forName(str);
                arrayList.add(str);
            } catch (ClassNotFoundException unused) {
            }
        }
        if (arrayList.size() > 0) {
            m54332vf(arrayList);
        }
    }

    /* JADX INFO: renamed from: y */
    public static boolean m54335y() {
        String strM52393tn = C9390c.m44357a().m52393tn();
        try {
            InterfaceC9809i interfaceC9809iM54313a = m54313a();
            if (interfaceC9809iM54313a != null) {
                return interfaceC9809iM54313a.detectHostLocalIp(strM52393tn);
            }
            return false;
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
            return false;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static String m54325vf(Throwable th) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("stts", 3);
            jSONObject.put("exception:", th.toString());
            jSONObject.put("stacktrace:", Arrays.toString(th.getStackTrace()));
            jSONObject.put("cause:", String.valueOf(th.getCause()));
            return Base64.encodeToString(jSONObject.toString().getBytes("UTF-8"), 0);
        } catch (Throwable th2) {
            C8826qa.m41139vf(th2);
            return "eyJzdHRzIjozfQ==";
        }
    }

    /* JADX INFO: renamed from: vf */
    private static void m54332vf(final List<String> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        C10944h.m53426vf().m53441a(new InterfaceC7545vf() { // from class: com.byazt.zn.e.2
            @Override // com.byazt.p331dq.InterfaceC7545vf
            /* JADX INFO: renamed from: vf */
            public InterfaceC10936vf mo27576vf() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("clz", list.toString());
                return C10935a.m53374a().m53397vf("pangle_clz_found").m53378a(jSONObject.toString());
            }
        }, "pangle_clz_found");
    }

    /* JADX INFO: renamed from: g */
    public static void m54317g() {
        C10944h.m53426vf().m53441a(new InterfaceC7545vf() { // from class: com.byazt.zn.e.3
            @Override // com.byazt.p331dq.InterfaceC7545vf
            /* JADX INFO: renamed from: vf */
            public InterfaceC10936vf mo27576vf() throws Exception {
                JSONObject jSONObject = new JSONObject();
                InterfaceC9809i interfaceC9809iM54313a = C11117e.m54313a();
                jSONObject.put("board", Build.BOARD + "#" + interfaceC9809iM54313a.pglArmorCallApi2getProperty("ro.product.board", "unknown"));
                jSONObject.put("model", Build.MODEL + "#" + interfaceC9809iM54313a.pglArmorCallApi2getProperty("ro.product.model", "unknown"));
                jSONObject.put("os_version", Build.VERSION.RELEASE + "#" + interfaceC9809iM54313a.pglArmorCallApi2getProperty("ro.build.version.release", "unknown"));
                jSONObject.put(Constant.LOGIN_ACTIVITY_VENDOR_KEY, Build.MANUFACTURER + "#" + interfaceC9809iM54313a.pglArmorCallApi2getProperty("ro.product.manufacturer", "unknown"));
                jSONObject.put("rom_version", Build.DISPLAY + "#" + interfaceC9809iM54313a.pglArmorCallApi2getProperty("ro.build.display.id", "unknown"));
                jSONObject.put("compiling_time", Build.TIME + "#" + (Long.parseLong(interfaceC9809iM54313a.pglArmorCallApi2getProperty("ro.build.date.utc", BiddingConst.ADN_ID.OTHER)) * 1000));
                return C10935a.m53374a().m53397vf("pangle_build_pick").m53378a(jSONObject.toString());
            }
        }, "pangle_build_pick");
    }

    /* JADX INFO: renamed from: vf */
    public static void m54333vf(final JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        C10944h.m53426vf().m53441a(new InterfaceC7545vf() { // from class: com.byazt.zn.e.4
            @Override // com.byazt.p331dq.InterfaceC7545vf
            /* JADX INFO: renamed from: vf */
            public InterfaceC10936vf mo27576vf() throws Exception {
                return C10935a.m53374a().m53397vf("har_automatic").m53378a(jSONObject.toString());
            }
        }, "har_automatic");
    }

    /* JADX INFO: renamed from: a */
    public static void m54314a(JSONObject jSONObject) {
        InterfaceC8624t interfaceC8624t;
        if (jSONObject == null || C9390c.m44359vf(10003) == null || (interfaceC8624t = (InterfaceC8624t) C9619dt.getService("pitaya")) == null || !interfaceC8624t.isPitayaInitSuccess()) {
            return;
        }
        interfaceC8624t.isPitayaEnvAvailable();
        interfaceC8624t.runTask("antispam_handhold", jSONObject, new AbstractC8627y() { // from class: com.byazt.zn.e.5
            @Override // com.byazt.p481ki.AbstractC8627y
            /* JADX INFO: renamed from: vf */
            public PluginValueSet mo31226vf(int i, C8619g c8619g) {
                C9288a c9288aM39945t = c8619g.m39945t();
                if (c9288aM39945t == null) {
                    return null;
                }
                PluginValueSet pluginValueSetM43882dt = c9288aM39945t.m43882dt();
                if (!c9288aM39945t.m43884vf() || pluginValueSetM43882dt == null) {
                    return null;
                }
                JSONObject jSONObjectM39941vf = C8618fo.m39941vf(pluginValueSetM43882dt, 2);
                if (jSONObjectM39941vf != null) {
                    try {
                        JSONArray jSONArray = jSONObjectM39941vf.getJSONArray("probability");
                        InterfaceC9809i interfaceC9809iM54313a = C11117e.m54313a();
                        if (jSONArray.length() == 1 && interfaceC9809iM54313a != null) {
                            interfaceC9809iM54313a.softDecTool2ua(jSONArray.optDouble(0), System.currentTimeMillis());
                        }
                    } catch (JSONException unused) {
                    }
                }
                return pluginValueSetM43882dt;
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public static void m54327vf(int i, final int i2) {
        final InterfaceC9809i interfaceC9809iM54313a = m54313a();
        if (interfaceC9809iM54313a == null || interfaceC9809iM54313a.getArmorContext() == null || !C9420y.m44864qa().m44888dt() || !interfaceC9809iM54313a.enableSetHARSensorCallBack(i)) {
            return;
        }
        if (f50972i == null) {
            f50972i = new InterfaceC9809i.vf() { // from class: com.byazt.zn.e.6
                @Override // com.byazt.p634rp.InterfaceC9809i.vf
                public void reportSensorData(JSONObject jSONObject) {
                    if (jSONObject != null) {
                        try {
                            jSONObject.put("scene", i2);
                        } catch (JSONException unused) {
                        }
                        C11117e.m54314a(jSONObject);
                        C11117e.m54333vf(jSONObject);
                    }
                }
            };
            interfaceC9809iM54313a.setHARSensorCallBack(f50972i);
        }
        C10182i.m49719a(new AbstractRunnableC10183mj("har") { // from class: com.byazt.zn.e.7
            @Override // java.lang.Runnable
            public void run() {
                interfaceC9809iM54313a.registerHarSensors();
            }
        });
    }

    /* JADX INFO: renamed from: fo */
    public static String m54316fo() {
        C7079gq c7079gqM54336z = m54336z();
        C10075vf.m49046vf().m49048vf(c7079gqM54336z);
        if (c7079gqM54336z != null) {
            String string = c7079gqM54336z.toString();
            if (!TextUtils.isEmpty(string)) {
                return string;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: z */
    public static C7079gq m54336z() {
        try {
            if (!C9390c.m44357a().m52367rd()) {
                return null;
            }
            C7079gq c7079gqM33236vf = C7656vf.m33231vf(C9390c.getContext()).m33236vf();
            if (c7079gqM33236vf != null) {
                return c7079gqM33236vf;
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: l */
    public static void m54320l() {
        Context context = C9390c.getContext();
        if (context != null) {
            JSONObject jSONObject = new JSONObject();
            C7509t c7509tM32113vf = C7509t.m32113vf(context);
            try {
                jSONObject.put("access_perm", C9359a.m44236vf(context, C12995g.f54641b));
                jSONObject.put("change_perm", C9359a.m44236vf(context, "android.permission.CHANGE_NETWORK_STATE"));
                jSONObject.put("sim", ((InterfaceC9811ju) C9619dt.getService("device_info_new")).getSimOperatorCode());
                jSONObject.put("network", c7509tM32113vf.m32117vf());
                m54331vf(jSONObject.toString(), "uaid_info");
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: ju */
    public static String m54319ju() {
        InterfaceC9809i interfaceC9809iM54313a = m54313a();
        return interfaceC9809iM54313a != null ? interfaceC9809iM54313a.getArchEnv() : "";
    }
}
