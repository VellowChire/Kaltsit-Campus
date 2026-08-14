package com.taobao.android.sns4android;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class SNSProviderFactory {
    private static volatile SNSProviderFactory instance;
    private Map<SNSPlatform, SNSSignInAbstractHelper> mServiceProviderMap = new HashMap();

    public static SNSProviderFactory getInstance() {
        if (instance == null) {
            synchronized (SNSProviderFactory.class) {
                try {
                    if (instance == null) {
                        instance = new SNSProviderFactory();
                    }
                } finally {
                }
            }
        }
        return instance;
    }

    private SNSProviderFactory() {
    }

    public SNSSignInAbstractHelper getSNSProvider(SNSPlatform sNSPlatform) {
        return this.mServiceProviderMap.get(sNSPlatform);
    }

    public void putSNSProvider(SNSPlatform sNSPlatform, SNSSignInAbstractHelper sNSSignInAbstractHelper) {
        this.mServiceProviderMap.put(sNSPlatform, sNSSignInAbstractHelper);
    }

    public void cleanUp() {
        this.mServiceProviderMap.clear();
    }
}
