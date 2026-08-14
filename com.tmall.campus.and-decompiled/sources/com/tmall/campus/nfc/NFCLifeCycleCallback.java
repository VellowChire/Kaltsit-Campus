package com.tmall.campus.nfc;

import android.nfc.NfcManager;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.AppLifecycle;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: NFCLifeCycleCallback.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u0000 \u00052\u00020\u0001:\u0001\u0005B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0006"}, m86443d2 = {"Lcom/tmall/campus/nfc/NFCLifeCycleCallback;", "Lcom/tmall/campus/utils/AppLifecycle$LifecycleCallback;", "()V", "onForeground", "", "Companion", "campus_nfc_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class NFCLifeCycleCallback extends AppLifecycle.LifecycleCallback {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: NFCLifeCycleCallback.kt */
    @Metadata(m86442d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0005\u001a\u00020\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m86443d2 = {"Lcom/tmall/campus/nfc/NFCLifeCycleCallback$Companion;", "", "()V", "TAG", "", "checkNFCStatus", "", "campus_nfc_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        public final void checkNFCStatus() {
            boolean zHasSystemFeature = AppInfo.getAppContext().getPackageManager().hasSystemFeature("android.hardware.nfc");
            Logger logger = Logger.INSTANCE;
            Logger.e$default(logger, "NFCCheck", "has nfcService: " + zHasSystemFeature, null, 4, null);
            Object systemService = AppInfo.getAppContext().getSystemService("nfc");
            NfcManager nfcManager = systemService instanceof NfcManager ? (NfcManager) systemService : null;
            if (nfcManager != null) {
                Logger.e$default(logger, "NFCCheck", "nfc enabled: " + nfcManager.getDefaultAdapter().isEnabled(), null, 4, null);
                return;
            }
            Logger.e$default(logger, "NFCCheck", "nfcManager required failed", null, 4, null);
        }
    }

    @Override // com.tmall.campus.utils.AppLifecycle.LifecycleCallback
    public void onForeground() {
        INSTANCE.checkNFCStatus();
    }
}
