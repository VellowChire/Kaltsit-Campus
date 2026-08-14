package com.ali.user.mobile.login.presenter;

import com.ali.user.mobile.rpc.login.model.LoginRequestBase;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class LoginFlowRequest extends LoginRequestBase implements Serializable {
    public String loginId;
    public boolean mobileNetworkOn;
}
