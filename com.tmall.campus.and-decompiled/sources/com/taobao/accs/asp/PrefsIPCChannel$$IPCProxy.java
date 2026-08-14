package com.taobao.accs.asp;

import androidx.annotation.Keep;
import com.taobao.aranger.exception.IPCException;
import com.taobao.aranger.intf.IServiceProxy;

/* JADX INFO: loaded from: classes6.dex */
@Keep
public class PrefsIPCChannel$$IPCProxy implements IServiceProxy {
    private PrefsIPCChannel object;

    @Override // com.taobao.aranger.intf.IServiceProxy
    public void create(String str, Object... objArr) throws Exception {
        String strConvert = convert(str);
        strConvert.hashCode();
        if (strConvert.equals("getInstance()")) {
            PrefsIPCChannel prefsIPCChannel = PrefsIPCChannel.getInstance();
            this.object = prefsIPCChannel;
            if (prefsIPCChannel == null) {
                throw new IPCException(25, "PrefsIPCChannel object is null");
            }
            return;
        }
        throw new IPCException(16, "can't find constructorId");
    }

    @Override // com.taobao.aranger.intf.IServiceProxy
    public Object invoke(String str, Object[] objArr) throws Exception {
        String strConvert = convert(str);
        strConvert.hashCode();
        if (strConvert.equals("commitToDiskRemote(com$taobao$accs$asp$ModifiedRecord)")) {
            this.object.commitToDiskRemote((ModifiedRecord) objArr[0]);
            return null;
        }
        if (strConvert.equals("registerDataListenerRemote(java$lang$String,com$taobao$accs$asp$OnDataUpdateListener)")) {
            this.object.registerDataListenerRemote((String) objArr[0], (OnDataUpdateListener) objArr[1]);
            return null;
        }
        throw new IPCException(12, "can't find methodId");
    }

    private String convert(String str) {
        return (str == null || str.length() == 0) ? str : str.replace('.', '$');
    }
}
