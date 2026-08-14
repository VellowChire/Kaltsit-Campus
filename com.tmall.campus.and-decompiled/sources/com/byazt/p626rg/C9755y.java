package com.byazt.p626rg;

import android.util.Pair;
import com.alipay.sdk.p048m.p087u.C3781i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;

/* JADX INFO: renamed from: com.byazt.rg.y */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1354, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public class C9755y<T> {

    /* JADX INFO: renamed from: a */
    public T f43870a;

    /* JADX INFO: renamed from: vf */
    public T f43871vf;

    /* JADX INFO: renamed from: vf */
    public void m47004vf(T t, T t2) {
        this.f43871vf = t;
        this.f43870a = t2;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Pair)) {
            return false;
        }
        Pair pair = (Pair) obj;
        return m47003a(pair.first, this.f43871vf) && m47003a(pair.second, this.f43870a);
    }

    /* JADX INFO: renamed from: a */
    private static boolean m47003a(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public int hashCode() {
        T t = this.f43871vf;
        int iHashCode = t == null ? 0 : t.hashCode();
        T t2 = this.f43870a;
        return iHashCode ^ (t2 != null ? t2.hashCode() : 0);
    }

    public String toString() {
        return "Pair{" + this.f43871vf + TextNode.PADDING_TEXT + this.f43870a + C3781i.f5608d;
    }
}
