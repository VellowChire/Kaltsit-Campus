package mtopsdk.mtop.protocol.builder;

import java.util.Map;
import mtopsdk.framework.domain.MtopContext;

/* JADX INFO: loaded from: classes8.dex */
public interface ProtocolParamBuilder {
    Map<String, String> buildParams(MtopContext mtopContext);
}
