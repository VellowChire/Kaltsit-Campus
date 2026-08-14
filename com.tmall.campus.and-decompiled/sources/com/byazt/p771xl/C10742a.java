package com.byazt.p771xl;

import com.byazt.p430ib.EnumC8240e;
import com.byazt.p612qq.C9649t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;

/* JADX INFO: renamed from: com.byazt.xl.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DEMUXER_VIDEO_STACK_SIZE, 63})
public final class C10742a extends C10744i {

    /* JADX INFO: renamed from: a */
    public final Method f49155a;

    /* JADX INFO: renamed from: vf */
    public final Method f49156vf;

    public C10742a(Method method, Method method2) {
        this.f49156vf = method;
        this.f49155a = method2;
    }

    @Override // com.byazt.p771xl.C10744i
    /* JADX INFO: renamed from: vf */
    public void mo52740vf(SSLSocket sSLSocket, String str, List<EnumC8240e> list) {
        try {
            SSLParameters sSLParameters = sSLSocket.getSSLParameters();
            List<String> listM52751vf = C10744i.m52751vf(list);
            this.f49156vf.invoke(sSLParameters, listM52751vf.toArray(new String[listM52751vf.size()]));
            sSLSocket.setSSLParameters(sSLParameters);
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw C9649t.m46147vf("unable to set ssl parameters", (Exception) e);
        }
    }

    @Override // com.byazt.p771xl.C10744i
    /* JADX INFO: renamed from: vf */
    public String mo52739vf(SSLSocket sSLSocket) {
        try {
            String str = (String) this.f49155a.invoke(sSLSocket, new Object[0]);
            if (str == null) {
                return null;
            }
            if (str.isEmpty()) {
                return null;
            }
            return str;
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw C9649t.m46147vf("unable to get selected protocols", (Exception) e);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static C10742a m52738vf() {
        try {
            return new C10742a(SSLParameters.class.getMethod("setApplicationProtocols", String[].class), SSLSocket.class.getMethod("getApplicationProtocol", new Class[0]));
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }
}
