package com.baidu.passbqt.permissions;

/* JADX INFO: loaded from: classes2.dex */
public class PassPermissions {

    /* JADX INFO: renamed from: b */
    public static PassPermissions f22077b;

    /* JADX INFO: renamed from: b */
    public PermissionsDTO m18899b() {
        return null;
    }

    /* JADX INFO: renamed from: c */
    public PermissionsCallback m18900c() {
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static synchronized PassPermissions m18898a() {
        try {
            if (f22077b == null) {
                f22077b = new PassPermissions();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f22077b;
    }
}
