package com.beizi.fusion;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.beizi.fusion.InterfaceC6169ee;
import com.beizi.fusion.InterfaceC6170ef;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.AdItemModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.NativeModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.asset.AssetModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.down.DownloadInfoModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.down.permission.PermissionModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.trace.AdTraceModel;
import com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.prefab.ScopeExpressContainer;
import com.beizi.fusion.asnp.adn.p237ad.publish.p244ad.unified.view.ASNPUnifiedExpressContainer;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.beizi.fusion.yf */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6790yf extends AbstractC6803z0 implements InterfaceC6787yc {

    /* JADX INFO: renamed from: A */
    private final String f27803A;

    /* JADX INFO: renamed from: B */
    private final String f27804B;

    /* JADX INFO: renamed from: C */
    private ASNPUnifiedExpressContainer f27805C;

    /* JADX INFO: renamed from: D */
    private Map f27806D;

    /* JADX INFO: renamed from: v */
    private final String f27807v;

    /* JADX INFO: renamed from: w */
    private final String f27808w;

    /* JADX INFO: renamed from: x */
    private final String f27809x;

    /* JADX INFO: renamed from: y */
    private final String f27810y;

    /* JADX INFO: renamed from: z */
    private final String f27811z;

    /* JADX INFO: renamed from: com.beizi.fusion.yf$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements InterfaceC6545rb {
        public a() {
        }

        @Override // com.beizi.fusion.InterfaceC6545rb
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean fetch(AssetModel assetModel, Object obj) {
            return assetModel.getVideo() != null;
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.yf$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class b implements InterfaceC6170ef.a {

        /* JADX INFO: renamed from: a */
        private final PermissionModel f27813a;

        public /* synthetic */ b(PermissionModel permissionModel, a aVar) {
            this(permissionModel);
        }

        @Override // com.beizi.fusion.InterfaceC6170ef.a
        /* JADX INFO: renamed from: a */
        public String mo21057a() {
            return this.f27813a.getDescribe();
        }

        @Override // com.beizi.fusion.InterfaceC6170ef.a
        public String getTitle() {
            return this.f27813a.getTitle();
        }

        private b(PermissionModel permissionModel) {
            this.f27813a = permissionModel;
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.yf$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class c implements InterfaceC6254he {
        private c() {
        }

        @Override // com.beizi.fusion.InterfaceC6254he
        /* JADX INFO: renamed from: a */
        public void mo21821a() {
        }

        @Override // com.beizi.fusion.InterfaceC5998ab
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo19479a(C6226ge c6226ge) {
        }

        @Override // com.beizi.fusion.InterfaceC6254he
        /* JADX INFO: renamed from: f */
        public void mo21823f() {
        }

        public /* synthetic */ c(C6790yf c6790yf, a aVar) {
            this();
        }

        @Override // com.beizi.fusion.InterfaceC6254he
        /* JADX INFO: renamed from: a */
        public void mo21822a(InterfaceC6111cb interfaceC6111cb) {
            InterfaceC6309je interfaceC6309jeMo19553d = interfaceC6111cb.mo19553d();
            if (interfaceC6309jeMo19553d instanceof InterfaceC6085bd) {
                InterfaceC6085bd interfaceC6085bd = (InterfaceC6085bd) interfaceC6309jeMo19553d;
                InterfaceC6815zc interfaceC6815zcM26214a = C6790yf.this.m26214a(interfaceC6111cb.mo19553d(), interfaceC6085bd.getInteractionType(), interfaceC6085bd.getActionType());
                if (interfaceC6815zcM26214a != null) {
                    interfaceC6085bd.bindInteractionForm(interfaceC6815zcM26214a);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.yf$d */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class d implements InterfaceC6170ef {

        /* JADX INFO: renamed from: a */
        private final DownloadInfoModel f27815a;

        public /* synthetic */ d(DownloadInfoModel downloadInfoModel, a aVar) {
            this(downloadInfoModel);
        }

        @Override // com.beizi.fusion.InterfaceC6170ef
        /* JADX INFO: renamed from: a */
        public List mo21051a() {
            a aVar = null;
            if (this.f27815a.getPermission() == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            Iterator<PermissionModel> it = this.f27815a.getPermission().iterator();
            while (it.hasNext()) {
                arrayList.add(new b(it.next(), aVar));
            }
            return arrayList;
        }

        @Override // com.beizi.fusion.InterfaceC6170ef
        /* JADX INFO: renamed from: b */
        public String mo21052b() {
            return this.f27815a.getPermissionUrl();
        }

        @Override // com.beizi.fusion.InterfaceC6170ef
        /* JADX INFO: renamed from: c */
        public String mo21053c() {
            return this.f27815a.getVersion();
        }

        @Override // com.beizi.fusion.InterfaceC6170ef
        /* JADX INFO: renamed from: d */
        public String mo21054d() {
            return this.f27815a.getAppIntroduction();
        }

        @Override // com.beizi.fusion.InterfaceC6170ef
        /* JADX INFO: renamed from: e */
        public String mo21055e() {
            return this.f27815a.getDeveloper();
        }

        @Override // com.beizi.fusion.InterfaceC6170ef
        /* JADX INFO: renamed from: f */
        public String mo21056f() {
            return this.f27815a.getPolicyUrl();
        }

        @Override // com.beizi.fusion.InterfaceC6170ef
        public String getName() {
            return this.f27815a.getName();
        }

        private d(DownloadInfoModel downloadInfoModel) {
            this.f27815a = downloadInfoModel;
        }
    }

    public C6790yf(Context context, AdItemModel adItemModel, AbstractC6138da abstractC6138da, AdTraceModel adTraceModel) {
        super(context, adItemModel, abstractC6138da, adTraceModel);
        this.f27807v = "title";
        this.f27808w = "desc";
        this.f27809x = "image";
        this.f27810y = RemoteMessageConst.Notification.ICON;
        this.f27811z = "video";
        this.f27803A = "actionText";
        this.f27804B = "adLogo";
        m26157w();
    }

    /* JADX INFO: renamed from: s */
    private void m26153s() {
    }

    /* JADX INFO: renamed from: t */
    private List m26154t() {
        NativeModel nativeModelM26213a = m26213a(this.f27861b);
        if (nativeModelM26213a != null) {
            return nativeModelM26213a.getAsset();
        }
        return null;
    }

    /* JADX INFO: renamed from: u */
    private List m26155u() {
        Map map = this.f27806D;
        return map != null ? (List) map.get("image") : Collections.EMPTY_LIST;
    }

    /* JADX INFO: renamed from: v */
    private AssetModel m26156v() {
        return (AssetModel) AbstractC6356l5.m22695a(m26154t(), null, new a());
    }

    /* JADX INFO: renamed from: w */
    private void m26157w() {
        List<AssetModel> listM26154t = m26154t();
        if (listM26154t != null) {
            this.f27806D = new HashMap();
            for (AssetModel assetModel : listM26154t) {
                String strTrim = assetModel.getId().trim();
                if (!TextUtils.isEmpty(strTrim)) {
                    switch (strTrim.charAt(0)) {
                        case '1':
                            if (assetModel.getImage() != null) {
                                Map map = this.f27806D;
                                map.put("image", m26151a((List) map.get("image"), assetModel.getImage().getUrl()));
                            }
                            break;
                        case '2':
                            if (assetModel.getVideo() != null) {
                                Map map2 = this.f27806D;
                                map2.put("video", m26151a((List) map2.get("video"), assetModel.getVideo().getUrl()));
                            }
                            break;
                        case '3':
                            if (assetModel.getTitle() != null) {
                                Map map3 = this.f27806D;
                                map3.put("title", m26151a((List) map3.get("title"), assetModel.getTitle().getText()));
                            }
                            break;
                        case '4':
                            if (assetModel.getTitle() != null) {
                                Map map4 = this.f27806D;
                                map4.put("desc", m26151a((List) map4.get("desc"), assetModel.getTitle().getText()));
                            }
                            break;
                        case '5':
                            if (assetModel.getImage() != null) {
                                Map map5 = this.f27806D;
                                map5.put(RemoteMessageConst.Notification.ICON, m26151a((List) map5.get(RemoteMessageConst.Notification.ICON), assetModel.getImage().getUrl()));
                            }
                            break;
                        case '6':
                            if (assetModel.getTitle() != null) {
                                Map map6 = this.f27806D;
                                map6.put("actionText", m26151a((List) map6.get("actionText"), assetModel.getTitle().getText()));
                            }
                            break;
                        case '7':
                            if (assetModel.getImage() != null) {
                                Map map7 = this.f27806D;
                                map7.put("adLogo", m26151a((List) map7.get("adLogo"), assetModel.getImage().getUrl()));
                            }
                            break;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: x */
    private void m26158x() {
        InterfaceC6169ee interfaceC6169eeM21050a = InterfaceC6169ee.a.m21050a(this.f27860a, this.f27862c);
        interfaceC6169eeM21050a.mo20493a(this.f27861b);
        if (interfaceC6169eeM21050a instanceof InterfaceC6785ya) {
            InterfaceC6785ya interfaceC6785ya = (InterfaceC6785ya) interfaceC6169eeM21050a;
            if (interfaceC6785ya.mo20438d() != null) {
                interfaceC6785ya.mo20438d().mo21045a(new c(this, null));
            }
        }
        if (interfaceC6169eeM21050a instanceof C6235gn) {
            ((C6235gn) interfaceC6169eeM21050a).m21581a(this.f27805C);
        }
        interfaceC6169eeM21050a.mo20495c();
    }

    @Override // com.beizi.fusion.AbstractC6803z0, com.beizi.fusion.InterfaceC6334kb
    /* JADX INFO: renamed from: b */
    public void mo22561b() {
        super.mo22561b();
        ASNPUnifiedExpressContainer aSNPUnifiedExpressContainer = this.f27805C;
        if (aSNPUnifiedExpressContainer != null) {
            aSNPUnifiedExpressContainer.onViewDestroy();
            this.f27805C.removeFromParent();
        }
    }

    @Override // com.beizi.fusion.InterfaceC6787yc
    /* JADX INFO: renamed from: c */
    public List mo26143c() {
        return m26155u();
    }

    @Override // com.beizi.fusion.InterfaceC6787yc
    /* JADX INFO: renamed from: d */
    public InterfaceC6170ef mo26144d() {
        NativeModel nativeModelM26213a = m26213a(this.f27861b);
        a aVar = null;
        if (nativeModelM26213a == null || nativeModelM26213a.getDownloadInfo() == null) {
            return null;
        }
        return new d(nativeModelM26213a.getDownloadInfo(), aVar);
    }

    @Override // com.beizi.fusion.InterfaceC6787yc
    /* JADX INFO: renamed from: g */
    public String mo26145g() {
        return m26150a("actionText");
    }

    @Override // com.beizi.fusion.InterfaceC6787yc
    public String getAdLogoUrl() {
        return m26150a("adLogo");
    }

    @Override // com.beizi.fusion.InterfaceC6787yc
    public String getDesc() {
        return m26150a("desc");
    }

    @Override // com.beizi.fusion.InterfaceC6787yc
    public String getIconUrl() {
        return m26150a(RemoteMessageConst.Notification.ICON);
    }

    @Override // com.beizi.fusion.InterfaceC6787yc
    public String getTitle() {
        return m26150a("title");
    }

    @Override // com.beizi.fusion.InterfaceC6787yc
    /* JADX INFO: renamed from: h */
    public String mo26146h() {
        return m26150a("image");
    }

    @Override // com.beizi.fusion.InterfaceC6787yc
    /* JADX INFO: renamed from: i */
    public EnumC6618u0 mo26147i() {
        return (mo26143c() == null || mo26143c().size() <= 1) ? m26156v() != null ? EnumC6618u0.PATTERN_VIDEO : EnumC6618u0.PATTERN_TEXT_IMAGE : EnumC6618u0.PATTERN_3_IMAGES;
    }

    @Override // com.beizi.fusion.InterfaceC6334kb
    /* JADX INFO: renamed from: a */
    public View mo22557a() {
        return this.f27805C;
    }

    @Override // com.beizi.fusion.InterfaceC6787yc
    /* JADX INFO: renamed from: a */
    public void mo26142a(Activity activity, ASNPUnifiedExpressContainer aSNPUnifiedExpressContainer, List list) {
        this.f27805C = aSNPUnifiedExpressContainer;
        ScopeExpressContainer.C6040d.m19752a(aSNPUnifiedExpressContainer, m26216b(this.f27861b), m26221q(), m26222r());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            m26152b((View) it.next());
        }
        m26158x();
    }

    /* JADX INFO: renamed from: b */
    private void m26152b(View view) {
        if (this.f27805C != null) {
            view.setTag(AbstractC6234gm.m21572a(this.f27860a, "scope_root_container"), this.f27805C);
            m26214a(view, "click", "click").mo24075a((Object) null);
        } else {
            m26153s();
        }
    }

    /* JADX INFO: renamed from: a */
    private String m26150a(String str) {
        List list;
        Map map = this.f27806D;
        if (map != null && (list = (List) map.get(str)) != null && !list.isEmpty()) {
            return (String) list.get(0);
        }
        return "";
    }

    /* JADX INFO: renamed from: a */
    private List m26151a(List list, String str) {
        if (list == null) {
            list = new ArrayList();
        }
        list.add(str);
        return list;
    }
}
