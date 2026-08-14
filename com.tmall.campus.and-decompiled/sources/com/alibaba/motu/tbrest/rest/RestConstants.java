package com.alibaba.motu.tbrest.rest;

/* JADX INFO: loaded from: classes2.dex */
public class RestConstants {
    public static String G_TRANSFER_URL = "http://adash.m.taobao.com/rest/sur";

    public static synchronized String getTransferUrl() {
        return G_TRANSFER_URL;
    }
}
