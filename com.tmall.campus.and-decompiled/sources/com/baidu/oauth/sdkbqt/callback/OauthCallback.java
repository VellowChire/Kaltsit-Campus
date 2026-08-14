package com.baidu.oauth.sdkbqt.callback;

import com.baidu.oauth.sdkbqt.result.OauthResult;

/* JADX INFO: loaded from: classes2.dex */
public interface OauthCallback<R extends OauthResult> {
    void onFailure(R r);

    void onSuccess(R r);
}
