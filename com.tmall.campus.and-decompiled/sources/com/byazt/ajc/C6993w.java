package com.byazt.ajc;

import com.alibaba.wireless.security.SecExceptionCode;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.ajc.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, SecExceptionCode.SEC_ERROR_SAFETOKEN_LOW_VERISON_JPG, 80})
public class C6993w {

    /* JADX INFO: renamed from: a */
    public final List<a> f28378a;

    /* JADX INFO: renamed from: t */
    public final vf f28379t;

    /* JADX INFO: renamed from: vf */
    public final t f28380vf;

    /* JADX INFO: renamed from: com.byazt.ajc.w$t */
    @InterfaceC10114vf(m49241vf = {0, 1, SecExceptionCode.SEC_ERROR_SAFETOKEN_LOW_VERISON_JPG, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_SKIP_FIND_UNNECESSARY_STREAM})
    public static final class t {

        /* JADX INFO: renamed from: a */
        public final String f28383a;

        /* JADX INFO: renamed from: t */
        public final String f28384t;

        /* JADX INFO: renamed from: vf */
        public final String f28385vf;

        public String toString() {
            return "RequestLine{method='" + this.f28385vf + DinamicTokenizer.TokenSQ + ", path='" + this.f28383a + DinamicTokenizer.TokenSQ + ", version='" + this.f28384t + DinamicTokenizer.TokenSQ + DinamicTokenizer.TokenRBR;
        }
    }

    /* JADX INFO: renamed from: com.byazt.ajc.w$a */
    @InterfaceC10114vf(m49241vf = {0, 1, SecExceptionCode.SEC_ERROR_SAFETOKEN_LOW_VERISON_JPG, MediaPlayer.MEDIA_PLAYER_OPTION_DISABLE_ALGORITHM})
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final String f28381a;

        /* JADX INFO: renamed from: vf */
        public final String f28382vf;

        public a(String str, String str2) {
            this.f28382vf = str;
            this.f28381a = str2;
        }

        public String toString() {
            return "Header{name='" + this.f28382vf + DinamicTokenizer.TokenSQ + ", value='" + this.f28381a + DinamicTokenizer.TokenSQ + DinamicTokenizer.TokenRBR;
        }
    }

    /* JADX INFO: renamed from: com.byazt.ajc.w$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, SecExceptionCode.SEC_ERROR_SAFETOKEN_LOW_VERISON_JPG, 480})
    public static final class vf {

        /* JADX INFO: renamed from: a */
        public final String f28386a;

        /* JADX INFO: renamed from: dt */
        public final int f28387dt;

        /* JADX INFO: renamed from: i */
        public final int f28388i;

        /* JADX INFO: renamed from: t */
        public final String f28389t;

        /* JADX INFO: renamed from: vf */
        public final int f28390vf;

        /* JADX INFO: renamed from: w */
        public final List<String> f28391w;

        public String toString() {
            return "Extra{flag=" + this.f28390vf + ", rawKey='" + this.f28386a + DinamicTokenizer.TokenSQ + ", key='" + this.f28389t + DinamicTokenizer.TokenSQ + ", from=" + this.f28387dt + ", to=" + this.f28388i + ", urls=" + this.f28391w + DinamicTokenizer.TokenRBR;
        }
    }

    public String toString() {
        return "Request{requestLine=" + this.f28380vf + ", headers=" + this.f28378a + ", extra=" + this.f28379t + DinamicTokenizer.TokenRBR;
    }
}
