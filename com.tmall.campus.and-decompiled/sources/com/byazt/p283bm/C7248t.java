package com.byazt.p283bm;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import com.byazt.p369fl.C7789a;
import com.byazt.p369fl.C7795t;
import com.byazt.p369fl.C7796vf;
import com.byazt.p369fl.C7798y;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p413hl.C8138vf;
import com.byazt.p537nb.C9098lg;
import com.byazt.p661sr.Swiper;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.bm.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_OPT_SUB_FIRST_LOAD_TIME, 15})
@Deprecated
public class C7248t extends C8138vf<Swiper> {

    /* JADX INFO: renamed from: cm */
    public int f30420cm;

    /* JADX INFO: renamed from: ef */
    public int f30421ef;

    /* JADX INFO: renamed from: fk */
    public boolean f30422fk;

    /* JADX INFO: renamed from: fy */
    public boolean f30423fy;

    /* JADX INFO: renamed from: gm */
    public String f30424gm;

    /* JADX INFO: renamed from: jl */
    public AbstractViewOnTouchListenerC8137t f30425jl;

    /* JADX INFO: renamed from: kd */
    public float f30426kd;

    /* JADX INFO: renamed from: lz */
    public String f30427lz;

    /* JADX INFO: renamed from: st */
    public boolean f30428st;

    /* JADX INFO: renamed from: tb */
    public float f30429tb;

    /* JADX INFO: renamed from: to */
    public float f30430to;

    /* JADX INFO: renamed from: ud */
    public float f30431ud;

    /* JADX INFO: renamed from: uj */
    public float f30432uj;

    /* JADX INFO: renamed from: vi */
    public JSONArray f30433vi;

    /* JADX INFO: renamed from: wm */
    public float f30434wm;

    @Override // com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: vf */
    public void mo29969vf(JSONObject jSONObject) {
    }

    public C7248t(Context context) {
        super(context);
        this.f30422fk = true;
        this.f30428st = true;
        this.f30431ud = 0.0f;
        this.f30434wm = 2000.0f;
        this.f30424gm = "normal";
        this.f30423fy = true;
        this.f30421ef = Color.parseColor("#666666");
        this.f30420cm = Color.parseColor("#ffffff");
    }

    @Override // com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: vf */
    public View mo29260vf() {
        Swiper swiper = new Swiper(this.f35222a);
        this.f35261i = swiper;
        swiper.m48292vf((InterfaceC7246dt) this);
        return this.f35261i;
    }

    @Override // com.byazt.p413hl.C8138vf, com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: a */
    public void mo27545a() {
        super.mo27545a();
        JSONArray jSONArray = this.f30433vi;
        if (jSONArray == null || jSONArray.length() <= 0) {
            return;
        }
        ((Swiper) this.f35261i).m48290y((int) this.f30426kd).m48267g((int) this.f30432uj).m48266fo((int) this.f30429tb).m48279t(this.f30423fy).m48288w(this.f30420cm).m48274mj(this.f30421ef).m48278t(this.f30424gm).m48264dt(this.f30422fk).m48269i(this.f30430to).m48286vf(this.f30428st).m48263dt((int) this.f30434wm).m48279t(this.f30423fy);
        for (int i = 0; i < this.f30433vi.length(); i++) {
            C9098lg c9098lg = new C9098lg(this.f35222a);
            c9098lg.m42669vf(this.f35324wh);
            AbstractViewOnTouchListenerC8137t<View> abstractViewOnTouchListenerC8137tM42655a = c9098lg.m42655a(this.f30425jl.m36737yz(), null);
            c9098lg.m42657a(this.f30433vi.optJSONObject(i));
            ((Swiper) this.f35261i).m48284vf(abstractViewOnTouchListenerC8137tM42655a);
        }
        if (this.f30428st) {
            ((Swiper) this.f35261i).m48280t();
        }
    }

    @Override // com.byazt.p413hl.C8138vf
    /* JADX INFO: renamed from: vf */
    public void mo29939vf(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t) {
        this.f30425jl = abstractViewOnTouchListenerC8137t;
    }

    @Override // com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: vf */
    public void mo27549vf(String str, String str2) {
        super.mo27549vf(str, str2);
        if (TextUtils.isEmpty(str)) {
        }
        str.hashCode();
        switch (str) {
            case "delayStart":
                this.f30431ud = C7795t.m34321vf(str2, 0.0f);
                break;
            case "indicatorColor":
                this.f30421ef = C7796vf.m34329vf(str2);
                break;
            case "nextMargin":
                this.f30429tb = C7798y.m34335vf(this.f35222a, C7795t.m34321vf(str2, 0.0f));
                break;
            case "effect":
                this.f30424gm = str2;
                break;
            case "direction":
                this.f30427lz = str2;
                break;
            case "indicator":
                this.f30423fy = C7795t.m34324vf(str2, true);
                break;
            case "previousMargin":
                this.f30432uj = C7798y.m34335vf(this.f35222a, C7795t.m34321vf(str2, 0.0f));
                break;
            case "loop":
                this.f30422fk = C7795t.m34324vf(str2, true);
                break;
            case "speed":
                this.f30434wm = C7795t.m34321vf(str2, 500.0f);
                break;
            case "pageCount":
                this.f30430to = C7795t.m34321vf(str2, 1.0f);
                break;
            case "pageMargin":
                this.f30426kd = C7798y.m34335vf(this.f35222a, C7795t.m34321vf(str2, 0.0f));
                break;
            case "indicatorSelectedColor":
                this.f30420cm = C7796vf.m34329vf(str2);
                break;
            case "autoplay":
                this.f30428st = C7795t.m34324vf(str2, true);
                break;
            case "dataList":
                this.f30433vi = C7789a.m34309vf(this.f35242dt, str2, null);
                break;
        }
    }
}
