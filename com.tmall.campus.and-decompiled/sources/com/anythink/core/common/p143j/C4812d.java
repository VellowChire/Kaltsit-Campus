package com.anythink.core.common.p143j;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.anythink.core.api.ATDebuggerConfig;
import com.anythink.core.common.p117d.C4569s;
import com.google.android.ump.ConsentDebugSettings;
import com.google.android.ump.ConsentForm;
import com.google.android.ump.ConsentInformation;
import com.google.android.ump.ConsentRequestParameters;
import com.google.android.ump.FormError;
import com.google.android.ump.UserMessagingPlatform;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.anythink.core.common.j.d */
/* JADX INFO: loaded from: classes2.dex */
public class C4812d {

    /* JADX INFO: renamed from: a */
    private static volatile C4812d f14607a;

    /* JADX INFO: renamed from: b */
    private final ConsentInformation f14608b;

    /* JADX INFO: renamed from: com.anythink.core.common.j.d$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo11399a(String str);

        /* JADX INFO: renamed from: a */
        void mo11400a(boolean z);
    }

    /* JADX INFO: renamed from: a */
    public static C4812d m11411a(Context context) {
        if (f14607a == null) {
            synchronized (C4812d.class) {
                try {
                    if (f14607a == null) {
                        f14607a = new C4812d(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f14607a;
    }

    private C4812d(Context context) {
        this.f14608b = UserMessagingPlatform.getConsentInformation(context);
    }

    /* JADX INFO: renamed from: a */
    public final void m11414a(final Activity activity, final a aVar) {
        ConsentRequestParameters consentRequestParametersBuild;
        Context applicationContext = activity.getApplicationContext();
        ATDebuggerConfig aTDebuggerConfigM8226C = C4569s.m8182b().m8226C();
        if (aTDebuggerConfigM8226C != null && !TextUtils.isEmpty(aTDebuggerConfigM8226C.getUMPTestDeviceId())) {
            consentRequestParametersBuild = new ConsentRequestParameters.Builder().setConsentDebugSettings(new ConsentDebugSettings.Builder(applicationContext).setDebugGeography(1).addTestDeviceHashedId(aTDebuggerConfigM8226C.getUMPTestDeviceId()).build()).build();
        } else {
            consentRequestParametersBuild = new ConsentRequestParameters.Builder().build();
        }
        this.f14608b.requestConsentInfoUpdate(activity, consentRequestParametersBuild, new ConsentInformation.OnConsentInfoUpdateSuccessListener() { // from class: com.anythink.core.common.j.d.1
            public final void onConsentInfoUpdateSuccess() {
                if (C4812d.this.f14608b.isConsentFormAvailable()) {
                    if (C4812d.this.f14608b.getConsentStatus() == 2) {
                        UserMessagingPlatform.loadAndShowConsentFormIfRequired(activity, new ConsentForm.OnConsentFormDismissedListener() { // from class: com.anythink.core.common.j.d.1.1
                            public final void onConsentFormDismissed(@Nullable FormError formError) {
                                if (formError != null) {
                                    aVar.mo11399a("UMP Consent failed to show form.");
                                } else {
                                    aVar.mo11400a(true);
                                }
                            }
                        });
                        return;
                    } else {
                        aVar.mo11400a(false);
                        return;
                    }
                }
                aVar.mo11399a("UMP Consent failed to load form.");
            }
        }, new ConsentInformation.OnConsentInfoUpdateFailureListener() { // from class: com.anythink.core.common.j.d.2
            public final void onConsentInfoUpdateFailure(@NonNull FormError formError) {
                a aVar2 = aVar;
                if (aVar2 != null) {
                    if (formError != null) {
                        StringBuilder sb = new StringBuilder("UMP Consent InfoUpdateFailure,error:");
                        sb.append(formError.getErrorCode());
                        sb.append(SymbolExpUtil.SYMBOL_COMMA);
                        sb.append(formError.getMessage());
                        aVar2.mo11399a(sb.toString() != null ? formError.getMessage() : "");
                        return;
                    }
                    aVar2.mo11399a("UMP Consent InfoUpdateFailure");
                }
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final boolean m11415a() {
        return this.f14608b.getPrivacyOptionsRequirementStatus() == ConsentInformation.PrivacyOptionsRequirementStatus.REQUIRED;
    }

    /* JADX INFO: renamed from: b */
    private void m11413b(Activity activity, a aVar) {
        try {
            if (m11415a()) {
                C4569s.m8182b().m8293b(new AnonymousClass3(activity, aVar));
            } else {
                aVar.mo11399a("isPrivacyOptionsRequired is not.");
            }
        } catch (Throwable th) {
            aVar.mo11399a("secondAdsConsent:" + th.getMessage());
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.j.d$3, reason: invalid class name */
    public class AnonymousClass3 implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Activity f14615a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ a f14616b;

        public AnonymousClass3(Activity activity, a aVar) {
            this.f14615a = activity;
            this.f14616b = aVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            UserMessagingPlatform.showPrivacyOptionsForm(this.f14615a, new ConsentForm.OnConsentFormDismissedListener() { // from class: com.anythink.core.common.j.d.3.1
                public final void onConsentFormDismissed(@Nullable FormError formError) {
                    if (formError != null) {
                        AnonymousClass3.this.f14616b.mo11399a("UMP Consent failed to show form.");
                    } else {
                        AnonymousClass3.this.f14616b.mo11400a(true);
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m11416b() {
        return this.f14608b.canRequestAds();
    }
}
