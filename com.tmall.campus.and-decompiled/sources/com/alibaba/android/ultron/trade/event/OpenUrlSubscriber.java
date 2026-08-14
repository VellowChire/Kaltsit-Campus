package com.alibaba.android.ultron.trade.event;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.alibaba.android.ultron.trade.event.base.TradeEvent;
import com.alibaba.android.ultron.trade.event.model.OpenUrlEventModel;
import com.alibaba.android.ultron.trade.utils.UmbrellaUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.AliNavServiceFetcher;
import com.taobao.android.tbabilitykit.TAKOpenUrlAbilityImpl;
import com.taobao.android.ultron.common.model.IDMEvent;
import com.taobao.android.ultron.common.utils.UnifyLog;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class OpenUrlSubscriber extends BaseSubscriber {
    public int currRequestCode = 100;
    public int COUNT_KB = 204800;

    public void jumpToWeex(String str, JSONObject jSONObject) {
    }

    public OpenUrlSubscriber() {
        enableControlFrequency();
    }

    @Override // com.alibaba.android.ultron.trade.event.BaseSubscriber
    public void onHandleEvent(TradeEvent tradeEvent) {
        OpenUrlEventModel openUrlEventModel;
        String jSONString;
        IDMEvent iDMEvent = getIDMEvent();
        if (iDMEvent == null || iDMEvent.getFields() == null) {
            return;
        }
        OpenUrlEventModel openUrlEventModel2 = null;
        try {
            jSONString = iDMEvent.getFields().toJSONString();
            openUrlEventModel = (OpenUrlEventModel) JSON.parseObject(jSONString, OpenUrlEventModel.class);
        } catch (Exception unused) {
        }
        try {
            addUmbrellaPoint(jSONString);
        } catch (Exception unused2) {
            openUrlEventModel2 = openUrlEventModel;
            UnifyLog.m78505e("OpenUrlSubscriber", "onHandleEvent JSON.parseObject failed");
            openUrlEventModel = openUrlEventModel2;
        }
        if (openUrlEventModel == null) {
            return;
        }
        String pageType = openUrlEventModel.getPageType();
        String url = openUrlEventModel.getUrl();
        JSONObject params = openUrlEventModel.getParams();
        if (pageType == null || url == null) {
            return;
        }
        int i = this.currRequestCode + 1;
        this.currRequestCode = i;
        tradeEvent.setExtraData("activityRequestCode", Integer.valueOf(i));
        switch (pageType) {
            case "Native":
                UnifyLog.m78505e("OpenUrlSubscriber", "跳转到native页面", url);
                jumpToNative(url, params);
                break;
            case "H5":
                UnifyLog.m78505e("OpenUrlSubscriber", "跳转到h5页面", url);
                jumpToH5(url, params, openUrlEventModel.getMethod());
                break;
            case "Weex":
                UnifyLog.m78505e("OpenUrlSubscriber", "跳转到weex页面", url);
                jumpToWeex(url, params);
                break;
        }
        this.mPresenter.getTradeEventHandler().setCurrentEvent(tradeEvent);
    }

    public void jumpToH5(String str, JSONObject jSONObject, String str2) {
        JSONObject jSONObject2;
        String string = jSONObject != null ? jSONObject.getString("__oldComponent") : null;
        if (TextUtils.isEmpty(str2)) {
            str2 = TAKOpenUrlAbilityImpl.TYPE_OPEN_URL_METHOD_POST;
        }
        if (string == null || jSONObject == null) {
            str2 = "get";
        }
        if ("get".equals(str2)) {
            AliNavServiceFetcher.getNavService().from(this.mContext).forResult(this.currRequestCode).toUri(str);
            return;
        }
        Bundle bundle = new Bundle();
        if (string != null) {
            try {
                bundle.putString(TAKOpenUrlAbilityImpl.KEY_H5_POST_DATA, "data=" + Uri.encode(string));
            } catch (Exception unused) {
                UnifyLog.m78505e("OpenUrlSubscriber", "oldComponent encode 失败", string);
            }
        }
        bundle.putBoolean(TAKOpenUrlAbilityImpl.KEY_OPEN_URL_H5_IS_POST_URL, true);
        try {
            jSONObject2 = JSON.parseObject(string);
        } catch (Throwable unused2) {
            jSONObject2 = new JSONObject();
        }
        AliNavServiceFetcher.getNavService().from(this.mContext).forResult(this.currRequestCode).withExtras(bundle).toUri(AliNavServiceFetcher.getNavService().from(this.mContext).createPostUri(str, jSONObject2));
    }

    public void jumpToNative(String str, JSONObject jSONObject) {
        Bundle bundle = new Bundle();
        if (jSONObject != null) {
            for (String str2 : jSONObject.keySet()) {
                if (!TextUtils.isEmpty(str2)) {
                    Object obj = jSONObject.get(str2);
                    if (obj instanceof Boolean) {
                        bundle.putBoolean(str2, ((Boolean) obj).booleanValue());
                    } else if (obj instanceof Integer) {
                        bundle.putInt(str2, ((Integer) obj).intValue());
                    } else if (obj instanceof Double) {
                        bundle.putDouble(str2, ((Double) obj).doubleValue());
                    } else if (obj instanceof Long) {
                        bundle.putLong(str2, ((Long) obj).longValue());
                    } else if (obj instanceof String) {
                        bundle.putString(str2, (String) obj);
                    }
                }
            }
        }
        AliNavServiceFetcher.getNavService().from(this.mContext).forResult(this.currRequestCode).withExtras(bundle).toUri(str);
    }

    public final void addUmbrellaPoint(String str) {
        if (str != null && str.length() >= this.COUNT_KB) {
            HashMap map = new HashMap();
            map.put("intent_size", String.valueOf(str.length()));
            UmbrellaUtils.commitOpenUrlFail("FAIL_BINDER_TRANSATION", "intent has to many data in jump to native ", map);
        }
    }
}
