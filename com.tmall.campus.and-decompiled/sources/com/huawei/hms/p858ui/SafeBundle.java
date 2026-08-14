package com.huawei.hms.p858ui;

import android.os.Bundle;
import com.huawei.hms.base.p848ui.C12537a;

/* JADX INFO: loaded from: classes5.dex */
public class SafeBundle {

    /* JADX INFO: renamed from: a */
    public final Bundle f53669a;

    public SafeBundle() {
        this(new Bundle());
    }

    public boolean containsKey(String str) {
        try {
            return this.f53669a.containsKey(str);
        } catch (Exception unused) {
            C12537a.m56402a("SafeBundle", "containsKey exception. key:");
            return false;
        }
    }

    public Object get(String str) {
        try {
            return this.f53669a.get(str);
        } catch (Exception e) {
            C12537a.m56403a("SafeBundle", "get exception: " + e.getMessage(), true);
            return null;
        }
    }

    public Bundle getBundle() {
        return this.f53669a;
    }

    public int getInt(String str) {
        return getInt(str, 0);
    }

    public String getString(String str) {
        try {
            return this.f53669a.getString(str);
        } catch (Exception e) {
            C12537a.m56403a("SafeBundle", "getString exception: " + e.getMessage(), true);
            return "";
        }
    }

    public boolean isEmpty() {
        try {
            return this.f53669a.isEmpty();
        } catch (Exception unused) {
            C12537a.m56402a("SafeBundle", "isEmpty exception");
            return true;
        }
    }

    public int size() {
        try {
            return this.f53669a.size();
        } catch (Exception unused) {
            C12537a.m56402a("SafeBundle", "size exception");
            return 0;
        }
    }

    public String toString() {
        return this.f53669a.toString();
    }

    public SafeBundle(Bundle bundle) {
        this.f53669a = bundle == null ? new Bundle() : bundle;
    }

    public int getInt(String str, int i) {
        try {
            return this.f53669a.getInt(str, i);
        } catch (Exception e) {
            C12537a.m56403a("SafeBundle", "getInt exception: " + e.getMessage(), true);
            return i;
        }
    }

    public String getString(String str, String str2) {
        try {
            return this.f53669a.getString(str, str2);
        } catch (Exception e) {
            C12537a.m56403a("SafeBundle", "getString exception: " + e.getMessage(), true);
            return str2;
        }
    }
}
