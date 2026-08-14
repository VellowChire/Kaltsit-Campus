package com.taobao.android.ultron.datamodel;

/* JADX INFO: loaded from: classes6.dex */
public interface IDMRequester {
    boolean execute(AbsRequestCallback absRequestCallback);

    @Deprecated
    boolean execute(IRequestCallback iRequestCallback);

    boolean execute(Object obj, AbsRequestCallback absRequestCallback);
}
