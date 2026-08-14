package com.baidu.mobads.sdk.internal;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.mobads.sdk.api.BaiduNativeManager;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.baidu.mobads.sdk.api.NativeResponse;
import com.baidu.mobads.sdk.api.RequestParameters;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.g */
/* JADX INFO: loaded from: classes2.dex */
public class C5796g {

    /* JADX INFO: renamed from: a */
    private C5788dg f21633a;

    /* JADX INFO: renamed from: b */
    private String f21634b;

    /* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.g$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo17908a();

        /* JADX INFO: renamed from: a */
        void mo17909a(int i, String str, NativeResponse nativeResponse);

        /* JADX INFO: renamed from: a */
        void mo17910a(NativeResponse nativeResponse);

        /* JADX INFO: renamed from: a */
        void mo17911a(NativeResponse nativeResponse, int i);

        /* JADX INFO: renamed from: a */
        void mo17912a(List<NativeResponse> list);

        /* JADX INFO: renamed from: b */
        void mo17913b();

        /* JADX INFO: renamed from: b */
        void mo17914b(int i, String str, NativeResponse nativeResponse);

        /* JADX INFO: renamed from: b */
        void mo17915b(NativeResponse nativeResponse);

        /* JADX INFO: renamed from: c */
        void mo17916c();
    }

    /* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.g$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo17952a(NativeResponse nativeResponse);
    }

    public C5796g(Context context, String str, a aVar, boolean z, int i) {
        this(context, aVar, new C5788dg(context, str, "feed", z, i));
    }

    public C5796g(Context context, String str, BaiduNativeManager.ExpressAdListener expressAdListener, boolean z, int i) {
        C5788dg c5788dg = new C5788dg(context, str, "feed", z, i);
        this.f21633a = c5788dg;
        c5788dg.m18484a(expressAdListener);
        this.f21633a.m18480a(1);
    }

    public C5796g(Context context, String str, BaiduNativeManager.EntryAdListener entryAdListener, boolean z, int i) {
        C5788dg c5788dg = new C5788dg(context, str, IAdInterListener.AdProdType.PRODUCT_SONES, z, i);
        this.f21633a = c5788dg;
        c5788dg.m18483a(entryAdListener);
    }

    public C5796g(Context context, String str, a aVar, boolean z, int i, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            if (str2.equals(IAdInterListener.AdProdType.PRODUCT_INSITE)) {
                this.f21633a = new C5788dg(context, str, IAdInterListener.AdProdType.PRODUCT_INSITE, z, i);
            } else if (str2.equals(IAdInterListener.AdProdType.PRODUCT_SUG)) {
                this.f21633a = new C5788dg(context, str, IAdInterListener.AdProdType.PRODUCT_SUG, z, i);
            } else if (str2.equals(IAdInterListener.AdProdType.PRODUCT_PREROLL)) {
                this.f21633a = new C5788dg(context, str, "video", z, i);
            } else {
                this.f21633a = new C5788dg(context, str, "feed", z, i);
            }
        }
        this.f21633a.m18486a(aVar);
    }

    public C5796g(Context context, a aVar, C5788dg c5788dg) {
        this.f21633a = c5788dg;
        c5788dg.m18486a(aVar);
    }

    /* JADX INFO: renamed from: a */
    public void m18548a() {
        C5788dg c5788dg = this.f21633a;
        if (c5788dg != null) {
            c5788dg.m18225p();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m18550a(b bVar) {
        C5788dg c5788dg = this.f21633a;
        if (c5788dg != null) {
            c5788dg.m18487a(bVar);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m18552a(boolean z) {
        C5788dg c5788dg = this.f21633a;
        if (c5788dg != null) {
            c5788dg.m18493c(z);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m18556b(boolean z) {
        C5788dg c5788dg = this.f21633a;
        if (c5788dg != null) {
            c5788dg.m18494d(z);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m18549a(int i) {
        C5788dg c5788dg = this.f21633a;
        if (c5788dg != null) {
            c5788dg.f21283r = i;
        }
    }

    /* JADX INFO: renamed from: c */
    public void m18557c(boolean z) {
        C5788dg c5788dg = this.f21633a;
        if (c5788dg != null) {
            c5788dg.m18491b(z);
        }
    }

    /* JADX INFO: renamed from: a */
    public String m18547a(RequestParameters requestParameters) {
        if (this.f21633a == null) {
            return null;
        }
        if (requestParameters == null) {
            requestParameters = new RequestParameters.Builder().build();
        }
        this.f21633a.m18212h(this.f21634b);
        this.f21633a.m18485a(requestParameters);
        return this.f21633a.m18220l();
    }

    /* JADX INFO: renamed from: a */
    public void m18551a(String str) {
        C5788dg c5788dg = this.f21633a;
        if (c5788dg != null) {
            c5788dg.m18199b(str);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m18553b() {
        m18554b((RequestParameters) null);
    }

    /* JADX INFO: renamed from: b */
    public void m18554b(RequestParameters requestParameters) {
        if (requestParameters == null) {
            requestParameters = new RequestParameters.Builder().build();
        }
        C5788dg c5788dg = this.f21633a;
        if (c5788dg != null) {
            c5788dg.m18212h(this.f21634b);
        }
        this.f21633a.m18485a(requestParameters);
        this.f21633a.mo17923a();
    }

    /* JADX INFO: renamed from: b */
    public void m18555b(String str) {
        this.f21634b = str;
    }
}
