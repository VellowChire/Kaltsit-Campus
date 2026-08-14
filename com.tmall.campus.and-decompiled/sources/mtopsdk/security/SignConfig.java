package mtopsdk.security;

import android.text.TextUtils;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class SignConfig {
    private static final String TAG = "mtopsdk.SignConfig";
    private String abExperiment;
    private final List<String> apiList = new CopyOnWriteArrayList();

    public static SignConfig create(JSONObject jSONObject) {
        SignConfig signConfig = new SignConfig();
        try {
            signConfig.abExperiment = jSONObject.getString("ab");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("api");
            if (jSONArrayOptJSONArray != null) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    String string = jSONArrayOptJSONArray.getString(i);
                    if (!TextUtils.isEmpty(string)) {
                        signConfig.apiList.add(string);
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return signConfig;
    }

    public String getAbExperiment() {
        return this.abExperiment;
    }

    public boolean checkValid(String str) {
        return this.apiList.contains(str);
    }
}
