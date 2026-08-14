package com.taobao.accs.connection;

import androidx.annotation.Keep;
import com.taobao.accs.AccsClientConfig;
import com.taobao.accs.base.AccsConnectStateListener;
import com.taobao.accs.data.Message;
import com.taobao.aranger.exception.IPCException;
import com.taobao.aranger.intf.IServiceProxy;

/* JADX INFO: loaded from: classes6.dex */
@Keep
public class ConnectionWrapper$$IPCProxy implements IServiceProxy {
    private ConnectionWrapper object;

    @Override // com.taobao.aranger.intf.IServiceProxy
    public void create(String str, Object... objArr) throws Exception {
        String strConvert = convert(str);
        strConvert.hashCode();
        if (strConvert.equals("ConnectionWrapper(com$taobao$accs$AccsClientConfig,int)")) {
            this.object = new ConnectionWrapper((AccsClientConfig) objArr[0], ((Integer) objArr[1]).intValue());
            return;
        }
        throw new IPCException(16, "can't find constructorId");
    }

    @Override // com.taobao.aranger.intf.IServiceProxy
    public Object invoke(String str, Object[] objArr) throws Exception {
        String strConvert = convert(str);
        strConvert.hashCode();
        switch (strConvert) {
            case "setAppkey(java$lang$String)":
                this.object.setAppkey((String) objArr[0]);
                return null;
            case "getSendBackState()":
                return Boolean.valueOf(this.object.getSendBackState());
            case "isAppUnbinded(java$lang$String)":
                return Boolean.valueOf(this.object.isAppUnbinded((String) objArr[0]));
            case "start()":
                this.object.start();
                return null;
            case "setSendBackState(boolean)":
                this.object.setSendBackState(((Boolean) objArr[0]).booleanValue());
                return null;
            case "send(com$taobao$accs$data$Message,boolean)":
                this.object.send((Message) objArr[0], ((Boolean) objArr[1]).booleanValue());
                return null;
            case "getHost(java$lang$String)":
                return this.object.getHost((String) objArr[0]);
            case "getAppkey()":
                return this.object.getAppkey();
            case "onResult(com$taobao$accs$data$Message,int)":
                this.object.onResult((Message) objArr[0], ((Integer) objArr[1]).intValue());
                return null;
            case "startChannelService()":
                this.object.startChannelService();
                return null;
            case "ping(boolean,boolean)":
                this.object.ping(((Boolean) objArr[0]).booleanValue(), ((Boolean) objArr[1]).booleanValue());
                return null;
            case "getConfigTag()":
                return this.object.getConfigTag();
            case "isUserBinded(java$lang$String,java$lang$String)":
                return Boolean.valueOf(this.object.isUserBinded((String) objArr[0], (String) objArr[1]));
            case "setTTid(java$lang$String)":
                this.object.setTTid((String) objArr[0]);
                return null;
            case "registerConnectStateListener(com$taobao$accs$base$AccsConnectStateListener)":
                this.object.registerConnectStateListener((AccsConnectStateListener) objArr[0]);
                return null;
            case "isConnected()":
                return Boolean.valueOf(this.object.isConnected());
            case "setForeBackState(int)":
                this.object.setForeBackState(((Integer) objArr[0]).intValue());
                return null;
            case "isAppBinded(java$lang$String)":
                return Boolean.valueOf(this.object.isAppBinded((String) objArr[0]));
            case "close()":
                this.object.close();
                return null;
            case "getAppSecret()":
                return this.object.getAppSecret();
            case "sendMessage(com$taobao$accs$data$Message)":
                this.object.sendMessage((Message) objArr[0]);
                return null;
            case "unRegisterConnectStateListener(com$taobao$accs$base$AccsConnectStateListener)":
                this.object.unRegisterConnectStateListener((AccsConnectStateListener) objArr[0]);
                return null;
            case "cancel(java$lang$String)":
                return Boolean.valueOf(this.object.cancel((String) objArr[0]));
            case "updateConfig(com$taobao$accs$AccsClientConfig)":
                this.object.updateConfig((AccsClientConfig) objArr[0]);
                return null;
            case "getStoreId()":
                return this.object.getStoreId();
            case "getTag()":
                return this.object.getTag();
            default:
                throw new IPCException(12, "can't find methodId");
        }
    }

    private String convert(String str) {
        return (str == null || str.length() == 0) ? str : str.replace('.', '$');
    }
}
