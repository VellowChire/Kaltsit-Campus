package com.p1574uc.webview.internal.setup;

import android.text.TextUtils;
import com.p1574uc.webview.base.C23688b;
import com.p1574uc.webview.base.EnvInfo;
import com.p1574uc.webview.base.ErrorCode;
import com.p1574uc.webview.base.Log;
import com.p1574uc.webview.base.UCKnownException;
import com.p1574uc.webview.base.p1576io.C23700d;
import com.p1574uc.webview.base.p1576io.PathUtils;
import com.p1574uc.webview.base.task.AbstractCallableC23708c;
import com.p1574uc.webview.base.timing.StartupTimingKeys;
import com.p1574uc.webview.export.Build;
import com.p1574uc.webview.export.extension.ICoreVersion;
import com.tmall.campus.messager.chat.bean.ErrorMessageInfo;
import java.util.Arrays;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.uc.webview.internal.setup.f */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
final class C23802f extends AbstractCallableC23708c {

    /* JADX INFO: renamed from: f */
    private static final String f74659f = "f";

    /* JADX INFO: renamed from: c */
    C23810n f74660c;

    /* JADX INFO: renamed from: d */
    C23808l f74661d;

    /* JADX INFO: renamed from: e */
    UCKnownException f74662e;

    /* JADX INFO: renamed from: g */
    private final String f74663g;

    @Override // com.p1574uc.webview.base.task.AbstractCallableC23708c
    /* JADX INFO: renamed from: f */
    public final int mo81674f() {
        return StartupTimingKeys.FAILURE_REPORTER;
    }

    @Override // com.p1574uc.webview.base.task.AbstractCallableC23708c, java.util.concurrent.Callable
    public final /* synthetic */ AbstractCallableC23708c.c call() throws Exception {
        return super.call();
    }

    /* JADX INFO: renamed from: h */
    public static C23802f m82117h() {
        return new C23802f("ucbsinit");
    }

    private C23802f(String str) {
        this.f74663g = str;
    }

    @Override // com.p1574uc.webview.base.task.AbstractCallableC23708c
    /* JADX INFO: renamed from: e */
    public final String mo81673e() {
        return f74659f;
    }

    @Override // com.p1574uc.webview.base.task.AbstractCallableC23708c
    /* JADX INFO: renamed from: a */
    public final AbstractCallableC23708c mo81668a() {
        return m81669a(1000L);
    }

    @Override // com.p1574uc.webview.base.task.AbstractCallableC23708c
    /* JADX INFO: renamed from: d */
    public final void mo81672d() {
        C23688b.a aVarM82118i = m82118i();
        if (aVarM82118i != null) {
            C23688b.m81544a(aVarM82118i);
        }
    }

    /* JADX INFO: renamed from: i */
    private C23688b.a m82118i() {
        String string;
        if (TextUtils.isEmpty(this.f74663g)) {
            Log.m81521w(f74659f, "buildLogInfo invalid type");
            return null;
        }
        UCKnownException uCKnownExceptionException = this.f74662e;
        if (uCKnownExceptionException == null) {
            C23808l c23808l = this.f74661d;
            uCKnownExceptionException = (c23808l == null || c23808l.failedInfo() == null) ? null : this.f74661d.failedInfo().exception();
        }
        if (uCKnownExceptionException == null) {
            Log.m81521w(f74659f, "buildLogInfo invalid exception");
            return null;
        }
        Throwable rootCause = uCKnownExceptionException.getRootCause();
        C23688b.a aVar = new C23688b.a(this.f74663g, rootCause);
        ICoreVersion iCoreVersion = ICoreVersion.Instance.get();
        if (iCoreVersion != null) {
            aVar.m81551a("coreVersion", iCoreVersion.version()).m81551a("coreTimestamp", iCoreVersion.buildTimestamp());
        }
        int iErrCode = uCKnownExceptionException.errCode();
        String strErrMsg = uCKnownExceptionException.errMsg();
        if (rootCause instanceof UCKnownException) {
            StringBuilder sb = new StringBuilder();
            sb.append(iErrCode);
            if (!TextUtils.isEmpty(uCKnownExceptionException.errCodeDescription())) {
                sb.append(SymbolExpUtil.SYMBOL_COLON);
                sb.append(uCKnownExceptionException.errCodeDescription());
            }
            if (!TextUtils.isEmpty(strErrMsg)) {
                sb.append(SymbolExpUtil.SYMBOL_COLON);
                sb.append(strErrMsg);
            }
            string = sb.toString();
            aVar.m81551a("stackFunc", string);
        } else {
            string = rootCause.toString();
        }
        aVar.m81551a("ucbsVersion", Build.Version.NAME).m81551a("supportMin", Build.Version.SUPPORT_U4_MIN).m81551a("apiLevel", String.valueOf(Build.Version.API_LEVEL)).m81551a("errorCode", String.valueOf(iErrCode)).m81551a(ErrorMessageInfo.KEY, strErrMsg).m81551a("k_reason", string);
        if (!ErrorCode.COMPATIABLE_NOT_SUPPORT_ARCH.equals(iErrCode)) {
            C23810n c23810n = this.f74660c;
            C23688b.a aVarM81552b = aVar.m81552b("setupConfigs", c23810n != null ? c23810n.toString() : "null");
            C23808l c23808l2 = this.f74661d;
            aVarM81552b.m81552b("runningCore", c23808l2 != null ? c23808l2.toString() : "null").m81552b("rootDirFiles", C23700d.m81635a(EnvInfo.getContext()));
            C23808l c23808l3 = this.f74661d;
            String strM82116a = c23808l3 != null ? m82116a(c23808l3.coreClassLoader()) : null;
            if (!TextUtils.isEmpty(strM82116a)) {
                aVar.m81552b("nativeLibsInfo", strM82116a);
            }
            Map<String, String> map = PathUtils.f74085a;
            if (map != null) {
                aVar.m81552b("namesMap", map.toString());
            }
        }
        StringBuilder sb2 = new StringBuilder();
        try {
            Log.m81511a(sb2);
        } catch (Throwable th) {
            sb2.append("flushCachedLogs failed:" + Log.m81509a(th));
        }
        aVar.m81552b("init logs", sb2.toString());
        return aVar;
    }

    /* JADX INFO: renamed from: a */
    public static String m82116a(ClassLoader classLoader) {
        String[][] strArrM81480a;
        if (classLoader == null || (strArrM81480a = EnvInfo.m81480a(classLoader)) == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder("[name, length, md5, sha1, sha256]\n");
        for (String[] strArr : strArrM81480a) {
            sb.append(Arrays.toString(strArr));
            sb.append("\n");
        }
        return sb.toString();
    }
}
