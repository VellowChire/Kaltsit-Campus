package com.taobao.accs.connection;

import androidx.annotation.Keep;
import com.taobao.aranger.annotation.method.oneway;
import com.taobao.aranger.annotation.type.ServiceName;
import com.taobao.aranger.exception.IPCException;

/* JADX INFO: loaded from: classes6.dex */
@ServiceName("com.taobao.accs.connection.ChannelConnectionImpl")
public interface IChannelConnection {
    @oneway
    @Keep
    void start(String str, int i, IChannelConnListener iChannelConnListener) throws IPCException;
}
