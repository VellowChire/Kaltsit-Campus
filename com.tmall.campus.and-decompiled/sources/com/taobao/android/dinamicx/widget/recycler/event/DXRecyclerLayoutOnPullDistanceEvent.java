package com.taobao.android.dinamicx.widget.recycler.event;

import com.taobao.android.dinamicx.expression.event.DXEvent;
import com.taobao.android.dinamicx.expression.expr_v2.DXExprVar;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public class DXRecyclerLayoutOnPullDistanceEvent extends DXEvent {
    public static final long DXRECYCLERLAYOUT_ONPULLDISTANCE_ANDROID = 3971096853043757787L;
    private int distance;

    public DXRecyclerLayoutOnPullDistanceEvent(int i) {
        super(DXRECYCLERLAYOUT_ONPULLDISTANCE_ANDROID);
        this.distance = i;
        HashMap map = new HashMap();
        map.put("distance", DXExprVar.ofInt(i));
        setArgs(map);
    }

    public int getDistance() {
        return this.distance;
    }
}
