package com.tmall.campus.apicenter;

/* JADX INFO: loaded from: classes7.dex */
public interface APICall<T> {
    void cancel();

    void enqueue(APICallback<T> aPICallback);

    void enqueueStream(APIStreamCallback<T> aPIStreamCallback);

    APIResponse<T> execute() throws ResponseException;

    boolean isCanceled();
}
