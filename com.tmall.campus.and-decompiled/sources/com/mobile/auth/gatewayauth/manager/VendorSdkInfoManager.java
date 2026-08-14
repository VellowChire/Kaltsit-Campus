package com.mobile.auth.gatewayauth.manager;

import android.text.TextUtils;
import android.util.SparseArray;
import com.mobile.auth.O0Oo000;
import com.mobile.auth.gatewayauth.Constant;
import com.mobile.auth.gatewayauth.ExceptionProcessor;
import com.mobile.auth.gatewayauth.annotations.SafeProtector;
import com.mobile.auth.gatewayauth.model.VendorConfig;
import com.mobile.auth.gatewayauth.network.DispatchInfoItem;
import com.mobile.auth.gatewayauth.network.UTSharedPreferencesHelper;
import com.nirvana.tools.core.CryptUtil;
import com.nirvana.tools.core.ExecutorManager;
import com.nirvana.tools.jsoner.JSONUtils;
import com.nirvana.tools.jsoner.JsonType;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class VendorSdkInfoManager {
    private String O00000o;
    private String O00000o0;
    private O00000o O00000oO;
    private SystemManager O00000oo;
    private O0Oo000 O0000O0o;
    private volatile DispatchInfoItem O0000OOo;
    private volatile DispatchInfoItem O0000Oo;
    private volatile DispatchInfoItem O0000Oo0;
    private volatile long O0000OoO;
    private SparseArray<VendorConfig> O000000o = new com.mobile.auth.gatewayauth.manager.base.O000000o(3);
    private SparseArray<VendorConfig> O00000Oo = new com.mobile.auth.gatewayauth.manager.base.O000000o(3);
    private volatile boolean O0000Ooo = false;

    public VendorSdkInfoManager(O00000o o00000o, SystemManager systemManager) {
        this.O00000oO = o00000o;
        this.O0000O0o = o00000o.O000000o();
        this.O00000oo = systemManager;
    }

    private void O000000o(String[] strArr) {
        if (strArr == null) {
            return;
        }
        try {
            if (strArr.length >= 8) {
                String str = strArr[6];
                this.O00000o0 = str;
                this.O00000oO.O000000o(str);
            }
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    private void O000000o(String[] strArr, SparseArray<VendorConfig> sparseArray) {
        if (strArr != null) {
            try {
                if (strArr.length >= 6 && sparseArray != null) {
                    for (int i = 0; i < 3; i++) {
                        VendorConfig vendorConfig = new VendorConfig();
                        int i2 = i * 2;
                        vendorConfig.setVendorAccessId(strArr[i2]);
                        vendorConfig.setVendorAccessSecret(strArr[i2 + 1]);
                        if (i == 0) {
                            vendorConfig.setVendorKey(Constant.VENDOR_CMCC);
                            sparseArray.put(1, vendorConfig);
                        } else if (i == 1) {
                            vendorConfig.setVendorKey(Constant.VENDOR_CUCC);
                            sparseArray.put(2, vendorConfig);
                        } else if (i == 2) {
                            vendorConfig.setVendorKey(Constant.VENDOR_CTCC);
                            sparseArray.put(3, vendorConfig);
                        }
                    }
                }
            } catch (Throwable th) {
                try {
                    ExceptionProcessor.processException(th);
                } catch (Throwable th2) {
                    ExceptionProcessor.processException(th2);
                }
            }
        }
    }

    private void O00000Oo(String[] strArr) {
        if (strArr == null) {
            return;
        }
        try {
            if (strArr.length >= 10) {
                this.O00000o = strArr[9];
            }
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    @SafeProtector
    private void loadVendorConfigsBySceneCodeFromDisk(String str) {
        String strDecryptBy3DesAndBase64 = "";
        try {
            try {
                strDecryptBy3DesAndBase64 = CryptUtil.decryptBy3DesAndBase64((String) UTSharedPreferencesHelper.get(this.O00000oo.O00000oO(), UTSharedPreferencesHelper.FILE_VENDOR_CONFIG_KEY, str, ""), this.O00000oo.O000000o() + this.O00000oo.O00000Oo());
            } catch (Exception e) {
                this.O0000O0o.O00000o("Loading vendorConfigs from disk failed!", ExecutorManager.getErrorInfoFromException(e));
            }
            if (TextUtils.isEmpty(strDecryptBy3DesAndBase64)) {
                return;
            }
            try {
                this.O00000Oo.clear();
                JSONObject jSONObject = new JSONObject(strDecryptBy3DesAndBase64);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys != null) {
                    if (!itKeys.hasNext()) {
                        return;
                    }
                    String next = itKeys.next();
                    this.O00000Oo.put(Integer.parseInt(next), (VendorConfig) JSONUtils.fromJson(jSONObject.optJSONObject(next), (JsonType) new JsonType<VendorConfig>() { // from class: com.mobile.auth.gatewayauth.manager.VendorSdkInfoManager.1
                    }, (List<Field>) null));
                }
            } catch (Exception e2) {
                this.O0000O0o.O00000o("Loading vendorConfigs from disk failed!", ExecutorManager.getErrorInfoFromException(e2));
            }
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    @SafeProtector
    private void storeVendorConfigsBySceneCodeToDisk(String str) {
        try {
            if (this.O00000Oo.size() <= 0 || str == null) {
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject();
                int size = this.O00000Oo.size();
                for (int i = 0; i < size; i++) {
                    int iKeyAt = this.O00000Oo.keyAt(i);
                    jSONObject.put(String.valueOf(iKeyAt), this.O00000Oo.get(iKeyAt).toJson());
                }
                String strEncryptBy3DesAndBase64 = CryptUtil.encryptBy3DesAndBase64(jSONObject.toString(), this.O00000oo.O000000o() + this.O00000oo.O00000Oo());
                if (strEncryptBy3DesAndBase64 != null) {
                    UTSharedPreferencesHelper.put(this.O00000oo.O00000oO(), UTSharedPreferencesHelper.FILE_VENDOR_CONFIG_KEY, str, strEncryptBy3DesAndBase64);
                }
            } catch (Exception e) {
                this.O0000O0o.O00000o("Store vendorConfigs to disk failed!", ExecutorManager.getErrorInfoFromException(e));
            }
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public VendorConfig O000000o(int i) {
        try {
            VendorConfig vendorConfig = this.O00000Oo.get(i);
            return vendorConfig != null ? vendorConfig : this.O000000o.get(i);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    public String O000000o(boolean z) {
        if (z) {
            return "SceneCode";
        }
        try {
            String str = this.O00000o0;
            return str == null ? UUID.randomUUID().toString() : str;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    public void O000000o(long j) {
        try {
            this.O0000OoO = j;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public void O000000o(DispatchInfoItem dispatchInfoItem) {
        try {
            this.O0000OOo = dispatchInfoItem;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public boolean O000000o() {
        try {
            return !TextUtils.isEmpty(this.O00000o0);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return false;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return false;
            }
        }
    }

    public String O00000Oo() {
        try {
            return this.O00000o0;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    public void O00000Oo(DispatchInfoItem dispatchInfoItem) {
        try {
            this.O0000Oo0 = dispatchInfoItem;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public void O00000Oo(boolean z) {
        try {
            this.O0000Ooo = z;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public DispatchInfoItem O00000o() {
        try {
            return this.O0000OOo;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    public void O00000o0(DispatchInfoItem dispatchInfoItem) {
        try {
            this.O0000Oo = dispatchInfoItem;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public boolean O00000o0() {
        return false;
    }

    public DispatchInfoItem O00000oO() {
        try {
            return this.O0000Oo0;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    public DispatchInfoItem O00000oo() {
        try {
            return this.O0000Oo;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    public boolean O0000O0o() {
        try {
            return this.O0000Ooo;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return false;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return false;
            }
        }
    }

    @SafeProtector
    public void setLocalVendorSdkInfo(String str) {
        try {
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return;
            }
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            String strDecryptBy3DesAndBase64 = CryptUtil.decryptBy3DesAndBase64(str, this.O00000oo.O000000o() + this.O00000oo.O00000Oo());
            if (TextUtils.isEmpty(strDecryptBy3DesAndBase64)) {
                return;
            }
            String[] strArrSplit = strDecryptBy3DesAndBase64.split(SymbolExpUtil.SYMBOL_COMMA);
            O000000o(strArrSplit, this.O000000o);
            O000000o(strArrSplit);
            O00000Oo(strArrSplit);
            return;
        } catch (Exception e) {
            this.O0000O0o.O00000o("setAuthSDKInfo exception:", ExecutorManager.getErrorInfoFromException(e));
            return;
        }
        ExceptionProcessor.processException(th);
    }
}
