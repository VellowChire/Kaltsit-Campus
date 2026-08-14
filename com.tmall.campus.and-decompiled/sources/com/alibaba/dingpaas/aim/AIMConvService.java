package com.alibaba.dingpaas.aim;

import com.alibaba.dingpaas.base.DPSUserId;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public abstract class AIMConvService {
    public abstract void addConvChangeListener(AIMConvChangeListener aIMConvChangeListener);

    public abstract void addConvListListener(AIMConvListListener aIMConvListListener);

    public abstract void bulkUpdateLocalExtensionByKeys(HashMap<String, HashMap<String, String>> map, AIMConvServiceCompleteListener aIMConvServiceCompleteListener);

    public abstract void clear(String str, AIMConvServiceCompleteListener aIMConvServiceCompleteListener);

    public abstract void clearAllConvsRedPoint(AIMConvServiceCompleteListener aIMConvServiceCompleteListener);

    public abstract void clearRedPoint(String str, String str2, AIMConvServiceCompleteListener aIMConvServiceCompleteListener);

    public abstract void createSingleConversation(AIMConvCreateSingleConvParam aIMConvCreateSingleConvParam, AIMConvCreateSingleConvListener aIMConvCreateSingleConvListener, HashMap<String, String> map);

    public abstract void getConversation(String str, AIMConvGetSingleConvListener aIMConvGetSingleConvListener);

    public abstract void getConversations(ArrayList<String> arrayList, AIMConvGetConvListener aIMConvGetConvListener);

    public abstract void getLocalConversations(ArrayList<String> arrayList, AIMConvGetConvListener aIMConvGetConvListener);

    public abstract void getRemoteConversations(ArrayList<String> arrayList, AIMConvGetConvListener aIMConvGetConvListener);

    public abstract void getSingleConversations(DPSUserId dPSUserId, AIMConvGetConvListener aIMConvGetConvListener);

    public abstract void getSingleConversationsWithUserIds(ArrayList<DPSUserId> arrayList, AIMConvGetConvListener aIMConvGetConvListener);

    public abstract void hide(String str, AIMConvServiceCompleteListener aIMConvServiceCompleteListener);

    public abstract void hideAll(AIMConvServiceCompleteListener aIMConvServiceCompleteListener);

    public abstract void hideBatch(ArrayList<String> arrayList, AIMConvServiceCompleteListener aIMConvServiceCompleteListener);

    public abstract void importConversations(ArrayList<AIMConversation> arrayList, AIMConvServiceCompleteListener aIMConvServiceCompleteListener);

    public abstract void listAllStatusLocalConvs(int i, int i2, AIMConvGetConvListener aIMConvGetConvListener);

    public abstract void listLocalConversationsWithCid(String str, int i, AIMConvGetConvListener aIMConvGetConvListener);

    public abstract void listLocalConversationsWithOffset(int i, int i2, AIMConvGetConvListener aIMConvGetConvListener);

    public abstract void mute(String str, boolean z, AIMConvServiceCompleteListener aIMConvServiceCompleteListener);

    public abstract void parseConvListData(byte[] bArr, AIMConvGetConvListener aIMConvGetConvListener);

    public abstract void removeAllConvChangeListener();

    public abstract void removeAllConvListListener();

    public abstract void removeConvChangeListener(AIMConvChangeListener aIMConvChangeListener);

    public abstract void removeConvListListener(AIMConvListListener aIMConvListListener);

    public abstract void removeLocalConversation(String str, AIMConvServiceCompleteListener aIMConvServiceCompleteListener);

    public abstract void setActiveCid(String str);

    public abstract void setTop(String str, boolean z, AIMConvSetTopListener aIMConvSetTopListener);

    public abstract void setTopWithTimeStamp(String str, boolean z, HashMap<String, String> map, AIMConvSetTopListener aIMConvSetTopListener);

    public abstract void updateDraftMessage(String str, String str2, AIMConvServiceCompleteListener aIMConvServiceCompleteListener);

    public abstract void updateLocalExtension(String str, HashMap<String, String> map, AIMConvServiceCompleteListener aIMConvServiceCompleteListener);

    public abstract void updateLocalExtensionByKeys(String str, HashMap<String, String> map, AIMConvServiceCompleteListener aIMConvServiceCompleteListener);

    public abstract void updateTypingStatus(String str, DPSUserId dPSUserId, AIMConvTypingCommand aIMConvTypingCommand, AIMConvTypingMessageContent aIMConvTypingMessageContent, AIMConvServiceCompleteListener aIMConvServiceCompleteListener);

    public static final class CppProxy extends AIMConvService {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private final AtomicBoolean destroyed = new AtomicBoolean(false);
        private final long nativeRef;

        private native void addConvChangeListenerNative(long j, AIMConvChangeListener aIMConvChangeListener);

        private native void addConvListListenerNative(long j, AIMConvListListener aIMConvListListener);

        private native void bulkUpdateLocalExtensionByKeysNative(long j, HashMap<String, HashMap<String, String>> map, AIMConvServiceCompleteListener aIMConvServiceCompleteListener);

        private native void clearAllConvsRedPointNative(long j, AIMConvServiceCompleteListener aIMConvServiceCompleteListener);

        private native void clearNative(long j, String str, AIMConvServiceCompleteListener aIMConvServiceCompleteListener);

        private native void clearRedPointNative(long j, String str, String str2, AIMConvServiceCompleteListener aIMConvServiceCompleteListener);

        private native void createSingleConversationNative(long j, AIMConvCreateSingleConvParam aIMConvCreateSingleConvParam, AIMConvCreateSingleConvListener aIMConvCreateSingleConvListener, HashMap<String, String> map);

        private native void getConversationNative(long j, String str, AIMConvGetSingleConvListener aIMConvGetSingleConvListener);

        private native void getConversationsNative(long j, ArrayList<String> arrayList, AIMConvGetConvListener aIMConvGetConvListener);

        private native void getLocalConversationsNative(long j, ArrayList<String> arrayList, AIMConvGetConvListener aIMConvGetConvListener);

        private native void getRemoteConversationsNative(long j, ArrayList<String> arrayList, AIMConvGetConvListener aIMConvGetConvListener);

        private native void getSingleConversationsNative(long j, DPSUserId dPSUserId, AIMConvGetConvListener aIMConvGetConvListener);

        private native void getSingleConversationsWithUserIdsNative(long j, ArrayList<DPSUserId> arrayList, AIMConvGetConvListener aIMConvGetConvListener);

        private native void hideAllNative(long j, AIMConvServiceCompleteListener aIMConvServiceCompleteListener);

        private native void hideBatchNative(long j, ArrayList<String> arrayList, AIMConvServiceCompleteListener aIMConvServiceCompleteListener);

        private native void hideNative(long j, String str, AIMConvServiceCompleteListener aIMConvServiceCompleteListener);

        private native void importConversationsNative(long j, ArrayList<AIMConversation> arrayList, AIMConvServiceCompleteListener aIMConvServiceCompleteListener);

        private native void listAllStatusLocalConvsNative(long j, int i, int i2, AIMConvGetConvListener aIMConvGetConvListener);

        private native void listLocalConversationsWithCidNative(long j, String str, int i, AIMConvGetConvListener aIMConvGetConvListener);

        private native void listLocalConversationsWithOffsetNative(long j, int i, int i2, AIMConvGetConvListener aIMConvGetConvListener);

        private native void muteNative(long j, String str, boolean z, AIMConvServiceCompleteListener aIMConvServiceCompleteListener);

        private native void nativeDestroy(long j);

        private native void parseConvListDataNative(long j, byte[] bArr, AIMConvGetConvListener aIMConvGetConvListener);

        private native void removeAllConvChangeListenerNative(long j);

        private native void removeAllConvListListenerNative(long j);

        private native void removeConvChangeListenerNative(long j, AIMConvChangeListener aIMConvChangeListener);

        private native void removeConvListListenerNative(long j, AIMConvListListener aIMConvListListener);

        private native void removeLocalConversationNative(long j, String str, AIMConvServiceCompleteListener aIMConvServiceCompleteListener);

        private native void setActiveCidNative(long j, String str);

        private native void setTopNative(long j, String str, boolean z, AIMConvSetTopListener aIMConvSetTopListener);

        private native void setTopWithTimeStampNative(long j, String str, boolean z, HashMap<String, String> map, AIMConvSetTopListener aIMConvSetTopListener);

        private native void updateDraftMessageNative(long j, String str, String str2, AIMConvServiceCompleteListener aIMConvServiceCompleteListener);

        private native void updateLocalExtensionByKeysNative(long j, String str, HashMap<String, String> map, AIMConvServiceCompleteListener aIMConvServiceCompleteListener);

        private native void updateLocalExtensionNative(long j, String str, HashMap<String, String> map, AIMConvServiceCompleteListener aIMConvServiceCompleteListener);

        private native void updateTypingStatusNative(long j, String str, DPSUserId dPSUserId, AIMConvTypingCommand aIMConvTypingCommand, AIMConvTypingMessageContent aIMConvTypingMessageContent, AIMConvServiceCompleteListener aIMConvServiceCompleteListener);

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

        @Override // com.alibaba.dingpaas.aim.AIMConvService
        public void importConversations(ArrayList<AIMConversation> arrayList, AIMConvServiceCompleteListener aIMConvServiceCompleteListener) {
            importConversationsNative(this.nativeRef, arrayList, aIMConvServiceCompleteListener);
        }

        @Override // com.alibaba.dingpaas.aim.AIMConvService
        public void createSingleConversation(AIMConvCreateSingleConvParam aIMConvCreateSingleConvParam, AIMConvCreateSingleConvListener aIMConvCreateSingleConvListener, HashMap<String, String> map) {
            createSingleConversationNative(this.nativeRef, aIMConvCreateSingleConvParam, aIMConvCreateSingleConvListener, map);
        }

        @Override // com.alibaba.dingpaas.aim.AIMConvService
        public void listLocalConversationsWithOffset(int i, int i2, AIMConvGetConvListener aIMConvGetConvListener) {
            listLocalConversationsWithOffsetNative(this.nativeRef, i, i2, aIMConvGetConvListener);
        }

        @Override // com.alibaba.dingpaas.aim.AIMConvService
        public void listLocalConversationsWithCid(String str, int i, AIMConvGetConvListener aIMConvGetConvListener) {
            listLocalConversationsWithCidNative(this.nativeRef, str, i, aIMConvGetConvListener);
        }

        @Override // com.alibaba.dingpaas.aim.AIMConvService
        public void listAllStatusLocalConvs(int i, int i2, AIMConvGetConvListener aIMConvGetConvListener) {
            listAllStatusLocalConvsNative(this.nativeRef, i, i2, aIMConvGetConvListener);
        }

        @Override // com.alibaba.dingpaas.aim.AIMConvService
        public void getConversation(String str, AIMConvGetSingleConvListener aIMConvGetSingleConvListener) {
            getConversationNative(this.nativeRef, str, aIMConvGetSingleConvListener);
        }

        @Override // com.alibaba.dingpaas.aim.AIMConvService
        public void getConversations(ArrayList<String> arrayList, AIMConvGetConvListener aIMConvGetConvListener) {
            getConversationsNative(this.nativeRef, arrayList, aIMConvGetConvListener);
        }

        @Override // com.alibaba.dingpaas.aim.AIMConvService
        public void getLocalConversations(ArrayList<String> arrayList, AIMConvGetConvListener aIMConvGetConvListener) {
            getLocalConversationsNative(this.nativeRef, arrayList, aIMConvGetConvListener);
        }

        @Override // com.alibaba.dingpaas.aim.AIMConvService
        public void getRemoteConversations(ArrayList<String> arrayList, AIMConvGetConvListener aIMConvGetConvListener) {
            getRemoteConversationsNative(this.nativeRef, arrayList, aIMConvGetConvListener);
        }

        @Override // com.alibaba.dingpaas.aim.AIMConvService
        public void getSingleConversations(DPSUserId dPSUserId, AIMConvGetConvListener aIMConvGetConvListener) {
            getSingleConversationsNative(this.nativeRef, dPSUserId, aIMConvGetConvListener);
        }

        @Override // com.alibaba.dingpaas.aim.AIMConvService
        public void getSingleConversationsWithUserIds(ArrayList<DPSUserId> arrayList, AIMConvGetConvListener aIMConvGetConvListener) {
            getSingleConversationsWithUserIdsNative(this.nativeRef, arrayList, aIMConvGetConvListener);
        }

        @Override // com.alibaba.dingpaas.aim.AIMConvService
        public void removeLocalConversation(String str, AIMConvServiceCompleteListener aIMConvServiceCompleteListener) {
            removeLocalConversationNative(this.nativeRef, str, aIMConvServiceCompleteListener);
        }

        @Override // com.alibaba.dingpaas.aim.AIMConvService
        public void updateTypingStatus(String str, DPSUserId dPSUserId, AIMConvTypingCommand aIMConvTypingCommand, AIMConvTypingMessageContent aIMConvTypingMessageContent, AIMConvServiceCompleteListener aIMConvServiceCompleteListener) {
            updateTypingStatusNative(this.nativeRef, str, dPSUserId, aIMConvTypingCommand, aIMConvTypingMessageContent, aIMConvServiceCompleteListener);
        }

        @Override // com.alibaba.dingpaas.aim.AIMConvService
        public void updateDraftMessage(String str, String str2, AIMConvServiceCompleteListener aIMConvServiceCompleteListener) {
            updateDraftMessageNative(this.nativeRef, str, str2, aIMConvServiceCompleteListener);
        }

        @Override // com.alibaba.dingpaas.aim.AIMConvService
        public void updateLocalExtension(String str, HashMap<String, String> map, AIMConvServiceCompleteListener aIMConvServiceCompleteListener) {
            updateLocalExtensionNative(this.nativeRef, str, map, aIMConvServiceCompleteListener);
        }

        @Override // com.alibaba.dingpaas.aim.AIMConvService
        public void updateLocalExtensionByKeys(String str, HashMap<String, String> map, AIMConvServiceCompleteListener aIMConvServiceCompleteListener) {
            updateLocalExtensionByKeysNative(this.nativeRef, str, map, aIMConvServiceCompleteListener);
        }

        @Override // com.alibaba.dingpaas.aim.AIMConvService
        public void bulkUpdateLocalExtensionByKeys(HashMap<String, HashMap<String, String>> map, AIMConvServiceCompleteListener aIMConvServiceCompleteListener) {
            bulkUpdateLocalExtensionByKeysNative(this.nativeRef, map, aIMConvServiceCompleteListener);
        }

        @Override // com.alibaba.dingpaas.aim.AIMConvService
        public void hide(String str, AIMConvServiceCompleteListener aIMConvServiceCompleteListener) {
            hideNative(this.nativeRef, str, aIMConvServiceCompleteListener);
        }

        @Override // com.alibaba.dingpaas.aim.AIMConvService
        public void hideBatch(ArrayList<String> arrayList, AIMConvServiceCompleteListener aIMConvServiceCompleteListener) {
            hideBatchNative(this.nativeRef, arrayList, aIMConvServiceCompleteListener);
        }

        @Override // com.alibaba.dingpaas.aim.AIMConvService
        public void hideAll(AIMConvServiceCompleteListener aIMConvServiceCompleteListener) {
            hideAllNative(this.nativeRef, aIMConvServiceCompleteListener);
        }

        @Override // com.alibaba.dingpaas.aim.AIMConvService
        public void mute(String str, boolean z, AIMConvServiceCompleteListener aIMConvServiceCompleteListener) {
            muteNative(this.nativeRef, str, z, aIMConvServiceCompleteListener);
        }

        @Override // com.alibaba.dingpaas.aim.AIMConvService
        public void setTop(String str, boolean z, AIMConvSetTopListener aIMConvSetTopListener) {
            setTopNative(this.nativeRef, str, z, aIMConvSetTopListener);
        }

        @Override // com.alibaba.dingpaas.aim.AIMConvService
        public void setTopWithTimeStamp(String str, boolean z, HashMap<String, String> map, AIMConvSetTopListener aIMConvSetTopListener) {
            setTopWithTimeStampNative(this.nativeRef, str, z, map, aIMConvSetTopListener);
        }

        @Override // com.alibaba.dingpaas.aim.AIMConvService
        public void clearRedPoint(String str, String str2, AIMConvServiceCompleteListener aIMConvServiceCompleteListener) {
            clearRedPointNative(this.nativeRef, str, str2, aIMConvServiceCompleteListener);
        }

        @Override // com.alibaba.dingpaas.aim.AIMConvService
        public void clearAllConvsRedPoint(AIMConvServiceCompleteListener aIMConvServiceCompleteListener) {
            clearAllConvsRedPointNative(this.nativeRef, aIMConvServiceCompleteListener);
        }

        @Override // com.alibaba.dingpaas.aim.AIMConvService
        public void clear(String str, AIMConvServiceCompleteListener aIMConvServiceCompleteListener) {
            clearNative(this.nativeRef, str, aIMConvServiceCompleteListener);
        }

        @Override // com.alibaba.dingpaas.aim.AIMConvService
        public void setActiveCid(String str) {
            setActiveCidNative(this.nativeRef, str);
        }

        @Override // com.alibaba.dingpaas.aim.AIMConvService
        public void parseConvListData(byte[] bArr, AIMConvGetConvListener aIMConvGetConvListener) {
            parseConvListDataNative(this.nativeRef, bArr, aIMConvGetConvListener);
        }

        @Override // com.alibaba.dingpaas.aim.AIMConvService
        public void addConvListListener(AIMConvListListener aIMConvListListener) {
            addConvListListenerNative(this.nativeRef, aIMConvListListener);
        }

        @Override // com.alibaba.dingpaas.aim.AIMConvService
        public void removeConvListListener(AIMConvListListener aIMConvListListener) {
            removeConvListListenerNative(this.nativeRef, aIMConvListListener);
        }

        @Override // com.alibaba.dingpaas.aim.AIMConvService
        public void addConvChangeListener(AIMConvChangeListener aIMConvChangeListener) {
            addConvChangeListenerNative(this.nativeRef, aIMConvChangeListener);
        }

        @Override // com.alibaba.dingpaas.aim.AIMConvService
        public void removeConvChangeListener(AIMConvChangeListener aIMConvChangeListener) {
            removeConvChangeListenerNative(this.nativeRef, aIMConvChangeListener);
        }

        @Override // com.alibaba.dingpaas.aim.AIMConvService
        public void removeAllConvListListener() {
            removeAllConvListListenerNative(this.nativeRef);
        }

        @Override // com.alibaba.dingpaas.aim.AIMConvService
        public void removeAllConvChangeListener() {
            removeAllConvChangeListenerNative(this.nativeRef);
        }
    }
}
