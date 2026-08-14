package com.kwad.sdk.collector;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.sdk.collector.AppStatusRules;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.sdk.collector.i */
/* JADX INFO: loaded from: classes5.dex */
public final class C14458i {
    /* JADX INFO: renamed from: c */
    public static List<AppStatusRules.Strategy> m66707c(@Nullable AppStatusRules appStatusRules) {
        if (appStatusRules == null) {
            return new ArrayList();
        }
        return appStatusRules.obtainNamedStrategyList();
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public static AppStatusRules.Strategy m66708d(@Nullable AppStatusRules appStatusRules) {
        if (appStatusRules == null) {
            return AppStatusRules.Strategy.LOCAL_DEFAULT;
        }
        return appStatusRules.obtainDefaultStrategy();
    }

    /* JADX INFO: renamed from: a */
    public static void m66704a(Context context, AppStatusRules.Strategy strategy, long j) {
        if (context == null || strategy == null) {
            return;
        }
        context.getSharedPreferences("ksadsdk_pref", 0).edit().putLong(m66706b(strategy), j).apply();
    }

    /* JADX INFO: renamed from: a */
    public static boolean m66705a(Context context, @NonNull AppStatusRules.Strategy strategy) {
        if (context == null) {
            return false;
        }
        long j = context.getSharedPreferences("ksadsdk_pref", 0).getLong(m66706b(strategy), -1L);
        if (j < 0) {
            return true;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long minLaunchIntervalWithMS = strategy.getMinLaunchIntervalWithMS();
        return minLaunchIntervalWithMS <= 0 || j + minLaunchIntervalWithMS < jCurrentTimeMillis;
    }

    /* JADX INFO: renamed from: b */
    private static String m66706b(AppStatusRules.Strategy strategy) {
        return "appstatus_strategy_pref_" + (strategy.getName() == null ? "defaultStrategy" : strategy.getName());
    }
}
