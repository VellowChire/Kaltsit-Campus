package com.alibaba.android.ultron.trade.data;

import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class TradeDataSource {
    public List<IDMComponent> mBody;
    public List<IDMComponent> mFooter;
    public List<IDMComponent> mHeader;
    public List<IDMComponent> mStickyTop = null;
    public List<IDMComponent> mStickyBottom = null;

    public TradeDataSource(List<IDMComponent> list, List<IDMComponent> list2, List<IDMComponent> list3) {
        this.mHeader = list;
        this.mBody = list2;
        this.mFooter = list3;
    }

    public List<IDMComponent> getHeader() {
        return this.mHeader;
    }

    public List<IDMComponent> getBody() {
        return this.mBody;
    }

    public List<IDMComponent> getFooter() {
        return this.mFooter;
    }

    public List<IDMComponent> getStickyTop() {
        return this.mStickyTop;
    }

    public void setStickyTop(List<IDMComponent> list) {
        this.mStickyTop = list;
    }

    public List<IDMComponent> getStickyBottom() {
        return this.mStickyBottom;
    }

    public void setStickyBottom(List<IDMComponent> list) {
        this.mStickyBottom = list;
    }
}
