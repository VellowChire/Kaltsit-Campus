package com.kwad.components.core.webview.jshandler;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.response.p1125a.C15131a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import java.io.Serializable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class WebCardVideoPositionHandler implements InterfaceC15240a {
    private InterfaceC14026a arQ;
    private VideoPosition arP = new VideoPosition();

    /* JADX INFO: renamed from: jk */
    private Handler f59431jk = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.WebCardVideoPositionHandler$a */
    public interface InterfaceC14026a {
        /* JADX INFO: renamed from: a */
        void mo59857a(VideoPosition videoPosition);
    }

    public WebCardVideoPositionHandler(InterfaceC14026a interfaceC14026a) {
        this.arQ = interfaceC14026a;
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        try {
            this.arP.parseJson(new JSONObject(str));
            if (this.arQ != null) {
                this.f59431jk.post(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.webview.jshandler.WebCardVideoPositionHandler.1
                    @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                    public final void doTask() {
                        WebCardVideoPositionHandler.this.arQ.mo59857a(WebCardVideoPositionHandler.this.arP);
                    }
                });
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        interfaceC15242c.mo64925b(null);
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
        this.f59431jk.removeCallbacksAndMessages(null);
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "videoPosition";
    }

    @KsJson
    public static final class VideoPosition extends C15131a implements Serializable {
        private static final long serialVersionUID = -3445790097441569428L;
        public int borderRadius;
        public KSAdJSCornerModel cornerRadius;
        public int height;
        public double heightWidthRation;
        public int leftMargin;
        public double leftMarginRation;
        public int topMargin;
        public double topMarginRation;
        public int width;
        public double widthRation;

        @KsJson
        public static class KSAdJSCornerModel extends C15131a implements Serializable {
            private static final long serialVersionUID = -1503191931449786332L;
            public double bottomLeft;
            public double bottomRight;
            public double topLeft;
            public double topRight;
        }

        @Override // com.kwad.sdk.core.response.p1125a.C15131a
        public final void afterParseJson(@Nullable JSONObject jSONObject) {
            super.afterParseJson(jSONObject);
            if (jSONObject.has("cornerRadius")) {
                KSAdJSCornerModel kSAdJSCornerModel = new KSAdJSCornerModel();
                this.cornerRadius = kSAdJSCornerModel;
                kSAdJSCornerModel.parseJson(jSONObject.optJSONObject("cornerRadius"));
            }
        }
    }
}
