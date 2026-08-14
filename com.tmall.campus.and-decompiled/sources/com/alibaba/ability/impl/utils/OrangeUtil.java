package com.alibaba.ability.impl.utils;

import com.taobao.orange.OrangeConfig;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: OrangeUtil.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class OrangeUtil {

    @NotNull
    public static final OrangeUtil INSTANCE = new OrangeUtil();
    public static boolean hasCheckedExistOrange;
    public static boolean isExistOrange;

    @JvmStatic
    public static final boolean enableMtopPostQ() {
        if (existOrange()) {
            return Intrinsics.areEqual("true", OrangeConfig.getInstance().getConfig("ability_kit", "enableMtopPostQ", "true"));
        }
        return false;
    }

    @JvmStatic
    public static final boolean existOrange() {
        boolean z;
        if (hasCheckedExistOrange) {
            return isExistOrange;
        }
        try {
            OrangeConfig.getInstance();
            z = true;
        } catch (ClassNotFoundException | NoClassDefFoundError | NoSuchMethodError | NoSuchMethodException unused) {
            z = false;
        }
        isExistOrange = z;
        hasCheckedExistOrange = true;
        return z;
    }
}
