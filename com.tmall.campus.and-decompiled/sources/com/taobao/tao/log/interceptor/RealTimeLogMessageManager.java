package com.taobao.tao.log.interceptor;

import android.content.Context;
import android.util.Base64;
import android.util.Log;
import androidx.annotation.Keep;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.parser.Feature;
import com.taobao.tao.log.TLogInitializer;
import com.taobao.tao.log.message.MessageInfo;
import com.taobao.tao.log.message.MessageSender;
import com.taobao.tao.log.utils.TLogThreadPool;

/* JADX INFO: loaded from: classes6.dex */
public class RealTimeLogMessageManager {
    private static final int CLIENT_REAL_TIME_LOG_RES = 5;
    private static final int CLIENT_STATUS = 8;
    private static final int SERVER_QUERY_STATUS = 7;
    private static final int SERVER_REAL_TIME_LOG = 4;
    private static final String TAG = "RealTimeMessageManager";
    private static MessageSender messageSender;

    @Keep
    public static class ServerMessage {
        public int command;
        public String data;
    }

    public static void setMessageSender(MessageSender sender) {
        if (messageSender == null) {
            messageSender = sender;
        }
    }

    public static boolean init(Context context) {
        try {
            if (messageSender == null) {
                Log.e(TAG, "messageSender is null");
                return false;
            }
            MessageInfo messageInfo = new MessageInfo();
            messageInfo.context = context;
            messageInfo.accsServiceId = TLogInitializer.getInstance().realtimeAccsServiceId;
            messageSender.init(messageInfo);
            return true;
        } catch (Exception e) {
            Log.e(TAG, "Init messenger exception", e);
            return false;
        }
    }

    public static void onReceiveMessage(final byte[] response) {
        if (response == null) {
            Log.d(TAG, "Server message is null");
        } else {
            TLogThreadPool.getInstance().executeUpload(new Runnable() { // from class: com.taobao.tao.log.interceptor.RealTimeLogMessageManager$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    RealTimeLogMessageManager.lambda$onReceiveMessage$0(response);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onReceiveMessage$0(byte[] bArr) {
        try {
            byte[] bArrDecode = Base64.decode(bArr, 0);
            if (bArrDecode == null) {
                Log.e(TAG, "Failed to decode data");
                return;
            }
            if (bArrDecode.length == 0) {
                Log.d(TAG, "Receive empty response!");
                return;
            }
            ServerMessage serverMessage = (ServerMessage) JSON.parseObject(bArrDecode, ServerMessage.class, new Feature[0]);
            if (serverMessage == null) {
                Log.e(TAG, "Failed to parse date to ServerMessage: " + new String(bArrDecode));
                return;
            }
            handleServerMessage(serverMessage);
        } catch (Exception e) {
            Log.e(TAG, "handleServerMessage error.", e);
        }
    }

    private static void handleServerMessage(ServerMessage message) {
        int i = message.command;
        if (i == 4) {
            sendConfigAck(RealTimeLogManager.handleConfig(TLogInitializer.getInstance().getContext(), message.data));
            return;
        }
        if (i == 7) {
            Log.d(TAG, "Server query status!");
            sendStatus();
        } else {
            Log.d(TAG, "Unsupported command: " + message.command);
        }
    }

    public static void sendConfigAck(int ret) {
        Log.d(TAG, "Send Config ACK, reason: " + ret);
        sendCommand(5, String.valueOf(ret));
    }

    public static void sendStatus() {
        Log.d(TAG, "Send Status: " + RealTimeLogManager.lastStatus);
        sendCommand(8, String.valueOf(RealTimeLogManager.lastStatus));
    }

    public static void sendRealTimeStop(int reason) {
        Log.d(TAG, "Send real time stop, reason: " + reason);
        sendCommand(8, String.valueOf(reason));
    }

    private static void sendCommand(final int command, final String data) {
        if (messageSender != null) {
            Log.d(TAG, String.format("Send {command: %d, data: %S} to server", Integer.valueOf(command), data));
            TLogThreadPool.getInstance().executeUpload(new Runnable() { // from class: com.taobao.tao.log.interceptor.RealTimeLogMessageManager$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    RealTimeLogMessageManager.lambda$sendCommand$1(command, data);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$sendCommand$1(int i, String str) {
        try {
            ServerMessage serverMessage = new ServerMessage();
            serverMessage.command = i;
            serverMessage.data = str;
            MessageInfo messageInfo = new MessageInfo();
            messageInfo.context = TLogInitializer.getInstance().getContext();
            messageInfo.accsServiceId = TLogInitializer.getInstance().realtimeAccsServiceId;
            messageInfo.content = JSON.toJSONString(serverMessage);
            messageSender.sendMsg(messageInfo);
        } catch (Exception e) {
            Log.e(TAG, "sendCommand exception", e);
        }
    }
}
