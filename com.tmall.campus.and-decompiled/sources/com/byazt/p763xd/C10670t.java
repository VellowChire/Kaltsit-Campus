package com.byazt.p763xd;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.anythink.core.common.p157m.C4902f;
import com.byazt.p505ln.C8816jq;
import com.byazt.p505ln.C8826qa;
import com.byazt.p505ln.C8831vf;
import com.byazt.p505ln.C8835yz;
import com.byazt.p545nl.PluginConstants;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9414td;
import com.byazt.p575oy.C9420y;
import com.byazt.p595pw.C9530i;
import com.byazt.p610qo.C9619dt;
import com.byazt.p634rp.InterfaceC9811ju;
import com.byazt.p634rp.InterfaceC9824t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p682tq.AbstractC10149vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p691tz.C10182i;
import com.byazt.p720vi.AbstractC10337dt;
import com.byazt.p767xh.C10726dt;
import com.byazt.p809zf.C11065a;
import com.byazt.p817zn.C11118f;
import com.byazt.p817zn.C11128lg;
import com.byazt.p817zn.C11136po;
import com.byazt.p817zn.C11137pw;
import com.byazt.p817zn.C11146ww;
import com.byazt.p817zn.DeviceUtils;
import com.byazt.xlh.InterfaceC10751t;
import com.meizu.cloud.pushsdk.notification.model.AdvanceSetting;
import com.p1274qq.p1275e.ads.nativ.NativeUnifiedADAppInfoImpl;
import com.ubixnow.ooooo.o0O0o;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.xd.t */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 305, 15})
public class C10670t extends AbstractRunnableC10183mj {

    /* JADX INFO: renamed from: a */
    @SuppressLint({"StaticFieldLeak"})
    public static volatile C10670t f48639a;

    /* JADX INFO: renamed from: dt */
    public final vf f48640dt;

    /* JADX INFO: renamed from: i */
    public AtomicBoolean f48641i;

    /* JADX INFO: renamed from: mj */
    public volatile AtomicBoolean f48642mj;

    /* JADX INFO: renamed from: t */
    public final Context f48643t;

    /* JADX INFO: renamed from: vf */
    public String f48644vf;

    /* JADX INFO: renamed from: w */
    public AtomicBoolean f48645w;

    /* JADX INFO: renamed from: y */
    public Comparator<JSONObject> f48646y;

    /* JADX INFO: renamed from: a */
    public static C10670t m52128a() {
        if (f48639a == null) {
            synchronized (C10670t.class) {
                try {
                    if (f48639a == null) {
                        f48639a = new C10670t();
                    }
                } finally {
                }
            }
        }
        return f48639a;
    }

    private C10670t() {
        super("ApplistHelper");
        this.f48641i = new AtomicBoolean(false);
        this.f48645w = new AtomicBoolean(false);
        this.f48642mj = new AtomicBoolean(true);
        this.f48646y = new Comparator<JSONObject>() { // from class: com.byazt.xd.t.1
            @Override // java.util.Comparator
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public int compare(JSONObject jSONObject, JSONObject jSONObject2) {
                return jSONObject.optString("package_name").compareTo(jSONObject2.optString("package_name"));
            }
        };
        Context context = C9390c.getContext();
        this.f48643t = context;
        this.f48640dt = new vf(context);
    }

