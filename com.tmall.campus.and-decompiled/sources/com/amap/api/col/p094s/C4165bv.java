package com.amap.api.col.p094s;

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

/* JADX INFO: renamed from: com.amap.api.col.s.bv */
/* JADX INFO: compiled from: DeviceInfo.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4165bv {

    /* JADX INFO: renamed from: A */
    public static String f8423A = "";

    /* JADX INFO: renamed from: B */
    public static String f8424B = "";

    /* JADX INFO: renamed from: C */
    public static String f8425C = "";

    /* JADX INFO: renamed from: F */
    public static String f8426F = "";

    /* JADX INFO: renamed from: H */
    public static boolean f8427H = false;

    /* JADX INFO: renamed from: I */
    public static long f8428I = 0;

    /* JADX INFO: renamed from: J */
    public static int f8429J = 0;

    /* JADX INFO: renamed from: K */
    public static String f8430K = null;

    /* JADX INFO: renamed from: L */
    public static String f8431L = "";

    /* JADX INFO: renamed from: M */
    public static boolean f8432M = true;

    /* JADX INFO: renamed from: N */
    public static boolean f8433N = false;

    /* JADX INFO: renamed from: O */
    public static String f8434O = "";

    /* JADX INFO: renamed from: P */
    public static boolean f8435P = false;

    /* JADX INFO: renamed from: Q */
    public static int f8436Q = -1;

    /* JADX INFO: renamed from: R */
    public static boolean f8437R = false;

    /* JADX INFO: renamed from: S */
    public static int f8438S = -1;

    /* JADX INFO: renamed from: T */
    public static boolean f8439T = false;

    /* JADX INFO: renamed from: U */
    public static volatile b f8440U = null;

    /* JADX INFO: renamed from: a */
    public static String f8441a = "";

    /* JADX INFO: renamed from: b */
    public static String f8442b = "";

    /* JADX INFO: renamed from: c */
    public static volatile boolean f8443c = true;

    /* JADX INFO: renamed from: e */
    public static String f8444e = "";

    /* JADX INFO: renamed from: g */
    public static a f8445g = null;

    /* JADX INFO: renamed from: i */
    public static String f8446i = "";

    /* JADX INFO: renamed from: k */
    public static String f8447k = null;

    /* JADX INFO: renamed from: m */
    public static String f8448m = "";

    /* JADX INFO: renamed from: n */
    public static volatile boolean f8449n = false;

    /* JADX INFO: renamed from: o */
    public static String f8450o = "";

    /* JADX INFO: renamed from: p */
    public static boolean f8451p = false;

    /* JADX INFO: renamed from: q */
    public static boolean f8452q = false;

    /* JADX INFO: renamed from: r */
    public static boolean f8453r = false;

    /* JADX INFO: renamed from: s */
    public static String f8454s = "";

    /* JADX INFO: renamed from: t */
    public static String f8455t = "";

    /* JADX INFO: renamed from: u */
    public static boolean f8456u = false;

    /* JADX INFO: renamed from: v */
    public static boolean f8457v = false;

    /* JADX INFO: renamed from: w */
    public static String f8458w = "";

    /* JADX INFO: renamed from: y */
    public static String f8459y = "";

    /* JADX INFO: renamed from: z */
    public static boolean f8460z = false;

    /* JADX INFO: renamed from: com.amap.api.col.s.bv$a */
    /* JADX INFO: compiled from: DeviceInfo.java */
    public interface a {
        /* JADX INFO: renamed from: a */
        AbstractC4218du mo6059a(byte[] bArr, Map<String, String> map);

        /* JADX INFO: renamed from: a */
        String mo6060a();

        /* JADX INFO: renamed from: a */
        String mo6061a(Context context, String str);

        /* JADX INFO: renamed from: a */
        String mo6062a(String str, String str2, String str3, String str4);

        /* JADX INFO: renamed from: b */
        Map<String, String> mo6063b();
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ boolean m6043k() {
        f8452q = true;
        return true;
    }

    /* JADX INFO: renamed from: a */
    public static String m6016a() {
        return f8447k;
    }

    /* JADX INFO: renamed from: b */
    public static String m6023b() {
        try {
            if (!TextUtils.isEmpty(f8444e)) {
                return f8444e;
            }
            a aVar = f8445g;
            if (aVar == null) {
                return "";
            }
            return aVar.mo6060a();
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m6020a(a aVar) {
        if (f8445g == null) {
            f8445g = aVar;
        }
    }

    /* JADX INFO: renamed from: c */
    public static a m6026c() {
        return f8445g;
    }

    /* JADX INFO: renamed from: a */
    public static String m6017a(final Context context) {
        if (!TextUtils.isEmpty(f8442b)) {
            return f8442b;
        }
        if (context == null) {
            return "";
        }
        String strM6011J = m6011J(context);
        f8442b = strM6011J;
        if (!TextUtils.isEmpty(strM6011J)) {
            return f8442b;
        }
        if (m6026c() == null || f8449n) {
            return "";
        }
        f8449n = true;
        C4242es.m6581a().m6585b(new AbstractRunnableC4243et() { // from class: com.amap.api.col.s.bv.1
            @Override // com.amap.api.col.p094s.AbstractRunnableC4243et
            /* JADX INFO: renamed from: a */
            public final void mo5975a() {
                try {
                    Map<String, String> mapMo6063b = C4165bv.f8445g.mo6063b();
                    String strMo6062a = C4165bv.f8445g.mo6062a(C4165bv.m6037h(context), "", "", C4165bv.m6050r(context));
                    if (TextUtils.isEmpty(strMo6062a)) {
                        return;
                    }
                    C4212do.m6413a();
                    String strMo6061a = C4165bv.f8445g.mo6061a(context, new String(C4212do.m6415a(C4165bv.f8445g.mo6059a(strMo6062a.getBytes(), mapMo6063b)).f8874a));
                    if (TextUtils.isEmpty(strMo6061a)) {
                        return;
                    }
                    C4165bv.f8442b = strMo6061a;
                } catch (Throwable unused) {
                }
            }
        });
        return "";
    }

    /* JADX INFO: renamed from: b */
    public static String m6024b(Context context) {
        try {
            return m6006E(context);
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m6027c(Context context) {
        if (Build.VERSION.SDK_INT >= 29) {
            return "";
        }
        try {
            String strM6050r = m6050r(context);
            if (strM6050r != null && strM6050r.length() >= 5) {
                return strM6050r.substring(3, 5);
            }
            return "";
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }

    /* JADX INFO: renamed from: d */
    public static int m6028d(Context context) {
        try {
            return m6009H(context);
        } catch (Throwable th) {
            th.printStackTrace();
            return -1;
        }
    }

    /* JADX INFO: renamed from: e */
    public static int m6030e(Context context) {
        try {
            return m6007F(context);
        } catch (Throwable th) {
            th.printStackTrace();
            return -1;
        }
    }

    /* JADX INFO: renamed from: f */
    public static String m6033f(Context context) {
        try {
            return m6005D(context);
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }

    /* JADX INFO: renamed from: w */
    public static String m6055w(Context context) {
        try {
            String strM6350b = C4201dd.m6350b(context, "Alvin2", "UTDID2", "");
            return TextUtils.isEmpty(strM6350b) ? C4201dd.m6350b(context, "Alvin2", "UTDID", "") : strM6350b;
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: x */
    public static String m6056x(Context context) {
        FileInputStream fileInputStream = null;
        try {
            if (C4174cd.m6159a(context, "android.permission.READ_EXTERNAL_STORAGE") && "mounted".equals(Environment.getExternalStorageState())) {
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

    /* JADX INFO: renamed from: com.amap.api.col.s.bv$c */
    /* JADX INFO: compiled from: DeviceInfo.java */
    public static class c implements ServiceConnection {

        /* JADX INFO: renamed from: a */
        public static String f8468a;

        /* JADX INFO: renamed from: b */
        public Context f8469b;

        /* JADX INFO: renamed from: c */
        public int f8470c;

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
        }

        public c(Context context, int i) {
            this.f8469b = context;
            this.f8470c = i;
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                int i = this.f8470c;
                if (i == 2) {
                    parcelObtain.writeInterfaceToken(C4174cd.m6167c("UY29tLnVvZGlzLm9wZW5kZXZpY2UuYWlkbC5PcGVuRGV2aWNlSWRlbnRpZmllclNlcnZpY2U"));
                } else if (i == 4) {
                    parcelObtain.writeInterfaceToken(C4174cd.m6167c("UY29tLnNhbXN1bmcuYW5kcm9pZC5kZXZpY2VpZHNlcnZpY2UuSURldmljZUlkU2VydmljZQ"));
                } else {
                    if (i != 5) {
                    }
                    parcelObtain.writeInterfaceToken(C4174cd.m6167c("KY29tLmhleXRhcC5vcGVuaWQuSU9wZW5JRA"));
                    parcelObtain.writeString(this.f8469b.getPackageName());
                    parcelObtain.writeString(m6065a());
                    parcelObtain.writeString(C4174cd.m6167c("IT1VJRA"));
                }
                iBinder.transact(1, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                String unused = C4165bv.f8450o = parcelObtain2.readString();
            } catch (Throwable th) {
                try {
                    C4194cx.m6297a(th, "oac", String.valueOf(this.f8470c));
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public final String m6065a() {
            try {
                if (!TextUtils.isEmpty(f8468a)) {
                    return f8468a;
                }
                byte[] bArrDigest = MessageDigest.getInstance(C4174cd.m6167c("IU0hBMQ")).digest(this.f8469b.getPackageManager().getPackageInfo(this.f8469b.getPackageName(), 64).signatures[0].toByteArray());
                StringBuffer stringBuffer = new StringBuffer();
                for (byte b : bArrDigest) {
                    stringBuffer.append(Integer.toHexString((b & 255) | 256).substring(1, 3));
                }
                String string = stringBuffer.toString();
                if (!TextUtils.isEmpty(string)) {
                    f8468a = string;
                }
                return string;
            } catch (Throwable unused) {
                return "";
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m6018a(Context context, int i) {
        try {
            Intent intent = new Intent();
            if (i == 2) {
                intent.setAction(C4174cd.m6167c("WY29tLnVvZGlzLm9wZW5kZXZpY2UuT1BFTklEU19TRVJWSUNF"));
                intent.setPackage(C4174cd.m6167c("UY29tLmh1YXdlaS5od2lk"));
            } else if (i == 4) {
                intent.setClassName(C4174cd.m6167c("WY29tLnNhbXN1bmcuYW5kcm9pZC5kZXZpY2VpZHNlcnZpY2U"), C4174cd.m6167c("QY29tLnNhbXN1bmcuYW5kcm9pZC5kZXZpY2VpZHNlcnZpY2UuRGV2aWNlSWRTZXJ2aWNl"));
            } else if (i == 5) {
                intent.setClassName(C4174cd.m6167c("YY29tLmhleXRhcC5vcGVuaWQ"), C4174cd.m6167c("SY29tLmhleXRhcC5vcGVuaWQuSWRlbnRpZnlTZXJ2aWNl"));
                intent.setAction(C4174cd.m6167c("EYWN0aW9uLmNvbS5oZXl0YXAub3BlbmlkLk9QRU5fSURfU0VSVklDRQ"));
            } else {
                f8451p = true;
                return f8450o;
            }
            c cVar = new c(context, i);
            if (context.bindService(intent, cVar, 1)) {
                int i2 = 0;
                while (i2 < 100 && TextUtils.isEmpty(f8450o)) {
                    i2++;
                    Thread.sleep(15L);
                }
                context.unbindService(cVar);
            }
            return f8450o;
        } catch (Throwable th) {
            C4194cx.m6297a(th, "oa", String.valueOf(i));
            f8451p = true;
            return f8450o;
        }
    }

    /* JADX INFO: renamed from: y */
    public static String m6057y(Context context) {
        try {
            Class<?> cls = Class.forName(C4174cd.m6167c("WY29tLmFuZHJvaWQuaWQuaW1wbC5JZFByb3ZpZGVySW1wbA"));
            Object objInvoke = cls.getMethod(C4174cd.m6167c("MZ2V0T0FJRA"), Context.class).invoke(cls.newInstance(), context);
            if (objInvoke != null) {
                String str = (String) objInvoke;
                f8450o = str;
                return str;
            }
        } catch (Throwable th) {
            C4194cx.m6297a(th, "oa", "xm");
            f8451p = true;
        }
        return f8450o;
    }

    /* JADX INFO: renamed from: z */
    public static String m6058z(Context context) {
        try {
            Cursor cursorQuery = context.getContentResolver().query(Uri.parse(C4174cd.m6167c("QY29udGVudDovL2NvbS52aXZvLnZtcy5JZFByb3ZpZGVyL0lkZW50aWZpZXJJZC9PQUlE")), null, null, null, null);
            if (cursorQuery != null) {
                while (cursorQuery.moveToNext()) {
                    int columnCount = cursorQuery.getColumnCount();
                    int i = 0;
                    while (true) {
                        if (i >= columnCount) {
                            break;
                        }
                        if (C4174cd.m6167c("IdmFsdWU").equals(cursorQuery.getColumnName(i))) {
                            f8450o = cursorQuery.getString(i);
                            break;
                        }
                        i++;
                    }
                }
                cursorQuery.close();
            }
        } catch (Throwable th) {
            f8451p = true;
            C4194cx.m6297a(th, "oa", "vivo");
        }
        return f8450o;
    }

    /* JADX INFO: renamed from: A */
    public static String m6002A(Context context) {
        String strM6167c = C4174cd.m6167c("IeGlhb21p");
        String str = Build.MANUFACTURER;
        if (!strM6167c.equalsIgnoreCase(str)) {
            String strM6167c2 = C4174cd.m6167c("IeGlhb21p");
            String str2 = Build.BRAND;
            if (!strM6167c2.equalsIgnoreCase(str2) && !C4174cd.m6167c("IUkVETUk=").equalsIgnoreCase(str) && !C4174cd.m6167c("IUkVETUk=").equalsIgnoreCase(str2)) {
                if (C4174cd.m6167c("Idml2bw").equalsIgnoreCase(str) || C4174cd.m6167c("Idml2bw").equalsIgnoreCase(str2)) {
                    return m6058z(context);
                }
                if (C4174cd.m6167c("IaHVhd2Vp").equalsIgnoreCase(str) || C4174cd.m6167c("IaHVhd2Vp").equalsIgnoreCase(str2) || C4174cd.m6167c("ISE9OT1I=").equalsIgnoreCase(str)) {
                    return m6018a(context, 2);
                }
                if (C4174cd.m6167c("Mc2Ftc3VuZw").equalsIgnoreCase(str) || C4174cd.m6167c("Mc2Ftc3VuZw").equalsIgnoreCase(str2)) {
                    return m6018a(context, 4);
                }
                if (C4174cd.m6167c("IT1BQTw").equalsIgnoreCase(str) || C4174cd.m6167c("IT1BQTw").equalsIgnoreCase(str2) || C4174cd.m6167c("MT25lUGx1cw").equalsIgnoreCase(str) || C4174cd.m6167c("MT25lUGx1cw").equalsIgnoreCase(str2) || C4174cd.m6167c("IUkVBTE1F").equalsIgnoreCase(str2)) {
                    return m6018a(context, 5);
                }
                f8451p = true;
                return f8450o;
            }
        }
        return m6057y(context);
    }

    /* JADX INFO: renamed from: g */
    public static String m6035g(final Context context) {
        if (f8451p) {
            return "";
        }
        if (!TextUtils.isEmpty(f8450o)) {
            return f8450o;
        }
        if (f8452q) {
            return f8450o;
        }
        if (Looper.getMainLooper() == Looper.myLooper()) {
            C4242es.m6581a().m6585b(new AbstractRunnableC4243et() { // from class: com.amap.api.col.s.bv.2
                @Override // com.amap.api.col.p094s.AbstractRunnableC4243et
                /* JADX INFO: renamed from: a */
                public final void mo5975a() {
                    C4165bv.m6002A(context);
                    C4165bv.m6043k();
                }
            });
            return f8450o;
        }
        f8452q = true;
        return m6002A(context);
    }

    /* JADX INFO: renamed from: h */
    public static String m6037h(Context context) {
        String str;
        if (f8453r) {
            String str2 = f8441a;
            return str2 == null ? "" : str2;
        }
        try {
            str = f8441a;
        } catch (Throwable unused) {
        }
        if (str != null && !"".equals(str)) {
            return f8441a;
        }
        if (m6025b(context, C4174cd.m6167c("WYW5kcm9pZC5wZXJtaXNzaW9uLldSSVRFX1NFVFRJTkdT"))) {
            f8441a = Settings.System.getString(context.getContentResolver(), "mqBRboGZkQPcAkyk");
        }
        if (!TextUtils.isEmpty(f8441a)) {
            f8453r = true;
            return f8441a;
        }
        try {
            String strM6055w = m6055w(context);
            f8441a = strM6055w;
            if (!TextUtils.isEmpty(strM6055w)) {
                f8453r = true;
                return f8441a;
            }
        } catch (Throwable unused2) {
        }
        try {
            f8441a = m6056x(context);
            f8453r = true;
        } catch (Throwable unused3) {
        }
        String str3 = f8441a;
        return str3 == null ? "" : str3;
    }

    /* JADX INFO: renamed from: i */
    public static String m6039i(Context context) {
        if (Build.VERSION.SDK_INT >= 29) {
            return "";
        }
        if (!TextUtils.isEmpty(f8455t)) {
            return f8455t;
        }
        if (f8456u) {
            return f8455t;
        }
        if (!m6025b(context, C4174cd.m6167c("WYW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfUEhPTkVfU1RBVEU="))) {
            return "";
        }
        try {
            String str = (String) C4174cd.m6154a(Build.class, "MZ2V0U2VyaWFs", (Class<?>[]) new Class[0]).invoke(Build.class, new Object[0]);
            f8456u = true;
            return str;
        } catch (Throwable unused) {
            String str2 = f8455t;
            return str2 == null ? "" : str2;
        }
    }

    /* JADX INFO: renamed from: j */
    public static String m6040j(Context context) {
        if (!TextUtils.isEmpty(f8454s)) {
            return f8454s;
        }
        if (f8457v) {
            return f8454s;
        }
        try {
            String string = Settings.Secure.getString(context.getContentResolver(), C4174cd.m6167c(new String(C4183cm.m6236a(13))));
            f8454s = string;
            f8457v = true;
            return string == null ? "" : string;
        } catch (Throwable unused) {
            return f8454s;
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m6025b(Context context, String str) {
        return context != null && context.checkCallingOrSelfPermission(str) == 0;
    }

    /* JADX INFO: renamed from: d */
    public static String m6029d() {
        return f8458w;
    }

    /* JADX INFO: renamed from: e */
    public static String[] m6031e() {
        return new String[]{"", ""};
    }

    /* JADX INFO: renamed from: k */
    public static String m6042k(Context context) {
        TelephonyManager telephonyManagerM6010I;
        if (f8460z) {
            return f8459y;
        }
        try {
            m6015N(context);
            telephonyManagerM6010I = m6010I(context);
        } catch (Throwable unused) {
        }
        if (telephonyManagerM6010I == null) {
            return f8459y;
        }
        String networkOperator = telephonyManagerM6010I.getNetworkOperator();
        if (!TextUtils.isEmpty(networkOperator) && networkOperator.length() >= 3) {
            f8459y = networkOperator.substring(3);
            f8460z = true;
            return f8459y;
        }
        f8460z = true;
        return f8459y;
    }

    /* JADX INFO: renamed from: l */
    public static int m6044l(Context context) {
        try {
            return m6009H(context);
        } catch (Throwable unused) {
            return -1;
        }
    }

    /* JADX INFO: renamed from: m */
    public static int m6045m(Context context) {
        try {
            return m6007F(context);
        } catch (Throwable unused) {
            return -1;
        }
    }

    /* JADX INFO: renamed from: n */
    public static String m6046n(Context context) {
        String str;
        StringBuilder sb;
        try {
            str = f8423A;
        } catch (Throwable unused) {
        }
        if (str != null && !"".equals(str)) {
            return f8423A;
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
        f8423A = sb.toString();
        return f8423A;
    }

    /* JADX INFO: renamed from: o */
    public static String m6047o(Context context) {
        ConnectivityManager connectivityManagerM6008G;
        NetworkInfo activeNetworkInfo;
        try {
            if (!m6025b(context, C4174cd.m6167c("AYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19ORVRXT1JLX1NUQVRF")) || (connectivityManagerM6008G = m6008G(context)) == null || (activeNetworkInfo = connectivityManagerM6008G.getActiveNetworkInfo()) == null) {
                return "";
            }
            return activeNetworkInfo.getTypeName();
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: f */
    public static String m6032f() {
        return f8446i;
    }

    /* JADX INFO: renamed from: p */
    public static String m6048p(Context context) {
        try {
            String strM6034g = m6034g();
            try {
                if (TextUtils.isEmpty(strM6034g)) {
                    strM6034g = m6017a(context);
                }
                if (TextUtils.isEmpty(strM6034g)) {
                    strM6034g = m6037h(context);
                }
                if (TextUtils.isEmpty(strM6034g)) {
                    strM6034g = m6035g(context);
                }
                if (TextUtils.isEmpty(strM6034g)) {
                    strM6034g = m6040j(context);
                }
                return TextUtils.isEmpty(strM6034g) ? m6003B(context) : strM6034g;
            } catch (Throwable unused) {
                return strM6034g;
            }
        } catch (Throwable unused2) {
            return "";
        }
    }

    /* JADX INFO: renamed from: B */
    public static String m6003B(Context context) {
        if (!TextUtils.isEmpty(f8426F)) {
            return f8426F;
        }
        try {
            String strM6350b = C4201dd.m6350b(context, "open_common", "a1", "");
            if (TextUtils.isEmpty(strM6350b)) {
                f8426F = "amap" + UUID.randomUUID().toString().replace("_", "").toLowerCase();
                SharedPreferences.Editor editorM6338a = C4201dd.m6338a(context, "open_common");
                C4201dd.m6345a(editorM6338a, "a1", C4174cd.m6164b(f8426F));
                C4201dd.m6341a(editorM6338a);
            } else {
                f8426F = C4174cd.m6167c(strM6350b);
            }
        } catch (Throwable unused) {
        }
        return f8426F;
    }

    /* JADX INFO: renamed from: g */
    public static String m6034g() {
        return f8424B;
    }

    /* JADX INFO: renamed from: q */
    public static String m6049q(Context context) {
        String str;
        if (Build.VERSION.SDK_INT >= 29) {
            return "";
        }
        try {
            str = f8425C;
        } catch (Throwable unused) {
        }
        if (str != null && !"".equals(str)) {
            return f8425C;
        }
        if (!m6025b(context, C4174cd.m6167c("WYW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfUEhPTkVfU1RBVEU="))) {
            return f8425C;
        }
        TelephonyManager telephonyManagerM6010I = m6010I(context);
        if (telephonyManagerM6010I == null) {
            return "";
        }
        if (f8427H) {
            return f8425C;
        }
        Method methodM6154a = C4174cd.m6154a(telephonyManagerM6010I.getClass(), "QZ2V0TWVpZA==", (Class<?>[]) new Class[0]);
        if (methodM6154a != null) {
            f8425C = (String) methodM6154a.invoke(telephonyManagerM6010I, new Object[0]);
        }
        if (f8425C == null) {
            f8425C = "";
        }
        f8427H = true;
        return f8425C;
    }

    /* JADX INFO: renamed from: r */
    public static String m6050r(Context context) {
        try {
            return m6005D(context);
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: h */
    public static long m6036h() {
        long j = f8428I;
        if (j != 0) {
            return j;
        }
        try {
            StatFs statFs = new StatFs(Environment.getRootDirectory().getAbsolutePath());
            StatFs statFs2 = new StatFs(Environment.getExternalStorageDirectory().getAbsolutePath());
            f8428I = ((statFs.getBlockCountLong() * statFs.getBlockSizeLong()) / 1048576) + ((statFs2.getBlockCountLong() * statFs2.getBlockSizeLong()) / 1048576);
        } catch (Throwable unused) {
        }
        return f8428I;
    }

    /* JADX INFO: renamed from: s */
    public static int m6051s(Context context) {
        int i = f8429J;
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
        f8429J = i2;
        return i2;
    }

    /* JADX INFO: renamed from: i */
    public static String m6038i() {
        if (!TextUtils.isEmpty(f8430K)) {
            return f8430K;
        }
        String property = System.getProperty("os.arch");
        f8430K = property;
        return property;
    }

    /* JADX INFO: renamed from: t */
    public static String m6052t(Context context) {
        try {
            return m6006E(context);
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: C */
    public static boolean m6004C(Context context) {
        int simState;
        TelephonyManager telephonyManagerM6010I = m6010I(context);
        return (telephonyManagerM6010I == null || (simState = telephonyManagerM6010I.getSimState()) == 0 || simState == 1) ? false : true;
    }

    /* JADX INFO: renamed from: D */
    public static String m6005D(Context context) throws IllegalAccessException, InvocationTargetException {
        if (Build.VERSION.SDK_INT >= 29) {
            return "";
        }
        boolean zM6004C = m6004C(context);
        if (f8432M != zM6004C) {
            if (zM6004C) {
                f8431L = "";
                f8433N = false;
            }
            f8432M = zM6004C;
        }
        String str = f8431L;
        if (str != null && !"".equals(str)) {
            return f8431L;
        }
        if (f8433N) {
            return f8431L;
        }
        if (!f8432M) {
            return "";
        }
        if (!m6025b(context, C4174cd.m6167c("WYW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfUEhPTkVfU1RBVEU="))) {
            return f8431L;
        }
        TelephonyManager telephonyManagerM6010I = m6010I(context);
        if (telephonyManagerM6010I == null) {
            return "";
        }
        Method methodM6154a = C4174cd.m6154a(telephonyManagerM6010I.getClass(), "UZ2V0U3Vic2NyaWJlcklk", (Class<?>[]) new Class[0]);
        if (methodM6154a != null) {
            f8431L = (String) methodM6154a.invoke(telephonyManagerM6010I, new Object[0]);
        }
        if (f8431L == null) {
            f8431L = "";
        }
        f8433N = true;
        return f8431L;
    }

    /* JADX INFO: renamed from: E */
    public static String m6006E(Context context) {
        if (f8435P) {
            return f8434O;
        }
        m6015N(context);
        if (!m6025b(context, C4174cd.m6167c("WYW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfUEhPTkVfU1RBVEU="))) {
            return f8434O;
        }
        TelephonyManager telephonyManagerM6010I = m6010I(context);
        if (telephonyManagerM6010I == null) {
            return f8434O;
        }
        String simOperatorName = telephonyManagerM6010I.getSimOperatorName();
        f8434O = simOperatorName;
        if (TextUtils.isEmpty(simOperatorName)) {
            f8434O = telephonyManagerM6010I.getNetworkOperatorName();
        }
        f8435P = true;
        return f8434O;
    }

    /* JADX INFO: renamed from: F */
    public static int m6007F(Context context) {
        if (f8437R) {
            return f8436Q;
        }
        m6015N(context);
        if (context == null || !m6025b(context, C4174cd.m6167c("AYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19ORVRXT1JLX1NUQVRF"))) {
            return f8436Q;
        }
        ConnectivityManager connectivityManagerM6008G = m6008G(context);
        if (connectivityManagerM6008G == null) {
            return f8436Q;
        }
        NetworkInfo activeNetworkInfo = connectivityManagerM6008G.getActiveNetworkInfo();
        if (activeNetworkInfo == null) {
            f8437R = true;
            return f8436Q;
        }
        int type = activeNetworkInfo.getType();
        f8436Q = type;
        f8437R = true;
        return type;
    }

    /* JADX INFO: renamed from: G */
    public static ConnectivityManager m6008G(Context context) {
        return (ConnectivityManager) context.getSystemService("connectivity");
    }

    /* JADX INFO: renamed from: H */
    public static int m6009H(Context context) {
        if (f8439T) {
            return f8438S;
        }
        m6015N(context);
        if (!m6025b(context, C4174cd.m6167c("WYW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfUEhPTkVfU1RBVEU="))) {
            return f8438S;
        }
        TelephonyManager telephonyManagerM6010I = m6010I(context);
        if (telephonyManagerM6010I == null) {
            return f8438S;
        }
        int networkType = telephonyManagerM6010I.getNetworkType();
        f8438S = networkType;
        f8439T = true;
        return networkType;
    }

    /* JADX INFO: renamed from: I */
    public static TelephonyManager m6010I(Context context) {
        return (TelephonyManager) context.getSystemService("phone");
    }

    /* JADX INFO: renamed from: J */
    public static String m6011J(Context context) {
        String strM6012K;
        if (!f8443c) {
            return "";
        }
        try {
            strM6012K = m6012K(context);
        } catch (Throwable unused) {
            strM6012K = null;
        }
        if (!TextUtils.isEmpty(strM6012K)) {
            try {
                byte[] bytes = C4174cd.m6167c("MAAAAAAAAAAAAAAAAAAAAAA").getBytes("UTF-8");
                return new String(C4166bw.m6070a(C4174cd.m6167c("HYW1hcGFkaXVhbWFwYWRpdWFtYXBhZGl1YW1hcGFkaXU").getBytes("UTF-8"), C4166bw.m6072b(strM6012K), bytes), "UTF-8");
            } catch (Throwable unused2) {
                f8443c = false;
                return "";
            }
        }
        f8443c = false;
        return "";
    }

    /* JADX INFO: renamed from: K */
    public static String m6012K(Context context) {
        String strM6013L;
        try {
            strM6013L = m6013L(context);
        } catch (Throwable unused) {
            strM6013L = "";
        }
        return !TextUtils.isEmpty(strM6013L) ? strM6013L : context == null ? "" : context.getSharedPreferences(C4174cd.m6167c("SU2hhcmVkUHJlZmVyZW5jZUFkaXU"), 0).getString(C4169bz.m6091a(C4174cd.m6167c("RYW1hcF9kZXZpY2VfYWRpdQ")), "");
    }

    /* JADX INFO: renamed from: L */
    public static String m6013L(Context context) {
        RandomAccessFile randomAccessFile;
        byte[] bArr;
        ByteArrayOutputStream byteArrayOutputStream;
        String[] strArrSplit;
        if (!m6025b(context, C4174cd.m6167c("EYW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfRVhURVJOQUxfU1RPUkFHRQ=="))) {
            return "";
        }
        String strM6091a = C4169bz.m6091a(C4174cd.m6167c("LYW1hcF9kZXZpY2VfYWRpdQ"));
        String strM6014M = m6014M(context);
        if (TextUtils.isEmpty(strM6014M)) {
            return "";
        }
        File file = new File(strM6014M + File.separator + C4174cd.m6167c("KYmFja3Vwcw"), C4174cd.m6167c("MLmFkaXU"));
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
                    m6021a(byteArrayOutputStream2);
                }
                m6021a(randomAccessFile);
            }
            String str = new String(byteArrayOutputStream.toByteArray(), "UTF-8");
            if (!TextUtils.isEmpty(str) && str.contains(C4174cd.m6167c("SIw")) && (strArrSplit = str.split(C4174cd.m6167c("SIw"))) != null && strArrSplit.length == 2 && TextUtils.equals(strM6091a, strArrSplit[0])) {
                String str2 = strArrSplit[1];
                m6021a(byteArrayOutputStream);
                m6021a(randomAccessFile);
                return str2;
            }
            m6021a(byteArrayOutputStream);
            m6021a(randomAccessFile);
        }
        return "";
    }

    /* JADX INFO: renamed from: a */
    public static void m6021a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: M */
    public static String m6014M(Context context) {
        try {
            StorageManager storageManager = (StorageManager) context.getSystemService(WXStorageModule.NAME);
            Class<?> cls = Class.forName(C4174cd.m6167c("SYW5kcm9pZC5vcy5zdG9yYWdlLlN0b3JhZ2VWb2x1bWU"));
            Method method = storageManager.getClass().getMethod(C4174cd.m6167c("MZ2V0Vm9sdW1lTGlzdA"), new Class[0]);
            Method method2 = cls.getMethod(C4174cd.m6167c("FZ2V0UGF0aA"), new Class[0]);
            Method method3 = cls.getMethod(C4174cd.m6167c("DaXNSZW1vdmFibGU"), new Class[0]);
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

    /* JADX INFO: renamed from: j */
    public static void m6041j() {
        f8436Q = -1;
        f8437R = false;
        f8438S = -1;
        f8439T = false;
        f8434O = "";
        f8435P = false;
        f8459y = "";
        f8460z = false;
    }

    /* JADX INFO: renamed from: com.amap.api.col.s.bv$b */
    /* JADX INFO: compiled from: DeviceInfo.java */
    public static class b {

        /* JADX INFO: renamed from: a */
        public static Context f8463a;

        /* JADX INFO: renamed from: c */
        public static ConnectivityManager f8464c;

        /* JADX INFO: renamed from: d */
        public static NetworkRequest f8465d;

        /* JADX INFO: renamed from: e */
        public static ConnectivityManager.NetworkCallback f8466e;

        @SuppressLint({"WrongConstant"})
        /* JADX INFO: renamed from: a */
        public final void m6064a(Context context) {
            if (C4165bv.m6025b(context, C4174cd.m6167c("AYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19ORVRXT1JLX1NUQVRF")) && context != null && f8464c == null) {
                ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                f8464c = connectivityManager;
                if (connectivityManager != null) {
                    f8465d = new NetworkRequest.Builder().addCapability(0).addCapability(1).build();
                    ConnectivityManager.NetworkCallback networkCallback = new ConnectivityManager.NetworkCallback() { // from class: com.amap.api.col.s.bv.b.2
                        @Override // android.net.ConnectivityManager.NetworkCallback
                        public final void onLost(Network network) {
                            super.onLost(network);
                            C4165bv.m6041j();
                        }

                        @Override // android.net.ConnectivityManager.NetworkCallback
                        public final void onAvailable(Network network) {
                            super.onAvailable(network);
                            C4165bv.m6041j();
                        }
                    };
                    f8466e = networkCallback;
                    f8464c.registerNetworkCallback(f8465d, networkCallback);
                    f8463a = context;
                }
            }
        }
    }

    /* JADX INFO: renamed from: N */
    public static synchronized b m6015N(Context context) {
        try {
            if (f8440U == null) {
                if (context == null) {
                    return null;
                }
                b bVar = new b();
                f8440U = bVar;
                bVar.m6064a(context.getApplicationContext());
            }
            return f8440U;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: u */
    public static String m6053u(Context context) {
        try {
            if (TextUtils.isEmpty(f8448m)) {
                f8448m = C4181ck.m6227a(context);
            }
        } catch (Throwable unused) {
        }
        return f8448m;
    }
}
