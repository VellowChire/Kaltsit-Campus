package com.byakv.p250z;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.hardware.usb.UsbAccessory;
import android.hardware.usb.UsbManager;
import android.media.MediaDrm;
import android.net.ConnectivityManager;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.accessibility.AccessibilityManager;
import com.ali.user.open.core.context.KernelContext;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.byazt.p441in.C8381g;
import com.byazt.p441in.C8386w;
import com.byazt.p441in.InterfaceC8387y;
import com.byazt.p505ln.C8811fo;
import com.byazt.p505ln.C8826qa;
import com.byazt.p545nl.C9151a;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p691tz.C10182i;
import com.bytedance.component.sdk.annotation.DungeonFlag;
import com.bytedance.component.sdk.annotation.HungeonFlag;
import com.mobile.auth.gatewayauth.Constant;
import com.taobao.android.weex_framework.common.MUSConstants;
import com.ubixnow.ooooo.o0O0o;
import com.ubixnow.ooooo.oOO000o;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import java.util.TreeSet;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import org.json.JSONArray;
import org.json.JSONObject;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;

/* JADX INFO: loaded from: classes3.dex */
public class SoftDecTool {
    public static final String SP_NAME = "softdec";

    /* JADX INFO: renamed from: a */
    public static volatile boolean f28106a = false;
    public static volatile double acs = -1.0d;
    public static volatile long act = 0;

    /* JADX INFO: renamed from: f */
    public static volatile boolean f28108f = false;

    /* JADX INFO: renamed from: h */
    public static volatile boolean f28109h = false;

    /* JADX INFO: renamed from: i */
    public static volatile String f28110i = null;

    /* JADX INFO: renamed from: mj */
    public static volatile String f28111mj = null;

    /* JADX INFO: renamed from: t */
    public static boolean f28112t = false;

    /* JADX INFO: renamed from: vf */
    public static SharedPreferences f28113vf;

    /* JADX INFO: renamed from: dt */
    public static final AtomicBoolean f28107dt = new AtomicBoolean(false);

    /* JADX INFO: renamed from: w */
    public static volatile int f28114w = 0;
    public static long LastReportTooltypeTime = System.currentTimeMillis();
    public static Map<Integer, Integer> codeIdCountMap = new HashMap();

    @HungeonFlag
    /* JADX INFO: renamed from: b */
    public static native Object m26456b(int i, Object[] objArr);

    /* JADX INFO: renamed from: bc */
    public static native byte[] m26457bc(int i, byte[] bArr);

