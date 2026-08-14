package com.beizi.fusion.asnp.common.analyse2.base.model.biz;

import com.anythink.core.p212d.p214b.C5255e;
import com.beizi.fusion.InterfaceC6325k2;
import com.beizi.fusion.InterfaceC6439ng;
import com.beizi.fusion.asnp.common.analyse2.base.model.Analyse2JsonLog;
import com.beizi.fusion.asnp.common.analyse2.base.model.AnalyseBasicReceiveLog;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class AMPSExtraAdInfoLog extends AnalyseBasicReceiveLog {

    @InterfaceC6439ng(key = "deepLink")
    private List<String> deeplink;

    @InterfaceC6439ng(key = "desc")
    private String desc;

    @InterfaceC6439ng(key = "materialUrl")
    private List<String> materialUrl;

    @InterfaceC6439ng(key = C5255e.a.f18114h)
    private String price;

    @InterfaceC6439ng(key = "title")
    private String title;

    @InterfaceC6439ng(key = "url")
    private List<String> url;

    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class AMPSExtraAdInfoLogWrapper extends Analyse2JsonLog implements InterfaceC6325k2.a {

        @InterfaceC6439ng(key = "deepLink")
        private List<String> deeplink;

        @InterfaceC6439ng(key = "desc")
        private String desc;

        @InterfaceC6439ng(key = "materialUrl")
        private List<String> materialUrl;

        @InterfaceC6439ng(key = C5255e.a.f18114h)
        private String price;

        @InterfaceC6439ng(key = "title")
        private String title;

        @InterfaceC6439ng(key = "url")
        private List<String> url;

        public AMPSExtraAdInfoLogWrapper(AMPSExtraAdInfoLog aMPSExtraAdInfoLog) {
            this.title = aMPSExtraAdInfoLog.title;
            this.desc = aMPSExtraAdInfoLog.desc;
            this.materialUrl = aMPSExtraAdInfoLog.materialUrl;
            this.price = aMPSExtraAdInfoLog.price;
            this.url = aMPSExtraAdInfoLog.url;
            this.deeplink = aMPSExtraAdInfoLog.deeplink;
        }
    }

    public AMPSExtraAdInfoLog(JSONObject jSONObject) {
        super(jSONObject);
    }

    /* JADX INFO: renamed from: a */
    public AMPSExtraAdInfoLogWrapper m19954a() {
        return new AMPSExtraAdInfoLogWrapper(this);
    }
}
