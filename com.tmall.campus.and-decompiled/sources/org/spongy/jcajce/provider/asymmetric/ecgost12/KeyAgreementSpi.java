package org.spongy.jcajce.provider.asymmetric.ecgost12;

import java.security.InvalidKeyException;
import org.spongy.jcajce.provider.asymmetric.util.BaseAgreementSpi;

/* JADX INFO: loaded from: classes9.dex */
public class KeyAgreementSpi extends BaseAgreementSpi {

    /* JADX INFO: renamed from: org.spongy.jcajce.provider.asymmetric.ecgost12.KeyAgreementSpi$1 */
    class C258211 extends InvalidKeyException {
        final /* synthetic */ KeyAgreementSpi this$0;
        final /* synthetic */ Exception val$e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C258211(KeyAgreementSpi keyAgreementSpi, String str, Exception exc) {
            super(str);
            this.val$e = exc;
        }

        @Override // java.lang.Throwable
        public Throwable getCause() {
            return this.val$e;
        }
    }
}
