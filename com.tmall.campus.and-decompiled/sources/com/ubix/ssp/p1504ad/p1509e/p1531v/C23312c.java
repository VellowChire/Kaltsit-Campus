package com.ubix.ssp.p1504ad.p1509e.p1531v;

import android.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.telephony.ServiceState;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.webkit.WebSettings;
import android.widget.LinearLayout;
import com.ali.user.open.core.context.KernelContext;
import com.alipay.sdk.p048m.p053c.C3657a;
import com.alipay.sdk.p048m.p071l.C3722b;
import com.alipay.sdk.p048m.p087u.C3781i;
import com.anythink.core.common.p119f.C4582g;
import com.huawei.hms.common.PackageConstants;
import com.kuaishou.weapon.p887p0.C12995g;
import com.taobao.android.dinamicx.widget.DXRecyclerLayout;
import com.taobao.android.weex_framework.util.AtomString;
import com.ubix.ssp.p1504ad.p1508d.C23158b;
import com.ubix.ssp.p1504ad.p1509e.p1518q.AbstractC23206e;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1527a.C23241a;
import com.ubix.ssp.p1504ad.p1509e.p1530u.AbstractViewOnClickListenerC23267f;
import com.ubix.ssp.p1504ad.p1509e.p1530u.ViewOnClickListenerC23262a;
import com.ubix.ssp.p1504ad.p1509e.p1530u.ViewOnClickListenerC23264c;
import com.ubix.ssp.p1504ad.p1509e.p1530u.ViewOnClickListenerC23265d;
import com.ubix.ssp.p1504ad.p1509e.p1530u.ViewOnClickListenerC23266e;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1548b0.C23311c;
import com.ubixnow.ooooo.oO00OOOo;
import java.io.File;
import java.io.FileFilter;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.c */
/* JADX INFO: loaded from: classes7.dex */
public class C23312c {

    /* JADX INFO: renamed from: a */
    public static Context f72762a = null;

    /* JADX INFO: renamed from: b */
    public static int f72763b = 0;

    /* JADX INFO: renamed from: c */
    public static String f72764c = "";

    /* JADX INFO: renamed from: w */
    private static boolean f72784w;

    /* JADX INFO: renamed from: d */
    public static Executor f72765d = Executors.newFixedThreadPool(1);

    /* JADX INFO: renamed from: e */
    public static ScheduledExecutorService f72766e = Executors.newScheduledThreadPool(1);

    /* JADX INFO: renamed from: f */
    private static HashMap<String, Long> f72767f = new HashMap<>();

    /* JADX INFO: renamed from: g */
    private static String f72768g = "";

    /* JADX INFO: renamed from: h */
    public static Executor f72769h = m80037x();

    /* JADX INFO: renamed from: i */
    private static String f72770i = "";

    /* JADX INFO: renamed from: j */
    private static String f72771j = "";

    /* JADX INFO: renamed from: k */
    private static String f72772k = "";

    /* JADX INFO: renamed from: l */
    public static long f72773l = 0;

    /* JADX INFO: renamed from: m */
    public static String f72774m = "";

    /* JADX INFO: renamed from: n */
    public static int f72775n = -1;

    /* JADX INFO: renamed from: o */
    private static String f72776o = "";

    /* JADX INFO: renamed from: p */
    private static String f72777p = "";

    /* JADX INFO: renamed from: q */
    private static String f72778q = "";

    /* JADX INFO: renamed from: r */
    private static String f72779r = "";

    /* JADX INFO: renamed from: s */
    private static String f72780s = "";

    /* JADX INFO: renamed from: t */
    private static String f72781t = "";

    /* JADX INFO: renamed from: u */
    private static int f72782u = -1;

    /* JADX INFO: renamed from: v */
    private static int f72783v = 0;

    /* JADX INFO: renamed from: x */
    public static String f72785x = "0";

