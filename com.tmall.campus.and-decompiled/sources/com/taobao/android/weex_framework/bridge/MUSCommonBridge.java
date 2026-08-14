package com.taobao.android.weex_framework.bridge;

import androidx.annotation.Keep;
import androidx.annotation.WorkerThread;
import com.taobao.android.weex.WeexAdapterFactory;
import com.taobao.android.weex_framework.MUSEnvironment;
import com.taobao.android.weex_framework.adapter.IMUSHttpAdapter;
import com.taobao.android.weex_framework.common.MUSRequest;
import com.taobao.android.weex_framework.common.MUSResponse;
import com.taobao.android.weex_framework.jni.MUSCommonNativeBridge;
import com.taobao.android.weex_framework.util.CalledByNative;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
@CalledByNative
@Keep
public class MUSCommonBridge implements Serializable {
    @CalledByNative
    @Keep
    @WorkerThread
    public static boolean isDebugApplication() {
        return MUSEnvironment.isDebuggable();
    }

    @CalledByNative
    @Keep
    @WorkerThread
    public static void sendRequest(String str, Map<String, String> map, final long j) {
        IMUSHttpAdapter.HttpRequestListener httpRequestListener = new IMUSHttpAdapter.HttpRequestListener() { // from class: com.taobao.android.weex_framework.bridge.MUSCommonBridge.1
            @Override // com.taobao.android.weex_framework.adapter.IMUSHttpAdapter.HttpRequestListener
            public void onHeadersReceived(int i, Map<String, List<String>> map2) {
            }

            @Override // com.taobao.android.weex_framework.adapter.IMUSHttpAdapter.HttpRequestListener
            public void onHttpResponseProgress(int i) {
            }

            @Override // com.taobao.android.weex_framework.adapter.IMUSHttpAdapter.HttpRequestListener
            public void onHttpStart() {
            }

            @Override // com.taobao.android.weex_framework.adapter.IMUSHttpAdapter.HttpRequestListener
            public void onHttpUploadProgress(int i) {
            }

            @Override // com.taobao.android.weex_framework.adapter.IMUSHttpAdapter.HttpRequestListener
            public void onHttpFinish(MUSResponse mUSResponse) {
                Map<String, List<String>> map2;
                HashMap map3 = new HashMap();
                if (mUSResponse != null && (map2 = mUSResponse.headers) != null) {
                    for (String str2 : map2.keySet()) {
                        List<String> list = mUSResponse.headers.get(str2);
                        if (list != null) {
                            map3.put(str2, list.get(0));
                        }
                    }
                }
                int i = Integer.parseInt(mUSResponse.statusCode);
                if (i == 200) {
                    mUSResponse.errorMsg = "";
                }
                byte[] bArr = mUSResponse.originalData;
                if (bArr == null) {
                    bArr = new byte[1];
                }
                MUSCommonNativeBridge.callSafeRequestData(bArr, i, mUSResponse.errorMsg, map3, j);
            }
        };
        MUSRequest mUSRequest = new MUSRequest();
        mUSRequest.url = str;
        mUSRequest.params.putAll(map);
        mUSRequest.method = "GET";
        WeexAdapterFactory.getHttpAdapter().sendRequest(mUSRequest, httpRequestListener);
    }
}
