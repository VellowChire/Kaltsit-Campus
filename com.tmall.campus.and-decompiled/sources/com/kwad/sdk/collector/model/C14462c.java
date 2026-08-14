package com.kwad.sdk.collector.model;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.sdk.collector.AppStatusNative;
import com.kwad.sdk.collector.AppStatusRules;
import com.kwad.sdk.collector.model.jni.AnalyseTaskNative;
import com.kwad.sdk.collector.model.jni.AppRunningInfoNative;
import com.kwad.sdk.collector.model.jni.RulesTargetNative;
import com.kwad.sdk.core.p1107d.C14994c;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.collector.model.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C14462c {
    /* JADX INFO: renamed from: a */
    public static void m66722a(@NonNull AppStatusRules.Strategy strategy, @NonNull List<InterfaceC14460a> list) {
        ArrayList<InterfaceC14463d> target = strategy.getTarget();
        if (target == null || target.size() == 0) {
            return;
        }
        for (InterfaceC14463d interfaceC14463d : target) {
            if (m66725b(interfaceC14463d) != null && m66725b(interfaceC14463d).size() != 0) {
                String strM66721a = m66721a(interfaceC14463d);
                HashSet hashSet = new HashSet(m66725b(interfaceC14463d));
                long startTimeWithMS = strategy.getStartTimeWithMS();
                AppRunningInfoNative appRunningInfoNativeM66719a = m66719a(strM66721a, strategy);
                if (appRunningInfoNativeM66719a != null) {
                    list.add(new AnalyseTaskNative(appRunningInfoNativeM66719a, hashSet, startTimeWithMS));
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static AppRunningInfoNative m66719a(String str, @Nullable AppStatusRules.Strategy strategy) {
        try {
            return new AppRunningInfoNative(strategy == null ? -1L : strategy.getHistoryGranularity(), "", str);
        } catch (Throwable th) {
            C14994c.printStackTraceOnly(th);
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public static ArrayList<InterfaceC14463d> m66727d(JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        return m66728e(jSONArray);
    }

    /* JADX INFO: renamed from: e */
    private static ArrayList<InterfaceC14463d> m66728e(@NonNull JSONArray jSONArray) {
        JSONObject jSONObject;
        ArrayList<InterfaceC14463d> arrayList = new ArrayList<>();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            try {
                jSONObject = jSONArray.getJSONObject(i);
            } catch (JSONException unused) {
                jSONObject = null;
            }
            if (jSONObject != null) {
                RulesTargetNative rulesTargetNative = new RulesTargetNative();
                rulesTargetNative.parseJson(jSONObject);
                arrayList.add(rulesTargetNative);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public static String m66721a(InterfaceC14463d interfaceC14463d) {
        if (interfaceC14463d instanceof RulesTargetNative) {
            return AppStatusNative.rulesTargetGetPackageName((RulesTargetNative) interfaceC14463d);
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    private static List<String> m66725b(InterfaceC14463d interfaceC14463d) {
        if (interfaceC14463d instanceof RulesTargetNative) {
            return Arrays.asList(AppStatusNative.rulesTargetGetPaths((RulesTargetNative) interfaceC14463d));
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static String m66720a(InterfaceC14461b interfaceC14461b) {
        if (interfaceC14461b instanceof AppRunningInfoNative) {
            return AppStatusNative.appRunningInfoGetName((AppRunningInfoNative) interfaceC14461b);
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static String m66724b(InterfaceC14461b interfaceC14461b) {
        if (interfaceC14461b instanceof AppRunningInfoNative) {
            return AppStatusNative.appRunningInfoGetPackageName((AppRunningInfoNative) interfaceC14461b);
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static long m66726c(InterfaceC14461b interfaceC14461b) {
        if (interfaceC14461b instanceof AppRunningInfoNative) {
            return AppStatusNative.appRunningInfoGetLastRunningTime((AppRunningInfoNative) interfaceC14461b);
        }
        return 0L;
    }

    /* JADX INFO: renamed from: a */
    public static void m66723a(InterfaceC14461b interfaceC14461b, long j) {
        AppStatusNative.appRunningInfoSetLastRunningTime((AppRunningInfoNative) interfaceC14461b, j);
    }
}