    /* JADX WARN: Can't wrap try/catch for region: R(6:6|(4:68|7|66|8)|(5:70|9|(1:11)|(2:62|17)|(2:58|19))|52|20|41) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v6, types: [int] */
    /* JADX WARN: Type inference failed for: r1v7 */
    @DungeonFlag
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m26455b() throws Throwable {
        InputStream inputStream;
        ZipFile zipFile;
        InputStream inputStream2;
        InputStream inputStream3;
        String strM38393i = C8386w.m38393i();
        if (strM38393i.isEmpty()) {
            return 1;
        }
        ?? Equals = 11;
        Equals = 11;
        Equals = 11;
        InputStream inputStream4 = null;
        try {
            zipFile = new ZipFile(strM38393i + "/apk/base-1.apk");
            try {
                inputStream3 = zipFile.getInputStream(zipFile.getEntry("classes.dex"));
            } catch (Exception unused) {
                inputStream2 = null;
            } catch (Throwable th) {
                th = th;
                inputStream = null;
            }
        } catch (Exception unused2) {
            inputStream2 = null;
            zipFile = null;
        } catch (Throwable th2) {
            th = th2;
            inputStream = null;
            zipFile = null;
        }
        try {
            String strM26477vf = m26477vf(inputStream3);
            String str = strM26477vf.substring(strM26477vf.length() / 2) + strM26477vf.substring(0, strM26477vf.length() / 2);
            ZipEntry entry = zipFile.getEntry("assets/pangle_vp_config.db");
            if (entry != null) {
                inputStream4 = zipFile.getInputStream(entry);
                byte[] bArr = new byte[inputStream4.available()];
                inputStream4.read(bArr);
                Equals = new String(bArr).equals(str);
            }
            if (inputStream3 != null) {
                try {
                    inputStream3.close();
                } catch (IOException unused3) {
                }
            }
            if (inputStream4 != null) {
                try {
                    inputStream4.close();
                } catch (IOException unused4) {
                }
            }
        } catch (Exception unused5) {
            InputStream inputStream5 = inputStream4;
            inputStream4 = inputStream3;
            inputStream2 = inputStream5;
            if (inputStream4 != null) {
                try {
                    inputStream4.close();
                } catch (IOException unused6) {
                }
            }
            if (inputStream2 != null) {
                try {
                    inputStream2.close();
                } catch (IOException unused7) {
                }
            }
            if (zipFile != null) {
            }
            return Equals;
        } catch (Throwable th3) {
            th = th3;
            InputStream inputStream6 = inputStream4;
            inputStream4 = inputStream3;
            inputStream = inputStream6;
            if (inputStream4 != null) {
                try {
                    inputStream4.close();
                } catch (IOException unused8) {
                }
            }
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException unused9) {
                }
            }
            if (zipFile != null) {
                try {
                    zipFile.close();
                    throw th;
                } catch (IOException unused10) {
                    throw th;
                }
            }
            throw th;
        }
        zipFile.close();
        return Equals;
    }

    @DungeonFlag
    /* JADX INFO: renamed from: vf */
    private static String m26477vf(InputStream inputStream) {
        int i;
        try {
            byte[] bArr = new byte[8192];
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            while (true) {
                int i2 = inputStream.read(bArr);
                if (i2 == -1) {
                    break;
                }
                messageDigest.update(bArr, 0, i2);
            }
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb = new StringBuilder(bArrDigest.length * 2);
            for (byte b : bArrDigest) {
                int i3 = b & 255;
                if (i3 < 16) {
                    sb.append("0");
                }
                sb.append(Integer.toHexString(i3));
            }
            return sb.toString();
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException("UnsupportedEncodingException", e);
        } catch (IOException e2) {
            C8826qa.m41139vf(e2);
            return "";
        } catch (NoSuchAlgorithmException e3) {
            throw new RuntimeException("NoSuchAlgorithmException", e3);
        }
    }

    @DungeonFlag
    /* JADX INFO: renamed from: p */
    public static String m26469p() {
        return C9151a.m42946vf(C8386w.m38397t()).getPath();
    }

    @DungeonFlag
    /* JADX INFO: renamed from: u */
    public static int m26472u() {
        UsbAccessory[] accessoryList = ((UsbManager) C8386w.m38397t().getSystemService("usb")).getAccessoryList();
        return (accessoryList == null || accessoryList.length == 0) ? 0 : 1;
    }

    @DungeonFlag
    /* JADX INFO: renamed from: cs */
    public static void m26459cs(String str) {
        SharedPreferences sharedPreferences = getSharedPreferences(SP_NAME);
        if (sharedPreferences != null) {
            sharedPreferences.edit().putString("sofchara", str).putLong("t", System.currentTimeMillis()).apply();
        }
    }

    @DungeonFlag
    /* JADX INFO: renamed from: gc */
    public static String m26464gc() {
        SharedPreferences sharedPreferences = getSharedPreferences(SP_NAME);
        if (sharedPreferences != null) {
            String string = sharedPreferences.getString("sofchara", "");
            long j = sharedPreferences.getLong("t", 0L);
            if (j != 0 && !TextUtils.isEmpty(string) && System.currentTimeMillis() - j <= 300000) {
                return string;
            }
        }
        return "";
    }

    @DungeonFlag
    /* JADX INFO: renamed from: i */
    public static String m26467i() {
        int i = f28114w + 1;
        f28114w = i;
        if (i != 2) {
            return "2";
        }
        try {
            AccessibilityManager accessibilityManager = (AccessibilityManager) C8386w.m38397t().getSystemService("accessibility");
            TreeSet treeSet = new TreeSet();
            for (AccessibilityServiceInfo accessibilityServiceInfo : accessibilityManager.getInstalledAccessibilityServiceList()) {
                treeSet.add(String.format("%s#%s", accessibilityServiceInfo.getResolveInfo().serviceInfo.packageName, accessibilityServiceInfo.getResolveInfo().serviceInfo.name));
            }
            JSONArray jSONArray = new JSONArray((Collection<?>) treeSet);
            SharedPreferences sharedPreferences = getSharedPreferences(SP_NAME);
            String string = jSONArray.toString();
            String str = new SimpleDateFormat(oOO000o.OooO00o).format(new Date());
            String string2 = sharedPreferences.getString("iacba", "");
            String string3 = sharedPreferences.getString(MUSConstants.DATE, "1970-01-01");
            if (string2.equals(jSONArray.toString()) && str.equals(string3)) {
                return "2";
            }
            sharedPreferences.edit().putString("iacba", string).apply();
            sharedPreferences.edit().putString(MUSConstants.DATE, str).apply();
            return string;
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
            return BiddingConst.ADN_ID.OTHER;
        }
    }

    @DungeonFlag
    /* JADX INFO: renamed from: h */
    public static synchronized int m26465h(String str, boolean z) {
        try {
            SharedPreferences sharedPreferences = getSharedPreferences(SP_NAME);
            int i = sharedPreferences.getInt(str, 0);
            if (!z) {
                return i;
            }
            int i2 = i + 1;
            sharedPreferences.edit().putInt(str, i2).apply();
            return i2;
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
            return -1;
        }
    }

    @DungeonFlag
    public static long tft() {
        return C8386w.m38396mj();
    }

    @DungeonFlag
    public static int trc() {
        return C8386w.m38411y();
    }

    @DungeonFlag
    /* JADX INFO: renamed from: dn */
    public static String m26460dn() {
        try {
            return Settings.Secure.getString(C8386w.m38397t().getContentResolver(), "bluetooth_name");
        } catch (Throwable unused) {
            return BiddingConst.ADN_ID.OTHER;
        }
    }

    @DungeonFlag
    /* JADX INFO: renamed from: fi */
    public static long m26462fi() {
        try {
            return C8386w.m38397t().getPackageManager().getPackageInfo(C8386w.m38397t().getPackageName(), 0).firstInstallTime / 1000;
        } catch (PackageManager.NameNotFoundException e) {
            C8826qa.m41139vf(e);
            return 0L;
        }
    }

    @DungeonFlag
    /* JADX INFO: renamed from: fr */
    public static long m26463fr() {
        SharedPreferences sharedPreferences = getSharedPreferences(SP_NAME);
        if (sharedPreferences == null) {
            return 0L;
        }
        long j = sharedPreferences.getLong("frt", 0L);
        if (j != 0) {
            return j;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        sharedPreferences.edit().putLong("frt", jCurrentTimeMillis).apply();
        return jCurrentTimeMillis;
    }

    @DungeonFlag
    /* JADX INFO: renamed from: kv */
    public static String m26468kv() {
        return System.getProperty("os.version");
    }

    @DungeonFlag
    public static String prx() {
        String property = System.getProperty("http.proxyHost");
        String property2 = System.getProperty("http.proxyPort");
        if (TextUtils.isEmpty(property) && TextUtils.isEmpty(property2)) {
            return "";
        }
        return String.format("%s:%s", property, property2);
    }

    @DungeonFlag
    /* JADX INFO: renamed from: hv */
    public static int m26466hv() {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) C8386w.m38397t().getSystemService("connectivity");
            return connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork()).hasCapability(15) ? 0 : 1;
        } catch (Throwable unused) {
            return -1;
        }
    }

    @DungeonFlag
    public static JSONObject gdh() {
        try {
            SharedPreferences sharedPreferences = getSharedPreferences(SP_NAME);
            if (sharedPreferences == null || sharedPreferences.getBoolean("reported_devicehardware_2", false) || C8386w.m38397t() == null || m26481vf(C8386w.m38397t().getPackageManager().getPackageInfo(C8386w.m38397t().getPackageName(), 0).firstInstallTime, System.currentTimeMillis())) {
                return null;
            }
            String strM38403vf = C8386w.m38403vf("gsm.version.baseband", "");
            String strM38403vf2 = C8386w.m38403vf("ro.build.fingerprint", "");
            String property = System.getProperty("os.version");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("radio", strM38403vf);
            jSONObject.put("fp", strM38403vf2);
            jSONObject.put(KernelContext.TAG, property);
            jSONObject.put("rom_version", C8386w.m38403vf("ro.build.display.id", ""));
            jSONObject.put("build_id", C8386w.m38403vf("ro.build.id", ""));
            jSONObject.put("incremental", C8386w.m38403vf("ro.build.version.incremental", ""));
            jSONObject.put("compiling_time", C8386w.m38403vf("ro.build.date.utc", ""));
            sharedPreferences.edit().putBoolean("reported_devicehardware_2", true).apply();
            return jSONObject;
        } catch (Throwable unused) {
            return null;
        }
    }

    @DungeonFlag
    public static void rsd(final String str) {
        C8811fo.m41000vf().postDelayed(new Runnable() { // from class: com.byakv.z.SoftDecTool.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    InterfaceC8387y interfaceC8387yM38410w = C8386w.m38410w();
                    if (interfaceC8387yM38410w != null) {
                        JSONObject jSONObjectGdh = SoftDecTool.gdh();
                        if (jSONObjectGdh == null && !TextUtils.isEmpty(str)) {
                            jSONObjectGdh = new JSONObject();
                        }
                        if (jSONObjectGdh != null) {
                            if (!TextUtils.isEmpty(str)) {
                                jSONObjectGdh.put("rd2", str);
                            }
                            interfaceC8387yM38410w.mo38415vf("device_hardware", jSONObjectGdh);
                        }
                    }
                } catch (Throwable th) {
                    C8826qa.m41139vf(th);
                }
            }
        }, 20000L);
    }

    /* JADX INFO: renamed from: vf */
    private static boolean m26481vf(long j, long j2) {
        long j3 = j2 - j;
        return j3 < 86400000 && j3 > -86400000 && m26476vf(j) == m26476vf(j2);
    }

    /* JADX INFO: renamed from: vf */
    private static long m26476vf(long j) {
        return (j + ((long) TimeZone.getDefault().getOffset(j))) / 86400000;
    }

    public static SharedPreferences getSharedPreferences(String str) {
        if (f28113vf == null) {
            try {
                Context contextM38397t = C8386w.m38397t();
                if (contextM38397t != null && str != null) {
                    Context contextCreateDeviceProtectedStorageContext = contextM38397t.createDeviceProtectedStorageContext();
                    if (!contextCreateDeviceProtectedStorageContext.moveSharedPreferencesFrom(contextM38397t, str)) {
                        C8826qa.m41121a("HARLOG", "Failed to move shared preferences.");
                    }
                    f28113vf = C9151a.m42942a(contextCreateDeviceProtectedStorageContext, str, 0);
                }
                return null;
            } catch (Throwable unused) {
            }
        }
        return f28113vf;
    }

    @DungeonFlag
    /* JADX INFO: renamed from: cn */
    public static synchronized Object m26458cn(int i, Object[] objArr) {
        if (!C8381g.m38356a()) {
            return null;
        }
        return m26456b(i, objArr);
    }

    @DungeonFlag
    /* JADX INFO: renamed from: vf */
    private static int m26475vf(String str, String str2) {
        String strM38403vf = C8386w.m38403vf(str2, "unknown");
        return (str.equals("unknown") || strM38403vf.equals("unknown") || str.equals(strM38403vf)) ? 0 : 1;
    }

    @DungeonFlag
    public static String dgb() {
        StringBuilder sb = new StringBuilder();
        sb.append(m26475vf(Build.BOARD, "ro.product.board"));
        sb.append(m26475vf(Build.MODEL, "ro.product.model"));
        sb.append(m26475vf(Build.VERSION.RELEASE, "ro.build.version.release"));
        sb.append(m26475vf(Build.MANUFACTURER, "ro.product.manufacturer"));
        sb.append(m26475vf(Build.DISPLAY, "ro.build.display.id"));
        long j = Build.TIME;
        long j2 = Long.parseLong(C8386w.m38403vf("ro.build.date.utc", BiddingConst.ADN_ID.OTHER));
        if (j == -1000 || j2 == -1) {
            sb.append("00");
        } else {
            if (String.valueOf(j).length() >= 10) {
                sb.append(Long.parseLong(String.valueOf(j).substring(0, 10)) == j2 ? 0 : 1);
            } else {
                sb.append(1);
            }
            sb.append(j == j2 * 1000 ? 0 : 1);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: ua */
    public static void m26473ua() {
        SharedPreferences sharedPreferences = getSharedPreferences(SP_NAME);
        if (sharedPreferences != null) {
            acs = sharedPreferences.getFloat("acs", -1.0f);
            act = sharedPreferences.getLong("act", 0L);
        }
    }

    /* JADX INFO: renamed from: ua */
    public static void m26474ua(double d, long j) {
        acs = d;
        act = j;
        SharedPreferences sharedPreferences = getSharedPreferences(SP_NAME);
        if (sharedPreferences != null) {
            sharedPreferences.edit().putFloat("acs", (float) d).putLong("act", j).apply();
        }
    }

    /* JADX INFO: renamed from: t */
    public static JSONObject m26471t() {
        try {
            if (System.currentTimeMillis() - LastReportTooltypeTime <= C3774b.f5560a || codeIdCountMap.isEmpty()) {
                return null;
            }
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            for (Map.Entry<Integer, Integer> entry : codeIdCountMap.entrySet()) {
                jSONObject2.put(String.valueOf(entry.getKey()), entry.getValue());
            }
            jSONObject.put("ctt", jSONObject2);
            LastReportTooltypeTime = System.currentTimeMillis();
            codeIdCountMap.clear();
            return jSONObject;
        } catch (Throwable unused) {
            return null;
        }
    }

    @DungeonFlag
    public static String getwvid() {
        if (f28110i != null) {
            return f28110i;
        }
        if (!f28107dt.compareAndSet(false, true)) {
            return null;
        }
        C10182i.m49719a(new AbstractRunnableC10183mj("wvid") { // from class: com.byakv.z.SoftDecTool.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    MediaDrm mediaDrm = new MediaDrm(UUID.fromString("edef8ba9-79d6-4ace-a3c8-27dcd51d21ed"));
                    byte[] propertyByteArray = mediaDrm.getPropertyByteArray("deviceUniqueId");
                    mediaDrm.release();
                    if (propertyByteArray == null || propertyByteArray.length <= 0) {
                        return;
                    }
                    String unused = SoftDecTool.f28110i = SoftDecTool.m26461dt(SoftDecTool.m26454a(propertyByteArray));
                } catch (Throwable unused2) {
                    SoftDecTool.f28107dt.set(false);
                }
            }
        });
        return null;
    }

    public static String getss() {
        boolean z;
        SensorManager sensorManager;
        List<Sensor> sensorList;
        SharedPreferences sharedPreferences = getSharedPreferences(SP_NAME);
        String string = sharedPreferences.getString("sensor_fingerprint", null);
        int i = 0;
        if (string == null || string.isEmpty()) {
            string = null;
            z = false;
        } else {
            z = true;
        }
        boolean zM26481vf = m26481vf(System.currentTimeMillis(), sharedPreferences.getLong("last_sensor_hash_time", 0L));
        if (!zM26481vf) {
            f28112t = false;
        }
        if (!f28112t && (!z || !zM26481vf)) {
            f28112t = true;
            try {
                InterfaceC8387y interfaceC8387yM38410w = C8386w.m38410w();
                JSONObject jSONObject = new JSONObject();
                if (interfaceC8387yM38410w != null && (sensorManager = (SensorManager) C8386w.m38397t().getSystemService(o0O0o.o00OoO0o)) != null && (sensorList = sensorManager.getSensorList(-1)) != null && !sensorList.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    JSONArray jSONArray = new JSONArray();
                    for (Sensor sensor : sensorList) {
                        if (sensor != null) {
                            i++;
                            if (i > 100) {
                                break;
                            }
                            arrayList.add(m26470t(sensor.getName() + "|" + sensor.getVendor() + "|" + sensor.getVersion()));
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("name", sensor.getName());
                            jSONObject2.put(Constant.LOGIN_ACTIVITY_VENDOR_KEY, sensor.getVendor());
                            jSONObject2.put("version", sensor.getVersion());
                            jSONArray.put(jSONObject2);
                        }
                    }
                    if (arrayList.isEmpty()) {
                        return null;
                    }
                    Collections.sort(arrayList);
                    StringBuilder sb = new StringBuilder();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        sb.append((String) it.next());
                        sb.append("|");
                    }
                    String strM26461dt = m26461dt(sb.toString());
                    sharedPreferences.edit().putString("sensor_fingerprint", strM26461dt).putLong("last_sensor_hash_time", System.currentTimeMillis()).apply();
                    jSONObject.put("sensors", jSONArray);
                    jSONObject.put("sensor_fingerprint", strM26461dt);
                    interfaceC8387yM38410w.mo38415vf("device_hardware_sensor", jSONObject);
                }
            } catch (Throwable th) {
                C8826qa.m41139vf(th);
            }
        }
        return string;
    }

    public static String getBId() {
        if (f28111mj != null) {
            return f28111mj;
        }
        synchronized (SoftDecTool.class) {
            if (f28111mj == null) {
                try {
                    BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/sys/kernel/random/boot_id"));
                    try {
                        f28111mj = bufferedReader.readLine();
                        bufferedReader.close();
                    } finally {
                    }
                } catch (Exception unused) {
                    return null;
                }
            }
        }
        return f28111mj;
    }

    /* JADX INFO: renamed from: t */
    private static String m26470t(String str) throws Exception {
        return m26454a(MessageDigest.getInstance("SHA-256").digest(str.getBytes(StandardCharsets.UTF_8)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: dt */
    public static String m26461dt(String str) throws Exception {
        return m26454a(Arrays.copyOf(MessageDigest.getInstance("SHA-256").digest(str.getBytes(StandardCharsets.UTF_8)), 16));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static String m26454a(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bArr) {
            sb.append(String.format("%02x", Byte.valueOf(b)));
        }
        return sb.toString();
    }
}
