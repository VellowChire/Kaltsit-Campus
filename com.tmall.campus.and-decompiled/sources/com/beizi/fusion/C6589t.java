package com.beizi.fusion;

import android.content.Context;
import android.text.TextUtils;
import com.anythink.network.beizi.BzATConst;
import com.beizi.fusion.InterfaceC6336kd;
import com.beizi.fusion.InterfaceC6817ze;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.AdItemModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.bid.BidAuction;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.bid.BiddingModel3;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.NativeModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.asset.AssetModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.down.DownloadInfoModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.link.LinkModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.report.rule.CSensorModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.trace.AdTraceModel;
import com.taobao.android.dinamicx.widget.XQRichTextView;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.beizi.fusion.t */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6589t {

    /* JADX INFO: renamed from: a */
    private static volatile C6589t f26416a;

    private C6589t() {
    }

    /* JADX INFO: renamed from: a */
    public static C6589t m24543a() {
        if (f26416a == null) {
            synchronized (C6589t.class) {
                try {
                    if (f26416a == null) {
                        f26416a = new C6589t();
                    }
                } finally {
                }
            }
        }
        return f26416a;
    }

    /* JADX INFO: renamed from: a */
    public Map m24549a(Context context, AbstractC6138da abstractC6138da, AdTraceModel adTraceModel, AdItemModel adItemModel) {
        if (abstractC6138da != null && adTraceModel != null) {
            HashMap map = new HashMap();
            m24547a(map, abstractC6138da, adTraceModel, adItemModel);
            m24545a(context, map, abstractC6138da, adItemModel);
            m24546a(map, abstractC6138da, adTraceModel);
            return map;
        }
        return Collections.EMPTY_MAP;
    }

    /* JADX INFO: renamed from: a */
    private void m24547a(Map map, AbstractC6138da abstractC6138da, AdTraceModel adTraceModel, AdItemModel adItemModel) {
        if (adTraceModel == null || abstractC6138da == null) {
            return;
        }
        JSONObject jSONObjectM23789b = AbstractC6495pg.m23789b();
        AbstractC6495pg.m23785a(jSONObjectM23789b, BzATConst.BZ_REQUEST_ID, adTraceModel.getRequestTracSessionID());
        int iM24338a = AbstractC6561s.m24338a(abstractC6138da.m20683c(), "materialInfo", 0);
        if (iM24338a > 0 && adItemModel != null && (iM24338a == 1 || iM24338a == 101 || iM24338a == 1001)) {
            JSONObject jSONObjectM24544a = m24544a(adTraceModel, adItemModel);
            if (iM24338a == 101 || iM24338a == 1001) {
                m24548a(jSONObjectM24544a, adItemModel);
                if (iM24338a == 1001) {
                    String orderID = adTraceModel.getOrderID();
                    if (!TextUtils.isEmpty(orderID)) {
                        AbstractC6495pg.m23785a(jSONObjectM24544a, "orderId", orderID);
                    }
                }
            }
            AbstractC6495pg.m23785a(jSONObjectM23789b, "materialInfo", jSONObjectM24544a);
        }
        map.put("materialInfo", jSONObjectM23789b.toString());
    }

    /* JADX INFO: renamed from: a */
    private JSONObject m24544a(AdTraceModel adTraceModel, AdItemModel adItemModel) {
        String url;
        List<AssetModel> asset = adItemModel.getNativeModel() != null ? adItemModel.getNativeModel().getAsset() : null;
        JSONObject jSONObjectM23789b = AbstractC6495pg.m23789b();
        AbstractC6495pg.m23785a(jSONObjectM23789b, "crid", adTraceModel.getCreateID());
        String url2 = "";
        if (asset == null || asset.isEmpty()) {
            url = "";
        } else {
            url = "";
            for (AssetModel assetModel : asset) {
                if (assetModel != null && "1001".equals(assetModel.getId()) && assetModel.getImage() != null) {
                    url2 = assetModel.getImage().getUrl();
                }
                if (assetModel != null && assetModel.getVideo() != null) {
                    url = assetModel.getVideo().getUrl();
                }
            }
        }
        if (!TextUtils.isEmpty(url2)) {
            AbstractC6495pg.m23785a(jSONObjectM23789b, XQRichTextView.IMAGE_URL, url2);
        }
        if (!TextUtils.isEmpty(url)) {
            AbstractC6495pg.m23785a(jSONObjectM23789b, "videoUrl", url);
        }
        return jSONObjectM23789b;
    }

    /* JADX INFO: renamed from: a */
    private void m24548a(JSONObject jSONObject, AdItemModel adItemModel) {
        if (adItemModel == null || adItemModel.getNativeModel() == null) {
            return;
        }
        NativeModel nativeModel = adItemModel.getNativeModel();
        DownloadInfoModel downloadInfo = nativeModel.getDownloadInfo();
        LinkModel link = nativeModel.getLink();
        if (link != null) {
            AbstractC6495pg.m23785a(jSONObject, "deeplinkUrl", link.getDeeplink());
            AbstractC6495pg.m23785a(jSONObject, "landingPageUrl", link.getLandingPageURL());
            AbstractC6495pg.m23785a(jSONObject, "downloadUrl", link.getDownloadURL());
            if (downloadInfo != null) {
                AbstractC6495pg.m23785a(jSONObject, "packageName", downloadInfo.getBundle());
            }
            AbstractC6495pg.m23785a(jSONObject, "miniProgramId", link.getWxOriginalId());
            AbstractC6495pg.m23785a(jSONObject, "miniProgramPath", link.getWxProgramPath());
        }
    }

    /* JADX INFO: renamed from: a */
    private void m24546a(Map map, AbstractC6138da abstractC6138da, AdTraceModel adTraceModel) {
        String str;
        String str2;
        String string;
        String dit;
        StringBuilder sb;
        StringBuilder sb2;
        StringBuilder sb3;
        if (abstractC6138da == null || adTraceModel == null || AbstractC6561s.m24338a(abstractC6138da.m20683c(), "sensorInfo", 0) != 1) {
            return;
        }
        CSensorModel cSensorModel = adTraceModel.getCSensorModel();
        int interactiveType = adTraceModel.getInteractiveType();
        HashMap map2 = new HashMap();
        if (interactiveType != 3) {
            map2.put("actionType", "0");
        } else if (cSensorModel != null) {
            int type = cSensorModel.getType();
            if (type != 1) {
                str = "";
                str2 = str;
                string = str2;
                dit = string;
            } else {
                str = cSensorModel.getAcc() + "";
                str2 = cSensorModel.getAgl() + "";
                string = cSensorModel.getDut() + "";
                dit = cSensorModel.getDit();
            }
            if (type == 2) {
                InterfaceC6817ze.c sensorRecord = adTraceModel.getSensorRecord();
                if (sensorRecord != null) {
                    float fM26306a = sensorRecord.m26308a(1).m26306a(cSensorModel.getDit());
                    float fM26306a2 = sensorRecord.m26308a(4).m26306a(cSensorModel.getDit());
                    long jM26307a = sensorRecord.m26307a();
                    if (fM26306a > cSensorModel.getAcc()) {
                        sb = new StringBuilder();
                    } else {
                        sb = new StringBuilder();
                        fM26306a = AbstractC6528ql.m24018a(cSensorModel.getAcc());
                    }
                    sb.append(fM26306a);
                    sb.append("");
                    String string2 = sb.toString();
                    if (fM26306a2 > cSensorModel.getAgl()) {
                        sb2 = new StringBuilder();
                    } else {
                        sb2 = new StringBuilder();
                        fM26306a2 = AbstractC6528ql.m24018a(cSensorModel.getAgl());
                    }
                    sb2.append(fM26306a2);
                    sb2.append("");
                    String string3 = sb2.toString();
                    if (jM26307a > cSensorModel.getDut()) {
                        sb3 = new StringBuilder();
                        sb3.append(jM26307a);
                    } else {
                        sb3 = new StringBuilder();
                        sb3.append(AbstractC6528ql.m24018a(cSensorModel.getDut()));
                    }
                    sb3.append("");
                    string = sb3.toString();
                    str = string2;
                    str2 = string3;
                }
                dit = cSensorModel.getDit();
            }
            map2.put("actionType", "1");
            map2.put("maxAcc", str);
            map2.put("angle", str2);
            map2.put("duration", string);
            map2.put("direction", dit);
        }
        map.put("sensorInfo", map2);
    }

    /* JADX INFO: renamed from: a */
    private void m24545a(Context context, Map map, AbstractC6138da abstractC6138da, AdItemModel adItemModel) {
        BiddingModel3 biddingModel;
        if (abstractC6138da == null || adItemModel == null || AbstractC6561s.m24338a(abstractC6138da.m20683c(), "auctionInfo", 0) != 1 || (biddingModel = adItemModel.getBiddingModel()) == null) {
            return;
        }
        BidAuction auction = biddingModel.getAuction();
        JSONObject jSONObjectM23789b = AbstractC6495pg.m23789b();
        if (auction != null) {
            AbstractC6495pg.m23785a(jSONObjectM23789b, "raiseSortPrice", Integer.valueOf(auction.getSortRaise()));
            AbstractC6495pg.m23785a(jSONObjectM23789b, "effectRate", Integer.valueOf(auction.getRandom()));
            AbstractC6495pg.m23785a(jSONObjectM23789b, "auctionType", Integer.valueOf(auction.getType()));
            AbstractC6495pg.m23785a(jSONObjectM23789b, "isLastLook", Integer.valueOf(auction.getIsClose()));
            AbstractC6495pg.m23785a(jSONObjectM23789b, "winPriceMin", auction.getMinRate());
            AbstractC6495pg.m23785a(jSONObjectM23789b, "winPriceMax", auction.getMaxRate());
            AbstractC6495pg.m23785a(jSONObjectM23789b, "secondPrice", Integer.valueOf(auction.getSecondPrice()));
            AbstractC6495pg.m23785a(jSONObjectM23789b, "customData", auction.getCustomData());
        } else {
            AbstractC6495pg.m23785a(jSONObjectM23789b, "raiseSortPrice", (Object) (-1));
            AbstractC6495pg.m23785a(jSONObjectM23789b, "effectRate", (Object) (-1));
            AbstractC6495pg.m23785a(jSONObjectM23789b, "auctionType", (Object) (-1));
            AbstractC6495pg.m23785a(jSONObjectM23789b, "isLastLook", (Object) (-1));
            AbstractC6495pg.m23785a(jSONObjectM23789b, "secondPrice", (Object) 0);
            AbstractC6495pg.m23785a(jSONObjectM23789b, "winPriceMin", "");
            AbstractC6495pg.m23785a(jSONObjectM23789b, "winPriceMax", "");
            AbstractC6495pg.m23785a(jSONObjectM23789b, "customData", "");
        }
        String strMo21204b = ((InterfaceC6336kd) C6229gh.m21489a().m25701b(context)).mo21204b(jSONObjectM23789b.toString(), "101,1001", InterfaceC6336kd.a.STEP_BY_STEP, false);
        if (TextUtils.isEmpty(strMo21204b)) {
            return;
        }
        map.put("auctionInfo", strMo21204b);
    }
}
