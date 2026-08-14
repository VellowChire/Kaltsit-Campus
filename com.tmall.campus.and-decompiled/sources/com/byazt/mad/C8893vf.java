package com.byazt.mad;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import android.text.TextUtils;
import android.util.SparseArray;
import com.byazt.cxp.C7461dt;
import com.byazt.ogx.InterfaceC9287vf;
import com.byazt.p415hn.C8140vf;
import com.byazt.p481ki.C8625vf;
import com.byazt.p505ln.C8811fo;
import com.byazt.p505ln.C8826qa;
import com.byazt.p545nl.PluginConstants;
import com.byazt.p562oh.C9289dt;
import com.byazt.p573ou.C9372w;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9393dt;
import com.byazt.p575oy.C9414td;
import com.byazt.p575oy.C9417w;
import com.byazt.p575oy.C9420y;
import com.byazt.p581pe.C9450mj;
import com.byazt.p581pe.InterfaceC9449i;
import com.byazt.p581pe.InterfaceC9453w;
import com.byazt.p610qo.C9619dt;
import com.byazt.p634rp.InterfaceC9811ju;
import com.byazt.p634rp.InterfaceC9824t;
import com.byazt.p670ta.C10096vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p691tz.C10181g;
import com.byazt.p691tz.C10182i;
import com.byazt.p794yq.C10944h;
import com.byazt.p817zn.C11112ab;
import com.byazt.p817zn.C11122gn;
import com.byazt.p817zn.C11128lg;
import com.byazt.p817zn.C11136po;
import com.byazt.p817zn.DeviceUtils;
import com.byazt.xaa.InterfaceC10641a;
import com.huawei.hms.adapter.internal.CommonCode;
import com.p1274qq.p1275e.ads.nativ.NativeUnifiedADAppInfoImpl;
import com.p1574uc.crashsdk.export.LogType;
import com.taobao.android.weex_ability.modules.WXAPMModule;
import com.taobao.android.weex_framework.common.MUSConfig;
import com.taobao.android.weex_framework.util.AtomString;
import com.ubixnow.ooooo.oO00OOOo;
import java.lang.reflect.Field;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.mad.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 478, 16})
public class C8893vf {

    /* JADX INFO: renamed from: vf */
    public static String f39309vf;

    /* JADX INFO: renamed from: vf */
    public static void m41344vf(Context context) {
        m41337a(context);
    }

