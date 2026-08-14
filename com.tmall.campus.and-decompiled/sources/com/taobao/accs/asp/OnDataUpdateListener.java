package com.taobao.accs.asp;

import androidx.annotation.Keep;
import com.taobao.aranger.annotation.type.Callback;
import com.taobao.aranger.exception.IPCException;

/* JADX INFO: loaded from: classes6.dex */
@Callback
@Keep
interface OnDataUpdateListener {
    @Keep
    void onDataUpdate(ModifiedRecord modifiedRecord) throws IPCException;
}
