package com.alibaba.dingpaas.aim;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public abstract class AIMMsgService {
    public static final long AIM_MAX_MSG_CURSOR = -1;

    public abstract boolean addMsgChangeListener(AIMMsgChangeListener aIMMsgChangeListener);

    public abstract boolean addMsgListener(AIMMsgListener aIMMsgListener);

    public abstract void combineForwardMessage(AIMMsgSendForwardMessage aIMMsgSendForwardMessage, AIMMsgCombineForwardMsgListener aIMMsgCombineForwardMsgListener, HashMap<String, String> map);

    public abstract void decryptMessage(ArrayList<AIMMsgKeyInfo> arrayList, AIMMsgDecryptMsgListener aIMMsgDecryptMsgListener);

    public abstract void deleteLocalMessage(String str, ArrayList<String> arrayList, AIMMsgDeleteLocalMsgListener aIMMsgDeleteLocalMsgListener);

    public abstract void deleteMessage(String str, ArrayList<String> arrayList, AIMMsgDeleteMsgListener aIMMsgDeleteMsgListener);

    public abstract void forwardMessage(AIMMsgSendForwardMessage aIMMsgSendForwardMessage, AIMMsgForwardMsgListener aIMMsgForwardMsgListener, HashMap<String, String> map);

    public abstract long generateMsgLocalId();

    public abstract void getLocalMessage(String str, String str2, AIMMsgGetLocalMsgListener aIMMsgGetLocalMsgListener);

    public abstract void getLocalMessages(String str, long j, int i, boolean z, AIMMsgFilter aIMMsgFilter, AIMMsgGetLocalMsgsListener aIMMsgGetLocalMsgsListener);

    public abstract void getMessage(String str, String str2, AIMMsgGetMsgListener aIMMsgGetMsgListener);

    public abstract void listMessagesReadStatus(String str, String str2, AIMMsgListMsgsReadStatus aIMMsgListMsgsReadStatus);

    public abstract void listNextLocalMsgs(String str, long j, int i, AIMMsgListLocalMsgsListener aIMMsgListLocalMsgsListener);

    public abstract void listNextMsgs(String str, long j, int i, AIMMsgListNextMsgsListener aIMMsgListNextMsgsListener);

    public abstract void listPreviousLocalMsgs(String str, long j, int i, AIMMsgListLocalMsgsListener aIMMsgListLocalMsgsListener);

    public abstract void listPreviousMsgs(String str, long j, int i, AIMMsgListPreviousMsgsListener aIMMsgListPreviousMsgsListener);

    public abstract void parseUrl(String str, AIMMsgParseUrlListener aIMMsgParseUrlListener);

    public abstract void recallMessage(String str, String str2, AIMMsgRecallMsgListener aIMMsgRecallMsgListener);

    public abstract void removeAllMsgChangeListener();

    public abstract void removeAllMsgListener();

    public abstract boolean removeMsgChangeListener(AIMMsgChangeListener aIMMsgChangeListener);

    public abstract boolean removeMsgListener(AIMMsgListener aIMMsgListener);

    public abstract void replyMessage(AIMMsgSendReplyMessage aIMMsgSendReplyMessage, AIMMsgReSendMsgListener aIMMsgReSendMsgListener, HashMap<String, String> map);

    public abstract void resendMessage(AIMMsgReSendMessage aIMMsgReSendMessage, AIMMsgReSendMsgListener aIMMsgReSendMsgListener, HashMap<String, String> map);

    public abstract void sendMessage(AIMMsgSendMessage aIMMsgSendMessage, AIMMsgSendMsgListener aIMMsgSendMsgListener, HashMap<String, String> map);

    public abstract void sendMessageTolocal(AIMMsgSendMessage aIMMsgSendMessage, AIMMsgSendMsgToLocalListener aIMMsgSendMsgToLocalListener);

    public abstract void setNeedReceivers(boolean z);

    public abstract void updateLocalExtension(ArrayList<AIMMsgLocalExtensionUpdateInfo> arrayList, AIMMsgUpdateLocalExtensionListener aIMMsgUpdateLocalExtensionListener);

    public abstract void updateLocalExtensionByKey(ArrayList<AIMMsgLocalExtensionUpdateInfo> arrayList, AIMMsgUpdateLocalExtensionListener aIMMsgUpdateLocalExtensionListener);

    public abstract void updateLocalMessagesBizInfo(ArrayList<AIMMsgBizUpdateInfo> arrayList, AIMMsgUpdateLocalMsgsBizInfoListener aIMMsgUpdateLocalMsgsBizInfoListener);

    public abstract void updateMessageToRead(String str, ArrayList<String> arrayList);

    public static final class CppProxy extends AIMMsgService {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private final AtomicBoolean destroyed = new AtomicBoolean(false);
        private final long nativeRef;

        private native boolean addMsgChangeListenerNative(long j, AIMMsgChangeListener aIMMsgChangeListener);

        private native boolean addMsgListenerNative(long j, AIMMsgListener aIMMsgListener);

        private native void combineForwardMessageNative(long j, AIMMsgSendForwardMessage aIMMsgSendForwardMessage, AIMMsgCombineForwardMsgListener aIMMsgCombineForwardMsgListener, HashMap<String, String> map);

        private native void decryptMessageNative(long j, ArrayList<AIMMsgKeyInfo> arrayList, AIMMsgDecryptMsgListener aIMMsgDecryptMsgListener);

        private native void deleteLocalMessageNative(long j, String str, ArrayList<String> arrayList, AIMMsgDeleteLocalMsgListener aIMMsgDeleteLocalMsgListener);

        private native void deleteMessageNative(long j, String str, ArrayList<String> arrayList, AIMMsgDeleteMsgListener aIMMsgDeleteMsgListener);

        private native void forwardMessageNative(long j, AIMMsgSendForwardMessage aIMMsgSendForwardMessage, AIMMsgForwardMsgListener aIMMsgForwardMsgListener, HashMap<String, String> map);

        private native long generateMsgLocalIdNative(long j);

        private native void getLocalMessageNative(long j, String str, String str2, AIMMsgGetLocalMsgListener aIMMsgGetLocalMsgListener);

        private native void getLocalMessagesNative(long j, String str, long j2, int i, boolean z, AIMMsgFilter aIMMsgFilter, AIMMsgGetLocalMsgsListener aIMMsgGetLocalMsgsListener);

        private native void getMessageNative(long j, String str, String str2, AIMMsgGetMsgListener aIMMsgGetMsgListener);

        private native void listMessagesReadStatusNative(long j, String str, String str2, AIMMsgListMsgsReadStatus aIMMsgListMsgsReadStatus);

        private native void listNextLocalMsgsNative(long j, String str, long j2, int i, AIMMsgListLocalMsgsListener aIMMsgListLocalMsgsListener);

        private native void listNextMsgsNative(long j, String str, long j2, int i, AIMMsgListNextMsgsListener aIMMsgListNextMsgsListener);

        private native void listPreviousLocalMsgsNative(long j, String str, long j2, int i, AIMMsgListLocalMsgsListener aIMMsgListLocalMsgsListener);

        private native void listPreviousMsgsNative(long j, String str, long j2, int i, AIMMsgListPreviousMsgsListener aIMMsgListPreviousMsgsListener);

        private native void nativeDestroy(long j);

        private native void parseUrlNative(long j, String str, AIMMsgParseUrlListener aIMMsgParseUrlListener);

        private native void recallMessageNative(long j, String str, String str2, AIMMsgRecallMsgListener aIMMsgRecallMsgListener);

        private native void removeAllMsgChangeListenerNative(long j);

        private native void removeAllMsgListenerNative(long j);

        private native boolean removeMsgChangeListenerNative(long j, AIMMsgChangeListener aIMMsgChangeListener);

        private native boolean removeMsgListenerNative(long j, AIMMsgListener aIMMsgListener);

        private native void replyMessageNative(long j, AIMMsgSendReplyMessage aIMMsgSendReplyMessage, AIMMsgReSendMsgListener aIMMsgReSendMsgListener, HashMap<String, String> map);

        private native void resendMessageNative(long j, AIMMsgReSendMessage aIMMsgReSendMessage, AIMMsgReSendMsgListener aIMMsgReSendMsgListener, HashMap<String, String> map);

        private native void sendMessageNative(long j, AIMMsgSendMessage aIMMsgSendMessage, AIMMsgSendMsgListener aIMMsgSendMsgListener, HashMap<String, String> map);

        private native void sendMessageTolocalNative(long j, AIMMsgSendMessage aIMMsgSendMessage, AIMMsgSendMsgToLocalListener aIMMsgSendMsgToLocalListener);

        private native void setNeedReceiversNative(long j, boolean z);

        private native void updateLocalExtensionByKeyNative(long j, ArrayList<AIMMsgLocalExtensionUpdateInfo> arrayList, AIMMsgUpdateLocalExtensionListener aIMMsgUpdateLocalExtensionListener);

        private native void updateLocalExtensionNative(long j, ArrayList<AIMMsgLocalExtensionUpdateInfo> arrayList, AIMMsgUpdateLocalExtensionListener aIMMsgUpdateLocalExtensionListener);

        private native void updateLocalMessagesBizInfoNative(long j, ArrayList<AIMMsgBizUpdateInfo> arrayList, AIMMsgUpdateLocalMsgsBizInfoListener aIMMsgUpdateLocalMsgsBizInfoListener);

        private native void updateMessageToReadNative(long j, String str, ArrayList<String> arrayList);

        private CppProxy(long j) {
            if (j == 0) {
                throw new RuntimeException("nativeRef is zero");
            }
            this.nativeRef = j;
        }

        public void djinniPrivateDestroy() {
            if (this.destroyed.getAndSet(true)) {
                return;
            }
            nativeDestroy(this.nativeRef);
        }

        public void finalize() throws Throwable {
            djinniPrivateDestroy();
            super.finalize();
        }

        @Override // com.alibaba.dingpaas.aim.AIMMsgService
        public void listPreviousLocalMsgs(String str, long j, int i, AIMMsgListLocalMsgsListener aIMMsgListLocalMsgsListener) {
            listPreviousLocalMsgsNative(this.nativeRef, str, j, i, aIMMsgListLocalMsgsListener);
        }

        @Override // com.alibaba.dingpaas.aim.AIMMsgService
        public void listNextLocalMsgs(String str, long j, int i, AIMMsgListLocalMsgsListener aIMMsgListLocalMsgsListener) {
            listNextLocalMsgsNative(this.nativeRef, str, j, i, aIMMsgListLocalMsgsListener);
        }

        @Override // com.alibaba.dingpaas.aim.AIMMsgService
        public void listNextMsgs(String str, long j, int i, AIMMsgListNextMsgsListener aIMMsgListNextMsgsListener) {
            listNextMsgsNative(this.nativeRef, str, j, i, aIMMsgListNextMsgsListener);
        }

        @Override // com.alibaba.dingpaas.aim.AIMMsgService
        public void listPreviousMsgs(String str, long j, int i, AIMMsgListPreviousMsgsListener aIMMsgListPreviousMsgsListener) {
            listPreviousMsgsNative(this.nativeRef, str, j, i, aIMMsgListPreviousMsgsListener);
        }

        @Override // com.alibaba.dingpaas.aim.AIMMsgService
        public void sendMessage(AIMMsgSendMessage aIMMsgSendMessage, AIMMsgSendMsgListener aIMMsgSendMsgListener, HashMap<String, String> map) {
            sendMessageNative(this.nativeRef, aIMMsgSendMessage, aIMMsgSendMsgListener, map);
        }

        @Override // com.alibaba.dingpaas.aim.AIMMsgService
        public void resendMessage(AIMMsgReSendMessage aIMMsgReSendMessage, AIMMsgReSendMsgListener aIMMsgReSendMsgListener, HashMap<String, String> map) {
            resendMessageNative(this.nativeRef, aIMMsgReSendMessage, aIMMsgReSendMsgListener, map);
        }

        @Override // com.alibaba.dingpaas.aim.AIMMsgService
        public void sendMessageTolocal(AIMMsgSendMessage aIMMsgSendMessage, AIMMsgSendMsgToLocalListener aIMMsgSendMsgToLocalListener) {
            sendMessageTolocalNative(this.nativeRef, aIMMsgSendMessage, aIMMsgSendMsgToLocalListener);
        }

        @Override // com.alibaba.dingpaas.aim.AIMMsgService
        public void replyMessage(AIMMsgSendReplyMessage aIMMsgSendReplyMessage, AIMMsgReSendMsgListener aIMMsgReSendMsgListener, HashMap<String, String> map) {
            replyMessageNative(this.nativeRef, aIMMsgSendReplyMessage, aIMMsgReSendMsgListener, map);
        }

        @Override // com.alibaba.dingpaas.aim.AIMMsgService
        public void forwardMessage(AIMMsgSendForwardMessage aIMMsgSendForwardMessage, AIMMsgForwardMsgListener aIMMsgForwardMsgListener, HashMap<String, String> map) {
            forwardMessageNative(this.nativeRef, aIMMsgSendForwardMessage, aIMMsgForwardMsgListener, map);
        }

        @Override // com.alibaba.dingpaas.aim.AIMMsgService
        public void combineForwardMessage(AIMMsgSendForwardMessage aIMMsgSendForwardMessage, AIMMsgCombineForwardMsgListener aIMMsgCombineForwardMsgListener, HashMap<String, String> map) {
            combineForwardMessageNative(this.nativeRef, aIMMsgSendForwardMessage, aIMMsgCombineForwardMsgListener, map);
        }

        @Override // com.alibaba.dingpaas.aim.AIMMsgService
        public void getMessage(String str, String str2, AIMMsgGetMsgListener aIMMsgGetMsgListener) {
            getMessageNative(this.nativeRef, str, str2, aIMMsgGetMsgListener);
        }

        @Override // com.alibaba.dingpaas.aim.AIMMsgService
        public void getLocalMessage(String str, String str2, AIMMsgGetLocalMsgListener aIMMsgGetLocalMsgListener) {
            getLocalMessageNative(this.nativeRef, str, str2, aIMMsgGetLocalMsgListener);
        }

        @Override // com.alibaba.dingpaas.aim.AIMMsgService
        public void getLocalMessages(String str, long j, int i, boolean z, AIMMsgFilter aIMMsgFilter, AIMMsgGetLocalMsgsListener aIMMsgGetLocalMsgsListener) {
            getLocalMessagesNative(this.nativeRef, str, j, i, z, aIMMsgFilter, aIMMsgGetLocalMsgsListener);
        }

        @Override // com.alibaba.dingpaas.aim.AIMMsgService
        public void deleteMessage(String str, ArrayList<String> arrayList, AIMMsgDeleteMsgListener aIMMsgDeleteMsgListener) {
            deleteMessageNative(this.nativeRef, str, arrayList, aIMMsgDeleteMsgListener);
        }

        @Override // com.alibaba.dingpaas.aim.AIMMsgService
        public void deleteLocalMessage(String str, ArrayList<String> arrayList, AIMMsgDeleteLocalMsgListener aIMMsgDeleteLocalMsgListener) {
            deleteLocalMessageNative(this.nativeRef, str, arrayList, aIMMsgDeleteLocalMsgListener);
        }

        @Override // com.alibaba.dingpaas.aim.AIMMsgService
        public void recallMessage(String str, String str2, AIMMsgRecallMsgListener aIMMsgRecallMsgListener) {
            recallMessageNative(this.nativeRef, str, str2, aIMMsgRecallMsgListener);
        }

        @Override // com.alibaba.dingpaas.aim.AIMMsgService
        public void updateLocalExtension(ArrayList<AIMMsgLocalExtensionUpdateInfo> arrayList, AIMMsgUpdateLocalExtensionListener aIMMsgUpdateLocalExtensionListener) {
            updateLocalExtensionNative(this.nativeRef, arrayList, aIMMsgUpdateLocalExtensionListener);
        }

        @Override // com.alibaba.dingpaas.aim.AIMMsgService
        public void updateLocalExtensionByKey(ArrayList<AIMMsgLocalExtensionUpdateInfo> arrayList, AIMMsgUpdateLocalExtensionListener aIMMsgUpdateLocalExtensionListener) {
            updateLocalExtensionByKeyNative(this.nativeRef, arrayList, aIMMsgUpdateLocalExtensionListener);
        }

        @Override // com.alibaba.dingpaas.aim.AIMMsgService
        public void updateLocalMessagesBizInfo(ArrayList<AIMMsgBizUpdateInfo> arrayList, AIMMsgUpdateLocalMsgsBizInfoListener aIMMsgUpdateLocalMsgsBizInfoListener) {
            updateLocalMessagesBizInfoNative(this.nativeRef, arrayList, aIMMsgUpdateLocalMsgsBizInfoListener);
        }

        @Override // com.alibaba.dingpaas.aim.AIMMsgService
        public void listMessagesReadStatus(String str, String str2, AIMMsgListMsgsReadStatus aIMMsgListMsgsReadStatus) {
            listMessagesReadStatusNative(this.nativeRef, str, str2, aIMMsgListMsgsReadStatus);
        }

        @Override // com.alibaba.dingpaas.aim.AIMMsgService
        public void updateMessageToRead(String str, ArrayList<String> arrayList) {
            updateMessageToReadNative(this.nativeRef, str, arrayList);
        }

        @Override // com.alibaba.dingpaas.aim.AIMMsgService
        public long generateMsgLocalId() {
            return generateMsgLocalIdNative(this.nativeRef);
        }

        @Override // com.alibaba.dingpaas.aim.AIMMsgService
        public void decryptMessage(ArrayList<AIMMsgKeyInfo> arrayList, AIMMsgDecryptMsgListener aIMMsgDecryptMsgListener) {
            decryptMessageNative(this.nativeRef, arrayList, aIMMsgDecryptMsgListener);
        }

        @Override // com.alibaba.dingpaas.aim.AIMMsgService
        public void parseUrl(String str, AIMMsgParseUrlListener aIMMsgParseUrlListener) {
            parseUrlNative(this.nativeRef, str, aIMMsgParseUrlListener);
        }

        @Override // com.alibaba.dingpaas.aim.AIMMsgService
        public boolean addMsgListener(AIMMsgListener aIMMsgListener) {
            return addMsgListenerNative(this.nativeRef, aIMMsgListener);
        }

        @Override // com.alibaba.dingpaas.aim.AIMMsgService
        public boolean removeMsgListener(AIMMsgListener aIMMsgListener) {
            return removeMsgListenerNative(this.nativeRef, aIMMsgListener);
        }

        @Override // com.alibaba.dingpaas.aim.AIMMsgService
        public void removeAllMsgListener() {
            removeAllMsgListenerNative(this.nativeRef);
        }

        @Override // com.alibaba.dingpaas.aim.AIMMsgService
        public boolean addMsgChangeListener(AIMMsgChangeListener aIMMsgChangeListener) {
            return addMsgChangeListenerNative(this.nativeRef, aIMMsgChangeListener);
        }

        @Override // com.alibaba.dingpaas.aim.AIMMsgService
        public boolean removeMsgChangeListener(AIMMsgChangeListener aIMMsgChangeListener) {
            return removeMsgChangeListenerNative(this.nativeRef, aIMMsgChangeListener);
        }

        @Override // com.alibaba.dingpaas.aim.AIMMsgService
        public void removeAllMsgChangeListener() {
            removeAllMsgChangeListenerNative(this.nativeRef);
        }

        @Override // com.alibaba.dingpaas.aim.AIMMsgService
        public void setNeedReceivers(boolean z) {
            setNeedReceiversNative(this.nativeRef, z);
        }
    }
}
