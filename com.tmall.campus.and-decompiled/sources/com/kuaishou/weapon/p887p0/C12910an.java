package com.kuaishou.weapon.p887p0;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.database.sqlite.SQLiteDatabase;
import android.hardware.Camera;
import android.location.Location;
import android.media.MediaPlayer;
import android.media.MediaRecorder;
import android.net.Uri;
import android.net.wifi.WifiInfo;
import android.os.Build;
import android.os.Process;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.p1574uc.webview.export.media.CommandID;
import com.taobao.android.dinamicx.eventchain.DXAtomicFTData;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.net.HttpURLConnection;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import javax.crypto.Cipher;
import org.json.JSONArray;
import org.json.JSONObject;
import p1609qm.p1610qm.p1611qm.C25842a;

/* JADX INFO: renamed from: com.kuaishou.weapon.p0.an */
/* JADX INFO: loaded from: classes5.dex */
public class C12910an {

    /* JADX INFO: renamed from: a */
    public static final String f54220a = "de.robv.android.xposed.XposedHelpers";

    /* JADX INFO: renamed from: b */
    public static final String f54221b = "de.robv.android.xposed.XposedBridge";

    /* JADX INFO: renamed from: c */
    public static final String f54222c = "com.elderdrivers.riru.edxp.config.EdXpConfigGlobal";

