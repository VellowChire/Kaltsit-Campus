package com.vivo.push.util;

import android.content.ContentResolver;
import android.content.Context;
import android.provider.Settings;

/* JADX INFO: renamed from: com.vivo.push.util.v */
/* JADX INFO: compiled from: SettingsCache.java */
/* JADX INFO: loaded from: classes8.dex */
final class C24084v implements InterfaceC24066d {

    /* JADX INFO: renamed from: a */
    private ContentResolver f75842a;

    @Override // com.vivo.push.util.InterfaceC24066d
    /* JADX INFO: renamed from: a */
    public final boolean mo83601a(Context context) {
        if (!C24072j.m83614b()) {
            return false;
        }
        this.f75842a = context.getContentResolver();
        return true;
    }

    @Override // com.vivo.push.util.InterfaceC24066d
    /* JADX INFO: renamed from: a */
    public final String mo83600a(String str, String str2) {
        try {
            return Settings.System.getString(this.f75842a, str);
        } catch (Exception e) {
            e.printStackTrace();
            C24077o.m83639b("SettingsCache", "getString error by ".concat(String.valueOf(str)));
            return str2;
        }
    }

    @Override // com.vivo.push.util.InterfaceC24066d
    /* JADX INFO: renamed from: b */
    public final void mo83602b(String str, String str2) {
        try {
            Settings.System.putString(this.f75842a, str, str2);
        } catch (Exception e) {
            e.printStackTrace();
            C24077o.m83639b("SettingsCache", "putString error by ".concat(String.valueOf(str)));
        }
    }
}
