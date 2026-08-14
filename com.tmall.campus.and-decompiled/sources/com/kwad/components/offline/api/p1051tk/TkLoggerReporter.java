package com.kwad.components.offline.api.p1051tk;

import com.kwad.components.offline.api.OfflineHostProvider;
import com.kwad.sdk.commercial.C14480d;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class TkLoggerReporter {

    public static final class Holder {
        private static final TkLoggerReporter sInstance = new TkLoggerReporter();

        private Holder() {
        }
    }

    private TkLoggerReporter() {
    }

    public static TkLoggerReporter get() {
        return Holder.sInstance;
    }

    private void reportEvent(String str, String str2, JSONObject jSONObject, C14480d c14480d) {
        OfflineHostProvider.getApi().loggerReporter().reportEvent(c14480d);
    }

    public final void reportTKDownload(String str, JSONObject jSONObject) {
        OfflineHostProvider.getApi().loggerReporter().reportEvent(C14480d.m66884In().m66890do(str).m66892g(0.1d).m66886Q("ad_tk_download_performance", "download_state").m66895i(jSONObject));
    }

    public final void reportTKSODownload(String str, JSONObject jSONObject) {
        OfflineHostProvider.getApi().loggerReporter().reportEvent(C14480d.m66884In().m66890do(str).m66892g(0.1d).m66886Q("ad_tk_so_download_event", "download_state").m66895i(jSONObject));
    }

    public final void reportTKSOLoad(String str, JSONObject jSONObject) {
        OfflineHostProvider.getApi().loggerReporter().reportEvent(C14480d.m66884In().m66890do(str).m66892g(0.1d).m66886Q("ad_tk_so_load_performence", "download_state").m66895i(jSONObject));
    }

    public final void reportTKPerform(String str, JSONObject jSONObject) {
        OfflineHostProvider.getApi().loggerReporter().reportEvent(C14480d.m66884In().m66890do(str).m66892g(0.1d).m66894i(0.001d).m66886Q("ad_tk_render_performance", "render_state").m66895i(jSONObject));
    }
}
