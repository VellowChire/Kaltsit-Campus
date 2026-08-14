package com.taobao.tao.remotebusiness;

import mtopsdk.mtop.domain.MtopResponse;

/* JADX INFO: loaded from: classes6.dex */
public interface IRemoteBaseListener extends IRemoteListener {
    void onSystemError(int i, MtopResponse mtopResponse, Object obj);
}
