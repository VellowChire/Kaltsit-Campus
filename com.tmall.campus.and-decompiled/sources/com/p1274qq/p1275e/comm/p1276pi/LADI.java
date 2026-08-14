package com.p1274qq.p1275e.comm.p1276pi;

import com.p1274qq.p1275e.comm.compliance.ApkDownloadComplianceInterface;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public interface LADI extends ApkDownloadComplianceInterface, IBidding {
    int getECPM();

    String getECPMLevel();

    Map<String, Object> getExtraInfo();

    boolean isValid();
}
