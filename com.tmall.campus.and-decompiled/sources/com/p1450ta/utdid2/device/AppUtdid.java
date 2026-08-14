package com.p1450ta.utdid2.device;

import android.content.Context;
import android.text.TextUtils;
import com.p1450ta.audid.Variables;
import com.p1450ta.audid.device.AppUtdidDecoder;
import com.p1450ta.audid.device.UtdidObj;
import com.p1450ta.audid.upload.UtdidKeyFile;
import com.p1450ta.audid.upload.UtdidUploadTask;
import com.p1450ta.audid.utils.AppInfoUtils;
import com.p1450ta.audid.utils.MutiProcessLock;
import com.p1450ta.audid.utils.TaskExecutor;
import com.p1450ta.audid.utils.UtdidLogger;
import com.p1450ta.utdid2.device.UTUtdid;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public class AppUtdid {
    private static final String TAG = "AppUtdid";
    private String mUtdid = "";
    private static final AppUtdid mInstance = new AppUtdid();
    private static long mCollectDelayTime = 30000;

    private AppUtdid() {
    }

    public static AppUtdid getInstance() {
        return mInstance;
    }

    public synchronized String getUtdidCache() {
        if (!TextUtils.isEmpty(this.mUtdid)) {
            return this.mUtdid;
        }
        return "ffffffffffffffffffffffff";
    }

    public synchronized String getUtdid(Context context) {
        if (!TextUtils.isEmpty(this.mUtdid)) {
            return this.mUtdid;
        }
        try {
            MutiProcessLock.lockUtdidFile();
            String v5Utdid = getV5Utdid();
            if (TextUtils.isEmpty(v5Utdid)) {
                v5Utdid = UTUtdid.instance(context).getValue();
            }
            if (!TextUtils.isEmpty(v5Utdid)) {
                this.mUtdid = v5Utdid;
                uploadAppUtdid();
                return this.mUtdid;
            }
            return "ffffffffffffffffffffffff";
        } catch (Throwable th) {
            try {
                UtdidLogger.m78450e(TAG, th, new Object[0]);
                return "ffffffffffffffffffffffff";
            } finally {
                MutiProcessLock.releaseUtdidFile();
            }
        }
    }

    private String getV5Utdid() {
        final Context context = Variables.getInstance().getContext();
        if (context == null) {
            return "";
        }
        final String appUtdidFile = UtdidKeyFile.readAppUtdidFile();
        if (UTUtdid.isValidUtdid(appUtdidFile)) {
            UtdidLogger.m78449d(TAG, "read utdid from V5AppFile");
            UTUtdid.setType(7);
            UTUtdid.startSyncThread(new UTUtdid.SyncUtdidRunnable() { // from class: com.ta.utdid2.device.AppUtdid.1
                @Override // com.ta.utdid2.device.UTUtdid.SyncUtdidRunnable
                public void syncUtdid() {
                    UtdidObj utdidObjDecode = AppUtdidDecoder.decode(appUtdidFile);
                    String utdidFromSettings = UtdidKeyFile.getUtdidFromSettings(context);
                    if (!TextUtils.isEmpty(utdidFromSettings)) {
                        UtdidObj utdidObjDecode2 = AppUtdidDecoder.decode(utdidFromSettings);
                        if (!utdidObjDecode2.isValid() || utdidObjDecode2.getTimestamp() < utdidObjDecode.getTimestamp()) {
                            UtdidKeyFile.writeUtdidToSettings(context, appUtdidFile);
                        }
                    } else {
                        UtdidKeyFile.writeUtdidToSettings(context, appUtdidFile);
                    }
                    String sdcardUtdidFile = UtdidKeyFile.readSdcardUtdidFile();
                    if (!TextUtils.isEmpty(sdcardUtdidFile)) {
                        UtdidObj utdidObjDecode3 = AppUtdidDecoder.decode(sdcardUtdidFile);
                        if (!utdidObjDecode3.isValid() || utdidObjDecode3.getTimestamp() < utdidObjDecode.getTimestamp()) {
                            UtdidKeyFile.writeSdcardUtdidFile(appUtdidFile);
                            return;
                        }
                        return;
                    }
                    UtdidKeyFile.writeSdcardUtdidFile(appUtdidFile);
                }
            });
            return appUtdidFile;
        }
        final String utdidFromSettings = UtdidKeyFile.getUtdidFromSettings(context);
        if (UTUtdid.isValidUtdid(utdidFromSettings)) {
            UtdidLogger.m78449d(TAG, "read utdid from V5Settings");
            UTUtdid.setType(8);
            UTUtdid.startSyncThread(new UTUtdid.SyncUtdidRunnable() { // from class: com.ta.utdid2.device.AppUtdid.2
                @Override // com.ta.utdid2.device.UTUtdid.SyncUtdidRunnable
                public void syncUtdid() {
                    UtdidKeyFile.writeAppUtdidFile(utdidFromSettings);
                    String sdcardUtdidFile = UtdidKeyFile.readSdcardUtdidFile();
                    if (!TextUtils.isEmpty(sdcardUtdidFile)) {
                        UtdidObj utdidObjDecode = AppUtdidDecoder.decode(utdidFromSettings);
                        UtdidObj utdidObjDecode2 = AppUtdidDecoder.decode(sdcardUtdidFile);
                        if (!utdidObjDecode2.isValid() || utdidObjDecode2.getTimestamp() < utdidObjDecode.getTimestamp()) {
                            UtdidKeyFile.writeSdcardUtdidFile(utdidFromSettings);
                            return;
                        }
                        return;
                    }
                    UtdidKeyFile.writeSdcardUtdidFile(utdidFromSettings);
                }
            });
            return utdidFromSettings;
        }
        final String sdcardUtdidFile = UtdidKeyFile.readSdcardUtdidFile();
        if (!UTUtdid.isValidUtdid(sdcardUtdidFile)) {
            return null;
        }
        UtdidLogger.m78449d(TAG, "read utdid from V5Sdcard");
        UTUtdid.setType(9);
        UTUtdid.startSyncThread(new UTUtdid.SyncUtdidRunnable() { // from class: com.ta.utdid2.device.AppUtdid.3
            @Override // com.ta.utdid2.device.UTUtdid.SyncUtdidRunnable
            public void syncUtdid() {
                UtdidKeyFile.writeAppUtdidFile(sdcardUtdidFile);
                UtdidKeyFile.writeUtdidToSettings(context, sdcardUtdidFile);
            }
        });
        return sdcardUtdidFile;
    }

    private void uploadAppUtdid() {
        UtdidLogger.m78448d();
        if (TextUtils.isEmpty(this.mUtdid)) {
            return;
        }
        try {
            final Context context = Variables.getInstance().getContext();
            if (AppInfoUtils.isMainProcess(context)) {
                TaskExecutor.getInstance().schedule(null, new Runnable() { // from class: com.ta.utdid2.device.AppUtdid.4
                    @Override // java.lang.Runnable
                    public void run() {
                        if (!UtdidKeyFile.enableUpload(context)) {
                            UtdidLogger.m78449d("", "unable upload!");
                        } else {
                            new UtdidUploadTask(context).run();
                        }
                    }
                }, mCollectDelayTime);
            }
        } catch (Throwable th) {
            UtdidLogger.m78449d("", th);
        }
    }

    public synchronized String getCurrentAppUtdid() {
        return this.mUtdid;
    }

    public static void setCollectDelayTime(long j) {
        if (j >= 0) {
            mCollectDelayTime = j;
        }
    }
}