    /* JADX WARN: Can't wrap try/catch for region: R(11:0|2|(2:46|3)|(7:44|4|(3:6|(2:13|53)(1:52)|51)(1:48)|40|24|33|(1:35)(1:36))|14|(4:17|(3:55|19|60)(3:54|20|(3:56|22|59)(1:58))|57|15)|40|24|33|(0)(0)|(1:(0))) */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0096 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0097 A[RETURN] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Set<String> m58125a() throws Throwable {
        BufferedReader bufferedReader;
        HashSet<String> hashSet;
        HashSet hashSet2 = new HashSet();
        BufferedReader bufferedReader2 = null;
        try {
            hashSet = new HashSet();
            bufferedReader = new BufferedReader(new FileReader("/proc/" + Process.myPid() + "/maps"));
        } catch (Exception unused) {
            bufferedReader = null;
        } catch (Throwable th) {
            th = th;
        }
        while (true) {
            try {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                if (line.endsWith(".so") || line.endsWith(".jar")) {
                    hashSet.add(line.substring(line.lastIndexOf(TextNode.PADDING_TEXT) + 1));
                }
            } catch (Exception unused2) {
                if (bufferedReader != null) {
                }
                if (hashSet2.size() > 0) {
                }
            } catch (Throwable th2) {
                th = th2;
                bufferedReader2 = bufferedReader;
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                    } catch (Exception unused3) {
                    }
                }
                throw th;
            }
            bufferedReader.close();
            if (hashSet2.size() > 0) {
                return hashSet2;
            }
            return null;
        }
        bufferedReader.close();
        for (String str : hashSet) {
            if (str.contains("com.saurik.substrate")) {
                hashSet2.add(str);
            } else if (str.contains("XposedBridge.jar")) {
                hashSet2.add(str);
            }
        }
        bufferedReader.close();
        if (hashSet2.size() > 0) {
        }
    }

    /* JADX INFO: renamed from: b */
    public Set<String> m58128b() {
        Set setKeySet;
        try {
            Class<?> clsLoadClass = ClassLoader.getSystemClassLoader().loadClass(f54221b);
            if (clsLoadClass == null) {
                return null;
            }
            Field declaredField = clsLoadClass.getDeclaredField("sHookedMethodCallbacks");
            declaredField.setAccessible(true);
            Map map = (Map) declaredField.get(clsLoadClass);
            if (map == null || (setKeySet = map.keySet()) == null || setKeySet.size() <= 0) {
                return null;
            }
            return m58126a(setKeySet);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public Set<String> m58130c() {
        Set setKeySet;
        try {
            Class<?> clsLoadClass = ClassLoader.getSystemClassLoader().loadClass(f54220a);
            if (clsLoadClass == null) {
                return null;
            }
            Field declaredField = clsLoadClass.getDeclaredField("methodCache");
            declaredField.setAccessible(true);
            Map map = (Map) declaredField.get(clsLoadClass);
            if (map == null || (setKeySet = map.keySet()) == null || setKeySet.size() <= 0) {
                return null;
            }
            return m58126a(setKeySet);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public Set m58126a(Set set) {
        HashSet hashSet = new HashSet();
        for (Object obj : set) {
            if (obj instanceof String) {
                if (obj != null) {
                    String str = (String) obj;
                    if (str.startsWith("android.app.ResourcesManager#") || str.startsWith("android.view.LayoutInflater#")) {
                    }
                }
                hashSet.add(obj);
            } else if (obj instanceof Method) {
                hashSet.add(((Method) obj).getName());
            }
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: d */
    public JSONObject m58131d() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("0", m58127a(TelephonyManager.class, "getDeviceId", new Class[0]) ? 1 : 0);
            jSONObject.put("1", m58127a(TelephonyManager.class, "getSubscriberId", new Class[0]) ? 1 : 0);
            jSONObject.put("2", m58127a(TelephonyManager.class, "getSimSerialNumber", new Class[0]) ? 1 : 0);
            jSONObject.put("3", m58127a(Location.class, "getLatitude", new Class[0]) ? 1 : 0);
            jSONObject.put("4", m58127a(Location.class, "getLongitude", new Class[0]) ? 1 : 0);
            jSONObject.put("5", m58127a(Build.class, "getSerial", new Class[0]) ? 1 : 0);
            jSONObject.put("6", m58127a(WifiInfo.class, "getMacAddress", new Class[0]) ? 1 : 0);
            jSONObject.put("7", m58127a(WifiInfo.class, "getBSSID", new Class[0]) ? 1 : 0);
            jSONObject.put("8", m58127a(WifiInfo.class, "getRssi", new Class[0]) ? 1 : 0);
            jSONObject.put("9", m58127a(Class.class, "forName", String.class) ? 1 : 0);
            jSONObject.put("10", m58127a(ActivityManager.class, "getRunningServices", Integer.TYPE) ? 1 : 0);
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public JSONObject m58132e() {
        try {
            JSONObject jSONObject = new JSONObject();
            boolean zM58127a = m58127a(MediaRecorder.class, "setOutputFile", String.class);
            if (zM58127a) {
                jSONObject.put("0", zM58127a ? 1 : 0);
            }
            boolean zM58127a2 = m58127a(Camera.class, "takePicture", Camera.ShutterCallback.class, Camera.PictureCallback.class, Camera.PictureCallback.class);
            if (zM58127a2) {
                jSONObject.put("1", zM58127a2 ? 1 : 0);
            }
            boolean zM58127a3 = m58127a(MediaPlayer.class, CommandID.setDataSource, Context.class, Uri.class);
            if (zM58127a3) {
                jSONObject.put("2", zM58127a3 ? 1 : 0);
            }
            if (jSONObject.length() > 0) {
                return jSONObject;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: f */
    public JSONObject m58133f() {
        JSONObject jSONObject;
        boolean z;
        boolean zM58127a;
        try {
            jSONObject = new JSONObject();
            z = true;
            boolean zM58127a2 = m58127a(Cipher.class, "doFinal", byte[].class);
            jSONObject.put("0", zM58127a2 ? 1 : 0);
            boolean zM58127a3 = m58127a(SecureRandom.class, "setSeed", byte[].class);
            jSONObject.put("1", zM58127a3 ? 1 : 0);
            if (zM58127a3) {
                zM58127a2 = true;
            }
            boolean zM58127a4 = m58127a(MessageDigest.class, C25842a.f78984d, byte[].class);
            jSONObject.put("2", zM58127a4 ? 1 : 0);
            if (zM58127a4) {
                zM58127a2 = true;
            }
            boolean zM58127a5 = m58127a(MessageDigest.class, "getInstance", String.class);
            jSONObject.put("3", zM58127a5 ? 1 : 0);
            if (zM58127a5) {
                zM58127a2 = true;
            }
            boolean zM58127a6 = m58127a(Uri.class, AtomString.ATOM_EXT_parse, String.class);
            jSONObject.put("4", zM58127a6 ? 1 : 0);
            if (zM58127a6) {
                zM58127a2 = true;
            }
            boolean zM58127a7 = m58127a(SQLiteDatabase.class, "execSQL", String.class);
            jSONObject.put("5", zM58127a7 ? 1 : 0);
            if (!zM58127a7) {
                z = zM58127a2;
            }
            zM58127a = m58127a(Activity.class, DXAtomicFTData.FT_ACTION_FINISH, new Class[0]);
            jSONObject.put("6", zM58127a ? 1 : 0);
        } catch (Exception unused) {
        }
        if (zM58127a || z) {
            return jSONObject;
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public JSONObject m58129b(Set set) {
        try {
            JSONObject jSONObject = new JSONObject();
            if (ClassLoader.getSystemClassLoader() != null && set.size() > 0) {
                jSONObject.put("0", m58122a(Class.class, "forName", set) ? 1 : 0);
                jSONObject.put("1", m58122a(ClassLoader.class, "loadClass", set) ? 1 : 0);
                jSONObject.put("2", m58122a(Throwable.class, "getStackTrace", set) ? 1 : 0);
                jSONObject.put("3", m58122a(PackageManager.class, C12950c.m58374b("Z2V0SW5zdGFsbGVkUGFja2FnZXM=", 2), set) ? 1 : 0);
                jSONObject.put("4", m58122a(PackageManager.class, C12950c.m58374b("Z2V0SW5zdGFsbGVkQXBwbGljYXRpb25z", 2), set) ? 1 : 0);
                jSONObject.put("5", m58122a(ActivityManager.class, "getRunningServices", set) ? 1 : 0);
                jSONObject.put("6", m58122a(JSONObject.class, AtomString.ATOM_toString, set) ? 1 : 0);
            }
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public int m58124a(Context context, int i, Set set) {
        boolean zM58121a;
        try {
            if (ClassLoader.getSystemClassLoader() != null) {
                switch (i) {
                    case 13:
                        zM58121a = m58121a(context, "getDeviceId", set);
                        break;
                    case 14:
                        zM58121a = m58121a(context, "getSubscriberId", set);
                        break;
                    case 15:
                        zM58121a = m58121a(context, "getSimSerialNumber", set);
                        break;
                    case 16:
                        zM58121a = m58122a(Settings.Secure.class, "getString", set);
                        break;
                    case 17:
                        zM58121a = m58122a(StringBuilder.class, AtomString.ATOM_toString, set);
                        break;
                    case 18:
                        zM58121a = m58122a(Method.class, "invoke", set);
                        break;
                    case 19:
                        zM58121a = m58122a(WifiInfo.class, "getMacAddress", set);
                        break;
                    case 20:
                        zM58121a = m58122a(WifiInfo.class, "getSSID", set);
                        break;
                    case 21:
                        zM58121a = m58122a(WifiInfo.class, "getBSSID", set);
                        break;
                }
                if (zM58121a) {
                    return 1;
                }
            }
        } catch (Exception unused) {
        }
        return 0;
    }

    /* JADX INFO: renamed from: a */
    private boolean m58122a(Class cls, String str, Set set) {
        if (str != null) {
            try {
                if (set.size() > 0 && set.toString().contains(str)) {
                    if (set.toString().contains(cls.getName())) {
                        return true;
                    }
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private boolean m58121a(Context context, String str, Set set) {
        TelephonyManager telephonyManager;
        try {
            if (set.size() > 0 && (telephonyManager = (TelephonyManager) context.getSystemService("phone")) != null) {
                return m58122a(telephonyManager.getClass(), str, set);
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m58127a(Class cls, String str, Class<?>... clsArr) {
        try {
            return m58123a(C12929bf.m58213a((Class<?>) cls, str, clsArr));
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m58123a(Method method) {
        return method != null && Modifier.isNative(method.getModifiers());
    }

    /* JADX INFO: renamed from: g */
    public JSONObject m58134g() {
        JSONObject jSONObject;
        try {
            jSONObject = new JSONObject();
            boolean zM58127a = m58127a(JSONObject.class, AtomString.ATOM_toString, new Class[0]);
            if (zM58127a) {
                jSONObject.put("0", zM58127a ? 1 : 0);
            }
            boolean zM58127a2 = m58127a(TextUtils.class, "isEmpty", CharSequence.class);
            if (zM58127a2) {
                jSONObject.put("1", zM58127a2 ? 1 : 0);
            }
            boolean zM58127a3 = m58127a(JSONArray.class, AtomString.ATOM_toString, new Class[0]);
            if (zM58127a3) {
                jSONObject.put("2", zM58127a3 ? 1 : 0);
            }
            boolean zM58127a4 = m58127a(Cipher.class, "doFinal", byte[].class);
            if (zM58127a4) {
                jSONObject.put("3", zM58127a4 ? 1 : 0);
            }
            boolean zM58127a5 = m58127a(ByteArrayOutputStream.class, "toByteArray", new Class[0]);
            if (zM58127a5) {
                jSONObject.put("4", zM58127a5 ? 1 : 0);
            }
            boolean zM58127a6 = m58127a(FileOutputStream.class, "write", byte[].class);
            if (zM58127a6) {
                jSONObject.put("5", zM58127a6 ? 1 : 0);
            }
            boolean zM58127a7 = m58127a(HttpURLConnection.class, "setRequestProperty", String.class, String.class);
            if (zM58127a7) {
                jSONObject.put("6", zM58127a7 ? 1 : 0);
            }
        } catch (Exception unused) {
        }
        if (jSONObject.length() > 0) {
            return jSONObject;
        }
        return null;
    }
}
