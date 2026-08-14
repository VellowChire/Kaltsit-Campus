package com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.cfg.root;

import com.beizi.fusion.AbstractC6356l5;
import com.beizi.fusion.AbstractC6495pg;
import com.beizi.fusion.AbstractC6556rm;
import com.beizi.fusion.AbstractC6583sl;
import com.beizi.fusion.InterfaceC6439ng;
import com.beizi.fusion.InterfaceC6545rb;
import com.beizi.fusion.InterfaceC6657vb;
import com.beizi.fusion.asnp.adn.p237ad.model.IUpdateNotNullModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ASNPJsonResponseModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.cfg.root.beta.BetaPlanModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.cfg.root.ext.ExtraConfigModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.cfg.root.log2.Analyse2ConfigModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.cfg.root.requrl.RequestUrlModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.cfg.root.statistics.StatisticsModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.cfg.root.strategy.StrategyModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.cfg.root.update.UpdateModel;
import java.lang.reflect.Field;
import java.util.List;
import org.json.JSONObject;
import p1609qm.p1610qm.p1611qm.C25842a;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class ConfigResponseModel extends ASNPJsonResponseModel implements InterfaceC6657vb, IUpdateNotNullModel<ConfigResponseModel> {

    @InterfaceC6439ng(key = "logStrategy")
    private Analyse2ConfigModel analyse2ConfigModel;

    @InterfaceC6439ng(key = "betaPlan")
    private BetaPlanModel betaPlanModel;
    private ConfigResponseModel copyModel;

    @InterfaceC6439ng(key = "ext")
    private ExtraConfigModel extraConfigModel;

    @InterfaceC6439ng(key = "requestUrl")
    private RequestUrlModel requestUrl;
    private boolean selfUpdate;

    @InterfaceC6439ng(key = "statistics")
    private StatisticsModel statistics;

    @InterfaceC6439ng(key = "spaceStrategy")
    private List<StrategyModel> strategyList;

    @InterfaceC6439ng(key = C25842a.f78984d)
    private UpdateModel update;

    public ConfigResponseModel(JSONObject jSONObject) {
        super(jSONObject);
        this.selfUpdate = false;
    }

    public Analyse2ConfigModel getAnalyse2ConfigModel() {
        return this.analyse2ConfigModel;
    }

    public BetaPlanModel getBetaPlanModel() {
        return this.betaPlanModel;
    }

    public ExtraConfigModel getExtraConfigModel() {
        return this.extraConfigModel;
    }

    public RequestUrlModel getRequestUrl() {
        return this.requestUrl;
    }

    public String getRequestUrlMD5() {
        RequestUrlModel requestUrlModel = this.requestUrl;
        return requestUrlModel != null ? requestUrlModel.getVersion() : "";
    }

    public StatisticsModel getStatistics() {
        return this.statistics;
    }

    public String getStatisticsMD5() {
        StatisticsModel statisticsModel = this.statistics;
        return statisticsModel != null ? statisticsModel.getVersion() : "";
    }

    public List<StrategyModel> getStrategyList() {
        return this.strategyList;
    }

    public String getStrategyMD5(String str) {
        StrategyModel strategyModel;
        List<StrategyModel> list = this.strategyList;
        return (list == null || list.isEmpty() || (strategyModel = (StrategyModel) AbstractC6356l5.m22695a(this.strategyList, str, new InterfaceC6545rb() { // from class: com.beizi.fusion.asnp.adn.ad.model.impl.resp.cfg.root.ConfigResponseModel.1
            @Override // com.beizi.fusion.InterfaceC6545rb
            public boolean fetch(StrategyModel strategyModel2, String str2) {
                return strategyModel2 != null && str2.equals(strategyModel2.getSpaceID());
            }
        })) == null) ? "" : strategyModel.getVersion();
    }

    public UpdateModel getUpdate() {
        return this.update;
    }

    public String getUpdateMD5() {
        UpdateModel updateModel = this.update;
        return updateModel != null ? updateModel.getVersion() : "";
    }

    /* JADX INFO: renamed from: deepCopy, reason: merged with bridge method [inline-methods] */
    public synchronized ConfigResponseModel m86977deepCopy() {
        try {
            if (this.copyModel == null || this.selfUpdate) {
                this.selfUpdate = false;
                this.copyModel = new ConfigResponseModel(this.mJsonObject);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.copyModel;
    }

    @Override // com.beizi.fusion.asnp.adn.p237ad.model.IUpdateNotNullModel
    public synchronized ConfigResponseModel partUpdate(ConfigResponseModel configResponseModel) {
        JSONObject jSONObjectM23789b = AbstractC6495pg.m23789b();
        List<Field> listM24508b = AbstractC6583sl.m24508b(getClass());
        if (listM24508b.isEmpty()) {
            return this;
        }
        try {
            for (Field field : listM24508b) {
                InterfaceC6439ng interfaceC6439ng = (InterfaceC6439ng) field.getAnnotation(InterfaceC6439ng.class);
                if (interfaceC6439ng != null) {
                    String strKey = interfaceC6439ng.key();
                    AbstractC6495pg.m23785a(jSONObjectM23789b, strKey, AbstractC6495pg.m23792c(this.mJsonObject, strKey));
                    Object objM24503a = AbstractC6583sl.m24503a(configResponseModel, field);
                    if (objM24503a != null) {
                        AbstractC6583sl.m24505a(this, field, objM24503a);
                        AbstractC6495pg.m23785a(jSONObjectM23789b, strKey, AbstractC6495pg.m23792c(configResponseModel.mJsonObject, strKey));
                    }
                }
            }
            this.mJsonObject = jSONObjectM23789b;
            this.selfUpdate = true;
            return this;
        } catch (Throwable th) {
            AbstractC6556rm.m24193a(th);
            return this;
        }
    }
}
