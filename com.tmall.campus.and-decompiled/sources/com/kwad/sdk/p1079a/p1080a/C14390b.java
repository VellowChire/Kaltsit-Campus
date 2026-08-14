package com.kwad.sdk.p1079a.p1080a;

import android.content.Context;
import com.kwad.components.core.p975d.C13589a;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.download.C15003a;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.crash.utils.C15320b;
import com.kwad.sdk.p1079a.p1080a.p1081a.C14389b;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15566au;
import com.kwad.sdk.utils.C15581bg;
import com.kwad.sdk.utils.C15621i;
import com.kwad.sdk.utils.C15637y;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.HashMap;
import java.util.Stack;

/* JADX INFO: renamed from: com.kwad.sdk.a.a.b */
/* JADX INFO: loaded from: classes5.dex */
public class C14390b {
    private static volatile C14390b aGX;
    private Stack<AdTemplate> aGV = new Stack<>();
    private File aGW;
    private boolean mHasInit;

    /* JADX INFO: renamed from: com.kwad.sdk.a.a.b$a */
    public interface a {
        /* JADX INFO: renamed from: Hk */
        void mo66330Hk();

        /* JADX INFO: renamed from: hK */
        void mo66331hK();
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m66318a(C14390b c14390b) {
        return m66314Hh();
    }

