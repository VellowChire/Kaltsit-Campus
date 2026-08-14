package com.byazt.p279bg;

import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.bg.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_TTMP_DNS_PARSE_ENABLE, 71})
public final class C7199dt {

    /* JADX INFO: renamed from: com.byazt.bg.dt$vf */
    public interface vf<T> {
        /* JADX INFO: renamed from: vf */
        T mo29496vf();

        /* JADX INFO: renamed from: vf */
        boolean mo29497vf(T t);
    }

    /* JADX INFO: renamed from: com.byazt.bg.dt$a */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_TTMP_DNS_PARSE_ENABLE, 494})
    public static class a<T> implements vf<T> {

        /* JADX INFO: renamed from: a */
        public int f30017a;

        /* JADX INFO: renamed from: vf */
        public final Object[] f30018vf;

        public a(int i) {
            if (i <= 0) {
                throw new IllegalArgumentException("The max pool size must be > 0");
            }
            this.f30018vf = new Object[i];
        }

        @Override // com.byazt.p279bg.C7199dt.vf
        /* JADX INFO: renamed from: vf */
        public T mo29496vf() {
            int i = this.f30017a;
            if (i <= 0) {
                return null;
            }
            int i2 = i - 1;
            Object[] objArr = this.f30018vf;
            T t = (T) objArr[i2];
            objArr[i2] = null;
            this.f30017a = i - 1;
            return t;
        }

        @Override // com.byazt.p279bg.C7199dt.vf
        /* JADX INFO: renamed from: vf */
        public boolean mo29497vf(T t) {
            if (m29495a(t)) {
                throw new IllegalStateException("Already in the pool!");
            }
            int i = this.f30017a;
            Object[] objArr = this.f30018vf;
            if (i >= objArr.length) {
                return false;
            }
            objArr[i] = t;
            this.f30017a = i + 1;
            return true;
        }

        /* JADX INFO: renamed from: a */
        private boolean m29495a(T t) {
            for (int i = 0; i < this.f30017a; i++) {
                if (this.f30018vf[i] == t) {
                    return true;
                }
            }
            return false;
        }
    }
}
