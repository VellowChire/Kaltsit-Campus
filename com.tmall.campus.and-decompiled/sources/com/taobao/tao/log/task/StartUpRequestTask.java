package com.taobao.tao.log.task;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import com.taobao.android.tlog.protocol.OpCode;
import com.taobao.android.tlog.protocol.model.RequestResult;
import com.taobao.android.tlog.protocol.model.reply.base.UploadTokenInfo;
import com.taobao.android.tlog.protocol.model.request.StartupRequest;
import com.taobao.tao.log.TLogConstant;
import com.taobao.tao.log.TLogInitializer;
import com.taobao.tao.log.TLogUtils;
import com.taobao.tao.log.message.SendMessage;
import com.taobao.tao.log.monitor.TLogStage;
import com.taobao.tao.log.upload.UploaderInfo;
import com.taobao.tao.log.utils.TLogThreadPool;
import java.io.File;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.Enumeration;
import java.util.Random;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public class StartUpRequestTask {
    private static String TAG = "TLOG.StartUpRequestTask";
    private static String dirName = "logStartUp";
    private static String fileName = "adapter.config";
    private static Integer min = 0;
    private static Integer max = 10000;
    private static Integer localSampling = 10000;

    public static void execute() {
        try {
            final Long lValueOf = Long.valueOf(System.currentTimeMillis());
            if (!isSendStartUp(TLogInitializer.getInstance().getContext(), TLogInitializer.getInstance().getAppVersion()).booleanValue()) {
                TLogInitializer.getInstance().gettLogMonitor().stageInfo(TLogStage.MSG_PULL, TAG, "启动事件：不发送启动事件");
            } else {
                TLogThreadPool.getInstance().schedule(new Runnable() { // from class: com.taobao.tao.log.task.StartUpRequestTask$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        StartUpRequestTask.lambda$execute$0(lValueOf);
                    }
                }, 5000L, TimeUnit.MILLISECONDS);
            }
        } catch (Exception e) {
            Log.e(TAG, "send startUpRequest error", e);
            TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_HANDLE, TAG, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$execute$0(Long l) {
        try {
            TLogInitializer.getInstance().gettLogMonitor().stageInfo(TLogStage.MSG_PULL, TAG, "启动事件：发送启动事件");
            UploaderInfo uploadInfo = TLogInitializer.getInstance().getLogUploader().getUploadInfo();
            StartupRequest startupRequest = new StartupRequest();
            startupRequest.user = TLogInitializer.getInstance().getUserNick();
            startupRequest.appVersion = TLogInitializer.getInstance().getAppVersion();
            startupRequest.appKey = TLogInitializer.getInstance().getAppkey();
            startupRequest.appId = TLogInitializer.getInstance().getAppId();
            startupRequest.utdid = TLogInitializer.getUTDID();
            startupRequest.opCode = OpCode.STARTUP;
            UploadTokenInfo uploadTokenInfo = new UploadTokenInfo();
            String str = uploadInfo.type;
            startupRequest.tokenType = str;
            if (str.equals(TLogConstant.TOKEN_TYPE_OSS) || uploadInfo.type.equals(TLogConstant.TOKEN_TYPE_ARUP) || uploadInfo.type.equals(TLogConstant.TOKEN_TYPE_CEPH)) {
                uploadTokenInfo.put(TLogConstant.TOKEN_OSS_BUCKET_NAME_KEY, TLogInitializer.getInstance().ossBucketName);
            }
            startupRequest.tokenInfo = uploadTokenInfo;
            startupRequest.osPlatform = "android";
            startupRequest.osVersion = Build.VERSION.RELEASE;
            startupRequest.brand = Build.BRAND;
            startupRequest.deviceModel = Build.MODEL;
            startupRequest.f71259ip = getLocalIpAddress();
            startupRequest.clientTime = l;
            RequestResult requestResultBuild = startupRequest.build();
            if (requestResultBuild != null) {
                SendMessage.send(TLogInitializer.getInstance().getContext(), requestResultBuild, Boolean.TRUE);
            }
        } catch (Exception e) {
            Log.e(TAG, "start up request build error", e);
            TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_HANDLE, TAG, e);
        }
    }

    public static void updateSample(Integer sampling) {
        if (sampling == null) {
            return;
        }
        localSampling = sampling;
        TLogInitializer.getInstance().gettLogMonitor().stageInfo(TLogStage.MSG_PULL, TAG, "启动事件：收到服务端采样配置,更新采样：" + sampling);
        updateConfig(TLogInitializer.getInstance().getAppVersion(), TLogInitializer.getInstance().getContext(), serverConfig(sampling));
    }

    private static Boolean isSendStartUp(Context context, String version) {
        String localConfig = getLocalConfig(context);
        if (localConfig == null) {
            TLogInitializer.getInstance().gettLogMonitor().stageInfo(TLogStage.MSG_PULL, TAG, "启动事件：文件内容不存在，执行随机采样");
            return updateConfig(version, context, defaultConfig());
        }
        TLogInitializer.getInstance().gettLogMonitor().stageInfo(TLogStage.MSG_PULL, TAG, "启动事件：采样内容存在：" + localConfig);
        String[] strArrSplit = localConfig.split("\\^");
        if (strArrSplit.length <= 1) {
            return Boolean.FALSE;
        }
        String str = strArrSplit[0];
        try {
            Boolean boolValueOf = Boolean.valueOf(strArrSplit[1]);
            if (str.equals(version)) {
                return boolValueOf;
            }
            TLogInitializer.getInstance().gettLogMonitor().stageInfo(TLogStage.MSG_PULL, TAG, "启动事件：版本号变更了，更新采样：" + localConfig);
            return updateConfig(version, context, defaultConfig());
        } catch (Exception unused) {
            return Boolean.FALSE;
        }
    }

    private static synchronized Boolean updateConfig(String version, Context context, Boolean result) {
        writeToLocalConfig(context, version + "^" + result);
        return result;
    }

    private static String getLocalIpAddress() {
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                Enumeration<InetAddress> inetAddresses = networkInterfaces.nextElement().getInetAddresses();
                while (inetAddresses.hasMoreElements()) {
                    InetAddress inetAddressNextElement = inetAddresses.nextElement();
                    if (!inetAddressNextElement.isLoopbackAddress()) {
                        return inetAddressNextElement.getHostAddress().toString();
                    }
                }
            }
            return "-";
        } catch (Exception e) {
            TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_SEND, TAG, "启动事件：getLocalIpAddress 异常:" + e.getMessage());
            return "-";
        }
    }

    private static Boolean serverConfig(Integer serverConfigNum) {
        Integer random = getRandom();
        if (serverConfigNum != null) {
            if (serverConfigNum.equals(0)) {
                return Boolean.FALSE;
            }
            if (random.intValue() > 0 && random.intValue() <= serverConfigNum.intValue()) {
                return Boolean.TRUE;
            }
            return Boolean.FALSE;
        }
        return defaultConfig();
    }

    private static Boolean defaultConfig() {
        int iIntValue = getRandom().intValue();
        if (iIntValue > 0 && iIntValue <= localSampling.intValue()) {
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    private static Integer getRandom() {
        return Integer.valueOf((new Random().nextInt(max.intValue()) % ((max.intValue() - min.intValue()) + 1)) + min.intValue());
    }

    private static String getStorePath(Context context) {
        String str = context.getDir("tombstone", 0).getAbsolutePath() + File.separator + dirName;
        File file = new File(str);
        if (!file.exists()) {
            file.mkdir();
        }
        return str;
    }

    private static void writeToLocalConfig(Context context, String content) {
        TLogUtils.write(getStorePath(context) + File.separator + fileName, content);
    }

    private static String getLocalConfig(Context context) {
        String str = TLogUtils.read(getStorePath(context) + File.separator + fileName);
        if (str == null || str.length() <= 0) {
            return null;
        }
        return str;
    }
}
