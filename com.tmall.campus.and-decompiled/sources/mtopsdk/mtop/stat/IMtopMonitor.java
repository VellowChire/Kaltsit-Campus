package mtopsdk.mtop.stat;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.HashMap;

/* JADX INFO: loaded from: classes8.dex */
public interface IMtopMonitor {
    public static final String DATA_REQUEST = "key_data_request";
    public static final String DATA_RESPONSE = "key_data_response";
    public static final String DATA_SEQ = "key_data_seq";

    public interface MtopMonitorType {
        public static final String TYPE_CALLBACK = "TYPE_CALLBACK";
        public static final String TYPE_ERROR_CALLBACK = "TYPE_ERROR_CALLBACK";
        public static final String TYPE_ERROR_REQUEST = "TYPE_ERROR_REQUEST";
        public static final String TYPE_ERROR_RESPONSE = "TYPE_ERROR_RESPONSE";
        public static final String TYPE_REQUEST = "TYPE_REQUEST";
        public static final String TYPE_RESPONSE = "TYPE_RESPONSE";

        @Retention(RetentionPolicy.SOURCE)
        public @interface Definition {
        }
    }

    void onCommit(String str, HashMap<String, String> map);
}
