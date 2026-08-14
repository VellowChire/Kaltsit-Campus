package com.p1574uc.webview.internal.setup;

import com.alipay.sdk.p048m.p087u.C3774b;
import com.p1574uc.webview.base.GlobalSettings;
import com.p1574uc.webview.base.Log;
import com.p1574uc.webview.base.UCKnownException;
import com.p1574uc.webview.base.p1576io.C23699c;
import com.p1574uc.webview.base.timing.C23712a;
import com.p1574uc.webview.base.timing.StartupTimingKeys;
import com.p1574uc.webview.base.timing.TraceEvent;
import com.p1574uc.webview.export.extension.IRunningCoreInfo;
import com.p1574uc.webview.export.extension.U4Engine;
import com.p1574uc.webview.internal.setup.C23809m;
import com.p1574uc.webview.internal.stats.C23822b;
import java.io.File;

/* JADX INFO: renamed from: com.uc.webview.internal.setup.k */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
public final class C23807k extends C23801e {

    /* JADX INFO: renamed from: b */
    final C23810n f74715b;

    /* JADX INFO: renamed from: c */
    public int f74716c = 2;

    /* JADX INFO: renamed from: d */
    private final C23811o f74717d = new b(0);

    @Override // com.p1574uc.webview.internal.setup.C23801e
    /* JADX INFO: renamed from: d */
    public final int mo82111d() {
        return StartupTimingKeys.POST_INITIALIZER;
    }

    public C23807k(C23810n c23810n) {
        this.f74715b = c23810n;
    }

    @Override // com.p1574uc.webview.internal.setup.C23801e, com.uc.webview.export.extension.U4Engine.Initializer
    public final U4Engine.Initializer setClient(U4Engine.InitializerClient initializerClient) {
        super.setClient(new a(initializerClient));
        return this;
    }

    @Override // com.p1574uc.webview.internal.setup.C23801e
    /* JADX INFO: renamed from: c */
    public final String mo82110c() {
        return "Post.init";
    }

    @Override // com.p1574uc.webview.internal.setup.C23801e
    /* JADX INFO: renamed from: e */
    public final long mo82112e() {
        return GlobalSettings.getIntValue(163);
    }

    @Override // com.p1574uc.webview.internal.setup.C23801e
    /* JADX INFO: renamed from: f */
    public final C23810n mo82113f() {
        return this.f74715b;
    }

    @Override // com.p1574uc.webview.internal.setup.C23801e
    /* JADX INFO: renamed from: g */
    public final C23811o mo82114g() {
        return this.f74717d;
    }

