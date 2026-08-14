package com.ubixnow.ooooo;

import android.text.TextUtils;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: FeedbackMaterialBean.java */
/* JADX INFO: loaded from: classes8.dex */
public class o00O00o0 {
    public String OooO00o;
    public String OooO0O0;
    public Set<String> OooO0OO = new HashSet();

    public o00O00o0() {
    }

    public o00O00o0 OooO00o(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.OooO0OO.add(str);
        }
        return this;
    }

    public o00O00o0(String str, String str2) {
        this.OooO00o = str;
        this.OooO0O0 = str2;
    }

    public o00O00o0 OooO00o(List<String> list) {
        if (list != null && !list.isEmpty()) {
            this.OooO0OO.addAll(list);
        }
        return this;
    }
}
