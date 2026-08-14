package com.kwad.sdk.core.local;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.request.model.C15129f;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15528f;
import com.kwad.sdk.utils.C15548ac;
import com.ubixnow.ooooo.oOO000o;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.local.a */
/* JADX INFO: loaded from: classes5.dex */
public class C15069a {
    private static volatile C15069a aSN;
    public static ThreadLocal<SimpleDateFormat> aSO = new ThreadLocal<SimpleDateFormat>() { // from class: com.kwad.sdk.core.local.a.1
        @Override // java.lang.ThreadLocal
        @Nullable
        public final /* synthetic */ SimpleDateFormat initialValue() {
            return m68560Md();
        }

        @Nullable
        /* JADX INFO: renamed from: Md */
        private static SimpleDateFormat m68560Md() {
            return new SimpleDateFormat(oOO000o.OooO00o);
        }
    };

    /* JADX INFO: renamed from: LY */
    public static C15069a m68549LY() {
        if (aSN == null) {
            synchronized (C15069a.class) {
                try {
                    if (aSN == null) {
                        aSN = new C15069a();
                    }
                } finally {
                }
            }
        }
        return aSN;
    }

    /* JADX INFO: renamed from: LZ */
    public static boolean m68550LZ() {
        List<C15129f> listM68558ew = m68558ew(15);
        if (listM68558ew.size() == 0) {
            return true;
        }
        long j = -1;
        int i = 0;
        for (C15129f c15129f : listM68558ew) {
            i += c15129f.count;
            long j2 = c15129f.aXx;
            if (j2 > j) {
                j = j2;
            }
        }
        C14994c.m68247d("AdCounter", "onBind localCountCheck: allCount: " + i + ", lastShowTime: " + j);
        if (i > m68552Mb()) {
            return false;
        }
        return j + (m68553Mc() * 1000) <= System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: cG */
    public static void m68556cG(AdTemplate adTemplate) {
        if (adTemplate.watched) {
            C14994c.m68247d("AdCounter", "startWatchAd this ad has been watched.");
        } else {
            m68557cH(adTemplate);
        }
    }

    /* JADX INFO: renamed from: Ma */
    public static List<C15129f> m68551Ma() {
        if (((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).getContext() == null) {
            return null;
        }
        String string = getString("ksadsdk_local_ad_task_info_adstyle_data");
        ArrayList<C15129f> arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONArray(string);
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                C15129f c15129f = new C15129f();
                c15129f.parseJson(jSONObject);
                arrayList.add(c15129f);
            }
        } catch (Exception unused) {
        }
        ArrayList arrayList2 = new ArrayList();
        for (C15129f c15129f2 : arrayList) {
            if (m68555a(c15129f2)) {
                arrayList2.add(c15129f2);
            }
        }
        return arrayList2;
    }

    @NonNull
    /* JADX INFO: renamed from: ew */
    private static List<C15129f> m68558ew(int i) {
        ArrayList arrayList = new ArrayList();
        List<C15129f> listM68551Ma = m68551Ma();
        if (listM68551Ma != null && listM68551Ma.size() != 0) {
            for (C15129f c15129f : listM68551Ma) {
                if (15 == c15129f.adStyle) {
                    arrayList.add(c15129f);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: g */
    public static void m68559g(int i, long j) {
        Context context = ((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).getContext();
        if (context == null) {
            return;
        }
        context.getSharedPreferences("ksadsdk_local_ad_task_info", 0).edit().putInt("reward_aggregation_max_per_day", i).putLong("reward_aggregation_min_interval", j).apply();
    }

    /* JADX INFO: renamed from: Mb */
    private static int m68552Mb() {
        Context context = ((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).getContext();
        if (context == null) {
            return 30;
        }
        return context.getSharedPreferences("ksadsdk_local_ad_task_info", 0).getInt("reward_aggregation_max_per_day", 30);
    }

    /* JADX INFO: renamed from: Mc */
    private static long m68553Mc() {
        Context context = ((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).getContext();
        if (context == null) {
            return 1200L;
        }
        return context.getSharedPreferences("ksadsdk_local_ad_task_info", 0).getLong("reward_aggregation_min_interval", 1200L);
    }

    /* JADX INFO: renamed from: a */
    private static boolean m68555a(@NonNull C15129f c15129f) {
        long j = c15129f.aXx;
        if (j <= 0) {
            return false;
        }
        SimpleDateFormat simpleDateFormat = aSO.get();
        return simpleDateFormat.format(new Date(j)).equals(simpleDateFormat.format(new Date()));
    }

    /* JADX INFO: renamed from: cH */
    private static void m68557cH(AdTemplate adTemplate) {
        int iM69176eW = C15136e.m69176eW(adTemplate);
        int iM69162eI = C15136e.m69162eI(adTemplate);
        List listM68551Ma = m68551Ma();
        if (listM68551Ma == null || listM68551Ma.size() == 0) {
            listM68551Ma = new ArrayList();
            listM68551Ma.add(new C15129f(iM69162eI, iM69176eW, 1, System.currentTimeMillis()));
        } else {
            Iterator it = listM68551Ma.iterator();
            while (true) {
                if (it.hasNext()) {
                    C15129f c15129f = (C15129f) it.next();
                    if (c15129f.adStyle == iM69162eI && c15129f.taskType == iM69176eW) {
                        c15129f.count++;
                        if (!m68555a(c15129f)) {
                            c15129f.count = 1;
                            c15129f.m68766aL(System.currentTimeMillis());
                        }
                    }
                } else {
                    listM68551Ma.add(new C15129f(iM69162eI, iM69176eW, 1, System.currentTimeMillis()));
                    break;
                }
            }
        }
        m68554T("ksadsdk_local_ad_task_info_adstyle_data", C15548ac.m70812Y(listM68551Ma).toString());
        adTemplate.watched = true;
    }

    /* JADX INFO: renamed from: T */
    private static void m68554T(String str, String str2) {
        Context context = ((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).getContext();
        if (context == null) {
            return;
        }
        context.getSharedPreferences("ksadsdk_local_ad_task_info", 0).edit().putString(str, str2).apply();
    }

    private static String getString(String str) {
        Context context = ((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).getContext();
        if (context == null) {
            return null;
        }
        try {
            return context.getSharedPreferences("ksadsdk_local_ad_task_info", 0).getString(str, null);
        } catch (Throwable th) {
            C14994c.printStackTrace(th);
            return null;
        }
    }
}
