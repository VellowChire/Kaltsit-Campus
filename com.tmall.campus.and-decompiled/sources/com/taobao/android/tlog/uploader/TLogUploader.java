package com.taobao.android.tlog.uploader;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import com.alibaba.fastjson.JSON;
import com.taobao.tao.log.TLogConstant;
import com.taobao.tao.log.TLogInitializer;
import com.taobao.tao.log.monitor.TLogStage;
import com.taobao.tao.log.statistics.ErrorCode;
import com.taobao.tao.log.statistics.TLogEventConst;
import com.taobao.tao.log.statistics.TLogEventHelper;
import com.taobao.tao.log.upload.FileUploadListener;
import com.taobao.tao.log.upload.LogUploader;
import com.taobao.tao.log.upload.UploaderInfo;
import com.taobao.tao.log.upload.UploaderParam;
import com.uploader.export.ITaskListener;
import com.uploader.export.ITaskResult;
import com.uploader.export.IUploaderManager;
import com.uploader.export.IUploaderTask;
import com.uploader.export.TaskError;
import com.uploader.export.UploaderCreator;
import com.uploader.portal.UploaderDependencyImpl;
import com.uploader.portal.UploaderEnvironmentImpl;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;

/* JADX INFO: loaded from: classes6.dex */
public class TLogUploader implements LogUploader {
    private static final String TAG = "TLogUploader.arup";
    private static final String UT_TLOG_ARUP_CANCEL = "ut_tlog_arup_cancel";
    private static final String UT_TLOG_ARUP_ERR = "ut_tlog_arup_err";
    private static final String UT_TLOG_ARUP_REQUEST = "ut_tlog_arup_request";
    private static final String UT_TLOG_ARUP_START = "ut_tlog_arup_start";
    private static final String UT_TLOG_ARUP_SUCCESS = "ut_tlog_arup_success";
    private IUploaderTask mTask;
    private IUploaderManager mUploadManager;
    private Map<String, Object> metaInfo;

