package com.byazt.p491kv;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p485km.C8660vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.kv.l */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 306, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CHLO_COUNT})
public class C8721l extends AbstractViewOnTouchListenerC8137t<InteractWebView> {

    /* JADX INFO: renamed from: lz */
    public Map<String, Object> f38689lz;

    /* JADX INFO: renamed from: vf */
    public String f38690vf;

    public C8721l(Context context) {
        super(context);
    }

    @Override // com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: mj, reason: merged with bridge method [inline-methods] */
    public InteractWebView mo29260vf() {
        InteractWebView interactWebView = new InteractWebView(this.f35222a);
        this.f35261i = interactWebView;
        return interactWebView;
    }

    @Override // com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: a */
    public void mo27545a() {
        super.mo27545a();
        Map<String, Object> mapM42642a = this.f35252g.m42642a();
        this.f38689lz = mapM42642a;
        ((InteractWebView) this.f35261i).setUGenExtraMap(mapM42642a);
        ((InteractWebView) this.f35261i).setUGenContext(this.f35252g);
        ((InteractWebView) this.f35261i).m40359w();
        ((InteractWebView) this.f35261i).m40358mj();
        JSONObject jSONObjectM36676fo = m36676fo();
        if (jSONObjectM36676fo != null) {
            C8660vf c8660vf = new C8660vf();
            c8660vf.m40078vf(jSONObjectM36676fo.optInt("meta_hashcode", 0));
            ((InteractWebView) this.f35261i).setMaterialMeta(c8660vf);
        }
        m40416y();
    }

    /* JADX INFO: renamed from: y */
    public void m40416y() {
        if (TextUtils.isEmpty(this.f38690vf)) {
            this.f38690vf = "https://cdn-tos-cn.bytedance.net/obj/archi/ad/play-comp/playable-component-sdk/dev/index.ecommerce.html";
        }
        ((InteractWebView) this.f35261i).loadUrl(this.f38690vf);
    }

    @Override // com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: vf */
    public void mo27549vf(String str, String str2) {
        super.mo27549vf(str, str2);
        str.hashCode();
        if (str.equals("src")) {
            if (TextUtils.isEmpty(this.f38690vf) || !this.f38690vf.startsWith("http")) {
                this.f38690vf = "https://cdn-tos-cn.bytedance.net/obj/archi/ad/play-comp/playable-component-sdk/dev/index.ecommerce.html";
            } else {
                this.f38690vf = str2;
            }
        }
    }
}
