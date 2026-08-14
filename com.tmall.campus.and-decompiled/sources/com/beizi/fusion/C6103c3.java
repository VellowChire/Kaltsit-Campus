package com.beizi.fusion;

import android.content.Context;
import android.text.TextUtils;
import com.beizi.fusion.C6211g;
import com.beizi.fusion.InterfaceC6336kd;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.local.AppInstallModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.cfg.root.ConfigResponseModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.cfg.root.statistics.apps.AppsModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.cfg.root.statistics.apps.pkg.PkgModel;
import com.beizi.fusion.asnp.common.analyse.model.IBaseEventReportModel;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.beizi.fusion.c3 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6103c3 extends AbstractC6306jb {

    /* JADX INFO: renamed from: com.beizi.fusion.c3$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class b implements Runnable {

        /* JADX INFO: renamed from: a */
        private final Context f23336a;

        /* JADX INFO: renamed from: b */
        private final AppsModel f23337b;

        /* JADX INFO: renamed from: com.beizi.fusion.c3$b$a */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class a implements Runnable {

            /* JADX INFO: renamed from: a */
            private final AppsModel f23338a;

            /* JADX INFO: renamed from: com.beizi.fusion.c3$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
            public class C25924a implements InterfaceC6545rb {
                public C25924a() {
                }

                @Override // com.beizi.fusion.InterfaceC6545rb
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public boolean fetch(AppInstallModel appInstallModel, String str) {
                    return appInstallModel != null && appInstallModel.getLinkId().equals(str);
                }
            }

            /* JADX INFO: renamed from: a */
            private List m20318a(List list, List list2) {
                if (list == null || list.isEmpty()) {
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    PkgModel pkgModel = (PkgModel) it.next();
                    AppInstallModel appInstallModel = (AppInstallModel) AbstractC6356l5.m22695a(list2, pkgModel.getLinkID(), new C25924a());
                    if (appInstallModel == null) {
                        appInstallModel = new AppInstallModel();
                        appInstallModel.setLinkId(pkgModel.getLinkID());
                        appInstallModel.setUpdateTime(System.currentTimeMillis());
                        appInstallModel.setInstall(AbstractC6008al.m19541c(b.this.f23336a, pkgModel.getLink()));
                    }
                    arrayList.add(appInstallModel);
                }
                return arrayList;
            }

            @Override // java.lang.Runnable
            public void run() {
                List<PkgModel> pkgModelList;
                AppsModel appsModel = this.f23338a;
                if (appsModel == null || (pkgModelList = appsModel.getPkgModelList()) == null || pkgModelList.isEmpty()) {
                    return;
                }
                int taskReport = this.f23338a.getTaskReport();
                List listM20312a = b.this.m20312a();
                if (taskReport == 1) {
                    m20320a(m20318a(pkgModelList, listM20312a));
                } else if (taskReport == 2) {
                    m20320a(b.this.m20315a(m20318a(pkgModelList, listM20312a), listM20312a));
                } else {
                    if (taskReport != 999) {
                        return;
                    }
                    m20319a(this.f23338a, m20318a(pkgModelList, listM20312a));
                }
            }

            private a(AppsModel appsModel) {
                this.f23338a = appsModel;
            }

            /* JADX INFO: renamed from: a */
            private void m20320a(List list) {
                AbstractC6479p0.m23559a(b.this.f23336a, AbstractC6479p0.m23554a(), "appInstall", AbstractC6531qo.m24037a(list));
                ((C6422n) C6450o.m23450a().m25701b(b.this.f23336a)).m23150a(list);
            }

            /* JADX INFO: renamed from: a */
            private void m20319a(AppsModel appsModel, List list) {
                String strM24778a;
                if (list == null || list.isEmpty()) {
                    return;
                }
                IBaseEventReportModel iBaseEventReportModelM22475a = AbstractC6323k0.m22475a(b.this.f23336a, EnumC6681w7.EVENT_REPORT_APP_INSTALLS_CODE, AbstractC6531qo.m24034a(AbstractC6531qo.m24036a(list, "[]")));
                String macros = appsModel.getMacros();
                if (TextUtils.isEmpty(macros)) {
                    strM24778a = "";
                } else {
                    strM24778a = AbstractC6639ul.m24778a(macros, iBaseEventReportModelM22475a.getMacrosReplaceMap());
                }
                String strMo21204b = ((InterfaceC6336kd) C6229gh.m21489a().m25701b(b.this.f23336a)).mo21204b(strM24778a, "101,1001", InterfaceC6336kd.a.AS_LAST_OR_FIRST, false);
                String reportUrl = appsModel.getReportUrl();
                if (TextUtils.isEmpty(reportUrl) || TextUtils.isEmpty(strM24778a)) {
                    return;
                }
                new C6010an(b.this.f23336a, true).m21481a(reportUrl, strMo21204b, (InterfaceC6628ua) null);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            AppsModel appsModel = this.f23337b;
            if (appsModel != null) {
                m20316a(appsModel);
            }
        }

        private b(Context context, AppsModel appsModel) {
            this.f23336a = context.getApplicationContext();
            this.f23337b = appsModel;
        }

        /* JADX INFO: renamed from: a */
        private void m20316a(AppsModel appsModel) {
            if (appsModel != null) {
                int delay = appsModel.getDelay();
                InterfaceC6251hb interfaceC6251hb = (InterfaceC6251hb) C6207fn.m21236a().m25701b(this.f23336a);
                if (interfaceC6251hb != null) {
                    interfaceC6251hb.mo21091a(new a(appsModel), delay, TimeUnit.MILLISECONDS);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public List m20312a() {
            Set setM23564c = AbstractC6479p0.m23564c(this.f23336a, AbstractC6479p0.m23554a(), "appInstall");
            if (setM23564c == null || setM23564c.isEmpty()) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            long jM23284a = AbstractC6429n6.m23284a(7);
            Iterator it = setM23564c.iterator();
            while (it.hasNext()) {
                JSONObject jSONObjectM23793c = AbstractC6495pg.m23793c((String) it.next());
                if (jSONObjectM23793c != null) {
                    AppInstallModel appInstallModel = new AppInstallModel(jSONObjectM23793c);
                    long updateTime = appInstallModel.getUpdateTime();
                    if (updateTime > 0 && updateTime > jM23284a) {
                        arrayList.add(appInstallModel);
                    }
                }
            }
            return arrayList;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public List m20315a(List list, List list2) {
            if (list == null || list.isEmpty()) {
                return list2;
            }
            HashSet hashSet = new HashSet();
            hashSet.addAll(list);
            hashSet.addAll(list2);
            return new ArrayList(hashSet);
        }
    }

    public C6103c3(Context context) {
        super(context);
    }

    @Override // com.beizi.fusion.AbstractC6306jb
    /* JADX INFO: renamed from: a */
    public void mo20311a(ConfigResponseModel configResponseModel, C6211g.a aVar) {
        AppsModel appsModel;
        InterfaceC6251hb interfaceC6251hb;
        if (configResponseModel == null || configResponseModel.getStatistics() == null || (appsModel = configResponseModel.getStatistics().getAppsModel()) == null || (interfaceC6251hb = (InterfaceC6251hb) C6207fn.m21236a().m25701b(this.f24781a)) == null) {
            return;
        }
        interfaceC6251hb.mo21090a(new b(this.f24781a, appsModel));
    }
}
