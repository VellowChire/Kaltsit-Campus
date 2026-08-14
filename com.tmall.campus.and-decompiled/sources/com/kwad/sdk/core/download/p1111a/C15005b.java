package com.kwad.sdk.core.download.p1111a;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15530h;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.sdk.core.download.a.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C15005b {

    /* JADX INFO: renamed from: com.kwad.sdk.core.download.a.b$a */
    public interface a {
        /* JADX INFO: renamed from: aT */
        void mo63345aT(int i);

        void onError(Throwable th);

        void onPreStart();

        void onStart();

        void onSuccess();

        /* JADX INFO: renamed from: qG */
        void mo63346qG();

        /* JADX INFO: renamed from: qH */
        boolean mo63347qH();
    }

    /* JADX INFO: renamed from: com.kwad.sdk.core.download.a.b$b */
    public static class b implements a {
        @Override // com.kwad.sdk.core.download.p1111a.C15005b.a
        /* JADX INFO: renamed from: aT */
        public final void mo63345aT(int i) {
        }

        @Override // com.kwad.sdk.core.download.p1111a.C15005b.a
        public void onError(Throwable th) {
        }

        @Override // com.kwad.sdk.core.download.p1111a.C15005b.a
        public final void onPreStart() {
        }

        @Override // com.kwad.sdk.core.download.p1111a.C15005b.a
        public void onStart() {
        }

        @Override // com.kwad.sdk.core.download.p1111a.C15005b.a
        public void onSuccess() {
        }

        @Override // com.kwad.sdk.core.download.p1111a.C15005b.a
        /* JADX INFO: renamed from: qG */
        public final void mo63346qG() {
        }

        @Override // com.kwad.sdk.core.download.p1111a.C15005b.a
        /* JADX INFO: renamed from: qH */
        public final boolean mo63347qH() {
            return false;
        }
    }

    /* JADX INFO: renamed from: I */
    public static int m68358I(Context context, String str) {
        return m68359a(context, str, new b());
    }

    /* JADX INFO: renamed from: a */
    public static int m68359a(Context context, String str, @NonNull a aVar) {
        if (TextUtils.isEmpty(str) || context == null) {
            if (TextUtils.isEmpty(str)) {
                aVar.mo63345aT(3);
            } else if (context == null) {
                aVar.mo63345aT(4);
            }
            return 0;
        }
        try {
            aVar.onPreStart();
            C14994c.m68247d("DeepLinkUtil", "handleDeepLink: " + str);
            Uri uri = Uri.parse(str);
            InterfaceC15530h interfaceC15530h = (InterfaceC15530h) ServiceProvider.get(InterfaceC15530h.class);
            int iMo70164cQ = interfaceC15530h != null ? interfaceC15530h.mo70164cQ(uri.getScheme()) : -1;
            Intent intent = new Intent();
            intent.setAction("android.intent.action.VIEW");
            intent.setData(uri);
            C14994c.m68247d("DeepLinkUtil", "handleDeepLink: configFlags: " + iMo70164cQ);
            if (iMo70164cQ > 0) {
                intent.setFlags(iMo70164cQ);
            } else {
                intent.setFlags(268435456);
            }
            List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 65536);
            if (listQueryIntentActivities != null && listQueryIntentActivities.size() > 0) {
                aVar.onStart();
                context.startActivity(intent);
                aVar.onSuccess();
                return 1;
            }
            aVar.mo63346qG();
            if (!aVar.mo63347qH()) {
                return 0;
            }
            aVar.onStart();
            context.startActivity(intent);
            aVar.onSuccess();
            return 1;
        } catch (Throwable th) {
            aVar.onError(th);
            return -1;
        }
    }
}
