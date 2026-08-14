package com.taobao.android.weex;

import androidx.annotation.RestrictTo;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'CANAL_MAIN' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public final class WeexInstanceInternalMode {
    private static final /* synthetic */ WeexInstanceInternalMode[] $VALUES;
    public static final WeexInstanceInternalMode CANAL_MAIN;
    public static final WeexInstanceInternalMode CANAL_SUB;
    public static final WeexInstanceInternalMode DOM;
    public static final WeexInstanceInternalMode MUS;
    public static final WeexInstanceInternalMode SCRIPT;

    /* JADX INFO: renamed from: XR */
    public static final WeexInstanceInternalMode f71268XR;
    public final WeexInstanceMode instanceMode;

    public static WeexInstanceInternalMode valueOf(String str) {
        return (WeexInstanceInternalMode) Enum.valueOf(WeexInstanceInternalMode.class, str);
    }

    public static WeexInstanceInternalMode[] values() {
        return (WeexInstanceInternalMode[]) $VALUES.clone();
    }

    static {
        WeexInstanceInternalMode weexInstanceInternalMode = new WeexInstanceInternalMode("DOM", 0, WeexInstanceMode.DOM);
        DOM = weexInstanceInternalMode;
        WeexInstanceInternalMode weexInstanceInternalMode2 = new WeexInstanceInternalMode("MUS", 1, WeexInstanceMode.MUS);
        MUS = weexInstanceInternalMode2;
        WeexInstanceInternalMode weexInstanceInternalMode3 = new WeexInstanceInternalMode("XR", 2, WeexInstanceMode.XR);
        f71268XR = weexInstanceInternalMode3;
        WeexInstanceMode weexInstanceMode = WeexInstanceMode.CANAL;
        WeexInstanceInternalMode weexInstanceInternalMode4 = new WeexInstanceInternalMode("CANAL_MAIN", 3, weexInstanceMode);
        CANAL_MAIN = weexInstanceInternalMode4;
        WeexInstanceInternalMode weexInstanceInternalMode5 = new WeexInstanceInternalMode("CANAL_SUB", 4, weexInstanceMode);
        CANAL_SUB = weexInstanceInternalMode5;
        WeexInstanceInternalMode weexInstanceInternalMode6 = new WeexInstanceInternalMode("SCRIPT", 5, WeexInstanceMode.SCRIPT);
        SCRIPT = weexInstanceInternalMode6;
        $VALUES = new WeexInstanceInternalMode[]{weexInstanceInternalMode, weexInstanceInternalMode2, weexInstanceInternalMode3, weexInstanceInternalMode4, weexInstanceInternalMode5, weexInstanceInternalMode6};
    }

    private WeexInstanceInternalMode(String str, int i, WeexInstanceMode weexInstanceMode) {
        this.instanceMode = weexInstanceMode;
    }
}
