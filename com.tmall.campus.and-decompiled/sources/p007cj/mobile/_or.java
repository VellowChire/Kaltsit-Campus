package p007cj.mobile;

import android.text.TextUtils;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import p007cj.mobile.adsdk.lib.PtgAdSdk;
import p007cj.mobile.adsdk.lib.interf.PtgCustomController;
import p007cj.mobile.adsdk.lib.utils.TextUtil;

/* JADX INFO: loaded from: classes.dex */
public final class _or implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        JSONArray jSONArrayOptJSONArray;
        PtgCustomController ptgCustomController = PtgAdSdk.getConfig().getPtgCustomController();
        List<String> mediaInstalledPackages = ptgCustomController != null ? ptgCustomController.getMediaInstalledPackages() : null;
        if (TextUtil.isEmpty(mediaInstalledPackages) || TextUtil.isNotEmpty(_ou.f2297_f)) {
            return;
        }
        try {
            String detectRule = PtgAdSdk.getConfig().getDetectRule();
            if (TextUtils.isEmpty(detectRule)) {
                return;
            }
            JSONArray jSONArray = new JSONArray(detectRule);
            int iMin = Math.min(jSONArray.length(), 100);
            for (int i = 0; i < iMin; i++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                String strOptString = jSONObjectOptJSONObject.optString("tagId");
                if (!TextUtils.isEmpty(strOptString) && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("packageName")) != null) {
                    int length = jSONArrayOptJSONArray.length();
                    for (int i2 = 0; i2 < length; i2++) {
                        String string = jSONArrayOptJSONArray.getString(i2);
                        if (!TextUtils.isEmpty(string) && mediaInstalledPackages.contains(string)) {
                            _ou.f2297_f.add(strOptString);
                        }
                    }
                }
            }
        } catch (Exception unused) {
        }
    }
}
