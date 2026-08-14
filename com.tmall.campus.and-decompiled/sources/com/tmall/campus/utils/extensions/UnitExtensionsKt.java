package com.tmall.campus.utils.extensions;

import android.content.res.Resources;
import android.util.TypedValue;
import com.kuaishou.weapon.p887p0.C13009t;
import com.tmall.campus.utils.DeviceUtils;
import kotlin.Metadata;

/* JADX INFO: compiled from: UnitExtensions.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0010\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\"\u0015\u0010\u0003\u001a\u00020\u0000*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0001\u0010\u0002\"\u0015\u0010\u0003\u001a\u00020\u0000*\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0001\u0010\u0005\"\u0015\u0010\u0007\u001a\u00020\u0000*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0002\"\u0015\u0010\u0007\u001a\u00020\u0000*\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0005\"\u0015\u0010\t\u001a\u00020\u0000*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\b\u0010\u0002\"\u0015\u0010\t\u001a\u00020\u0000*\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\b\u0010\u0005¨\u0006\n"}, m86443d2 = {"", "getDp", "(F)F", C13009t.f54756q, "", "(I)F", "getSp", "sp", "getCorrectDp", "correctDp", "campus_utils_release"}, m86444k = 2, m86445mv = {1, 9, 0})
public final class UnitExtensionsKt {
    public static final float getDp(float f) {
        return TypedValue.applyDimension(1, f, Resources.getSystem().getDisplayMetrics());
    }

    public static final float getDp(int i) {
        return TypedValue.applyDimension(1, i, Resources.getSystem().getDisplayMetrics());
    }

    public static final float getSp(float f) {
        return TypedValue.applyDimension(2, f, Resources.getSystem().getDisplayMetrics());
    }

    public static final float getSp(int i) {
        return TypedValue.applyDimension(2, i, Resources.getSystem().getDisplayMetrics());
    }

    public static final float getCorrectDp(float f) {
        try {
            return f * (DeviceUtils.INSTANCE.getScreenWidth() / 375);
        } catch (Exception unused) {
            return getDp(f);
        }
    }

    public static final float getCorrectDp(int i) {
        try {
            return i * (DeviceUtils.INSTANCE.getScreenWidth() / 375);
        } catch (Exception unused) {
            return getDp(i);
        }
    }
}
