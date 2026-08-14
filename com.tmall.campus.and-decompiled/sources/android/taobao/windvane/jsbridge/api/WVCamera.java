package android.taobao.windvane.jsbridge.api;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.hardware.Camera;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.provider.MediaStore;
import android.taobao.windvane.cache.WVCacheManager;
import android.taobao.windvane.cache.WVFileInfo;
import android.taobao.windvane.config.GlobalConfig;
import android.taobao.windvane.config.WVCommonConfig;
import android.taobao.windvane.config.WVCommonConfigData;
import android.taobao.windvane.file.FileAccesser;
import android.taobao.windvane.file.FileManager;
import android.taobao.windvane.file.WVFileUtils;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVDeniedRunnable;
import android.taobao.windvane.jsbridge.WVResult;
import android.taobao.windvane.jsbridge.utils.WVUtils;
import android.taobao.windvane.monitor.AppMonitorUtil;
import android.taobao.windvane.runtimepermission.PermissionProposer;
import android.taobao.windvane.util.CommonUtils;
import android.taobao.windvane.util.DigestUtils;
import android.taobao.windvane.util.EnvUtil;
import android.taobao.windvane.util.ImageTool;
import android.taobao.windvane.util.TaoLog;
import android.taobao.windvane.view.PopupWindowController;
import android.taobao.windvane.webview.IWVWebView;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.luck.picture.lib.permissions.PermissionConfig;
import com.taobao.accs.common.Constants;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import io.noties.markwon.image.file.FileSchemeHandler;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;
import p007cj.mobile.p015wm.permission.androidsupport.FileProvider;

