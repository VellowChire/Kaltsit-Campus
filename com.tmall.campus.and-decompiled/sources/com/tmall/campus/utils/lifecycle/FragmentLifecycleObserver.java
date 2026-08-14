package com.tmall.campus.utils.lifecycle;

import androidx.fragment.app.Fragment;
import com.taobao.android.abilitykit.ability.pop.render.IAKPopRender;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: FragmentLifecycleObserver.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0013B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\tJ\u000e\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0005J\u000e\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0005R\u001e\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, m86443d2 = {"Lcom/tmall/campus/utils/lifecycle/FragmentLifecycleObserver;", "", "()V", "callbacks", "Ljava/util/ArrayList;", "Lcom/tmall/campus/utils/lifecycle/FragmentLifecycleObserver$OnFragmentLifecycleListener;", "Lkotlin/collections/ArrayList;", "lastResumedFragment", "Ljava/lang/ref/WeakReference;", "Landroidx/fragment/app/Fragment;", "lastResumedFragmentBlacklist", "", "", "dispatchFragmentResumed", "", IAKPopRender.RenderType.FRAGMENT, "registerCallback", "listener", "unregisterCallback", "OnFragmentLifecycleListener", "campus_utils_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nFragmentLifecycleObserver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentLifecycleObserver.kt\ncom/tmall/campus/utils/lifecycle/FragmentLifecycleObserver\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,43:1\n1#2:44\n1855#3,2:45\n*S KotlinDebug\n*F\n+ 1 FragmentLifecycleObserver.kt\ncom/tmall/campus/utils/lifecycle/FragmentLifecycleObserver\n*L\n37#1:45,2\n*E\n"})
public final class FragmentLifecycleObserver {

    @Nullable
    public static WeakReference<Fragment> lastResumedFragment;

    @NotNull
    public static final FragmentLifecycleObserver INSTANCE = new FragmentLifecycleObserver();

    @NotNull
    public static final Set<String> lastResumedFragmentBlacklist = SetsKt__SetsJVMKt.setOf("CommodityFragment");

    @NotNull
    public static final ArrayList<OnFragmentLifecycleListener> callbacks = new ArrayList<>();

    /* JADX INFO: compiled from: FragmentLifecycleObserver.kt */
    @Metadata(m86442d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, m86443d2 = {"Lcom/tmall/campus/utils/lifecycle/FragmentLifecycleObserver$OnFragmentLifecycleListener;", "", "onFragmentResumed", "", IAKPopRender.RenderType.FRAGMENT, "Landroidx/fragment/app/Fragment;", "campus_utils_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public interface OnFragmentLifecycleListener {
        void onFragmentResumed(@NotNull Fragment fragment);
    }

    public final void registerCallback(@NotNull OnFragmentLifecycleListener listener) {
        Fragment fragment;
        Intrinsics.checkNotNullParameter(listener, "listener");
        callbacks.add(listener);
        WeakReference<Fragment> weakReference = lastResumedFragment;
        if (weakReference == null || (fragment = weakReference.get()) == null) {
            return;
        }
        if (!fragment.isResumed()) {
            fragment = null;
        }
        if (fragment != null) {
            listener.onFragmentResumed(fragment);
        }
    }

    public final void unregisterCallback(@NotNull OnFragmentLifecycleListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        callbacks.remove(listener);
    }

    public final void dispatchFragmentResumed(@NotNull Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (!lastResumedFragmentBlacklist.contains(fragment.getClass().getSimpleName())) {
            lastResumedFragment = new WeakReference<>(fragment);
        }
        Iterator<T> it = callbacks.iterator();
        while (it.hasNext()) {
            ((OnFragmentLifecycleListener) it.next()).onFragmentResumed(fragment);
        }
    }
}
