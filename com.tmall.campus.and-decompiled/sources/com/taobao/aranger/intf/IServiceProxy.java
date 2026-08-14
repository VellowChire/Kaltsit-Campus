package com.taobao.aranger.intf;

import androidx.annotation.Keep;

/* JADX INFO: loaded from: classes6.dex */
@Keep
public interface IServiceProxy {
    void create(String str, Object... objArr) throws Exception;

    Object invoke(String str, Object[] objArr) throws Exception;
}
