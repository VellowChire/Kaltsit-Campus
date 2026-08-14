package com.tmall.campus.utils.extensions;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: FragmentExtensions.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, m86443d2 = {"isAlive", "", "Landroidx/fragment/app/Fragment;", "campus_utils_release"}, m86444k = 2, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class FragmentExtensionsKt {
    public static final boolean isAlive(@NotNull Fragment fragment) {
        FragmentActivity activity;
        FragmentActivity activity2;
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        return (fragment.isDetached() || !fragment.isAdded() || (activity = fragment.getActivity()) == null || activity.isFinishing() || (activity2 = fragment.getActivity()) == null || activity2.isDestroyed() || fragment.getView() == null) ? false : true;
    }
}
