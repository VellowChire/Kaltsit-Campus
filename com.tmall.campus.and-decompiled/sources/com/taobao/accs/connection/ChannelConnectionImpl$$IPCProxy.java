package com.taobao.accs.connection;

import androidx.annotation.Keep;
import com.taobao.aranger.exception.IPCException;
import com.taobao.aranger.intf.IServiceProxy;

/* JADX INFO: loaded from: classes6.dex */
@Keep
public class ChannelConnectionImpl$$IPCProxy implements IServiceProxy {
    private ChannelConnectionImpl object;

    @Override // com.taobao.aranger.intf.IServiceProxy
    public void create(String str, Object... objArr) throws Exception {
        String strConvert = convert(str);
        strConvert.hashCode();
        if (strConvert.equals("ChannelConnectionImpl()")) {
            this.object = new ChannelConnectionImpl();
            return;
        }
        throw new IPCException(16, "can't find constructorId");
    }

    @Override // com.taobao.aranger.intf.IServiceProxy
    public Object invoke(String str, Object[] objArr) throws Exception {
        String strConvert = convert(str);
        strConvert.hashCode();
        if (strConvert.equals("start(java$lang$String,int,com$taobao$accs$connection$IChannelConnListener)")) {
            this.object.start((String) objArr[0], ((Integer) objArr[1]).intValue(), (IChannelConnListener) objArr[2]);
            return null;
        }
        throw new IPCException(12, "can't find methodId");
    }

    private String convert(String str) {
        return (str == null || str.length() == 0) ? str : str.replace('.', '$');
    }
}
