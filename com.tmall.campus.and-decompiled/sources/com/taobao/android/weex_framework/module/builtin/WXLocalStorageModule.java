package com.taobao.android.weex_framework.module.builtin;

import androidx.annotation.RestrictTo;
import com.taobao.android.weex.WeexAdapterFactory;
import com.taobao.android.weex.WeexInstanceImpl;
import com.taobao.android.weex.WeexValue;
import com.taobao.android.weex.WeexValueImpl;
import com.taobao.android.weex.module.WeexInnerModule;
import com.taobao.android.weex_framework.util.WeexCommonUtil;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public final class WXLocalStorageModule extends WeexInnerModule {
    public static final String[] METHODS = {"setItem", "removeItem", "getItem"};
    public static final String NAME = "localStorage";

    @Override // com.taobao.android.weex.module.WeexInnerModule
    public WeexValue callModuleMethod(WeexInstanceImpl weexInstanceImpl, String str, String str2, WeexValue[] weexValueArr) throws Exception {
        str2.hashCode();
        switch (str2) {
            case "getItem":
                return getItem(weexValueArr);
            case "removeItem":
                removeItem(weexValueArr);
                return null;
            case "setItem":
                setItem(weexValueArr);
                return null;
            default:
                return null;
        }
    }

    private void setItem(WeexValue[] weexValueArr) {
        argCount(weexValueArr, 2);
        WeexAdapterFactory.getStorageAdapter().setItem(WeexCommonUtil.getDomSchemeLocalPageUrl(getWeexInstance(), getArg(weexValueArr, 0).toStringValueOrNull()), getArg(weexValueArr, 1).toStringValueOrNull(), null);
    }

    private void removeItem(WeexValue[] weexValueArr) {
        argCount(weexValueArr, 1);
        String domSchemeLocalPageUrl = WeexCommonUtil.getDomSchemeLocalPageUrl(getWeexInstance(), getArg(weexValueArr, 0).toStringValueOrNull());
        if (domSchemeLocalPageUrl == null) {
            return;
        }
        WeexAdapterFactory.getStorageAdapter().removeItem(domSchemeLocalPageUrl, null);
    }

    private WeexValue getItem(WeexValue[] weexValueArr) {
        argCount(weexValueArr, 1);
        String domSchemeLocalPageUrl = WeexCommonUtil.getDomSchemeLocalPageUrl(getWeexInstance(), getArg(weexValueArr, 0).toStringValueOrNull());
        if (domSchemeLocalPageUrl == null) {
            return null;
        }
        return WeexValueImpl.ofString(WeexAdapterFactory.getStorageAdapter().getItem(domSchemeLocalPageUrl));
    }
}
