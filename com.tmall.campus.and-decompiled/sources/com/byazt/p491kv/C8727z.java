package com.byazt.p491kv;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.p418hq.C8150vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p605qh.C9580vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.byazt.kv.z */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 306, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_OPEN_RESULT})
public class C8727z extends C8150vf {

    /* JADX INFO: renamed from: fk */
    public final float[] f38696fk;

    /* JADX INFO: renamed from: lz */
    public String f38697lz;

    public C8727z(Context context) {
        super(context);
        this.f38696fk = new float[]{0.0f, 0.0f, 0.0f, 0.0f};
    }

    @Override // com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: vf */
    public void mo27549vf(String str, String str2) {
        if (TextUtils.equals(str, "clickableInteract")) {
            this.f38697lz = str2;
        } else {
            super.mo27549vf(str, str2);
        }
    }

    @Override // com.byazt.p418hq.C8150vf, com.byazt.p413hl.C8138vf, com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: a */
    public void mo27545a() {
        m40435z(this.f38697lz);
        super.mo27545a();
    }

    /* JADX INFO: renamed from: z */
    private void m40435z(String str) {
        String[] strArrSplit;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String strTrim = str.trim();
        if (strTrim.length() <= 2 || (strArrSplit = strTrim.substring(1, strTrim.length() - 1).split(SymbolExpUtil.SYMBOL_COMMA)) == null || strArrSplit.length != 4) {
            return;
        }
        for (int i = 0; i < strArrSplit.length; i++) {
            String str2 = strArrSplit[i];
            if (!TextUtils.isEmpty(str2)) {
                try {
                    this.f38696fk[i] = Float.parseFloat(C9580vf.m45927vf(str2.trim(), this.f35242dt));
                } catch (NumberFormatException e) {
                    C8826qa.m41139vf(e);
                }
            }
        }
    }

    /* JADX INFO: renamed from: dd */
    public float[] m40436dd() {
        return this.f38696fk;
    }
}
