package com.taobao.monitor.adapter.network;

import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public interface ILiteDb {
    void delete();

    void insert(String str);

    List<String> select();
}
