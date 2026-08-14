package com.taobao.android.dinamicx.widget.calander;

import android.text.TextUtils;
import com.taobao.android.dinamicx.expression.event.DXEvent;
import com.taobao.android.dinamicx.expression.expr_v2.DXExprVar;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class DXOnSelectDateEvent extends DXEvent {
    protected Map<String, String> data;

    public DXOnSelectDateEvent(long j) {
        super(j);
        this.data = null;
    }

    public void addData(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        if (this.data == null) {
            this.data = new HashMap();
        }
        this.data.put(str, str2);
        Map<String, DXExprVar> args = getArgs();
        if (args == null) {
            args = new HashMap<>();
            setArgs(args);
        }
        args.put(str, DXExprVar.ofString(str2));
    }

    public Map<String, String> getData() {
        return this.data;
    }
}
