package com.kuaishou.weapon.p887p0;

import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.text.TextUtils;
import com.kuaishou.weapon.p887p0.C13005p;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import p007cj.mobile.utils.Common;

/* JADX INFO: renamed from: com.kuaishou.weapon.p0.o */
/* JADX INFO: loaded from: classes5.dex */
public class C13004o {
    /* JADX INFO: renamed from: a */
    public static C13008s m58648a(JSONObject jSONObject) {
        C13005p c13005pM58649b = m58649b(jSONObject);
        if (c13005pM58649b == null) {
            return null;
        }
        int iM58650a = c13005pM58649b.m58650a();
        String strM58674l = c13005pM58649b.m58674l();
        String strM58672j = c13005pM58649b.m58672j();
        boolean z = c13005pM58649b.m58661d() == 1;
        boolean z2 = c13005pM58649b.m58670h() == 1;
        int iM58664e = c13005pM58649b.m58664e();
        String strM58658c = c13005pM58649b.m58658c();
        String strM58667f = c13005pM58649b.m58667f();
        String strM58655b = c13005pM58649b.m58655b();
        PackageInfo packageInfo = new PackageInfo();
        try {
            packageInfo.packageName = strM58667f;
            packageInfo.versionName = strM58674l;
            ApplicationInfo applicationInfo = new ApplicationInfo();
            if (!TextUtils.isEmpty(strM58667f) && !TextUtils.isEmpty(strM58655b) && strM58655b.startsWith(".")) {
                applicationInfo.name = strM58667f + strM58655b;
                applicationInfo.className = strM58667f + strM58655b;
            }
            applicationInfo.theme = c13005pM58649b.m58671i();
            packageInfo.applicationInfo = applicationInfo;
            List<C13005p.a> listM58675m = c13005pM58649b.m58675m();
            if (listM58675m != null && listM58675m.size() > 0) {
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < listM58675m.size(); i++) {
                    ActivityInfo activityInfo = new ActivityInfo();
                    activityInfo.name = listM58675m.get(i).m58681c();
                    activityInfo.theme = listM58675m.get(i).m58679b();
                    activityInfo.labelRes = listM58675m.get(i).m58676a();
                    if (!TextUtils.isEmpty(activityInfo.name)) {
                        arrayList.add(activityInfo);
                    }
                }
                if (arrayList.size() > 0) {
                    packageInfo.activities = (ActivityInfo[]) arrayList.toArray(new ActivityInfo[arrayList.size()]);
                }
            }
        } catch (Throwable unused) {
        }
        C13008s c13008s = new C13008s(packageInfo, iM58650a, strM58667f, strM58674l, strM58672j, strM58658c);
        c13008s.f54735v = z;
        c13008s.f54737x = iM58664e;
        int iM58682a = c13005pM58649b.m58673k() == null ? 0 : c13005pM58649b.m58673k().m58682a();
        int iM58684b = c13005pM58649b.m58673k() == null ? -1 : c13005pM58649b.m58673k().m58684b();
        c13008s.f54733t = iM58682a;
        c13008s.f54734u = iM58684b;
        c13008s.f54732s = System.currentTimeMillis();
        if (Build.VERSION.SDK_INT > 29 && z2) {
            z2 = c13005pM58649b.m58669g() == 1;
        }
        c13008s.f54738y = z2;
        return c13008s;
    }

    /* JADX INFO: renamed from: b */
    private static C13005p m58649b(JSONObject jSONObject) {
        try {
            C13005p c13005p = new C13005p();
            c13005p.m58651a(jSONObject.optInt("wk"));
            c13005p.m58653a(jSONObject.optString("wan"));
            c13005p.m58657b(jSONObject.optString(Common.wmStr));
            c13005p.m58656b(jSONObject.optInt("wo"));
            c13005p.m58659c(jSONObject.optInt("wpr"));
            c13005p.m58660c(jSONObject.optString(C12930bg.f54277q));
            c13005p.m58665e(jSONObject.optInt("ws", 1));
            c13005p.m58662d(jSONObject.optInt("wh", 0));
            c13005p.m58668f(jSONObject.optInt("wt"));
            c13005p.m58663d(jSONObject.optString("wu"));
            c13005p.m58666e(jSONObject.optString("wv"));
            JSONArray jSONArray = jSONObject.getJSONArray("wa");
            ArrayList arrayList = null;
            for (int i = 0; i < jSONArray.length(); i++) {
                C13005p.a aVar = new C13005p.a();
                JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                aVar.m58677a(jSONObject2.optInt(C13009t.f54750k));
                aVar.m58680b(jSONObject2.optInt("t"));
                aVar.m58678a(jSONObject2.getString("n"));
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(aVar);
            }
            c13005p.m58654a(arrayList);
            C13005p.b bVar = new C13005p.b();
            JSONObject jSONObject3 = jSONObject.getJSONObject("we");
            bVar.m58683a(jSONObject3.optInt("duration"));
            bVar.m58685b(jSONObject3.optInt("network"));
            c13005p.m58652a(bVar);
            return c13005p;
        } catch (Exception unused) {
            return null;
        }
    }
}
