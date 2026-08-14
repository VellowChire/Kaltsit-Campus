package com.byazt.p653si;

import android.util.Base64;
import com.ali.user.mobile.login.action.LoginResActions;
import com.byazt.p657sn.InterfaceC9952t;
import com.byazt.p675tg.InterfaceC10114vf;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: com.byazt.si.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, LoginResActions.LoginFailCode.OPEN_LOGIN_PAGE_EXCEPTION_FROM_LOGOUT, 16})
public class C9933vf implements InterfaceC9952t {
    @Override // com.byazt.p657sn.InterfaceC9952t
    public int type() {
        return 32;
    }

    @Override // com.byazt.p657sn.InterfaceC9952t
    public String encrypt(String str) {
        return Base64.encodeToString(str.toString().getBytes(Charset.forName("UTF-8")), 0);
    }

    @Override // com.byazt.p657sn.InterfaceC9952t
    public String decrypt(String str) {
        return new String(Base64.decode(str.toString().getBytes(Charset.forName("UTF-8")), 0), Charset.forName("UTF-8"));
    }
}
