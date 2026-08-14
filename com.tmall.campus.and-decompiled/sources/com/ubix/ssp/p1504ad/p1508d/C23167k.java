package com.ubix.ssp.p1504ad.p1508d;

import com.ubix.ssp.open.ParamsReview;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ubix.ssp.ad.d.k */
/* JADX INFO: loaded from: classes7.dex */
public class C23167k extends ParamsReview {

    /* JADX INFO: renamed from: a */
    private ArrayList<String> f71928a;

    /* JADX INFO: renamed from: b */
    private boolean f71929b;

    /* JADX INFO: renamed from: c */
    private String f71930c;

    /* JADX INFO: renamed from: d */
    private String f71931d;

    /* JADX INFO: renamed from: e */
    private String f71932e;

    private C23167k(ArrayList<String> arrayList, boolean z, String str, String str2, String str3) {
        new ArrayList();
        this.f71928a = arrayList;
        this.f71929b = z;
        this.f71930c = str;
        this.f71931d = str2;
        this.f71932e = str3;
    }

    /* JADX INFO: renamed from: a */
    public static ParamsReview m79022a(ArrayList<String> arrayList, boolean z, String str, String str2, String str3) {
        return new C23167k(arrayList, z, str, str2, str3);
    }

    @Override // com.ubix.ssp.open.ParamsReview
    public String getCreativeId() {
        return this.f71932e;
    }

    @Override // com.ubix.ssp.open.ParamsReview
    public String getDesc() {
        return this.f71931d;
    }

    @Override // com.ubix.ssp.open.ParamsReview
    public String getTitle() {
        return this.f71930c;
    }

    @Override // com.ubix.ssp.open.ParamsReview
    public String getUrl() {
        return this.f71928a.isEmpty() ? "" : this.f71928a.get(0);
    }

    @Override // com.ubix.ssp.open.ParamsReview
    public ArrayList<String> getUrlList() {
        return this.f71928a;
    }

    @Override // com.ubix.ssp.open.ParamsReview
    public boolean isVideo() {
        return this.f71929b;
    }
}
