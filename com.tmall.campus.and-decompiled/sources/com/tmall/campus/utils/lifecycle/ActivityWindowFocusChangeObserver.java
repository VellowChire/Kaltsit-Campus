package com.tmall.campus.utils.lifecycle;

import android.app.Activity;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: ActivityWindowFocusChangeObserver.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0010B\t\b\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR$\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u0011"}, m86443d2 = {"Lcom/tmall/campus/utils/lifecycle/ActivityWindowFocusChangeObserver;", "", "Landroid/app/Activity;", "activity", "", "hasFocus", "", "notifyCallbacks", "(Landroid/app/Activity;Z)V", "Ljava/util/ArrayList;", "Lcom/tmall/campus/utils/lifecycle/ActivityWindowFocusChangeObserver$GlobalWindowFocusChangeListener;", "Lkotlin/collections/ArrayList;", "callbacks", "Ljava/util/ArrayList;", "<init>", "()V", "GlobalWindowFocusChangeListener", "campus_utils_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nActivityWindowFocusChangeObserver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActivityWindowFocusChangeObserver.kt\ncom/tmall/campus/utils/lifecycle/ActivityWindowFocusChangeObserver\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,24:1\n1855#2,2:25\n*S KotlinDebug\n*F\n+ 1 ActivityWindowFocusChangeObserver.kt\ncom/tmall/campus/utils/lifecycle/ActivityWindowFocusChangeObserver\n*L\n18#1:25,2\n*E\n"})
public final class ActivityWindowFocusChangeObserver {

    @NotNull
    public static final ActivityWindowFocusChangeObserver INSTANCE = new ActivityWindowFocusChangeObserver();

    @NotNull
    public static final ArrayList<GlobalWindowFocusChangeListener> callbacks = new ArrayList<>();

    /* JADX INFO: compiled from: ActivityWindowFocusChangeObserver.kt */
    @Metadata(m86442d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, m86443d2 = {"Lcom/tmall/campus/utils/lifecycle/ActivityWindowFocusChangeObserver$GlobalWindowFocusChangeListener;", "", "onFocusChange", "", "activity", "Landroid/app/Activity;", "hasFocus", "", "campus_utils_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public interface GlobalWindowFocusChangeListener {
        void onFocusChange(@NotNull Activity activity, boolean hasFocus);
    }

    public final void notifyCallbacks(@NotNull Activity activity, boolean hasFocus) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Iterator<T> it = callbacks.iterator();
        while (it.hasNext()) {
            ((GlobalWindowFocusChangeListener) it.next()).onFocusChange(activity, hasFocus);
        }
    }
}
