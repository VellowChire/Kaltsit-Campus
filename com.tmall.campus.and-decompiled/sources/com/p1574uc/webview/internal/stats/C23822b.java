package com.p1574uc.webview.internal.stats;

import android.text.TextUtils;
import android.webkit.ValueCallback;
import com.p1574uc.webview.base.EnvInfo;
import com.p1574uc.webview.base.GlobalSettings;
import com.p1574uc.webview.base.Log;
import com.p1574uc.webview.base.p1576io.C23700d;
import com.p1574uc.webview.base.p1576io.PathUtils;
import com.p1574uc.webview.base.task.AbstractCallableC23708c;
import com.p1574uc.webview.base.timing.C23712a;
import com.p1574uc.webview.base.timing.StartupTimingKeys;
import com.p1574uc.webview.export.extension.UCExtension;
import com.p1574uc.webview.stat.C23832a;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.uc.webview.internal.stats.b */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
public final class C23822b {

    /* JADX INFO: renamed from: a */
    private static final AtomicBoolean f74820a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: com.uc.webview.internal.stats.b$a */
    /* JADX INFO: compiled from: U4Source */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo82310a(b bVar);
    }

    /* JADX INFO: renamed from: a */
    public static void m82309a(boolean z) {
        AtomicBoolean atomicBoolean = f74820a;
        if (atomicBoolean.get()) {
            Log.m81514b();
            return;
        }
        if (!z) {
            boolean zM81696b = C23712a.m81696b(StartupTimingKeys.FIRST_EXPORT_WEBVIEW);
            boolean zM81696b2 = C23712a.m81696b(StartupTimingKeys.SDK_INIT_READY);
            if (!zM81696b || !zM81696b2) {
                Log.m81515d("u4perf", "commitStartup not ready " + zM81696b + ", " + zM81696b2);
                return;
            }
        }
        if (atomicBoolean.getAndSet(true)) {
            return;
        }
        Log.m81514b();
        m82307a(new a() { // from class: com.uc.webview.internal.stats.b.1
            @Override // com.p1574uc.webview.internal.stats.C23822b.a
            /* JADX INFO: renamed from: a */
            public final void mo82310a(b bVar) {
                C23822b.m82308a(bVar);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static void m82305a(int i, int i2, final ValueCallback<String> valueCallback, UCExtension uCExtension) {
        if (valueCallback == null) {
            return;
        }
        boolean z = false;
        final boolean z2 = i2 == 0;
        final boolean z3 = (i & 1) != 0;
        if (z3 && (i ^ 1) == 0) {
            z = true;
        }
        final a aVar = new a() { // from class: com.uc.webview.internal.stats.b.2
            @Override // com.p1574uc.webview.internal.stats.C23822b.a
            /* JADX INFO: renamed from: a */
            public final void mo82310a(b bVar) {
                String string;
                ValueCallback valueCallback2;
                if (bVar == null) {
                    valueCallback2 = valueCallback;
                    string = null;
                } else {
                    ValueCallback valueCallback3 = valueCallback;
                    string = z2 ? bVar.toString() : bVar.m82318b();
                    valueCallback2 = valueCallback3;
                }
                C23822b.m82306a(valueCallback2, string);
            }
        };
        if (z) {
            m82307a(aVar);
        } else {
            uCExtension.impl().serializeFirstScreenTimings(new ValueCallback<String>() { // from class: com.uc.webview.internal.stats.b.3
                @Override // android.webkit.ValueCallback
                public final /* synthetic */ void onReceiveValue(String str) {
                    String str2 = str;
                    if (TextUtils.isEmpty(str2)) {
                        C23822b.m82306a(valueCallback, str2);
                        return;
                    }
                    d dVar = new d("cmfss", aVar);
                    dVar.f74832c = z3;
                    dVar.f74833d = new b(str2);
                    dVar.mo81668a();
                }
            });
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m82307a(a aVar) {
        new d("cmsus", aVar).mo81668a();
    }

    /* JADX INFO: renamed from: com.uc.webview.internal.stats.b$c */
    /* JADX INFO: compiled from: U4Source */
    public static class c extends C23832a.bb {

        /* JADX INFO: renamed from: ah */
        private Map<String, String> f74831ah;

        public c(b bVar) {
            int i;
            File fileM81612e;
            try {
                String stringValue = GlobalSettings.getStringValue(221);
                if (!TextUtils.isEmpty(stringValue)) {
                    long jLongValue = Long.valueOf(stringValue).longValue();
                    C23712a.c cVar = (C23712a.c) C23712a.m81689a(StartupTimingKeys.START);
                    if (cVar != null) {
                        long j = cVar.f74162a.f74164a - jLongValue;
                        if (j > 0) {
                            this.f75110t = j;
                        }
                    }
                }
            } catch (Throwable unused) {
            }
            this.f75092b = bVar.m82313a(StartupTimingKeys.IS_REUSED);
            this.f75093c = bVar.m82313a(StartupTimingKeys.IS_FIRST_USED);
            this.f75094d = bVar.m82313a(StartupTimingKeys.NEED_VERIFY);
            this.f75095e = bVar.m82313a(StartupTimingKeys.INTEGRATION_TYPE);
            this.f75096f = bVar.m82313a(StartupTimingKeys.CAPABILITY_TYPE);
            this.f75097g = bVar.m82313a(StartupTimingKeys.DECIDE_RCI_REASON);
            this.f75109s = bVar.m82313a(StartupTimingKeys.INVALID_LRCI_REASON);
            this.f75098h = bVar.m82313a(StartupTimingKeys.INIT_FAILED_CODE);
            this.f75099i = bVar.m82313a(StartupTimingKeys.INIT_FAILED_MESSAGE);
            this.f75100j = bVar.m82313a(StartupTimingKeys.RE_EXTRACT_COUNT);
            this.f75101k = bVar.m82313a(StartupTimingKeys.UPDATE_FAILED_CODE);
            this.f75102l = bVar.m82313a(StartupTimingKeys.EXTRACTOR_7Z_FAILED_CODE);
            this.f75103m = bVar.m82313a(StartupTimingKeys.DETECT_LIBS_MAYBE_DAMAGED);
            this.f75104n = bVar.m82313a(StartupTimingKeys.USE_PRELOAD_CORE_DEX);
            this.f75105o = bVar.m82313a(StartupTimingKeys.USE_PRELOAD_CORE_SO);
            this.f75106p = bVar.m82313a(StartupTimingKeys.PRELOAD_CORE_DEX_LEAD_TIME);
            this.f75111u = bVar.m82317b(StartupTimingKeys.INITIALIZER);
            this.f75112v = bVar.m82319c(StartupTimingKeys.INITIALIZER);
            this.f75113w = bVar.m82317b(StartupTimingKeys.CREATE_RUNNING_CORE_INFO);
            this.f75114x = bVar.m82319c(StartupTimingKeys.CREATE_RUNNING_CORE_INFO);
            this.f75115y = bVar.m82317b(StartupTimingKeys.UPDATE_START);
            this.f75116z = bVar.m82317b(StartupTimingKeys.UPDATE_HEAD_VALIDITY);
            this.f75059A = bVar.m82317b(StartupTimingKeys.UPDATE_EXISTS);
            this.f75060B = bVar.m82317b(StartupTimingKeys.UPDATE_SUCCESS);
            this.f75061C = bVar.m82317b(StartupTimingKeys.EXTRACTOR_START);
            this.f75062D = bVar.m82317b(StartupTimingKeys.EXTRACTOR_EXISTS);
            this.f75063E = bVar.m82317b(StartupTimingKeys.EXTRACTOR_SUCCESS);
            this.f75064F = bVar.m82317b(StartupTimingKeys.CONTINUE_INIT_LIBS);
            this.f75065G = bVar.m82317b(StartupTimingKeys.LOAD_DEX);
            this.f75066H = bVar.m82319c(StartupTimingKeys.LOAD_DEX);
            this.f75067I = bVar.m82317b(StartupTimingKeys.LOAD_SO);
            this.f75068J = bVar.m82319c(StartupTimingKeys.LOAD_SO);
            this.f75069K = bVar.m82317b(StartupTimingKeys.INIT_FINISHED);
            this.f75070L = bVar.m82317b(StartupTimingKeys.INIT_CORE_FACTORY);
            this.f75071M = bVar.m82319c(StartupTimingKeys.INIT_CORE_FACTORY);
            this.f75072N = bVar.m82317b(StartupTimingKeys.INIT_CORE_ENGINE);
            this.f75073O = bVar.m82319c(StartupTimingKeys.INIT_CORE_ENGINE);
            this.f75074P = bVar.m82317b(StartupTimingKeys.INIT_NATIVE_LIBRARIES);
            this.f75075Q = bVar.m82319c(StartupTimingKeys.INIT_NATIVE_LIBRARIES);
            this.f75076R = bVar.m82317b(StartupTimingKeys.PRE_START_CORE_ENGINE);
            this.f75077S = bVar.m82319c(StartupTimingKeys.PRE_START_CORE_ENGINE);
            this.f75078T = bVar.m82317b(StartupTimingKeys.FIRST_EXPORT_WEBVIEW);
            this.f75079U = bVar.m82319c(StartupTimingKeys.FIRST_EXPORT_WEBVIEW);
            this.f75080V = bVar.m82317b(StartupTimingKeys.FIRST_EXPORT_WEBVIEW_WAIT);
            this.f75081W = bVar.m82319c(StartupTimingKeys.FIRST_EXPORT_WEBVIEW_WAIT);
            this.f75082X = bVar.m82317b(StartupTimingKeys.FIRST_AOSP_WEBVIEW);
            this.f75083Y = bVar.m82319c(StartupTimingKeys.FIRST_AOSP_WEBVIEW);
            this.f75084Z = bVar.m82317b(StartupTimingKeys.FIRST_AOSP_WEBVIEW);
            this.f75085aa = bVar.m82319c(StartupTimingKeys.FIRST_AOSP_WEBVIEW);
            this.f75086ab = bVar.m82317b(StartupTimingKeys.POST_INITIALIZER);
            this.f75087ac = bVar.m82319c(StartupTimingKeys.POST_INITIALIZER);
            this.f75088ad = bVar.m82317b(StartupTimingKeys.POST_CONTINUE_INIT_LIBS);
            this.f75089ae = bVar.m82319c(StartupTimingKeys.POST_CONTINUE_INIT_LIBS);
            this.f75090af = bVar.m82317b(StartupTimingKeys.POST_UPDATE_START);
            this.f75091ag = bVar.m82317b(StartupTimingKeys.POST_UPDATE_SUCCESS);
            int iM81648c = -1;
            try {
                fileM81612e = PathUtils.m81612e(EnvInfo.getContext());
            } catch (Throwable unused2) {
            }
            if (fileM81612e != null) {
                i = 0;
                try {
                    iM81648c = (((int) C23700d.m81648c(fileM81612e)) / 1024) / 1024;
                    File[] fileArrListFiles = fileM81612e.listFiles();
                    if (fileArrListFiles != null) {
                        for (File file : fileArrListFiles) {
                            if (file != null && file.isDirectory()) {
                                i++;
                            }
                        }
                    }
                } catch (Throwable unused3) {
                }
            } else {
                i = -1;
            }
            this.f75107q = iM81648c;
            this.f75108r = i;
        }

        /* JADX INFO: renamed from: a */
        public final synchronized Map<String, String> m82320a() {
            try {
                if (this.f74831ah == null) {
                    this.f74831ah = mo82331e();
                }
            } catch (Throwable th) {
                throw th;
            }
            return this.f74831ah;
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.internal.stats.b$d */
    /* JADX INFO: compiled from: U4Source */
    public static class d extends AbstractCallableC23708c {

        /* JADX INFO: renamed from: c */
        boolean f74832c = true;

        /* JADX INFO: renamed from: d */
        b f74833d = null;

        /* JADX INFO: renamed from: e */
        private final String f74834e;

        /* JADX INFO: renamed from: f */
        private final a f74835f;

        @Override // com.p1574uc.webview.base.task.AbstractCallableC23708c, java.util.concurrent.Callable
        public final /* synthetic */ AbstractCallableC23708c.c call() throws Exception {
            return super.call();
        }

        public d(String str, a aVar) {
            this.f74834e = str;
            this.f74835f = aVar;
        }

        @Override // com.p1574uc.webview.base.task.AbstractCallableC23708c
        /* JADX INFO: renamed from: e */
        public final String mo81673e() {
            return this.f74834e;
        }

        @Override // com.p1574uc.webview.base.task.AbstractCallableC23708c
        /* JADX INFO: renamed from: d */
        public final void mo81672d() {
            b bVar;
            if (!this.f74832c) {
                bVar = this.f74833d;
            } else {
                e eVar = new e(this.f74833d);
                if (eVar.f74837b == null) {
                    Log.m81521w("u4perf", "no start time");
                    bVar = null;
                } else {
                    eVar.m82323a(StartupTimingKeys.IS_REUSED);
                    eVar.m82323a(StartupTimingKeys.IS_FIRST_USED);
                    eVar.m82323a(StartupTimingKeys.NEED_VERIFY);
                    eVar.m82323a(StartupTimingKeys.INTEGRATION_TYPE);
                    eVar.m82323a(StartupTimingKeys.CAPABILITY_TYPE);
                    eVar.m82323a(StartupTimingKeys.DECIDE_RCI_REASON);
                    eVar.m82323a(StartupTimingKeys.INVALID_LRCI_REASON);
                    eVar.m82323a(StartupTimingKeys.INIT_FAILED_CODE);
                    eVar.m82323a(StartupTimingKeys.INIT_FAILED_MESSAGE);
                    eVar.m82323a(StartupTimingKeys.RE_EXTRACT_COUNT);
                    eVar.m82323a(StartupTimingKeys.UPDATE_FAILED_CODE);
                    eVar.m82323a(StartupTimingKeys.EXTRACTOR_7Z_FAILED_CODE);
                    eVar.m82323a(StartupTimingKeys.DETECT_LIBS_MAYBE_DAMAGED);
                    eVar.m82323a(StartupTimingKeys.USE_PRELOAD_CORE_DEX);
                    eVar.m82323a(StartupTimingKeys.USE_PRELOAD_CORE_SO);
                    eVar.m82323a(StartupTimingKeys.PRELOAD_CORE_DEX_LEAD_TIME);
                    eVar.m82324a(StartupTimingKeys.INITIALIZER, true);
                    eVar.m82324a(StartupTimingKeys.CREATE_RUNNING_CORE_INFO, true);
                    eVar.m82324a(StartupTimingKeys.UPDATE_START, false);
                    eVar.m82324a(StartupTimingKeys.UPDATE_HEAD_VALIDITY, false);
                    eVar.m82324a(StartupTimingKeys.UPDATE_EXISTS, false);
                    eVar.m82324a(StartupTimingKeys.UPDATE_SUCCESS, false);
                    eVar.m82324a(StartupTimingKeys.EXTRACTOR_START, false);
                    eVar.m82324a(StartupTimingKeys.EXTRACTOR_EXISTS, false);
                    eVar.m82324a(StartupTimingKeys.EXTRACTOR_SUCCESS, false);
                    eVar.m82324a(StartupTimingKeys.CONTINUE_INIT_LIBS, false);
                    eVar.m82324a(StartupTimingKeys.LOAD_DEX, true);
                    eVar.m82324a(StartupTimingKeys.INIT_FINISHED, false);
                    eVar.m82324a(StartupTimingKeys.INIT_CORE_FACTORY, true);
                    eVar.m82324a(StartupTimingKeys.LOAD_SO, true);
                    eVar.m82324a(StartupTimingKeys.INIT_CORE_ENGINE, true);
                    eVar.m82324a(StartupTimingKeys.INIT_NATIVE_LIBRARIES, true);
                    eVar.m82324a(StartupTimingKeys.PRE_START_CORE_ENGINE, true);
                    eVar.m82324a(StartupTimingKeys.FIRST_EXPORT_WEBVIEW, true);
                    eVar.m82324a(StartupTimingKeys.FIRST_EXPORT_WEBVIEW_WAIT, true);
                    eVar.m82324a(StartupTimingKeys.FIRST_AOSP_WEBVIEW, true);
                    eVar.m82324a(StartupTimingKeys.FIRST_AOSP_WEBVIEW, true);
                    eVar.m82324a(StartupTimingKeys.POST_INITIALIZER, true);
                    eVar.m82324a(StartupTimingKeys.POST_CONTINUE_INIT_LIBS, true);
                    eVar.m82324a(StartupTimingKeys.POST_UPDATE_START, false);
                    eVar.m82324a(StartupTimingKeys.POST_UPDATE_SUCCESS, false);
                    c cVarM82312a = eVar.f74836a.m82312a();
                    eVar.f74836a.m82316a("s0", cVarM82312a.f75111u);
                    eVar.f74836a.m82316a("s1", cVarM82312a.f75112v);
                    eVar.f74836a.m82316a("s32", cVarM82312a.f75112v);
                    eVar.f74836a.m82316a("s36", cVarM82312a.f75074P);
                    eVar.f74836a.m82316a("s35", cVarM82312a.f75075Q);
                    eVar.f74836a.m82316a("ws0", cVarM82312a.f75078T);
                    eVar.f74836a.m82316a("ws1", cVarM82312a.f75079U);
                    if (cVarM82312a.f75063E > 0) {
                        eVar.f74836a.m82316a("sp4", 1L);
                        eVar.f74836a.m82316a("s10", cVarM82312a.f75061C);
                        eVar.f74836a.m82316a("s11", cVarM82312a.f75063E);
                    }
                    bVar = eVar.f74836a;
                }
            }
            a aVar = this.f74835f;
            if (aVar != null) {
                aVar.mo82310a(bVar);
            }
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.internal.stats.b$b */
    /* JADX INFO: compiled from: U4Source */
    public static class b {

        /* JADX INFO: renamed from: a */
        private final Map<String, String> f74826a;

        /* JADX INFO: renamed from: b */
        private final Map<Integer, String> f74827b;

        /* JADX INFO: renamed from: c */
        private final Map<Integer, Long> f74828c;

        /* JADX INFO: renamed from: d */
        private final Map<Integer, Long> f74829d;

        /* JADX INFO: renamed from: e */
        private c f74830e;

        public b() {
            this(null);
        }

        public b(String str) {
            this.f74826a = new HashMap();
            this.f74827b = new HashMap();
            this.f74828c = new HashMap();
            this.f74829d = new HashMap();
            this.f74830e = null;
            if (TextUtils.isEmpty(str)) {
                return;
            }
            try {
                for (String str2 : str.split("\\`")) {
                    String[] strArrSplit = str2.trim().split("\\^");
                    if (strArrSplit != null && strArrSplit.length == 2) {
                        this.f74826a.put(strArrSplit[0], strArrSplit[1]);
                    }
                }
            } catch (Throwable unused) {
            }
        }

        /* JADX INFO: renamed from: a */
        public final String m82313a(int i) {
            return this.f74827b.get(Integer.valueOf(i));
        }

        /* JADX INFO: renamed from: b */
        public final long m82317b(int i) {
            if (this.f74828c.containsKey(Integer.valueOf(i))) {
                return this.f74828c.get(Integer.valueOf(i)).longValue();
            }
            return 0L;
        }

        /* JADX INFO: renamed from: c */
        public final long m82319c(int i) {
            if (this.f74829d.containsKey(Integer.valueOf(i))) {
                return this.f74829d.get(Integer.valueOf(i)).longValue();
            }
            return 0L;
        }

        /* JADX INFO: renamed from: a */
        public final void m82316a(String str, long j) {
            this.f74826a.put(str, String.valueOf(j));
        }

        /* JADX INFO: renamed from: a */
        public final void m82314a(int i, long j, boolean z) {
            if (j <= 0) {
                return;
            }
            (z ? this.f74829d : this.f74828c).put(Integer.valueOf(i), Long.valueOf(j));
        }

        /* JADX INFO: renamed from: a */
        public final void m82315a(int i, String str) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.f74827b.put(Integer.valueOf(i), str);
        }

        /* JADX INFO: renamed from: a */
        public final synchronized c m82312a() {
            try {
                if (this.f74830e == null && !this.f74827b.isEmpty() && !this.f74828c.isEmpty() && !this.f74829d.isEmpty()) {
                    this.f74830e = new c(this);
                }
            } catch (Throwable th) {
                throw th;
            }
            return this.f74830e;
        }

        public final String toString() {
            try {
                StringBuilder sb = new StringBuilder();
                c cVarM82312a = m82312a();
                m82311a(sb, cVarM82312a != null ? cVarM82312a.m82320a() : null);
                m82311a(sb, this.f74826a);
                return sb.toString();
            } catch (Throwable th) {
                Log.m81522w("u4perf", "toString failed", th);
                return null;
            }
        }

        /* JADX INFO: renamed from: b */
        public final String m82318b() {
            try {
                JSONObject jSONObject = new JSONObject();
                c cVarM82312a = m82312a();
                m82311a(jSONObject, cVarM82312a != null ? cVarM82312a.m82320a() : null);
                m82311a(jSONObject, this.f74826a);
                return jSONObject.toString();
            } catch (Throwable th) {
                Log.m81522w("u4perf", "toJson failed", th);
                return null;
            }
        }

        /* JADX INFO: renamed from: a */
        private static void m82311a(Object obj, Map<String, String> map) {
            if (map == null || map.isEmpty()) {
                return;
            }
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (obj instanceof JSONObject) {
                    try {
                        ((JSONObject) obj).put(key, value);
                    } catch (Throwable unused) {
                    }
                } else if (obj instanceof StringBuilder) {
                    StringBuilder sb = (StringBuilder) obj;
                    sb.append(";");
                    sb.append(key);
                    sb.append(SymbolExpUtil.SYMBOL_COLON);
                    sb.append(value);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.internal.stats.b$e */
    /* JADX INFO: compiled from: U4Source */
    public static class e {

        /* JADX INFO: renamed from: a */
        final b f74836a;

        /* JADX INFO: renamed from: b */
        final C23712a.c f74837b;

        public e(b bVar) {
            this.f74836a = bVar == null ? new b() : bVar;
            this.f74837b = (C23712a.c) C23712a.m81689a(StartupTimingKeys.START);
        }

        /* JADX INFO: renamed from: a */
        public final void m82323a(int i) {
            this.f74836a.m82315a(i, (String) C23712a.m81689a(i));
        }

        /* JADX INFO: renamed from: a */
        private long m82321a(C23712a.c cVar, boolean z) {
            C23712a.c.a aVar = this.f74837b.f74162a;
            C23712a.c.a aVar2 = z ? cVar.f74163b : cVar.f74162a;
            if (aVar == null || aVar2 == null) {
                return 0L;
            }
            return aVar2.f74164a - aVar.f74164a;
        }

        /* JADX INFO: renamed from: a */
        public final void m82324a(int i, boolean z) {
            if (((C23712a.c) C23712a.m81689a(i)) == null) {
                return;
            }
            m82322b(i, false);
            if (z) {
                m82322b(i, true);
            }
        }

        /* JADX INFO: renamed from: b */
        private void m82322b(int i, boolean z) {
            C23712a.c cVar = (C23712a.c) C23712a.m81689a(i);
            if (cVar == null) {
                return;
            }
            this.f74836a.m82314a(i, m82321a(cVar, z), z);
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m82308a(b bVar) {
        c cVarM82312a = bVar.m82312a();
        if (cVarM82312a == null) {
            Log.m81521w("u4perf", "no startup stats");
            return;
        }
        if (Log.m81513a()) {
            StringBuilder sb = new StringBuilder();
            sb.append("sdk_init=");
            sb.append(cVarM82312a.f75069K - cVarM82312a.f75111u);
            sb.append(", first_create_webview=");
            sb.append(cVarM82312a.f75079U - cVarM82312a.f75078T);
            sb.append(", create_core_info=");
            sb.append(cVarM82312a.f75114x - cVarM82312a.f75113w);
            sb.append(", start_init_core=");
            sb.append(cVarM82312a.f75064F - cVarM82312a.f75111u);
            sb.append(", load_dex=");
            sb.append(cVarM82312a.f75066H - cVarM82312a.f75065G);
            sb.append(", load_so=");
            sb.append(cVarM82312a.f75075Q - cVarM82312a.f75074P);
            sb.append(", init_native=");
            sb.append(cVarM82312a.f75068J - cVarM82312a.f75067I);
            sb.append(", init_core_engine=");
            sb.append(cVarM82312a.f75073O - cVarM82312a.f75072N);
            sb.append(", pre_start_core_engine=");
            sb.append(cVarM82312a.f75077S - cVarM82312a.f75076R);
            if (cVarM82312a.f75063E > 0) {
                sb.append(", extract=");
                sb.append(cVarM82312a.f75063E - cVarM82312a.f75061C);
            }
            if (cVarM82312a.f75060B > 0) {
                sb.append(", download=");
                sb.append(cVarM82312a.f75060B - cVarM82312a.f75115y);
            }
            if (cVarM82312a.f75110t > 0) {
                sb.append(", start_to_init=");
                sb.append(cVarM82312a.f75110t);
            }
            Log.rInfo("u4perf.startup_stats", sb.toString());
        }
        cVarM82312a.m82338l();
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m82306a(ValueCallback valueCallback, String str) {
        if (valueCallback != null) {
            try {
                valueCallback.onReceiveValue(str);
            } catch (Throwable th) {
                Log.m81522w("u4perf", "doCallback falied", th);
            }
        }
    }
}
