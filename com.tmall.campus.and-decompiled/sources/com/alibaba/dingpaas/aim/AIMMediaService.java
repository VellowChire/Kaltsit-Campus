package com.alibaba.dingpaas.aim;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public abstract class AIMMediaService {
    public abstract void cancelFileTask(String str);

    public abstract void downloadFile(AIMDownloadFileParam aIMDownloadFileParam, AIMDownloadFileListener aIMDownloadFileListener);

    public abstract String getUrlConstantPart(String str);

    public abstract String transferMediaIdToAuthImageUrl(String str, AIMImageSizeType aIMImageSizeType, AIMMediaAuthInfo aIMMediaAuthInfo);

    public abstract String transferMediaIdToAuthImageUrlBizType(String str, AIMImageSizeType aIMImageSizeType, AIMMediaAuthInfo aIMMediaAuthInfo, String str2);

    public abstract String transferMediaIdToAuthThumbnailUrlWithFileType(String str, AIMMediaAuthInfo aIMMediaAuthInfo, String str2, AIMMediaThumbnailFileType aIMMediaThumbnailFileType);

    public abstract String transferMediaIdToAuthUrl(String str, AIMMediaAuthInfo aIMMediaAuthInfo);

    public abstract String transferMediaIdToAuthUrlBizType(String str, AIMMediaAuthInfo aIMMediaAuthInfo, String str2);

    public abstract AIMImageDimensions transferMediaIdToImageDimensions(String str);

    public abstract String transferMediaIdToImageUrl(String str, AIMImageSizeType aIMImageSizeType);

    public abstract String transferMediaIdToImageUrlWithBizType(String str, AIMImageSizeType aIMImageSizeType, String str2);

    public abstract String transferMediaIdToThumbnailUrlWithFileType(String str, String str2, AIMMediaThumbnailFileType aIMMediaThumbnailFileType);

    public abstract String transferMediaIdToUrl(String str);

    public abstract String transferMediaIdToUrlWithBizType(String str, String str2);

    public abstract void uploadFile(AIMUploadFileParam aIMUploadFileParam, AIMUploadFileListener aIMUploadFileListener);

    public static final class CppProxy extends AIMMediaService {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private final AtomicBoolean destroyed = new AtomicBoolean(false);
        private final long nativeRef;

        private native void cancelFileTaskNative(long j, String str);

        private native void downloadFileNative(long j, AIMDownloadFileParam aIMDownloadFileParam, AIMDownloadFileListener aIMDownloadFileListener);

        private native String getUrlConstantPartNative(long j, String str);

        private native void nativeDestroy(long j);

        private native String transferMediaIdToAuthImageUrlBizTypeNative(long j, String str, AIMImageSizeType aIMImageSizeType, AIMMediaAuthInfo aIMMediaAuthInfo, String str2);

        private native String transferMediaIdToAuthImageUrlNative(long j, String str, AIMImageSizeType aIMImageSizeType, AIMMediaAuthInfo aIMMediaAuthInfo);

        private native String transferMediaIdToAuthThumbnailUrlWithFileTypeNative(long j, String str, AIMMediaAuthInfo aIMMediaAuthInfo, String str2, AIMMediaThumbnailFileType aIMMediaThumbnailFileType);

        private native String transferMediaIdToAuthUrlBizTypeNative(long j, String str, AIMMediaAuthInfo aIMMediaAuthInfo, String str2);

        private native String transferMediaIdToAuthUrlNative(long j, String str, AIMMediaAuthInfo aIMMediaAuthInfo);

        private native AIMImageDimensions transferMediaIdToImageDimensionsNative(long j, String str);

        private native String transferMediaIdToImageUrlNative(long j, String str, AIMImageSizeType aIMImageSizeType);

        private native String transferMediaIdToImageUrlWithBizTypeNative(long j, String str, AIMImageSizeType aIMImageSizeType, String str2);

        private native String transferMediaIdToThumbnailUrlWithFileTypeNative(long j, String str, String str2, AIMMediaThumbnailFileType aIMMediaThumbnailFileType);

        private native String transferMediaIdToUrlNative(long j, String str);

        private native String transferMediaIdToUrlWithBizTypeNative(long j, String str, String str2);

        private native void uploadFileNative(long j, AIMUploadFileParam aIMUploadFileParam, AIMUploadFileListener aIMUploadFileListener);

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

        @Override // com.alibaba.dingpaas.aim.AIMMediaService
        public void uploadFile(AIMUploadFileParam aIMUploadFileParam, AIMUploadFileListener aIMUploadFileListener) {
            uploadFileNative(this.nativeRef, aIMUploadFileParam, aIMUploadFileListener);
        }

        @Override // com.alibaba.dingpaas.aim.AIMMediaService
        public void downloadFile(AIMDownloadFileParam aIMDownloadFileParam, AIMDownloadFileListener aIMDownloadFileListener) {
            downloadFileNative(this.nativeRef, aIMDownloadFileParam, aIMDownloadFileListener);
        }

        @Override // com.alibaba.dingpaas.aim.AIMMediaService
        public void cancelFileTask(String str) {
            cancelFileTaskNative(this.nativeRef, str);
        }

        @Override // com.alibaba.dingpaas.aim.AIMMediaService
        public String transferMediaIdToImageUrl(String str, AIMImageSizeType aIMImageSizeType) {
            return transferMediaIdToImageUrlNative(this.nativeRef, str, aIMImageSizeType);
        }

        @Override // com.alibaba.dingpaas.aim.AIMMediaService
        public String transferMediaIdToImageUrlWithBizType(String str, AIMImageSizeType aIMImageSizeType, String str2) {
            return transferMediaIdToImageUrlWithBizTypeNative(this.nativeRef, str, aIMImageSizeType, str2);
        }

        @Override // com.alibaba.dingpaas.aim.AIMMediaService
        public String transferMediaIdToUrl(String str) {
            return transferMediaIdToUrlNative(this.nativeRef, str);
        }

        @Override // com.alibaba.dingpaas.aim.AIMMediaService
        public String transferMediaIdToUrlWithBizType(String str, String str2) {
            return transferMediaIdToUrlWithBizTypeNative(this.nativeRef, str, str2);
        }

        @Override // com.alibaba.dingpaas.aim.AIMMediaService
        public String transferMediaIdToAuthImageUrl(String str, AIMImageSizeType aIMImageSizeType, AIMMediaAuthInfo aIMMediaAuthInfo) {
            return transferMediaIdToAuthImageUrlNative(this.nativeRef, str, aIMImageSizeType, aIMMediaAuthInfo);
        }

        @Override // com.alibaba.dingpaas.aim.AIMMediaService
        public String transferMediaIdToAuthImageUrlBizType(String str, AIMImageSizeType aIMImageSizeType, AIMMediaAuthInfo aIMMediaAuthInfo, String str2) {
            return transferMediaIdToAuthImageUrlBizTypeNative(this.nativeRef, str, aIMImageSizeType, aIMMediaAuthInfo, str2);
        }

        @Override // com.alibaba.dingpaas.aim.AIMMediaService
        public String transferMediaIdToAuthUrl(String str, AIMMediaAuthInfo aIMMediaAuthInfo) {
            return transferMediaIdToAuthUrlNative(this.nativeRef, str, aIMMediaAuthInfo);
        }

        @Override // com.alibaba.dingpaas.aim.AIMMediaService
        public String transferMediaIdToAuthUrlBizType(String str, AIMMediaAuthInfo aIMMediaAuthInfo, String str2) {
            return transferMediaIdToAuthUrlBizTypeNative(this.nativeRef, str, aIMMediaAuthInfo, str2);
        }

        @Override // com.alibaba.dingpaas.aim.AIMMediaService
        public String getUrlConstantPart(String str) {
            return getUrlConstantPartNative(this.nativeRef, str);
        }

        @Override // com.alibaba.dingpaas.aim.AIMMediaService
        public AIMImageDimensions transferMediaIdToImageDimensions(String str) {
            return transferMediaIdToImageDimensionsNative(this.nativeRef, str);
        }

        @Override // com.alibaba.dingpaas.aim.AIMMediaService
        public String transferMediaIdToThumbnailUrlWithFileType(String str, String str2, AIMMediaThumbnailFileType aIMMediaThumbnailFileType) {
            return transferMediaIdToThumbnailUrlWithFileTypeNative(this.nativeRef, str, str2, aIMMediaThumbnailFileType);
        }

        @Override // com.alibaba.dingpaas.aim.AIMMediaService
        public String transferMediaIdToAuthThumbnailUrlWithFileType(String str, AIMMediaAuthInfo aIMMediaAuthInfo, String str2, AIMMediaThumbnailFileType aIMMediaThumbnailFileType) {
            return transferMediaIdToAuthThumbnailUrlWithFileTypeNative(this.nativeRef, str, aIMMediaAuthInfo, str2, aIMMediaThumbnailFileType);
        }
    }
}
