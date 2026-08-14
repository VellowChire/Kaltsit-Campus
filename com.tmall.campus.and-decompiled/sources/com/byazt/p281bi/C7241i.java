package com.byazt.p281bi;

import com.alibaba.wireless.security.SecExceptionCode;
import com.byazt.p575oy.C9397gn;
import com.byazt.p592pr.InterfaceC9515t;
import com.byazt.p675tg.InterfaceC10114vf;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.bi.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, SecExceptionCode.SEC_ERROR_INIT_SOURCE_DIR_NOT_EXISTED, 73})
public class C7241i implements InterfaceC9515t {

    /* JADX INFO: renamed from: vf */
    public C9397gn f30358vf;

    public C7241i(C9397gn c9397gn) {
        this.f30358vf = c9397gn;
    }

    @Override // com.byazt.p592pr.InterfaceC9515t
    /* JADX INFO: renamed from: vf */
    public void mo29914vf(String str, JSONObject jSONObject) {
        C9397gn c9397gn = this.f30358vf;
        if (c9397gn != null) {
            c9397gn.mo41240a(str, jSONObject);
        }
    }
}
