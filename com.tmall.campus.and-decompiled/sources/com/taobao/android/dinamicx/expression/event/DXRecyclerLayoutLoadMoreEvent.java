package com.taobao.android.dinamicx.expression.event;

import android.text.TextUtils;
import com.taobao.android.dinamicx.expression.expr_v2.DXExprVar;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public class DXRecyclerLayoutLoadMoreEvent extends DXEvent {
    public static final long DXRECYCLERLAYOUT_ONENDREACHED = -2277119638481222228L;
    private String userId;

    public DXRecyclerLayoutLoadMoreEvent(String str) {
        super(-2277119638481222228L);
        this.userId = str;
        if (this.args == null) {
            this.args = new HashMap();
        }
        if (TextUtils.isEmpty(str)) {
            this.args.put("userId", DXExprVar.ofString(""));
        } else {
            this.args.put("userId", DXExprVar.ofString(str));
        }
    }
}
