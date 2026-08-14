package com.taobao.android.weex_framework.module.builtin;

import android.text.TextUtils;
import androidx.annotation.RestrictTo;
import com.taobao.android.weex.WeexAdapterFactory;
import com.taobao.android.weex.WeexCallback;
import com.taobao.android.weex.WeexInstanceImpl;
import com.taobao.android.weex.WeexValue;
import com.taobao.android.weex.module.WeexInnerModule;
import com.taobao.android.weex_framework.module.builtin.storage.IMUSStorageAdapter;
import com.taobao.android.weex_framework.module.builtin.storage.StorageResultHandler;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public final class WXStorageModule extends WeexInnerModule {
    public static final String[] METHODS = {"setItem", "removeItem", "getItem", "length", "getAllKeys", "setItemPersistent"};
    public static final String NAME = "storage";
    private final IMUSStorageAdapter mStorageAdapter = WeexAdapterFactory.getStorageAdapter();

    @Override // com.taobao.android.weex.module.WeexInnerModule
    public WeexValue callModuleMethod(WeexInstanceImpl weexInstanceImpl, String str, String str2, WeexValue[] weexValueArr) throws Exception {
        str2.hashCode();
        switch (str2) {
            case "length":
                length(weexValueArr);
                break;
            case "getItem":
                getItem(weexValueArr);
                break;
            case "getAllKeys":
                getAllKeys(weexValueArr);
                break;
            case "removeItem":
                removeItem(weexValueArr);
                break;
            case "setItemPersistent":
                setItemPersistent(weexValueArr);
                break;
            case "setItem":
                setItem(weexValueArr);
                break;
        }
        return null;
    }

    private void setItem(WeexValue[] weexValueArr) throws Exception {
        argCount(weexValueArr, 3);
        String stringValueOrNull = getArg(weexValueArr, 0).toStringValueOrNull();
        String stringValueOrNull2 = getArg(weexValueArr, 1).toStringValueOrNull();
        final WeexCallback callback = getCallback(weexValueArr, 2);
        if (TextUtils.isEmpty(stringValueOrNull)) {
            StorageResultHandler.handleInvalidParam(callback);
        } else {
            this.mStorageAdapter.setItem(stringValueOrNull, stringValueOrNull2, new IMUSStorageAdapter.OnResultReceivedListener() { // from class: com.taobao.android.weex_framework.module.builtin.WXStorageModule.1
                @Override // com.taobao.android.weex_framework.module.builtin.storage.IMUSStorageAdapter.OnResultReceivedListener
                public void onReceived(Map<String, Object> map) {
                    WeexCallback weexCallback = callback;
                    if (weexCallback != null) {
                        weexCallback.invoke(map);
                    }
                }
            });
        }
    }

    private void removeItem(WeexValue[] weexValueArr) throws Exception {
        argCount(weexValueArr, 2);
        String stringValueOrNull = getArg(weexValueArr, 0).toStringValueOrNull();
        final WeexCallback callback = getCallback(weexValueArr, 1);
        if (TextUtils.isEmpty(stringValueOrNull)) {
            StorageResultHandler.handleInvalidParam(callback);
        } else {
            this.mStorageAdapter.removeItem(stringValueOrNull, new IMUSStorageAdapter.OnResultReceivedListener() { // from class: com.taobao.android.weex_framework.module.builtin.WXStorageModule.2
                @Override // com.taobao.android.weex_framework.module.builtin.storage.IMUSStorageAdapter.OnResultReceivedListener
                public void onReceived(Map<String, Object> map) {
                    WeexCallback weexCallback = callback;
                    if (weexCallback != null) {
                        weexCallback.invoke(map);
                    }
                }
            });
        }
    }

    private void getItem(WeexValue[] weexValueArr) throws Exception {
        argCount(weexValueArr, 2);
        String stringValueOrNull = getArg(weexValueArr, 0).toStringValueOrNull();
        final WeexCallback callback = getCallback(weexValueArr, 1);
        if (TextUtils.isEmpty(stringValueOrNull)) {
            StorageResultHandler.handleInvalidParam(callback);
        } else {
            this.mStorageAdapter.getItem(stringValueOrNull, new IMUSStorageAdapter.OnResultReceivedListener() { // from class: com.taobao.android.weex_framework.module.builtin.WXStorageModule.3
                @Override // com.taobao.android.weex_framework.module.builtin.storage.IMUSStorageAdapter.OnResultReceivedListener
                public void onReceived(Map<String, Object> map) {
                    WeexCallback weexCallback = callback;
                    if (weexCallback != null) {
                        weexCallback.invoke(map);
                    }
                }
            });
        }
    }

    private void length(WeexValue[] weexValueArr) throws Exception {
        argCount(weexValueArr, 1);
        final WeexCallback callback = getCallback(weexValueArr, 0);
        this.mStorageAdapter.length(new IMUSStorageAdapter.OnResultReceivedListener() { // from class: com.taobao.android.weex_framework.module.builtin.WXStorageModule.4
            @Override // com.taobao.android.weex_framework.module.builtin.storage.IMUSStorageAdapter.OnResultReceivedListener
            public void onReceived(Map<String, Object> map) {
                WeexCallback weexCallback = callback;
                if (weexCallback != null) {
                    weexCallback.invoke(map);
                }
            }
        });
    }

    private void getAllKeys(WeexValue[] weexValueArr) throws Exception {
        argCount(weexValueArr, 1);
        final WeexCallback callback = getCallback(weexValueArr, 0);
        this.mStorageAdapter.getAllKeys(new IMUSStorageAdapter.OnResultReceivedListener() { // from class: com.taobao.android.weex_framework.module.builtin.WXStorageModule.5
            @Override // com.taobao.android.weex_framework.module.builtin.storage.IMUSStorageAdapter.OnResultReceivedListener
            public void onReceived(Map<String, Object> map) {
                WeexCallback weexCallback = callback;
                if (weexCallback != null) {
                    weexCallback.invoke(map);
                }
            }
        });
    }

    private void setItemPersistent(WeexValue[] weexValueArr) throws Exception {
        argCount(weexValueArr, 3);
        String stringValueOrNull = getArg(weexValueArr, 0).toStringValueOrNull();
        String stringValueOrNull2 = getArg(weexValueArr, 1).toStringValueOrNull();
        final WeexCallback callback = getCallback(weexValueArr, 2);
        if (TextUtils.isEmpty(stringValueOrNull) || stringValueOrNull2 == null) {
            StorageResultHandler.handleInvalidParam(callback);
        } else {
            this.mStorageAdapter.setItemPersistent(stringValueOrNull, stringValueOrNull2, new IMUSStorageAdapter.OnResultReceivedListener() { // from class: com.taobao.android.weex_framework.module.builtin.WXStorageModule.6
                @Override // com.taobao.android.weex_framework.module.builtin.storage.IMUSStorageAdapter.OnResultReceivedListener
                public void onReceived(Map<String, Object> map) {
                    WeexCallback weexCallback = callback;
                    if (weexCallback != null) {
                        weexCallback.invoke(map);
                    }
                }
            });
        }
    }

    @Override // com.taobao.android.weex.module.WeexInnerModule, com.taobao.android.weex.WeexModule
    public void onMainThreadDestroy() {
        this.mStorageAdapter.close();
    }
}
