package com.alibaba.wireless.security.open;

import android.content.Context;
import com.alibaba.wireless.security.SecExceptionCode;
import com.alibaba.wireless.security.framework.ISGPluginManager;
import com.alibaba.wireless.security.open.atlasencrypt.IAtlasEncryptComponent;
import com.alibaba.wireless.security.open.compat.ICompatComponent;
import com.alibaba.wireless.security.open.datacollection.IDataCollectionComponent;
import com.alibaba.wireless.security.open.dynamicdataencrypt.IDynamicDataEncryptComponent;
import com.alibaba.wireless.security.open.dynamicdatastore.IDynamicDataStoreComponent;
import com.alibaba.wireless.security.open.initialize.C3508a;
import com.alibaba.wireless.security.open.initialize.C3510c;
import com.alibaba.wireless.security.open.initialize.IInitializeComponent;
import com.alibaba.wireless.security.open.maldetection.IMalDetect;
import com.alibaba.wireless.security.open.opensdk.IOpenSDKComponent;
import com.alibaba.wireless.security.open.safetoken.ISafeTokenComponent;
import com.alibaba.wireless.security.open.securesignature.ISecureSignatureComponent;
import com.alibaba.wireless.security.open.securitybody.ISecurityBodyComponent;
import com.alibaba.wireless.security.open.simulatordetect.ISimulatorDetectComponent;
import com.alibaba.wireless.security.open.staticdataencrypt.IStaticDataEncryptComponent;
import com.alibaba.wireless.security.open.staticdatastore.IStaticDataStoreComponent;
import com.alibaba.wireless.security.open.statickeyencrypt.IStaticKeyEncryptComponent;
import com.alibaba.wireless.security.open.umid.IUMIDComponent;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class SecurityGuardManager {
    public static final /* synthetic */ int $r8$clinit = 0;

    /* JADX INFO: renamed from: c */
    private static volatile SecurityGuardManager f4563c;

    /* JADX INFO: renamed from: d */
    private static volatile IInitializeComponent f4564d;

    /* JADX INFO: renamed from: f */
    private static JSONObject f4566f;

    /* JADX INFO: renamed from: a */
    private ISGPluginManager f4568a;

    /* JADX INFO: renamed from: b */
    private final Map<Integer, Class> f4569b = new C3507a(this);

    /* JADX INFO: renamed from: e */
    private static final Object f4565e = new Object();

    /* JADX INFO: renamed from: g */
    private static Object f4567g = new Object();

    /* JADX INFO: renamed from: com.alibaba.wireless.security.open.SecurityGuardManager$a */
    public class C3507a extends HashMap<Integer, Class> {
        public C3507a(SecurityGuardManager securityGuardManager) {
            put(1, ISecureSignatureComponent.class);
            put(2, IDynamicDataStoreComponent.class);
            put(3, IStaticDataStoreComponent.class);
            put(5, IDataCollectionComponent.class);
            put(6, IStaticDataEncryptComponent.class);
            put(7, IDynamicDataEncryptComponent.class);
            put(8, ISimulatorDetectComponent.class);
            put(9, IStaticKeyEncryptComponent.class);
            put(10, IOpenSDKComponent.class);
            put(11, IUMIDComponent.class);
            put(13, IAtlasEncryptComponent.class);
            put(14, IMalDetect.class);
            put(16, ISafeTokenComponent.class);
            put(17, ISecurityBodyComponent.class);
            put(18, ICompatComponent.class);
        }
    }

    private SecurityGuardManager(ISGPluginManager iSGPluginManager) {
        this.f4568a = iSGPluginManager;
    }

    private static String getGlobalUserData() {
        String string;
        synchronized (f4567g) {
            string = f4566f.toString();
        }
        return string;
    }

    public static IInitializeComponent getInitializer() {
        return getInitializer(null);
    }

    public static IInitializeComponent getInitializer(String str) {
        if (f4564d == null) {
            synchronized (f4565e) {
                try {
                    if (f4564d == null) {
                        f4564d = new C3508a(str);
                    }
                } finally {
                }
            }
        }
        return f4564d;
    }

    public static SecurityGuardManager getInstance(Context context) throws SecException {
        return getInstance(context, null);
    }

    public static SecurityGuardManager getInstance(Context context, String str) throws SecException {
        if (f4563c == null) {
            synchronized (SecurityGuardManager.class) {
                try {
                    if (context == null) {
                        return null;
                    }
                    if (f4563c == null && getInitializer(str).initialize(context) == 0) {
                        f4563c = new SecurityGuardManager(((C3508a) getInitializer(str)).m2096a());
                    }
                } finally {
                }
            }
        }
        return f4563c;
    }

    public static boolean setGlobalUserData(String str, String str2) throws SecException {
        try {
            synchronized (f4567g) {
                try {
                    if (str == null && str2 == null) {
                        f4566f = null;
                    } else {
                        if (str == null || str2 == null) {
                            throw new SecException(118);
                        }
                        if (f4566f == null) {
                            f4566f = new JSONObject();
                        }
                        f4566f.put(str, str2);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return true;
        } catch (JSONException e) {
            throw new SecException(e.getMessage(), SecExceptionCode.SEC_ERROR_SET_GLOBAL_USER_DATA);
        }
    }

    /* JADX INFO: renamed from: a */
    public IComponent m2094a(int i) {
        try {
            return (IComponent) getInterface(this.f4569b.get(Integer.valueOf(i)));
        } catch (SecException e) {
            e.printStackTrace();
            return null;
        }
    }

    public IAtlasEncryptComponent getAtlasEncryptComp() {
        IAtlasEncryptComponent iAtlasEncryptComponent = (IAtlasEncryptComponent) m2094a(13);
        if (iAtlasEncryptComponent == null) {
            new SecException(SecExceptionCode.SEC_ERROR_ATLAS_UNSUPPORTED).printStackTrace();
        }
        return iAtlasEncryptComponent;
    }

    public ICompatComponent getCompatComp() {
        return (ICompatComponent) m2094a(18);
    }

    public IDataCollectionComponent getDataCollectionComp() {
        return (IDataCollectionComponent) m2094a(5);
    }

    public IDynamicDataEncryptComponent getDynamicDataEncryptComp() {
        return (IDynamicDataEncryptComponent) m2094a(7);
    }

    public IDynamicDataStoreComponent getDynamicDataStoreComp() {
        return (IDynamicDataStoreComponent) m2094a(2);
    }

    public <T> T getInterface(Class<T> cls) throws SecException {
        return (T) this.f4568a.getInterface(cls);
    }

    public IMalDetect getMalDetectionComp() {
        IMalDetect iMalDetect = (IMalDetect) m2094a(14);
        if (iMalDetect == null) {
            new SecException(SecExceptionCode.SEC_ERROR_MALDETECT_UNSUPPORTED).printStackTrace();
        }
        return iMalDetect;
    }

    public IOpenSDKComponent getOpenSDKComp() {
        return (IOpenSDKComponent) m2094a(10);
    }

    public String getSDKVerison() {
        return C3510c.m2106a();
    }

    public ISGPluginManager getSGPluginManager() {
        return this.f4568a;
    }

    public ISafeTokenComponent getSafeTokenComp() {
        ISafeTokenComponent iSafeTokenComponent = (ISafeTokenComponent) m2094a(16);
        if (iSafeTokenComponent == null) {
            new SecException(SecExceptionCode.SEC_ERROR_SAFETOKEN_UNKNOWN_ERR).printStackTrace();
        }
        return iSafeTokenComponent;
    }

    public ISecureSignatureComponent getSecureSignatureComp() {
        return (ISecureSignatureComponent) m2094a(1);
    }

    public ISecurityBodyComponent getSecurityBodyComp() {
        ISecurityBodyComponent iSecurityBodyComponent = (ISecurityBodyComponent) m2094a(17);
        if (iSecurityBodyComponent == null) {
            new SecException(SecExceptionCode.SEC_ERROR_SECURITYBODY_UNSUPPORTED).printStackTrace();
        }
        return iSecurityBodyComponent;
    }

    public ISimulatorDetectComponent getSimulatorDetectComp() {
        ISimulatorDetectComponent iSimulatorDetectComponent = (ISimulatorDetectComponent) m2094a(8);
        if (iSimulatorDetectComponent == null) {
            new SecException(SecExceptionCode.SEC_ERROR_SIMULATORDETECT_UNSUPPORTED).printStackTrace();
        }
        return iSimulatorDetectComponent;
    }

    public IStaticDataEncryptComponent getStaticDataEncryptComp() {
        return (IStaticDataEncryptComponent) m2094a(6);
    }

    public IStaticDataStoreComponent getStaticDataStoreComp() {
        return (IStaticDataStoreComponent) m2094a(3);
    }

    public IStaticKeyEncryptComponent getStaticKeyEncryptComp() {
        return (IStaticKeyEncryptComponent) m2094a(9);
    }

    public IUMIDComponent getUMIDComp() {
        return (IUMIDComponent) m2094a(11);
    }

    public Boolean isOpen() {
        return Boolean.TRUE;
    }
}
