package com.alibaba.android.ultron.vfw.web;

import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.android.ultron.vfw.core.ViewEngine;
import com.alibaba.android.ultron.vfw.util.ViewUtil;
import com.alibaba.android.ultron.vfw.viewholder.AbsViewHolder;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.ultron.common.model.IDMComponent;
import com.taobao.vessel.VesselView;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class WebViewHolder extends AbsViewHolder {
    public static final Float FLOAT_MAX_WIDTH = Float.valueOf(375.0f);
    public String mLastLoadUrl;
    public String mOriginUrl;
    public VesselView mVesselView;
    public WebEventCallback mWebEventCallback;

    public WebViewHolder(ViewEngine viewEngine, String str) {
        super(viewEngine);
        this.mOriginUrl = str;
    }

    @Override // com.alibaba.android.ultron.vfw.viewholder.AbsViewHolder
    public View onCreateView(@Nullable ViewGroup viewGroup) {
        int i;
        int i2;
        this.mVesselView = new VesselView(this.mEngine.getContext());
        if (TextUtils.isEmpty(this.mOriginUrl)) {
            return ViewUtil.createZeroHeightView(this.mEngine.getContext());
        }
        Uri uri = Uri.parse(this.mOriginUrl);
        String queryParameter = uri.getQueryParameter("height");
        String queryParameter2 = uri.getQueryParameter("width");
        if (TextUtils.isEmpty(queryParameter)) {
            i = -1;
        } else {
            try {
                i = Integer.parseInt(queryParameter);
            } catch (Exception unused) {
                i = -1;
            }
        }
        if (TextUtils.isEmpty(queryParameter2)) {
            i2 = -1;
        } else {
            try {
                i2 = Integer.parseInt(queryParameter2);
            } catch (Exception unused2) {
                i2 = -1;
            }
        }
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        if (i > 0) {
            layoutParams.height = (int) ((i / FLOAT_MAX_WIDTH.floatValue()) * viewGroup.getWidth());
        }
        if (i2 > 0) {
            if (i2 > 375) {
                i2 = 375;
            }
            layoutParams.width = (int) ((i2 / FLOAT_MAX_WIDTH.floatValue()) * viewGroup.getWidth());
        }
        this.mVesselView.setLayoutParams(layoutParams);
        return this.mVesselView;
    }

    @Override // com.alibaba.android.ultron.vfw.viewholder.AbsViewHolder
    public void onBindData(@NonNull IDMComponent iDMComponent) {
        if (this.mVesselView == null || iDMComponent == null || this.mOriginUrl == null) {
            return;
        }
        JSONObject fields = iDMComponent.getFields();
        String strAddParams2Url = this.mOriginUrl;
        if (fields != null) {
            strAddParams2Url = addParams2Url(strAddParams2Url, fields);
        }
        if (strAddParams2Url == null || !strAddParams2Url.equals(this.mLastLoadUrl)) {
            this.mLastLoadUrl = strAddParams2Url;
            WebEventCallback webEventCallback = new WebEventCallback(this.mEngine);
            this.mWebEventCallback = webEventCallback;
            webEventCallback.setCurrComponent(iDMComponent);
            this.mVesselView.setVesselViewCallback(this.mWebEventCallback);
            this.mVesselView.loadUrl(strAddParams2Url);
            if (this.mVesselView.findViewWithTag("WebMaskView") == null) {
                this.mVesselView.setOnLoadListener(new WebLoadListener(new WebMaskView(this.mVesselView, strAddParams2Url), strAddParams2Url, this.mEngine.getBizName()));
            }
        }
    }

    public final String addParams2Url(String str, JSONObject jSONObject) {
        if (jSONObject == null) {
            return str;
        }
        if (jSONObject.containsKey("useBridge")) {
            if (Boolean.TRUE.toString().equals(jSONObject.getString("useBridge"))) {
                return str;
            }
        }
        Uri uri = Uri.parse(str);
        if (uri == null) {
            return null;
        }
        Uri.Builder builderBuildUpon = uri.buildUpon();
        for (Map.Entry<String, Object> entry : jSONObject.entrySet()) {
            if (entry != null) {
                builderBuildUpon.appendQueryParameter(entry.getKey(), String.valueOf(entry.getValue()));
            }
        }
        return builderBuildUpon.build().toString();
    }
}
