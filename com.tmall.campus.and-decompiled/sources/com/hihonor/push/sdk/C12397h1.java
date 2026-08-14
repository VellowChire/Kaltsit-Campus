package com.hihonor.push.sdk;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: renamed from: com.hihonor.push.sdk.h1 */
/* JADX INFO: loaded from: classes4.dex */
public class C12397h1 {

    /* JADX INFO: renamed from: a */
    public final SharedPreferences f52687a;

    public C12397h1(Context context, String str) {
        if (context == null) {
            throw new NullPointerException("context is null!");
        }
        Context contextCreateDeviceProtectedStorageContext = context.createDeviceProtectedStorageContext();
        SharedPreferences sharedPreferences = contextCreateDeviceProtectedStorageContext.getSharedPreferences("move_to_de_records", 0);
        if (contextCreateDeviceProtectedStorageContext.moveSharedPreferencesFrom(context, str) & (!sharedPreferences.getBoolean(str, false))) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putBoolean(str, true);
            editorEdit.apply();
        }
        this.f52687a = contextCreateDeviceProtectedStorageContext.getSharedPreferences(str, 0);
    }

    /* JADX INFO: renamed from: a */
    public boolean m56059a(String str, String str2) {
        SharedPreferences.Editor editorEdit;
        SharedPreferences sharedPreferences = this.f52687a;
        if (sharedPreferences == null || (editorEdit = sharedPreferences.edit()) == null) {
            return false;
        }
        return editorEdit.putString(str, str2).commit();
    }

    /* JADX INFO: renamed from: a */
    public boolean m56058a(String str) {
        SharedPreferences.Editor editorEdit;
        SharedPreferences sharedPreferences = this.f52687a;
        if (sharedPreferences == null || (editorEdit = sharedPreferences.edit()) == null) {
            return false;
        }
        return editorEdit.remove(str).commit();
    }
}
