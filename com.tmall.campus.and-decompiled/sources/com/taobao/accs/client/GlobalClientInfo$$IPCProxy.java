package com.taobao.accs.client;

import android.content.Context;
import androidx.annotation.Keep;
import com.taobao.accs.IAgooAppReceiver;
import com.taobao.accs.IAppReceiver;
import com.taobao.accs.base.AccsDataListener;
import com.taobao.aranger.exception.IPCException;
import com.taobao.aranger.intf.IServiceProxy;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
@Keep
public class GlobalClientInfo$$IPCProxy implements IServiceProxy {
    private GlobalClientInfo object;

    @Override // com.taobao.aranger.intf.IServiceProxy
    public void create(String str, Object... objArr) throws Exception {
        String strConvert = convert(str);
        strConvert.hashCode();
        if (strConvert.equals("getInstance(android$content$Context)")) {
            GlobalClientInfo globalClientInfo = GlobalClientInfo.getInstance((Context) objArr[0]);
            this.object = globalClientInfo;
            if (globalClientInfo == null) {
                throw new IPCException(25, "GlobalClientInfo object is null");
            }
            return;
        }
        throw new IPCException(16, "can't find constructorId");
    }

    @Override // com.taobao.aranger.intf.IServiceProxy
    public Object invoke(String str, Object[] objArr) throws Exception {
        String strConvert = convert(str);
        strConvert.hashCode();
        switch (strConvert) {
            case "setRemoteAppReceiver(java$lang$String,com$taobao$accs$IAppReceiver)":
                this.object.setRemoteAppReceiver((String) objArr[0], (IAppReceiver) objArr[1]);
                return null;
            case "registerAllRemoteService(java$lang$String,java$util$Map)":
                this.object.registerAllRemoteService((String) objArr[0], (Map) objArr[1]);
                return null;
            case "unregisterRemoteListener(java$lang$String)":
                this.object.unregisterRemoteListener((String) objArr[0]);
                return null;
            case "registerRemoteService(java$lang$String,java$lang$String)":
                this.object.registerRemoteService((String) objArr[0], (String) objArr[1]);
                return null;
            case "unregisterRemoteService(java$lang$String)":
                this.object.unregisterRemoteService((String) objArr[0]);
                return null;
            case "registerRemoteListener(java$lang$String,com$taobao$accs$base$AccsDataListener)":
                this.object.registerRemoteListener((String) objArr[0], (AccsDataListener) objArr[1]);
                return null;
            case "setRemoteAgooAppReceiver(com$taobao$accs$IAgooAppReceiver)":
                this.object.setRemoteAgooAppReceiver((IAgooAppReceiver) objArr[0]);
                return null;
            default:
                throw new IPCException(12, "can't find methodId");
        }
    }

    private String convert(String str) {
        return (str == null || str.length() == 0) ? str : str.replace('.', '$');
    }
}
