package org.android.spdy;

import com.alipay.sdk.p048m.p087u.C3774b;
import com.anythink.core.common.p115b.C4541e;
import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.security.cert.CertPathValidator;
import java.security.cert.CertPathValidatorException;
import java.security.cert.CertificateFactory;
import java.security.cert.PKIXParameters;
import java.security.cert.TrustAnchor;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Set;
import org.android.adapter.SwitchConfig;

/* JADX INFO: loaded from: classes8.dex */
public class QuicProofVerifier {
    private static final String TAG = "tnetsdk.QuicProofVerifier";

    public static int VerifyProof(String str, String[] strArr) {
        if (!AndroidTrustAnchors.inited) {
            return (SwitchConfig.isAllowQuicProofPassEnable() && SpdyAgent.isInAllowLaunchTimePass(C3774b.f5560a)) ? 1 : 0;
        }
        try {
            CertificateFactory certificateFactory = AndroidTrustAnchors.getInstance().getCertificateFactory();
            if (certificateFactory == null) {
                return 0;
            }
            ArrayList arrayList = new ArrayList();
            PKIXParameters pKIXParametersFromPresetCA = getPKIXParametersFromPresetCA();
            CertPathValidator certPathValidator = AndroidTrustAnchors.getInstance().getCertPathValidator();
            if (pKIXParametersFromPresetCA == null || certPathValidator == null) {
                spduLog.Logd(TAG, "Initialize fail, params = " + pKIXParametersFromPresetCA + " validator = " + certPathValidator);
                return 0;
            }
            for (String str2 : strArr) {
                arrayList.add((X509Certificate) certificateFactory.generateCertificate(new ByteArrayInputStream(str2.getBytes(StandardCharsets.ISO_8859_1))));
            }
            try {
                certPathValidator.validate(certificateFactory.generateCertPath(arrayList), pKIXParametersFromPresetCA);
            } catch (CertPathValidatorException e) {
                spduLog.Tloge(TAG, null, "validator excetion", C4541e.f11120a, e);
            }
            return 1;
        } catch (Throwable th) {
            th.printStackTrace();
            return 0;
        }
    }

    private static PKIXParameters getPKIXParametersFromPresetCA() {
        PKIXParameters pKIXParameters = AndroidTrustAnchors.getInstance().getPKIXParameters();
        if (pKIXParameters != null) {
            return pKIXParameters;
        }
        Set<TrustAnchor> trustAnchors = AndroidTrustAnchors.getInstance().getTrustAnchors();
        if (trustAnchors == null) {
            return null;
        }
        return AndroidTrustAnchors.getInstance().setmPkixParameters(trustAnchors);
    }
}
