package com.ali.user.mobile.filter;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public interface PreSdkLoginFilterCallback {
    void onFail(int i, Map<String, String> map);

    void onSuccess();
}