    @Override // com.taobao.tao.log.upload.LogUploader
    public void startUpload(UploaderParam uploaderParam, String str, FileUploadListener fileUploadListener) {
        File fileCopyFile;
        File file = new File(str);
        HashMap map = new HashMap();
        map.put("fileName", file.getName());
        map.put("fileSize", String.valueOf(file.length()));
        map.put(TLogEventConst.PARAM_UPLOAD_ID, uploaderParam.sessionId);
        map.put(TLogEventConst.PARAM_TASK_ID, uploaderParam.sessionId);
        TLogEventHelper.event("ut_tlog_arup_request", map);
        Map<String, String> map2 = uploaderParam.params;
        if (map2 == null) {
            String value = ErrorCode.DATA_EMPTY.getValue();
            TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_LOG_UPLOAD, uploaderParam.sessionId, "[ARUP Uploader] UploaderParam is null");
            TLogEventHelper.errorEvent("ut_tlog_arup_err", value, "[ARUP Uploader] UploaderParam is null", map);
            if (fileUploadListener != null) {
                fileUploadListener.onError(str, value, "[ARUP Uploader] UploaderParam is null");
                return;
            }
            return;
        }
        Context context = uploaderParam.context;
        final String str2 = uploaderParam.appVersion;
        final String str3 = uploaderParam.appKey;
        String str4 = map2.get("arupBizType");
        String str5 = uploaderParam.params.get("ossObjectKey");
        if (str4 == null || str5 == null) {
            String value2 = ErrorCode.DATA_EMPTY.getValue();
            TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_LOG_UPLOAD, uploaderParam.sessionId, "[ARUP Uploader] BizType os ObjectKey is null");
            TLogEventHelper.errorEvent("ut_tlog_arup_err", value2, "[ARUP Uploader] BizType os ObjectKey is null", map);
            if (fileUploadListener != null) {
                fileUploadListener.onError(str, value2, "[ARUP Uploader] BizType os ObjectKey is null");
                return;
            }
            return;
        }
        IUploaderManager iUploaderManager = UploaderCreator.get();
        this.mUploadManager = iUploaderManager;
        if (!iUploaderManager.isInitialized()) {
            this.mUploadManager.initialize(context, new UploaderDependencyImpl(context, new UploaderEnvironmentImpl(context) { // from class: com.taobao.android.tlog.uploader.TLogUploader.1
                public int getEnvironment() {
                    return 0;
                }

                public String getAppVersion() {
                    return str2;
                }

                public String getAppKey() {
                    return str3;
                }
            }));
        }
        UploadTask uploadTask = new UploadTask();
        uploadTask.sessionID = uploaderParam.sessionId;
        uploadTask.bizType = str4;
        uploadTask.fileType = ".log";
        if (uploadTask.metaInfo == null) {
            uploadTask.metaInfo = new HashMap();
        }
        if (this.metaInfo != null) {
            HashMap map3 = new HashMap();
            map3.put("action", JSON.toJSON(this.metaInfo).toString());
            uploadTask.metaInfo.putAll(map3);
        }
        uploadTask.metaInfo.put("arupBizType", str4);
        uploadTask.metaInfo.put("ossObjectKey", str5);
        try {
            if (TextUtils.isEmpty(uploaderParam.logFilePathTmp)) {
                fileCopyFile = null;
            } else {
                File file2 = new File(uploaderParam.logFilePathTmp);
                if (!file2.exists()) {
                    file2.mkdirs();
                }
                fileCopyFile = TLogFileUtils.copyFile(file, new File(file2, file.getName()));
            }
            if (fileCopyFile != null && fileCopyFile.exists()) {
                Log.d(TAG, String.format("Copy to %s, length=%d", fileCopyFile.getAbsolutePath(), Long.valueOf(fileCopyFile.length())));
                uploadTask.filePath = fileCopyFile.getAbsolutePath();
                uploadTask.fileSize = String.valueOf(fileCopyFile.length());
            } else {
                uploadTask.filePath = str;
                uploadTask.fileSize = String.valueOf(file.length());
            }
            uploadTask.originPath = str;
            uploadTask.startTime = System.currentTimeMillis();
            this.mTask = uploadTask;
            map.put("fileSize", uploadTask.fileSize);
            TLogEventHelper.event("ut_tlog_arup_start", map);
            TLogInitializer.getInstance().gettLogMonitor().stageInfo(TLogStage.MSG_LOG_UPLOAD, uploaderParam.sessionId, String.format("[ARUP Uploader] Upload file：%s, Size: %s", uploadTask.filePath, uploadTask.fileSize));
            if (this.mUploadManager.uploadAsync(this.mTask, new TaskListenerImp(fileUploadListener), (Handler) null)) {
                return;
            }
            String value3 = ErrorCode.NET_ERROR.getValue();
            TLogEventHelper.errorEvent("ut_tlog_arup_err", value3, "[ARUP Uploader] Invoke uploadAsync failed!", map);
            TLogInitializer.getInstance().gettLogMonitor().stageInfo(TLogStage.MSG_LOG_UPLOAD, uploaderParam.sessionId, "[ARUP Uploader] Invoke uploadAsync failed!");
            if (fileUploadListener != null) {
                fileUploadListener.onError(str, value3, "[ARUP Uploader] Invoke uploadAsync failed!");
            }
        } catch (Exception e) {
            String value4 = ErrorCode.CODE_EXC.getValue();
            String str6 = "[ARUP Uploader] Exception: " + e.toString();
            TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_LOG_UPLOAD, uploaderParam.sessionId, e);
            TLogEventHelper.errorEvent("ut_tlog_arup_err", value4, str6, map);
            if (fileUploadListener != null) {
                fileUploadListener.onError(str, value4, str6);
            }
        }
    }

    @Override // com.taobao.tao.log.upload.LogUploader
    public void cancel() {
        IUploaderManager iUploaderManager;
        IUploaderTask iUploaderTask = this.mTask;
        if (iUploaderTask == null || (iUploaderManager = this.mUploadManager) == null) {
            return;
        }
        iUploaderManager.cancelAsync(iUploaderTask);
    }

    @Override // com.taobao.tao.log.upload.LogUploader
    public void setMetaInfo(Map<String, Object> map) {
        this.metaInfo = map;
    }

    @Override // com.taobao.tao.log.upload.LogUploader
    public UploaderInfo getUploadInfo() {
        UploaderInfo uploaderInfo = new UploaderInfo();
        uploaderInfo.type = TLogConstant.TOKEN_TYPE_ARUP;
        return uploaderInfo;
    }

    public static class TaskListenerImp implements ITaskListener {
        FileUploadListener listener;

        public void onProgress(IUploaderTask iUploaderTask, int i) {
        }

        public void onStart(IUploaderTask iUploaderTask) {
        }

        public TaskListenerImp(FileUploadListener fileUploadListener) {
            this.listener = fileUploadListener;
        }

        public void onWait(IUploaderTask iUploaderTask) {
            Log.d(TLogUploader.TAG, "upload onWait");
        }

        public void onResume(IUploaderTask iUploaderTask) {
            Log.d(TLogUploader.TAG, "upload onResume");
        }

        public void onPause(IUploaderTask iUploaderTask) {
            Log.d(TLogUploader.TAG, "upload onPause");
        }

        public void onSuccess(IUploaderTask iUploaderTask, ITaskResult iTaskResult) {
            HashMap map = new HashMap();
            map.put("fileName", new File(iUploaderTask.getFilePath()).getName());
            if (iUploaderTask instanceof UploadTask) {
                UploadTask uploadTask = (UploadTask) iUploaderTask;
                map.put(TLogEventConst.PARAM_UPLOAD_ID, uploadTask.sessionID);
                map.put(TLogEventConst.PARAM_TASK_ID, uploadTask.sessionID);
                map.put("fileSize", uploadTask.fileSize);
                map.put("costTime", String.valueOf(System.currentTimeMillis() - uploadTask.startTime));
                TLogEventHelper.event("ut_tlog_arup_success", map);
                FileUploadListener fileUploadListener = this.listener;
                if (fileUploadListener != null) {
                    fileUploadListener.onSucessed(uploadTask.originPath, iTaskResult.getFileUrl());
                }
            }
        }

        public void onFailure(IUploaderTask iUploaderTask, TaskError taskError) {
            File file = new File(iUploaderTask.getFilePath());
            HashMap map = new HashMap();
            map.put(TLogEventConst.PARAM_ERR_CODE, String.format("%s,%s", taskError.code, taskError.subcode));
            map.put(TLogEventConst.PARAM_ERR_MSG, taskError.info);
            map.put("fileName", file.getAbsolutePath());
            if (iUploaderTask instanceof UploadTask) {
                UploadTask uploadTask = (UploadTask) iUploaderTask;
                map.put(TLogEventConst.PARAM_UPLOAD_ID, uploadTask.sessionID);
                map.put(TLogEventConst.PARAM_TASK_ID, uploadTask.sessionID);
                if (file.exists()) {
                    map.put("fileSize", uploadTask.fileSize);
                } else {
                    map.put("fileSize", BiddingConst.ADN_ID.OTHER);
                }
                TLogEventHelper.event("ut_tlog_arup_err", map);
                String str = taskError.code + SymbolExpUtil.SYMBOL_COLON + taskError.subcode;
                TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_LOG_UPLOAD, uploadTask.sessionID, str);
                FileUploadListener fileUploadListener = this.listener;
                if (fileUploadListener != null) {
                    fileUploadListener.onError(uploadTask.originPath, str, taskError.info);
                }
            }
        }

        public void onCancel(IUploaderTask iUploaderTask) {
            HashMap map = new HashMap();
            map.put("fileName", iUploaderTask.getFilePath());
            if (iUploaderTask instanceof UploadTask) {
                UploadTask uploadTask = (UploadTask) iUploaderTask;
                map.put(TLogEventConst.PARAM_UPLOAD_ID, uploadTask.sessionID);
                map.put(TLogEventConst.PARAM_TASK_ID, uploadTask.sessionID);
                map.put("fileSize", uploadTask.fileSize);
                TLogEventHelper.event("ut_tlog_arup_cancel", map);
                TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_LOG_UPLOAD, uploadTask.sessionID, "The upload task is canceled!");
                FileUploadListener fileUploadListener = this.listener;
                if (fileUploadListener != null) {
                    fileUploadListener.onError(uploadTask.originPath, "Cancel", "The upload task is canceled!");
                }
            }
        }
    }

    public static class UploadTask implements IUploaderTask {
        public String bizType;
        public String filePath;
        public String fileType;
        public Map<String, String> metaInfo;
        public String originPath;
        public long startTime;
        public String fileSize = "";
        public String sessionID = "";

        public String getBizType() {
            return this.bizType;
        }

        public String getFilePath() {
            return this.filePath;
        }

        public String getFileType() {
            return this.fileType;
        }

        public Map<String, String> getMetaInfo() {
            return this.metaInfo;
        }
    }
}
