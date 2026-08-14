package com.taobao.mtop;

import android.os.Handler;

/* JADX INFO: loaded from: classes6.dex */
public interface IssrService {
    boolean asyncSend(SsrRequest ssrRequest, IssrRequestCallback issrRequestCallback, Handler handler);
}
