package com.taobao.android.weex_framework;

import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.taobao.android.weex.WeexAdapterFactory;
import com.taobao.android.weex.WeexEngineConfig;
import com.taobao.android.weex_framework.adapter.IMUSApmAdapter;
import com.taobao.android.weex_framework.adapter.IMUSFontAdapter;
import com.taobao.android.weex_framework.adapter.IMUSHttpAdapter;
import com.taobao.android.weex_framework.adapter.IMUSImageAdapter;
import com.taobao.android.weex_framework.adapter.IMUSWeexWatchAdapter;
import com.taobao.android.weex_framework.adapter.IWXNavigationAdapter;
import com.taobao.android.weex_framework.adapter.IWeex2ExceptionAdapter;
import com.taobao.android.weex_framework.adapter.IWeexApplicationAdapter;
import com.taobao.android.weex_framework.adapter.IWeexConfigAdapter;
import com.taobao.android.weex_framework.module.builtin.storage.IMUSStorageAdapter;
import com.taobao.android.weex_framework.performance.IApmGenerator;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
@Deprecated
public class MUSDKManager {

    @Nullable
    private volatile IMUSWeexWatchAdapter weexWatchAdapter;

    @AnyThread
    public boolean isUseThreadPool() {
        return true;
    }

    @AnyThread
    public void setUseThreadPool(boolean z) {
    }

    public static final class Holder {
        private static final MUSDKManager INS = new MUSDKManager();

        private Holder() {
        }
    }

    public static MUSDKManager getInstance() {
        return Holder.INS;
    }

    private MUSDKManager() {
    }

    @AnyThread
    public static boolean isEnableRenderNode() {
        return WeexEngineConfig.sEnableRenderNode && !MUSEnvironment.sTarget30;
    }

    @AnyThread
    public IMUSStorageAdapter getStorageAdapter() {
        return WeexAdapterFactory.getStorageAdapter();
    }

    @Nullable
    @AnyThread
    public IMUSApmAdapter getApmAdapter() {
        return WeexAdapterFactory.getMusApmAdapter();
    }

    @AnyThread
    public IMUSFontAdapter getFontAdapter() {
        return WeexAdapterFactory.getMusFontAdapter();
    }

    @AnyThread
    public void setStorageAdapter(@NonNull IMUSStorageAdapter iMUSStorageAdapter) {
        WeexAdapterFactory.setStorageAdapter(iMUSStorageAdapter);
    }

    @AnyThread
    public void setApmAdapter(@NonNull IMUSApmAdapter iMUSApmAdapter) {
        WeexAdapterFactory.setMusApmAdapter(iMUSApmAdapter);
    }

    public void setExceptionAdapter(@Nullable IWeex2ExceptionAdapter iWeex2ExceptionAdapter) {
        WeexAdapterFactory.setExceptionAdapter(iWeex2ExceptionAdapter);
    }

    @AnyThread
    public void setImgLoadAdapter(IMUSImageAdapter iMUSImageAdapter) {
        WeexAdapterFactory.setMusImageAdapter(iMUSImageAdapter);
    }

    @AnyThread
    public IMUSImageAdapter getImgLoadAdapter() {
        return WeexAdapterFactory.getMusImageAdapter();
    }

    @AnyThread
    public IMUSHttpAdapter getHttpAdapter() {
        return WeexAdapterFactory.getHttpAdapter();
    }

    @Nullable
    @AnyThread
    public IMUSActivityNav getActivityNav() {
        return WeexAdapterFactory.getNavAdapter();
    }

    @Nullable
    @AnyThread
    public IWeex2ExceptionAdapter getExceptionAdapter() {
        return WeexAdapterFactory.getExceptionAdapter();
    }

    @AnyThread
    public void setActivityNav(IMUSActivityNav iMUSActivityNav) {
        WeexAdapterFactory.setNavAdapter(iMUSActivityNav);
    }

    @AnyThread
    public void setHttpAdapter(IMUSHttpAdapter iMUSHttpAdapter) {
        WeexAdapterFactory.setHttpAdapter(iMUSHttpAdapter);
    }

    @AnyThread
    public void setFontAdapter(IMUSFontAdapter iMUSFontAdapter) {
        WeexAdapterFactory.setMusFontAdapter(iMUSFontAdapter);
    }

    @AnyThread
    public boolean isDebug() {
        return WeexEngineConfig.isDebug;
    }

    @AnyThread
    public IMUSWeexWatchAdapter getWeexWatchAdapter() {
        return this.weexWatchAdapter;
    }

    @AnyThread
    public void setWeexWatchAdapter(@Nullable IMUSWeexWatchAdapter iMUSWeexWatchAdapter) {
        this.weexWatchAdapter = iMUSWeexWatchAdapter;
    }

    @Nullable
    public IWeexApplicationAdapter getWeexApplicationAdapter() {
        return WeexAdapterFactory.getApplicationAdapter();
    }

    public void setWeexApplicationAdapter(@Nullable IWeexApplicationAdapter iWeexApplicationAdapter) {
        WeexAdapterFactory.setApplicationAdapter(iWeexApplicationAdapter);
    }

    @Nullable
    public IApmGenerator getWeex2ApmGenerator() {
        return WeexAdapterFactory.getApmAdapter();
    }

    public void setWeex2ApmGenerator(@Nullable IApmGenerator iApmGenerator) {
        WeexAdapterFactory.setApmAdapter(iApmGenerator);
    }

    @Nullable
    public IWXNavigationAdapter getWxNavigationAdapter() {
        return WeexAdapterFactory.getWXNavigationAdapter();
    }

    public void setWxNavigationAdapter(@Nullable IWXNavigationAdapter iWXNavigationAdapter) {
        WeexAdapterFactory.setWXNavigationAdapter(iWXNavigationAdapter);
    }

    @Nullable
    public IWeexVideoResolver getWxVideoResolver() {
        return WeexAdapterFactory.getVideoResolver();
    }

    public void setWxVideoResolver(@Nullable IWeexVideoResolver iWeexVideoResolver) {
        WeexAdapterFactory.setVideoResolver(iWeexVideoResolver);
    }

    @Nullable
    public IWeexAudioResolver getWxAudioResolver() {
        return WeexAdapterFactory.getAudioResolver();
    }

    public void setWxAudioResolver(@Nullable IWeexAudioResolver iWeexAudioResolver) {
        WeexAdapterFactory.setAudioResolver(iWeexAudioResolver);
    }

    @Nullable
    public IWeexConfigAdapter getWeexConfigAdapter() {
        return WeexAdapterFactory.getConfigAdapter();
    }

    public void setWeexConfigAdapter(@Nullable IWeexConfigAdapter iWeexConfigAdapter) {
        WeexAdapterFactory.setConfigAdapter(iWeexConfigAdapter);
    }

    public int getDeviceLevel() {
        return WeexEngineConfig.getDeviceLevel();
    }
}
