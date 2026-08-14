package com.network.diagnosis;

import android.content.Context;

/* JADX INFO: loaded from: classes6.dex */
public interface INetworkDiagnosisCenter {
    IMtopDetector getMtopDetector();

    IServerDetector getServerDetector();

    IUserTypeDetector getUserTypeDetector();

    void initialize(Context context);
}
