package com.alibaba.dingpaas.aim;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public abstract class AIMSearchService {
    public abstract void searchChatContent(AIMSearchChatContentParams aIMSearchChatContentParams, AIMSearchChatContentListener aIMSearchChatContentListener);

    public abstract void searchConversationByContent(AIMSearchChatContentParams aIMSearchChatContentParams, AIMSearchConvByContentListener aIMSearchConvByContentListener);

    public abstract void searchGroupByGroupNick(AIMSearchGroupByGroupNickParams aIMSearchGroupByGroupNickParams, AIMSearchGroupByNameListener aIMSearchGroupByNameListener);

    public abstract void searchGroupByName(AIMSearchGroupParams aIMSearchGroupParams, AIMSearchGroupByNameListener aIMSearchGroupByNameListener);

    public static final class CppProxy extends AIMSearchService {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private final AtomicBoolean destroyed = new AtomicBoolean(false);
        private final long nativeRef;

        private native void nativeDestroy(long j);

        private native void searchChatContentNative(long j, AIMSearchChatContentParams aIMSearchChatContentParams, AIMSearchChatContentListener aIMSearchChatContentListener);

        private native void searchConversationByContentNative(long j, AIMSearchChatContentParams aIMSearchChatContentParams, AIMSearchConvByContentListener aIMSearchConvByContentListener);

        private native void searchGroupByGroupNickNative(long j, AIMSearchGroupByGroupNickParams aIMSearchGroupByGroupNickParams, AIMSearchGroupByNameListener aIMSearchGroupByNameListener);

        private native void searchGroupByNameNative(long j, AIMSearchGroupParams aIMSearchGroupParams, AIMSearchGroupByNameListener aIMSearchGroupByNameListener);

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

        @Override // com.alibaba.dingpaas.aim.AIMSearchService
        public void searchChatContent(AIMSearchChatContentParams aIMSearchChatContentParams, AIMSearchChatContentListener aIMSearchChatContentListener) {
            searchChatContentNative(this.nativeRef, aIMSearchChatContentParams, aIMSearchChatContentListener);
        }

        @Override // com.alibaba.dingpaas.aim.AIMSearchService
        public void searchConversationByContent(AIMSearchChatContentParams aIMSearchChatContentParams, AIMSearchConvByContentListener aIMSearchConvByContentListener) {
            searchConversationByContentNative(this.nativeRef, aIMSearchChatContentParams, aIMSearchConvByContentListener);
        }

        @Override // com.alibaba.dingpaas.aim.AIMSearchService
        public void searchGroupByName(AIMSearchGroupParams aIMSearchGroupParams, AIMSearchGroupByNameListener aIMSearchGroupByNameListener) {
            searchGroupByNameNative(this.nativeRef, aIMSearchGroupParams, aIMSearchGroupByNameListener);
        }

        @Override // com.alibaba.dingpaas.aim.AIMSearchService
        public void searchGroupByGroupNick(AIMSearchGroupByGroupNickParams aIMSearchGroupByGroupNickParams, AIMSearchGroupByNameListener aIMSearchGroupByNameListener) {
            searchGroupByGroupNickNative(this.nativeRef, aIMSearchGroupByGroupNickParams, aIMSearchGroupByNameListener);
        }
    }
}
