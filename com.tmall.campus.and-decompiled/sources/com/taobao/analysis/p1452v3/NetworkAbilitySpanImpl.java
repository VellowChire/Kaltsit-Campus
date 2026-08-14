package com.taobao.analysis.p1452v3;

import com.taobao.analysis.scene.SceneIdentifier;
import com.taobao.opentracing.impl.OTSpan;
import com.taobao.opentracing.impl.Reference;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class NetworkAbilitySpanImpl extends AbilitySpanImpl implements FalcoNetworkAbilitySpan {
    public NetworkAbilitySpanImpl(Tracer tracer, String str, String str2, long j, Map<String, Object> map, List<Reference> list) {
        super(tracer, str, str2, j, map, list, "MobileService");
        FalcoNetworkAbilitySpan.LAUNCH_TYPE.set(this, Integer.valueOf(SceneIdentifier.getStartType()));
    }

    @Override // com.taobao.analysis.p1452v3.FalcoNetworkAbilitySpan
    public void requestStart(Long l) {
        standardStage("reqStart").start(l);
    }

    @Override // com.taobao.analysis.p1452v3.FalcoNetworkAbilitySpan
    public void requestSendStart(Long l) {
        finishLastStandardStage(l);
        standardStage("reqSend").start(l);
    }

    @Override // com.taobao.analysis.p1452v3.FalcoNetworkAbilitySpan
    public void requestProcessStart(Long l) {
        finishLastStandardStage(l);
        standardStage("reqProcess").start(l);
    }

    @Override // com.taobao.analysis.p1452v3.FalcoNetworkAbilitySpan
    public void responseReceiveStart(Long l) {
        finishLastStandardStage(l);
        standardStage("resReceive").start(l);
    }

    @Override // com.taobao.analysis.p1452v3.FalcoNetworkAbilitySpan
    public void responseReceiveEnd(Long l) {
        finishLastStandardStage(l);
        standardStage("resReceive").finish(l);
    }

    @Override // com.taobao.analysis.p1452v3.FalcoNetworkAbilitySpan
    public void responseProcessStart(Long l) {
        finishLastStandardStage(l);
        standardStage("resProcess").start(l);
    }

    @Override // com.taobao.analysis.p1452v3.FalcoNetworkAbilitySpan
    public void callbackDispatch(Long l) {
        finishLastStandardStage(l);
        standardStage("cbDispatch").start(l);
    }

    @Override // com.taobao.analysis.p1452v3.FalcoNetworkAbilitySpan
    public void callbackStart(Long l) {
        finishLastStandardStage(l);
        standardStage("cb").start(l);
    }

    @Override // com.taobao.analysis.p1452v3.FalcoNetworkAbilitySpan
    public void callbackEnd(Long l) {
        standardStage("cb").finish(l);
    }

    @Override // com.taobao.analysis.p1452v3.FalcoNetworkAbilitySpan
    public void serverRT(long j) {
        if (j <= 0) {
            return;
        }
        long jNowMicros = OTSpan.nowMicros();
        FalcoStageImpl falcoStageImplStandardStage = standardStage("serverRT");
        falcoStageImplStandardStage.start(Long.valueOf(jNowMicros - j));
        falcoStageImplStandardStage.finish(Long.valueOf(jNowMicros));
    }

    @Override // com.taobao.analysis.p1452v3.FalcoSpanImpl
    public List<String> leadingKeysForTagsOutput() {
        return OrderedTagKeyHolder.DEFAULT.leading;
    }

    @Override // com.taobao.analysis.p1452v3.FalcoSpanImpl
    public List<String> trailingKeysForTagsOutput() {
        return OrderedTagKeyHolder.DEFAULT.trailing;
    }

    public static final class OrderedTagKeyHolder {
        public static final OrderedTagKeyHolder DEFAULT = new OrderedTagKeyHolder();
        public final List<String> leading;
        public final List<String> trailing;

        public OrderedTagKeyHolder() {
            ArrayList arrayList = new ArrayList(4);
            this.leading = arrayList;
            ArrayList arrayList2 = new ArrayList(2);
            this.trailing = arrayList2;
            arrayList.add("falcoId");
            arrayList.add("envFalcoId");
            arrayList.add("loadFalcoId");
            arrayList.add("apiName");
            arrayList2.add("originalUrl");
            arrayList2.add("url");
        }
    }
}
