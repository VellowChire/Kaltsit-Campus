package com.taobao.themis.utils;

import android.app.Activity;
import com.taobao.tao.util.SystemBarDecorator;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: TBSystemBarUtils.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\u000b"}, m86443d2 = {"Lcom/taobao/themis/utils/TBSystemBarUtils;", "", "Landroid/app/Activity;", "activity", "", "dark", "", "enableStatusBarImmersive", "(Landroid/app/Activity;Z)V", "<init>", "()V", "themis_utils_release"}, m86444k = 1, m86445mv = {1, 6, 0})
public final class TBSystemBarUtils {

    @NotNull
    public static final TBSystemBarUtils INSTANCE = new TBSystemBarUtils();

    @JvmStatic
    public static final void enableStatusBarImmersive(@NotNull Activity activity, boolean dark) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        new SystemBarDecorator(activity).enableImmersiveStatusBar(dark);
    }
}
