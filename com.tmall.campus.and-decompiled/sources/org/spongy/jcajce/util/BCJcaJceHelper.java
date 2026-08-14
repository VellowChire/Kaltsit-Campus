package org.spongy.jcajce.util;

import java.security.Provider;
import java.security.Security;
import org.spongy.jce.provider.BouncyCastleProvider;

/* JADX INFO: loaded from: classes9.dex */
public class BCJcaJceHelper extends ProviderJcaJceHelper {
    public static volatile Provider bcProvider;

    public static Provider getBouncyCastleProvider() {
        if (Security.getProvider(BouncyCastleProvider.PROVIDER_NAME) != null) {
            return Security.getProvider(BouncyCastleProvider.PROVIDER_NAME);
        }
        if (bcProvider != null) {
            return bcProvider;
        }
        bcProvider = new BouncyCastleProvider();
        return bcProvider;
    }

    public BCJcaJceHelper() {
        super(getBouncyCastleProvider());
    }
}
