package com.beizi.fusion;

import android.content.Context;
import android.text.TextUtils;
import com.beizi.fusion.model.AdSpacesBean;
import com.beizi.fusion.model.Manager;
import com.beizi.fusion.model.ResponseInfo;
import java.util.List;

/* JADX INFO: renamed from: com.beizi.fusion.c5 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6105c5 {

    /* JADX INFO: renamed from: a */
    private static int f23352a;

    /* JADX INFO: renamed from: a */
    public static AdSpacesBean m20411a(Context context, String str, String str2) {
        if (context != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            ResponseInfo responseInfo = ResponseInfo.getInstance(context);
            if (!responseInfo.isInit()) {
                responseInfo.init();
            }
            Manager manager = responseInfo.getManager();
            if (manager != null) {
                List<AdSpacesBean> adSpaces = manager.getAdSpaces();
                if (adSpaces != null && adSpaces.size() > 0) {
                    for (int i = 0; i < adSpaces.size(); i++) {
                        AdSpacesBean adSpacesBean = adSpaces.get(i);
                        if (str.equals(adSpacesBean.getSpaceId())) {
                            return adSpacesBean;
                        }
                    }
                }
                m20412a(2);
                return null;
            }
            m20412a(1);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static int m20410a() {
        int i = f23352a;
        m20412a(0);
        return i;
    }

    /* JADX INFO: renamed from: a */
    public static void m20412a(int i) {
        f23352a = i;
    }
}
