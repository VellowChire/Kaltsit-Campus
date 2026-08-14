package com.beizi.fusion.asnp.common.analyse.model;

import com.beizi.fusion.AbstractC6684wa;
import com.beizi.fusion.InterfaceC6657vb;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class IBaseEventReportModel extends AbstractC6684wa implements InterfaceC6657vb {
    protected final IStringEventEnum event;

    public IBaseEventReportModel(IStringEventEnum iStringEventEnum) {
        this.event = iStringEventEnum;
    }

    public abstract /* synthetic */ InterfaceC6657vb deepCopy();

    public String getEventCode() {
        IStringEventEnum iStringEventEnum = this.event;
        return iStringEventEnum != null ? iStringEventEnum.getEventCode() : "";
    }
}
