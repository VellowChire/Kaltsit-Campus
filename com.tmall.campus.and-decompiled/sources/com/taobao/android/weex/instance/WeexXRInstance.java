package com.taobao.android.weex.instance;

import androidx.annotation.RestrictTo;
import com.taobao.android.weex.WeexInstanceImpl;
import com.taobao.android.weex.WeexInstanceInit;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class WeexXRInstance extends WeexDOMInstance {
    public static WeexXRInstance create(WeexInstanceInit weexInstanceInit) {
        WeexXRInstance weexXRInstance = new WeexXRInstance(weexInstanceInit);
        WeexInstanceImpl.postInstanceCreate(weexXRInstance, weexInstanceInit.adapterInstance);
        return weexXRInstance;
    }

    private WeexXRInstance(WeexInstanceInit weexInstanceInit) {
        super(weexInstanceInit);
    }
}
