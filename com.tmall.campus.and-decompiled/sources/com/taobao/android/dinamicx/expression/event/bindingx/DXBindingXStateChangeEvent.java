package com.taobao.android.dinamicx.expression.event.bindingx;

import com.taobao.android.dinamicx.expression.event.DXEvent;
import com.taobao.android.dinamicx.expression.expr_v2.DXExprVar;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class DXBindingXStateChangeEvent extends DXEvent {
    public static final long DXVIEWWIDGETNODE_ONBINDINGXFINISH = -5192979070104500639L;
    public static final long DXVIEWWIDGETNODE_ONBINDINGXSTART = -1026451533627932147L;
    public static final long DXVIEWWIDGETNODE_ONBINDINGXSTOP = 6689515913358780580L;
    String specName;

    public DXBindingXStateChangeEvent(long j, String str) {
        super(j);
        this.specName = str;
        HashMap map = new HashMap();
        map.put("specName", DXExprVar.ofString(str));
        setArgs(map);
    }

    public String getSpecName() {
        return this.specName;
    }

    public void setSpecName(String str) {
        getNonNullArgs().put("specName", DXExprVar.ofString(str));
        this.specName = str;
    }

    private Map<String, DXExprVar> getNonNullArgs() {
        if (getArgs() == null) {
            setArgs(new HashMap());
        }
        return getArgs();
    }
}
