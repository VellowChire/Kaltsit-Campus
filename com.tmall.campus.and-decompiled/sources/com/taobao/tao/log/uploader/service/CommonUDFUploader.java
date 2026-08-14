package com.taobao.tao.log.uploader.service;

import android.content.Context;
import android.os.Environment;
import android.text.TextUtils;
import com.taobao.tao.log.TLogUtils;
import com.taobao.tao.log.statistics.ErrorCode;
import com.taobao.tao.log.utils.TLogFileManager;
import com.taobao.tao.log.utils.TLogThreadPool;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;
import p007cj.mobile.p015wm.permission.androidsupport.FileProvider;

/* JADX INFO: loaded from: classes6.dex */
public class CommonUDFUploader implements TLogFileUploader {
    public static final String BIZ_CODE = "common_file_upload";
    private static final String EXTERNAL_FOLDER = "$external/";
    private static final String INTERNAL_FOLDER = "$internal/";
    private static final String ZIP_FILE_NAME = "udf.zip";

    @Override // com.taobao.tao.log.uploader.service.TLogFileUploader
    public void onUploadDone(boolean isSuccess, String filePath) {
    }

    @Override // com.taobao.tao.log.uploader.service.TLogFileUploader
    public String getBizCode() {
        return BIZ_CODE;
    }

    @Override // com.taobao.tao.log.uploader.service.TLogFileUploader
    public void executeUploadTask(final Context context, final TLogUploadMsg uploadMsg, final TLogFileUploaderCallBack callBack) {
        TLogThreadPool.getInstance().execute(new Runnable() { // from class: com.taobao.tao.log.uploader.service.CommonUDFUploader$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                CommonUDFUploader.lambda$executeUploadTask$0(context, uploadMsg, callBack);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$executeUploadTask$0(Context context, TLogUploadMsg tLogUploadMsg, TLogFileUploaderCallBack tLogFileUploaderCallBack) {
        try {
            execute(context, tLogUploadMsg, tLogFileUploaderCallBack);
        } catch (Exception unused) {
            tLogFileUploaderCallBack.onFileUpload(null);
        }
    }

    private static void execute(Context context, TLogUploadMsg uploadMsg, TLogFileUploaderCallBack callBack) {
        Map<String, String> map;
        TLogUploadFileModel tLogUploadFileModel = new TLogUploadFileModel();
        tLogUploadFileModel.bizCode = BIZ_CODE;
        if (uploadMsg == null || (map = uploadMsg.extInfo) == null) {
            onFailedCallback(tLogUploadFileModel, callBack, ErrorCode.DATA_EMPTY, "uploadMsg is null");
            return;
        }
        tLogUploadFileModel.extraInfos = map;
        try {
            List<File> listFindFile = findFile(context, map.get(FileProvider.ATTR_PATH));
            if (listFindFile == null || listFindFile.isEmpty()) {
                onFailedCallback(tLogUploadFileModel, callBack, ErrorCode.UPLOAD_NO_FILE, "can't find files!");
                return;
            }
            tLogUploadFileModel.fileList = new ArrayList();
            File file = new File(TLogFileManager.getConfigDir(), "udf");
            if (!file.exists()) {
                file.mkdirs();
            }
            File file2 = new File(file, System.currentTimeMillis() + "_" + ZIP_FILE_NAME);
            if (TLogUtils.zipFile(listFindFile, file2) && file2.exists()) {
                tLogUploadFileModel.fileList.add(file2.getAbsolutePath());
                tLogUploadFileModel.deleteFile = true;
                callBack.onFileUpload(tLogUploadFileModel);
                return;
            }
            onFailedCallback(tLogUploadFileModel, callBack, ErrorCode.FILE_ZIP_ERROR, "failed to zip files");
        } catch (Exception e) {
            onFailedCallback(tLogUploadFileModel, callBack, ErrorCode.CODE_EXC, e.getMessage());
        }
    }

    private static void onFailedCallback(TLogUploadFileModel model, TLogFileUploaderCallBack callBack, ErrorCode errCode, String errMsg) {
        model.errCode = errCode.getValue();
        model.errInfo = errMsg;
        callBack.onFileUpload(model);
    }

    private static List<File> findFile(Context context, String pathInfo) {
        File file;
        if (TextUtils.isEmpty(pathInfo)) {
            return null;
        }
        File parentFile = context.getFilesDir().getParentFile();
        File parentFile2 = "mounted".equals(Environment.getExternalStorageState()) ? context.getExternalCacheDir().getParentFile() : null;
        ArrayList arrayList = new ArrayList();
        for (String str : pathInfo.split(SymbolExpUtil.SYMBOL_COMMA)) {
            if (str.toLowerCase().startsWith(INTERNAL_FOLDER)) {
                file = parentFile;
            } else if (str.startsWith(EXTERNAL_FOLDER) && parentFile2 != null) {
                file = parentFile2;
            }
            File file2 = new File(file, str.substring(10));
            String name = file2.getName();
            if (name.endsWith("$")) {
                List<File> listSearchFilesByRegex = TLogUtils.searchFilesByRegex(file2.getParentFile(), name.substring(0, name.length() - 1));
                if (listSearchFilesByRegex != null) {
                    arrayList.addAll(listSearchFilesByRegex);
                }
            } else if (file2.exists() && file2.length() > 0) {
                arrayList.add(file2);
            }
        }
        return arrayList;
    }
}
