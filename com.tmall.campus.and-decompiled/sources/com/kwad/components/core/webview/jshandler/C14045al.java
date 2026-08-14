package com.kwad.components.core.webview.jshandler;

import android.os.Handler;
import android.os.Looper;
import android.view.ViewGroup;
import android.webkit.WebView;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.webview.C15229b;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.al */
/* JADX INFO: loaded from: classes5.dex */
public final class C14045al implements InterfaceC15240a {
    private final WebView ade;
    private boolean aqM;
    private Handler aqd;

    @Nullable
    private InterfaceC15242c aqe;

    /* JADX INFO: renamed from: fm */
    @Nullable
    private b f59456fm;

    /* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.al$b */
    public interface b {
        @MainThread
        /* JADX INFO: renamed from: a */
        void mo59364a(@NonNull a aVar);
    }

    public C14045al(C15229b c15229b, @Nullable b bVar) {
        this(c15229b, bVar, true);
    }

    private C14045al(C15229b c15229b, @Nullable b bVar, boolean z) {
        this.aqM = true;
        this.aqd = new Handler(Looper.getMainLooper());
        this.ade = c15229b.ade;
        this.f59456fm = bVar;
        this.aqM = true;
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "initKsAdFrame";
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        this.aqe = interfaceC15242c;
        try {
            JSONObject jSONObject = new JSONObject(str);
            final a aVar = new a();
            aVar.parseJson(jSONObject);
            this.aqd.post(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.webview.jshandler.al.1
                @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                public final void doTask() {
                    if (C14045al.this.ade != null && C14045al.this.aqM) {
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) C14045al.this.ade.getLayoutParams();
                        marginLayoutParams.width = -1;
                        a aVar2 = aVar;
                        marginLayoutParams.height = aVar2.height;
                        marginLayoutParams.leftMargin = aVar2.leftMargin;
                        marginLayoutParams.rightMargin = aVar2.rightMargin;
                        marginLayoutParams.bottomMargin = aVar2.bottomMargin;
                        C14045al.this.ade.setLayoutParams(marginLayoutParams);
                    }
                    if (C14045al.this.f59456fm != null) {
                        C14045al.this.f59456fm.mo59364a(aVar);
                    }
                }
            });
            this.aqd.post(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.webview.jshandler.al.2
                @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                public final void doTask() {
                    if (C14045al.this.aqe != null) {
                        C14045al.this.aqe.mo64925b(null);
                    }
                }
            });
        } catch (JSONException e) {
            C14994c.printStackTrace(e);
            interfaceC15242c.onError(-1, e.getMessage());
        }
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
        this.aqe = null;
        this.f59456fm = null;
        this.aqd.removeCallbacksAndMessages(null);
    }

    /* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.al$a */
    public static final class a implements InterfaceC14555b {
        public int bottomMargin;
        public int height;
        public int leftMargin;
        public int rightMargin;

        @Override // com.kwad.sdk.core.InterfaceC14555b
        public final void parseJson(@Nullable JSONObject jSONObject) {
            if (jSONObject == null) {
                return;
            }
            this.height = jSONObject.optInt("height");
            this.leftMargin = jSONObject.optInt("leftMargin");
            this.rightMargin = jSONObject.optInt("rightMargin");
            this.bottomMargin = jSONObject.optInt("bottomMargin");
        }

        @Override // com.kwad.sdk.core.InterfaceC14555b
        public final JSONObject toJson() {
            JSONObject jSONObject = new JSONObject();
            C15548ac.putValue(jSONObject, "height", this.height);
            C15548ac.putValue(jSONObject, "leftMargin", this.leftMargin);
            C15548ac.putValue(jSONObject, "rightMargin", this.rightMargin);
            C15548ac.putValue(jSONObject, "bottomMargin", this.bottomMargin);
            return jSONObject;
        }
    }
}