    @Override // com.p1574uc.webview.internal.setup.C23801e
    /* JADX INFO: renamed from: b */
    public final void mo82109b() {
        StringBuilder sb = new StringBuilder("continueInitCoreLibs ");
        C23808l c23808l = this.f74639a;
        sb.append(c23808l != null ? c23808l.m82171b() : "null");
        Log.m81515d("Post.init", sb.toString());
        try {
            try {
                TraceEvent traceEventScoped = TraceEvent.scoped(StartupTimingKeys.POST_CONTINUE_INIT_LIBS);
                try {
                    C23805i.m82130c(this.f74715b.f74759c);
                    this.f74717d.m82221a(this.f74639a, this.f74716c);
                    if (traceEventScoped != null) {
                        traceEventScoped.close();
                    }
                } catch (Throwable th) {
                    if (traceEventScoped != null) {
                        try {
                            traceEventScoped.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            } finally {
                mo82108a((UCKnownException) null);
            }
        } catch (UCKnownException e) {
            mo82108a(e);
        } catch (Exception e2) {
            mo82108a(new UCKnownException(e2));
        }
    }

    @Override // com.p1574uc.webview.internal.setup.C23801e
    /* JADX INFO: renamed from: a */
    public final void mo82108a(UCKnownException uCKnownException) {
        C23808l c23808l;
        boolean z = uCKnownException == null;
        StringBuilder sb = new StringBuilder("onFinished isSuccess:");
        sb.append(z);
        sb.append(", ");
        C23808l c23808l2 = this.f74639a;
        sb.append(c23808l2 != null ? c23808l2.toString() : "null");
        Log.m81516d("Post.init", sb.toString(), uCKnownException);
        if (this.f74639a != null) {
            C23811o.m82214c().m82235b(this.f74639a.m82187q());
        }
        if (z) {
            C23808l c23808l3 = this.f74639a;
            c23808l3.m82167a(c23808l3.coreClassLoader());
            C23805i.m82127a(this.f74715b.f74759c, this.f74639a);
            C23699c c23699cM82192v = this.f74639a.m82192v();
            if (c23699cM82192v != null) {
                c23699cM82192v.m81630a();
            }
        }
        File fileM82191u = (!z || (c23808l = this.f74639a) == null) ? null : c23808l.m82191u();
        C23810n c23810n = this.f74715b;
        new C23768a(c23810n.f74759c, c23810n).m81830a(fileM82191u).m81669a(C3774b.f5560a);
        C23712a.m81691a(StartupTimingKeys.SDK_INIT_READY, 1L);
        C23822b.m82309a(false);
    }

    /* JADX INFO: renamed from: com.uc.webview.internal.setup.k$a */
    /* JADX INFO: compiled from: U4Source */
    public class a extends U4Engine.InitializerClient {

        /* JADX INFO: renamed from: b */
        private U4Engine.InitializerClient f74719b;

        public a(U4Engine.InitializerClient initializerClient) {
            this.f74719b = initializerClient;
        }

        @Override // com.uc.webview.export.extension.U4Engine.InitializerClient
        public final void onInitStart(IRunningCoreInfo iRunningCoreInfo) {
            Log.m81515d("Post.init", "onInitStart:" + iRunningCoreInfo.toString());
        }

        @Override // com.uc.webview.export.extension.U4Engine.InitializerClient
        public final boolean onDownloadStart(String str, U4Engine.IDownloadHandle iDownloadHandle) {
            boolean zOnDownloadStart;
            U4Engine.InitializerClient initializerClient = this.f74719b;
            if (initializerClient != null) {
                C23810n c23810n = C23807k.this.f74715b;
                zOnDownloadStart = initializerClient.onDownloadStart(c23810n.f74764h, c23810n.f74765i);
            } else {
                zOnDownloadStart = true;
            }
            if (zOnDownloadStart) {
                C23712a.m81697c(StartupTimingKeys.POST_UPDATE_START);
            }
            return zOnDownloadStart;
        }

        @Override // com.uc.webview.export.extension.U4Engine.InitializerClient
        public final void onDownloadProgress(int i) {
            Log.m81515d("Post.init", "onDownloadProgress:".concat(String.valueOf(i)));
        }

        @Override // com.uc.webview.export.extension.U4Engine.InitializerClient
        public final void onDownloadFinish(String str, File file) {
            Log.m81515d("Post.init", "onDownloadFinish:" + file.getAbsolutePath());
            C23712a.m81697c(StartupTimingKeys.POST_UPDATE_SUCCESS);
        }

        @Override // com.uc.webview.export.extension.U4Engine.InitializerClient
        public final boolean onExtractStart(File file, File file2) {
            Log.m81515d("Post.init", "onExtractStart:" + file2.getAbsolutePath());
            return true;
        }

        @Override // com.uc.webview.export.extension.U4Engine.InitializerClient
        public final void onDexReady(ClassLoader classLoader) {
            Log.m81515d("Post.init", "onDexReady:".concat(String.valueOf(classLoader)));
        }

        @Override // com.uc.webview.export.extension.U4Engine.InitializerClient
        public final void onSuccess(IRunningCoreInfo iRunningCoreInfo) {
            Log.m81515d("Post.init", "onSuccess:" + iRunningCoreInfo.toString());
        }

        @Override // com.uc.webview.export.extension.U4Engine.InitializerClient
        public final void onFailed(IRunningCoreInfo iRunningCoreInfo) {
            Log.m81515d("Post.init", "onFailed:" + iRunningCoreInfo.toString());
        }

        @Override // com.uc.webview.export.extension.U4Engine.InitializerClient
        public final void onExtractFinish(File file) {
            Log.m81515d("Post.init", "onExtractFinish");
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.internal.setup.k$b */
    /* JADX INFO: compiled from: U4Source */
    public static class b extends C23811o {
        @Override // com.p1574uc.webview.internal.setup.C23811o
        /* JADX INFO: renamed from: a */
        public final void mo82155a() {
        }

        @Override // com.p1574uc.webview.internal.setup.C23811o
        /* JADX INFO: renamed from: a */
        public final boolean mo82156a(C23810n c23810n) {
            return true;
        }

        private b() {
        }

        public /* synthetic */ b(byte b) {
            this();
        }

        @Override // com.p1574uc.webview.internal.setup.C23811o
        /* JADX INFO: renamed from: a */
        public final C23808l mo82154a(C23810n c23810n, C23809m.a aVar) {
            return C23808l.m82158a(c23810n);
        }
    }
}
