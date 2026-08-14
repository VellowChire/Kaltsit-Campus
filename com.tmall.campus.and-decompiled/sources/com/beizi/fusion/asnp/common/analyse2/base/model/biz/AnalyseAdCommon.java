package com.beizi.fusion.asnp.common.analyse2.base.model.biz;

import android.text.TextUtils;
import com.beizi.fusion.AbstractC6279ib;
import com.beizi.fusion.AbstractC6495pg;
import com.beizi.fusion.AbstractC6530qn;
import com.beizi.fusion.InterfaceC6325k2;
import com.beizi.fusion.InterfaceC6439ng;
import com.beizi.fusion.asnp.common.analyse2.base.model.AnalyseBasicReceiveLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class AnalyseAdCommon extends AnalyseBasicReceiveLog {

    @InterfaceC6439ng(key = "cache_session_id")
    private String cacheSessionID;

    @InterfaceC6439ng(key = "ad_type")
    private String mAdType;

    @InterfaceC6439ng(key = "currency")
    private String mCurrency;

    @InterfaceC6439ng(key = "custom_data")
    private String mCustomData;

    @InterfaceC6439ng(key = "hex_id")
    private String mHex;

    @InterfaceC6439ng(key = "quantity")
    private String mQuantity;

    @InterfaceC6439ng(key = "session_id")
    private String mSessionID;

    @InterfaceC6439ng(key = "space_id")
    private String mSpaceID;

    @InterfaceC6439ng(key = "time_out")
    private String mTimeout;

    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class AnalyseSessionCommonLogWrapper extends AbstractC6279ib implements InterfaceC6325k2.b {

        @InterfaceC6439ng(key = "event_list")
        private List<InterfaceC6325k2.a> adEventLogs;

        @InterfaceC6439ng(key = "cache_session_id")
        private String cacheSessionID;

        @InterfaceC6439ng(key = "ad_type")
        private String mAdType;

        @InterfaceC6439ng(key = "currency")
        private String mCurrency;

        @InterfaceC6439ng(key = "custom_data")
        private String mCustomData;

        @InterfaceC6439ng(key = "hex_id")
        private String mHex;

        @InterfaceC6439ng(key = "quantity")
        private String mQuantity;

        @InterfaceC6439ng(key = "session_id")
        private String mSessionID;

        @InterfaceC6439ng(key = "space_id")
        private String mSpaceID;

        @InterfaceC6439ng(key = "time_out")
        private String mTimeout;

        @Override // com.beizi.fusion.InterfaceC6325k2.b
        /* JADX INFO: renamed from: b */
        public void mo20001b(List list) {
            if (list == null || list.isEmpty()) {
                return;
            }
            ArrayList arrayList = new ArrayList(list.size());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((AnalyseAdEventLog) it.next()).mo20002a());
            }
            this.adEventLogs = arrayList;
        }

        private AnalyseSessionCommonLogWrapper(AnalyseAdCommon analyseAdCommon) {
            JSONArray jSONArrayM23788b;
            this.mSpaceID = analyseAdCommon.mSpaceID;
            this.mSessionID = analyseAdCommon.mSessionID;
            this.mAdType = analyseAdCommon.mAdType;
            this.mCurrency = analyseAdCommon.mCurrency;
            this.mCustomData = analyseAdCommon.mCustomData;
            this.mTimeout = analyseAdCommon.mTimeout;
            this.mQuantity = analyseAdCommon.mQuantity;
            this.cacheSessionID = analyseAdCommon.cacheSessionID;
            String str = analyseAdCommon.mHex;
            this.mHex = str;
            if (TextUtils.isEmpty(str)) {
                this.mHex = AbstractC6530qn.m24023a(this.mSessionID) + "";
            }
            if (TextUtils.isEmpty(this.mCurrency) || (jSONArrayM23788b = AbstractC6495pg.m23788b(this.mCurrency)) == null || jSONArrayM23788b.length() <= 0) {
                return;
            }
            this.mCurrency = AbstractC6495pg.m23774a(jSONArrayM23788b, 0);
        }
    }

    public AnalyseAdCommon(JSONObject jSONObject) {
        super(jSONObject);
    }

    /* JADX INFO: renamed from: a */
    public InterfaceC6325k2.b m19999a() {
        return new AnalyseSessionCommonLogWrapper();
    }

    /* JADX INFO: renamed from: b */
    public String m20000b() {
        return this.mSessionID;
    }
}
