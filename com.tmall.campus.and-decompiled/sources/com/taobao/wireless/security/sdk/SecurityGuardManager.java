package com.taobao.wireless.security.sdk;

import android.content.Context;
import com.alibaba.wireless.security.open.SecException;
import com.taobao.wireless.security.sdk.atlasencrypt.IAtlasEncryptComponent;
import com.taobao.wireless.security.sdk.datacollection.IDataCollectionComponent;
import com.taobao.wireless.security.sdk.dynamicdataencrypt.IDynamicDataEncryptComponent;
import com.taobao.wireless.security.sdk.dynamicdatastore.IDynamicDataStoreComponent;
import com.taobao.wireless.security.sdk.initialize.C21052a;
import com.taobao.wireless.security.sdk.initialize.IInitializeComponent;
import com.taobao.wireless.security.sdk.rootdetect.IRootDetectComponent;
import com.taobao.wireless.security.sdk.safetoken.ISafeTokenComponent;
import com.taobao.wireless.security.sdk.securesignature.ISecureSignatureComponent;
import com.taobao.wireless.security.sdk.securityDNS.ISecurityDNSComponent;
import com.taobao.wireless.security.sdk.securitybody.ISecurityBodyComponent;
import com.taobao.wireless.security.sdk.simulatordetect.ISimulatorDetectComponent;
import com.taobao.wireless.security.sdk.staticdataencrypt.IStaticDataEncryptComponent;
import com.taobao.wireless.security.sdk.staticdatastore.IStaticDataStoreComponent;
import java.lang.reflect.GenericDeclaration;

/* JADX INFO: loaded from: classes7.dex */
public class SecurityGuardManager {
    public static final /* synthetic */ int $r8$clinit = 0;

    /* JADX INFO: renamed from: b */
    private static volatile SecurityGuardManager f71346b;

    /* JADX INFO: renamed from: c */
    private static volatile IInitializeComponent f71347c;

    /* JADX INFO: renamed from: d */
    private static final Object f71348d = new Object();

    /* JADX INFO: renamed from: a */
    private com.alibaba.wireless.security.open.SecurityGuardManager f71349a;

    private SecurityGuardManager(Context context) {
        try {
            this.f71349a = com.alibaba.wireless.security.open.SecurityGuardManager.getInstance(context);
        } catch (SecException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    private <T> T m78625a(Class<T> cls) {
        try {
            com.alibaba.wireless.security.open.SecurityGuardManager securityGuardManager = this.f71349a;
            if (securityGuardManager != null) {
                return (T) securityGuardManager.getInterface(cls);
            }
            return null;
        } catch (SecException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static IInitializeComponent getInitializer() {
        if (f71347c == null) {
            synchronized (f71348d) {
                try {
                    if (f71347c == null) {
                        f71347c = new C21052a();
                    }
                } finally {
                }
            }
        }
        return f71347c;
    }

    public static SecurityGuardManager getInstance(Context context) {
        if (f71346b == null) {
            synchronized (SecurityGuardManager.class) {
                try {
                    if (context == null) {
                        return null;
                    }
                    if (f71346b == null && getInitializer().initialize(context) == 0) {
                        f71346b = new SecurityGuardManager(context);
                    }
                } finally {
                }
            }
        }
        return f71346b;
    }

    public IAtlasEncryptComponent getAtlasEncryptComp() {
        return (IAtlasEncryptComponent) getComponent(15);
    }

    public IComponent getComponent(int i) {
        GenericDeclaration genericDeclaration;
        if (i == 1) {
            genericDeclaration = ISecureSignatureComponent.class;
        } else if (i == 2) {
            genericDeclaration = IDynamicDataStoreComponent.class;
        } else if (i == 15) {
            genericDeclaration = IAtlasEncryptComponent.class;
        } else if (i != 16) {
            switch (i) {
                case 4:
                    genericDeclaration = IStaticDataStoreComponent.class;
                    break;
                case 5:
                    genericDeclaration = IRootDetectComponent.class;
                    break;
                case 6:
                    genericDeclaration = IDataCollectionComponent.class;
                    break;
                case 7:
                    genericDeclaration = IStaticDataEncryptComponent.class;
                    break;
                case 8:
                    genericDeclaration = ISecurityBodyComponent.class;
                    break;
                case 9:
                    genericDeclaration = IDynamicDataEncryptComponent.class;
                    break;
                case 10:
                    genericDeclaration = ISimulatorDetectComponent.class;
                    break;
                case 11:
                    genericDeclaration = ISecurityDNSComponent.class;
                    break;
                default:
                    return null;
            }
        } else {
            genericDeclaration = ISafeTokenComponent.class;
        }
        return (IComponent) m78625a(genericDeclaration);
    }

    public IDataCollectionComponent getDataCollectionComp() {
        return (IDataCollectionComponent) getComponent(6);
    }

    public IDynamicDataEncryptComponent getDynamicDataEncryptComp() {
        return (IDynamicDataEncryptComponent) getComponent(9);
    }

    public IDynamicDataStoreComponent getDynamicDataStoreComp() {
        return (IDynamicDataStoreComponent) getComponent(2);
    }

    public <T> T getInterface(Class<T> cls) {
        try {
            return (T) this.f71349a.getInterface(cls);
        } catch (SecException e) {
            e.printStackTrace();
            return null;
        }
    }

    public IRootDetectComponent getRootDetectComp() {
        return (IRootDetectComponent) getComponent(5);
    }

    public String getSDKVerison() {
        com.alibaba.wireless.security.open.SecurityGuardManager securityGuardManager = this.f71349a;
        if (securityGuardManager != null) {
            return securityGuardManager.getSDKVerison();
        }
        return null;
    }

    public ISafeTokenComponent getSafeTokenComp() {
        return (ISafeTokenComponent) getComponent(16);
    }

    public ISecureSignatureComponent getSecureSignatureComp() {
        return (ISecureSignatureComponent) getComponent(1);
    }

    public ISecurityBodyComponent getSecurityBodyComp() {
        return (ISecurityBodyComponent) getComponent(8);
    }

    public ISecurityDNSComponent getSecurityDNSComp() {
        return (ISecurityDNSComponent) getComponent(11);
    }

    public ISimulatorDetectComponent getSimulatorDetectComp() {
        return (ISimulatorDetectComponent) getComponent(10);
    }

    public IStaticDataEncryptComponent getStaticDataEncryptComp() {
        return (IStaticDataEncryptComponent) getComponent(7);
    }

    public IStaticDataStoreComponent getStaticDataStoreComp() {
        return (IStaticDataStoreComponent) getComponent(4);
    }

    public Boolean isOpen() {
        return Boolean.FALSE;
    }
}
