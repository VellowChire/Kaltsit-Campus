package com.byazt.p771xl;

import com.byazt.p430ib.EnumC8240e;
import com.byazt.p612qq.C9649t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.abilitykit.ability.EngineStorageAbility;
import com.taobao.android.dinamicx.widget.viewpager.tab.DXTabItemWidgetNode;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.List;
import javax.net.ssl.SSLSocket;

/* JADX INFO: renamed from: com.byazt.xl.t */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DEMUXER_VIDEO_STACK_SIZE, 15})
public class C10745t extends C10744i {

    /* JADX INFO: renamed from: a */
    public final Method f49162a;

    /* JADX INFO: renamed from: dt */
    public final Class<?> f49163dt;

    /* JADX INFO: renamed from: i */
    public final Class<?> f49164i;

    /* JADX INFO: renamed from: t */
    public final Method f49165t;

    /* JADX INFO: renamed from: vf */
    public final Method f49166vf;

    public C10745t(Method method, Method method2, Method method3, Class<?> cls, Class<?> cls2) {
        this.f49166vf = method;
        this.f49162a = method2;
        this.f49165t = method3;
        this.f49163dt = cls;
        this.f49164i = cls2;
    }

    @Override // com.byazt.p771xl.C10744i
    /* JADX INFO: renamed from: vf */
    public void mo52740vf(SSLSocket sSLSocket, String str, List<EnumC8240e> list) {
        try {
            this.f49166vf.invoke(null, sSLSocket, Proxy.newProxyInstance(C10744i.class.getClassLoader(), new Class[]{this.f49163dt, this.f49164i}, new vf(C10744i.m52751vf(list))));
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw C9649t.m46147vf("unable to set alpn", (Exception) e);
        }
    }

    @Override // com.byazt.p771xl.C10744i
    /* JADX INFO: renamed from: a */
    public void mo52753a(SSLSocket sSLSocket) {
        try {
            this.f49165t.invoke(null, sSLSocket);
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw C9649t.m46147vf("unable to remove alpn", (Exception) e);
        }
    }

    @Override // com.byazt.p771xl.C10744i
    /* JADX INFO: renamed from: vf */
    public String mo52739vf(SSLSocket sSLSocket) {
        try {
            vf vfVar = (vf) Proxy.getInvocationHandler(this.f49162a.invoke(null, sSLSocket));
            boolean z = vfVar.f49169vf;
            if (!z && vfVar.f49167a == null) {
                C10744i.m52748a().mo52758vf(4, "ALPN callback dropped: HTTP/2 is disabled. Is alpn-boot on the boot class path?", (Throwable) null);
                return null;
            }
            if (z) {
                return null;
            }
            return vfVar.f49167a;
        } catch (IllegalAccessException e) {
            e = e;
            throw C9649t.m46147vf("unable to get selected protocol", e);
        } catch (InvocationTargetException e2) {
            e = e2;
            throw C9649t.m46147vf("unable to get selected protocol", e);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static C10744i m52761vf() {
        try {
            Class<?> cls = Class.forName("org.eclipse.jetty.alpn.ALPN");
            Class<?> cls2 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider");
            return new C10745t(cls.getMethod("put", SSLSocket.class, cls2), cls.getMethod("get", SSLSocket.class), cls.getMethod(EngineStorageAbility.API_REMOVE, SSLSocket.class), Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider"), Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider"));
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: com.byazt.xl.t$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DEMUXER_VIDEO_STACK_SIZE, 77})
    public static class vf implements InvocationHandler {

        /* JADX INFO: renamed from: a */
        public String f49167a;

        /* JADX INFO: renamed from: t */
        public final List<String> f49168t;

        /* JADX INFO: renamed from: vf */
        public boolean f49169vf;

        public vf(List<String> list) {
            this.f49168t = list;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            String name = method.getName();
            Class<?> returnType = method.getReturnType();
            if (objArr == null) {
                objArr = C9649t.f43288a;
            }
            if ("supports".equals(name) && Boolean.TYPE == returnType) {
                return Boolean.TRUE;
            }
            if ("unsupported".equals(name) && Void.TYPE == returnType) {
                this.f49169vf = true;
                return null;
            }
            if ("protocols".equals(name) && objArr.length == 0) {
                return this.f49168t;
            }
            if ("selectProtocol".equals(name) || ("select".equals(name) && String.class == returnType && objArr.length == 1 && (objArr[0] instanceof List))) {
                List list = (List) objArr[0];
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    if (this.f49168t.contains(list.get(i))) {
                        String str = (String) list.get(i);
                        this.f49167a = str;
                        return str;
                    }
                }
                String str2 = this.f49168t.get(0);
                this.f49167a = str2;
                return str2;
            }
            if ("protocolSelected".equals(name) || (DXTabItemWidgetNode.TYPE_SELECTED.equals(name) && objArr.length == 1)) {
                this.f49167a = (String) objArr[0];
                return null;
            }
            return method.invoke(this, objArr);
        }
    }
}
