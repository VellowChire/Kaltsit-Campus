package org.spongy.jcajce.provider.asymmetric.elgamal;

import javax.crypto.BadPaddingException;
import org.spongy.crypto.InvalidCipherTextException;
import org.spongy.jcajce.provider.asymmetric.util.BaseCipherSpi;

/* JADX INFO: loaded from: classes9.dex */
public class CipherSpi extends BaseCipherSpi {

    /* JADX INFO: renamed from: org.spongy.jcajce.provider.asymmetric.elgamal.CipherSpi$1 */
    class C258221 extends BadPaddingException {
        final /* synthetic */ CipherSpi this$0;
        final /* synthetic */ InvalidCipherTextException val$e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C258221(CipherSpi cipherSpi, String str, InvalidCipherTextException invalidCipherTextException) {
            super(str);
            this.val$e = invalidCipherTextException;
        }

        @Override // java.lang.Throwable
        public synchronized Throwable getCause() {
            return this.val$e;
        }
    }
}
