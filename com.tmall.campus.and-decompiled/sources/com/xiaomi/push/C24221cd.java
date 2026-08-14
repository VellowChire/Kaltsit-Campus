package com.xiaomi.push;

import com.xiaomi.push.C24224ch;

/* JADX INFO: renamed from: com.xiaomi.push.cd */
/* JADX INFO: loaded from: classes8.dex */
public class C24221cd extends C24224ch.d {

    /* JADX INFO: renamed from: a */
    public String f76197a;

    public C24221cd(String str, String str2, String[] strArr, String str3) {
        super(str, str2, strArr);
        this.f76197a = str3;
    }

    /* JADX INFO: renamed from: a */
    public static C24221cd m84291a(String str) {
        return new C24221cd(str, "status = ?", new String[]{String.valueOf(2)}, "a job build to delete uploaded job");
    }
}
