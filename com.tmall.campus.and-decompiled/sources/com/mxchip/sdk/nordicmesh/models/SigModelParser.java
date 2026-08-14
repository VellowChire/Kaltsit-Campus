package com.mxchip.sdk.nordicmesh.models;

/* JADX INFO: loaded from: classes6.dex */
public class SigModelParser {
    public static SigModel getSigModel(int i) {
        if (i == 0) {
            return new ConfigurationServerModel(i);
        }
        if (i == 1) {
            return new ConfigurationClientModel(i);
        }
        if (i == 2) {
            return new HealthServerModel(i);
        }
        if (i == 3) {
            return new HealthClientModel(i);
        }
        return new UnknownModel(i);
    }
}