    /* JADX INFO: renamed from: a */
    private static void m41337a(final Context context) {
        C9450mj.m45112vf(new InterfaceC9453w() { // from class: com.byazt.mad.vf.1
            @Override // com.byazt.p581pe.InterfaceC9453w
            /* JADX INFO: renamed from: vf */
            public boolean mo41350vf(final Throwable th, final Thread thread) {
                try {
                    C10181g.f45999a.m49700mj(C8140vf.f35374vf);
                    if (!C8893vf.m41338a(th, null)) {
                        return false;
                    }
                    C10182i.m49719a(new AbstractRunnableC10183mj("tt_crash_handle") { // from class: com.byazt.mad.vf.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            C11122gn.m54352vf().m54354vf(thread, th, C8893vf.f39309vf);
                        }
                    });
                    return true;
                } catch (Throwable unused) {
                    return false;
                }
            }

            @Override // com.byazt.p581pe.InterfaceC9453w
            /* JADX INFO: renamed from: vf */
            public boolean mo41349vf() {
                try {
                    return C8893vf.m41338a(null, Looper.getMainLooper().getThread());
                } catch (Throwable unused) {
                    return false;
                }
            }
        });
        boolean z = false;
        boolean z2 = new SecureRandom().nextInt(10) == 0;
        Context applicationContext = context.getApplicationContext();
        InterfaceC9449i interfaceC9449i = new InterfaceC9449i() { // from class: com.byazt.mad.vf.2
            @Override // com.byazt.p581pe.InterfaceC9449i
            /* JADX INFO: renamed from: dt */
            public String mo41352dt() {
                return null;
            }

            @Override // com.byazt.p581pe.InterfaceC9449i
            /* JADX INFO: renamed from: i */
            public Map<String, Integer> mo41353i() {
                return null;
            }

            @Override // com.byazt.p581pe.InterfaceC9449i
            /* JADX INFO: renamed from: w */
            public List<String> mo41357w() {
                return null;
            }

            @Override // com.byazt.p581pe.InterfaceC9449i
            /* JADX INFO: renamed from: vf */
            public Map<String, Object> mo41356vf() {
                InterfaceC9811ju interfaceC9811ju = (InterfaceC9811ju) C9619dt.getService("device_info_new");
                HashMap map = new HashMap();
                String did = ((InterfaceC9824t) C9619dt.getService("embed_applog")).getDid();
                if (TextUtils.isEmpty(did)) {
                    did = C11128lg.m54407vf();
                }
                if (!TextUtils.isEmpty(did)) {
                    map.put("device_id", did);
                }
                map.put("ac", C9372w.m44285t(context));
                map.put(oO00OOOo.OooO0OO, C9417w.m44837vf().m44849w());
                map.put("app_name", C9417w.m44837vf().m44846mj());
                String strM54494fo = C11136po.m54494fo();
                if (!TextUtils.isEmpty(strM54494fo)) {
                    map.put("app_version", strM54494fo);
                }
                String strM54497g = C11136po.m54497g();
                if (!TextUtils.isEmpty(strM54497g)) {
                    map.put("version_code", strM54497g);
                    try {
                        map.put("update_version_code", Integer.valueOf(strM54497g));
                    } catch (Exception e) {
                        map.put("update_version_code", 0);
                        e.getMessage();
                    }
                }
                map.put(NativeUnifiedADAppInfoImpl.Keys.VERSION_NAME, "7.6.1.1");
                map.put("sdk_api_version", C9414td.f41932i);
                map.put("device_platform", "android");
                map.put("os", MUSConfig.ANDROID);
                String deviceModel = interfaceC9811ju.getDeviceModel();
                map.put("device_type", deviceModel);
                map.put("device_mode", deviceModel);
                map.put("rom", interfaceC9811ju.getRomInfo());
                map.put("cpu_abi", Build.CPU_ABI);
                map.put("device_brand", Build.BRAND);
                map.put("channel", C9414td.m44761w());
                map.put("language", Locale.getDefault().getLanguage());
                map.put("os_api", String.valueOf(Build.VERSION.SDK_INT));
                try {
                    String strSubstring = Build.VERSION.RELEASE;
                    if (strSubstring != null && strSubstring.length() > 10) {
                        strSubstring = strSubstring.substring(0, 10);
                    }
                    map.put("os_version", strSubstring);
                } catch (Exception unused) {
                }
                map.put("openudid", DeviceUtils.m54172a());
                map.put("dpi", String.valueOf(interfaceC9811ju.getDisplayDpi()));
                map.put(CommonCode.MapKey.HAS_RESOLUTION, C11112ab.m54234dt(context) + AtomString.ATOM__star_ + C11112ab.m54244i(context));
                return map;
            }

            @Override // com.byazt.p581pe.InterfaceC9449i
            /* JADX INFO: renamed from: a */
            public String mo41351a() {
                String strM54407vf = C11128lg.m54407vf();
                return TextUtils.isEmpty(strM54407vf) ? "0" : strM54407vf;
            }

            @Override // com.byazt.p581pe.InterfaceC9449i
            /* JADX INFO: renamed from: t */
            public String mo41355t() {
                return C9417w.m44837vf().m44844dt();
            }

            @Override // com.byazt.p581pe.InterfaceC9449i
            /* JADX INFO: renamed from: mj */
            public Map<String, Object> mo41354mj() {
                HashMap map = new HashMap();
                String strM44925ot = C9420y.m44864qa().m44925ot();
                if (TextUtils.isEmpty(strM44925ot)) {
                    strM44925ot = String.valueOf(C9417w.m44837vf().m44849w());
                }
                map.put("host_appid", strM44925ot);
                map.put(PluginConstants.KEY_SDK_VERSION, "7.6.1.1");
                map.put(PluginConstants.KEY_PLUGIN_VERSION, "7.6.1.1");
                map.put("channel", C9414td.m44761w());
                map.put("sdk_api_version", C9414td.f41932i);
                try {
                    map.put("device_score", Double.valueOf(Double.parseDouble(C8625vf.m39967vf().m39969vf("DeviceRate", "bytebench_value", strM44925ot))));
                } catch (Throwable unused) {
                }
                return map;
            }
        };
        boolean z3 = (C9390c.m44357a().m52337nx() & 2) == 0;
        if (z2 && (C9390c.m44357a().m52337nx() & 1) == 0) {
            z = true;
        }
        C9450mj.m45109vf(applicationContext, interfaceC9449i, z3, z);
        C8811fo.m41000vf().postDelayed(new Runnable() { // from class: com.byazt.mad.vf.3
            @Override // java.lang.Runnable
            public void run() {
                if (!C9420y.m44864qa().m44899gn()) {
                    C9450mj.m45108vf();
                }
                if (C10096vf.m49110a()) {
                    return;
                }
                boolean zM52324mg = C9390c.m44357a().m52324mg();
                boolean zM41347vf = C8893vf.m41347vf();
                if (zM52324mg && zM41347vf) {
                    C9450mj.m45113vf(new InterfaceC10641a() { // from class: com.byazt.mad.vf.3.1
                    });
                }
            }
        }, 5000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static boolean m41338a(Throwable th, Thread thread) {
        StackTraceElement[] stackTrace;
        String strM41342vf;
        if (C9420y.m44864qa().m44899gn()) {
            return false;
        }
        if (th != null) {
            stackTrace = th.getStackTrace();
        } else {
            stackTrace = thread != null ? thread.getStackTrace() : null;
        }
        if (C9414td.f41929dt >= 7400) {
            SparseArray<Object> sparseArray = new SparseArray<>();
            sparseArray.put(-99999987, 16);
            Class cls = (Class) C9420y.m44864qa().m44907jr().apply(sparseArray);
            if (cls != null) {
                f39309vf = m41342vf(cls);
            }
            strM41342vf = m41342vf(C8893vf.class);
            m41346vf(stackTrace);
        } else {
            strM41342vf = null;
        }
        String string = Arrays.toString(stackTrace);
        boolean zContains = string.contains("com.byazt.lfx") || string.contains("com.byazt.ac") || string.contains("com.bykv.vk") || string.contains("com.byted.csj.ext_impl") || string.contains("com.bytedance.adsdk") || string.contains("com.bytedance.msdk") || string.contains("com.bytedance.sdk.gromore") || string.contains("com.bytedance.sdk.openadsdk.mediation") || string.contains("bykvm") || string.contains("com.byakv") || string.contains("com.byazt");
        if (!zContains && !TextUtils.isEmpty(f39309vf)) {
            zContains = string.contains(f39309vf);
        }
        if (!zContains && !TextUtils.isEmpty(strM41342vf)) {
            zContains = string.contains(strM41342vf);
        }
        if (!zContains) {
            return false;
        }
        Map<String, String> mapM44379a = C9393dt.m44375vf().m44379a();
        if (mapM44379a != null) {
            if (string.contains("com.byazt.fm")) {
                mapM44379a.put("express", "true");
            }
            if (string.contains(InterfaceC9287vf.class.getPackage().getName()) || string.contains("com.bytedance.sdk.openadsdk.live") || string.contains("com.bykv.vk.openvk.live")) {
                mapM44379a.put("live_sdk", "true");
                mapM44379a.put("live_sdk_version", m41341t());
            }
            if (string.contains("com.bytedance.msdk") || string.contains("com.bytedance.sdk.gromore") || string.contains("com.bytedance.sdk.openadsdk.mediation") || string.contains("bykvm")) {
                mapM44379a.put("mediation", "true");
            } else {
                mapM44379a.put("mediation", "false");
            }
            String strM41340i = C9414td.f41934t ? m41340i() : null;
            if (!TextUtils.isEmpty(strM41340i)) {
                mapM44379a.put("second_plugin_version", strM41340i);
            }
            C9450mj.m45115vf(C9393dt.m44375vf().m44379a());
        }
        return true;
    }

    /* JADX INFO: renamed from: vf */
    private static void m41346vf(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr == null || stackTraceElementArr.length == 0) {
            return;
        }
        try {
            Function<SparseArray<Object>, Object> functionM44907jr = C9420y.m44864qa().m44907jr();
            SparseArray<Object> sparseArray = new SparseArray<>();
            sparseArray.put(-99999987, 17);
            String[] strArr = (String[]) functionM44907jr.apply(sparseArray);
            if (strArr != null && strArr.length != 0) {
                Field declaredField = StackTraceElement.class.getDeclaredField("declaringClass");
                declaredField.setAccessible(true);
                for (StackTraceElement stackTraceElement : stackTraceElementArr) {
                    if (stackTraceElement != null) {
                        String className = stackTraceElement.getClassName();
                        if (!TextUtils.isEmpty(className) && !className.startsWith(LogType.JAVA_TYPE) && !className.startsWith("android") && !className.startsWith("org")) {
                            InterfaceC10114vf interfaceC10114vf = (InterfaceC10114vf) Class.forName(className).getAnnotation(InterfaceC10114vf.class);
                            int[] iArrM49241vf = interfaceC10114vf != null ? interfaceC10114vf.m49241vf() : null;
                            if (iArrM49241vf != null) {
                                StringBuilder sb = new StringBuilder();
                                char[] charArray = strArr[strArr.length - 1].toCharArray();
                                for (int i = 0; i < iArrM49241vf.length; i++) {
                                    int i2 = iArrM49241vf[i];
                                    if (i2 < 0 || i2 >= strArr.length) {
                                        C8826qa.m41121a("NpthUtils", "nameIndex error:" + i2 + ", length:" + strArr.length);
                                    } else {
                                        sb.append(m41343vf(charArray, strArr[i2]));
                                        if (i != iArrM49241vf.length - 1) {
                                            sb.append(".");
                                        }
                                    }
                                }
                                declaredField.set(stackTraceElement, sb.toString());
                            }
                        }
                    }
                }
            }
        } catch (Throwable th) {
            C10944h.m53426vf().m53487vf("report", th);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m41347vf() {
        int iIntValue;
        try {
            String strM52344ox = C9390c.m44357a().m52344ox();
            if (!TextUtils.isEmpty(strM52344ox) && strM52344ox.contains(";")) {
                String[] strArrSplit = strM52344ox.split(";");
                if (strArrSplit.length != 2) {
                    return true;
                }
                String str = strArrSplit[0];
                String str2 = strArrSplit[1];
                Long lValueOf = -1L;
                try {
                    lValueOf = Long.valueOf(Long.valueOf(str).longValue() * 60000);
                    iIntValue = Integer.valueOf(str2).intValue();
                } catch (Exception e) {
                    C8826qa.m41123a(WXAPMModule.NAME, "error", e.getMessage());
                    iIntValue = -1;
                }
                if (lValueOf.longValue() >= 0 && iIntValue >= 0 && iIntValue <= 60) {
                    if (lValueOf.longValue() == 0 || iIntValue == 0 || lValueOf.longValue() / ((long) iIntValue) < 5000) {
                        return false;
                    }
                    String strM41335a = m41335a();
                    StringBuilder sb = new StringBuilder();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (TextUtils.isEmpty(strM41335a)) {
                        sb.append(jCurrentTimeMillis);
                        m41345vf(sb.toString());
                        return true;
                    }
                    String[] strArrSplit2 = strM41335a.split(";");
                    int length = strArrSplit2.length;
                    if (length >= iIntValue && length != 0) {
                        boolean z = jCurrentTimeMillis - Long.valueOf(strArrSplit2[0]).longValue() > lValueOf.longValue();
                        int i = length - iIntValue;
                        for (int i2 = i; i2 < length; i2++) {
                            String str3 = strArrSplit2[i2];
                            if (i2 != i && !TextUtils.isEmpty(str3)) {
                                sb.append(str3);
                                sb.append(";");
                            }
                        }
                        sb.append(jCurrentTimeMillis);
                        m41345vf(sb.toString());
                        return z;
                    }
                    for (String str4 : strArrSplit2) {
                        sb.append(str4);
                        sb.append(";");
                    }
                    sb.append(jCurrentTimeMillis);
                    m41345vf(sb.toString());
                    return true;
                }
            }
            return true;
        } catch (Exception e2) {
            C8826qa.m41139vf(e2);
            return true;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m41335a() {
        return C7461dt.m31667vf().m31671a("sp_apm_record", "");
    }

    /* JADX INFO: renamed from: vf */
    public static void m41345vf(String str) {
        C7461dt.m31667vf().m31706vf("sp_apm_record", str);
    }

    /* JADX INFO: renamed from: a */
    private static String m41336a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            Function<SparseArray<Object>, Object> functionM44907jr = C9420y.m44864qa().m44907jr();
            if (functionM44907jr == null) {
                return null;
            }
            Object objApply = functionM44907jr.apply(C9289dt.m43885vf().m43888vf(8).m43890vf(String.class).m43889vf(0, str).m43887a());
            if (objApply instanceof String) {
                return (String) objApply;
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    private static String m41340i() {
        return m41336a("com.byted.pangle");
    }

    /* JADX INFO: renamed from: t */
    public static String m41341t() {
        return m41336a("com.byted.live.lite");
    }

    /* JADX INFO: renamed from: vf */
    private static String m41342vf(Class cls) {
        if (cls == null) {
            return null;
        }
        String name = cls.getPackage().getName();
        if (name.startsWith("com.bytedance.sdk")) {
            return name;
        }
        String[] strArrSplit = name.split("\\.");
        if (strArrSplit.length <= 3) {
            return name;
        }
        return strArrSplit[0] + "." + strArrSplit[1];
    }

    /* JADX INFO: renamed from: vf */
    private static String m41343vf(char[] cArr, String str) {
        if (str == null) {
            return null;
        }
        if (cArr.length == 0) {
            return str;
        }
        char[] charArray = str.toCharArray();
        int length = cArr.length;
        for (int i = 0; i < charArray.length; i++) {
            charArray[i] = (char) (charArray[i] ^ cArr[i % length]);
        }
        return new String(charArray);
    }
}
