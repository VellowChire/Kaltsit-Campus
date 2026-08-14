package android.taobao.windvane.extra.jsbridge;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.taobao.windvane.WindVaneSDKForTB;
import android.taobao.windvane.cache.WVCacheManager;
import android.taobao.windvane.config.WVCommonConfig;
import android.taobao.windvane.file.FileAccesser;
import android.taobao.windvane.file.FileManager;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVResult;
import android.taobao.windvane.jsbridge.api.WVCamera;
import android.taobao.windvane.jsbridge.api.WVUploadService;
import android.taobao.windvane.monitor.AppMonitorUtil;
import android.taobao.windvane.thread.WVThreadPool;
import android.taobao.windvane.util.CommonUtils;
import android.taobao.windvane.util.MimeTypeEnum;
import android.taobao.windvane.util.TaoLog;
import com.amap.api.maps.model.MyLocationStyle;
import com.uploader.export.ITaskListener;
import com.uploader.export.IUploaderTask;
import com.uploader.export.UploaderCreator;
import java.io.File;
import java.io.IOException;
import mtopsdk.mtop.upload.FileUploadBaseListener;
import mtopsdk.mtop.upload.FileUploadMgr;
import mtopsdk.mtop.upload.domain.UploadFileInfo;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class TBUploadService extends WVUploadService implements Handler.Callback {
    public int currentCount = 0;
    public WVCallBackContext mCallback;
    public Handler mHandler;
    public JSONArray multiPictureResult;

    public TBUploadService() {
        this.mHandler = null;
        this.mHandler = new Handler(Looper.getMainLooper(), this);
    }

    @Override // android.taobao.windvane.jsbridge.api.WVUploadService
    public void doUpload(final WVCamera.UploadParams uploadParams, WVCallBackContext wVCallBackContext) {
        if (uploadParams == null) {
            TaoLog.m17d("TBUploadService", "UploadParams is null.");
            wVCallBackContext.error(new WVResult());
            return;
        }
        this.mCallback = wVCallBackContext;
        try {
            AppMonitorUtil.commitOffMonitor(wVCallBackContext.getWebview().getUrl(), "TBUploadService bizCode:" + uploadParams.bizCode, uploadParams.f12v);
        } catch (Throwable unused) {
        }
        if ("2.0".equals(uploadParams.f12v)) {
            if (WindVaneSDKForTB.wvAdapter != null) {
                WindVaneSDKForTB.wvAdapter.getLoginInfo(null);
            }
            WVThreadPool.getInstance().execute(new Runnable() { // from class: android.taobao.windvane.extra.jsbridge.TBUploadService.1
                @Override // java.lang.Runnable
                public void run() {
                    TBUploadService.this.doMtopUpload(uploadParams);
                }
            });
        } else {
            WVResult wVResult = new WVResult();
            wVResult.addData("msg", "1.0 will not supported, please use 2.0");
            wVCallBackContext.error(wVResult);
        }
    }

    public final void doMtopUpload(final WVCamera.UploadParams uploadParams) {
        try {
            final File fileCreateTempFile = File.createTempFile("windvane", "." + MimeTypeEnum.JPG.getSuffix(), WVCacheManager.getInstance().getTempDir(true));
            uploadParams.tempFilePath = fileCreateTempFile.getAbsolutePath();
            if (!FileManager.copy(new File(uploadParams.filePath), fileCreateTempFile)) {
                WVResult wVResult = new WVResult();
                wVResult.addData(MyLocationStyle.ERROR_INFO, "Failed to copy file!");
                this.mCallback.error(wVResult);
                return;
            }
            final WVResult wVResult2 = new WVResult();
            try {
                UploaderCreator.get().uploadAsync(new IUploaderTask() { // from class: android.taobao.windvane.extra.jsbridge.TBUploadService.2
                }, new ITaskListener() { // from class: android.taobao.windvane.extra.jsbridge.TBUploadService.3
                }, this.mHandler);
                TaoLog.m22i("TBUploadService", "do aus upload " + uploadParams.filePath);
            } catch (Throwable th) {
                TaoLog.m25w("TBUploadService", "try aus upload error : " + th.getMessage());
                try {
                    UploadFileInfo uploadFileInfo = new UploadFileInfo();
                    uploadFileInfo.setFilePath(fileCreateTempFile.getAbsolutePath());
                    uploadFileInfo.setBizCode(uploadParams.bizCode);
                    uploadFileInfo.setPrivateData(uploadParams.extraData);
                    wVResult2.addData("identifier", uploadParams.identifier);
                    wVResult2.addData("isLastPic", String.valueOf(uploadParams.isLastPic));
                    wVResult2.addData("mutipleSelection", uploadParams.mutipleSelection);
                    FileUploadMgr.getInstance().addTask(uploadFileInfo, new FileUploadBaseListener() { // from class: android.taobao.windvane.extra.jsbridge.TBUploadService.4
                    }, uploadParams.needLogin);
                    TaoLog.m22i("TBUploadService", "do mtop upload " + uploadParams.filePath);
                } catch (Throwable th2) {
                    TaoLog.m19e("TBUploadService", "mtop sdk not exist." + th2.getMessage());
                }
            }
        } catch (IOException e) {
            TaoLog.m19e("TBUploadService", CommonUtils.getStackTrace(e));
        }
    }

    @Override // android.taobao.windvane.jsbridge.api.WVUploadService
    public void resetMultiPictureResult() {
        this.multiPictureResult = null;
        this.currentCount = 0;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:27|(1:29)|30|(9:111|31|103|32|109|33|101|34|(6:113|35|105|36|99|37))|(6:115|38|97|39|(1:41)|45)|46|68|107|69|(1:71)|75|(1:77)(3:78|(2:80|(1:(1:83)(1:84)))(4:85|(1:87)|88|(1:90))|91)|92|119) */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0166, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0167, code lost:
    
        android.taobao.windvane.util.TaoLog.m19e("TBUploadService", android.taobao.windvane.util.CommonUtils.getStackTrace(r0));
     */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0162 A[Catch: JSONException -> 0x0166, TRY_LEAVE, TryCatch #5 {JSONException -> 0x0166, blocks: (B:69:0x0151, B:71:0x0162), top: B:107:0x0151 }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0182  */
    @Override // android.os.Handler.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean handleMessage(Message message) {
        String strOptString;
        JSONArray jSONArrayOptJSONArray;
        String strOptString2;
        String strOptString3;
        String strOptString4;
        String strOptString5;
        String strOptString6;
        int i;
        String str;
        String strOptString7;
        int i2;
        String str2;
        String str3;
        String str4;
        CharSequence charSequence;
        JSONArray jSONArray;
        String str5;
        String str6;
        JSONObject jSONObject;
        switch (message.what) {
            case 2001:
                TaoLog.m17d("TBUploadService", "start upload file ...");
                this.mCallback.fireEvent("WVPhoto.Event.prepareUploadPhotoSuccess", "{}");
                return true;
            case 2002:
                if (message.obj == null) {
                    return true;
                }
                if (TaoLog.getLogStatus()) {
                    TaoLog.m17d("TBUploadService", "upload file success, retString: " + ((WVResult) message.obj).toJsonString());
                }
                String jsonString = ((WVResult) message.obj).toJsonString();
                try {
                    jSONObject = new JSONObject(jsonString);
                    jSONArrayOptJSONArray = jSONObject.optJSONArray("images");
                    try {
                        strOptString2 = jSONObject.optString("url");
                    } catch (JSONException e) {
                        e = e;
                        strOptString = null;
                        strOptString2 = null;
                        strOptString3 = strOptString2;
                        strOptString4 = strOptString3;
                        strOptString5 = strOptString4;
                        strOptString6 = strOptString5;
                        i = 0;
                        TaoLog.m19e("TBUploadService", CommonUtils.getStackTrace(e));
                        str = strOptString;
                        strOptString7 = null;
                        i2 = i;
                        str2 = strOptString2;
                        str3 = strOptString3;
                        str4 = "images";
                        charSequence = "\"isLastPic\":\"true\"";
                        jSONArray = jSONArrayOptJSONArray;
                        str5 = strOptString4;
                        str6 = strOptString5;
                        String str7 = strOptString6;
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("url", str2);
                        jSONObject2.put("resourceURL", str3);
                        jSONObject2.put("localPath", str5);
                        jSONObject2.put("tfsKey", str6);
                        jSONObject2.put("identifier", str7);
                        if (strOptString7 != null) {
                        }
                        if (jsonString.contains("\"mutipleSelection\":\"1\"")) {
                        }
                        FileAccesser.deleteFile(str);
                        return true;
                    }
                    try {
                        strOptString3 = jSONObject.optString("resourceURL");
                        try {
                            strOptString4 = jSONObject.optString("localPath");
                            try {
                                strOptString = jSONObject.optString("tempFilePath");
                                try {
                                    strOptString5 = jSONObject.optString("tfsKey");
                                    try {
                                        strOptString6 = jSONObject.optString("identifier");
                                    } catch (JSONException e2) {
                                        e = e2;
                                        strOptString6 = null;
                                    }
                                } catch (JSONException e3) {
                                    e = e3;
                                    strOptString5 = null;
                                    strOptString6 = strOptString5;
                                    i = 0;
                                    TaoLog.m19e("TBUploadService", CommonUtils.getStackTrace(e));
                                    str = strOptString;
                                    strOptString7 = null;
                                    i2 = i;
                                    str2 = strOptString2;
                                    str3 = strOptString3;
                                    str4 = "images";
                                    charSequence = "\"isLastPic\":\"true\"";
                                    jSONArray = jSONArrayOptJSONArray;
                                    str5 = strOptString4;
                                    str6 = strOptString5;
                                    String str72 = strOptString6;
                                    JSONObject jSONObject22 = new JSONObject();
                                    jSONObject22.put("url", str2);
                                    jSONObject22.put("resourceURL", str3);
                                    jSONObject22.put("localPath", str5);
                                    jSONObject22.put("tfsKey", str6);
                                    jSONObject22.put("identifier", str72);
                                    if (strOptString7 != null) {
                                    }
                                    if (jsonString.contains("\"mutipleSelection\":\"1\"")) {
                                    }
                                    FileAccesser.deleteFile(str);
                                    return true;
                                }
                            } catch (JSONException e4) {
                                e = e4;
                                strOptString = null;
                                strOptString5 = null;
                            }
                        } catch (JSONException e5) {
                            e = e5;
                            strOptString = null;
                            strOptString4 = null;
                            strOptString5 = strOptString4;
                            strOptString6 = strOptString5;
                            i = 0;
                            TaoLog.m19e("TBUploadService", CommonUtils.getStackTrace(e));
                            str = strOptString;
                            strOptString7 = null;
                            i2 = i;
                            str2 = strOptString2;
                            str3 = strOptString3;
                            str4 = "images";
                            charSequence = "\"isLastPic\":\"true\"";
                            jSONArray = jSONArrayOptJSONArray;
                            str5 = strOptString4;
                            str6 = strOptString5;
                            String str722 = strOptString6;
                            JSONObject jSONObject222 = new JSONObject();
                            jSONObject222.put("url", str2);
                            jSONObject222.put("resourceURL", str3);
                            jSONObject222.put("localPath", str5);
                            jSONObject222.put("tfsKey", str6);
                            jSONObject222.put("identifier", str722);
                            if (strOptString7 != null) {
                            }
                            if (jsonString.contains("\"mutipleSelection\":\"1\"")) {
                            }
                            FileAccesser.deleteFile(str);
                            return true;
                        }
                    } catch (JSONException e6) {
                        e = e6;
                        strOptString = null;
                        strOptString3 = null;
                        strOptString4 = strOptString3;
                        strOptString5 = strOptString4;
                        strOptString6 = strOptString5;
                        i = 0;
                        TaoLog.m19e("TBUploadService", CommonUtils.getStackTrace(e));
                        str = strOptString;
                        strOptString7 = null;
                        i2 = i;
                        str2 = strOptString2;
                        str3 = strOptString3;
                        str4 = "images";
                        charSequence = "\"isLastPic\":\"true\"";
                        jSONArray = jSONArrayOptJSONArray;
                        str5 = strOptString4;
                        str6 = strOptString5;
                        String str7222 = strOptString6;
                        JSONObject jSONObject2222 = new JSONObject();
                        jSONObject2222.put("url", str2);
                        jSONObject2222.put("resourceURL", str3);
                        jSONObject2222.put("localPath", str5);
                        jSONObject2222.put("tfsKey", str6);
                        jSONObject2222.put("identifier", str7222);
                        if (strOptString7 != null) {
                        }
                        if (jsonString.contains("\"mutipleSelection\":\"1\"")) {
                        }
                        FileAccesser.deleteFile(str);
                        return true;
                    }
                    break;
                } catch (JSONException e7) {
                    e = e7;
                    strOptString = null;
                    jSONArrayOptJSONArray = null;
                    strOptString2 = null;
                }
                try {
                    int iOptInt = jSONObject.optInt("selectSize");
                    try {
                        str4 = "images";
                        str = strOptString;
                        strOptString7 = jSONObject.has("base64Data") ? jSONObject.optString("base64Data") : null;
                        str2 = strOptString2;
                        str5 = strOptString4;
                        jSONArray = jSONArrayOptJSONArray;
                        i2 = iOptInt;
                        str3 = strOptString3;
                        str6 = strOptString5;
                        charSequence = "\"isLastPic\":\"true\"";
                    } catch (JSONException e8) {
                        e = e8;
                        i = iOptInt;
                        TaoLog.m19e("TBUploadService", CommonUtils.getStackTrace(e));
                        str = strOptString;
                        strOptString7 = null;
                        i2 = i;
                        str2 = strOptString2;
                        str3 = strOptString3;
                        str4 = "images";
                        charSequence = "\"isLastPic\":\"true\"";
                        jSONArray = jSONArrayOptJSONArray;
                        str5 = strOptString4;
                        str6 = strOptString5;
                    }
                    break;
                } catch (JSONException e9) {
                    e = e9;
                    i = 0;
                    TaoLog.m19e("TBUploadService", CommonUtils.getStackTrace(e));
                    str = strOptString;
                    strOptString7 = null;
                    i2 = i;
                    str2 = strOptString2;
                    str3 = strOptString3;
                    str4 = "images";
                    charSequence = "\"isLastPic\":\"true\"";
                    jSONArray = jSONArrayOptJSONArray;
                    str5 = strOptString4;
                    str6 = strOptString5;
                    String str72222 = strOptString6;
                    JSONObject jSONObject22222 = new JSONObject();
                    jSONObject22222.put("url", str2);
                    jSONObject22222.put("resourceURL", str3);
                    jSONObject22222.put("localPath", str5);
                    jSONObject22222.put("tfsKey", str6);
                    jSONObject22222.put("identifier", str72222);
                    if (strOptString7 != null) {
                    }
                    if (jsonString.contains("\"mutipleSelection\":\"1\"")) {
                    }
                    FileAccesser.deleteFile(str);
                    return true;
                }
                String str722222 = strOptString6;
                JSONObject jSONObject222222 = new JSONObject();
                jSONObject222222.put("url", str2);
                jSONObject222222.put("resourceURL", str3);
                jSONObject222222.put("localPath", str5);
                jSONObject222222.put("tfsKey", str6);
                jSONObject222222.put("identifier", str722222);
                if (strOptString7 != null) {
                    jSONObject222222.put("base64Data", strOptString7);
                    break;
                }
                if (jsonString.contains("\"mutipleSelection\":\"1\"")) {
                    this.mCallback.success(jSONObject222222.toString());
                } else {
                    WVCommonConfig.getInstance();
                    if (!WVCommonConfig.commonConfig.newMultiPictReturn) {
                        if (jsonString.contains(charSequence)) {
                            if (jSONArray == null) {
                                this.mCallback.success(jSONObject222222.toString());
                            } else {
                                WVResult wVResult = new WVResult();
                                wVResult.addData(str4, jSONArray);
                                this.mCallback.success(wVResult);
                            }
                        }
                    } else {
                        String str8 = str4;
                        if (this.multiPictureResult == null) {
                            this.multiPictureResult = new JSONArray();
                        }
                        this.currentCount++;
                        this.multiPictureResult.put(jSONObject222222);
                        if (this.currentCount == i2) {
                            WVResult wVResult2 = new WVResult();
                            wVResult2.addData(str8, this.multiPictureResult);
                            this.mCallback.success(wVResult2);
                            resetMultiPictureResult();
                        }
                    }
                    this.mCallback.fireEvent("WVPhoto.Event.uploadPhotoSuccess", jSONObject222222.toString());
                }
                FileAccesser.deleteFile(str);
                return true;
            case 2003:
                Object obj = message.obj;
                if (obj != null) {
                    WVResult wVResult3 = (WVResult) obj;
                    String jsonString2 = wVResult3.toJsonString();
                    try {
                        strOptString = new JSONObject(jsonString2).optString("tempFilePath");
                    } catch (JSONException e10) {
                        TaoLog.m19e("TBUploadService", CommonUtils.getStackTrace(e10));
                    }
                    if (jsonString2.contains("\"mutipleSelection\":\"1\"")) {
                        this.mCallback.fireEvent("WVPhoto.Event.uploadPhotoFailed", jsonString2);
                        WVCommonConfig.getInstance();
                        if (WVCommonConfig.commonConfig.newMultiPictReturn || jsonString2.contains("\"isLastPic\":\"true\"")) {
                            this.mCallback.error(wVResult3);
                        }
                        resetMultiPictureResult();
                    } else {
                        this.mCallback.error(wVResult3);
                    }
                    FileAccesser.deleteFile(strOptString);
                    break;
                } else {
                    this.mCallback.error();
                }
                return true;
            default:
                return false;
        }
    }
}
