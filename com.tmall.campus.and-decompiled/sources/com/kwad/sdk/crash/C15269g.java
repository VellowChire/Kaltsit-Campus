package com.kwad.sdk.crash;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.library.solder.lib.ext.InterfaceC14370b;
import com.kwad.library.solder.lib.ext.PluginError;
import com.kwad.library.solder.lib.p1075a.AbstractC14351a;
import com.kwad.library.solder.lib.p1075a.AbstractC14355e;
import com.kwad.library.solder.lib.p1076b.C14360c;
import com.kwad.library.solder.lib.p1077c.C14363b;
import com.kwad.library.solder.p1074a.C14349a;
import com.kwad.sdk.core.network.idc.C15090a;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.utils.AbiUtil;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.kwad.sdk.crash.g */
/* JADX INFO: loaded from: classes5.dex */
public final class C15269g {
    private static final AtomicBoolean bek = new AtomicBoolean(false);

    /* JADX INFO: renamed from: com.kwad.sdk.crash.g$a */
    public interface a {
        /* JADX INFO: renamed from: PY */
        void mo69615PY();

        /* JADX INFO: renamed from: rc */
        void mo69616rc();
    }

    /* JADX INFO: renamed from: a */
    public static void m69708a(@NonNull C15265c c15265c, a aVar) {
        String str;
        String str2;
        String str3;
        AtomicBoolean atomicBoolean = bek;
        if (atomicBoolean.get()) {
            aVar.mo69615PY();
            return;
        }
        if (c15265c.sdkVersion.compareTo(c15265c.bdM) < 0) {
            C14994c.m68247d("AnrAndNativeExceptionSoLoadHelper", "sdkVersion:" + c15265c.sdkVersion + "*supportAppVersion:" + c15265c.bdM);
            aVar.mo69616rc();
            return;
        }
        if (!TextUtils.isEmpty(c15265c.bdN) && c15265c.sdkVersion.compareTo(c15265c.bdN) >= 0) {
            C14994c.m68247d("AnrAndNativeExceptionSoLoadHelper", "sdkVersion:" + c15265c.sdkVersion + "*maxVersionExclude:" + c15265c.bdN);
            aVar.mo69616rc();
            return;
        }
        Context context = c15265c.context;
        atomicBoolean.set(true);
        if (AbiUtil.isArm64(context)) {
            str = c15265c.bdQ;
            if (TextUtils.isEmpty(str)) {
                str = "https://p1-lm.adkwai.com/udata/pkg/KS-Android-KSAdSDk/so/exception/202406211433/ks_so-exceptionArm64v8aRelease-3.3.67-e8fbb3a5f8-666.apk";
            }
            str2 = c15265c.bdS;
            str3 = "exception-v8a";
        } else {
            str = c15265c.bdR;
            if (TextUtils.isEmpty(str)) {
                str = "https://p1-lm.adkwai.com/udata/pkg/KS-Android-KSAdSDk/so/exception/202406211433/ks_so-exceptionArmeabiv7aRelease-3.3.67-e8fbb3a5f8-666.apk";
            }
            str2 = c15265c.bdT;
            str3 = "exception-v7a";
        }
        C14994c.m68247d("AnrAndNativeExceptionSoLoadHelper", "url:" + str + " pluginName:" + str3 + " md5:" + str2);
        C14363b c14363b = new C14363b();
        c14363b.aFs = C15090a.m68628Mo().m68651eQ(str);
        c14363b.enable = true;
        c14363b.aFr = str3;
        c14363b.version = c15265c.bdL;
        c14363b.aFu = str2;
        c14363b.aFv = false;
        m69707a(context, c14363b, aVar);
    }

    /* JADX INFO: renamed from: a */
    private static void m69707a(Context context, C14363b c14363b, @Nullable final a aVar) {
        C14349a.m66132a(context, c14363b, new InterfaceC14370b.c() { // from class: com.kwad.sdk.crash.g.1
            @Override // com.kwad.library.solder.lib.ext.InterfaceC14370b.b, com.kwad.library.solder.lib.ext.InterfaceC14370b
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo64004a(AbstractC14355e abstractC14355e, AbstractC14351a abstractC14351a) {
                m69709Am();
            }

            @Override // com.kwad.library.solder.lib.ext.InterfaceC14370b.b, com.kwad.library.solder.lib.ext.InterfaceC14370b
            /* JADX INFO: renamed from: a */
            public final /* bridge */ /* synthetic */ void mo64005a(AbstractC14355e abstractC14355e, PluginError pluginError) {
                m69711a(pluginError);
            }

            /* JADX INFO: renamed from: Am */
            private void m69709Am() {
                C14994c.m68247d("AnrAndNativeExceptionSoLoadHelper", "onPostLoad");
                a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.mo69615PY();
                }
            }

            /* JADX INFO: renamed from: a */
            private void m69711a(PluginError pluginError) {
                C14994c.m68247d("AnrAndNativeExceptionSoLoadHelper", "onFail thread=" + Thread.currentThread().getName() + "\n" + pluginError);
                a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.mo69616rc();
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.library.solder.lib.ext.InterfaceC14370b.b, com.kwad.library.solder.lib.ext.InterfaceC14370b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void mo65550f(C14360c c14360c) {
                super.mo65550f(c14360c);
                C14994c.m68247d("AnrAndNativeExceptionSoLoadHelper", "onCanceled thread=" + Thread.currentThread().getName());
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.library.solder.lib.ext.InterfaceC14370b.b, com.kwad.library.solder.lib.ext.InterfaceC14370b
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public void mo64008d(C14360c c14360c) {
                super.mo64008d(c14360c);
                C14994c.m68247d("AnrAndNativeExceptionSoLoadHelper", "onPostUpdate thread=" + Thread.currentThread().getName());
            }
        });
    }
}
