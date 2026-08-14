package com.byazt.p441in;

import android.util.Base64;
import com.byazt.p505ln.C8811fo;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.component.sdk.annotation.DungeonFlag;
import java.net.InetAddress;
import java.nio.charset.Charset;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.X509EncodedKeySpec;
import p007cj.mobile.utils.videocache.HttpProxyCacheServer;

/* JADX INFO: renamed from: com.byazt.in.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_GET_CACHE_TIMESTAMP, 71})
public class C8379dt {

    /* JADX INFO: renamed from: vf */
    public static boolean f36883vf = false;

    @DungeonFlag
    /* JADX INFO: renamed from: vf */
    private static PublicKey m38350vf() throws Exception {
        return KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode("MFwwDQYJKoZIhvcNAQEBBQADSwAwSAJBAKtjHB7PDkflFl5bX4x/25mE9x2/C6kd\n8wVgzXFiC67Jx+meptu1hL54XgnPnI+AvxXhEgN/+DZUmrRPdvB+UZECAwEAAQ==".getBytes(Charset.forName("UTF-8")), 2)));
    }

    @DungeonFlag
    /* JADX INFO: renamed from: vf */
    public static boolean m38352vf(String str, String str2) throws Exception {
        PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(m38350vf().getEncoded()));
        Signature signature = Signature.getInstance("Sha1withRSA");
        signature.initVerify(publicKeyGeneratePublic);
        signature.update(str.getBytes());
        return signature.verify(Base64.decode(str2.getBytes(Charset.forName("UTF-8")), 2));
    }

    @DungeonFlag
    /* JADX INFO: renamed from: vf */
    public static boolean m38351vf(final String str) {
        try {
            C8811fo.m41000vf().post(new Runnable() { // from class: com.byazt.in.dt.1
                @Override // java.lang.Runnable
                public void run() {
                    String hostAddress;
                    try {
                        hostAddress = InetAddress.getByName(str).getHostAddress();
                    } catch (Exception unused) {
                        hostAddress = "";
                    }
                    if (hostAddress.equals(HttpProxyCacheServer.PROXY_HOST) || hostAddress.equals("::1")) {
                        boolean unused2 = C8379dt.f36883vf = true;
                    }
                }
            });
        } catch (UnsatisfiedLinkError e) {
            C8826qa.m41139vf(e);
        }
        return f36883vf;
    }
}
