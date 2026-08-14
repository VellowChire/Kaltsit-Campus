package com.amap.api.col.p0933l;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkInfo;
import android.net.NetworkRequest;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import android.os.StatFs;
import android.os.storage.StorageManager;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Xml;
import android.view.WindowManager;
import com.kuaishou.weapon.p887p0.C13009t;
import com.taobao.android.weex_framework.module.builtin.WXStorageModule;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.RandomAccessFile;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.MessageDigest;
import java.util.Map;
import java.util.UUID;
import mtopsdk.common.util.SymbolExpUtil;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: renamed from: com.amap.api.col.3l.fj */
/* JADX INFO: compiled from: DeviceInfo.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3948fj {

    /* JADX INFO: renamed from: A */
    public static String f6783A = "";

    /* JADX INFO: renamed from: B */
    public static String f6784B = "";

    /* JADX INFO: renamed from: C */
    public static String f6785C = "";

    /* JADX INFO: renamed from: F */
    public static String f6786F = "";

    /* JADX INFO: renamed from: H */
    public static boolean f6787H = false;

    /* JADX INFO: renamed from: I */
    public static long f6788I = 0;

    /* JADX INFO: renamed from: J */
    public static int f6789J = 0;

    /* JADX INFO: renamed from: K */
    public static String f6790K = null;

    /* JADX INFO: renamed from: L */
    public static String f6791L = "";

    /* JADX INFO: renamed from: M */
    public static boolean f6792M = true;

    /* JADX INFO: renamed from: N */
    public static boolean f6793N = false;

    /* JADX INFO: renamed from: O */
    public static String f6794O = "";

    /* JADX INFO: renamed from: P */
    public static boolean f6795P = false;

    /* JADX INFO: renamed from: Q */
    public static int f6796Q = -1;

    /* JADX INFO: renamed from: R */
    public static boolean f6797R = false;

    /* JADX INFO: renamed from: S */
    public static int f6798S = -1;

    /* JADX INFO: renamed from: T */
    public static boolean f6799T = false;

    /* JADX INFO: renamed from: U */
    public static volatile b f6800U = null;

    /* JADX INFO: renamed from: a */
    public static String f6801a = "";

    /* JADX INFO: renamed from: b */
    public static String f6802b = "";

    /* JADX INFO: renamed from: c */
    public static volatile boolean f6803c = true;

    /* JADX INFO: renamed from: e */
    public static String f6804e = "";

    /* JADX INFO: renamed from: g */
    public static a f6805g = null;

    /* JADX INFO: renamed from: i */
    public static String f6806i = "";

    /* JADX INFO: renamed from: k */
    public static String f6807k = null;

    /* JADX INFO: renamed from: m */
    public static String f6808m = "";

    /* JADX INFO: renamed from: n */
    public static volatile boolean f6809n = false;

    /* JADX INFO: renamed from: o */
    public static String f6810o = "";

    /* JADX INFO: renamed from: p */
    public static boolean f6811p = false;

    /* JADX INFO: renamed from: q */
    public static boolean f6812q = false;

    /* JADX INFO: renamed from: r */
    public static boolean f6813r = false;

    /* JADX INFO: renamed from: s */
    public static String f6814s = "";

    /* JADX INFO: renamed from: t */
    public static String f6815t = "";

    /* JADX INFO: renamed from: u */
    public static boolean f6816u = false;

    /* JADX INFO: renamed from: v */
    public static boolean f6817v = false;

    /* JADX INFO: renamed from: w */
    public static String f6818w = "";

    /* JADX INFO: renamed from: y */
    public static String f6819y = "";

    /* JADX INFO: renamed from: z */
    public static boolean f6820z = false;

    /* JADX INFO: renamed from: com.amap.api.col.3l.fj$a */
    /* JADX INFO: compiled from: DeviceInfo.java */
    public interface a {
        /* JADX INFO: renamed from: a */
        AbstractC4020ia mo4434a(byte[] bArr, Map<String, String> map);

        /* JADX INFO: renamed from: a */
        String mo4435a();

        /* JADX INFO: renamed from: a */
        String mo4436a(Context context, String str);

        /* JADX INFO: renamed from: a */
        String mo4437a(String str, String str2, String str3, String str4);

        /* JADX INFO: renamed from: b */
        Map<String, String> mo4438b();
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ boolean m4420l() {
        f6812q = true;
        return true;
    }

    /* JADX INFO: renamed from: a */
    public static void m4395a(String str) {
        f6807k = str;
    }

    /* JADX INFO: renamed from: a */
    public static String m4390a() {
        return f6807k;
    }

    /* JADX INFO: renamed from: b */
    public static String m4397b() {
        try {
            if (!TextUtils.isEmpty(f6804e)) {
                return f6804e;
            }
            a aVar = f6805g;
            if (aVar == null) {
                return "";
            }
            return aVar.mo4435a();
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m4393a(a aVar) {
        if (f6805g == null) {
            f6805g = aVar;
        }
    }

    /* JADX INFO: renamed from: c */
    public static a m4401c() {
        return f6805g;
    }

    /* JADX INFO: renamed from: a */
    public static String m4391a(final Context context) {
        if (!TextUtils.isEmpty(f6802b)) {
            return f6802b;
        }
        if (context == null) {
            return "";
        }
        String strM4385O = m4385O(context);
        f6802b = strM4385O;
        if (!TextUtils.isEmpty(strM4385O)) {
            return f6802b;
        }
        if (m4401c() == null || f6809n) {
            return "";
        }
        f6809n = true;
        C4047ja.m5149a().m5156a(new AbstractRunnableC4048jb() { // from class: com.amap.api.col.3l.fj.1
            @Override // com.amap.api.col.p0933l.AbstractRunnableC4048jb
            public final void runTask() {
                try {
                    Map<String, String> mapMo4438b = C3948fj.f6805g.mo4438b();
                    String strMo4437a = C3948fj.f6805g.mo4437a(C3948fj.m4411h(context), "", "", C3948fj.m4430w(context));
                    if (TextUtils.isEmpty(strMo4437a)) {
                        return;
                    }
                    C4012ht.m4964a();
                    String strMo4436a = C3948fj.f6805g.mo4436a(context, new String(C4012ht.m4966a(C3948fj.f6805g.mo4434a(strMo4437a.getBytes(), mapMo4438b)).f7381a));
                    if (TextUtils.isEmpty(strMo4436a)) {
                        return;
                    }
                    C3948fj.f6802b = strMo4436a;
                } catch (Throwable unused) {
                }
            }
        });
        return "";
    }

    /* JADX INFO: renamed from: b */
    public static String m4398b(Context context) {
        try {
            return m4380J(context);
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m4402c(Context context) {
        if (Build.VERSION.SDK_INT >= 29) {
            return "";
        }
        try {
            String strM4430w = m4430w(context);
            if (strM4430w != null && strM4430w.length() >= 5) {
                return strM4430w.substring(3, 5);
            }
            return "";
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }

    /* JADX INFO: renamed from: d */
    public static int m4403d(Context context) {
        try {
            return m4383M(context);
        } catch (Throwable th) {
            th.printStackTrace();
            return -1;
        }
    }

    /* JADX INFO: renamed from: e */
    public static int m4405e(Context context) {
        try {
            return m4381K(context);
        } catch (Throwable th) {
            th.printStackTrace();
            return -1;
        }
    }

    /* JADX INFO: renamed from: f */
    public static String m4408f(Context context) {
        try {
            return m4379I(context);
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }

    /* JADX INFO: renamed from: B */
    public static String m4372B(Context context) {
        try {
            String strM4900b = C4001hi.m4900b(context, "Alvin2", "UTDID2", "");
            return TextUtils.isEmpty(strM4900b) ? C4001hi.m4900b(context, "Alvin2", "UTDID", "") : strM4900b;
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: C */
    public static String m4373C(Context context) {
        FileInputStream fileInputStream = null;
        try {
            if (C3957fs.m4534a(context, "android.permission.READ_EXTERNAL_STORAGE") && "mounted".equals(Environment.getExternalStorageState())) {
                File file = new File(Environment.getExternalStorageDirectory().getAbsolutePath() + "/.UTSystemConfig/Global/Alvin2.xml");
                XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
                FileInputStream fileInputStream2 = new FileInputStream(file);
                try {
                    xmlPullParserNewPullParser.setInput(fileInputStream2, SymbolExpUtil.CHARSET_UTF8);
                    boolean z = false;
                    for (int eventType = xmlPullParserNewPullParser.getEventType(); 1 != eventType; eventType = xmlPullParserNewPullParser.next()) {
                        if (eventType != 2) {
                            if (eventType == 3) {
                                z = false;
                            } else if (eventType == 4 && z) {
                                String text = xmlPullParserNewPullParser.getText();
                                try {
                                    fileInputStream2.close();
                                } catch (Throwable unused) {
                                }
                                return text;
                            }
                        } else if (xmlPullParserNewPullParser.getAttributeCount() > 0) {
                            int attributeCount = xmlPullParserNewPullParser.getAttributeCount();
                            for (int i = 0; i < attributeCount; i++) {
                                String attributeValue = xmlPullParserNewPullParser.getAttributeValue(i);
                                if ("UTDID2".equals(attributeValue) || "UTDID".equals(attributeValue)) {
                                    z = true;
                                }
                            }
                        }
                    }
                    fileInputStream = fileInputStream2;
                } catch (Throwable unused2) {
                    fileInputStream = fileInputStream2;
                    if (fileInputStream == null) {
                        return "";
                    }
                }
            }
            if (fileInputStream == null) {
                return "";
            }
        } catch (Throwable unused3) {
        }
        try {
            fileInputStream.close();
            return "";
        } catch (Throwable unused4) {
            return "";
        }
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.fj$c */
    /* JADX INFO: compiled from: DeviceInfo.java */
    public static class c implements ServiceConnection {

        /* JADX INFO: renamed from: a */
        public static String f6828a;

        /* JADX INFO: renamed from: b */
        public Context f6829b;

        /* JADX INFO: renamed from: c */
        public int f6830c;

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
        }

        public c(Context context, int i) {
            this.f6829b = context;
            this.f6830c = i;
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                int i = this.f6830c;
                if (i == 2) {
                    parcelObtain.writeInterfaceToken(C3957fs.m4543c("UY29tLnVvZGlzLm9wZW5kZXZpY2UuYWlkbC5PcGVuRGV2aWNlSWRlbnRpZmllclNlcnZpY2U"));
                } else if (i == 4) {
                    parcelObtain.writeInterfaceToken(C3957fs.m4543c("UY29tLnNhbXN1bmcuYW5kcm9pZC5kZXZpY2VpZHNlcnZpY2UuSURldmljZUlkU2VydmljZQ"));
                } else {
                    if (i != 5) {
                    }
                    parcelObtain.writeInterfaceToken(C3957fs.m4543c("KY29tLmhleXRhcC5vcGVuaWQuSU9wZW5JRA"));
                    parcelObtain.writeString(this.f6829b.getPackageName());
                    parcelObtain.writeString(m4440a());
                    parcelObtain.writeString(C3957fs.m4543c("IT1VJRA"));
                }
                iBinder.transact(1, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                String unused = C3948fj.f6810o = parcelObtain2.readString();
            } catch (Throwable th) {
                try {
                    C3984gs.m4765a(th, "oac", String.valueOf(this.f6830c));
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public final String m4440a() {
            try {
                if (!TextUtils.isEmpty(f6828a)) {
                    return f6828a;
                }
                byte[] bArrDigest = MessageDigest.getInstance(C3957fs.m4543c("IU0hBMQ")).digest(this.f6829b.getPackageManager().getPackageInfo(this.f6829b.getPackageName(), 64).signatures[0].toByteArray());
                StringBuffer stringBuffer = new StringBuffer();
                for (byte b : bArrDigest) {
                    stringBuffer.append(Integer.toHexString((b & 255) | 256).substring(1, 3));
                }
                String string = stringBuffer.toString();
                if (!TextUtils.isEmpty(string)) {
                    f6828a = string;
                }
                return string;
            } catch (Throwable unused) {
                return "";
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m4392a(Context context, int i) {
        try {
            Intent intent = new Intent();
            if (i == 2) {
                intent.setAction(C3957fs.m4543c("WY29tLnVvZGlzLm9wZW5kZXZpY2UuT1BFTklEU19TRVJWSUNF"));
                intent.setPackage(C3957fs.m4543c("UY29tLmh1YXdlaS5od2lk"));
            } else if (i == 4) {
                intent.setClassName(C3957fs.m4543c("WY29tLnNhbXN1bmcuYW5kcm9pZC5kZXZpY2VpZHNlcnZpY2U"), C3957fs.m4543c("QY29tLnNhbXN1bmcuYW5kcm9pZC5kZXZpY2VpZHNlcnZpY2UuRGV2aWNlSWRTZXJ2aWNl"));
            } else if (i == 5) {
                intent.setClassName(C3957fs.m4543c("YY29tLmhleXRhcC5vcGVuaWQ"), C3957fs.m4543c("SY29tLmhleXRhcC5vcGVuaWQuSWRlbnRpZnlTZXJ2aWNl"));
                intent.setAction(C3957fs.m4543c("EYWN0aW9uLmNvbS5oZXl0YXAub3BlbmlkLk9QRU5fSURfU0VSVklDRQ"));
            } else {
                f6811p = true;
                return f6810o;
            }
            c cVar = new c(context, i);
            if (context.bindService(intent, cVar, 1)) {
                int i2 = 0;
                while (i2 < 100 && TextUtils.isEmpty(f6810o)) {
                    i2++;
                    Thread.sleep(15L);
                }
                context.unbindService(cVar);
            }
            return f6810o;
        } catch (Throwable th) {
            C3984gs.m4765a(th, "oa", String.valueOf(i));
            f6811p = true;
            return f6810o;
        }
    }

    /* JADX INFO: renamed from: D */
    public static String m4374D(Context context) {
        try {
            Class<?> cls = Class.forName(C3957fs.m4543c("WY29tLmFuZHJvaWQuaWQuaW1wbC5JZFByb3ZpZGVySW1wbA"));
            Object objInvoke = cls.getMethod(C3957fs.m4543c("MZ2V0T0FJRA"), Context.class).invoke(cls.newInstance(), context);
            if (objInvoke != null) {
                String str = (String) objInvoke;
                f6810o = str;
                return str;
            }
        } catch (Throwable th) {
            C3984gs.m4765a(th, "oa", "xm");
            f6811p = true;
        }
        return f6810o;
    }

    /* JADX INFO: renamed from: E */
    public static String m4375E(Context context) {
        try {
            Cursor cursorQuery = context.getContentResolver().query(Uri.parse(C3957fs.m4543c("QY29udGVudDovL2NvbS52aXZvLnZtcy5JZFByb3ZpZGVyL0lkZW50aWZpZXJJZC9PQUlE")), null, null, null, null);
            if (cursorQuery != null) {
                while (cursorQuery.moveToNext()) {
                    int columnCount = cursorQuery.getColumnCount();
                    int i = 0;
                    while (true) {
                        if (i >= columnCount) {
                            break;
                        }
                        if (C3957fs.m4543c("IdmFsdWU").equals(cursorQuery.getColumnName(i))) {
                            f6810o = cursorQuery.getString(i);
                            break;
                        }
                        i++;
                    }
                }
                cursorQuery.close();
            }
        } catch (Throwable th) {
            f6811p = true;
            C3984gs.m4765a(th, "oa", "vivo");
        }
        return f6810o;
    }

    /* JADX INFO: renamed from: F */
    public static String m4376F(Context context) {
        String strM4543c = C3957fs.m4543c("IeGlhb21p");
        String str = Build.MANUFACTURER;
        if (!strM4543c.equalsIgnoreCase(str)) {
            String strM4543c2 = C3957fs.m4543c("IeGlhb21p");
            String str2 = Build.BRAND;
            if (!strM4543c2.equalsIgnoreCase(str2) && !C3957fs.m4543c("IUkVETUk=").equalsIgnoreCase(str) && !C3957fs.m4543c("IUkVETUk=").equalsIgnoreCase(str2)) {
                if (C3957fs.m4543c("Idml2bw").equalsIgnoreCase(str) || C3957fs.m4543c("Idml2bw").equalsIgnoreCase(str2)) {
                    return m4375E(context);
                }
                if (C3957fs.m4543c("IaHVhd2Vp").equalsIgnoreCase(str) || C3957fs.m4543c("IaHVhd2Vp").equalsIgnoreCase(str2) || C3957fs.m4543c("ISE9OT1I=").equalsIgnoreCase(str)) {
                    return m4392a(context, 2);
                }
                if (C3957fs.m4543c("Mc2Ftc3VuZw").equalsIgnoreCase(str) || C3957fs.m4543c("Mc2Ftc3VuZw").equalsIgnoreCase(str2)) {
                    return m4392a(context, 4);
                }
                if (C3957fs.m4543c("IT1BQTw").equalsIgnoreCase(str) || C3957fs.m4543c("IT1BQTw").equalsIgnoreCase(str2) || C3957fs.m4543c("MT25lUGx1cw").equalsIgnoreCase(str) || C3957fs.m4543c("MT25lUGx1cw").equalsIgnoreCase(str2) || C3957fs.m4543c("IUkVBTE1F").equalsIgnoreCase(str2)) {
                    return m4392a(context, 5);
                }
                f6811p = true;
                return f6810o;
            }
        }
        return m4374D(context);
    }

    /* JADX INFO: renamed from: g */
    public static String m4410g(final Context context) {
        if (f6811p) {
            return "";
        }
        if (!TextUtils.isEmpty(f6810o)) {
            return f6810o;
        }
        if (f6812q) {
            return f6810o;
        }
        if (Looper.getMainLooper() == Looper.myLooper()) {
            C4047ja.m5149a().m5156a(new AbstractRunnableC4048jb() { // from class: com.amap.api.col.3l.fj.2
                @Override // com.amap.api.col.p0933l.AbstractRunnableC4048jb
                public final void runTask() {
                    C3948fj.m4376F(context);
                    C3948fj.m4420l();
                }
            });
            return f6810o;
        }
        f6812q = true;
        return m4376F(context);
    }

    /* JADX INFO: renamed from: h */
    public static String m4411h(Context context) {
        String str;
        if (f6813r) {
            String str2 = f6801a;
            return str2 == null ? "" : str2;
        }
        try {
            str = f6801a;
        } catch (Throwable unused) {
        }
        if (str != null && !"".equals(str)) {
            return f6801a;
        }
        if (m4400b(context, C3957fs.m4543c("WYW5kcm9pZC5wZXJtaXNzaW9uLldSSVRFX1NFVFRJTkdT"))) {
            f6801a = Settings.System.getString(context.getContentResolver(), "mqBRboGZkQPcAkyk");
        }
        if (!TextUtils.isEmpty(f6801a)) {
            f6813r = true;
            return f6801a;
        }
        try {
            String strM4372B = m4372B(context);
            f6801a = strM4372B;
            if (!TextUtils.isEmpty(strM4372B)) {
                f6813r = true;
                return f6801a;
            }
        } catch (Throwable unused2) {
        }
        try {
            f6801a = m4373C(context);
            f6813r = true;
        } catch (Throwable unused3) {
        }
        String str3 = f6801a;
        return str3 == null ? "" : str3;
    }

    /* JADX INFO: renamed from: i */
    public static String m4414i(Context context) {
        if (Build.VERSION.SDK_INT >= 29) {
            return "";
        }
        if (!TextUtils.isEmpty(f6815t)) {
            return f6815t;
        }
        if (f6816u) {
            return f6815t;
        }
        if (!m4400b(context, C3957fs.m4543c("WYW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfUEhPTkVfU1RBVEU="))) {
            return "";
        }
        try {
            String str = (String) C3957fs.m4529a(Build.class, "MZ2V0U2VyaWFs", (Class<?>[]) new Class[0]).invoke(Build.class, new Object[0]);
            f6816u = true;
            return str;
        } catch (Throwable unused) {
            String str2 = f6815t;
            return str2 == null ? "" : str2;
        }
    }

    /* JADX INFO: renamed from: j */
    public static String m4416j(Context context) {
        if (!TextUtils.isEmpty(f6814s)) {
            return f6814s;
        }
        if (f6817v) {
            return f6814s;
        }
        try {
            String string = Settings.Secure.getString(context.getContentResolver(), C3957fs.m4543c(new String(C3972gg.m4703a(13))));
            f6814s = string;
            f6817v = true;
            return string == null ? "" : string;
        } catch (Throwable unused) {
            return f6814s;
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m4400b(Context context, String str) {
        return context != null && context.checkCallingOrSelfPermission(str) == 0;
    }

    /* JADX INFO: renamed from: d */
    public static String m4404d() {
        return f6818w;
    }

    /* JADX INFO: renamed from: e */
    public static String[] m4406e() {
        return new String[]{"", ""};
    }

    /* JADX INFO: renamed from: k */
    public static String m4417k(Context context) {
        try {
            TelephonyManager telephonyManagerM4384N = m4384N(context);
            if (telephonyManagerM4384N == null) {
                return "";
            }
            String networkOperator = telephonyManagerM4384N.getNetworkOperator();
            if (!TextUtils.isEmpty(networkOperator) && networkOperator.length() >= 3) {
                return networkOperator.substring(0, 3);
            }
            return "";
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: l */
    public static String m4419l(Context context) {
        TelephonyManager telephonyManagerM4384N;
        if (f6820z) {
            return f6819y;
        }
        try {
            m4389S(context);
            telephonyManagerM4384N = m4384N(context);
        } catch (Throwable unused) {
        }
        if (telephonyManagerM4384N == null) {
            return f6819y;
        }
        String networkOperator = telephonyManagerM4384N.getNetworkOperator();
        if (!TextUtils.isEmpty(networkOperator) && networkOperator.length() >= 3) {
            f6819y = networkOperator.substring(3);
            f6820z = true;
            return f6819y;
        }
        f6820z = true;
        return f6819y;
    }

    /* JADX INFO: renamed from: m */
    public static int m4421m(Context context) {
        try {
            return m4383M(context);
        } catch (Throwable unused) {
            return -1;
        }
    }

    /* JADX INFO: renamed from: n */
    public static int m4422n(Context context) {
        try {
            return m4381K(context);
        } catch (Throwable unused) {
            return -1;
        }
    }

    /* JADX INFO: renamed from: o */
    public static NetworkInfo m4423o(Context context) {
        ConnectivityManager connectivityManagerM4382L;
        if (m4400b(context, C3957fs.m4543c("AYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19ORVRXT1JLX1NUQVRF")) && (connectivityManagerM4382L = m4382L(context)) != null) {
            return connectivityManagerM4382L.getActiveNetworkInfo();
        }
        return null;
    }

    /* JADX INFO: renamed from: q */
    public static String m4424q(Context context) {
        String str;
        StringBuilder sb;
        try {
            str = f6783A;
        } catch (Throwable unused) {
        }
        if (str != null && !"".equals(str)) {
            return f6783A;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        WindowManager windowManager = (WindowManager) context.getSystemService(AtomString.ATOM_EXT_window);
        if (windowManager == null) {
            return "";
        }
        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        int i = displayMetrics.widthPixels;
        int i2 = displayMetrics.heightPixels;
        if (i2 > i) {
            sb = new StringBuilder();
            sb.append(i);
            sb.append(AtomString.ATOM__star_);
            sb.append(i2);
        } else {
            sb = new StringBuilder();
            sb.append(i2);
            sb.append(AtomString.ATOM__star_);
            sb.append(i);
        }
        f6783A = sb.toString();
        return f6783A;
    }

    /* JADX INFO: renamed from: r */
    public static String m4425r(Context context) {
        try {
            if (!m4400b(context, C3957fs.m4543c("WYW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfUEhPTkVfU1RBVEU="))) {
                return f6791L;
            }
            TelephonyManager telephonyManagerM4384N = m4384N(context);
            if (telephonyManagerM4384N == null) {
                return "";
            }
            return telephonyManagerM4384N.getNetworkOperatorName();
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: s */
    public static String m4426s(Context context) {
        ConnectivityManager connectivityManagerM4382L;
        NetworkInfo activeNetworkInfo;
        try {
            if (!m4400b(context, C3957fs.m4543c("AYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19ORVRXT1JLX1NUQVRF")) || (connectivityManagerM4382L = m4382L(context)) == null || (activeNetworkInfo = connectivityManagerM4382L.getActiveNetworkInfo()) == null) {
                return "";
            }
            return activeNetworkInfo.getTypeName();
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: f */
    public static String m4407f() {
        return f6806i;
    }

    /* JADX INFO: renamed from: t */
    public static String m4427t(Context context) {
        try {
            String strM4409g = m4409g();
            try {
                if (TextUtils.isEmpty(strM4409g)) {
                    strM4409g = m4391a(context);
                }
                if (TextUtils.isEmpty(strM4409g)) {
                    strM4409g = m4411h(context);
                }
                if (TextUtils.isEmpty(strM4409g)) {
                    strM4409g = m4410g(context);
                }
                if (TextUtils.isEmpty(strM4409g)) {
                    strM4409g = m4416j(context);
                }
                return TextUtils.isEmpty(strM4409g) ? m4377G(context) : strM4409g;
            } catch (Throwable unused) {
                return strM4409g;
            }
        } catch (Throwable unused2) {
            return "";
        }
    }

    /* JADX INFO: renamed from: G */
    public static String m4377G(Context context) {
        if (!TextUtils.isEmpty(f6786F)) {
            return f6786F;
        }
        try {
            String strM4900b = C4001hi.m4900b(context, "open_common", "a1", "");
            if (TextUtils.isEmpty(strM4900b)) {
                f6786F = "amap" + UUID.randomUUID().toString().replace("_", "").toLowerCase();
                SharedPreferences.Editor editorM4888a = C4001hi.m4888a(context, "open_common");
                C4001hi.m4895a(editorM4888a, "a1", C3957fs.m4539b(f6786F));
                C4001hi.m4891a(editorM4888a);
            } else {
                f6786F = C3957fs.m4543c(strM4900b);
            }
        } catch (Throwable unused) {
        }
        return f6786F;
    }

    /* JADX INFO: renamed from: g */
    public static String m4409g() {
        return f6784B;
    }

    /* JADX INFO: renamed from: h */
    public static void m4412h() {
        try {
            C3983gr.m4747a();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: u */
    public static String m4428u(Context context) {
        return m4409g() + "#" + m4391a(context) + "#" + m4427t(context);
    }

    /* JADX INFO: renamed from: v */
    public static String m4429v(Context context) {
        String str;
        if (Build.VERSION.SDK_INT >= 29) {
            return "";
        }
        try {
            str = f6785C;
        } catch (Throwable unused) {
        }
        if (str != null && !"".equals(str)) {
            return f6785C;
        }
        if (!m4400b(context, C3957fs.m4543c("WYW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfUEhPTkVfU1RBVEU="))) {
            return f6785C;
        }
        TelephonyManager telephonyManagerM4384N = m4384N(context);
        if (telephonyManagerM4384N == null) {
            return "";
        }
        if (f6787H) {
            return f6785C;
        }
        Method methodM4529a = C3957fs.m4529a(telephonyManagerM4384N.getClass(), "QZ2V0TWVpZA==", (Class<?>[]) new Class[0]);
        if (methodM4529a != null) {
            f6785C = (String) methodM4529a.invoke(telephonyManagerM4384N, new Object[0]);
        }
        if (f6785C == null) {
            f6785C = "";
        }
        f6787H = true;
        return f6785C;
    }

    /* JADX INFO: renamed from: w */
    public static String m4430w(Context context) {
        try {
            return m4379I(context);
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: i */
    public static long m4413i() {
        long j = f6788I;
        if (j != 0) {
            return j;
        }
        try {
            StatFs statFs = new StatFs(Environment.getRootDirectory().getAbsolutePath());
            StatFs statFs2 = new StatFs(Environment.getExternalStorageDirectory().getAbsolutePath());
            f6788I = ((statFs.getBlockCountLong() * statFs.getBlockSizeLong()) / 1048576) + ((statFs2.getBlockCountLong() * statFs2.getBlockSizeLong()) / 1048576);
        } catch (Throwable unused) {
        }
        return f6788I;
    }

    /* JADX INFO: renamed from: x */
    public static int m4431x(Context context) {
        int i = f6789J;
        if (i != 0) {
            return i;
        }
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager == null) {
            return 0;
        }
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        int i2 = ((int) (memoryInfo.totalMem / 1024)) / 1024;
        f6789J = i2;
        return i2;
    }

    /* JADX INFO: renamed from: j */
    public static String m4415j() {
        if (!TextUtils.isEmpty(f6790K)) {
            return f6790K;
        }
        String property = System.getProperty("os.arch");
        f6790K = property;
        return property;
    }

    /* JADX INFO: renamed from: y */
    public static String m4432y(Context context) {
        try {
            return m4380J(context);
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: H */
    public static boolean m4378H(Context context) {
        int simState;
        TelephonyManager telephonyManagerM4384N = m4384N(context);
        return (telephonyManagerM4384N == null || (simState = telephonyManagerM4384N.getSimState()) == 0 || simState == 1) ? false : true;
    }

    /* JADX INFO: renamed from: I */
    public static String m4379I(Context context) throws IllegalAccessException, InvocationTargetException {
        if (Build.VERSION.SDK_INT >= 29) {
            return "";
        }
        boolean zM4378H = m4378H(context);
        if (f6792M != zM4378H) {
            if (zM4378H) {
                f6791L = "";
                f6793N = false;
            }
            f6792M = zM4378H;
        }
        String str = f6791L;
        if (str != null && !"".equals(str)) {
            return f6791L;
        }
        if (f6793N) {
            return f6791L;
        }
        if (!f6792M) {
            return "";
        }
        if (!m4400b(context, C3957fs.m4543c("WYW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfUEhPTkVfU1RBVEU="))) {
            return f6791L;
        }
        TelephonyManager telephonyManagerM4384N = m4384N(context);
        if (telephonyManagerM4384N == null) {
            return "";
        }
        Method methodM4529a = C3957fs.m4529a(telephonyManagerM4384N.getClass(), "UZ2V0U3Vic2NyaWJlcklk", (Class<?>[]) new Class[0]);
        if (methodM4529a != null) {
            f6791L = (String) methodM4529a.invoke(telephonyManagerM4384N, new Object[0]);
        }
        if (f6791L == null) {
            f6791L = "";
        }
        f6793N = true;
        return f6791L;
    }

    /* JADX INFO: renamed from: J */
    public static String m4380J(Context context) {
        if (f6795P) {
            return f6794O;
        }
        m4389S(context);
        if (!m4400b(context, C3957fs.m4543c("WYW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfUEhPTkVfU1RBVEU="))) {
            return f6794O;
        }
        TelephonyManager telephonyManagerM4384N = m4384N(context);
        if (telephonyManagerM4384N == null) {
            return f6794O;
        }
        String simOperatorName = telephonyManagerM4384N.getSimOperatorName();
        f6794O = simOperatorName;
        if (TextUtils.isEmpty(simOperatorName)) {
            f6794O = telephonyManagerM4384N.getNetworkOperatorName();
        }
        f6795P = true;
        return f6794O;
    }

    /* JADX INFO: renamed from: K */
    public static int m4381K(Context context) {
        if (f6797R) {
            return f6796Q;
        }
        m4389S(context);
        if (context == null || !m4400b(context, C3957fs.m4543c("AYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19ORVRXT1JLX1NUQVRF"))) {
            return f6796Q;
        }
        ConnectivityManager connectivityManagerM4382L = m4382L(context);
        if (connectivityManagerM4382L == null) {
            return f6796Q;
        }
        NetworkInfo activeNetworkInfo = connectivityManagerM4382L.getActiveNetworkInfo();
        if (activeNetworkInfo == null) {
            f6797R = true;
            return f6796Q;
        }
        int type = activeNetworkInfo.getType();
        f6796Q = type;
        f6797R = true;
        return type;
    }

    /* JADX INFO: renamed from: L */
    public static ConnectivityManager m4382L(Context context) {
        return (ConnectivityManager) context.getSystemService("connectivity");
    }

    /* JADX INFO: renamed from: M */
    public static int m4383M(Context context) {
        if (f6799T) {
            return f6798S;
        }
        m4389S(context);
        if (!m4400b(context, C3957fs.m4543c("WYW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfUEhPTkVfU1RBVEU="))) {
            return f6798S;
        }
        TelephonyManager telephonyManagerM4384N = m4384N(context);
        if (telephonyManagerM4384N == null) {
            return f6798S;
        }
        int networkType = telephonyManagerM4384N.getNetworkType();
        f6798S = networkType;
        f6799T = true;
        return networkType;
    }

    /* JADX INFO: renamed from: N */
    public static TelephonyManager m4384N(Context context) {
        return (TelephonyManager) context.getSystemService("phone");
    }

    /* JADX INFO: renamed from: O */
    public static String m4385O(Context context) {
        String strM4386P;
        if (!f6803c) {
            return "";
        }
        try {
            strM4386P = m4386P(context);
        } catch (Throwable unused) {
            strM4386P = null;
        }
        if (!TextUtils.isEmpty(strM4386P)) {
            try {
                byte[] bytes = C3957fs.m4543c("MAAAAAAAAAAAAAAAAAAAAAA").getBytes("UTF-8");
                return new String(C3949fk.m4445a(C3957fs.m4543c("HYW1hcGFkaXVhbWFwYWRpdWFtYXBhZGl1YW1hcGFkaXU").getBytes("UTF-8"), C3949fk.m4447b(strM4386P), bytes), "UTF-8");
            } catch (Throwable unused2) {
                f6803c = false;
                return "";
            }
        }
        f6803c = false;
        return "";
    }

    /* JADX INFO: renamed from: P */
    public static String m4386P(Context context) {
        String strM4387Q;
        try {
            strM4387Q = m4387Q(context);
        } catch (Throwable unused) {
            strM4387Q = "";
        }
        return !TextUtils.isEmpty(strM4387Q) ? strM4387Q : context == null ? "" : context.getSharedPreferences(C3957fs.m4543c("SU2hhcmVkUHJlZmVyZW5jZUFkaXU"), 0).getString(C3952fn.m4467b(C3957fs.m4543c("RYW1hcF9kZXZpY2VfYWRpdQ")), "");
    }

    /* JADX INFO: renamed from: Q */
    public static String m4387Q(Context context) {
        RandomAccessFile randomAccessFile;
        byte[] bArr;
        ByteArrayOutputStream byteArrayOutputStream;
        String[] strArrSplit;
        if (!m4400b(context, C3957fs.m4543c("EYW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfRVhURVJOQUxfU1RPUkFHRQ=="))) {
            return "";
        }
        String strM4467b = C3952fn.m4467b(C3957fs.m4543c("LYW1hcF9kZXZpY2VfYWRpdQ"));
        String strM4388R = m4388R(context);
        if (TextUtils.isEmpty(strM4388R)) {
            return "";
        }
        File file = new File(strM4388R + File.separator + C3957fs.m4543c("KYmFja3Vwcw"), C3957fs.m4543c("MLmFkaXU"));
        if (file.exists() && file.canRead()) {
            if (file.length() == 0) {
                file.delete();
                return "";
            }
            ByteArrayOutputStream byteArrayOutputStream2 = null;
            try {
                randomAccessFile = new RandomAccessFile(file, C13009t.f54750k);
                try {
                    bArr = new byte[1024];
                    byteArrayOutputStream = new ByteArrayOutputStream();
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
                randomAccessFile = null;
            }
            while (true) {
                try {
                    int i = randomAccessFile.read(bArr);
                    if (i == -1) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, i);
                } catch (Throwable unused3) {
                    byteArrayOutputStream2 = byteArrayOutputStream;
                    m4394a(byteArrayOutputStream2);
                }
                m4394a(randomAccessFile);
            }
            String str = new String(byteArrayOutputStream.toByteArray(), "UTF-8");
            if (!TextUtils.isEmpty(str) && str.contains(C3957fs.m4543c("SIw")) && (strArrSplit = str.split(C3957fs.m4543c("SIw"))) != null && strArrSplit.length == 2 && TextUtils.equals(strM4467b, strArrSplit[0])) {
                String str2 = strArrSplit[1];
                m4394a(byteArrayOutputStream);
                m4394a(randomAccessFile);
                return str2;
            }
            m4394a(byteArrayOutputStream);
            m4394a(randomAccessFile);
        }
        return "";
    }

    /* JADX INFO: renamed from: a */
    public static void m4394a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: R */
    public static String m4388R(Context context) {
        try {
            StorageManager storageManager = (StorageManager) context.getSystemService(WXStorageModule.NAME);
            Class<?> cls = Class.forName(C3957fs.m4543c("SYW5kcm9pZC5vcy5zdG9yYWdlLlN0b3JhZ2VWb2x1bWU"));
            Method method = storageManager.getClass().getMethod(C3957fs.m4543c("MZ2V0Vm9sdW1lTGlzdA"), new Class[0]);
            Method method2 = cls.getMethod(C3957fs.m4543c("FZ2V0UGF0aA"), new Class[0]);
            Method method3 = cls.getMethod(C3957fs.m4543c("DaXNSZW1vdmFibGU"), new Class[0]);
            Object objInvoke = method.invoke(storageManager, new Object[0]);
            int length = Array.getLength(objInvoke);
            for (int i = 0; i < length; i++) {
                Object obj = Array.get(objInvoke, i);
                String str = (String) method2.invoke(obj, new Object[0]);
                if (!((Boolean) method3.invoke(obj, new Object[0])).booleanValue()) {
                    return str;
                }
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: k */
    public static void m4418k() {
        f6796Q = -1;
        f6797R = false;
        f6798S = -1;
        f6799T = false;
        f6794O = "";
        f6795P = false;
        f6819y = "";
        f6820z = false;
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.fj$b */
    /* JADX INFO: compiled from: DeviceInfo.java */
    public static class b {

        /* JADX INFO: renamed from: a */
        public static Context f6823a;

        /* JADX INFO: renamed from: c */
        public static ConnectivityManager f6824c;

        /* JADX INFO: renamed from: d */
        public static NetworkRequest f6825d;

        /* JADX INFO: renamed from: e */
        public static ConnectivityManager.NetworkCallback f6826e;

        @SuppressLint({"WrongConstant"})
        /* JADX INFO: renamed from: a */
        public final void m4439a(Context context) {
            if (C3948fj.m4400b(context, C3957fs.m4543c("AYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19ORVRXT1JLX1NUQVRF")) && context != null && f6824c == null) {
                ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                f6824c = connectivityManager;
                if (connectivityManager != null) {
                    f6825d = new NetworkRequest.Builder().addCapability(0).addCapability(1).build();
                    ConnectivityManager.NetworkCallback networkCallback = new ConnectivityManager.NetworkCallback() { // from class: com.amap.api.col.3l.fj.b.2
                        @Override // android.net.ConnectivityManager.NetworkCallback
                        public final void onLost(Network network) {
                            super.onLost(network);
                            C3948fj.m4418k();
                        }

                        @Override // android.net.ConnectivityManager.NetworkCallback
                        public final void onAvailable(Network network) {
                            super.onAvailable(network);
                            C3948fj.m4418k();
                        }
                    };
                    f6826e = networkCallback;
                    f6824c.registerNetworkCallback(f6825d, networkCallback);
                    f6823a = context;
                }
            }
        }
    }

    /* JADX INFO: renamed from: S */
    public static synchronized b m4389S(Context context) {
        try {
            if (f6800U == null) {
                if (context == null) {
                    return null;
                }
                b bVar = new b();
                f6800U = bVar;
                bVar.m4439a(context.getApplicationContext());
            }
            return f6800U;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: z */
    public static String m4433z(Context context) {
        try {
            if (TextUtils.isEmpty(f6808m)) {
                f6808m = C3964fz.m4604a(context);
            }
        } catch (Throwable unused) {
        }
        return f6808m;
    }
}
