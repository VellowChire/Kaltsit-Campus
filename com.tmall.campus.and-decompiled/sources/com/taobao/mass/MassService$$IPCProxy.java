package com.taobao.mass;

import androidx.annotation.Keep;
import com.taobao.aranger.exception.IPCException;
import com.taobao.aranger.intf.IServiceProxy;

/* JADX INFO: loaded from: classes6.dex */
@Keep
public class MassService$$IPCProxy implements IServiceProxy {
    private MassService object;

    @Override // com.taobao.aranger.intf.IServiceProxy
    public void create(String str, Object... objArr) throws Exception {
        String strConvert = convert(str);
        strConvert.hashCode();
        if (strConvert.equals("getInstance()")) {
            MassService massService = MassService.getInstance();
            this.object = massService;
            if (massService == null) {
                throw new IPCException(25, "MassService object is null");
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
            case "registerTopic(java$lang$String,java$lang$String)":
                synchronized (MassService.class) {
                    this.object.registerTopic((String) objArr[0], (String) objArr[1]);
                    break;
                }
                return null;
            case "getTopicsByService(java$lang$String)":
                return this.object.getTopicsByService((String) objArr[0]);
            case "unregisterTopic(java$lang$String,java$lang$String)":
                synchronized (MassService.class) {
                    this.object.unregisterTopic((String) objArr[0], (String) objArr[1]);
                    break;
                }
                return null;
            default:
                throw new IPCException(12, "can't find methodId");
        }
    }

    private String convert(String str) {
        return (str == null || str.length() == 0) ? str : str.replace('.', '$');
    }
}