    private C14390b() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Hg */
    public synchronized File m66313Hg() {
        try {
            File file = this.aGW;
            if (file != null) {
                return file;
            }
            String strM71143ei = C15581bg.m71143ei(ServiceProvider.getContext());
            File file2 = new File(strM71143ei);
            if (!file2.exists()) {
                file2.mkdir();
            }
            File file3 = new File(strM71143ei + File.separator + "uninstall_ad");
            this.aGW = file3;
            if (!file3.exists()) {
                try {
                    this.aGW.createNewFile();
                } catch (Exception e) {
                    C14994c.printStackTraceOnly(e);
                    C13589a.reportSdkCaughtException(e);
                }
            }
            return this.aGW;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: Hh */
    private static boolean m66314Hh() {
        return C14969e.m68112JG() == 0;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m66327a(final a aVar) {
        if (this.mHasInit) {
            return;
        }
        this.mHasInit = true;
        C15621i.execute(new AbstractRunnableC15583bi() { // from class: com.kwad.sdk.a.a.b.1
            /* JADX WARN: Not initialized variable reg: 4, insn: 0x00a3: MOVE (r3 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]), block:B:34:0x00a3 */
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                ObjectInputStream objectInputStream;
                ObjectOutputStream objectOutputStream;
                ObjectOutputStream objectOutputStream2;
                try {
                    if (!C14390b.m66318a(C14390b.this) && C14389b.m66310dV() <= 0) {
                        HashMap map = new HashMap();
                        File fileM66313Hg = C14390b.this.m66313Hg();
                        ObjectOutputStream objectOutputStream3 = null;
                        try {
                            try {
                                if (!fileM66313Hg.exists()) {
                                    C14994c.m68247d("InstallTipsDataManager", "getCanShowDownloadData mDownloadFile is not exists");
                                }
                                C14390b.this.aGV.clear();
                                objectInputStream = new ObjectInputStream(new FileInputStream(fileM66313Hg));
                                try {
                                    C14390b.this.aGV = (Stack) objectInputStream.readObject();
                                    if (!C14390b.this.aGV.isEmpty()) {
                                        Stack stack = new Stack();
                                        while (!C14390b.this.aGV.isEmpty()) {
                                            AdTemplate adTemplate = (AdTemplate) C14390b.this.aGV.pop();
                                            if (adTemplate != null) {
                                                String strValueOf = String.valueOf(C15136e.m69178eY(adTemplate));
                                                File fileM66323bs = C14390b.m66323bs(adTemplate);
                                                if (fileM66323bs != null && fileM66323bs.exists() && fileM66323bs.lastModified() + 604800000 > System.currentTimeMillis()) {
                                                    stack.push(adTemplate);
                                                } else {
                                                    map.put(strValueOf, Boolean.TRUE);
                                                }
                                            }
                                        }
                                        while (!stack.isEmpty()) {
                                            C14390b.this.aGV.push((AdTemplate) stack.pop());
                                        }
                                    }
                                } catch (Exception e) {
                                    e = e;
                                    C14994c.m68247d("InstallTipsDataManager", " getCanShowDownloadBannerData e" + e);
                                    a aVar2 = aVar;
                                    if (aVar2 != null) {
                                        aVar2.mo66330Hk();
                                        C15320b.closeQuietly(objectInputStream);
                                        C15320b.closeQuietly(objectInputStream);
                                        return;
                                    }
                                }
                            } catch (Throwable th) {
                                th = th;
                                objectOutputStream3 = objectOutputStream;
                                C15320b.closeQuietly(objectOutputStream3);
                                throw th;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            objectInputStream = null;
                        } catch (Throwable th2) {
                            th = th2;
                            C15320b.closeQuietly(objectOutputStream3);
                            throw th;
                        }
                        C15320b.closeQuietly(objectInputStream);
                        try {
                            try {
                                objectOutputStream2 = new ObjectOutputStream(new FileOutputStream(fileM66313Hg));
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        } catch (Exception e3) {
                            e = e3;
                        }
                        try {
                            objectOutputStream2.writeObject(C14390b.this.aGV);
                            C15320b.closeQuietly(objectOutputStream2);
                        } catch (Exception e4) {
                            e = e4;
                            objectOutputStream3 = objectOutputStream2;
                            C14994c.printStackTraceOnly(e);
                            C13589a.reportSdkCaughtException(e);
                            a aVar3 = aVar;
                            if (aVar3 != null) {
                                aVar3.mo66330Hk();
                                C15320b.closeQuietly(objectInputStream);
                                C15320b.closeQuietly(objectOutputStream3);
                                return;
                            }
                            C15320b.closeQuietly(objectOutputStream3);
                        } catch (Throwable th4) {
                            th = th4;
                            objectOutputStream3 = objectOutputStream2;
                            C15320b.closeQuietly(objectOutputStream3);
                            throw th;
                        }
                        a aVar4 = aVar;
                        if (aVar4 != null) {
                            aVar4.mo66331hK();
                        }
                    }
                } catch (Throwable th5) {
                    C13589a.reportSdkCaughtException(th5);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.Iterator] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.io.Closeable] */
    /* JADX INFO: renamed from: bo */
    public synchronized void m66321bo(AdTemplate adTemplate) {
        Throwable th;
        ObjectOutputStream objectOutputStream;
        Exception e;
        ?? it = this.aGV.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (C15136e.m69178eY((AdTemplate) it.next()) == C15136e.m69178eY(adTemplate)) {
                it.remove();
                z = true;
            }
        }
        if (!z) {
            return;
        }
        try {
            try {
                objectOutputStream = new ObjectOutputStream(new FileOutputStream(this.aGW));
                try {
                    objectOutputStream.writeObject(this.aGV);
                    C15320b.closeQuietly(objectOutputStream);
                } catch (Exception e2) {
                    e = e2;
                    C14994c.m68247d("InstallTipsDataManager", " removeApkDownloadedData e" + e);
                    C15320b.closeQuietly(objectOutputStream);
                }
            } catch (Throwable th2) {
                th = th2;
                C15320b.closeQuietly((Closeable) it);
                throw th;
            }
        } catch (Exception e3) {
            objectOutputStream = null;
            e = e3;
        } catch (Throwable th3) {
            it = 0;
            th = th3;
            C15320b.closeQuietly((Closeable) it);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.AbstractCollection, java.util.Stack<com.kwad.sdk.core.response.model.AdTemplate>] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.io.Closeable] */
    /* JADX INFO: renamed from: bp */
    public synchronized void m66322bp(AdTemplate adTemplate) {
        Throwable th;
        ObjectOutputStream objectOutputStream;
        Exception e;
        ?? r0 = this.aGV;
        r0.add(adTemplate);
        try {
            try {
                objectOutputStream = new ObjectOutputStream(new FileOutputStream(m66313Hg()));
                try {
                    objectOutputStream.writeObject(this.aGV);
                    C15320b.closeQuietly(objectOutputStream);
                } catch (Exception e2) {
                    e = e2;
                    C14994c.printStackTraceOnly(e);
                    C13589a.reportSdkCaughtException(e);
                    C15320b.closeQuietly(objectOutputStream);
                }
            } catch (Throwable th2) {
                th = th2;
                C15320b.closeQuietly((Closeable) r0);
                throw th;
            }
        } catch (Exception e3) {
            objectOutputStream = null;
            e = e3;
        } catch (Throwable th3) {
            r0 = 0;
            th = th3;
            C15320b.closeQuietly((Closeable) r0);
            throw th;
        }
    }

    /* JADX INFO: renamed from: Hi */
    public static C14390b m66315Hi() {
        if (aGX == null) {
            synchronized (C14390b.class) {
                try {
                    if (aGX == null) {
                        aGX = new C14390b();
                    }
                } finally {
                }
            }
        }
        return aGX;
    }

    /* JADX INFO: renamed from: bq */
    public final void m66328bq(final AdTemplate adTemplate) {
        if (m66314Hh() || adTemplate == null) {
            return;
        }
        C15621i.execute(new AbstractRunnableC15583bi() { // from class: com.kwad.sdk.a.a.b.2
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C14390b.this.m66322bp(adTemplate);
            }
        });
    }

    /* JADX INFO: renamed from: br */
    public final void m66329br(final AdTemplate adTemplate) {
        if (m66314Hh() || adTemplate == null) {
            return;
        }
        C15621i.execute(new AbstractRunnableC15583bi() { // from class: com.kwad.sdk.a.a.b.3
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C14390b.this.m66321bo(adTemplate);
            }
        });
    }

    /* JADX INFO: renamed from: Hj */
    public final synchronized AdTemplate m66326Hj() {
        AdTemplate adTemplate;
        Stack stack = (Stack) this.aGV.clone();
        while (true) {
            if (stack.isEmpty()) {
                adTemplate = null;
                break;
            }
            adTemplate = (AdTemplate) stack.pop();
            if (adTemplate != null) {
                String str = C15136e.m69168eO(adTemplate).adBaseInfo.appPackageName;
                Context context = ServiceProvider.getContext();
                File fileM66323bs = m66323bs(adTemplate);
                if (fileM66323bs != null && fileM66323bs.exists() && fileM66323bs.lastModified() + 604800000 > System.currentTimeMillis() && !C15566au.m71035aw(context, str)) {
                    break;
                }
            }
        }
        return adTemplate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: bs */
    public static File m66323bs(AdTemplate adTemplate) {
        File file = new File(C15003a.m68340J(C15136e.m69168eO(adTemplate)));
        if (C15637y.m71444Q(file)) {
            return file;
        }
        return null;
    }
}
