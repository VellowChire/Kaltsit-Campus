package com.taobao.aranger.core.ipc.channel;

import com.taobao.aranger.core.entity.Call;
import com.taobao.aranger.core.entity.Reply;
import com.taobao.aranger.exception.IPCException;
import com.taobao.aranger.mit.IPCMonitor;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public abstract class BaseRemoteChannel implements IChannel {
    public abstract void internalConnect() throws IPCException;

    public abstract Reply internalSendCall(Call call) throws IPCException;

    public final Reply sendCall(Call call) throws IPCException {
        IPCMonitor.IpcState ipcState;
        IPCException iPCException;
        long j;
        Reply replyInternalSendCall;
        int type = call.getServiceWrapper().getType();
        if (type == 0) {
            ipcState = new IPCMonitor.IpcState(0);
        } else if (type == 1) {
            ipcState = new IPCMonitor.IpcState(1);
            ipcState.setMethodName(call.getMethodWrapper().getName());
        } else {
            ipcState = new IPCMonitor.IpcState(2);
            ipcState.setMethodName(call.getMethodWrapper().getName());
        }
        IPCMonitor.IpcState ipcState2 = ipcState;
        ipcState2.setServiceName(call.getServiceWrapper().getName());
        long jCurrentTimeMillis = System.currentTimeMillis();
        Reply reply = null;
        long invokeTime = 0;
        try {
            replyInternalSendCall = internalSendCall(call);
        } catch (IPCException e) {
            e = e;
        }
        try {
            ipcState2.setDataSize(call.getDataSize());
            invokeTime = replyInternalSendCall.getInvokeTime();
            j = invokeTime;
            iPCException = replyInternalSendCall.isError() ? new IPCException(replyInternalSendCall.getErrorCode(), replyInternalSendCall.getErrorMessage()) : null;
            reply = replyInternalSendCall;
        } catch (IPCException e2) {
            e = e2;
            reply = replyInternalSendCall;
            iPCException = e;
            j = invokeTime;
        }
        commitIPCState(ipcState2, iPCException, jCurrentTimeMillis, j);
        return reply;
    }

    public final void connect() throws IPCException {
        IPCMonitor.IpcState ipcState = new IPCMonitor.IpcState(6);
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            internalConnect();
            e = null;
        } catch (IPCException e) {
            e = e;
        }
        commitIPCState(ipcState, e, jCurrentTimeMillis, 0L);
    }

    public final void recycleRemote(List<String> list) throws IPCException {
        IPCMonitor.IpcState ipcState = new IPCMonitor.IpcState(4);
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            internalRecycle(list);
            e = null;
        } catch (IPCException e) {
            e = e;
        }
        commitIPCState(ipcState, e, jCurrentTimeMillis, 0L);
    }

    public final void commitIPCState(IPCMonitor.IpcState ipcState, IPCException iPCException, long j, long j2) throws IPCException {
        ipcState.setResult(iPCException != null ? iPCException.getErrorCode() : 0);
        ipcState.setDegrade(MixRemoteChannel.isDegrade);
        ipcState.setCostTime(System.currentTimeMillis() - (j + j2));
        ipcState.setInvokeTime(j2);
        ipcState.commit();
        if (iPCException != null) {
            throw iPCException;
        }
    }
}
