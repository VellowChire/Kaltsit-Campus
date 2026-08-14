package io.unicorn.plugin.network;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.taobao.android.weex_framework.adapter.IMUSHttpAdapter;
import com.taobao.android.weex_framework.common.MUSRequest;
import com.taobao.android.weex_framework.common.MUSResponse;
import io.unicorn.Log;
import io.unicorn.plugin.network.ExternalAdapterNetworkProvider;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public class MUSHttpAdapterNetworkProvider implements ExternalAdapterNetworkProvider {
    private static final String TAG = "DefaultNetworkProvider";
    private IMUSHttpAdapter mHttpAdapter;

    public MUSHttpAdapterNetworkProvider(@NonNull IMUSHttpAdapter iMUSHttpAdapter) {
        this.mHttpAdapter = iMUSHttpAdapter;
    }

    @Override // io.unicorn.plugin.network.ExternalAdapterNetworkProvider
    public void sendRequest(ExternalAdapterNetworkProvider.Request request, final ExternalAdapterNetworkProvider.RequestListener requestListener) {
        MUSRequest mUSRequest = new MUSRequest();
        mUSRequest.url = request.url;
        mUSRequest.method = request.method;
        mUSRequest.body = request.body;
        mUSRequest.timeOutMs = request.timeout;
        Map<String, String> map = request.params;
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                mUSRequest.params.put(entry.getKey(), entry.getValue());
            }
        }
        this.mHttpAdapter.sendRequest(mUSRequest, new IMUSHttpAdapter.HttpRequestListener() { // from class: io.unicorn.plugin.network.MUSHttpAdapterNetworkProvider.1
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
                int i;
                byte[] bArr;
                if (TextUtils.isEmpty(mUSResponse.statusCode)) {
                    i = 0;
                } else {
                    try {
                        i = Integer.parseInt(mUSResponse.statusCode);
                    } catch (NumberFormatException unused) {
                        Log.m86427e(MUSHttpAdapterNetworkProvider.TAG, "onHttpFinish statusCode:" + mUSResponse.statusCode);
                        i = 0;
                    }
                }
                if (i >= 200 && i <= 299 && (bArr = mUSResponse.originalData) != null) {
                    requestListener.onRequestFinish(i, bArr);
                } else {
                    requestListener.onRequestFinish(i, null);
                }
            }
        });
    }
}
