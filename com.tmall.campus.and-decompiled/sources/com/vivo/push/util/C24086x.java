package com.vivo.push.util;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: renamed from: com.vivo.push.util.x */
/* JADX INFO: compiled from: SpCache.java */
/* JADX INFO: loaded from: classes8.dex */
public final class C24086x implements InterfaceC24066d {

    /* JADX INFO: renamed from: a */
    private static String f75844a = "SpCache";

    /* JADX INFO: renamed from: b */
    private static String f75845b = "com.vivo.push.cache";

    /* JADX INFO: renamed from: c */
    private SharedPreferences f75846c;

    @Override // com.vivo.push.util.InterfaceC24066d
    /* JADX INFO: renamed from: a */
    public final boolean mo83601a(Context context) {
        if (this.f75846c != null) {
            return true;
        }
        this.f75846c = context.getSharedPreferences(f75845b, 0);
        return true;
    }

    @Override // com.vivo.push.util.InterfaceC24066d
    /* JADX INFO: renamed from: a */
    public final String mo83600a(String str, String str2) {
        String string = this.f75846c.getString(str, str2);
        C24077o.m83645d(f75844a, "getString " + str + " is " + string);
        return string;
    }

    @Override // com.vivo.push.util.InterfaceC24066d
    /* JADX INFO: renamed from: b */
    public final void mo83602b(String str, String str2) {
        SharedPreferences.Editor editorEdit = this.f75846c.edit();
        if (editorEdit != null) {
            editorEdit.putString(str, str2);
            C24064b.m83587a(editorEdit);
            C24077o.m83645d(f75844a, "putString by ".concat(String.valueOf(str)));
            return;
        }
        C24077o.m83639b(f75844a, "putString error by ".concat(String.valueOf(str)));
    }

    /* JADX INFO: renamed from: a */
    public final void m83674a() {
        SharedPreferences.Editor editorEdit = this.f75846c.edit();
        if (editorEdit != null) {
            editorEdit.clear();
            C24064b.m83587a(editorEdit);
        }
        C24077o.m83645d(f75844a, "system cache is cleared");
    }
}
