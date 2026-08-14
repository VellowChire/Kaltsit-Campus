package com.byazt.p340e;

import android.text.TextUtils;
import com.byazt.p505ln.C8826qa;
import com.byazt.p532mx.InterfaceC9019tn;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.byazt.e.cz */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_INIT_MTU, MediaPlayer.MEDIA_PLAYER_OPTION_PREPARE_CACHE_MS})
public class C7595cz implements InterfaceC9019tn {

    /* JADX INFO: renamed from: vf */
    public final long[] f32347vf;

    public C7595cz(String str) {
        this.f32347vf = m32675vf(str);
    }

    @Override // com.byazt.p532mx.InterfaceC9019tn
    /* JADX INFO: renamed from: vf */
    public long mo32676vf(int i, int i2) {
        long[] jArr = this.f32347vf;
        if (jArr == null || jArr.length <= 0) {
            return 0L;
        }
        int length = i - 1;
        if (length < 0) {
            length = 0;
        }
        if (length > jArr.length - 1) {
            length = jArr.length - 1;
        }
        return jArr[length];
    }

    /* JADX INFO: renamed from: vf */
    private long[] m32675vf(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            String[] strArrSplit = str.split(SymbolExpUtil.SYMBOL_COMMA);
            if (strArrSplit.length == 0) {
                return null;
            }
            long[] jArr = new long[strArrSplit.length];
            for (int i = 0; i < strArrSplit.length; i++) {
                jArr[i] = Long.parseLong(strArrSplit[i]);
            }
            return jArr;
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
            return null;
        }
    }
}