/* JADX INFO: loaded from: classes.dex */
public class WVCamera extends WVApiPlugin {
    public static int maxLength = 1024;
    public static String uploadServiceClass;
    public UploadParams mParams;
    public PopupWindowController mPopupController;
    public WVUploadService uploadService;
    public WVCallBackContext mCallback = null;
    public String mLocalPath = null;
    public long lastAccess = 0;
    public boolean useCN = false;
    public String[] mPopupMenuTags = {"拍照", "从相册选择"};
    public View.OnClickListener popupClickListener = new View.OnClickListener() { // from class: android.taobao.windvane.jsbridge.api.WVCamera.5
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            WVCamera.this.mPopupController.hide(true);
            WVResult wVResult = new WVResult();
            if (WVCamera.this.mPopupMenuTags[0].equals(view.getTag())) {
                WVCamera.this.openCamara();
                return;
            }
            if (WVCamera.this.mPopupMenuTags[1].equals(view.getTag())) {
                WVCamera.this.chosePhoto();
                return;
            }
            wVResult.addData("msg", "CANCELED_BY_USER");
            TaoLog.m25w("WVCamera", "take photo cancel, and callback.");
            if (WVCamera.this.mCallback != null) {
                WVCamera.this.mCallback.error(wVResult);
            }
        }
    };

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, final String str2, final WVCallBackContext wVCallBackContext) {
        if ("takePhoto".equals(str)) {
            try {
                if (!WVCommonConfig.commonConfig.fixCameraPermission) {
                    requestCameraPermission(new Runnable() { // from class: android.taobao.windvane.jsbridge.api.WVCamera.1
                        @Override // java.lang.Runnable
                        public void run() {
                            ((WVApiPlugin) WVCamera.this).isAlive = true;
                            WVCamera.this.takePhoto(wVCallBackContext, str2);
                        }
                    }, new WVDeniedRunnable(wVCallBackContext, "NO_PERMISSION"));
                } else {
                    this.isAlive = true;
                    initTakePhoto(wVCallBackContext, str2);
                    if (this.mParams.reducePermission) {
                        takePhoto(wVCallBackContext, str2);
                    } else {
                        requestCameraPermission(new Runnable() { // from class: android.taobao.windvane.jsbridge.api.WVCamera.2
                            @Override // java.lang.Runnable
                            public void run() {
                                ((WVApiPlugin) WVCamera.this).isAlive = true;
                                WVCamera.this.takePhoto(wVCallBackContext, str2);
                            }
                        }, new WVDeniedRunnable(wVCallBackContext, "NO_PERMISSION"));
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        } else {
            if (!"confirmUploadPhoto".equals(str)) {
                return false;
            }
            confirmUploadPhoto(wVCallBackContext, str2);
        }
        return true;
    }

    public synchronized void takePhoto(WVCallBackContext wVCallBackContext, String str) {
        View viewPeekDecorView;
        try {
            if (!WVCommonConfig.commonConfig.fixCameraPermission) {
                initTakePhoto(wVCallBackContext, str);
            }
            Context context = this.mContext;
            if ((context instanceof Activity) && (viewPeekDecorView = ((Activity) context).getWindow().peekDecorView()) != null) {
                ((InputMethodManager) this.mContext.getSystemService("input_method")).hideSoftInputFromWindow(viewPeekDecorView.getWindowToken(), 0);
            }
            if ("camera".equals(this.mParams.mode)) {
                openCamara();
            } else if ("photo".equals(this.mParams.mode)) {
                chosePhoto();
            } else {
                try {
                    if (!EnvUtil.isCN() && !this.useCN) {
                        String[] strArr = this.mPopupMenuTags;
                        strArr[0] = "Take pictures";
                        strArr[1] = "Select from album";
                    }
                    if (this.mPopupController == null) {
                        this.mPopupController = new PopupWindowController(this.mContext, this.mWebView.getView(), this.mPopupMenuTags, this.popupClickListener);
                    }
                    this.mPopupController.show();
                } catch (Exception e) {
                    TaoLog.m25w("WVCamera", e.getMessage());
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void openCamara() {
        if (!this.mParams.reducePermission || !WVCommonConfig.commonConfig.fixCameraPermission) {
            openCamaraInternal();
        } else {
            requestCameraPermission(new Runnable() { // from class: android.taobao.windvane.jsbridge.api.WVCamera.3
                @Override // java.lang.Runnable
                public void run() {
                    WVCamera.this.openCamaraInternal();
                }
            }, new WVDeniedRunnable(this.mCallback, "NO_PERMISSION"));
        }
    }

    public final void openCamaraInternal() {
        if (!isHasCamaraPermission()) {
            if (this.mCallback != null) {
                WVResult wVResult = new WVResult();
                wVResult.addData("msg", "NO_PERMISSION");
                this.mCallback.error(wVResult);
                return;
            }
            return;
        }
        TaoLog.m17d("WVCamera", "start to open system camera.");
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        this.mParams.localUrl = "//127.0.0.1/wvcache/photo.jpg?_wvcrc=1&t=" + System.currentTimeMillis();
        String cacheDir = WVCacheManager.getInstance().getCacheDir(true);
        if (cacheDir == null) {
            if (this.mCallback != null) {
                WVResult wVResult2 = new WVResult();
                wVResult2.addData("msg", "NO_CACHEDIR");
                wVResult2.setResult("CAMERA_OPEN_ERROR");
                this.mCallback.error(wVResult2);
                return;
            }
            return;
        }
        File file = new File(cacheDir);
        if (!file.exists()) {
            file.mkdirs();
        }
        this.mLocalPath = cacheDir + File.separator + DigestUtils.md5ToHex(this.mParams.localUrl);
        Uri fileUri = WVFileUtils.getFileUri(this.mContext, new File(this.mLocalPath));
        if (fileUri == null) {
            WVResult wVResult3 = new WVResult();
            wVResult3.addData("msg", "image uri is null,check provider auth");
            wVResult3.setResult("CAMERA_OPEN_ERROR");
            WVCallBackContext wVCallBackContext = this.mCallback;
            if (wVCallBackContext != null) {
                wVCallBackContext.error(wVResult3);
                return;
            }
            return;
        }
        intent.putExtra("output", fileUri);
        intent.putExtra("from", this.mWebView.hashCode());
        Context context = this.mContext;
        if (context instanceof Activity) {
            try {
                ((Activity) context).startActivityForResult(intent, 4001);
            } catch (ActivityNotFoundException e) {
                TaoLog.m19e("WVCamera", "activity not found " + CommonUtils.getStackTrace(e));
            }
        }
        Intent intent2 = new Intent("WVCameraFilter");
        intent2.putExtra("from-webview-id", this.mWebView.hashCode());
        LocalBroadcastManager.getInstance(GlobalConfig.context).sendBroadcast(intent2);
    }

    public final boolean isHasCamaraPermission() {
        try {
            Camera.open().release();
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public final void chosePhoto() {
        String[] strArr;
        if (this.mParams.reducePermission) {
            WVCommonConfigData wVCommonConfigData = WVCommonConfig.commonConfig;
            if (wVCommonConfigData.fixCameraPermission) {
                if (wVCommonConfigData.enableAndroid14Adaptation && Build.VERSION.SDK_INT >= 34) {
                    TaoLog.m19e("WVCamera", "don't request any permission above android 14.");
                    chosePhotoInternal();
                    return;
                } else {
                    if (Build.VERSION.SDK_INT >= 33) {
                        strArr = new String[]{PermissionConfig.READ_MEDIA_IMAGES, PermissionConfig.READ_MEDIA_VIDEO};
                    } else {
                        strArr = new String[]{"android.permission.READ_EXTERNAL_STORAGE"};
                    }
                    PermissionProposer.buildPermissionTask(this.mContext, strArr).setTaskOnPermissionGranted(new Runnable() { // from class: android.taobao.windvane.jsbridge.api.WVCamera.4
                        @Override // java.lang.Runnable
                        public void run() {
                            WVCamera.this.chosePhotoInternal();
                        }
                    }).setTaskOnPermissionDenied(new WVDeniedRunnable(this.mCallback, "NO_PERMISSION")).execute();
                    return;
                }
            }
        }
        chosePhotoInternal();
    }

    public final void chosePhotoInternal() {
        Intent intent;
        int i;
        IWVWebView iWVWebView;
        WVCommonConfigData wVCommonConfigData = WVCommonConfig.commonConfig;
        if (wVCommonConfigData.enableFixTakePhotoApi && (iWVWebView = this.mWebView) != null && this.mParams != null) {
            String url = iWVWebView.getUrl();
            UploadParams uploadParams = this.mParams;
            reportJSAPIParams("takePhoto", url, uploadParams.mutipleSelection, uploadParams.mode);
        }
        TaoLog.m17d("WVCamera", "start to pick photo from system album.");
        if ("1".equals(this.mParams.mutipleSelection)) {
            if (wVCommonConfigData.enableCloseMultiPhoto) {
                WVResult wVResult = new WVResult();
                wVResult.addData("msg", "mutipleSelection is disabled.");
                WVCallBackContext wVCallBackContext = this.mCallback;
                if (wVCallBackContext != null) {
                    wVCallBackContext.error(wVResult);
                    return;
                }
                return;
            }
            if (!this.mContext.getPackageName().equals("com.taobao.taobao")) {
                WVResult wVResult2 = new WVResult();
                wVResult2.addData("msg", "mutipleSelection only support in taobao!");
                WVCallBackContext wVCallBackContext2 = this.mCallback;
                if (wVCallBackContext2 != null) {
                    wVCallBackContext2.error(wVResult2);
                    return;
                }
                return;
            }
            intent = new Intent();
            intent.setAction("android.intent.action.VIEW");
            intent.setPackage(this.mContext.getPackageName());
            intent.setData(Uri.parse("taobao://go/ImgFileListActivity"));
            intent.putExtra("maxSelect", this.mParams.maxSelect);
            i = 4003;
        } else {
            intent = new Intent("android.intent.action.PICK", MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
            i = 4002;
        }
        Context context = this.mContext;
        if (context instanceof Activity) {
            try {
                ((Activity) context).startActivityForResult(intent, i);
                Intent intent2 = new Intent("WVCameraFilter");
                intent2.putExtra("from-webview-id", this.mWebView.hashCode());
                LocalBroadcastManager.getInstance(GlobalConfig.context).sendBroadcast(intent2);
            } catch (Throwable th) {
                th.printStackTrace();
                WVResult wVResult3 = new WVResult();
                wVResult3.setResult("ERROR_STARTACTIVITY");
                wVResult3.addData("msg", "ERROR_STARTACTIVITY");
                WVCallBackContext wVCallBackContext3 = this.mCallback;
                if (wVCallBackContext3 != null) {
                    wVCallBackContext3.error(wVResult3);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x01d0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0186 A[Catch: all -> 0x0184, TRY_LEAVE, TryCatch #1 {all -> 0x0184, blocks: (B:53:0x0173, B:55:0x0179, B:58:0x0186), top: B:96:0x0173 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0279  */
    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onActivityResult(int i, int i2, Intent intent) throws Throwable {
        Cursor cursorQuery;
        if (TaoLog.getLogStatus()) {
            TaoLog.m19e("WVCamera", "takePhoto callback, requestCode: " + i + ";resultCode: " + i2);
        }
        WVResult wVResult = new WVResult();
        boolean z = false;
        switch (i) {
            case 4001:
                if (i2 == -1) {
                    String str = this.mLocalPath;
                    zoomPicAndCallback(str, str, this.mParams);
                    return;
                }
                TaoLog.m25w("WVCamera", "call takePhoto fail. resultCode: " + i2);
                wVResult.addData("msg", "CANCELED_BY_USER");
                WVCallBackContext wVCallBackContext = this.mCallback;
                if (wVCallBackContext != null) {
                    wVCallBackContext.error(wVResult);
                    return;
                }
                return;
            case 4002:
                if (i2 == -1 && intent != null) {
                    Uri data = intent.getData();
                    String string = null;
                    if (data != null) {
                        if (FileSchemeHandler.SCHEME.equalsIgnoreCase(data.getScheme())) {
                            string = data.getPath();
                        } else {
                            String[] strArr = {"_data"};
                            try {
                                cursorQuery = this.mContext.getContentResolver().query(data, strArr, null, null, null);
                            } catch (Throwable th) {
                                th = th;
                                cursorQuery = null;
                            }
                            if (cursorQuery != null) {
                                try {
                                    if (cursorQuery.moveToFirst()) {
                                        string = cursorQuery.getString(cursorQuery.getColumnIndex(strArr[0]));
                                    } else {
                                        TaoLog.m19e("WVCamera", "pick photo fail, Cursor is empty, imageUri: " + data.toString());
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    try {
                                        TaoLog.m19e("WVCamera", "query fail:" + CommonUtils.getStackTrace(th));
                                        if (cursorQuery != null) {
                                        }
                                        if (WVCommonConfig.commonConfig.enableFixTakePhotoApi) {
                                        }
                                        if (!FileAccesser.exists(string)) {
                                        }
                                    } catch (Throwable th3) {
                                        if (cursorQuery != null) {
                                            cursorQuery.close();
                                        }
                                        throw th3;
                                    }
                                }
                                if (cursorQuery != null) {
                                    cursorQuery.close();
                                }
                            }
                        }
                        break;
                    }
                    if (WVCommonConfig.commonConfig.enableFixTakePhotoApi) {
                        try {
                            new FileInputStream(string);
                            z = true;
                        } catch (Exception unused) {
                        }
                        TaoLog.m19e("WVCamera", "hasFileAccessPermission = " + z);
                        if (!z) {
                            try {
                                TaoLog.m19e("WVCamera", "开始copy图片文件...");
                                String str2 = WVCacheManager.getInstance().getCacheDir(true) + File.separator + System.currentTimeMillis() + "-copy";
                                FileManager.copyFile(this.mContext.getContentResolver().openInputStream(data), new File(str2));
                                string = str2;
                            } catch (Exception unused2) {
                                TaoLog.m19e("WVCamera", "图片拷贝失败，回滚图片路径");
                            }
                        }
                    }
                    if (!FileAccesser.exists(string)) {
                        UploadParams uploadParams = new UploadParams(this.mParams);
                        uploadParams.localUrl = "//127.0.0.1/wvcache/photo.jpg?_wvcrc=1&t=" + System.currentTimeMillis();
                        zoomPicAndCallback(string, WVCacheManager.getInstance().getCacheDir(true) + File.separator + DigestUtils.md5ToHex(uploadParams.localUrl), uploadParams);
                        return;
                    }
                    TaoLog.m19e("WVCamera", "pick photo fail, picture not exist, picturePath: " + string);
                    return;
                }
                TaoLog.m19e("WVCamera", "call pick photo fail. resultCode: " + i2);
                wVResult.addData("msg", "CANCELED_BY_USER");
                WVCallBackContext wVCallBackContext2 = this.mCallback;
                if (wVCallBackContext2 != null) {
                    wVCallBackContext2.error(wVResult);
                    return;
                }
                return;
            case 4003:
                if (intent == null || intent.getExtras() == null || intent.getExtras().get("fileList") == null) {
                    wVResult.addData("msg", "CANCELED_BY_USER");
                    WVCallBackContext wVCallBackContext3 = this.mCallback;
                    if (wVCallBackContext3 != null) {
                        wVCallBackContext3.error(wVResult);
                        return;
                    }
                    return;
                }
                ArrayList arrayList = (ArrayList) intent.getExtras().get("fileList");
                int size = arrayList.size();
                if (size == 0) {
                    wVResult.addData("msg", "CANCELED_BY_USER");
                    WVCallBackContext wVCallBackContext4 = this.mCallback;
                    if (wVCallBackContext4 != null) {
                        wVCallBackContext4.error(wVResult);
                        return;
                    }
                    return;
                }
                WVUploadService wVUploadService = this.uploadService;
                if (wVUploadService != null) {
                    wVUploadService.resetMultiPictureResult();
                }
                JSONArray jSONArray = new JSONArray();
                for (int i3 = 0; i3 < size; i3++) {
                    String str3 = (String) arrayList.get(i3);
                    if (FileAccesser.exists(str3)) {
                        UploadParams uploadParams2 = new UploadParams(this.mParams);
                        uploadParams2.localUrl = "//127.0.0.1/wvcache/photo.jpg?_wvcrc=1&t=" + System.currentTimeMillis();
                        String str4 = WVCacheManager.getInstance().getCacheDir(true) + File.separator + DigestUtils.md5ToHex(uploadParams2.localUrl);
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("url", uploadParams2.localUrl);
                            jSONObject.put("localPath", str4);
                            jSONObject.put("identifier", uploadParams2.identifier);
                            jSONArray.put(jSONObject);
                            TaoLog.m17d("WVCamera", "url:" + uploadParams2.localUrl + " localPath:" + str4);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        if (i3 == size - 1) {
                            uploadParams2.images = jSONArray;
                        } else {
                            uploadParams2.isLastPic = false;
                        }
                        uploadParams2.selectSize = size;
                        zoomPicAndCallback(str3, str4, uploadParams2);
                    } else {
                        TaoLog.m19e("WVCamera", "pick photo fail, picture not exist, picturePath: " + str3);
                    }
                    break;
                }
                return;
            default:
                return;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0105 A[Catch: all -> 0x003c, TryCatch #2 {all -> 0x003c, blocks: (B:3:0x0006, B:5:0x000c, B:46:0x00e4, B:20:0x003f, B:22:0x0045, B:24:0x0050, B:25:0x0053, B:28:0x0060, B:30:0x0082, B:32:0x0086, B:34:0x008c, B:36:0x009f, B:48:0x00f1, B:50:0x0105, B:51:0x0108), top: B:63:0x0006 }] */
    @SuppressLint({"NewApi"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zoomPicAndCallback(String str, final String str2, final UploadParams uploadParams) throws Throwable {
        WVCallBackContext wVCallBackContext;
        final Bitmap bitmapRotate;
        Bitmap bitmap = null;
        try {
            try {
                if (this.mParams.needZoom) {
                    int rotationDegree = ImageTool.readRotationDegree(str);
                    Bitmap zoomImage = ImageTool.readZoomImage(str, maxLength);
                    try {
                        if (zoomImage == null) {
                            TaoLog.m19e("WVCamera", "bm == null, fail");
                            if (zoomImage == null || zoomImage.isRecycled()) {
                                return;
                            }
                            zoomImage.recycle();
                            return;
                        }
                        bitmapRotate = ImageTool.rotate(ImageTool.zoomBitmap(zoomImage, maxLength), rotationDegree);
                    } catch (Exception unused) {
                        bitmap = zoomImage;
                        WVResult wVResult = new WVResult();
                        wVResult.addData("reason", "write photo io error.");
                        wVResult.setResult("WRITE_PHOTO_ERROR");
                        wVCallBackContext = this.mCallback;
                        if (wVCallBackContext != null) {
                            wVCallBackContext.error(wVResult);
                        }
                        TaoLog.m19e("WVCamera", "write photo io error.");
                        if (bitmap != null || bitmap.isRecycled()) {
                        }
                        bitmap.recycle();
                        return;
                    } catch (Throwable th) {
                        th = th;
                        bitmap = zoomImage;
                        if (bitmap != null && !bitmap.isRecycled()) {
                            bitmap.recycle();
                        }
                        throw th;
                    }
                } else {
                    if (!str2.equals(str)) {
                        File file = new File(str2);
                        if (!file.exists()) {
                            file.createNewFile();
                        }
                        File file2 = new File(str);
                        if (!file2.exists()) {
                            WVResult wVResult2 = new WVResult();
                            wVResult2.addData("msg", "Failed to read file : " + str);
                            wVResult2.setResult("READ_FILE_ERROR");
                            WVCallBackContext wVCallBackContext2 = this.mCallback;
                            if (wVCallBackContext2 != null) {
                                wVCallBackContext2.error(wVResult2);
                                return;
                            }
                            return;
                        }
                        if (!FileManager.copy(file2, file)) {
                            WVResult wVResult3 = new WVResult();
                            wVResult3.addData("msg", "Failed to copy file!");
                            wVResult3.setResult("COPY_FILE_ERROR");
                            WVCallBackContext wVCallBackContext3 = this.mCallback;
                            if (wVCallBackContext3 != null) {
                                wVCallBackContext3.error(wVResult3);
                                return;
                            }
                            return;
                        }
                    }
                    bitmapRotate = null;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception unused2) {
        }
        try {
            final WVFileInfo wVFileInfo = new WVFileInfo();
            wVFileInfo.fileName = DigestUtils.md5ToHex(uploadParams.localUrl);
            wVFileInfo.mimeType = "image/jpeg";
            wVFileInfo.expireTime = System.currentTimeMillis() + 2592000000L;
            if (TaoLog.getLogStatus()) {
                TaoLog.m17d("WVCamera", "write pic to file, name: " + wVFileInfo.fileName);
            }
            AsyncTask.execute(new Runnable() { // from class: android.taobao.windvane.jsbridge.api.WVCamera.6
                @Override // java.lang.Runnable
                public void run() throws Throwable {
                    FileOutputStream fileOutputStream;
                    Throwable th3;
                    WVResult wVResult4 = new WVResult();
                    if (bitmapRotate != null) {
                        WVCacheManager.getInstance().writeToFile(wVFileInfo, new byte[]{0});
                        FileOutputStream fileOutputStream2 = null;
                        try {
                            try {
                                fileOutputStream = new FileOutputStream(new File(WVCacheManager.getInstance().getCacheDir(true), wVFileInfo.fileName));
                            } catch (Throwable th4) {
                                fileOutputStream = null;
                                th3 = th4;
                            }
                        } catch (Exception unused3) {
                        }
                        try {
                            bitmapRotate.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                            Bitmap bitmap2 = bitmapRotate;
                            if (bitmap2 != null && !bitmap2.isRecycled()) {
                                bitmapRotate.recycle();
                            }
                            try {
                                fileOutputStream.close();
                            } catch (Exception unused4) {
                            }
                        } catch (Exception unused5) {
                            fileOutputStream2 = fileOutputStream;
                            TaoLog.m19e("WVCamera", "fail to create bitmap file");
                            wVResult4.addData("msg", "fail to create bitmap file");
                            wVResult4.setResult("CREATE_BITMAP_ERROR");
                            if (WVCamera.this.mCallback != null) {
                                WVCamera.this.mCallback.error(wVResult4);
                            }
                            Bitmap bitmap3 = bitmapRotate;
                            if (bitmap3 != null && !bitmap3.isRecycled()) {
                                bitmapRotate.recycle();
                            }
                            if (fileOutputStream2 != null) {
                                try {
                                    fileOutputStream2.close();
                                    return;
                                } catch (Exception unused6) {
                                    return;
                                }
                            }
                            return;
                        } catch (Throwable th5) {
                            th3 = th5;
                            Bitmap bitmap4 = bitmapRotate;
                            if (bitmap4 != null && !bitmap4.isRecycled()) {
                                bitmapRotate.recycle();
                            }
                            if (fileOutputStream != null) {
                                try {
                                    fileOutputStream.close();
                                } catch (Exception unused7) {
                                }
                            }
                            throw th3;
                        }
                    }
                    WVCamera.this.takePhotoSuccess(str2, uploadParams);
                    wVResult4.setSuccess();
                    wVResult4.addData("url", uploadParams.localUrl);
                    wVResult4.addData("localPath", str2);
                    TaoLog.m17d("WVCamera", "url:" + uploadParams.localUrl + " localPath:" + str2);
                    WVCamera.this.mCallback.fireEvent("WVPhoto.Event.takePhotoSuccess", wVResult4.toJsonString());
                }
            });
        } catch (Exception unused3) {
            bitmap = bitmapRotate;
            WVResult wVResult4 = new WVResult();
            wVResult4.addData("reason", "write photo io error.");
            wVResult4.setResult("WRITE_PHOTO_ERROR");
            wVCallBackContext = this.mCallback;
            if (wVCallBackContext != null) {
            }
            TaoLog.m19e("WVCamera", "write photo io error.");
            if (bitmap != null) {
            }
        } catch (Throwable th3) {
            th = th3;
            bitmap = bitmapRotate;
            if (bitmap != null) {
                bitmap.recycle();
            }
            throw th;
        }
    }

    public synchronized void confirmUploadPhoto(WVCallBackContext wVCallBackContext, String str) {
        try {
            this.mCallback = wVCallBackContext;
            UploadParams uploadParams = new UploadParams();
            try {
                JSONObject jSONObject = new JSONObject(str);
                String string = jSONObject.getString(FileProvider.ATTR_PATH);
                uploadParams.identifier = jSONObject.optString("identifier");
                uploadParams.f12v = jSONObject.optString("v");
                uploadParams.bizCode = jSONObject.optString("bizCode");
                uploadParams.extraInfo = jSONObject.optJSONObject(MediationConstant.KEY_EXTRA_INFO);
                String cacheDir = WVCacheManager.getInstance().getCacheDir(true);
                if (string != null && cacheDir != null && string.startsWith(cacheDir)) {
                    uploadParams.filePath = string;
                    upload(uploadParams);
                } else {
                    wVCallBackContext.error(new WVResult("HY_PARAM_ERR"));
                }
            } catch (Exception e) {
                TaoLog.m19e("WVCamera", "confirmUploadPhoto fail, params: " + str);
                WVResult wVResult = new WVResult();
                wVResult.setResult("HY_PARAM_ERR");
                wVResult.addData("msg", "PARAM_ERROR :" + e.getMessage());
                wVCallBackContext.error(wVResult);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void takePhotoSuccess(String str, UploadParams uploadParams) {
        Bitmap zoomImage;
        Bitmap zoomImage2;
        if (uploadParams.type == 1) {
            String cacheDir = WVCacheManager.getInstance().getCacheDir(true);
            if (str != null && cacheDir != null && str.startsWith(cacheDir)) {
                uploadParams.filePath = str;
                upload(uploadParams);
                return;
            }
            WVResult wVResult = new WVResult();
            wVResult.setResult("PIC_PATH_ERROR");
            wVResult.addData("msg", "PIC_PATH_ERROR");
            WVCallBackContext wVCallBackContext = this.mCallback;
            if (wVCallBackContext != null) {
                wVCallBackContext.error(wVResult);
                return;
            }
            return;
        }
        WVResult wVResult2 = new WVResult();
        wVResult2.setSuccess();
        if ("1".equals(uploadParams.mutipleSelection)) {
            if (!uploadParams.isLastPic) {
                return;
            }
            JSONArray jSONArray = uploadParams.images;
            if (jSONArray == null) {
                wVResult2.addData("url", uploadParams.localUrl);
                wVResult2.addData("localPath", str);
                if (uploadParams.needBase64 && (zoomImage2 = ImageTool.readZoomImage(str, 1024)) != null) {
                    wVResult2.addData("base64Data", WVUtils.bitmapToBase64(zoomImage2));
                }
            } else {
                wVResult2.addData("images", jSONArray);
            }
            this.mCallback.success(wVResult2);
        } else {
            wVResult2.addData("url", uploadParams.localUrl);
            wVResult2.addData("localPath", str);
            if (uploadParams.needBase64 && (zoomImage = ImageTool.readZoomImage(str, 1024)) != null) {
                wVResult2.addData("base64Data", WVUtils.bitmapToBase64(zoomImage));
            }
            TaoLog.m17d("WVCamera", "url:" + uploadParams.localUrl + " localPath:" + str);
            this.mCallback.success(wVResult2);
        }
        if (TaoLog.getLogStatus()) {
            TaoLog.m17d("WVCamera", "pic not upload and call success, retString: " + wVResult2.toJsonString());
        }
    }

    public class UploadParams {
        public String bizCode;
        public String extraData;
        public JSONObject extraInfo;
        public String filePath;
        public String identifier;
        public JSONArray images;
        public boolean isLastPic;
        public String localUrl;
        public int maxSelect;
        public String mode;
        public String mutipleSelection;
        public boolean needBase64;
        public boolean needLogin;
        public boolean needZoom;
        public boolean reducePermission;
        public int selectSize;
        public String tempFilePath;
        public int type;

        /* JADX INFO: renamed from: v */
        public String f12v;

        public UploadParams() {
            this.identifier = "";
            this.mode = ProtocolConst.VAL_CORNER_TYPE_BOTH;
            this.mutipleSelection = "0";
            this.maxSelect = 9;
            this.isLastPic = true;
            this.needZoom = true;
            this.needLogin = false;
            this.images = null;
            this.needBase64 = false;
            this.reducePermission = false;
            this.selectSize = 0;
        }

        public UploadParams(UploadParams uploadParams) {
            this.identifier = "";
            this.mode = ProtocolConst.VAL_CORNER_TYPE_BOTH;
            this.mutipleSelection = "0";
            this.maxSelect = 9;
            this.isLastPic = true;
            this.needZoom = true;
            this.needLogin = false;
            this.images = null;
            this.needBase64 = false;
            this.reducePermission = false;
            this.selectSize = 0;
            this.filePath = uploadParams.filePath;
            this.localUrl = uploadParams.localUrl;
            this.type = uploadParams.type;
            this.f12v = uploadParams.f12v;
            this.bizCode = uploadParams.bizCode;
            this.extraData = uploadParams.extraData;
            this.identifier = uploadParams.identifier;
            this.mode = uploadParams.mode;
            this.mutipleSelection = uploadParams.mutipleSelection;
            this.maxSelect = uploadParams.maxSelect;
            this.isLastPic = uploadParams.isLastPic;
            this.images = uploadParams.images;
            this.needZoom = uploadParams.needZoom;
            this.needLogin = uploadParams.needLogin;
            this.needBase64 = uploadParams.needBase64;
            this.reducePermission = uploadParams.reducePermission;
        }
    }

    public void upload(UploadParams uploadParams) {
        String str;
        if (this.uploadService == null && (str = uploadServiceClass) != null) {
            try {
                Class<?> cls = Class.forName(str);
                if (WVUploadService.class.isAssignableFrom(cls)) {
                    WVUploadService wVUploadService = (WVUploadService) cls.newInstance();
                    this.uploadService = wVUploadService;
                    wVUploadService.initialize(this.mContext, this.mWebView);
                }
            } catch (Exception e) {
                TaoLog.m19e("WVCamera", "create upload service error: " + uploadServiceClass + ". " + e.getMessage());
            }
        }
        WVUploadService wVUploadService2 = this.uploadService;
        if (wVUploadService2 != null) {
            wVUploadService2.doUpload(uploadParams, this.mCallback);
        }
    }

    public static void registerUploadService(Class<? extends WVUploadService> cls) {
        if (cls != null) {
            uploadServiceClass = cls.getName();
        }
    }

    public final void initTakePhoto(WVCallBackContext wVCallBackContext, String str) {
        if (this.isAlive) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = jCurrentTimeMillis - this.lastAccess;
            this.lastAccess = jCurrentTimeMillis;
            if (j < 1000) {
                TaoLog.m25w("WVCamera", "takePhoto, call this method too frequent,  " + j);
                return;
            }
            this.mCallback = wVCallBackContext;
            this.mParams = new UploadParams();
            try {
                JSONObject jSONObject = new JSONObject(str);
                this.mParams.type = jSONObject.optInt("type", 1);
                this.mParams.mode = jSONObject.optString(Constants.KEY_MODE);
                this.mParams.f12v = jSONObject.optString("v");
                this.mParams.bizCode = jSONObject.optString("bizCode");
                this.mParams.extraData = jSONObject.optString("extraData");
                this.mParams.extraInfo = jSONObject.optJSONObject(MediationConstant.KEY_EXTRA_INFO);
                this.mParams.identifier = jSONObject.optString("identifier");
                this.mParams.maxSelect = jSONObject.optInt("maxSelect");
                this.mParams.mutipleSelection = jSONObject.optString("mutipleSelection");
                this.mParams.needZoom = jSONObject.optBoolean("needZoom", true);
                UploadParams uploadParams = this.mParams;
                uploadParams.isLastPic = true;
                uploadParams.needLogin = jSONObject.optBoolean("needLogin", false);
                this.mParams.needBase64 = jSONObject.optBoolean("needBase64", false);
                this.mParams.reducePermission = jSONObject.optBoolean("reducePermission", false);
                maxLength = jSONObject.optInt("maxLength", 1024);
                this.useCN = jSONObject.optBoolean("lang", false);
                if (jSONObject.has("localUrl")) {
                    this.mParams.localUrl = jSONObject.optString("localUrl");
                }
            } catch (Exception unused) {
                TaoLog.m19e("WVCamera", "takePhoto fail, params: " + str);
                WVResult wVResult = new WVResult();
                wVResult.setResult("HY_PARAM_ERR");
                wVResult.addData("msg", "PHOTO_INIT_ERROR ,params:" + str);
                this.mCallback.error(wVResult);
            }
        }
    }

    public final void requestCameraPermission(Runnable runnable, Runnable runnable2) {
        if (runnable == null || runnable2 == null) {
            return;
        }
        try {
            PermissionProposer.buildPermissionTask(this.mContext, new String[]{"android.permission.CAMERA"}).setTaskOnPermissionGranted(runnable).setTaskOnPermissionDenied(runnable2).execute();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public final void reportJSAPIParams(String str, String str2, String str3, String str4) {
        if (WVCommonConfig.commonConfig.enableFixTakePhotoApi) {
            com.alibaba.fastjson.JSONObject jSONObject = new com.alibaba.fastjson.JSONObject();
            jSONObject.put("url", (Object) str2);
            jSONObject.put("apiName", (Object) str);
            jSONObject.put(Constants.KEY_MODE, (Object) str4);
            jSONObject.put("multiSelection", (Object) str3);
            AppMonitorUtil.commitSuccess("takePhoto", jSONObject.toJSONString());
        }
    }
}
