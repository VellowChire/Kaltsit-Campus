package mtopsdk.mtop.deviceid;

import android.content.Context;
import android.os.Build;
import com.p1580ut.device.UTDevice;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import mtopsdk.common.util.ConfigStoreManager;
import mtopsdk.common.util.StringUtils;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.deviceid.domain.MtopSysNewDeviceIdRequest;
import mtopsdk.mtop.deviceid.domain.MtopSysNewDeviceIdResponse;
import mtopsdk.mtop.deviceid.domain.MtopSysNewDeviceIdResponseData;
import mtopsdk.mtop.domain.BaseOutDo;
import mtopsdk.mtop.domain.IMTOPDataObject;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.global.SwitchConfig;
import mtopsdk.mtop.intf.Mtop;
import mtopsdk.mtop.util.MtopConvert;
import mtopsdk.mtop.util.MtopSDKThreadPoolExecutorFactory;
import mtopsdk.xstate.XState;
import mtopsdk.xstate.util.PhoneInfo;

/* JADX INFO: loaded from: classes8.dex */
public class DeviceIDManager {
    private static final String CREATED_NO = "0";
    private static final String CREATED_YES = "1";
    private static final String DEVICEID_CREATED_KEY = "deviceId_created";
    private static final String DEVICEID_KEY = "deviceId";
    private static final String MTOPSDK_DEVICEID_STORE_PREFIX = "MTOPSDK_DEVICEID_STORE.";
    private static final String TAG = "mtopsdk.DeviceIDManager";
    private static Map<String, DeviceIdDomain> deviceIdMap = new HashMap();
    private static DeviceIDManager instance;

    public static DeviceIDManager getInstance() {
        if (instance == null) {
            synchronized (DeviceIDManager.class) {
                try {
                    if (instance == null) {
                        instance = new DeviceIDManager();
                    }
                } finally {
                }
            }
        }
        return instance;
    }

