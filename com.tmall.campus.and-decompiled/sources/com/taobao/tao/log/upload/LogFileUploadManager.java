package com.taobao.tao.log.upload;

import android.content.Context;
import android.text.TextUtils;
import com.taobao.android.tlog.protocol.OpCode;
import com.taobao.android.tlog.protocol.model.CommandInfo;
import com.taobao.android.tlog.protocol.model.reply.base.UploadTokenInfo;
import com.taobao.android.tlog.protocol.model.request.base.FileInfo;
import com.taobao.android.tlog.protocol.utils.RandomIdUtils;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import com.taobao.tao.log.TLog;
import com.taobao.tao.log.TLogConstant;
import com.taobao.tao.log.TLogInitializer;
import com.taobao.tao.log.TLogNative;
import com.taobao.tao.log.TLogUtils;
import com.taobao.tao.log.monitor.TLogStage;
import com.taobao.tao.log.statistics.ErrorCode;
import com.taobao.tao.log.statistics.TLogEventHelper;
import com.taobao.tao.log.statistics.UploadStage;
import com.taobao.tao.log.task.ApplyUploadCompleteRequestTask;
import com.taobao.tao.log.task.LogUploadReplyTask;
import com.taobao.tao.log.utils.TLogFileManager;
import com.taobao.tao.log.utils.TLogThreadPool;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class LogFileUploadManager {
    public static final String ALL_DONE = "ALL_DONE";
    private static final int MAX_RETRY_COUNT = 3;
    private static final String TAG = "LogFileUploadManager";
    public TLogEventHelper.UploadEventInfo eventInfo;
    private LogUploader logUploader;
    private final Context mContext;
    public CommandInfo mParmas;
    public UploadTokenInfo[] tokenInfos;
    public String tokenType;
    public String uploadId;
    private File uploadTempDir;
    private int retryCount = 0;
    private int uploadCount = 0;
    private int successCount = 0;
    private List<String> mFiles = new ArrayList();

    public static /* synthetic */ int access$004(LogFileUploadManager logFileUploadManager) {
        int i = logFileUploadManager.retryCount + 1;
        logFileUploadManager.retryCount = i;
        return i;
    }

    public static /* synthetic */ int access$408(LogFileUploadManager logFileUploadManager) {
        int i = logFileUploadManager.successCount;
        logFileUploadManager.successCount = i + 1;
        return i;
    }

    public LogFileUploadManager(Context context) {
        this.mContext = context.getApplicationContext();
        LogUploader logUploader = TLogInitializer.getInstance().getLogUploader();
        if (logUploader == null) {
            TLog.loge(TAG, "Tlog have not init or do not have uploader!");
            return;
        }
        try {
            this.logUploader = (LogUploader) logUploader.getClass().newInstance();
        } catch (Exception e) {
            e.printStackTrace();
            this.logUploader = logUploader;
        }
    }

    private Map<String, String> getTokenParam(String filePath) {
        UploadTokenInfo[] uploadTokenInfoArr = this.tokenInfos;
        if (uploadTokenInfoArr != null) {
            for (UploadTokenInfo uploadTokenInfo : uploadTokenInfoArr) {
                FileInfo fileInfo = uploadTokenInfo.fileInfo;
                if (fileInfo != null && filePath.equals(fileInfo.absolutePath)) {
                    HashMap map = new HashMap();
                    for (Map.Entry<String, String> entry : uploadTokenInfo.entrySet()) {
                        map.put(entry.getKey(), entry.getValue());
                    }
                    return map;
                }
            }
        }
        uploadFailed(filePath, null, ErrorCode.TOKEN_EMPTY.getValue(), "tokenNotFound");
        return null;
    }

    private String getFileContentType(String filePath) {
        UploadTokenInfo[] uploadTokenInfoArr = this.tokenInfos;
        if (uploadTokenInfoArr == null) {
            return null;
        }
        for (UploadTokenInfo uploadTokenInfo : uploadTokenInfoArr) {
            FileInfo fileInfo = uploadTokenInfo.fileInfo;
            if (fileInfo != null && filePath.equals(fileInfo.absolutePath)) {
                return uploadTokenInfo.fileInfo.contentType;
            }
        }
        return null;
    }

    public void startUpload() {
        if (this.mFiles.size() > 0) {
            this.uploadCount = this.mFiles.size();
            TLogInitializer.getInstance().gettLogMonitor().stageInfo(TLogStage.MSG_LOG_UPLOAD, this.mParmas.sessionId, "[UploadFile] Start to upload file. Count: " + this.uploadCount);
            if (TextUtils.isEmpty(this.mParmas.sessionId)) {
                this.uploadTempDir = new File(TLogFileManager.getLogUploadDir(), RandomIdUtils.getRandomId());
            } else {
                this.uploadTempDir = new File(TLogFileManager.getLogUploadDir(), this.mParmas.sessionId);
            }
            TLogNative.appenderFlushData(true);
            this.retryCount = 0;
            Collections.sort(this.mFiles, new Comparator() { // from class: com.taobao.tao.log.upload.LogFileUploadManager$$ExternalSyntheticLambda1
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return LogFileUploadManager.lambda$startUpload$0((String) obj, (String) obj2);
                }
            });
            uploadFile();
            return;
        }
        String value = ErrorCode.UPLOAD_NO_FILE.getValue();
        TLogEventHelper.uploadFailEvent(this.eventInfo, UploadStage.STAGE_UPLOAD, value, "errInfo", this.mParmas.sessionId);
        TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_HANDLE, this.mParmas.sessionId, "[LogFileUploadManager] Upload file list is null.");
        if (this.mParmas.opCode.equals(OpCode.APPLY_UPLOAD_TOKEN_REPLY)) {
            LogUploadReplyTask.executeFailure(this.mParmas, this.uploadId, null, value, "[LogFileUploadManager] Upload file list is null.", null);
        } else {
            ApplyUploadCompleteRequestTask.executeFailure(this.mParmas, this.uploadId, null, value, "[LogFileUploadManager] Upload file list is null.", null);
        }
        FileUploadListener fileUploadListener = this.eventInfo.listener;
        if (fileUploadListener != null) {
            fileUploadListener.onError("", value, "[LogFileUploadManager] Upload file list is null.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$startUpload$0(String str, String str2) {
        String str3 = TLogInitializer.getInstance().getNameprefix() + "_";
        boolean zContains = str.contains(str3);
        boolean zContains2 = str2.contains(str3);
        if (zContains && !zContains2) {
            return -1;
        }
        if (!zContains && zContains2) {
            return 1;
        }
        return (int) (new File(str2).lastModified() - new File(str).lastModified());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void uploadFile() {
        TLogThreadPool.getInstance().executeUpload(new Runnable() { // from class: com.taobao.tao.log.upload.LogFileUploadManager$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.uploadFinishHandler();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void uploadFinishHandler() {
        String str;
        String str2;
        Map<String, String> map;
        String str3;
        if (this.mFiles.size() == 0) {
            TLogInitializer.getInstance().gettLogMonitor().stageInfo(TLogStage.MSG_HANDLE, this.mParmas.sessionId, String.format("[LogFileUploadManager] All files upload done! Total: %d, Success: %d", Integer.valueOf(this.uploadCount), Integer.valueOf(this.successCount)));
            TLogEventHelper.uploadDoneEvent(this.eventInfo, this.uploadCount, this.successCount);
            FileUploadListener fileUploadListener = this.eventInfo.listener;
            int i = this.uploadCount;
            if (i != this.successCount) {
                if (fileUploadListener != null) {
                    fileUploadListener.onError(ALL_DONE, String.valueOf(i), String.valueOf(this.successCount));
                    return;
                }
                return;
            } else {
                FileUploadManager.removeUploadInfo(this.mParmas.sessionId);
                if (fileUploadListener != null) {
                    fileUploadListener.onSucessed(ALL_DONE, String.valueOf(this.uploadCount));
                    return;
                }
                return;
            }
        }
        TLogEventHelper.uploadOneEvent(this.eventInfo, this.mParmas.sessionId);
        String str4 = this.mFiles.get(0);
        if (!new File(str4).exists()) {
            this.uploadCount--;
            this.mFiles.remove(0);
            return;
        }
        if (this.logUploader != null) {
            UploaderParam uploaderParam = new UploaderParam();
            uploaderParam.build(this.mParmas);
            uploaderParam.context = this.mContext;
            uploaderParam.appVersion = TLogInitializer.getInstance().getAppVersion();
            String str5 = null;
            if ((this.eventInfo.flag & 4) == 4) {
                uploaderParam.logFilePathTmp = null;
            } else {
                uploaderParam.logFilePathTmp = this.uploadTempDir.getAbsolutePath();
            }
            uploaderParam.params = getTokenParam(str4);
            uploaderParam.fileContentType = getFileContentType(str4);
            if (this.logUploader.getUploadInfo().type.equals(TLogConstant.TOKEN_TYPE_OSS)) {
                Map<String, String> map2 = uploaderParam.params;
                if (map2 != null) {
                    str5 = map2.get("ossObjectKey");
                    str3 = uploaderParam.params.get("ossEndpoint");
                } else {
                    str3 = null;
                }
                Map<String, String> map3 = uploaderParam.params;
                if (map3 != null && !map3.containsKey(TLogConstant.TOKEN_OSS_BUCKET_NAME_KEY)) {
                    uploaderParam.params.put(TLogConstant.TOKEN_OSS_BUCKET_NAME_KEY, TLogInitializer.getInstance().ossBucketName);
                }
            } else if (this.logUploader.getUploadInfo().type.equals(TLogConstant.TOKEN_TYPE_ARUP)) {
                Map<String, String> map4 = uploaderParam.params;
                if (map4 != null) {
                    str5 = map4.get("ossObjectKey");
                    str3 = uploaderParam.params.get("ossEndpoint");
                } else {
                    str3 = null;
                }
                Map<String, String> map5 = uploaderParam.params;
                if (map5 != null && !map5.containsKey(TLogConstant.TOKEN_OSS_BUCKET_NAME_KEY)) {
                    uploaderParam.params.put(TLogConstant.TOKEN_OSS_BUCKET_NAME_KEY, TLogInitializer.getInstance().ossBucketName);
                }
            } else {
                if (!this.logUploader.getUploadInfo().type.equals(TLogConstant.TOKEN_TYPE_CEPH) || (map = uploaderParam.params) == null) {
                    str = null;
                    str2 = null;
                } else {
                    str = map.get("objectKey");
                    str2 = uploaderParam.params.get(ProtocolConst.KEY_ENDPOINT);
                }
                TLogInitializer.getInstance().gettLogMonitor().stageInfo(TLogStage.MSG_LOG_UPLOAD, this.mParmas.sessionId, "[LogFileUploadManager] Call uploader to update...");
                this.logUploader.startUpload(uploaderParam, str4, new TLogUploadListener(str4, uploaderParam.fileContentType, str, str2));
                return;
            }
            str2 = str3;
            str = str5;
            TLogInitializer.getInstance().gettLogMonitor().stageInfo(TLogStage.MSG_LOG_UPLOAD, this.mParmas.sessionId, "[LogFileUploadManager] Call uploader to update...");
            this.logUploader.startUpload(uploaderParam, str4, new TLogUploadListener(str4, uploaderParam.fileContentType, str, str2));
            return;
        }
        String value = ErrorCode.NOT_IMPLEMENTED.getValue();
        TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_LOG_UPLOAD, this.mParmas.sessionId, "[LogFileUploadManager] Need file uploader");
        TLogEventHelper.uploadOneFailEvent(this.eventInfo, this.mParmas.sessionId, value, "[LogFileUploadManager] Need file uploader");
        FileUploadListener fileUploadListener2 = this.eventInfo.listener;
        if (fileUploadListener2 != null) {
            fileUploadListener2.onError(str4, value, "[LogFileUploadManager] Need file uploader");
        }
        this.mFiles.remove(0);
    }

    public void addFile(String filePath) {
        if (this.mFiles == null) {
            this.mFiles = new ArrayList();
        }
        if (TextUtils.isEmpty(filePath) || this.mFiles.contains(filePath)) {
            return;
        }
        this.mFiles.add(filePath);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void uploadFailed(String filePath, String contentType, String errCode, String errMsg) {
        StringBuilder sb = new StringBuilder();
        sb.append("[LogFileUploadManager] File upload failed: file=");
        sb.append(filePath == null ? "-" : filePath);
        sb.append(" error info=");
        sb.append(errMsg == null ? "-" : errMsg);
        sb.append(" errCode=");
        sb.append(errCode != null ? errCode : "-");
        sb.append(" retryCount = ");
        sb.append(this.retryCount);
        TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_LOG_UPLOAD, this.mParmas.sessionId, sb.toString());
        if (this.mParmas.opCode.equals(OpCode.APPLY_UPLOAD_TOKEN_REPLY)) {
            LogUploadReplyTask.executeFailure(this.mParmas, this.uploadId, filePath, errCode, errMsg, contentType);
        } else {
            ApplyUploadCompleteRequestTask.executeFailure(this.mParmas, this.uploadId, filePath, errCode, errMsg, contentType);
        }
        FileUploadListener fileUploadListener = this.eventInfo.listener;
        if (fileUploadListener != null) {
            fileUploadListener.onError(filePath, errCode, errMsg);
        }
        TLogUtils.deleteDir(this.uploadTempDir);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void uploadSuccess(String originalFilePath, String contentType, String urlLocation, String ossObjectKey, String ossEndpoint) {
        TLogInitializer.getInstance().gettLogMonitor().stageInfo(TLogStage.MSG_LOG_UPLOAD, this.mParmas.sessionId, "[LogFileUploadManager] File upload successfully: " + originalFilePath);
        if (this.mParmas.opCode.equals(OpCode.APPLY_UPLOAD_TOKEN_REPLY)) {
            LogUploadReplyTask.executeSuccess(this.mParmas, this.uploadId, originalFilePath, urlLocation, contentType, ossObjectKey, ossEndpoint);
        } else {
            ApplyUploadCompleteRequestTask.executeSuccess(this.mParmas, this.uploadId, originalFilePath, urlLocation, contentType, ossObjectKey, ossEndpoint);
        }
        FileUploadListener fileUploadListener = this.eventInfo.listener;
        if (fileUploadListener != null) {
            fileUploadListener.onSucessed(originalFilePath, urlLocation);
        }
        TLogUtils.deleteDir(this.uploadTempDir);
    }

    public class TLogUploadListener extends OSSUploadListener {
        public TLogUploadListener(String fileName, String contentType, String ossObjectKey, String ossEndpoint) {
            super(fileName, contentType, ossObjectKey, ossEndpoint);
        }

        @Override // com.taobao.tao.log.upload.FileUploadListener
        public void onError(String originalFilePath, String errCode, String errMsg) {
            LogFileUploadManager logFileUploadManager = LogFileUploadManager.this;
            TLogEventHelper.uploadOneFailEvent(logFileUploadManager.eventInfo, logFileUploadManager.mParmas.sessionId, errCode, errMsg);
            if (LogFileUploadManager.access$004(LogFileUploadManager.this) > 3) {
                LogFileUploadManager.this.mFiles.remove(0);
                LogFileUploadManager.this.retryCount = 0;
                LogFileUploadManager.this.uploadFailed(this.fileName, this.contentType, errCode, errMsg);
            } else {
                LogFileUploadManager logFileUploadManager2 = LogFileUploadManager.this;
                TLogEventHelper.uploadOneRetryEvent(logFileUploadManager2.eventInfo, logFileUploadManager2.mParmas.sessionId);
                StringBuilder sb = new StringBuilder();
                sb.append("[LogFileUploadManager] File Upload failed on retry: file=");
                String str = this.fileName;
                if (str == null) {
                    str = "-";
                }
                sb.append(str);
                sb.append(" error info=");
                if (errMsg == null) {
                    errMsg = "-";
                }
                sb.append(errMsg);
                sb.append(" errCode=");
                if (errCode == null) {
                    errCode = "-";
                }
                sb.append(errCode);
                sb.append(" retryCount = ");
                sb.append(LogFileUploadManager.this.retryCount);
                TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_LOG_UPLOAD, LogFileUploadManager.this.mParmas.sessionId, sb.toString());
            }
            LogFileUploadManager.this.uploadFile();
        }

        @Override // com.taobao.tao.log.upload.FileUploadListener
        public void onSucessed(String originalFilePath, String urlLocation) {
            LogFileUploadManager.this.mFiles.remove(0);
            LogFileUploadManager.this.retryCount = 0;
            LogFileUploadManager.access$408(LogFileUploadManager.this);
            LogFileUploadManager logFileUploadManager = LogFileUploadManager.this;
            TLogEventHelper.uploadOneSuccessEvent(logFileUploadManager.eventInfo, logFileUploadManager.mParmas.sessionId);
            LogFileUploadManager.this.uploadSuccess(this.fileName, this.contentType, urlLocation, this.ossObjectKey, this.ossEndpoint);
            LogFileUploadManager.this.uploadFile();
        }
    }
}
