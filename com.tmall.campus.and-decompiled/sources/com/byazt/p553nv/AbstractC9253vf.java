package com.byazt.p553nv;

import android.content.Context;
import com.byazt.p413hl.C8138vf;
import com.byazt.p418hq.UGFrameLayout;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.nv.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1342, 16})
public abstract class AbstractC9253vf extends C8138vf<UGFrameLayout> {
    public AbstractC9253vf(Context context) {
        super(context);
    }

    @Override // com.byazt.p413hl.C8138vf, com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: a */
    public void mo27545a() {
        super.mo27545a();
    }

    @Override // com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: vf */
    public void mo27549vf(String str, String str2) {
        super.mo27549vf(str, str2);
        str.hashCode();
        switch (str) {
            case "onVideoProgress":
            case "onVideoFinish":
            case "onVideoPlay":
            case "onVideoResume":
            case "onVideoPause":
                m36661a(str, str2);
                break;
        }
    }
}