    public Future<String> getDeviceID(final Context context, final String str) {
        Future<String> future;
        if (StringUtils.isBlank(str)) {
            TBSdkLog.m86610e(TAG, "appkey is null,get DeviceId error");
            return null;
        }
        DeviceIdDomain deviceIdDomain = deviceIdMap.get(str);
        if (deviceIdDomain != null && (future = deviceIdDomain.mLastFuture) != null && !future.isDone()) {
            if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
                TBSdkLog.m86614i(TAG, "[getDeviceID] appKey=" + str + " return mLastFuture");
            }
            return future;
        }
        final FutureTask futureTask = new FutureTask(new Callable<String>() { // from class: mtopsdk.mtop.deviceid.DeviceIDManager.1
            @Override // java.util.concurrent.Callable
            public String call() throws Exception {
                String localDeviceID = DeviceIDManager.this.getLocalDeviceID(context, str);
                String localUtdid = DeviceIDManager.this.getLocalUtdid(context);
                if (StringUtils.isBlank(localDeviceID) || StringUtils.isBlank(localUtdid)) {
                    localDeviceID = DeviceIDManager.this.getRemoteDeviceID(context, str);
                }
                if (StringUtils.isNotBlank(localDeviceID)) {
                    Mtop.instance(Mtop.InterfaceC25476Id.INNER, (Context) null).registerDeviceId(localDeviceID);
                }
                return localDeviceID;
            }
        });
        MtopSDKThreadPoolExecutorFactory.submit(new Runnable() { // from class: mtopsdk.mtop.deviceid.DeviceIDManager.2
            @Override // java.lang.Runnable
            public void run() {
                futureTask.run();
            }
        });
        deviceIdMap.put(str, new DeviceIdDomain(futureTask));
        return futureTask;
    }

    public String getLocalDeviceID(Context context, String str) {
        DeviceIdDomain deviceIdDomain = deviceIdMap.get(str);
        if (deviceIdDomain != null && StringUtils.isNotBlank(deviceIdDomain.mDeviceId)) {
            return deviceIdDomain.mDeviceId;
        }
        if (context == null) {
            return null;
        }
        String configItem = ConfigStoreManager.getInstance().getConfigItem(context, ConfigStoreManager.MTOP_CONFIG_STORE, MTOPSDK_DEVICEID_STORE_PREFIX + str, "deviceId");
        if ("1".equalsIgnoreCase(ConfigStoreManager.getInstance().getConfigItem(context, ConfigStoreManager.MTOP_CONFIG_STORE, MTOPSDK_DEVICEID_STORE_PREFIX + str, DEVICEID_CREATED_KEY))) {
            DeviceIdDomain deviceIdDomain2 = new DeviceIdDomain(null);
            deviceIdDomain2.mDeviceId = configItem;
            deviceIdDomain2.mCreated = true;
            deviceIdMap.put(str, deviceIdDomain2);
        }
        if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.m86614i(TAG, "[getLocalDeviceID]get DeviceId from store appkey=" + str + "; deviceId=" + configItem);
        }
        return configItem;
    }

    public String getLocalUtdid(Context context) {
        String value = XState.getValue("utdid");
        if (StringUtils.isNotBlank(value)) {
            Mtop.instance(Mtop.InterfaceC25476Id.INNER, (Context) null).registerUtdid(value);
            return value;
        }
        if (context == null) {
            if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.WarnEnable)) {
                TBSdkLog.m86617w(TAG, "[getLocalUtdid] Context is null,get Utdid failed");
            }
            return null;
        }
        String utdid = UTDevice.getUtdid(context);
        Mtop.instance(Mtop.InterfaceC25476Id.INNER, (Context) null).registerUtdid(utdid);
        return utdid;
    }

    public void clear(Context context, String str) {
        deviceIdMap.remove(str);
        saveDeviceIdToStore(context, str, "", "0");
    }

    public String getRemoteDeviceID(Context context, String str) {
        String originalImei;
        String originalImsi;
        String serialNum;
        String androidId;
        if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.m86614i(TAG, "[getRemoteDeviceID] called!appkey=" + str);
        }
        boolean zAllowRemoveDeviceInfo = SwitchConfig.getInstance().allowRemoveDeviceInfo();
        String localUtdid = getLocalUtdid(context);
        if (zAllowRemoveDeviceInfo) {
            originalImei = "";
            originalImsi = originalImei;
            serialNum = originalImsi;
            androidId = serialNum;
        } else {
            originalImei = PhoneInfo.getOriginalImei(context);
            originalImsi = PhoneInfo.getOriginalImsi(context);
            serialNum = PhoneInfo.getSerialNum();
            androidId = PhoneInfo.getAndroidId(context);
        }
        StringBuilder sb = new StringBuilder(64);
        if (StringUtils.isNotBlank(localUtdid)) {
            sb.append(localUtdid);
        }
        if (StringUtils.isNotBlank(originalImei)) {
            sb.append(originalImei);
        }
        if (StringUtils.isNotBlank(originalImsi)) {
            sb.append(originalImsi);
        }
        String str2 = null;
        if (StringUtils.isBlank(sb.toString())) {
            TBSdkLog.m86610e(TAG, "[getRemoteDeviceID]device_global_id is blank");
            return null;
        }
        MtopSysNewDeviceIdRequest mtopSysNewDeviceIdRequest = new MtopSysNewDeviceIdRequest();
        mtopSysNewDeviceIdRequest.device_global_id = sb.toString();
        mtopSysNewDeviceIdRequest.new_device = true;
        mtopSysNewDeviceIdRequest.f78453c0 = Build.BRAND;
        mtopSysNewDeviceIdRequest.f78454c1 = Build.MODEL;
        mtopSysNewDeviceIdRequest.f78455c2 = originalImei;
        mtopSysNewDeviceIdRequest.f78456c3 = originalImsi;
        mtopSysNewDeviceIdRequest.f78457c4 = "";
        mtopSysNewDeviceIdRequest.f78458c5 = serialNum;
        mtopSysNewDeviceIdRequest.f78459c6 = androidId;
        MtopResponse mtopResponseSyncRequest = Mtop.instance(Mtop.InterfaceC25476Id.INNER, (Context) null).build((IMTOPDataObject) mtopSysNewDeviceIdRequest, (String) null).setBizId(4099).syncRequest();
        if (mtopResponseSyncRequest.isApiSuccess()) {
            try {
                BaseOutDo baseOutDo = (BaseOutDo) MtopConvert.convertJsonToOutputDO(mtopResponseSyncRequest.getBytedata(), MtopSysNewDeviceIdResponse.class);
                if (baseOutDo != null) {
                    str2 = ((MtopSysNewDeviceIdResponseData) baseOutDo.getData()).device_id;
                    if (StringUtils.isNotBlank(str2)) {
                        saveDeviceIdToStore(context, str, str2, "1");
                    }
                }
            } catch (Throwable th) {
                TBSdkLog.m86610e(TAG, "[getRemoteDeviceID] error ---" + th.toString());
            }
        }
        return str2;
    }

    private void saveDeviceIdToStore(Context context, String str, String str2, String str3) {
        if (context == null) {
            return;
        }
        ConfigStoreManager.getInstance().saveConfigItem(context, ConfigStoreManager.MTOP_CONFIG_STORE, MTOPSDK_DEVICEID_STORE_PREFIX + str, "deviceId", str2);
        ConfigStoreManager.getInstance().saveConfigItem(context, ConfigStoreManager.MTOP_CONFIG_STORE, MTOPSDK_DEVICEID_STORE_PREFIX + str, DEVICEID_CREATED_KEY, str3);
        DeviceIdDomain deviceIdDomain = deviceIdMap.get(str);
        if (deviceIdDomain == null) {
            deviceIdDomain = new DeviceIdDomain(null);
        }
        deviceIdDomain.mDeviceId = str2;
        deviceIdDomain.mCreated = true;
        deviceIdMap.put(str, deviceIdDomain);
        if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
            StringBuilder sb = new StringBuilder(32);
            sb.append("[saveDeviceIdToStore] appkey=");
            sb.append(str);
            sb.append("; deviceId=");
            sb.append(str2);
            sb.append("; mCreated=");
            sb.append(str3);
            TBSdkLog.m86614i(TAG, sb.toString());
        }
    }

    public class DeviceIdDomain {
        public boolean mCreated;
        public String mDeviceId;
        public Future<String> mLastFuture;

        public DeviceIdDomain(Future<String> future) {
            this.mLastFuture = future;
        }
    }
}
