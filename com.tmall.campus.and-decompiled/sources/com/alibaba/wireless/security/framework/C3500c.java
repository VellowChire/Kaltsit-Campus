package com.alibaba.wireless.security.framework;

import android.content.pm.PackageInfo;
import android.content.res.AssetManager;
import com.alibaba.wireless.security.framework.utils.C3504c;
import com.alibaba.wireless.security.framework.utils.FLOG;
import com.alibaba.wireless.security.open.initialize.ISecurityGuardPlugin;

/* JADX INFO: renamed from: com.alibaba.wireless.security.framework.c */
/* JADX INFO: loaded from: classes2.dex */
public class C3500c implements ISGPluginInfo {

    /* JADX INFO: renamed from: a */
    private String f4475a;

    /* JADX INFO: renamed from: b */
    private String f4476b;

    /* JADX INFO: renamed from: c */
    private ClassLoader f4477c;

    /* JADX INFO: renamed from: d */
    private AssetManager f4478d;

    /* JADX INFO: renamed from: e */
    private C3498a f4479e;

    /* JADX INFO: renamed from: f */
    private ISecurityGuardPlugin f4480f;

    /* JADX INFO: renamed from: g */
    private ISGPluginManager f4481g;

    public C3500c(String str, ISGPluginManager iSGPluginManager, String str2, ClassLoader classLoader, C3498a c3498a, ISecurityGuardPlugin iSecurityGuardPlugin) {
        this.f4475a = str;
        this.f4481g = iSGPluginManager;
        this.f4476b = str2;
        this.f4477c = classLoader;
        this.f4479e = c3498a;
        this.f4480f = iSecurityGuardPlugin;
    }

    /* JADX INFO: renamed from: a */
    public String m2012a(String str) {
        C3498a c3498a = this.f4479e;
        PackageInfo packageInfo = c3498a.f4462c;
        return packageInfo != null ? packageInfo.applicationInfo.metaData.getString(str) : c3498a.m2001a(str);
    }

    @Override // com.alibaba.wireless.security.framework.ISGPluginInfo
    public AssetManager getAssetManager() {
        AssetManager assetManager = this.f4478d;
        if (assetManager != null) {
            return assetManager;
        }
        try {
            AssetManager assetManager2 = (AssetManager) AssetManager.class.newInstance();
            C3504c.m2073a(assetManager2).m2082a("addAssetPath", this.f4475a);
            this.f4478d = assetManager2;
            return assetManager2;
        } catch (Exception e) {
            FLOG.m2063w("", e);
            return null;
        }
    }

    @Override // com.alibaba.wireless.security.framework.ISGPluginInfo
    public ClassLoader getClassLoader() {
        return this.f4477c;
    }

    @Override // com.alibaba.wireless.security.framework.ISGPluginInfo
    public PackageInfo getPackageInfo() {
        return this.f4479e.f4462c;
    }

    @Override // com.alibaba.wireless.security.framework.ISGPluginInfo
    public String getPluginName() {
        return this.f4476b;
    }

    @Override // com.alibaba.wireless.security.framework.ISGPluginInfo
    public String getPluginPath() {
        return this.f4475a;
    }

    @Override // com.alibaba.wireless.security.framework.ISGPluginInfo
    public ISecurityGuardPlugin getSGPluginEntry() {
        return this.f4480f;
    }

    @Override // com.alibaba.wireless.security.framework.ISGPluginInfo
    public ISGPluginManager getSGPluginManager() {
        return this.f4481g;
    }

    @Override // com.alibaba.wireless.security.framework.ISGPluginInfo
    public String getVersion() {
        C3498a c3498a = this.f4479e;
        PackageInfo packageInfo = c3498a.f4462c;
        return packageInfo != null ? packageInfo.versionName : c3498a.m2001a("version");
    }
}
