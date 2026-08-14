package com.tmall.campus.utils;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.function.Predicate;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ActivityStack.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0005J\u000e\u0010\r\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0005J\u0006\u0010\u000e\u001a\u00020\u000fJ\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005J\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005J\u000e\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0014R\u001e\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, m86443d2 = {"Lcom/tmall/campus/utils/ActivityStack;", "", "()V", "activityList", "Ljava/util/ArrayList;", "Landroid/app/Activity;", "Lkotlin/collections/ArrayList;", "topActivity", "Ljava/lang/ref/WeakReference;", "finishAll", "", "finishCircularActivities", "activity", "finishSpecificActivity", "getActivityCount", "", "getPreActivity", "getTop", "init", "application", "Landroid/app/Application;", "campus_utils_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nActivityStack.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActivityStack.kt\ncom/tmall/campus/utils/ActivityStack\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,88:1\n1855#2,2:89\n1774#2,4:91\n350#2,7:95\n1855#2,2:102\n*S KotlinDebug\n*F\n+ 1 ActivityStack.kt\ncom/tmall/campus/utils/ActivityStack\n*L\n44#1:89,2\n76#1:91,4\n78#1:95,7\n84#1:102,2\n*E\n"})
public final class ActivityStack {

    @NotNull
    public static final ActivityStack INSTANCE = new ActivityStack();

    @NotNull
    public static final ArrayList<Activity> activityList = new ArrayList<>();

    @Nullable
    public static WeakReference<Activity> topActivity;

    public final void init(@NotNull Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        application.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: com.tmall.campus.utils.ActivityStack.init.1
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPaused(@NotNull Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivitySaveInstanceState(@NotNull Activity activity, @NotNull Bundle outState) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(outState, "outState");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStarted(@NotNull Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStopped(@NotNull Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityCreated(@NotNull Activity activity, @Nullable Bundle savedInstanceState) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                ActivityStack.activityList.add(activity);
                ActivityStack.topActivity = new WeakReference(activity);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityResumed(@NotNull Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                ActivityStack activityStack = ActivityStack.INSTANCE;
                ActivityStack.topActivity = new WeakReference(activity);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityDestroyed(@NotNull Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                ActivityStack.activityList.remove(activity);
            }
        });
    }

    public final void finishAll() {
        Iterator<T> it = activityList.iterator();
        while (it.hasNext()) {
            ((Activity) it.next()).finish();
        }
    }

    public final int getActivityCount() {
        return activityList.size();
    }

    @Nullable
    public final Activity getTop() {
        WeakReference<Activity> weakReference = topActivity;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Nullable
    public final Activity getPreActivity() {
        try {
            ArrayList<Activity> arrayList = activityList;
            if (arrayList.size() >= 2) {
                return arrayList.get(arrayList.size() - 2);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public final void finishSpecificActivity(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        try {
            activityList.remove(activity);
            activity.finish();
        } catch (Exception unused) {
        }
    }

    public final void finishCircularActivities(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        ArrayList<Activity> arrayList = activityList;
        if ((arrayList instanceof Collection) && arrayList.isEmpty()) {
            return;
        }
        Iterator<T> it = arrayList.iterator();
        int i = 0;
        int i2 = 0;
        while (it.hasNext()) {
            if (Intrinsics.areEqual(((Activity) it.next()).getClass(), activity.getClass()) && (i2 = i2 + 1) < 0) {
                CollectionsKt__CollectionsKt.throwCountOverflow();
            }
        }
        if (i2 <= 1) {
            return;
        }
        Iterator<Activity> it2 = activityList.iterator();
        while (true) {
            if (!it2.hasNext()) {
                i = -1;
                break;
            } else if (Intrinsics.areEqual(it2.next().getClass(), activity.getClass())) {
                break;
            } else {
                i++;
            }
        }
        int iLastIndexOf = activityList.lastIndexOf(activity);
        final ArrayList arrayList2 = new ArrayList();
        while (i < iLastIndexOf) {
            Activity activity2 = activityList.get(i);
            Intrinsics.checkNotNullExpressionValue(activity2, "get(...)");
            arrayList2.add(activity2);
            i++;
        }
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            ((Activity) it3.next()).finish();
        }
        ArrayList<Activity> arrayList3 = activityList;
        final Function1<Activity, Boolean> function1 = new Function1<Activity, Boolean>() { // from class: com.tmall.campus.utils.ActivityStack.finishCircularActivities.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@NotNull Activity it4) {
                Intrinsics.checkNotNullParameter(it4, "it");
                return Boolean.valueOf(arrayList2.contains(it4));
            }
        };
        arrayList3.removeIf(new Predicate() { // from class: com.tmall.campus.utils.ActivityStack$$ExternalSyntheticLambda0
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ActivityStack.finishCircularActivities$lambda$4(function1, obj);
            }
        });
        arrayList2.clear();
    }

    public static final boolean finishCircularActivities$lambda$4(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        return ((Boolean) tmp0.invoke(obj)).booleanValue();
    }
}
