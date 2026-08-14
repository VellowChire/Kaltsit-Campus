package com.ali.user.open.mtop;

import com.taobao.tao.remotebusiness.login.IRemoteLogin;

/* JADX INFO: loaded from: classes2.dex */
public class UccRemoteLogin {
    public static IRemoteLogin getUccLoginImplWithSite(String str) {
        return new UccMtopLoginImpl(str);
    }
}
