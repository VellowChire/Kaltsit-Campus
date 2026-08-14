package com.ali.user.mobile.info;

import android.text.TextUtils;
import com.ali.user.mobile.app.dataprovider.DataProviderFactory;
import com.ali.user.mobile.callback.DataCallback;
import com.ali.user.mobile.log.TLogAdapter;
import com.ali.user.mobile.log.UserTrackAdapter;
import com.alipay.apmobilesecuritysdk.face.APSecDirInterface;
import com.alipay.apmobilesecuritysdk.face.APSecuritySdk;
import com.alipay.apmobilesecuritysdk.face.IDeviceInfo;
import com.taobao.login4android.config.LoginSwitch;
import java.io.File;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class AlipayInfo {
    private static AlipayInfo INSTANCE = null;
    private static final String TAG = "login.AlipayInfo";
    private APSecuritySdk alipaySecuritySdk;
    private String mApdid;
    private String mApdidToken;

    private int getEnvModeConfig(int i) {
        if (i != 1) {
            return i != 2 ? 0 : 2;
        }
        return 1;
    }

    private AlipayInfo() {
    }

    public static synchronized AlipayInfo getInstance() {
        try {
            if (INSTANCE == null) {
                INSTANCE = new AlipayInfo();
            }
        } catch (Throwable th) {
            throw th;
        }
        return INSTANCE;
    }

    public void init() {
        try {
            try {
                if (LoginSwitch.isInABTestRegion("alipay_security", -1)) {
                    APSecuritySdk.registerDeviceInfo(new IDeviceInfo() { // from class: com.ali.user.mobile.info.AlipayInfo.1
                        @Override // com.alipay.apmobilesecuritysdk.face.IDeviceInfo
                        public String getAndroidId() {
                            return null;
                        }

                        public String getImei() {
                            return "";
                        }

                        public String getHardwareAddress() {
                            return "";
                        }

                        @Override // com.alipay.apmobilesecuritysdk.face.IDeviceInfo
                        public String getSubscriberId() {
                            return "";
                        }
                    });
                    APSecuritySdk.registerDirGetter(new APSecDirInterface() { // from class: com.ali.user.mobile.info.AlipayInfo.2
                        public File getExternalStorageDirectory() {
                            return null;
                        }

                        public String getExternalStorageState() {
                            return null;
                        }
                    });
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            this.alipaySecuritySdk = APSecuritySdk.getInstance(DataProviderFactory.getApplicationContext());
            initApdid();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private void initApdid() {
        if (TextUtils.isEmpty(this.mApdid)) {
            generateAlipayTokens(null);
        }
    }

    public String getApdid() {
        if (TextUtils.isEmpty(this.mApdid) && this.alipaySecuritySdk != null) {
            generateAlipayTokens(null);
        }
        return this.mApdid;
    }

    public String getApdidToken() {
        if (TextUtils.isEmpty(this.mApdidToken) && this.alipaySecuritySdk != null) {
            generateAlipayTokens(null);
            UserTrackAdapter.sendUT("Event_InitApdidToken");
        }
        TLogAdapter.m1843d(TAG, "mApdidToken=" + this.mApdidToken);
        return this.mApdidToken;
    }

    public void getApdidToken(DataCallback<String> dataCallback) {
        if (TextUtils.isEmpty(this.mApdidToken)) {
            if (this.alipaySecuritySdk == null) {
                try {
                    this.alipaySecuritySdk = APSecuritySdk.getInstance(DataProviderFactory.getApplicationContext());
                } catch (Throwable th) {
                    th.printStackTrace();
                    TLogAdapter.m1844e(TAG, th.getMessage());
                }
            }
            generateAlipayTokens(dataCallback);
            UserTrackAdapter.sendUT("Event_InitApdidToken");
            return;
        }
        dataCallback.result(this.mApdidToken);
    }

    private void generateAlipayTokens(final DataCallback<String> dataCallback) {
        try {
            HashMap map = new HashMap();
            map.put("utdid", AppInfo.getInstance().getUtdid());
            int envModeConfig = getEnvModeConfig(DataProviderFactory.getDataProvider().getEnvType());
            if (this.alipaySecuritySdk != null) {
                TLogAdapter.m1844e(TAG, "generateAlipayTokens");
                this.alipaySecuritySdk.initToken(envModeConfig, map, new APSecuritySdk.InitResultListener() { // from class: com.ali.user.mobile.info.AlipayInfo.3
                    @Override // com.alipay.apmobilesecuritysdk.face.APSecuritySdk.InitResultListener
                    public void onResult(APSecuritySdk.TokenResult tokenResult) {
                        if (tokenResult != null) {
                            AlipayInfo.this.mApdid = tokenResult.apdid;
                            AlipayInfo.this.mApdidToken = tokenResult.apdidToken;
                        } else {
                            TLogAdapter.m1844e(AlipayInfo.TAG, "generateAlipayTokens Failed!");
                        }
                        DataCallback dataCallback2 = dataCallback;
                        if (dataCallback2 != null) {
                            dataCallback2.result(AlipayInfo.this.mApdidToken);
                        }
                    }
                });
                TLogAdapter.m1843d(TAG, "init mApdid=" + this.mApdid);
            } else {
                TLogAdapter.m1844e(TAG, "generateAlipayTokens Failed: alipaySecuritySdk null");
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
