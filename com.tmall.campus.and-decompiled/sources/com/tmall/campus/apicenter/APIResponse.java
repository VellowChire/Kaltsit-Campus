package com.tmall.campus.apicenter;

import mtopsdk.mtop.domain.MtopResponse;

/* JADX INFO: loaded from: classes7.dex */
public final class APIResponse<T> {
    public final T body;
    public final MtopResponse rawResponse;

    public APIResponse(MtopResponse mtopResponse, T t) {
        this.rawResponse = mtopResponse;
        this.body = t;
    }

    public T body() {
        return this.body;
    }

    public boolean isSuccessful() {
        return this.rawResponse.isApiSuccess();
    }

    public String toString() {
        return this.rawResponse.toString();
    }
}
