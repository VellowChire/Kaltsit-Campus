package com.taobao.tao.log.message;

/* JADX INFO: loaded from: classes6.dex */
public interface MessageSender {
    SenderInfo getSenderInfo();

    void init(MessageInfo info);

    MessageReponse pullMsg(MessageInfo info);

    MessageReponse sendMsg(MessageInfo info);

    MessageReponse sendStartUp(MessageInfo info);
}
