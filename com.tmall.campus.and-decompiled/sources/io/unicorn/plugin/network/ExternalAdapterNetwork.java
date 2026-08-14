package io.unicorn.plugin.network;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.taobao.android.weex_framework.MUSDKManager;
import com.taobao.android.weex_framework.adapter.IMUSHttpAdapter;
import io.unicorn.embedding.engine.FlutterJNI;
import io.unicorn.plugin.network.ExternalAdapterNetworkProvider;
import java.util.HashMap;

/* JADX INFO: loaded from: classes8.dex */
@Keep
public class ExternalAdapterNetwork {
    private static volatile ExternalAdapterNetwork INSTANCE;
    private ExternalAdapterNetworkProvider mProvider = null;

    private static native void notifyExternalNetworkFinish(int i, int i2, byte[] bArr, int i3);

    public static ExternalAdapterNetwork instance() {
        if (INSTANCE == null) {
            synchronized (ExternalAdapterNetwork.class) {
                try {
                    if (INSTANCE == null) {
                        INSTANCE = new ExternalAdapterNetwork();
                    }
                } finally {
                }
            }
        }
        return INSTANCE;
    }

    public void installProvider(@NonNull ExternalAdapterNetworkProvider externalAdapterNetworkProvider) {
        if (externalAdapterNetworkProvider != null) {
            this.mProvider = externalAdapterNetworkProvider;
            FlutterJNI.nativeInstallFlutterExternalAdapterNetworkProvider();
        }
    }

    public void installDefaultProvider() {
        ExternalAdapterNetworkProvider defaultNetworkProvider;
        if (this.mProvider != null) {
            return;
        }
        IMUSHttpAdapter httpAdapter = MUSDKManager.getInstance().getHttpAdapter();
        if (httpAdapter != null) {
            defaultNetworkProvider = new MUSHttpAdapterNetworkProvider(httpAdapter);
        } else {
            defaultNetworkProvider = new DefaultNetworkProvider();
        }
        installProvider(defaultNetworkProvider);
    }

    public ExternalAdapterNetworkProvider getProvider() {
        return this.mProvider;
    }

    public static boolean request(final int i, String str, String str2, String str3, int i2, HashMap<String, String> map) {
        ExternalAdapterNetwork externalAdapterNetworkInstance = instance();
        if (externalAdapterNetworkInstance == null || externalAdapterNetworkInstance.getProvider() == null) {
            return false;
        }
        ExternalAdapterNetworkProvider.Request request = new ExternalAdapterNetworkProvider.Request();
        request.url = str;
        request.method = str2;
        request.body = str3;
        request.timeout = i2;
        if (map != null) {
            request.params = map;
        }
        externalAdapterNetworkInstance.getProvider().sendRequest(request, new ExternalAdapterNetworkProvider.RequestListener() { // from class: io.unicorn.plugin.network.ExternalAdapterNetwork.1
            @Override // io.unicorn.plugin.network.ExternalAdapterNetworkProvider.RequestListener
            public void onRequestFinish(int i3, byte[] bArr) {
                ExternalAdapterNetwork.finish(i, i3, bArr);
            }
        });
        return true;
    }

    public static void finish(int i, int i2, byte[] bArr) {
        if (bArr != null) {
            notifyExternalNetworkFinish(i, i2, bArr, bArr.length);
        } else {
            notifyExternalNetworkFinish(i, i2, null, 0);
        }
    }
}