    /* JADX INFO: renamed from: y */
    public static String f72786y = "0";

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.c$a */
    public static class a implements ThreadFactory {
        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "Ubix.ResourceLoadThread");
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.c$b */
    public class b implements FileFilter {
        @Override // java.io.FileFilter
        public boolean accept(File file) {
            return Pattern.matches("cpu[0-9]", file.getName());
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.c$c */
    public static class c implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f72787a;

        public c(Context context) {
            this.f72787a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                C23319j.m80099a(C23319j.m80107e(this.f72787a).getAbsolutePath(), 104857600L);
                C23319j.m80099a(C23319j.m80108f(this.f72787a).getAbsolutePath(), 209715200L);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.c$d */
    public static class d implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            C23312c.m80034u();
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.c$e */
    public static class e implements Runnable {

        /* JADX INFO: renamed from: a */
        private int f72788a = 0;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ f f72789b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ ArrayList f72790c;

        public e(f fVar, ArrayList arrayList) {
            this.f72789b = fVar;
            this.f72790c = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                int iM80210a = new C23328s().m80210a(C23312c.f72762a);
                if (iM80210a != 0) {
                    int i = this.f72788a + 1;
                    this.f72788a = i;
                    if (i <= 20) {
                        return;
                    }
                }
                f fVar = this.f72789b;
                if (fVar != null) {
                    fVar.mo80040a(iM80210a, this.f72788a);
                }
                if (this.f72790c.get(0) != null) {
                    ((ScheduledFuture) this.f72790c.get(0)).cancel(true);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.c$f */
    public interface f {
        /* JADX INFO: renamed from: a */
        void mo80040a(int i, int i2);
    }

    private C23312c() {
    }

    /* JADX INFO: renamed from: A */
    public static int m79969A() {
        try {
            int i = f72763b;
            if (i != 0) {
                return i;
            }
            Class<?> cls = Class.forName("com.huawei.system.BuildEx");
            if ("harmony".equalsIgnoreCase(cls.getMethod("getOsBrand", new Class[0]).invoke(cls, new Object[0]).toString())) {
                f72763b = 3;
                return 3;
            }
        } catch (Throwable unused) {
        }
        f72763b = 1;
        return 1;
    }

    @SuppressLint({"MissingPermission"})
    /* JADX INFO: renamed from: a */
    private static int m79970a(Context context, int i) {
        ServiceState serviceState;
        if (!C23158b.m78962a().isCanUsePhoneState() || context.checkSelfPermission("android.permission.READ_PHONE_STATE") != 0) {
            return i;
        }
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            int iM80030q = m80030q();
            if (iM80030q == -1) {
                serviceState = telephonyManager.getServiceState();
            } else {
                try {
                    Method declaredMethod = TelephonyManager.class.getDeclaredMethod("getServiceStateForSubscriber", Integer.TYPE);
                    declaredMethod.setAccessible(true);
                    serviceState = (ServiceState) declaredMethod.invoke(telephonyManager, Integer.valueOf(iM80030q));
                } catch (Throwable unused) {
                    serviceState = telephonyManager.getServiceState();
                }
            }
            if (serviceState == null) {
                return i;
            }
            if (m80017h(serviceState.toString())) {
                return 20;
            }
            return i;
        } catch (Exception unused2) {
            return i;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Activity m79971a() {
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread");
            Object objInvoke = cls.getMethod("currentActivityThread", new Class[0]).invoke(null, new Object[0]);
            Field declaredField = cls.getDeclaredField("mActivities");
            declaredField.setAccessible(true);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        for (Object obj : ((Map) declaredField.get(objInvoke)).values()) {
            Class<?> cls2 = obj.getClass();
            Field declaredField2 = cls2.getDeclaredField("paused");
            declaredField2.setAccessible(true);
            if (!declaredField2.getBoolean(obj)) {
                Field declaredField3 = cls2.getDeclaredField("activity");
                declaredField3.setAccessible(true);
                return (Activity) declaredField3.get(obj);
            }
            return null;
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static Drawable m79972a(Context context, int i, int i2) {
        float f2 = i2;
        float[] fArr = {f2, f2, f2, f2, f2, f2, f2, f2};
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i);
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadii(fArr);
        return gradientDrawable;
    }

    /* JADX INFO: renamed from: a */
    public static Drawable m79973a(Context context, int i, int i2, int i3) {
        float f2 = i2;
        float[] fArr = {f2, f2, f2, f2, f2, f2, f2, f2};
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i);
        gradientDrawable.setCornerRadii(fArr);
        gradientDrawable.setStroke(4, i3);
        return gradientDrawable;
    }

    /* JADX INFO: renamed from: a */
    public static Drawable m79974a(Context context, int i, int i2, int i3, int i4) {
        float f2 = i2;
        float[] fArr = {f2, f2, f2, f2, f2, f2, f2, f2};
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i);
        gradientDrawable.setCornerRadii(fArr);
        gradientDrawable.setStroke(i4, i3);
        return gradientDrawable;
    }

    /* JADX INFO: renamed from: a */
    public static GradientDrawable m79975a(int i, int i2, int i3) {
        return m79976a(i, i2, i3, GradientDrawable.Orientation.TOP_BOTTOM);
    }

    /* JADX INFO: renamed from: a */
    public static GradientDrawable m79976a(int i, int i2, int i3, GradientDrawable.Orientation orientation) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setOrientation(orientation);
        gradientDrawable.setGradientType(0);
        gradientDrawable.setColors(new int[]{i, i2});
        float f2 = i3;
        gradientDrawable.setCornerRadii(new float[]{f2, f2, f2, f2, f2, f2, f2, f2});
        return gradientDrawable;
    }

    /* JADX INFO: renamed from: a */
    public static SpannableStringBuilder m79977a(String str, String str2, String str3) {
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        map.put("color", str3);
        map.put(AtomString.ATOM_EXT_match, str2);
        map.put("type", "color");
        arrayList.add(map);
        return m79978a(str, (ArrayList<HashMap<String, String>>) arrayList);
    }

    /* JADX INFO: renamed from: a */
    public static SpannableStringBuilder m79978a(String str, ArrayList<HashMap<String, String>> arrayList) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        if (arrayList != null) {
            try {
                if (!arrayList.isEmpty()) {
                    for (HashMap<String, String> map : arrayList) {
                        String str2 = map.get(AtomString.ATOM_EXT_match);
                        String str3 = map.get("type");
                        String str4 = map.get("color");
                        Pattern patternCompile = Pattern.compile(str2);
                        ArrayList arrayList2 = new ArrayList();
                        Matcher matcher = patternCompile.matcher(str);
                        boolean z = false;
                        while (matcher.find()) {
                            String strReplace = matcher.group().replace("{", "").replace(C3781i.f5608d, "");
                            int i = 0;
                            while (str.indexOf(strReplace, i) != -1) {
                                int iIndexOf = str.indexOf(strReplace, i);
                                int length = strReplace.length() + iIndexOf;
                                arrayList2.add(Integer.valueOf(iIndexOf));
                                arrayList2.add(Integer.valueOf(length));
                                i = length;
                            }
                            z = true;
                        }
                        if (z && arrayList2.size() % 2 == 0) {
                            Object styleSpan = null;
                            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                                if (str3.equals("color")) {
                                    styleSpan = new ForegroundColorSpan(Color.parseColor(str4));
                                } else if (str3.equals("bold")) {
                                    styleSpan = new StyleSpan(1);
                                }
                                int i3 = i2 * 2;
                                int i4 = i3 + 1;
                                if (i4 < arrayList2.size() && ((Integer) arrayList2.get(i3)).intValue() <= str.length() && ((Integer) arrayList2.get(i4)).intValue() <= str.length()) {
                                    spannableStringBuilder.setSpan(styleSpan, ((Integer) arrayList2.get(i3)).intValue(), ((Integer) arrayList2.get(i4)).intValue(), 34);
                                }
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return spannableStringBuilder;
    }

    /* JADX INFO: renamed from: a */
    public static String m79979a(Context context) {
        String strM80001c;
        long jM80007e = m80007e("getHmsVersionCode");
        if (jM80007e != 0) {
            return f72780s;
        }
        if (System.currentTimeMillis() - jM80007e > C23158b.f71794m) {
            m80019i("getHmsVersionCode");
            if (!TextUtils.isEmpty(f72780s)) {
                return f72780s;
            }
            try {
                strM80001c = m80001c(context, "com.huawei.hwid");
            } catch (Exception unused) {
                strM80001c = "";
            }
        } else {
            strM80001c = "";
        }
        if (TextUtils.isEmpty(strM80001c)) {
            return f72780s;
        }
        f72780s = strM80001c;
        return strM80001c;
    }

    /* JADX INFO: renamed from: a */
    public static String m79980a(Context context, String str) {
        try {
            PackageInfo packageArchiveInfo = context.getPackageManager().getPackageArchiveInfo(str, 1);
            if (packageArchiveInfo == null) {
                return "";
            }
            ApplicationInfo applicationInfo = packageArchiveInfo.applicationInfo;
            applicationInfo.sourceDir = str;
            applicationInfo.publicSourceDir = str;
            return applicationInfo.packageName;
        } catch (Exception unused) {
            C23329t.m80212a("this file is not valid apk");
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m79981a(C23241a.b bVar) {
        if (bVar == null || !bVar.ubixReswitch) {
            return null;
        }
        return bVar.ubixRepkg;
    }

    /* JADX INFO: renamed from: a */
    public static String m79982a(String str) {
        try {
            return String.valueOf(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(str).getTime() / 1000);
        } catch (ParseException e2) {
            e2.printStackTrace();
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m79983a(boolean z) {
        try {
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (!z) {
            return f72777p;
        }
        long jM80007e = m80007e("getAndroidId");
        if (jM80007e != 0) {
            return f72777p;
        }
        if (System.currentTimeMillis() - jM80007e > C23158b.f71794m) {
            m80019i("getAndroidId");
            String string = Settings.Secure.getString(f72762a.getContentResolver(), "android_id");
            f72777p = string;
            if (TextUtils.isEmpty(string)) {
                f72777p = "";
            } else {
                C23330u.m80227a(m80008e(), "ubix_sp_seed", "android_id_expired", System.currentTimeMillis() + 864000000);
                C23330u.m80232b(m80008e(), "ubix_sp_seed", "android_id", Base64.encodeToString(f72777p.getBytes(), 10));
            }
        }
        return f72777p;
    }

    /* JADX INFO: renamed from: a */
    public static void m79984a(Context context, String str, String str2) {
        C23329t.m80216b("--url:" + str);
        try {
            Intent intentM79999c = m79999c(str);
            if (!TextUtils.isEmpty(str2)) {
                intentM79999c.putExtra("android.intent.extra.REFERRER", Uri.parse("android-app://" + str2));
            }
            context.startActivity(intentM79999c);
            C23329t.m80216b("has app deepLink jump success");
        } catch (Exception e2) {
            C23329t.m80220d("no app deepLink jump failed");
            C23329t.m80220d(e2.toString());
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m79985a(f fVar) {
        try {
            if (f72766e == null) {
                f72766e = Executors.newScheduledThreadPool(1);
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(f72766e.scheduleAtFixedRate(new e(fVar, arrayList), 0L, 500L, TimeUnit.MILLISECONDS));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m79986a(Activity activity) {
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread");
            Object objInvoke = cls.getMethod("currentActivityThread", new Class[0]).invoke(null, new Object[0]);
            Field declaredField = cls.getDeclaredField("mActivities");
            declaredField.setAccessible(true);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        for (Object obj : ((Map) declaredField.get(objInvoke)).values()) {
            Class<?> cls2 = obj.getClass();
            cls2.getDeclaredField(DXRecyclerLayout.LOAD_MORE_STOPED).setAccessible(true);
            Field declaredField2 = cls2.getDeclaredField("activity");
            declaredField2.setAccessible(true);
            if (((Activity) declaredField2.get(obj)) == activity) {
                return !r5.getBoolean(obj);
            }
            return false;
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m79987a(Context context, Intent intent) {
        try {
            return !context.getPackageManager().queryIntentActivities(intent, 0).isEmpty();
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0015 A[Catch: Exception -> 0x0100, TRY_LEAVE, TryCatch #0 {Exception -> 0x0100, blocks: (B:44:0x00fc, B:10:0x0015, B:9:0x0012, B:3:0x0003, B:5:0x0007, B:32:0x00a7, B:34:0x00ad, B:42:0x00ca, B:38:0x00b7, B:40:0x00bf, B:41:0x00c5), top: B:49:0x0003, inners: #1, #3 }] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v5, types: [android.view.View, android.widget.RelativeLayout, com.ubix.ssp.ad.e.u.f] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r11v6, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r4v1, types: [android.app.Dialog] */
    /* JADX WARN: Type inference failed for: r6v3, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r7v3, types: [android.view.View, android.widget.RelativeLayout, com.ubix.ssp.ad.e.u.f] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r8v0, types: [android.app.Dialog] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m79988a(Context context, Bundle bundle, AbstractViewOnClickListenerC23267f.a aVar) {
        try {
            try {
            } catch (Throwable th) {
                th.printStackTrace();
            }
            if (context instanceof Activity) {
                if (((Activity) context).isFinishing()) {
                    context = m79971a();
                }
                if (context == null) {
                    return false;
                }
                try {
                    try {
                        int i = bundle.getInt("TYPE", 0);
                        ?? viewOnClickListenerC23266e = i == 1 ? new ViewOnClickListenerC23266e(context) : i == 0 ? new ViewOnClickListenerC23262a(context) : i == 4 ? new ViewOnClickListenerC23264c(context) : new ViewOnClickListenerC23265d(context);
                        ?? dialog = new Dialog(context, R.style.Theme.DeviceDefault.Light.Dialog.NoActionBar);
                        if (i == 4) {
                            if (dialog.getWindow() != null) {
                                GradientDrawable gradientDrawable = new GradientDrawable();
                                gradientDrawable.setShape(0);
                                gradientDrawable.setColor(-1);
                                gradientDrawable.setStroke(2, Color.parseColor("#ffffff"));
                                gradientDrawable.setCornerRadius(8.0f);
                                dialog.getWindow().setBackgroundDrawable(gradientDrawable);
                            }
                            dialog.setCanceledOnTouchOutside(true);
                            dialog.setCancelable(true);
                        } else {
                            dialog.setCanceledOnTouchOutside(false);
                            dialog.setCancelable(false);
                        }
                        ?? linearLayout = new LinearLayout(m80008e());
                        linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                        linearLayout.addView(viewOnClickListenerC23266e);
                        linearLayout.setGravity(17);
                        dialog.setContentView(linearLayout);
                        dialog.show();
                        viewOnClickListenerC23266e.mo79815a(dialog, aVar);
                        viewOnClickListenerC23266e.setData(bundle);
                        viewOnClickListenerC23266e.requestLayout();
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        return false;
                    }
                } catch (Throwable unused) {
                    int i2 = bundle.getInt("TYPE", 0);
                    ?? viewOnClickListenerC23266e2 = i2 == 1 ? new ViewOnClickListenerC23266e(context) : i2 == 0 ? new ViewOnClickListenerC23262a(context) : i2 == 4 ? new ViewOnClickListenerC23264c(context) : new ViewOnClickListenerC23265d(context);
                    ?? dialog2 = new Dialog(context);
                    ?? linearLayout2 = new LinearLayout(m80008e());
                    linearLayout2.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                    linearLayout2.addView(viewOnClickListenerC23266e2);
                    linearLayout2.setGravity(17);
                    dialog2.setContentView(linearLayout2);
                    dialog2.setCancelable(false);
                    dialog2.setCanceledOnTouchOutside(false);
                    dialog2.show();
                    viewOnClickListenerC23266e2.mo79815a(dialog2, aVar);
                    viewOnClickListenerC23266e2.setData(bundle);
                    viewOnClickListenerC23266e2.requestLayout();
                }
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m79989a(C23241a.a aVar) {
        if (aVar == null) {
            return false;
        }
        return m79991a(aVar.ubixDownloadUrl, aVar.ubixAppName, aVar.ubixDownAppVersion, aVar.ubixAppPublisher, aVar.ubixPermissionLink, aVar.ubixPrivacyLink, aVar.ubixIntroduceLink);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m79990a(String str, String str2) {
        try {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            Intent launchIntentForPackage = f72762a.getPackageManager().getLaunchIntentForPackage(str);
            if (!TextUtils.isEmpty(str2)) {
                launchIntentForPackage.putExtra("android.intent.extra.REFERRER", Uri.parse("android-app://" + str));
            }
            launchIntentForPackage.addFlags(805339136);
            f72762a.startActivity(launchIntentForPackage);
            return true;
        } catch (Exception e2) {
            C23329t.m80221d("isCanPackageNameLaunch", "Exception " + e2.getMessage());
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m79991a(String... strArr) {
        if (strArr == null) {
            return false;
        }
        for (String str : strArr) {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static int m79992b(boolean z) {
        if (!z) {
            return 0;
        }
        try {
            if (f72782u == -1) {
                long jM80007e = m80007e("getCarrierCode");
                if (C23311c.m79968a(f72762a, "android.permission.READ_PHONE_STATE") && System.currentTimeMillis() - jM80007e > C23158b.f71794m) {
                    m80019i("getCarrierCode");
                    int i = Integer.parseInt(((TelephonyManager) f72762a.getSystemService("phone")).getSimOperator());
                    f72782u = i;
                    return i;
                }
                f72782u = 0;
            }
            return f72782u;
        } catch (Exception unused) {
            f72782u = 0;
            return 0;
        }
    }

    /* JADX INFO: renamed from: b */
    private static PackageInfo m79993b(Context context, String str) {
        PackageManager packageManager;
        try {
            if (!TextUtils.isEmpty(str) && context != null && (packageManager = context.getPackageManager()) != null) {
                return packageManager.getPackageInfo(str, 128);
            }
        } catch (Exception unused) {
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static Bitmap m79994b(String str) {
        try {
            new BitmapFactory.Options().inPreferredConfig = Bitmap.Config.RGB_565;
            try {
                AbstractC23206e.m79414b().mo79402c(str);
                Bitmap bitmapMo79401b = AbstractC23206e.m79414b().mo79401b(str);
                return C23318i.m80093a(Bitmap.createScaledBitmap(bitmapMo79401b, bitmapMo79401b.getWidth() / 50, bitmapMo79401b.getHeight() / 50, false), 5, false);
            } catch (Exception e2) {
                e2.printStackTrace();
                return null;
            }
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m79995b() {
        try {
            if (!TextUtils.isEmpty(f72772k)) {
                return f72772k;
            }
            PackageManager packageManager = f72762a.getPackageManager();
            return packageManager.getApplicationInfo(f72762a.getPackageName(), 128).loadLabel(packageManager).toString();
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m79996b(Context context) {
        String strM80001c;
        long jM80007e = m80007e("getHuaweiAgVersionCode");
        if (jM80007e != 0) {
            return f72779r;
        }
        if (System.currentTimeMillis() - jM80007e > C23158b.f71794m) {
            m80019i("getHuaweiAgVersionCode");
            if (!TextUtils.isEmpty(f72779r)) {
                return f72779r;
            }
            try {
                strM80001c = m80001c(context, PackageConstants.SERVICES_PACKAGE_APPMARKET);
            } catch (Exception unused) {
                strM80001c = "";
            }
        } else {
            strM80001c = "";
        }
        if (TextUtils.isEmpty(strM80001c)) {
            return f72779r;
        }
        f72779r = strM80001c;
        return strM80001c;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0012  */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m79997b(Context context, Bundle bundle, AbstractViewOnClickListenerC23267f.a aVar) {
        try {
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (context instanceof Activity) {
            if (((Activity) context).isFinishing()) {
                context = m79971a();
            }
        }
        if (context == null) {
            return false;
        }
        try {
            int i = bundle.getInt("TYPE", 0);
            AbstractViewOnClickListenerC23267f viewOnClickListenerC23266e = i == 1 ? new ViewOnClickListenerC23266e(context) : i == 0 ? new ViewOnClickListenerC23262a(context) : i == 2 ? new ViewOnClickListenerC23265d(context) : null;
            C23320k c23320k = new C23320k(viewOnClickListenerC23266e, -2, -2);
            c23320k.m80118b(((Activity) context).getWindow().getDecorView(), 17);
            viewOnClickListenerC23266e.mo79816a(c23320k, aVar);
            viewOnClickListenerC23266e.setData(bundle);
            return true;
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    @SuppressLint({"MissingPermission"})
    /* JADX INFO: renamed from: c */
    public static int m79998c(Context context) {
        int networkType;
        try {
            if (!C23158b.m78962a().isCanUsePhoneState() || context.checkSelfPermission("android.permission.READ_PHONE_STATE") != 0) {
                return 0;
            }
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            int iM80030q = m80030q();
            if (iM80030q == -1) {
                networkType = telephonyManager.getNetworkType();
            } else {
                try {
                    Method declaredMethod = TelephonyManager.class.getDeclaredMethod("getDataNetworkType", Integer.TYPE);
                    declaredMethod.setAccessible(true);
                    networkType = ((Integer) declaredMethod.invoke(telephonyManager, Integer.valueOf(iM80030q))).intValue();
                } catch (Throwable unused) {
                    networkType = telephonyManager.getNetworkType();
                }
            }
            return networkType == 13 ? m79970a(context, networkType) : networkType;
        } catch (Throwable unused2) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: c */
    public static Intent m79999c(String str) {
        Intent intent = new Intent();
        intent.setAction("android.intent.action.VIEW");
        intent.addFlags(805339136);
        intent.setData(Uri.parse(str));
        return intent;
    }

    /* JADX INFO: renamed from: c */
    public static String m80000c() {
        try {
            if ("0".equals(f72785x)) {
                if (f72785x.contains(KernelContext.TAG)) {
                    return "";
                }
                if (!"0".equals(f72785x)) {
                    return f72785x.trim();
                }
                String strM80092a = new C23317h().m80091a("cat /proc/sys/kernel/random/boot_id", 1000).m80092a();
                f72785x = strM80092a;
                if (strM80092a.contains(KernelContext.TAG)) {
                    f72785x = KernelContext.TAG;
                    return "";
                }
            }
            return f72785x.trim();
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }

    /* JADX INFO: renamed from: c */
    private static String m80001c(Context context, String str) {
        PackageInfo packageInfoM79993b = m79993b(context, str);
        if (packageInfoM79993b == null) {
            return null;
        }
        return String.valueOf(packageInfoM79993b.versionCode);
    }

    /* JADX INFO: renamed from: c */
    public static String m80002c(boolean z) {
        String str;
        if (!z) {
            f72781t = "0";
            return "0";
        }
        if (TextUtils.isEmpty(f72781t)) {
            try {
                if (!C23311c.m79968a(f72762a, "android.permission.READ_PHONE_STATE")) {
                    f72781t = "0";
                    return "0";
                }
                long jM80007e = m80007e("getSimOperatorType");
                if (TextUtils.isEmpty(f72781t) && System.currentTimeMillis() - jM80007e > C23158b.f71794m) {
                    m80019i("getSimOperatorType");
                    String simOperator = ((TelephonyManager) f72762a.getSystemService("phone")).getSimOperator();
                    if ("46001".equals(simOperator) || "46006".equals(simOperator) || "46009".equals(simOperator)) {
                        str = "2";
                    } else if ("46000".equals(simOperator) || "46002".equals(simOperator) || "46004".equals(simOperator) || "46007".equals(simOperator)) {
                        str = "1";
                    } else {
                        if (!"46003".equals(simOperator) && !"46005".equals(simOperator) && !"46011".equals(simOperator)) {
                            f72781t = "0";
                        }
                        str = "3";
                    }
                    f72781t = str;
                }
            } catch (Exception e2) {
                f72781t = "0";
                e2.printStackTrace();
            }
        }
        return f72781t;
    }

    /* JADX INFO: renamed from: d */
    public static int m80003d(Context context) {
        try {
            return context.getApplicationContext().getPackageManager().getApplicationInfo(m80027n(), 0).icon;
        } catch (Exception e2) {
            e2.printStackTrace();
            return R.drawable.stat_sys_download;
        }
    }

    /* JADX INFO: renamed from: d */
    public static String m80004d() {
        try {
            if (!TextUtils.isEmpty(f72776o)) {
                return f72776o;
            }
            String string = f72762a.getSharedPreferences("device_info", 0).getString(oO00OOOo.OooO0o, null);
            if (!TextUtils.isEmpty(string)) {
                return string;
            }
            SharedPreferences sharedPreferences = f72762a.getSharedPreferences("ubix_sp_fake_seed", 0);
            if (!sharedPreferences.contains("FAKE_ID")) {
                String str = "u." + UUID.randomUUID().toString().replace("-", "");
                sharedPreferences.edit().putString("FAKE_ID", str).apply();
                f72776o = str;
                return str;
            }
            String string2 = sharedPreferences.getString("FAKE_ID", "");
            if (!TextUtils.isEmpty(string2)) {
                f72776o = string2;
                return string2;
            }
            String str2 = "u." + UUID.randomUUID().toString().replace("-", "") + "DO.NOT.TOUCH.MY.ID";
            sharedPreferences.edit().putString("FAKE_ID", str2).apply();
            f72776o = str2;
            return str2;
        } catch (Throwable unused) {
            return "u." + UUID.randomUUID().toString().replace("-", "") + "EXCEPTION";
        }
    }

    /* JADX INFO: renamed from: d */
    private static String m80005d(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getDeclaredMethod("get", String.class).invoke(cls, str);
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }

    /* JADX INFO: renamed from: e */
    public static int m80006e(Context context) {
        int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return context.getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    /* JADX INFO: renamed from: e */
    private static long m80007e(String str) {
        HashMap<String, Long> map = f72767f;
        if (map == null) {
            f72767f = new HashMap<>();
            return 0L;
        }
        Long l = map.get(str);
        if (l == null) {
            return 0L;
        }
        return l.longValue();
    }

    /* JADX INFO: renamed from: e */
    public static Context m80008e() {
        return f72762a;
    }

    /* JADX INFO: renamed from: f */
    public static String m80009f() {
        return Locale.getDefault().getCountry();
    }

    /* JADX INFO: renamed from: f */
    public static String m80010f(Context context) {
        String strM80001c;
        long jM80007e = m80007e("getVivoStoreVersionCode");
        if (jM80007e != 0) {
            return f72778q;
        }
        if (System.currentTimeMillis() - jM80007e > C23158b.f71794m) {
            m80019i("getVivoStoreVersionCode");
            if (!TextUtils.isEmpty(f72778q)) {
                return f72778q;
            }
            try {
                strM80001c = m80001c(context, "com.bbk.appstore");
            } catch (Exception unused) {
                strM80001c = "";
            }
        } else {
            strM80001c = "";
        }
        if (TextUtils.isEmpty(strM80001c)) {
            return f72778q;
        }
        f72778q = strM80001c;
        return strM80001c;
    }

    /* JADX INFO: renamed from: f */
    private static void m80011f(String str) {
        String str2;
        try {
            str2 = f72764c;
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (str2 != "0") {
            if (str2 == "0" || str2 == "") {
                String strM80005d = m80005d(str);
                if (!TextUtils.isEmpty(strM80005d)) {
                    f72764c = strM80005d;
                } else {
                    f72764c = "0";
                    f72764c = "0";
                }
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public static long m80012g() {
        long j;
        try {
            j = f72773l;
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        if (j > 0) {
            return j;
        }
        long jM80233c = C23330u.m80233c(f72762a, "ubix_sp_world", "create_time");
        f72773l = jM80233c;
        if (jM80233c > 0) {
            return jM80233c;
        }
        File parentFile = C23319j.m80106d(f72762a).getParentFile();
        if (parentFile != null && parentFile.exists()) {
            Context context = f72762a;
            long jLastModified = parentFile.lastModified();
            f72773l = jLastModified;
            C23330u.m80227a(context, "ubix_sp_world", "create_time", jLastModified);
            return f72773l;
        }
        File parentFile2 = C23319j.m80103b(f72762a).getParentFile();
        if (parentFile2 != null && parentFile2.exists()) {
            Context context2 = f72762a;
            long jLastModified2 = parentFile.lastModified();
            f72773l = jLastModified2;
            C23330u.m80227a(context2, "ubix_sp_world", "create_time", jLastModified2);
            return f72773l;
        }
        return f72773l;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m80013g(Context context) {
        NetworkInfo activeNetworkInfo;
        try {
            if (!C23311c.m79968a(context, C12995g.f54641b) || (activeNetworkInfo = ((ConnectivityManager) context.getApplicationContext().getSystemService("connectivity")).getActiveNetworkInfo()) == null) {
                return false;
            }
            return activeNetworkInfo.isAvailable();
        } catch (Throwable unused) {
            return true;
        }
    }

    /* JADX INFO: renamed from: g */
    public static boolean m80014g(String str) {
        PackageInfo packageInfo;
        try {
            packageInfo = f72762a.getPackageManager().getPackageInfo(str, 0);
        } catch (Exception unused) {
            packageInfo = null;
        }
        return packageInfo != null;
    }

    /* JADX INFO: renamed from: h */
    public static String m80015h() {
        try {
            if (!TextUtils.isEmpty(f72770i)) {
                return f72770i;
            }
            String id = TimeZone.getDefault().getID();
            f72770i = id;
            return id;
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }

    /* JADX INFO: renamed from: h */
    public static boolean m80016h(Context context) {
        try {
            return ((context.getResources().getConfiguration().screenLayout & 15) >= 3) || (context.getResources().getConfiguration().smallestScreenWidthDp >= 600);
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: h */
    private static boolean m80017h(String str) {
        return !TextUtils.isEmpty(str) && (str.contains("nrState=NOT_RESTRICTED") || str.contains("nrState=CONNECTED"));
    }

    /* JADX INFO: renamed from: i */
    public static int m80018i() {
        try {
            boolean zM79968a = C23311c.m79968a(f72762a, C12995g.f54641b);
            long jM80007e = m80007e("getNetType");
            if (!zM79968a || System.currentTimeMillis() - jM80007e <= C23158b.f71794m) {
                return f72783v;
            }
            m80019i("getNetType");
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) f72762a.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.getType() == 1) {
                f72783v = 1;
                return 1;
            }
            switch (m79998c(f72762a)) {
                case 1:
                case 2:
                case 4:
                case 7:
                case 11:
                case 16:
                    f72783v = 2;
                    break;
                case 3:
                case 5:
                case 6:
                case 8:
                case 9:
                case 10:
                case 12:
                case 14:
                case 15:
                case 17:
                    f72783v = 3;
                    break;
                case 13:
                case 18:
                    f72783v = 4;
                    break;
                case 19:
                default:
                    f72783v = 1;
                    break;
                case 20:
                    f72783v = 5;
                    break;
            }
            return 1;
        }
    }

    /* JADX INFO: renamed from: i */
    private static void m80019i(String str) {
        HashMap<String, Long> map = f72767f;
        if (map == null) {
            return;
        }
        map.put(str, Long.valueOf(System.currentTimeMillis()));
    }

    /* JADX INFO: renamed from: i */
    public static boolean m80020i(Context context) {
        try {
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return C23311c.m79968a(context, C12995g.f54641b) ? ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo().getType() == 1 : m80013g(context);
    }

    /* JADX INFO: renamed from: j */
    public static int m80021j() {
        try {
            return new File("/sys/devices/system/cpu/").listFiles(new b()).length;
        } catch (Exception e2) {
            e2.printStackTrace();
            return 1;
        }
    }

    /* JADX INFO: renamed from: j */
    public static void m80022j(Context context) {
        try {
            if (f72765d == null) {
                f72765d = Executors.newFixedThreadPool(1);
            }
            f72765d.execute(new c(context));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: k */
    public static int m80023k() {
        try {
            DisplayMetrics displayMetrics = f72762a.getApplicationContext().getResources().getDisplayMetrics();
            return displayMetrics.widthPixels > displayMetrics.heightPixels ? 2 : 1;
        } catch (Exception unused) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: k */
    public static void m80024k(Context context) {
        Context applicationContext = context.getApplicationContext();
        f72762a = applicationContext;
        C23308b.m79950a(applicationContext);
    }

    /* JADX INFO: renamed from: l */
    public static String m80025l() {
        m80011f(C3657a.f4933b);
        return m79969A() == 3 ? (TextUtils.isEmpty(f72764c) || f72764c.equals("0")) ? Build.VERSION.RELEASE : f72764c : Build.VERSION.RELEASE;
    }

    /* JADX INFO: renamed from: m */
    public static PackageInfo m80026m() {
        try {
            Context context = f72762a;
            if (context == null) {
                return null;
            }
            return m79993b(context, context.getPackageName());
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: n */
    public static String m80027n() {
        try {
            if (!TextUtils.isEmpty(f72771j)) {
                return f72771j;
            }
            Context context = f72762a;
            if (context != null) {
                String strM80234d = C23330u.m80234d(context, "ubix_sp_world", C4582g.a.f12055g);
                if (!TextUtils.isEmpty(strM80234d)) {
                    f72771j = strM80234d;
                    return strM80234d;
                }
                String packageName = f72762a.getPackageName();
                f72771j = packageName;
                C23330u.m80232b(f72762a, "ubix_sp_world", C4582g.a.f12055g, packageName);
            }
            return f72771j;
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: o */
    public static String m80028o() {
        try {
            WindowManager windowManager = (WindowManager) f72762a.getSystemService(AtomString.ATOM_EXT_window);
            DisplayMetrics displayMetrics = new DisplayMetrics();
            windowManager.getDefaultDisplay().getMetrics(displayMetrics);
            return displayMetrics.widthPixels + "x" + displayMetrics.heightPixels;
        } catch (Exception unused) {
            return "720x1280";
        }
    }

    /* JADX INFO: renamed from: p */
    public static int m80029p() {
        try {
            String strM80005d = m80005d("gsm.sim.state");
            if (TextUtils.isEmpty(strM80005d)) {
                return 0;
            }
            return strM80005d.toUpperCase().contains("LOADED") ? 1 : 2;
        } catch (Throwable th) {
            th.printStackTrace();
            return 0;
        }
    }

    /* JADX INFO: renamed from: q */
    private static int m80030q() {
        return SubscriptionManager.getDefaultDataSubscriptionId();
    }

    /* JADX INFO: renamed from: r */
    public static int m80031r() {
        if (f72762a == null) {
            return -1;
        }
        return new C23328s().m80210a(f72762a);
    }

    /* JADX INFO: renamed from: s */
    public static int m80032s() {
        try {
            int i = f72775n;
            if (i != -1) {
                return i;
            }
            ApplicationInfo applicationInfo = f72762a.getPackageManager().getApplicationInfo(f72762a.getPackageName(), 0);
            if (applicationInfo == null) {
                return 0;
            }
            int i2 = applicationInfo.targetSdkVersion;
            f72775n = i2;
            return i2;
        } catch (Throwable th) {
            th.printStackTrace();
            return 0;
        }
    }

    /* JADX INFO: renamed from: t */
    public static String m80033t() {
        try {
            if (!"0".equals(f72786y)) {
                return f72786y.trim();
            }
            String strM80092a = new C23317h().m80091a("cd /data/data;stat  .;", 1000).m80092a();
            String strSubstring = strM80092a.substring(strM80092a.indexOf("Access:") + 7, strM80092a.lastIndexOf("Modify"));
            String[] strArrSplit = (strSubstring.contains("+") ? strSubstring.substring(strSubstring.indexOf("Access:") + 7, strSubstring.lastIndexOf("+")) : strSubstring.substring(strSubstring.indexOf("Access:") + 7)).split("\\.");
            String str = m79982a(strArrSplit[0]) + "." + strArrSplit[1];
            f72786y = str;
            return str.trim();
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }

    /* JADX INFO: renamed from: u */
    public static String m80034u() {
        try {
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (!TextUtils.isEmpty(f72768g)) {
            return f72768g;
        }
        String defaultUserAgent = WebSettings.getDefaultUserAgent(f72762a);
        f72768g = defaultUserAgent;
        if (!TextUtils.isEmpty(defaultUserAgent)) {
            C23330u.m80232b(f72762a, "ubix_sp_beacon", C3722b.f5206b, f72768g);
        }
        return TextUtils.isEmpty(f72768g) ? "" : f72768g;
    }

    /* JADX INFO: renamed from: v */
    public static void m80035v() {
        try {
            if (f72765d == null) {
                f72765d = Executors.newFixedThreadPool(1);
            }
            f72765d.execute(new d());
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: w */
    public static String m80036w() {
        try {
            if (!TextUtils.isEmpty(f72774m)) {
                return f72774m;
            }
            PackageInfo packageInfoM80026m = m80026m();
            if (packageInfoM80026m == null) {
                return "";
            }
            String str = packageInfoM80026m.versionName;
            f72774m = str;
            return str;
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }

    /* JADX INFO: renamed from: x */
    public static Executor m80037x() {
        return new ThreadPoolExecutor(5, 20, 0L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new a());
    }

    /* JADX INFO: renamed from: y */
    public static boolean m80038y() {
        try {
            if (System.currentTimeMillis() - m80007e("isDebugMode") > C23158b.f71794m) {
                m80019i("isDebugMode");
                Calendar calendar = Calendar.getInstance();
                String str = calendar.get(2) + "-" + calendar.get(5);
                String strM80234d = C23330u.m80234d(f72762a, "ubix_sp_world", "DEBUG_ON");
                if (!TextUtils.isEmpty(strM80234d) && strM80234d.equals(str)) {
                    f72784w = true;
                    return true;
                }
                String strM80005d = m80005d("sys.usb.config");
                if (!TextUtils.isEmpty(strM80005d)) {
                    if (!strM80005d.contains("adb")) {
                        f72784w = false;
                        return false;
                    }
                    C23330u.m80232b(f72762a, "ubix_sp_world", "DEBUG_ON", str);
                    f72784w = true;
                    return true;
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return f72784w;
    }

    /* JADX INFO: renamed from: z */
    public static boolean m80039z() {
        ActivityManager activityManager;
        Context context = f72762a;
        if (context != null && (activityManager = (ActivityManager) context.getSystemService("activity")) != null && activityManager.getRunningAppProcesses() != null) {
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : activityManager.getRunningAppProcesses()) {
                if (runningAppProcessInfo.processName.equals(f72762a.getPackageName()) && runningAppProcessInfo.importance == 100) {
                    return true;
                }
            }
        }
        return false;
    }
}
