package com.ali.user.open.oauth.alipay3.model;

import com.ali.user.open.core.model.UccBaseRequest;

/* JADX INFO: loaded from: classes2.dex */
public class UccMtopGenerateAlipayAuthUrlRequest extends UccBaseRequest {
    public String redirectUri;
    public String scope = "auth_user";
    public String site;
    public String userToken;
}
