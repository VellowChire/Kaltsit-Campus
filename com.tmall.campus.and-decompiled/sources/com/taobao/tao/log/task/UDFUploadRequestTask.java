package com.taobao.tao.log.task;

import android.text.TextUtils;
import com.taobao.android.tlog.protocol.model.CommandInfo;
import com.taobao.android.tlog.protocol.model.request.UserDefineUploadRequest;
import com.taobao.android.tlog.protocol.utils.RandomIdUtils;
import com.taobao.tao.log.TLogInitializer;
import com.taobao.tao.log.monitor.TLogStage;
import com.taobao.tao.log.statistics.ErrorCode;
import com.taobao.tao.log.statistics.TLogEventConst;
import com.taobao.tao.log.statistics.TLogEventHelper;
import com.taobao.tao.log.statistics.UploadFileType;
import com.taobao.tao.log.statistics.UploadReason;
import com.taobao.tao.log.statistics.UploadStage;
import com.taobao.tao.log.upload.FileUploadListener;
import com.taobao.tao.log.upload.FileUploadManager;
import com.taobao.tao.log.upload.LogFileUploadManager;
import com.taobao.tao.log.uploader.service.TLogFileUploader;
import com.taobao.tao.log.uploader.service.TLogFileUploaderCallBack;
import com.taobao.tao.log.uploader.service.TLogUploadFileModel;
import com.taobao.tao.log.uploader.service.TLogUploadMsg;
import java.io.File;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class UDFUploadRequestTask implements ICommandTask {
    private static final String UDF_BIZ_TYPE = "USER_UPLOAD";

    @Override // com.taobao.tao.log.task.ICommandTask
    public ICommandTask execute(final CommandInfo commandInfo) {
        UserDefineUploadRequest userDefineUploadRequest;
        String str;
        String str2;
        final String randomId = RandomIdUtils.getRandomId();
        commandInfo.sessionId = randomId;
        UploadFileType uploadFileType = UploadFileType.UDF;
        UploadReason uploadReason = UploadReason.SERVER_PULL;
        TLogEventHelper.uploadEvent(TLogEventConst.UT_TLOG_FILE_UPLOAD_REQ, uploadFileType, uploadReason, randomId);
        TLogInitializer.getInstance().gettLogMonitor().stageInfo(TLogStage.MSG_HANDLE, randomId, "[UDF] Receive Server Request......");
        try {
            userDefineUploadRequest = new UserDefineUploadRequest();
            userDefineUploadRequest.parse(commandInfo.data, commandInfo);
            str = userDefineUploadRequest.bizType;
            str2 = userDefineUploadRequest.bizCode;
        } catch (Exception e) {
            String value = ErrorCode.CODE_EXC.getValue();
            String str3 = "[UDF] Exception: " + e.getMessage();
            UDFUploadReplyTask.executeFailure(commandInfo, value, str3);
            TLogEventHelper.uploadFailEvent(UploadFileType.UDF, UploadReason.SERVER_PULL, UploadStage.STAGE_REQ, value, str3, randomId);
            TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_HANDLE, randomId, e);
        }
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str) && UDF_BIZ_TYPE.equals(str)) {
            final TLogFileUploader tLogFileUploader = TLogInitializer.getInstance().fileUploaderMap.get(str2);
            if (tLogFileUploader != null && str2.equals(tLogFileUploader.getBizCode())) {
                TLogInitializer.getInstance().gettLogMonitor().stageInfo(TLogStage.MSG_HANDLE, randomId, "[UDF] Execute upload task for: " + str2);
                TLogUploadMsg tLogUploadMsg = new TLogUploadMsg();
                tLogUploadMsg.extInfo = userDefineUploadRequest.extraInfo;
                tLogFileUploader.executeUploadTask(TLogInitializer.getInstance().getContext(), tLogUploadMsg, new TLogFileUploaderCallBack() { // from class: com.taobao.tao.log.task.UDFUploadRequestTask.1
                    @Override // com.taobao.tao.log.uploader.service.TLogFileUploaderCallBack
                    public Boolean onFileUpload(TLogUploadFileModel model) {
                        String str4;
                        List<String> list;
                        if (model == null || TextUtils.isEmpty(model.bizCode) || (list = model.fileList) == null || list.isEmpty()) {
                            String value2 = ErrorCode.DATA_EMPTY.getValue();
                            if (model == null) {
                                str4 = "[UDF] Upload file list is empty";
                            } else {
                                value2 = model.errCode;
                                str4 = model.errInfo;
                            }
                            String str5 = value2;
                            UDFUploadReplyTask.executeFailure(commandInfo, str5, str4);
                            TLogEventHelper.uploadFailEvent(UploadFileType.UDF, UploadReason.SERVER_PULL, UploadStage.STAGE_REQ, str5, str4, randomId);
                            TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_HANDLE, randomId, str4);
                            return Boolean.FALSE;
                        }
                        return fileUpload(model);
                    }

                    private Boolean fileUpload(final TLogUploadFileModel model) {
                        TLogInitializer.getInstance().gettLogMonitor().stageInfo(TLogStage.MSG_LOG_UPLOAD, randomId, "[UDF] Perpare to upload file!");
                        FileUploadManager.uploadFileByPath(randomId, UploadReason.SERVER_PULL, model.fileList, UploadFileType.UDF, UDFUploadRequestTask.UDF_BIZ_TYPE, model.bizCode, model.extraInfos, new FileUploadListener() { // from class: com.taobao.tao.log.task.UDFUploadRequestTask.1.1
                            @Override // com.taobao.tao.log.upload.FileUploadListener
                            public void onError(String originalFilePath, String errCode, String errMsg) {
                                String str4 = String.format("[UDF] File upload filed! errCode：%s, errMsg: %s, file:%s", errCode, errMsg, originalFilePath);
                                UDFUploadReplyTask.executeFailure(commandInfo, errCode, errMsg);
                                TLogEventHelper.uploadEvent(TLogEventConst.UT_TLOG_FILE_UPLOAD_ONE_ERROR, UploadFileType.UDF, UploadReason.SERVER_PULL, randomId);
                                TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_HANDLE, randomId, str4);
                                tLogFileUploader.onUploadDone(false, originalFilePath);
                                if (ErrorCode.TOKEN_REFUSE_ERROR.getValue().equals(errCode) || ErrorCode.TOKEN_REPLY_ERROR.getValue().equals(errCode)) {
                                    deleteFile();
                                }
                            }

                            @Override // com.taobao.tao.log.upload.FileUploadListener
                            public void onSucessed(String originalFilePath, String urlLocation) {
                                if (LogFileUploadManager.ALL_DONE.equals(originalFilePath)) {
                                    deleteFile();
                                    return;
                                }
                                UDFUploadReplyTask.executeSuccess(commandInfo);
                                TLogEventHelper.uploadEvent(TLogEventConst.UT_TLOG_FILE_UPLOAD_ONE_SUCCESS, UploadFileType.UDF, UploadReason.SERVER_PULL, randomId);
                                TLogInitializer.getInstance().gettLogMonitor().stageInfo(TLogStage.MSG_HANDLE, randomId, "[UDF]File upload successfully: " + originalFilePath);
                                tLogFileUploader.onUploadDone(true, originalFilePath);
                            }

                            public void deleteFile() {
                                TLogUploadFileModel tLogUploadFileModel = model;
                                if (tLogUploadFileModel.deleteFile) {
                                    Iterator<String> it = tLogUploadFileModel.fileList.iterator();
                                    while (it.hasNext()) {
                                        File file = new File(it.next());
                                        if (file.exists()) {
                                            file.delete();
                                        }
                                    }
                                }
                            }
                        });
                        return Boolean.TRUE;
                    }
                });
                return null;
            }
            String value2 = ErrorCode.NOT_IMPLEMENTED.getValue();
            String str4 = "[UDF] No Uploader for: " + str2;
            UDFUploadReplyTask.executeFailure(commandInfo, value2, str4);
            TLogEventHelper.uploadFailEvent(uploadFileType, uploadReason, UploadStage.STAGE_REQ, value2, str4, randomId);
            TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_HANDLE, randomId, str4);
            return null;
        }
        String value3 = ErrorCode.BIZ_ERROR.getValue();
        String str5 = String.format("[UDF] The bizType:%s, bizCode:%s is invalid", str, str2);
        UDFUploadReplyTask.executeFailure(commandInfo, value3, str5);
        TLogEventHelper.uploadFailEvent(uploadFileType, uploadReason, UploadStage.STAGE_REQ, value3, str5, randomId);
        TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_HANDLE, randomId, str5);
        return null;
    }
}
