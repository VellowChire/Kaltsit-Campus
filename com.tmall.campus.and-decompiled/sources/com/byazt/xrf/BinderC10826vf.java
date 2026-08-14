package com.byazt.xrf;

import android.os.RemoteException;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.xml.C10776z;
import com.byazt.xml.InterfaceC10764dt;
import com.byazt.xml.InterfaceC10772t;
import com.bytedance.pangle.GlobalParam;
import com.bytedance.pangle.Zeus;
import com.bytedance.pangle.ZeusPluginStateListener;
import com.bytedance.pangle.plugin.PluginManager;
import java.io.File;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.xrf.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 2273, 16})
public class BinderC10826vf extends InterfaceC10772t.vf {

    /* JADX INFO: renamed from: vf */
    public static volatile BinderC10826vf f49329vf;

    /* JADX INFO: renamed from: a */
    public static BinderC10826vf m52904a() {
        if (f49329vf == null) {
            synchronized (BinderC10826vf.class) {
                try {
                    if (f49329vf == null) {
                        f49329vf = new BinderC10826vf();
                    }
                } finally {
                }
            }
        }
        return f49329vf;
    }

    @Override // com.byazt.xml.InterfaceC10772t
    /* JADX INFO: renamed from: vf */
    public boolean mo52835vf(String str) {
        return PluginManager.getInstance().checkPluginInstalled(str);
    }

    @Override // com.byazt.xml.InterfaceC10772t
    /* JADX INFO: renamed from: a */
    public int mo52832a(String str) {
        return PluginManager.getInstance().getPlugin(str).getVersion();
    }

    @Override // com.byazt.xml.InterfaceC10772t
    /* JADX INFO: renamed from: vf */
    public boolean mo52836vf(String str, String str2) {
        GlobalParam.getInstance().getReporter().mo43014vf("zeus_stage_plugin_install", "start install pkg:" + str + ", path:" + str2);
        return PluginManager.getInstance().syncInstall(str, new File(str2));
    }

    @Override // com.byazt.xml.InterfaceC10772t
    /* JADX INFO: renamed from: vf */
    public void mo52834vf(int i, InterfaceC10764dt interfaceC10764dt) throws RemoteException {
        Zeus.registerPluginStateListener(new C10825t(interfaceC10764dt, i));
    }

    @Override // com.byazt.xml.InterfaceC10772t
    /* JADX INFO: renamed from: vf */
    public void mo52833vf(int i) throws RemoteException {
        ZeusPluginStateListener next;
        List<ZeusPluginStateListener> listM52852t = C10776z.m52844vf().m52852t();
        Iterator<ZeusPluginStateListener> it = listM52852t.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if ((next instanceof C10825t) && ((C10825t) next).m52903vf() == i) {
                break;
            }
        }
        if (next != null) {
            listM52852t.remove(next);
        }
    }
}
