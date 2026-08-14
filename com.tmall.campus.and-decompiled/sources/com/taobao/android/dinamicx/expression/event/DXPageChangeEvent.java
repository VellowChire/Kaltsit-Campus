package com.taobao.android.dinamicx.expression.event;

import com.taobao.android.dinamicx.expression.expr_v2.DXExprVar;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public class DXPageChangeEvent extends DXEvent {
    public boolean isTouched;
    public int pageIndex;

    public DXPageChangeEvent(long j) {
        super(j);
    }

    public void setPageIndex(int i) {
        setPageIndex(i, false);
    }

    public void setPageIndex(int i, boolean z) {
        this.pageIndex = i;
        this.isTouched = z;
        if (this.args == null) {
            this.args = new HashMap();
        }
        this.args.put("pageIndex", DXExprVar.ofInt(i));
        this.args.put("isTouched", DXExprVar.ofBool(z));
        this.args.put("fromAutoScroll", DXExprVar.ofBool(!z));
    }
}
