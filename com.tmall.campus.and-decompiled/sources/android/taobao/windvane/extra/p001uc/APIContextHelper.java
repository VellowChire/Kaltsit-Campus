package android.taobao.windvane.extra.p001uc;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.taobao.windvane.config.GlobalConfig;
import android.util.Base64;
import com.alibaba.ability.callback.IOnCallbackListener;
import com.alibaba.ability.env.AbilityContext;
import com.alibaba.ability.env.AbilityEnv;
import com.alibaba.ability.hub.AbilityHubAdapter;
import com.alibaba.ability.result.ExecuteResult;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class APIContextHelper {
    public static String getAPICallRecords(String str) {
        final String queryParameter;
        if (str == null) {
            return null;
        }
        try {
            final Uri uri = Uri.parse(str);
            if (uri == null || (queryParameter = uri.getQueryParameter("api-info")) == null) {
                return null;
            }
            if (Looper.getMainLooper() == Looper.myLooper()) {
                return getAPICallRecordsInternal(uri, queryParameter);
            }
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            final String[] strArr = {null};
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: android.taobao.windvane.extra.uc.APIContextHelper.1
                @Override // java.lang.Runnable
                public void run() {
                    strArr[0] = APIContextHelper.getAPICallRecordsInternal(uri, queryParameter);
                    countDownLatch.countDown();
                }
            });
            try {
                countDownLatch.await(1L, TimeUnit.SECONDS);
                return strArr[0];
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String getAPICallRecordsInternal(Uri uri, String str) {
        String string;
        String[] strArrSplit;
        try {
            JSONArray array = JSON.parseArray(new String(Base64.decode(str, 0)));
            if (array != null) {
                JSONArray jSONArray = new JSONArray();
                AbilityHubAdapter abilityHubAdapter = new AbilityHubAdapter(new AbilityEnv("WindVane", "WindVane").withContext(GlobalConfig.context));
                for (Object obj : array) {
                    if (obj instanceof JSONArray) {
                        JSONArray jSONArray2 = (JSONArray) obj;
                        if (jSONArray2.size() < 2 || (string = jSONArray2.getString(0)) == null || (strArrSplit = string.split("\\.")) == null || strArrSplit.length < 2) {
                            return null;
                        }
                        try {
                            AbilityContext abilityContext = new AbilityContext();
                            abilityContext.withUserData("url", uri.toString());
                            ExecuteResult executeResultSyncCall = abilityHubAdapter.syncCall(strArrSplit[0], strArrSplit[1], abilityContext, jSONArray2.getJSONObject(1), new IOnCallbackListener() { // from class: android.taobao.windvane.extra.uc.APIContextHelper.2
                                @Override // com.alibaba.ability.callback.IOnCallbackListener
                                public void onCallback(ExecuteResult executeResult) {
                                }
                            });
                            if (executeResultSyncCall != null) {
                                jSONArray2.add(executeResultSyncCall.toFormattedData());
                                jSONArray.add(jSONArray2);
                            }
                        } catch (Throwable unused) {
                        }
                    }
                }
                if (jSONArray.size() > 0) {
                    return jSONArray.toJSONString();
                }
            }
        } catch (Throwable unused2) {
        }
        return null;
    }
}
