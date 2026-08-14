package com.taobao.android.riverlogger;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.taobao.android.weex_framework.util.AtomString;

/* JADX INFO: loaded from: classes6.dex */
@Keep
public enum RVLLevel {
    Off(0, "Off"),
    Error(1, AtomString.ATOM_Error),
    Warn(2, "Warn"),
    Info(3, "Info"),
    Debug(4, "Debug"),
    Verbose(5, "Verbose");

    private final String name;
    public final int value;
    private static final RVLLevel[] levelValues = {Off, Error, Warn, Info, Debug, Verbose};

    RVLLevel(int i, @NonNull String str) {
        this.value = i;
        this.name = str;
    }

    public static RVLLevel valueOf(int i, RVLLevel rVLLevel) {
        if (i >= 0) {
            RVLLevel[] rVLLevelArr = levelValues;
            if (i < rVLLevelArr.length) {
                return rVLLevelArr[i];
            }
        }
        return rVLLevel;
    }

    public static RVLLevel parse(Object obj) {
        if (obj == null) {
            return Info;
        }
        if (obj instanceof String) {
            try {
                return valueOf((String) obj);
            } catch (Exception unused) {
            }
        } else if (obj instanceof Number) {
            return valueOf(((Number) obj).intValue(), Info);
        }
        return Info;
    }

    @Override // java.lang.Enum
    @NonNull
    public String toString() {
        return this.name;
    }
}
