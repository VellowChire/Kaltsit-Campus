package org.spongy.jcajce.provider.asymmetric.dsa;

import java.security.spec.InvalidKeySpecException;
import org.spongy.jcajce.provider.asymmetric.util.BaseKeyFactorySpi;

/* JADX INFO: loaded from: classes9.dex */
public class KeyFactorySpi extends BaseKeyFactorySpi {

    /* JADX INFO: renamed from: org.spongy.jcajce.provider.asymmetric.dsa.KeyFactorySpi$1 */
    class C258181 extends InvalidKeySpecException {
        final /* synthetic */ KeyFactorySpi this$0;
        final /* synthetic */ Exception val$e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C258181(KeyFactorySpi keyFactorySpi, String str, Exception exc) {
            super(str);
            this.val$e = exc;
        }

        @Override // java.lang.Throwable
        public Throwable getCause() {
            return this.val$e;
        }
    }
}
