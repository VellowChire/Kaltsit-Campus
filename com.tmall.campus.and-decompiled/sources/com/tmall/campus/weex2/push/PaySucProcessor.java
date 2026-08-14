package com.tmall.campus.weex2.push;

import android.content.Context;
import android.net.Uri;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.didi.drouter.api.DRouter;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.push.protocol.MessageDispatcher;
import com.tmall.campus.push.protocol.MessageSubscriber;
import com.tmall.campus.push.protocol.PaySuccessDeduplicator;
import com.tmall.campus.route.INavigator;
import com.tmall.campus.route.LocalUrlConfig;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.Base64Utils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PaySucProcessor.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0013\u0010\u0004J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0007\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ7\u0010\u0011\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m86443d2 = {"Lcom/tmall/campus/weex2/push/PaySucProcessor;", "Lcom/tmall/campus/push/protocol/MessageSubscriber;", "", "init", "()V", "", "data", "onMessageReceived", "(Ljava/lang/String;)V", "Lcom/alibaba/fastjson/JSONObject;", "jsonObject", "buildBottomButton", "(Lcom/alibaba/fastjson/JSONObject;)Ljava/lang/String;", "orderId", "bizType", "amount", "bottomButton", "openPaySuccessPage", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "<init>", "campus_weex2_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPaySucProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaySucProcessor.kt\ncom/tmall/campus/weex2/push/PaySucProcessor\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,108:1\n29#2:109\n*S KotlinDebug\n*F\n+ 1 PaySucProcessor.kt\ncom/tmall/campus/weex2/push/PaySucProcessor\n*L\n84#1:109\n*E\n"})
public final class PaySucProcessor implements MessageSubscriber {

    @NotNull
    public static final PaySucProcessor INSTANCE = new PaySucProcessor();

    public final void init() {
        MessageDispatcher.INSTANCE.subscribe("PAYMENT_SUCCESSFUL", this);
    }

    @Override // com.tmall.campus.push.protocol.MessageSubscriber
    public void onMessageReceived(@Nullable String data) {
        Logger.d$default(Logger.INSTANCE, "PaySucProcessor", "onMessageReceived: " + data, null, 4, null);
        if (data == null) {
            return;
        }
        try {
            JSONObject object = JSON.parseObject(data);
            String string = object.getString("outOrderId");
            String string2 = object.getString("bizType");
            String string3 = object.getString("amount");
            Intrinsics.checkNotNull(object);
            String strBuildBottomButton = buildBottomButton(object);
            if (string != null && string.length() != 0) {
                openPaySuccessPage(string, string2, string3, strBuildBottomButton);
            }
        } catch (Exception e) {
            Logger.e$default(Logger.INSTANCE, "PaySucProcessor", "onMessageReceived error: " + e.getMessage(), null, 4, null);
            e.printStackTrace();
        }
    }

    public final String buildBottomButton(JSONObject jsonObject) {
        try {
            JSONObject jSONObject = jsonObject.getJSONObject("primaryButton");
            JSONObject jSONObject2 = jsonObject.getJSONObject("secondaryButton");
            if (jSONObject == null && jSONObject2 == null) {
                return null;
            }
            JSONObject jSONObject3 = new JSONObject();
            if (jSONObject != null) {
                jSONObject3.put("primaryButton", jSONObject);
            }
            if (jSONObject2 != null) {
                jSONObject3.put("secondaryButton", jSONObject2);
            }
            return jSONObject3.toJSONString();
        } catch (Exception unused) {
            return null;
        }
    }

    public final void openPaySuccessPage(String orderId, String bizType, String amount, String bottomButton) {
        try {
            if (PaySuccessDeduplicator.INSTANCE.checkAndAdd(orderId == null ? "" : orderId)) {
                Context appContext = AppInfo.getAppContext();
                Uri uri = Uri.parse(LocalUrlConfig.INSTANCE.getPAY_SUCCESS_URL());
                Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
                Uri.Builder builderBuildUpon = uri.buildUpon();
                if (orderId != null && orderId.length() != 0) {
                    builderBuildUpon.appendQueryParameter("orderId", orderId);
                }
                if (bizType != null && bizType.length() != 0) {
                    builderBuildUpon.appendQueryParameter("bizType", bizType);
                }
                if (amount != null && amount.length() != 0) {
                    builderBuildUpon.appendQueryParameter("amount", amount);
                }
                if (bottomButton != null && bottomButton.length() != 0) {
                    builderBuildUpon.appendQueryParameter("bottomButton", Base64Utils.INSTANCE.encodeToString(bottomButton));
                }
                Uri uriBuild = builderBuildUpon.build();
                Logger.i$default(Logger.INSTANCE, "PaySucProcessor", "openPaySuccessPage uri: " + uriBuild, null, 4, null);
                INavigator iNavigator = (INavigator) DRouter.build(INavigator.class).getService(new Object[0]);
                if (iNavigator != null) {
                    Intrinsics.checkNotNull(uriBuild);
                    iNavigator.openPage(appContext, uriBuild);
                }
            }
        } catch (Exception e) {
            Logger.e$default(Logger.INSTANCE, "PaySucProcessor", "openPaySuccessPage error: " + e.getMessage(), null, 4, null);
            e.printStackTrace();
        }
    }
}
