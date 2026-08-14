package com.byazt.p429ia;

import android.text.TextUtils;
import com.taobao.android.weex_framework.util.AtomString;

/* JADX INFO: renamed from: com.byazt.ia.p */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC8226p {
    PUBLIC,
    PROTECTED,
    PRIVATE;

    /* JADX INFO: renamed from: vf */
    public static EnumC8226p m37339vf(String str) {
        if (TextUtils.isEmpty(str)) {
            return PUBLIC;
        }
        String lowerCase = str.toLowerCase();
        if (TextUtils.equals(AtomString.ATOM_protected, lowerCase)) {
            return PROTECTED;
        }
        if (TextUtils.equals("private", lowerCase)) {
            return PRIVATE;
        }
        return PUBLIC;
    }

    @Override // java.lang.Enum
    public String toString() {
        if (this == PRIVATE) {
            return "private";
        }
        if (this == PROTECTED) {
            return AtomString.ATOM_protected;
        }
        return AtomString.ATOM_public;
    }
}
