package com.byazt.p480kh;

import com.ali.user.mobile.login.action.LoginResActions;
import com.byazt.p271az.C7063c;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.kh.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, LoginResActions.LoginFailCode.FORBID_BACKGROUND_EXCEPTION, 73})
public class C8612i extends AbstractC8614vf {
    @Override // com.byazt.p480kh.AbstractC8614vf
    /* JADX INFO: renamed from: t */
    public boolean mo39899t() {
        this.f38223dt = 2;
        int iM27619a = C7063c.m27619a(this.f38222a.mo28414u_());
        if (iM27619a == 2) {
            return false;
        }
        return (iM27619a == 0 && m39935dt() == -1) ? false : true;
    }
}
