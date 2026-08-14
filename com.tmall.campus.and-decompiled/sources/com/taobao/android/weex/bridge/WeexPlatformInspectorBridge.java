package com.taobao.android.weex.bridge;

import androidx.annotation.Keep;
import androidx.annotation.RestrictTo;
import com.taobao.android.weex.WeexInstanceImpl;
import com.taobao.android.weex.inspector.WeexDOMStorageInspector;
import com.taobao.android.weex.inspector.WeexProcedureInspector;
import com.taobao.android.weex_framework.util.CalledByNative;
import java.io.Serializable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
@CalledByNative
@Keep
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class WeexPlatformInspectorBridge implements Serializable {
    private static final String TAG = "InspectorBridge";

    /* JADX INFO: Access modifiers changed from: private */
    public static native void callbackDOMStorageResultNative(long j, JSONObject jSONObject);

    public static void getDOMStorageItems(WeexInstanceImpl weexInstanceImpl, String str, boolean z, String str2, final long j) {
        WeexDOMStorageInspector.getDOMStorageItems(str, z, new WeexDOMStorageInspector.DOMStorageResultCallback() { // from class: com.taobao.android.weex.bridge.WeexPlatformInspectorBridge.1
            @Override // com.taobao.android.weex.inspector.WeexDOMStorageInspector.DOMStorageResultCallback
            public void finished(JSONObject jSONObject) {
                WeexPlatformInspectorBridge.callbackDOMStorageResultNative(j, jSONObject);
            }
        });
    }

    public static JSONObject getProcedure(WeexInstanceImpl weexInstanceImpl) {
        return WeexProcedureInspector.getProcedure(weexInstanceImpl);
    }
}
