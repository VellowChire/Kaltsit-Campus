package com.unionpay;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Base64;
import android.util.DisplayMetrics;
import com.amap.api.services.district.DistrictSearchQuery;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.huawei.nfc.sdk.service.HwOpenPayTask;
import com.taobao.accs.common.Constants;
import com.taobao.android.dinamic.DinamicConstant;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import com.taobao.android.weex_framework.util.AtomString;
import com.ubixnow.ooooo.o0OO000;
import com.unionpay.p1577a.C23838d;
import com.unionpay.p1578b.C23847b;
import com.unionpay.p1578b.C23852g;
import com.unionpay.utils.C23892b;
import com.unionpay.utils.C23895e;
import com.unionpay.utils.C23899i;
import com.unionpay.utils.C23900j;
import com.unionpay.utils.UPUtils;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;
import java.util.concurrent.Executors;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class UPPayAssistEx {

    /* JADX INFO: renamed from: A */
    private static String f75292A = null;

    /* JADX INFO: renamed from: B */
    private static String f75293B = null;

    /* JADX INFO: renamed from: C */
    private static String f75294C = null;

    /* JADX INFO: renamed from: D */
    private static String f75295D = null;

    /* JADX INFO: renamed from: E */
    private static String f75296E = "";

    /* JADX INFO: renamed from: F */
    private static String f75297F = "";

    /* JADX INFO: renamed from: G */
    private static String f75298G = "";

    /* JADX INFO: renamed from: H */
    private static String f75299H = "";

    /* JADX INFO: renamed from: I */
    private static boolean f75300I = false;

    /* JADX INFO: renamed from: J */
    private static int f75301J = 10;

    /* JADX INFO: renamed from: K */
    private static WeakReference f75302K = null;

    /* JADX INFO: renamed from: L */
    private static String f75303L = "";

    /* JADX INFO: renamed from: M */
    private static String f75304M = null;

    /* JADX INFO: renamed from: N */
    private static String f75305N = null;

    /* JADX INFO: renamed from: O */
    private static String f75306O = "";

    /* JADX INFO: renamed from: P */
    private static String f75307P = "";

    /* JADX INFO: renamed from: Q */
    private static boolean f75308Q = false;

    /* JADX INFO: renamed from: R */
    private static String f75309R = "";

    /* JADX INFO: renamed from: S */
    private static int f75310S = 0;
    public static final String SDK_TYPE = "02";

    /* JADX INFO: renamed from: T */
    private static boolean f75311T = false;

    /* JADX INFO: renamed from: U */
    private static boolean f75312U = false;

    /* JADX INFO: renamed from: V */
    private static C23838d f75313V = null;
    public static final String VERSION = "3.5.13";

    /* JADX INFO: renamed from: W */
    private static Handler f75314W = null;

    /* JADX INFO: renamed from: X */
    private static String f75315X = "[{\"package_info\":[{\"schema\":\"com.unionpay\",\"sign\":\"536C79B93ACFBEA950AE365D8CE1AEF91FEA9535\",\"sort\":101,\"version\":\".*\"}],\"sort\":100,\"type\":\"app\"}]";

    /* JADX INFO: renamed from: Y */
    private static String f75316Y = "[{\"package_info\":[{\"schema\":\"com.unionpay\",\"sign\":\"536C79B93ACFBEA950AE365D8CE1AEF91FEA9535\",\"sort\":101,\"version\":\".*\"}],\"sort\":100,\"type\":\"app\"}]";

    /* JADX INFO: renamed from: Z */
    private static String f75317Z = "[{\"package_info\": [{\"schema\": \"com.unionpay.tsmservice\",\"sign\": \"536C79B93ACFBEA950AE365D8CE1AEF91FEA9535\",\"sort\": 102,\"version\": \"^[1-9].*|^0[2-9].*|^01\\\\.[1-9].*|^01\\\\.0[1-9].*|^01\\\\.00\\\\.[2-9].*|^01\\\\.00\\\\.1[012789].*|^01\\\\.00\\\\.0[8-9].*\"},{\"schema\": \"com.unionpay.tsmservice.mi\",\"sign\": \"536C79B93ACFBEA950AE365D8CE1AEF91FEA9535\",\"sort\": 103,\"version\": \"^[1-9].*|^0[2-9].*|^01\\\\.[1-9].*|^01\\\\.0[1-9].*|^01\\\\.00\\\\.[1-9].*|^01\\\\.00\\\\.0[8-9].*\"}],\"sort\": 100,\"type\": \"app\"}]";

    /* JADX INFO: renamed from: a */
    private static String f75318a = "SpId";

    /* JADX INFO: renamed from: aa */
    private static String f75319aa = "[{\"package_info\": [{\"schema\": \"com.huawei.wallet\",\"sign\": \"9095F915D6C143A41CE029209AFECB87AB481DDD\",\"sort\": 101,\"version\": \"([0-9]\\\\d*)\\\\.([0-9]\\\\d*)\\\\.([0-9]\\\\d*)\\\\.([0-9]\\\\d*)\"},{\"schema\": \"com.huawei.wallet\",\"sign\": \"059e2480adf8c1c5b3d9ec007645ccfc442a23c5\",\"sort\": 102,\"version\": \"([0-9]\\\\d*)\\\\.([0-9]\\\\d*)\\\\.([0-9]\\\\d*)\\\\.([0-9]\\\\d*)\"},{\"schema\": \"com.unionpay.tsmservice\",\"sign\": \"536C79B93ACFBEA950AE365D8CE1AEF91FEA9535\",\"sort\": 103,\"version\": \"^[1-9].*|^0[2-9].*|^01\\\\.[1-9].*|^01\\\\.0[1-9].*|^01\\\\.00\\\\.[2-9].*|^01\\\\.00\\\\.1[012789].*|^01\\\\.00\\\\.0[8-9].*\"},{\"schema\": \"com.unionpay.tsmservice.mi\",\"sign\": \"536C79B93ACFBEA950AE365D8CE1AEF91FEA9535\",\"sort\": 104,\"version\": \"^[1-9].*|^0[2-9].*|^01\\\\.[1-9].*|^01\\\\.0[1-9].*|^01\\\\.00\\\\.[1-9].*|^01\\\\.00\\\\.0[8-9].*\"}],\"sort\": 100,\"type\": \"app\"}]";

    /* JADX INFO: renamed from: ab */
    private static JSONArray f75320ab = null;

    /* JADX INFO: renamed from: ac */
    private static final Handler.Callback f75321ac = new C23834a();

    /* JADX INFO: renamed from: b */
    private static String f75322b = "paydata";

    /* JADX INFO: renamed from: c */
    private static String f75323c = "pay_tn";

    /* JADX INFO: renamed from: d */
    private static String f75324d = "SysProvide";

    /* JADX INFO: renamed from: e */
    private static String f75325e = "UseTestMode";

    /* JADX INFO: renamed from: f */
    private static String f75326f = "SecurityChipType";

    /* JADX INFO: renamed from: g */
    private static String f75327g = "uppayuri";

    /* JADX INFO: renamed from: h */
    private static String f75328h = "resultIntentAction";

    /* JADX INFO: renamed from: i */
    private static String f75329i = "reqOriginalId";

    /* JADX INFO: renamed from: j */
    private static String f75330j = "wapurl";

    /* JADX INFO: renamed from: k */
    private static String f75331k = "actionType";

    /* JADX INFO: renamed from: l */
    private static String f75332l = "dlgstyle";

    /* JADX INFO: renamed from: m */
    private static String f75333m = "com.unionpay.uppay";

    /* JADX INFO: renamed from: n */
    private static String f75334n = "com.unionpay.uppay.PayActivity";

    /* JADX INFO: renamed from: o */
    private static String f75335o = "com.huawei.wallet";

    /* JADX INFO: renamed from: p */
    private static String f75336p = "com.huawei.wallet.action.onlinepay.startpay";

    /* JADX INFO: renamed from: q */
    private static String f75337q = "ex_mode";

    /* JADX INFO: renamed from: r */
    private static String f75338r = "server";

    /* JADX INFO: renamed from: s */
    private static String f75339s = "source";

    /* JADX INFO: renamed from: t */
    private static String f75340t = "samsung_out";

    /* JADX INFO: renamed from: u */
    private static String f75341u = "se_type";

    /* JADX INFO: renamed from: v */
    private static String f75342v = "se_title_logo";

    /* JADX INFO: renamed from: w */
    private static String f75343w = "se_loading_logo";

    /* JADX INFO: renamed from: x */
    private static String f75344x = "se_title_bg_color";

    /* JADX INFO: renamed from: y */
    private static String f75345y = "se_cancel_bg_color";

    /* JADX INFO: renamed from: z */
    private static String f75346z = "02";

    /* JADX INFO: renamed from: a */
    private static int m83126a(Context context, String str, String str2, String str3, String str4, String str5, String str6) {
        f75302K = new WeakReference(context);
        f75303L = str3;
        f75304M = str;
        f75305N = str2;
        f75306O = str4;
        f75298G = str6;
        f75297F = str5;
        f75299H = TextUtils.isEmpty(str6) ? "0" : "1";
        f75292A = null;
        f75293B = null;
        f75294C = null;
        f75296E = str6;
        m83160p();
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public static String m83128a(Context context) {
        return m83130a(context, true, "0");
    }

    /* JADX INFO: renamed from: a */
    private static String m83129a(Context context, int i, String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("v", "1.5");
            jSONObject.put("os_name", "android");
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put("tn", UPUtils.m83259b(i, C23892b.m83278b(str)));
            }
            try {
                jSONObject.put("terminal_version", VERSION);
                jSONObject.put("os_version", C23895e.m83292a());
                jSONObject.put("device_model", C23895e.m83294b());
                jSONObject.put("app_version", C23892b.m83282d(context, str2));
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (!TextUtils.isEmpty(str2)) {
                jSONObject.put("package_name", str2);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return jSONObject.toString();
    }

    /* JADX INFO: renamed from: a */
    private static String m83130a(Context context, boolean z, String str) {
        return m83141b(context, f75306O, z ? null : f75303L, z ? "0" : null, str, f75299H, f75296E);
    }

    /* JADX INFO: renamed from: a */
    public static void m83133a() {
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m83134a(Context context, String str, String str2) {
        if (context != null) {
            try {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                JSONObject jSONObject = new JSONObject(str);
                String strM83300a = C23899i.m83300a(jSONObject, "sign");
                String strM83300a2 = C23899i.m83300a(jSONObject, "configs");
                if (TextUtils.isEmpty(strM83300a) || TextUtils.isEmpty(strM83300a2)) {
                    return;
                }
                int iM83266a = C23892b.m83266a(str2);
                String strM83278b = C23892b.m83278b(UPUtils.m83254a(new String(Base64.decode(strM83300a2, 2))));
                String strM83252a = UPUtils.m83252a(iM83266a, strM83300a);
                if (TextUtils.isEmpty(strM83252a) || !strM83252a.equals(strM83278b)) {
                    return;
                }
                UPUtils.m83257a(context, str, "scan_configs");
                UPUtils.m83257a(context, str2, "scan_mode");
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m83135a(Context context, JSONArray jSONArray, int i) {
        while (jSONArray != null && i < jSONArray.length()) {
            Object objM83299a = C23899i.m83299a(jSONArray, i);
            if (objM83299a == null) {
                return;
            }
            JSONObject jSONObject = (JSONObject) objM83299a;
            String strM83300a = C23899i.m83300a(jSONObject, "type");
            if ("app".equals(strM83300a)) {
                JSONArray jSONArrayM83301b = C23899i.m83301b(jSONObject, "package_info");
                String strM83300a2 = C23899i.m83300a(jSONObject, "app_server");
                JSONArray jSONArrayM83142b = m83142b(jSONArrayM83301b, AtomString.ATOM_EXT_sort);
                if (jSONArrayM83142b.length() > 0) {
                    int length = jSONArrayM83142b.length();
                    boolean z = false;
                    for (int i2 = 0; i2 < length; i2++) {
                        Object objM83299a2 = C23899i.m83299a(jSONArrayM83142b, i2);
                        if (objM83299a2 != null) {
                            JSONObject jSONObject2 = (JSONObject) objM83299a2;
                            String strM83300a3 = C23899i.m83300a(jSONObject2, "schema");
                            String strM83300a4 = C23899i.m83300a(jSONObject2, "sign");
                            String strM83300a5 = C23899i.m83300a(jSONObject2, "version");
                            if (C23892b.m83272a(context, strM83300a3) && strM83300a4.equalsIgnoreCase(C23892b.m83280c(context, strM83300a3)) && C23892b.m83282d(context, strM83300a3).matches(strM83300a5)) {
                                try {
                                    Bundle bundle = new Bundle();
                                    m83138a(f75303L, bundle, f75306O);
                                    bundle.putString(f75318a, f75304M);
                                    bundle.putString(f75324d, f75305N);
                                    bundle.putString(f75322b, f75303L);
                                    bundle.putString(f75339s, f75297F);
                                    bundle.putString(f75341u, f75298G);
                                    if (!TextUtils.isEmpty(f75298G)) {
                                        bundle.putString(f75342v, f75292A);
                                        bundle.putString(f75343w, f75293B);
                                        bundle.putString(f75344x, f75294C);
                                        bundle.putString(f75345y, f75295D);
                                    }
                                    bundle.putBoolean(f75332l, f75300I);
                                    bundle.putString(f75338r, strM83300a2);
                                    bundle.putString(f75326f, null);
                                    bundle.putInt(f75329i, 0);
                                    Intent intent = new Intent();
                                    intent.putExtras(bundle);
                                    if (f75335o.equals(strM83300a3)) {
                                        intent.setAction(f75336p);
                                        intent.setPackage(strM83300a3);
                                    } else {
                                        intent.setClassName(strM83300a3, f75334n);
                                    }
                                    try {
                                        Context contextM83161q = m83161q();
                                        if (contextM83161q != null) {
                                            if (contextM83161q instanceof Activity) {
                                                ((Activity) contextM83161q).startActivityForResult(intent, f75301J);
                                            } else {
                                                intent.addFlags(268435456);
                                                contextM83161q.startActivity(intent);
                                            }
                                        }
                                    } catch (Exception unused) {
                                    }
                                    try {
                                        int iM83266a = C23892b.m83266a(f75306O);
                                        String strM83262c = UPUtils.m83262c(iM83266a);
                                        C23900j.m83304a("uppay", "calling app url: " + strM83262c);
                                        f75313V = new C23838d(strM83262c, (byte) 0);
                                        f75313V.m83180a(m83129a(m83161q(), iM83266a, f75303L, strM83300a3));
                                        Executors.newSingleThreadExecutor().execute(new RunnableC23858e());
                                        return;
                                    } catch (Exception e) {
                                        e = e;
                                        z = true;
                                        e.printStackTrace();
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                }
                            }
                        }
                    }
                    if (z) {
                        return;
                    }
                } else {
                    continue;
                }
            } else {
                String string = "";
                if ("wap".equals(strM83300a)) {
                    if (!f75340t.equals(f75297F)) {
                        try {
                            string = (String) jSONObject.get("url");
                        } catch (Exception unused2) {
                        }
                        m83139a(string, "wap");
                        return;
                    }
                } else if ("link".equals(strM83300a)) {
                    try {
                        string = jSONObject.getString("url");
                    } catch (Exception unused3) {
                    }
                    m83139a(string, "link");
                    return;
                } else {
                    if ("wcd".equals(strM83300a)) {
                        try {
                            string = jSONObject.getString("url");
                        } catch (Exception unused4) {
                        }
                        m83139a(string, "wcd");
                        return;
                    }
                    context = m83161q();
                }
            }
            jSONArray = f75320ab;
            i = f75310S + 1;
            f75310S = i;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m83136a(Bundle bundle, IUnionCallback iUnionCallback) {
        if (iUnionCallback == null) {
            return;
        }
        if (bundle == null || bundle.getStringArrayList("directApps") == null) {
            iUnionCallback.onError(o0OO000.OooO0OO.OooO0oo, "unknown error");
        } else {
            iUnionCallback.onResult(bundle);
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m83138a(String str, Bundle bundle, String str2) {
        if (str == null || str.trim().length() <= 0) {
            return;
        }
        if (str.trim().charAt(0) != '<') {
            bundle.putString(f75337q, str2);
        } else if (str2 == null || !str2.trim().equalsIgnoreCase("00")) {
            bundle.putBoolean(f75325e, true);
        } else {
            bundle.putBoolean(f75325e, false);
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m83139a(String str, String str2) {
        int i;
        Bundle bundle = new Bundle();
        if (!"link".equals(str2)) {
            m83138a(f75303L, bundle, f75306O);
            bundle.putString(f75318a, f75304M);
            bundle.putString(f75324d, f75305N);
            try {
                i = Integer.parseInt(f75306O);
            } catch (Exception unused) {
                i = 0;
            }
            if ("wcd".equals(str2)) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("os", "android");
                    jSONObject.put("tn", f75303L);
                    bundle.putString(f75322b, UPUtils.m83259b(i, C23892b.m83278b(jSONObject.toString())));
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } else {
                bundle.putString(f75322b, UPUtils.m83259b(i, C23892b.m83278b(f75303L)));
            }
            bundle.putString(f75323c, f75303L);
        }
        bundle.putString("magic_data", "949A1CC");
        bundle.putString(f75330j, str);
        bundle.putString(f75331k, str2);
        try {
            Context contextM83161q = m83161q();
            if (contextM83161q != null) {
                Intent intent = new Intent();
                intent.putExtras(bundle);
                intent.setClass(contextM83161q, UPPayWapActivity.class);
                if (contextM83161q instanceof Activity) {
                    ((Activity) contextM83161q).startActivityForResult(intent, f75301J);
                } else {
                    intent.addFlags(268435456);
                    contextM83161q.startActivity(intent);
                }
            }
        } catch (Exception unused2) {
        }
    }

    /* JADX INFO: renamed from: b */
    private static String m83141b(Context context, String str, String str2, String str3, String str4, String str5, String str6) {
        int i;
        int i2;
        Resources resources;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("v", "1.5");
            jSONObject.put("sdkVerMode", SDK_TYPE);
            jSONObject.put("os_name", "android");
            if (!TextUtils.isEmpty(str2)) {
                jSONObject.put("tn", UPUtils.m83259b(C23892b.m83266a(str), C23892b.m83278b(str2)));
            }
            jSONObject.put("appUuId", C23895e.m83295b(context));
            try {
                jSONObject.put("locale", Locale.getDefault().toString().startsWith("zh") ? "zh_CN" : "en_US");
                jSONObject.put("terminal_version", VERSION);
                if (context == null || (resources = context.getResources()) == null) {
                    i = 0;
                    i2 = 0;
                } else {
                    DisplayMetrics displayMetrics = resources.getDisplayMetrics();
                    i = displayMetrics.widthPixels;
                    i2 = displayMetrics.heightPixels;
                }
                jSONObject.put("terminal_resolution", (i + AtomString.ATOM__star_ + i2).trim());
                jSONObject.put("os_version", C23895e.m83292a());
                jSONObject.put("device_model", C23895e.m83294b());
                jSONObject.put(ProtocolConst.KEY_ROOT, new File("/system/bin/su").exists() ? "1" : "0");
                jSONObject.put(DistrictSearchQuery.KEYWORDS_COUNTRY, C23892b.m83284e(Locale.getDefault().getCountry()));
                jSONObject.put("package", C23892b.m83284e(C23895e.m83293a(context)));
                String upperCase = Build.MANUFACTURER;
                if (!TextUtils.isEmpty(upperCase)) {
                    upperCase = upperCase.toUpperCase();
                }
                jSONObject.put("phone_model", upperCase);
            } catch (Exception e) {
                e.printStackTrace();
            }
            jSONObject.put("vendorCapacity", str4);
            if (!TextUtils.isEmpty(null)) {
                jSONObject.put("randKey", UPUtils.m83259b(C23892b.m83266a(str), C23892b.m83278b(null)));
            }
            if (!TextUtils.isEmpty(str3)) {
                jSONObject.put("has_sdk", str3);
            }
            if (!TextUtils.isEmpty(null)) {
                jSONObject.put("merId", (Object) null);
            }
            if (!TextUtils.isEmpty(str5)) {
                jSONObject.put("isLimitSe", str5);
            }
            if (!TextUtils.isEmpty(str6)) {
                jSONObject.put("seType", C23892b.m83281c(str6));
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return jSONObject.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static JSONArray m83142b(JSONArray jSONArray, String str) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; jSONArray != null && i < jSONArray.length(); i++) {
            arrayList.add(jSONArray.optJSONObject(i));
        }
        Collections.sort(arrayList, new C23859f(str));
        JSONArray jSONArray2 = new JSONArray();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            jSONArray2.put((JSONObject) arrayList.get(i2));
        }
        return jSONArray2;
    }

    /* JADX INFO: renamed from: b */
    private static void m83143b(Context context, String str, String str2) {
        String strM83258b = UPUtils.m83258b(C23892b.m83266a(str));
        if (TextUtils.isEmpty(strM83258b)) {
            return;
        }
        Executors.newSingleThreadExecutor().execute(new RunnableC23857d(strM83258b, str2, context, str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static void m83146c(String str) {
        int i;
        try {
            i = Integer.parseInt(f75306O);
        } catch (Exception unused) {
            i = 0;
        }
        String strM83251a = UPUtils.m83251a(i);
        C23900j.m83304a("uppay", "url: " + strM83251a);
        f75313V = new C23838d(strM83251a, (byte) 0);
        f75313V.m83180a(m83130a(m83161q(), false, str));
        if (f75314W == null) {
            f75314W = new Handler(f75321ac);
        }
        Executors.newSingleThreadExecutor().execute(new RunnableC23845b());
    }

    public static boolean checkWalletInstalled(Context context, String str, String str2) {
        if (context == null) {
            return false;
        }
        Context applicationContext = context.getApplicationContext();
        if (TextUtils.isEmpty(str)) {
            str = "00";
        }
        try {
            System.loadLibrary("entryexpro");
        } catch (Throwable th) {
            th.printStackTrace();
        }
        String strM83269a = C23892b.m83269a(UPUtils.m83253a(applicationContext, "scan_configs"), UPUtils.m83253a(applicationContext, "scan_mode"));
        if (TextUtils.isEmpty(strM83269a)) {
            strM83269a = f75316Y;
        }
        if (!TextUtils.isEmpty(strM83269a)) {
            try {
                JSONArray jSONArray = new JSONArray(strM83269a);
                for (int i = 0; i < jSONArray.length(); i++) {
                    Object objM83299a = C23899i.m83299a(jSONArray, i);
                    if (objM83299a instanceof JSONObject) {
                        JSONObject jSONObject = (JSONObject) objM83299a;
                        if ("app".equals(C23899i.m83300a(jSONObject, "type"))) {
                            JSONArray jSONArrayM83142b = m83142b(C23899i.m83301b(jSONObject, "package_info"), AtomString.ATOM_EXT_sort);
                            for (int i2 = 0; i2 < jSONArrayM83142b.length(); i2++) {
                                Object objM83299a2 = C23899i.m83299a(jSONArrayM83142b, i2);
                                if ((objM83299a2 instanceof JSONObject) && C23892b.m83276a(applicationContext, (JSONObject) objM83299a2)) {
                                    m83143b(applicationContext, str, str2);
                                    return true;
                                }
                            }
                        } else {
                            continue;
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }
        m83143b(applicationContext, str, str2);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static void m83148d(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            f75292A = jSONObject.getString("titleLogo");
            f75293B = jSONObject.getString("loadingLogo");
            f75294C = jSONObject.getString("backGroundColor");
            f75295D = jSONObject.getString("textColor");
        } catch (Exception unused) {
        }
    }

    public static void getDirectApps(Context context, String str, String str2, IUnionCallback iUnionCallback) {
        if (iUnionCallback == null) {
            return;
        }
        if (context == null) {
            iUnionCallback.onError(HiAnalyticsConstant.KeyAndValue.NUMBER_01, "parameter error");
            return;
        }
        Context applicationContext = context.getApplicationContext();
        if (TextUtils.isEmpty(str)) {
            str = "00";
        }
        String str3 = str;
        try {
            System.loadLibrary("entryexpro");
        } catch (Throwable th) {
            th.printStackTrace();
        }
        String strM83269a = C23892b.m83269a(UPUtils.m83253a(applicationContext, "direct_configs"), UPUtils.m83253a(applicationContext, "direct_mode"));
        new C23860g().m83226a(applicationContext, str3, str2, iUnionCallback, !TextUtils.isEmpty(strM83269a));
        if (TextUtils.isEmpty(strM83269a)) {
            return;
        }
        ArrayList<String> arrayListM83279b = C23892b.m83279b(applicationContext, strM83269a);
        Bundle bundle = new Bundle();
        bundle.putStringArrayList("directApps", arrayListM83279b);
        m83136a(bundle, iUnionCallback);
    }

    public static int getSEPayInfo(Context context, UPQuerySEPayInfoCallback uPQuerySEPayInfoCallback) {
        return C23892b.m83285e(context, "com.unionpay.tsmservice.mi") ? new C23852g(context, uPQuerySEPayInfoCallback).m83218a() : new C23847b(context, uPQuerySEPayInfoCallback).m83206a();
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ boolean m83154j() {
        f75311T = true;
        return true;
    }

    /* JADX INFO: renamed from: m */
    public static /* synthetic */ boolean m83157m() {
        f75312U = true;
        return true;
    }

    /* JADX INFO: renamed from: p */
    private static int m83160p() {
        int i;
        WeakReference weakReference = f75302K;
        if (weakReference == null || weakReference.get() == null) {
            return 1;
        }
        if (TextUtils.isEmpty(f75297F) && TextUtils.isEmpty(f75298G)) {
            f75300I = false;
        } else {
            f75300I = true;
            if (f75346z.equalsIgnoreCase(f75298G)) {
                f75297F = f75340t;
            }
        }
        f75310S = 0;
        f75311T = false;
        f75312U = false;
        try {
            System.loadLibrary("entryexpro");
        } catch (Throwable th) {
            th.printStackTrace();
        }
        String strM83253a = UPUtils.m83253a(m83161q(), "configs" + f75298G);
        String strM83253a2 = UPUtils.m83253a(m83161q(), Constants.KEY_MODE + f75298G);
        String strM83253a3 = UPUtils.m83253a(m83161q(), DinamicConstant.OR_PREFIX + f75298G);
        if (!TextUtils.isEmpty(strM83253a) && !TextUtils.isEmpty(strM83253a2) && !TextUtils.isEmpty(strM83253a3)) {
            try {
                JSONObject jSONObject = new JSONObject(strM83253a);
                String strM83300a = C23899i.m83300a(jSONObject, "sign");
                try {
                    i = Integer.parseInt(strM83253a2);
                } catch (Exception unused) {
                    i = 0;
                }
                String str = new String(Base64.decode(jSONObject.getString("configs"), 2));
                String str2 = "";
                String str3 = jSONObject.has("sePayConf") ? new String(Base64.decode(jSONObject.getString("sePayConf"), 2)) : "";
                if (!TextUtils.isEmpty(str3)) {
                    str2 = str3;
                }
                String strM83278b = C23892b.m83278b(UPUtils.m83254a(str + str2 + strM83253a3));
                String strM83252a = UPUtils.m83252a(i, strM83300a);
                if (!TextUtils.isEmpty(strM83252a) && strM83252a.equals(strM83278b)) {
                    if (TextUtils.isEmpty(f75298G)) {
                        f75315X = str;
                    } else if (o0OO000.OooO0OO.OooO.equals(f75298G)) {
                        f75319aa = str;
                    } else {
                        f75317Z = str;
                    }
                    if (!TextUtils.isEmpty(f75296E)) {
                        String strM83253a4 = UPUtils.m83253a(m83161q(), "se_configs" + f75296E);
                        if (!TextUtils.isEmpty(strM83253a4)) {
                            m83148d(strM83253a4);
                        }
                    }
                }
            } catch (Exception unused2) {
            }
        }
        try {
            f75320ab = m83142b(TextUtils.isEmpty(f75298G) ? new JSONArray(f75315X) : o0OO000.OooO0OO.OooO.equals(f75298G) ? new JSONArray(f75319aa) : new JSONArray(f75317Z), AtomString.ATOM_EXT_sort);
        } catch (Exception unused3) {
        }
        f75314W = new Handler(f75321ac);
        if (TextUtils.isEmpty(f75298G) || !C23892b.m83271a()) {
            m83146c("0");
        } else {
            HwOpenPayTask hwOpenPayTask = new HwOpenPayTask(m83161q());
            f75314W.sendEmptyMessageDelayed(1004, 1000L);
            hwOpenPayTask.supportCapacity("UNIONONLINEPAY", new C23856c());
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public static Context m83161q() {
        WeakReference weakReference = f75302K;
        if (weakReference != null) {
            return (Context) weakReference.get();
        }
        return null;
    }

    public static void releaseMemory() {
        f75302K = null;
    }

    public static int startPay(Context context, String str, String str2, String str3, String str4) {
        return m83126a(context, str, str2, str3, str4, "", "");
    }

    public static void startPayByJAR(Context context, Class cls, String str, String str2, String str3, String str4) {
        startPay(context, str, str2, str3, str4);
    }

    public static int startSEPay(Context context, String str, String str2, String str3, String str4, String str5) {
        return m83126a(context, str, str2, str3, str4, "", str5);
    }

    public static void startSamsungPay(Context context, Class cls, String str, String str2, String str3, String str4) {
        m83126a(context, str, str2, str3, str4, f75340t, f75346z);
    }
}
