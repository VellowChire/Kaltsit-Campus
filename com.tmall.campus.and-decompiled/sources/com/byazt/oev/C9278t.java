package com.byazt.oev;

import android.content.Context;
import android.view.ViewGroup;
import com.byazt.p271az.C7088k;
import com.byazt.p505ln.C8826qa;
import com.byazt.p584ph.C9472a;
import com.byazt.p584ph.C9474i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.oev.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_LIVE_START_INDEX, 15})
public class C9278t extends C9474i {
    @Override // com.byazt.p584ph.C9474i, com.byazt.p762xc.InterfaceC10648dt
    /* JADX INFO: renamed from: t */
    public int mo34644t() {
        return 8;
    }

    public C9278t(Context context, C7088k c7088k, C9472a c9472a, ViewGroup viewGroup) {
        super(context, c7088k, c9472a, viewGroup);
    }

    @Override // com.byazt.p584ph.C9474i
    /* JADX INFO: renamed from: vf */
    public JSONObject mo43841vf() {
        return m43840jq();
    }

    /* JADX INFO: renamed from: jq */
    private JSONObject m43840jq() {
        try {
            return new JSONObject(AbstractC9279vf.m43846vf(this.f42288w, this.f42279mj).mo43839vf(this.f42288w));
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
            return null;
        }
    }
}
