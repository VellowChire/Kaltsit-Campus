package com.luck.picture.lib.interfaces;

import androidx.fragment.app.Fragment;

/* JADX INFO: loaded from: classes5.dex */
public interface OnPermissionsInterceptListener {
    boolean hasPermissions(Fragment fragment, String[] strArr);

    void requestPermission(Fragment fragment, String[] strArr, OnRequestPermissionListener onRequestPermissionListener);
}
