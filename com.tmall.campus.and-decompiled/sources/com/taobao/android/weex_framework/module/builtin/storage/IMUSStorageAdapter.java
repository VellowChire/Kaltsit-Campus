package com.taobao.android.weex_framework.module.builtin.storage;

import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public interface IMUSStorageAdapter {

    public interface OnResultReceivedListener {
        void onReceived(Map<String, Object> map);
    }

    void close();

    void getAllKeys(OnResultReceivedListener onResultReceivedListener);

    String getItem(String str);

    void getItem(String str, OnResultReceivedListener onResultReceivedListener);

    void getItems(String str, OnResultReceivedListener onResultReceivedListener);

    void length(OnResultReceivedListener onResultReceivedListener);

    void removeItem(String str, OnResultReceivedListener onResultReceivedListener);

    void setItem(String str, String str2, OnResultReceivedListener onResultReceivedListener);

    void setItemPersistent(String str, String str2, OnResultReceivedListener onResultReceivedListener);
}
