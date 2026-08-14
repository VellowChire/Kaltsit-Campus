package mtopsdk.instanceconfigs;

import java.util.List;
import java.util.Map;
import mtopsdk.mtop.domain.IMTOPDataObject;

/* JADX INFO: loaded from: classes8.dex */
public class MtopExternalInstanceConfigsData implements IMTOPDataObject {
    public List<InstanceConfig> externalInstanceConfigs;

    public class InstanceConfig {
        public String accountSite;
        public List<Map<String, String>> domains;
        public String instanceId;
        public Map<String, String> loginConfig;

        public InstanceConfig() {
        }
    }
}
