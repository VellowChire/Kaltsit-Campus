package com.beizi.fusion;

import android.content.Context;
import android.text.TextUtils;
import android.util.ArrayMap;
import com.beizi.fusion.InterfaceC6544ra;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.AdItemModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.creative.CreativeModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.NativeModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.asset.AssetModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.down.DownloadInfoModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.income.speed.SpeedModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.RenderModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.view.ViewModel;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.beizi.fusion.zl */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6824zl implements InterfaceC6544ra {

    /* JADX INFO: renamed from: a */
    private final InterfaceC6544ra.a f28025a;

    /* JADX INFO: renamed from: b */
    private final NativeModel f28026b;

    /* JADX INFO: renamed from: c */
    private final CreativeModel f28027c;

    /* JADX INFO: renamed from: d */
    private final Context f28028d;

    /* JADX INFO: renamed from: e */
    private Map f28029e;

    /* JADX INFO: renamed from: f */
    private InterfaceC6111cb f28030f;

    /* JADX INFO: renamed from: g */
    private boolean f28031g = false;

    /* JADX INFO: renamed from: h */
    private JSONArray f28032h;

    /* JADX INFO: renamed from: com.beizi.fusion.zl$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements InterfaceC6545rb {
        public a() {
        }

        @Override // com.beizi.fusion.InterfaceC6545rb
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean fetch(AssetModel assetModel, String str) {
            if (assetModel == null) {
                return false;
            }
            String id = assetModel.getId();
            if (TextUtils.isEmpty(id)) {
                return false;
            }
            return id.equals(str);
        }
    }

    public C6824zl(Context context, AdItemModel adItemModel, InterfaceC6544ra.a aVar) {
        this.f28028d = context;
        this.f28026b = adItemModel.getNativeModel();
        this.f28027c = adItemModel.getCreativeModel();
        this.f28025a = aVar;
        m26355a(true);
    }

    /* JADX INFO: renamed from: a */
    private void m26355a(boolean z) {
        InterfaceC6544ra.a aVar;
        this.f28029e = new ArrayMap();
        NativeModel nativeModel = this.f28026b;
        if (nativeModel != null) {
            this.f28032h = AbstractC6495pg.m23780a(nativeModel.asJsonObject(), NativeModel.JSON_KEY_SCHEME);
            List render = z ? this.f28026b.getRender() : null;
            if ((render == null || render.isEmpty()) && (aVar = this.f28025a) != null) {
                render = aVar.mo20496a(this.f28026b.getRenderId());
            }
            m26353a(this.f28028d, render, this.f28026b.getAsset(), this.f28026b.getIncome() != null ? this.f28026b.getIncome().getSpeedModel() : null, this.f28026b.getLink() != null && this.f28026b.getLink().getInteractType() == 1, this.f28026b.getDownloadInfo());
        }
    }

    @Override // com.beizi.fusion.InterfaceC6544ra
    /* JADX INFO: renamed from: b */
    public void mo24120b() {
    }

    @Override // com.beizi.fusion.InterfaceC6544ra
    /* JADX INFO: renamed from: c */
    public void mo24121c() {
        if (this.f28025a != null) {
            m26355a(false);
        } else {
            this.f28031g = false;
        }
    }

    @Override // com.beizi.fusion.InterfaceC6544ra
    /* JADX INFO: renamed from: d */
    public String mo24122d() {
        JSONArray jSONArray = this.f28032h;
        String string = jSONArray != null ? jSONArray.toString() : "";
        this.f28032h = null;
        return string;
    }

    @Override // com.beizi.fusion.InterfaceC6544ra
    /* JADX INFO: renamed from: e */
    public boolean mo24123e() {
        return this.f28031g;
    }

    @Override // com.beizi.fusion.InterfaceC6544ra
    /* JADX INFO: renamed from: f */
    public InterfaceC6111cb mo24124f() {
        return this.f28030f;
    }

    @Override // com.beizi.fusion.InterfaceC6544ra
    /* JADX INFO: renamed from: g */
    public int mo24125g() {
        Map map = this.f28029e;
        if (map != null) {
            return map.size();
        }
        return 0;
    }

    /* JADX INFO: renamed from: a */
    private void m26353a(Context context, List list, List list2, SpeedModel speedModel, boolean z, DownloadInfoModel downloadInfoModel) {
        AssetModel assetModel;
        if (list != null && !list.isEmpty()) {
            Collections.sort(list, AbstractC6768xl.m25738b());
            for (int i = 0; i < list.size(); i++) {
                RenderModel renderModel = (RenderModel) list.get(i);
                if (renderModel != null && !TextUtils.isEmpty(renderModel.getId())) {
                    String controlType = renderModel.getViewModel() != null ? renderModel.getViewModel().getControlType() : "";
                    InterfaceC6309je interfaceC6309jeM22155a = AbstractC6290in.m22155a(context, controlType, renderModel.getInteractionModel() != null ? renderModel.getInteractionModel().getBindEvent() : "");
                    if (interfaceC6309jeM22155a instanceof InterfaceC6365le) {
                        ((InterfaceC6365le) interfaceC6309jeM22155a).setRenderWithDownload(z);
                    }
                    if (interfaceC6309jeM22155a instanceof InterfaceC6337ke) {
                        ((InterfaceC6337ke) interfaceC6309jeM22155a).bindRenderSpeedPriority(speedModel);
                    }
                    C6009am c6009am = new C6009am(interfaceC6309jeM22155a, renderModel, this.f28029e, i);
                    String superView = renderModel.getSuperView();
                    if (!TextUtils.isEmpty(superView) && this.f28029e.containsKey(superView)) {
                        InterfaceC6111cb interfaceC6111cb = (InterfaceC6111cb) this.f28029e.get(superView);
                        if (interfaceC6111cb != null) {
                            AbstractC6556rm.m24192a("RenderHierarchy", String.format("当前model (%s) 的 父节点 (%s) 存在. 设置父子节点关系...", renderModel.getId(), superView));
                            interfaceC6111cb.mo19548a(c6009am);
                            c6009am.m19550b(interfaceC6111cb);
                        }
                    } else {
                        this.f28030f = c6009am;
                    }
                    c6009am.m19551c(this.f28030f);
                    if (renderModel.getViewModel() != null) {
                        m26354a(controlType, renderModel.getViewModel());
                        String assetsId = renderModel.getViewModel().getAssetsId();
                        if (!TextUtils.isEmpty(assetsId) && (assetModel = (AssetModel) AbstractC6356l5.m22695a(list2, assetsId, new a())) != null) {
                            c6009am.m19547a(assetModel);
                        }
                    }
                    if (interfaceC6309jeM22155a instanceof InterfaceC6140dc) {
                        ((InterfaceC6140dc) interfaceC6309jeM22155a).bindDownloadInfo(downloadInfoModel);
                    }
                }
            }
            this.f28031g = true;
            return;
        }
        this.f28031g = false;
    }

    /* JADX INFO: renamed from: a */
    private void m26354a(String str, ViewModel viewModel) {
        CreativeModel creativeModel;
        if (!"tag".equalsIgnoreCase(str) || (creativeModel = this.f28027c) == null) {
            return;
        }
        viewModel.setCMD5(creativeModel.getMaterialID());
    }

    @Override // com.beizi.fusion.InterfaceC6544ra
    /* JADX INFO: renamed from: a */
    public InterfaceC6111cb mo24119a(String str) {
        Map map = this.f28029e;
        if (map == null || !map.containsKey(str)) {
            return null;
        }
        return (InterfaceC6111cb) this.f28029e.get(str);
    }
}
