package com.beizi.fusion;

import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.asset.AssetModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.asset.type.ImageModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.asset.type.VideoModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.RenderModel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.beizi.fusion.am */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6009am implements InterfaceC6111cb {

    /* JADX INFO: renamed from: a */
    private final int f22793a;

    /* JADX INFO: renamed from: b */
    private InterfaceC6111cb f22794b;

    /* JADX INFO: renamed from: d */
    private InterfaceC6111cb f22796d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC6309je f22797e;

    /* JADX INFO: renamed from: f */
    private final InterfaceC6282ie f22798f;

    /* JADX INFO: renamed from: h */
    private final Map f22800h;

    /* JADX INFO: renamed from: g */
    private boolean f22799g = false;

    /* JADX INFO: renamed from: c */
    private final Map f22795c = new HashMap();

    public C6009am(InterfaceC6309je interfaceC6309je, RenderModel renderModel, Map map, int i) {
        this.f22797e = interfaceC6309je;
        interfaceC6309je.setScopeViewID(renderModel.getId());
        interfaceC6309je.bindRenderModel(renderModel);
        this.f22800h = map;
        map.put(mo19549b(), this);
        this.f22798f = new C6094bm(interfaceC6309je.getContext(), renderModel.getLayoutModel(), this, renderModel.getSuperView());
        this.f22793a = i;
    }

    @Override // com.beizi.fusion.InterfaceC6111cb
    /* JADX INFO: renamed from: a */
    public void mo19548a(InterfaceC6111cb interfaceC6111cb) {
        this.f22795c.put(interfaceC6111cb.mo19549b(), interfaceC6111cb);
    }

    /* JADX INFO: renamed from: b */
    public void m19550b(InterfaceC6111cb interfaceC6111cb) {
        this.f22794b = interfaceC6111cb;
    }

    /* JADX INFO: renamed from: c */
    public void m19551c(InterfaceC6111cb interfaceC6111cb) {
        this.f22796d = interfaceC6111cb;
    }

    @Override // com.beizi.fusion.InterfaceC6111cb
    /* JADX INFO: renamed from: d */
    public InterfaceC6309je mo19553d() {
        return this.f22797e;
    }

    @Override // com.beizi.fusion.InterfaceC6111cb
    /* JADX INFO: renamed from: e */
    public InterfaceC6111cb mo19554e() {
        return this.f22794b;
    }

    @Override // com.beizi.fusion.InterfaceC6111cb
    /* JADX INFO: renamed from: f */
    public int mo19555f() {
        return this.f22793a;
    }

    /* JADX INFO: renamed from: g */
    public int m19556g() {
        Map map = this.f22795c;
        if (map != null) {
            return map.size();
        }
        return 0;
    }

    /* JADX INFO: renamed from: h */
    public List m19557h() {
        Map map = this.f22795c;
        if (map == null || map.isEmpty()) {
            return null;
        }
        return new ArrayList(this.f22795c.values());
    }

    /* JADX INFO: renamed from: i */
    public Map m19558i() {
        return this.f22800h;
    }

    @Override // com.beizi.fusion.InterfaceC6111cb
    /* JADX INFO: renamed from: a */
    public InterfaceC6282ie mo19546a() {
        return this.f22798f;
    }

    @Override // com.beizi.fusion.InterfaceC6111cb
    /* JADX INFO: renamed from: b */
    public String mo19549b() {
        return this.f22797e.getScopeViewID();
    }

    @Override // com.beizi.fusion.InterfaceC6111cb
    /* JADX INFO: renamed from: c */
    public boolean mo19552c() {
        return this.f22799g;
    }

    /* JADX INFO: renamed from: a */
    public void m19547a(AssetModel assetModel) {
        ImageModel image = assetModel.getImage();
        VideoModel video = assetModel.getVideo();
        if (image != null) {
            this.f22798f.mo20255a(image.getImageWidth(), image.getImageHeight());
        }
        if (video != null) {
            this.f22798f.mo20255a(video.getVideoWidth(), video.getVideoHeight());
        }
        if (image != null || video != null) {
            this.f22799g = true;
        }
        this.f22797e.bindAssetModel(assetModel);
    }
}
