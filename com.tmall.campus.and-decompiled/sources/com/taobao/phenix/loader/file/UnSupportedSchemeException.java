package com.taobao.phenix.loader.file;

/* JADX INFO: loaded from: classes6.dex */
public class UnSupportedSchemeException extends Exception {
    public UnSupportedSchemeException(int i) {
        super("SchemeType(" + i + ") cannot be supported now");
    }
}
