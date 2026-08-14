package com.byazt.p281bi;

import com.alibaba.wireless.security.SecExceptionCode;
import com.byazt.ckr.C7388vf;
import com.byazt.p575oy.C9420y;
import com.byazt.p592pr.AbstractC9516vf;
import com.byazt.p592pr.EnumC9510dt;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.bi.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, SecExceptionCode.SEC_ERROR_INIT_SOURCE_DIR_NOT_EXISTED, 71})
public class C7240dt extends AbstractC9516vf {
    @Override // com.byazt.p592pr.AbstractC9516vf
    /* JADX INFO: renamed from: a */
    public boolean mo29911a() {
        return C9420y.m44864qa().m44888dt();
    }

    @Override // com.byazt.p592pr.AbstractC9516vf
    /* JADX INFO: renamed from: t */
    public boolean mo29913t() {
        return super.mo29913t();
    }

    @Override // com.byazt.p592pr.AbstractC9516vf
    /* JADX INFO: renamed from: dt */
    public EnumC9510dt mo29912dt() {
        return m29910i();
    }

    /* JADX INFO: renamed from: i */
    private EnumC9510dt m29910i() {
        String strM31149mj = C7388vf.m31149mj();
        strM31149mj.hashCode();
        switch (strM31149mj) {
            case "2g":
                return EnumC9510dt.TYPE_2G;
            case "3g":
                return EnumC9510dt.TYPE_3G;
            case "4g":
                return EnumC9510dt.TYPE_4G;
            case "5g":
                return EnumC9510dt.TYPE_5G;
            case "wifi":
                return EnumC9510dt.TYPE_WIFI;
            default:
                return EnumC9510dt.TYPE_UNKNOWN;
        }
    }
}
