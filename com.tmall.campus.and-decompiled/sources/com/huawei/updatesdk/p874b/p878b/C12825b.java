package com.huawei.updatesdk.p874b.p878b;

import android.content.Context;
import android.content.SharedPreferences;
import com.huawei.updatesdk.p860a.p861a.p863c.p864a.p865a.C12796a;

/* JADX INFO: renamed from: com.huawei.updatesdk.b.b.b */
/* JADX INFO: loaded from: classes5.dex */
public class C12825b {

    /* JADX INFO: renamed from: a */
    private SharedPreferences f54036a;

    private C12825b(SharedPreferences sharedPreferences) {
        this.f54036a = sharedPreferences;
    }

    /* JADX INFO: renamed from: a */
    public static C12825b m57804a(String str, Context context) {
        SharedPreferences sharedPreferences;
        try {
            sharedPreferences = context.createDeviceProtectedStorageContext().getSharedPreferences(str, 0);
        } catch (Exception unused) {
            C12796a.m57642b("SharedPreferencesWrapper", "getSharedPreference error");
            sharedPreferences = null;
        }
        return new C12825b(sharedPreferences);
    }

    /* JADX INFO: renamed from: a */
    public long m57805a(String str, long j) {
        try {
            return this.f54036a.getLong(str, j);
        } catch (Exception unused) {
            return j;
        }
    }

    /* JADX INFO: renamed from: a */
    public String m57806a(String str, String str2) {
        try {
            return this.f54036a.getString(str, str2);
        } catch (Exception unused) {
            return str2;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m57807a(String str) {
        try {
            if (this.f54036a.contains(str)) {
                SharedPreferences.Editor editorEdit = this.f54036a.edit();
                editorEdit.remove(str);
                editorEdit.commit();
            }
        } catch (Exception unused) {
            C12796a.m57642b("SharedPreferencesWrapper", "remove error!!key:" + str);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m57808b(String str, long j) {
        try {
            SharedPreferences.Editor editorEdit = this.f54036a.edit();
            editorEdit.putLong(str, j);
            editorEdit.commit();
        } catch (Exception e) {
            C12796a.m57641a("SharedPreferencesWrapper", "putLong error!!key:" + str, e);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m57809b(String str, String str2) {
        try {
            SharedPreferences.Editor editorEdit = this.f54036a.edit();
            editorEdit.putString(str, str2);
            editorEdit.commit();
        } catch (Exception e) {
            C12796a.m57641a("SharedPreferencesWrapper", "putString error!!key:" + str, e);
        }
    }
}
