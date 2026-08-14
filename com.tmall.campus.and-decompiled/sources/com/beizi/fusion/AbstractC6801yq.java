package com.beizi.fusion;

import android.content.Context;
import android.text.TextUtils;
import com.anythink.core.basead.p104a.C4468e;
import com.beizi.fusion.model.AdPlusConfig;
import com.beizi.fusion.model.RequestInfo;
import com.beizi.fusion.model.ResponseInfo;
import com.beizi.p235ad.model.BeiZiLocation;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.beizi.fusion.yq */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6801yq {

    /* JADX INFO: renamed from: a */
    private static boolean f27857a;

    /* JADX INFO: renamed from: com.beizi.fusion.yq$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a extends AbstractC6621u3 {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f27858a;

        public a(Context context) {
            this.f27858a = context;
        }

        @Override // com.beizi.fusion.AbstractC6621u3
        /* JADX INFO: renamed from: a */
        public String mo24711a() {
            try {
                if (RequestInfo.getInstance(this.f27858a).getDevInfo() != null) {
                    String oaid = RequestInfo.getInstance(this.f27858a).getDevInfo().getOaid();
                    if (!TextUtils.isEmpty(oaid)) {
                        return oaid;
                    }
                    String customOaid = RequestInfo.getInstance(this.f27858a).getCustomOaid();
                    if (!TextUtils.isEmpty(customOaid)) {
                        return customOaid;
                    }
                }
            } catch (Exception unused) {
            }
            return super.mo24711a();
        }

        @Override // com.beizi.fusion.AbstractC6621u3
        /* JADX INFO: renamed from: b */
        public BeiZiLocation mo24712b() {
            return BeiZis.getCustomController() != null ? BeiZis.getCustomController().getLocation() : super.mo24712b();
        }

        @Override // com.beizi.fusion.AbstractC6621u3
        /* JADX INFO: renamed from: c */
        public boolean mo24713c() {
            return BeiZis.getCustomController() != null ? BeiZis.getCustomController().isCanUseLocation() : super.mo24713c();
        }

        @Override // com.beizi.fusion.AbstractC6621u3
        /* JADX INFO: renamed from: d */
        public boolean mo24714d() {
            return BeiZis.getCustomController() != null ? !AbstractC6149dl.m20767b() && BeiZis.getCustomController().isCanUseOaid() : super.mo24714d();
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m26190a(Context context, String str) {
        if (f27857a) {
            return;
        }
        try {
            m26189a(context);
            AbstractC6593t3.m24555a(context, str, new a(context));
            AbstractC6593t3.m24562e(C6633uf.m24733a().m24736b(context.getApplicationContext()));
            f27857a = true;
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m26191b(Context context, String str) {
        try {
            m26190a(context.getApplicationContext(), str);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m26189a(Context context) {
        String strM21597a;
        try {
            AdPlusConfig adPlusConfig = ResponseInfo.getInstance(context).getAdPlusConfig();
            if (adPlusConfig != null) {
                List<String> h5RedirectBlackList = adPlusConfig.getH5RedirectBlackList();
                if (h5RedirectBlackList == null || h5RedirectBlackList.size() <= 0) {
                    h5RedirectBlackList = new ArrayList<>();
                    h5RedirectBlackList.add(C4468e.f10428e);
                }
                AbstractC6593t3.m24556a(h5RedirectBlackList);
            }
            if (adPlusConfig != null && !TextUtils.isEmpty(adPlusConfig.getAdUrl()) && adPlusConfig.getAdUrl().startsWith("http")) {
                strM21597a = adPlusConfig.getAdUrl();
            } else {
                strM21597a = AbstractC6243h3.m21597a(BeiZis.getTransferProtocol() ? "aHR0cHM6Ly9hcGktaHRwLmJlaXppLmJpei9tYi9zZGswL2pzb24=" : "aHR0cDovL2FwaS5odHAuYWQtc2NvcGUuY29tLmNuOjQ1NjAwL21iL3NkazAvanNvbg==");
                if (TextUtils.isEmpty(strM21597a)) {
                    return;
                }
            }
            if (!TextUtils.isEmpty(strM21597a)) {
                AbstractC6593t3.m24558b(strM21597a);
            }
            if (adPlusConfig != null) {
                String rwReqUrl = adPlusConfig.getRwReqUrl();
                if (!TextUtils.isEmpty(rwReqUrl)) {
                    AbstractC6593t3.m24560c(rwReqUrl);
                }
                String unReqUrl = adPlusConfig.getUnReqUrl();
                if (TextUtils.isEmpty(unReqUrl)) {
                    return;
                }
                AbstractC6593t3.m24561d(unReqUrl);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m26188a(Context context, String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            m26191b(context, str);
            return AbstractC6593t3.m24554a(str2);
        }
        C6076b4.m20076j().m20080a(context);
        return new C6793yi().m26168a(AbstractC6558ro.m24326a(), false);
    }
}
