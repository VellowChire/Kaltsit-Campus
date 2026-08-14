package org.spongy.jcajce.provider.asymmetric.util;

import java.security.InvalidKeyException;
import javax.crypto.BadPaddingException;
import javax.crypto.CipherSpi;

/* JADX INFO: loaded from: classes9.dex */
public abstract class BaseCipherSpi extends CipherSpi {

    /* JADX INFO: renamed from: org.spongy.jcajce.provider.asymmetric.util.BaseCipherSpi$1 */
    class C258231 extends InvalidKeyException {
        final /* synthetic */ BaseCipherSpi this$0;
        final /* synthetic */ BadPaddingException val$e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C258231(BaseCipherSpi baseCipherSpi, String str, BadPaddingException badPaddingException) {
            super(str);
            this.val$e = badPaddingException;
        }

        @Override // java.lang.Throwable
        public synchronized Throwable getCause() {
            return this.val$e;
        }
    }
}
