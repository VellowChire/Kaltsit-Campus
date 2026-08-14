package com.taobao.phenix.loader.network;

/* JADX INFO: loaded from: classes6.dex */
public class IncompleteResponseException extends NetworkResponseException {
    public IncompleteResponseException() {
        super(200, "Incomplete Response");
    }
}
