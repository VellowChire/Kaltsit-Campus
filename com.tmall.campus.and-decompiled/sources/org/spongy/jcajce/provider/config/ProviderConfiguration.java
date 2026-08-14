package org.spongy.jcajce.provider.config;

import java.util.Map;
import java.util.Set;
import org.spongy.jce.spec.ECParameterSpec;

/* JADX INFO: loaded from: classes9.dex */
public interface ProviderConfiguration {
    Set getAcceptableNamedCurves();

    Map getAdditionalECParameters();

    ECParameterSpec getEcImplicitlyCa();
}
