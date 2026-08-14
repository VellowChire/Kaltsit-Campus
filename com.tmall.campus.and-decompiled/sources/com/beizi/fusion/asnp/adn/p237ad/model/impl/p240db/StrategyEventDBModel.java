package com.beizi.fusion.asnp.adn.p237ad.model.impl.p240db;

import android.text.TextUtils;
import com.beizi.fusion.AbstractC6389ma;
import com.beizi.fusion.AbstractC6531qo;
import com.beizi.fusion.InterfaceC6357l6;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class StrategyEventDBModel extends AbstractC6389ma {
    public static final String COLUMN_API_KEY = "apiKey";
    public static final String COLUMN_EVENT_CODE = "eventCode";
    public static final String COLUMN_EVENT_TIME = "eventTime";
    public static final String COLUMN_SPACE_ID = "spaceId";

    @InterfaceC6357l6(column = COLUMN_API_KEY)
    private String apiKey;

    @InterfaceC6357l6(column = COLUMN_EVENT_CODE)
    private String eventCode;

    @InterfaceC6357l6(column = COLUMN_EVENT_TIME, encode = false)
    private String eventTime;

    @InterfaceC6357l6(column = COLUMN_SPACE_ID)
    private String spaceId;

    public String getApiKey() {
        return this.apiKey;
    }

    public String getEventCode() {
        return this.eventCode;
    }

    public long getEventTime() {
        if (TextUtils.isEmpty(this.eventTime)) {
            return 0L;
        }
        return AbstractC6531qo.m24046j(this.eventTime);
    }

    public String getSpaceId() {
        return this.spaceId;
    }

    public void setApiKey(String str) {
        this.apiKey = str;
    }

    public void setEventCode(String str) {
        this.eventCode = str;
    }

    public void setEventTime(String str) {
        this.eventTime = str;
    }

    public void setSpaceId(String str) {
        this.spaceId = str;
    }
}
