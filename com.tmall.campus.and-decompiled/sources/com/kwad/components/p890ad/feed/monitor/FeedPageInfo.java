package com.kwad.components.p890ad.feed.monitor;

import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.commercial.p1090c.AbstractC14472a;
import com.kwad.sdk.core.response.p1125a.C15131a;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@KsJson
public class FeedPageInfo extends AbstractC14472a implements Serializable {
    private static final long serialVersionUID = -1423277713849754339L;
    public String abParams;
    public int adNum;
    public int callbackType;
    public long convertDuration;
    public int expectedRenderType;
    public String extMsg;
    public long loadDataDuration;
    public int loadStatus;
    public long loadType;
    public List<C13113a> materialInfoList = new ArrayList();
    public int materialType;
    public String materialUrl;
    public long renderDuration;
    public int renderType;
    public long resourceLoadDuration;
    public int status;
    public int type;

    public FeedPageInfo setStatus(int i) {
        this.status = i;
        return this;
    }

    public FeedPageInfo setLoadStatus(int i) {
        this.loadStatus = i;
        return this;
    }

    public FeedPageInfo setAdNum(int i) {
        this.adNum = i;
        return this;
    }

    public FeedPageInfo setType(int i) {
        this.type = i;
        return this;
    }

    public FeedPageInfo setLoadType(long j) {
        this.loadType = j;
        return this;
    }

    public FeedPageInfo setLoadDataDuration(long j) {
        this.loadDataDuration = j;
        return this;
    }

    public FeedPageInfo setResourceLoadDuration(long j) {
        this.resourceLoadDuration = j;
        return this;
    }

    public FeedPageInfo setMaterialType(int i) {
        this.materialType = i;
        return this;
    }

    public FeedPageInfo setMaterialUrl(String str) {
        this.materialUrl = str;
        return this;
    }

    public FeedPageInfo setRenderDuration(long j) {
        this.renderDuration = j;
        return this;
    }

    public FeedPageInfo setRenderType(int i) {
        this.renderType = i;
        return this;
    }

    public FeedPageInfo setExpectedRenderType(int i) {
        this.expectedRenderType = i;
        return this;
    }

    public FeedPageInfo setConvertDuration(long j) {
        this.convertDuration = j;
        return this;
    }

    public FeedPageInfo setExtMsg(String str) {
        this.extMsg = str;
        return this;
    }

    public FeedPageInfo setAbParams(String str) {
        this.abParams = str;
        return this;
    }

    public FeedPageInfo setCallbackType(int i) {
        this.callbackType = i;
        return this;
    }

    @Override // com.kwad.sdk.commercial.p1090c.AbstractC14472a
    public FeedPageInfo setErrorCode(int i) {
        super.setErrorCode(i);
        return this;
    }

    @Override // com.kwad.sdk.commercial.p1090c.AbstractC14472a
    public FeedPageInfo setErrorMsg(String str) {
        super.setErrorMsg(str);
        return this;
    }

    public FeedPageInfo setMaterialInfoList(List<C13113a> list) {
        this.materialInfoList = list;
        return this;
    }

    @Override // com.kwad.sdk.commercial.p1090c.AbstractC14472a
    public FeedPageInfo setPosId(long j) {
        return (FeedPageInfo) super.setPosId(j);
    }

    /* JADX INFO: renamed from: com.kwad.components.ad.feed.monitor.FeedPageInfo$a */
    @KsJson
    public static class C13113a extends C15131a {
        public long creativeId;
        public int materialType;
        public String materialUrl;

        /* JADX INFO: renamed from: O */
        public final C13113a m59580O(int i) {
            this.materialType = i;
            return this;
        }

        /* JADX INFO: renamed from: v */
        public final C13113a m59582v(String str) {
            this.materialUrl = str;
            return this;
        }

        /* JADX INFO: renamed from: l */
        public final C13113a m59581l(long j) {
            this.creativeId = j;
            return this;
        }
    }
}
