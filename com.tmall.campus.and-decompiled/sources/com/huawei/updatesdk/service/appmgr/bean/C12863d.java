package com.huawei.updatesdk.service.appmgr.bean;

import android.content.Context;
import android.content.pm.PackageInfo;
import com.huawei.updatesdk.p860a.p861a.p866d.p867h.C12805b;
import com.huawei.updatesdk.p860a.p861a.p866d.p867h.C12806c;
import com.huawei.updatesdk.p860a.p869b.p870a.C12810a;
import com.huawei.updatesdk.p860a.p869b.p872c.p873c.AbstractC12816b;
import com.huawei.updatesdk.p874b.p878b.C12824a;
import com.huawei.updatesdk.p874b.p878b.C12826c;
import com.huawei.updatesdk.p874b.p879c.C12829b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.huawei.updatesdk.service.appmgr.bean.d */
/* JADX INFO: loaded from: classes5.dex */
public class C12863d extends C12826c {
    public static final String APIMETHOD = "client.updateCheck";
    public static final int DEFAULT_UPGRADE_RESULT = 0;
    public static final int FULL_UPGRADE_RESULT = 1;
    public static final int INSTALL_CHECK_DEFAULT = 0;
    private String agVersion_;
    private C12805b deviceSpecParams_;
    private int getSafeGame_;
    private int gmsSupport_;

    @SDKNetTransmission
    private int hardwareType;
    private int installCheck_;
    private int isFullUpgrade_;

    @SDKNetTransmission
    private int isUpdateSdk;

    @SDKNetTransmission
    private String locale;
    private int mapleVer_;
    private String packageName_;
    private a pkgInfo_;
    private String serviceCountry_;

    @SDKNetTransmission
    private int serviceType;
    private int supportMaple_;
    private int versionCode_;
    private String version_;

    /* JADX INFO: renamed from: com.huawei.updatesdk.service.appmgr.bean.d$a */
    public static class a extends AbstractC12816b {
        private List<Param> params_;

        /* JADX INFO: renamed from: a */
        public void m57946a(List<Param> list) {
            this.params_ = list;
        }
    }

    public C12863d() {
        this.serviceType = 0;
        this.isUpdateSdk = 1;
        this.installCheck_ = 0;
        this.isFullUpgrade_ = 0;
        this.getSafeGame_ = 1;
        this.supportMaple_ = 0;
        this.locale = null;
        Context contextM57718a = C12810a.m57717c().m57718a();
        m57752a(APIMETHOD);
        m57754b("1.2");
        this.locale = C12806c.m57702h();
        m57945g(C12806c.m57703h(contextM57718a));
        m57943f(C12806c.m57701g(contextM57718a));
        m57935a(C12806c.m57705i(contextM57718a) ? 1 : 0);
        m57942e(C12810a.m57717c().m57718a().getPackageName());
        m57944f(C12824a.m57791d().m57792a());
        m57941e(C12806c.m57694d().m57706a());
        m57938c(C12806c.m57694d().m57708b());
        this.deviceSpecParams_ = new C12805b.b(contextM57718a).m57682a(true).m57683a();
        this.hardwareType = C12829b.m57816a().mo57811b();
    }

    public C12863d(List<Param> list) {
        this();
        a aVar = new a();
        aVar.m57946a(list);
        m57936a(aVar);
    }

    /* JADX INFO: renamed from: a */
    public static C12863d m57934a(List<PackageInfo> list) {
        C12863d c12863d = new C12863d();
        a aVar = new a();
        c12863d.m57936a(aVar);
        ArrayList arrayList = new ArrayList();
        aVar.m57946a(arrayList);
        Iterator<PackageInfo> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new Param(it.next()));
        }
        return c12863d;
    }

    /* JADX INFO: renamed from: a */
    public void m57935a(int i) {
        this.gmsSupport_ = i;
    }

    /* JADX INFO: renamed from: a */
    public void m57936a(a aVar) {
        this.pkgInfo_ = aVar;
    }

    /* JADX INFO: renamed from: b */
    public void m57937b(int i) {
        this.installCheck_ = i;
    }

    /* JADX INFO: renamed from: c */
    public void m57938c(int i) {
        this.mapleVer_ = i;
    }

    /* JADX INFO: renamed from: d */
    public void m57939d(int i) {
        this.serviceType = i;
    }

    /* JADX INFO: renamed from: d */
    public void m57940d(String str) {
        this.agVersion_ = str;
    }

    /* JADX INFO: renamed from: e */
    public void m57941e(int i) {
        this.supportMaple_ = i;
    }

    /* JADX INFO: renamed from: e */
    public void m57942e(String str) {
        this.packageName_ = str;
    }

    /* JADX INFO: renamed from: f */
    public void m57943f(int i) {
        this.versionCode_ = i;
    }

    /* JADX INFO: renamed from: f */
    public void m57944f(String str) {
        this.serviceCountry_ = str;
    }

    /* JADX INFO: renamed from: g */
    public void m57945g(String str) {
        this.version_ = str;
    }
}