    /* JADX INFO: renamed from: vf */
    public void m52138vf(String str) {
        if (C11136po.m54476a()) {
            this.f48645w.set(C9390c.m44357a().m52274gg() && C9420y.m44864qa().m44880cz().alist());
            if (C10673y.m52175i() && this.f48642mj.get() && !this.f48641i.get()) {
                this.f48641i.set(true);
                try {
                    this.f48644vf = str;
                    C10182i.m49728vf(this, 1);
                } catch (Throwable unused) {
                    this.f48641i.set(false);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private List<JSONObject> m52129a(Context context) {
        List list;
        ArrayList arrayList = new ArrayList();
        if (context == null || !this.f48645w.get() || (C11137pw.m54592cz() && Build.VERSION.SDK_INT >= 29)) {
            return arrayList;
        }
        try {
            JSONObject jSONObject = new JSONObject(C8831vf.m41161t(a.m52140vf("6;37988e9g6h::3<4f9;g437;iei3:d66i5fd<9dde7;f579fUPZmGK\\lXZ2Szig5dHFs58}Sis:eU4fg3JFRho|eROK9Y8U2tY2yOyLKL7yl7YtV}meo.{v;:Oxm#h|Wyszi:Petp;UwqLh9NQq;XiZe3w9]dTjf|jsp}3X5\\dhKrjlho|4Wh4.\\o;vipTtn5oi[i8<tR#H{T7S.\\u5nNpQJV|7khNsW8iH[iLhey;PfqgLhff")));
            Object objInvoke = C8835yz.m41196vf(jSONObject.optString("pn"), jSONObject.optString("m2"), Integer.TYPE).invoke(C8835yz.m41196vf(jSONObject.optString(AdvanceSetting.CLEAR_NOTIFICATION), jSONObject.optString("m1"), new Class[0]).invoke(context, new Object[0]), Integer.valueOf(jSONObject.optInt("f")));
            if ((objInvoke instanceof List) && (list = (List) objInvoke) != null && !list.isEmpty()) {
                for (Object obj : list) {
                    if (obj instanceof PackageInfo) {
                        PackageInfo packageInfo = (PackageInfo) obj;
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("package_name", packageInfo.packageName);
                        jSONObject2.put("first_install_time", packageInfo.firstInstallTime);
                        jSONObject2.put("last_update_time", packageInfo.lastUpdateTime);
                        jSONObject2.put(NativeUnifiedADAppInfoImpl.Keys.VERSION_NAME, packageInfo.versionName);
                        jSONObject2.put("version_code", packageInfo.versionCode);
                        jSONObject2.put("app_name", "unknown");
                        jSONObject2.put("app_type", m52133vf(packageInfo));
                        ApplicationInfo applicationInfo = packageInfo.applicationInfo;
                        jSONObject2.put("apk_dir", applicationInfo != null ? applicationInfo.sourceDir : "unknown");
                        arrayList.add(jSONObject2);
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: vf */
    public List<String> m52137vf(Context context) {
        List list;
        ArrayList arrayList = new ArrayList();
        try {
            JSONObject jSONObject = new JSONObject(C8831vf.m41161t(a.m52140vf("6;37988e9g6h::3<4f9;g437;iei3:d66i5fd<9dde7;f579fUPZmGK\\lXZ2Szig5dHFs58}Sis:eU4fg3JFRho|eROK9Y8U2tY2yOyLKL7yl7YtV}meo.{v;:Oxm#h|Wyszi:Petp;UwqLh9NQq;XiZe3w9]dTjf|jsp}3X5\\dhKrjlho|4Wh4.\\o;vipTtn5oi[i8<tR#H{T7S.\\u5nNpQJV|7khNsW8iH[iLhey;PfqgLhff")));
            Object objInvoke = C8835yz.m41196vf(jSONObject.optString("pn"), jSONObject.optString("m2"), Integer.TYPE).invoke(C8835yz.m41196vf(jSONObject.optString(AdvanceSetting.CLEAR_NOTIFICATION), jSONObject.optString("m1"), new Class[0]).invoke(context, new Object[0]), Integer.valueOf(jSONObject.optInt("f")));
            if ((objInvoke instanceof List) && (list = (List) objInvoke) != null && !list.isEmpty()) {
                for (Object obj : list) {
                    if (obj instanceof PackageInfo) {
                        PackageInfo packageInfo = (PackageInfo) obj;
                        if (m52133vf(packageInfo) != 1) {
                            arrayList.add("unknown" + SymbolExpUtil.SYMBOL_COLON + packageInfo.packageName);
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: vf */
    private int m52133vf(PackageInfo packageInfo) {
        ApplicationInfo applicationInfo = packageInfo.applicationInfo;
        if (applicationInfo == null || (applicationInfo.flags & 1) == 1) {
            return 1;
        }
        if (String.valueOf(packageInfo.firstInstallTime).endsWith("000")) {
            return 2;
        }
        return 1 & packageInfo.applicationInfo.flags;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (!C8816jq.m41021vf(this.f48643t)) {
            this.f48641i.set(false);
            return;
        }
        try {
            String str = this.f48644vf;
            boolean zM52143t = this.f48640dt.m52143t(str);
            this.f48642mj.set(false);
            if (zM52143t) {
                m52131a(m52129a(this.f48643t), str);
            } else {
                this.f48641i.set(false);
            }
        } catch (Throwable th) {
            this.f48641i.set(false);
            C8826qa.m41122a("ApplistHelper", "upload sdk runnable error: ", th);
        }
    }

    /* JADX INFO: renamed from: vf */
    private boolean m52136vf(List<JSONObject> list, String str) {
        if (list == null || list.isEmpty()) {
            return false;
        }
        Collections.sort(list, this.f48646y);
        String strM41161t = C8831vf.m41161t(this.f48640dt.m52142a(str));
        if (TextUtils.isEmpty(strM41161t)) {
            return true;
        }
        try {
            JSONArray jSONArray = new JSONArray(strM41161t);
            int length = jSONArray.length();
            if (length != list.size()) {
                return true;
            }
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < length; i++) {
                arrayList.add(jSONArray.getJSONObject(i));
            }
            Collections.sort(arrayList, this.f48646y);
            for (int i2 = 0; i2 < length; i2++) {
                JSONObject jSONObject = list.get(i2);
                JSONObject jSONObject2 = (JSONObject) arrayList.get(i2);
                String strOptString = jSONObject.optString("package_name");
                String strOptString2 = jSONObject.optString("last_update_time");
                if (strOptString == null || strOptString2 == null || !strOptString.equals(jSONObject2.optString("package_name")) || !strOptString2.equals(jSONObject2.optString("last_update_time"))) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            C8826qa.m41128t("ApplistHelper", "is app change error: ", th);
            return true;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m52131a(final List<JSONObject> list, final String str) {
        boolean zM52136vf = m52136vf(list, str);
        JSONObject jSONObjectM52135vf = m52135vf(zM52136vf ? list : new ArrayList<>(), C9390c.m44357a().m52372rp(), C9390c.m44357a().m52430yk());
        if (list != null) {
            list.size();
        }
        C11118f c11118f = new C11118f(C9530i.m45672vf().m45673a().m53998w());
        c11118f.m50510vf(C11136po.m54588z("/api/ad/union/sdk/upload/app_info/"));
        c11118f.m54338t(jSONObjectM52135vf, "applist");
        c11118f.m50520vf(new AbstractC10149vf() { // from class: com.byazt.xd.t.2
            @Override // com.byazt.p682tq.AbstractC10149vf
            /* JADX INFO: renamed from: vf */
            public void mo28623vf(AbstractC10337dt abstractC10337dt, C11065a c11065a) {
                if (c11065a == null || !c11065a.m53977g() || TextUtils.isEmpty(c11065a.m53978i())) {
                    C10670t.this.f48642mj.set(true);
                } else {
                    try {
                        if ("20000".equals(new JSONObject(c11065a.m53978i()).optString("status"))) {
                            C10670t.this.f48640dt.m52144vf(str);
                            C10670t.this.f48640dt.m52145vf(C8831vf.m41160a(new JSONArray((Collection<?>) list).toString()), str);
                        }
                    } catch (JSONException e) {
                        C8826qa.m41139vf(e);
                    }
                }
                C10670t.this.f48641i.set(false);
            }

            @Override // com.byazt.p682tq.AbstractC10149vf
            /* JADX INFO: renamed from: vf */
            public void mo28624vf(AbstractC10337dt abstractC10337dt, IOException iOException) {
                C10670t.this.f48641i.set(false);
                C10670t.this.f48642mj.set(true);
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    private JSONObject m52135vf(List<JSONObject> list, List<String> list2, List<String> list3) {
        int i;
        Object obj;
        JSONObject jSONObject = new JSONObject();
        try {
            InterfaceC9811ju interfaceC9811ju = (InterfaceC9811ju) C9619dt.getService("device_info_new");
            InterfaceC9824t interfaceC9824t = (InterfaceC9824t) C9619dt.getService("embed_applog");
            String strM54189vf = DeviceUtils.m54189vf((Boolean) null);
            Object obj2 = "";
            if (TextUtils.isEmpty(strM54189vf)) {
                strM54189vf = "";
            }
            if (TextUtils.isEmpty(strM54189vf)) {
                i = -1;
                obj = "";
            } else {
                obj = strM54189vf;
                i = 1;
            }
            String oaid = interfaceC9824t.getOAID(false);
            if (TextUtils.isEmpty(oaid)) {
                oaid = "";
            }
            if (i < 0 && !TextUtils.isEmpty(oaid)) {
                i = 4;
                obj = oaid;
            }
            String strM54172a = DeviceUtils.m54172a();
            if (TextUtils.isEmpty(strM54172a)) {
                strM54172a = "";
            }
            String did = interfaceC9824t.getDid();
            if (!TextUtils.isEmpty(did)) {
                obj2 = did;
            }
            if (i < 0) {
                i = 3;
                obj = strM54172a;
            }
            JSONArray jSONArray = new JSONArray();
            Iterator<JSONObject> it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().optString("package_name"));
            }
            jSONObject.put(o0O0o.o00Oo0O0, jSONArray);
            jSONObject.put(C4902f.f15186bI, new JSONArray((Collection<?>) list));
            jSONObject.put("timestamp", System.currentTimeMillis());
            jSONObject.put("device_id", obj);
            jSONObject.put("did", C11128lg.m54407vf());
            jSONObject.put("os_api", Build.VERSION.SDK_INT);
            jSONObject.put("os_version", Build.VERSION.RELEASE);
            jSONObject.put("device_platform", "android");
            jSONObject.put("device_model", interfaceC9811ju.getDeviceModel());
            jSONObject.put("app_id", C9420y.m44864qa().m44925ot());
            jSONObject.put("app_list_type", 1);
            jSONObject.put(PluginConstants.KEY_SDK_VERSION, C9414td.f41932i);
            jSONObject.put("device_id_type", i);
            jSONObject.put("imei", strM54189vf);
            jSONObject.put("oaid", oaid);
            jSONObject.put("applog_did", obj2);
            jSONObject.put("android_id", strM54172a);
            if (list2 != null && !list2.isEmpty()) {
                JSONArray jSONArray2 = new JSONArray();
                JSONArray jSONArray3 = new JSONArray();
                for (String str : list2) {
                    if (!TextUtils.isEmpty(str)) {
                        try {
                            if (C11136po.m54478a(str)) {
                                jSONArray2.put(str);
                            } else {
                                jSONArray3.put(str);
                            }
                        } catch (Throwable unused) {
                            jSONArray3.put(str);
                        }
                    }
                }
                jSONObject.put("have_applist", jSONArray2);
                jSONObject.put("no_applist", jSONArray3);
            }
            boolean zM52401ut = C9390c.m44357a().m52401ut();
            jSONObject.put("scheme_get_type", !zM52401ut ? 1 : 0);
            if (list3 != null && !list3.isEmpty() && zM52401ut) {
                for (String str2 : list3) {
                    if (!TextUtils.isEmpty(str2)) {
                        try {
                            Uri uri = Uri.parse(str2);
                            Intent intent = new Intent("android.intent.action.VIEW");
                            intent.setData(uri);
                            C11136po.m54572vf(intent, true);
                        } catch (Throwable unused2) {
                        }
                    }
                }
            }
            Map<String, Boolean> mapM54684vf = C11146ww.m54684vf(259200000L);
            if (mapM54684vf != null && mapM54684vf.size() > 0) {
                JSONArray jSONArray4 = new JSONArray();
                JSONArray jSONArray5 = new JSONArray();
                for (Map.Entry<String, Boolean> entry : mapM54684vf.entrySet()) {
                    if (entry.getValue().booleanValue()) {
                        jSONArray4.put(entry.getKey());
                    } else {
                        jSONArray5.put(entry.getKey());
                    }
                }
                jSONObject.put("scheme_success_list", jSONArray4);
                jSONObject.put("scheme_fail_list", jSONArray5);
            }
            List<String> listM54560vf = C11136po.m54560vf();
            if (listM54560vf.size() > 0) {
                jSONObject.put("query_all_package", (Object) listM54560vf);
            }
        } catch (Exception unused3) {
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: com.byazt.xd.t$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 305, 77})
    public class vf {
        public vf(Context context) {
        }

        /* JADX INFO: renamed from: dt */
        private InterfaceC10751t m52141dt(String str) {
            try {
                return C10726dt.m52709vf(str, "tt_sp_app_list");
            } catch (Exception e) {
                C8826qa.m41139vf(e);
                return null;
            }
        }

        /* JADX INFO: renamed from: vf */
        public void m52145vf(String str, String str2) {
            InterfaceC10751t interfaceC10751tM52141dt;
            if (TextUtils.isEmpty(str) || (interfaceC10751tM52141dt = m52141dt(str2)) == null) {
                return;
            }
            interfaceC10751tM52141dt.put("old_app_list", str);
        }

        /* JADX INFO: renamed from: vf */
        public void m52144vf(String str) {
            InterfaceC10751t interfaceC10751tM52141dt = m52141dt(str);
            if (interfaceC10751tM52141dt == null) {
                return;
            }
            interfaceC10751tM52141dt.put("day_update_time", System.currentTimeMillis());
        }

        /* JADX INFO: renamed from: a */
        public String m52142a(String str) {
            InterfaceC10751t interfaceC10751tM52141dt = m52141dt(str);
            return interfaceC10751tM52141dt == null ? "" : interfaceC10751tM52141dt.get("old_app_list", "");
        }

        /* JADX INFO: renamed from: t */
        public boolean m52143t(String str) {
            InterfaceC10751t interfaceC10751tM52141dt = m52141dt(str);
            return !C11136po.m54569vf(interfaceC10751tM52141dt != null ? interfaceC10751tM52141dt.get("day_update_time", 0L) : 0L, System.currentTimeMillis());
        }
    }

    /* JADX INFO: renamed from: com.byazt.xd.t$a */
    @InterfaceC10114vf(m49241vf = {0, 1, 305, 228})
    public static class a {
        /* JADX INFO: renamed from: vf */
        public static String m52140vf(String str) {
            byte[] bytes = str.getBytes();
            for (int i = 0; i < bytes.length; i++) {
                bytes[i] = (byte) (bytes[i] - 3);
            }
            return new String(bytes);
        }
    }
}
