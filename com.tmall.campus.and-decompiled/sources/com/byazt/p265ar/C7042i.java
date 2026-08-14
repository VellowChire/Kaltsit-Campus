package com.byazt.p265ar;

import android.text.TextUtils;
import com.byazt.p334dt.C7555a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaFormat;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.dinamicx.widget.DXRecyclerLayout;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.ar.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1994, 73})
public class C7042i {

    /* JADX INFO: renamed from: vf */
    public static final Map<String, Integer> f28588vf;

    /* JADX INFO: renamed from: a */
    public String f28589a;

    /* JADX INFO: renamed from: dt */
    public String f28590dt;

    /* JADX INFO: renamed from: i */
    public C7046w f28591i;

    /* JADX INFO: renamed from: mj */
    public String f28592mj;

    /* JADX INFO: renamed from: t */
    public String f28593t;

    /* JADX INFO: renamed from: w */
    public C7046w f28594w;

    static {
        HashMap map = new HashMap();
        f28588vf = map;
        map.put(ProtocolConst.KEY_ROOT, 8);
        map.put(ProtocolConst.VAL_POSITION_FOOTER, 6);
        map.put(DXRecyclerLayout.LOAD_MORE_EMPTY, 6);
        map.put("title", 0);
        map.put(MediaFormat.KEY_SUBTITLE, 0);
        map.put("source", 0);
        map.put("score-count", 0);
        map.put("text_star", 0);
        map.put("text", 0);
        map.put("tag-group", 17);
        map.put("app-version", 0);
        map.put("development-name", 0);
        map.put("privacy-detail", 23);
        map.put("image", 1);
        map.put("image-wide", 1);
        map.put("image-square", 1);
        map.put("image-long", 1);
        map.put("image-splash", 1);
        map.put("image-cover", 1);
        map.put("app-icon", 1);
        map.put("icon-download", 1);
        map.put("logoad", 4);
        map.put("logounion", 5);
        map.put("logo-union", 9);
        map.put(C7555a.AD_TAG_DISLIKE, 3);
        map.put("close", 3);
        map.put("close-fill", 3);
        map.put("webview-close", 22);
        map.put("feedback-dislike", 12);
        map.put(AtomString.ATOM_EXT_button, 2);
        map.put("downloadWithIcon", 2);
        map.put("downloadButton", 2);
        map.put("fillButton", 2);
        map.put("laceButton", 2);
        map.put("cardButton", 2);
        map.put("colourMixtureButton", 2);
        map.put("arrowButton", 1);
        map.put("download-progress-button", 2);
        map.put("vessel", 6);
        map.put("image-group", 6);
        map.put("custom-component-vessel", 6);
        map.put("carousel", 24);
        map.put("carousel-vessel", 26);
        map.put("leisure-interact", 25);
        map.put("video-hd", 7);
        map.put("video", 7);
        map.put("video-vd", 7);
        map.put("video-sq", 7);
        map.put("muted", 10);
        map.put("star", 11);
        map.put("skip-countdowns", 19);
        map.put("skip-with-countdowns-skip-btn", 21);
        map.put("skip-with-countdowns-video-countdown", 13);
        map.put("skip-with-countdowns-skip-countdown", 20);
        map.put("skip-with-time", 14);
        map.put("skip-with-time-countdown", 13);
        map.put("skip-with-time-skip-btn", 15);
        map.put("skip", 27);
        map.put("timedown", 13);
        map.put(RemoteMessageConst.Notification.ICON, 16);
        map.put("scoreCountWithIcon", 6);
        map.put("split-line", 18);
        map.put("creative-playable-bait", 0);
        map.put("score-count-type-2", 0);
        map.put("lottie", 28);
        map.put("image-flip-slide", 29);
    }

    /* JADX INFO: renamed from: vf */
    public int m27116vf() {
        if (TextUtils.isEmpty(this.f28589a)) {
            return 0;
        }
        if (this.f28589a.equals("logo")) {
            String str = this.f28589a + this.f28593t;
            this.f28589a = str;
            if (str.contains("logoad")) {
                return 4;
            }
            if (this.f28589a.contains("logounion")) {
                return 5;
            }
        }
        Map<String, Integer> map = f28588vf;
        if (map.get(this.f28589a) != null) {
            return map.get(this.f28589a).intValue();
        }
        return -1;
    }

    public String getType() {
        return this.f28589a;
    }

    /* JADX INFO: renamed from: vf */
    public void m27118vf(String str) {
        this.f28589a = str;
    }

    /* JADX INFO: renamed from: a */
    public String m27107a() {
        return this.f28593t;
    }

    /* JADX INFO: renamed from: a */
    public void m27109a(String str) {
        this.f28593t = str;
    }

    /* JADX INFO: renamed from: t */
    public String m27114t() {
        return this.f28590dt;
    }

    /* JADX INFO: renamed from: t */
    public void m27115t(String str) {
        this.f28590dt = str;
    }

    /* JADX INFO: renamed from: dt */
    public void m27111dt(String str) {
        this.f28592mj = str;
    }

    /* JADX INFO: renamed from: dt */
    public String m27110dt() {
        return this.f28592mj;
    }

    /* JADX INFO: renamed from: i */
    public C7046w m27112i() {
        return this.f28591i;
    }

    /* JADX INFO: renamed from: w */
    public int m27119w() {
        return this.f28591i.m27306gq();
    }

    /* JADX INFO: renamed from: vf */
    public void m27117vf(C7046w c7046w) {
        this.f28591i = c7046w;
    }

    /* JADX INFO: renamed from: a */
    public void m27108a(C7046w c7046w) {
        this.f28594w = c7046w;
    }

    /* JADX INFO: renamed from: mj */
    public C7046w m27113mj() {
        return this.f28594w;
    }

    public String toString() {
        return "DynamicLayoutBrick{type='" + this.f28589a + DinamicTokenizer.TokenSQ + ", data='" + this.f28593t + DinamicTokenizer.TokenSQ + ", value=" + this.f28591i + ", themeValue=" + this.f28594w + ", dataExtraInfo='" + this.f28592mj + DinamicTokenizer.TokenSQ + DinamicTokenizer.TokenRBR;
    }
}
