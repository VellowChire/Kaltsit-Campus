package com.kwad.framework.filedownloader.services;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.kwad.framework.filedownloader.C14288f;
import com.kwad.framework.filedownloader.InterfaceC14329u;
import com.kwad.framework.filedownloader.event.DownloadServiceConnectChangedEvent;
import com.kwad.framework.filedownloader.p1068f.C14292d;
import com.kwad.framework.filedownloader.p1068f.C14294f;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.framework.filedownloader.services.a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractServiceConnectionC14319a<CALLBACK extends Binder, INTERFACE extends IInterface> implements ServiceConnection, InterfaceC14329u {
    private volatile INTERFACE aCS;
    private final Class<?> aCo;
    private final HashMap<String, Object> aCT = new HashMap<>();
    private final List<Context> aCU = new ArrayList();
    private final ArrayList<Runnable> aAb = new ArrayList<>();
    private final CALLBACK aCR = (CALLBACK) mo66005BD();

    /* JADX INFO: renamed from: BD */
    public abstract CALLBACK mo66005BD();

    /* JADX INFO: renamed from: a */
    public abstract void mo66006a(INTERFACE r1, CALLBACK callback);

    /* JADX INFO: renamed from: b */
    public abstract INTERFACE mo66007b(IBinder iBinder);

    /* JADX INFO: renamed from: Dc */
    public final INTERFACE m66028Dc() {
        return this.aCS;
    }

    public AbstractServiceConnectionC14319a(Class<?> cls) {
        this.aCo = cls;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.aCS = (INTERFACE) mo66007b(iBinder);
        if (C14292d.aDr) {
            C14292d.m65880c(this, "onServiceConnected %s %s", componentName, this.aCS);
        }
        try {
            mo66006a(this.aCS, this.aCR);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
        List list = (List) this.aAb.clone();
        this.aAb.clear();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        C14288f.m65855Bl().m65854c(new DownloadServiceConnectChangedEvent(DownloadServiceConnectChangedEvent.ConnectStatus.connected, this.aCo));
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        if (C14292d.aDr) {
            C14292d.m65880c(this, "onServiceDisconnected %s %s", componentName, this.aCS);
        }
        m66027by(true);
    }

    /* JADX INFO: renamed from: by */
    private void m66027by(boolean z) {
        if (C14292d.aDr) {
            C14292d.m65880c(this, "release connect resources %s", this.aCS);
        }
        this.aCS = null;
        C14288f.m65855Bl().m65854c(new DownloadServiceConnectChangedEvent(DownloadServiceConnectChangedEvent.ConnectStatus.lost, this.aCo));
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14329u
    /* JADX INFO: renamed from: aW */
    public final void mo65994aW(Context context) {
        m66026a(context, (Runnable) null);
    }

    /* JADX INFO: renamed from: a */
    private void m66026a(Context context, Runnable runnable) {
        if (C14294f.m65900aZ(context)) {
            throw new IllegalStateException("Fatal-Exception: You can't bind the FileDownloadService in :filedownloader process.\n It's the invalid operation and is likely to cause unexpected problems.\n Maybe you want to use non-separate process mode for FileDownloader, More detail about non-separate mode, please move to wiki manually: https://github.com/lingochamp/FileDownloader/wiki/filedownloader.properties");
        }
        if (C14292d.aDr) {
            C14292d.m65880c(this, "bindStartByContext %s", context.getClass().getSimpleName());
        }
        Intent intent = new Intent(context, this.aCo);
        if (!this.aCU.contains(context)) {
            this.aCU.add(context);
        }
        context.bindService(intent, this, 1);
        context.startService(intent);
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14329u
    public final boolean isConnected() {
        return m66028Dc() != null;
    }
}
