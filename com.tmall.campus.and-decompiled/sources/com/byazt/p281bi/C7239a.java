package com.byazt.p281bi;

import com.alibaba.wireless.security.SecExceptionCode;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.bi.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, SecExceptionCode.SEC_ERROR_INIT_SOURCE_DIR_NOT_EXISTED, 63})
public class C7239a {
    /* JADX INFO: renamed from: vf */
    public static boolean m29909vf(long j, long j2) {
        return (j & j2) == j2;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m29908vf(long j) {
        return m29909vf(j, EnumC7243vf.USE_ALOG.m29916vf());
    }

    /* JADX INFO: renamed from: a */
    public static boolean m29907a(long j) {
        return m29909vf(j, EnumC7243vf.USE_PITAYA.m29916vf());
    }
}
