package com.bykv.p828vk.component.ttvideo.mediakit.downloader;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import com.byazt.p378fv.AbstractC7901qa;
import com.byazt.p378fv.InterfaceC7889a;
import com.bykv.p828vk.component.ttvideo.mediakit.medialoader.AVMDLLog;
import java.io.IOException;
import mtopsdk.network.util.Constants;

/* JADX INFO: loaded from: classes4.dex */
public class AVMDLResponse {
    private static final String TAG = "AVMDLResponse";
    public InterfaceC7889a call;
    public long readOff;
    public AVMDLRequest request;
    public AbstractC7901qa response;
    public long contentlength = -1;
    public int statusCode = -1;
    public boolean isReadErr = false;

    public AVMDLResponse(AVMDLRequest aVMDLRequest, AbstractC7901qa abstractC7901qa, InterfaceC7889a interfaceC7889a) {
        this.request = aVMDLRequest;
        this.response = abstractC7901qa;
        this.call = interfaceC7889a;
        this.readOff = aVMDLRequest.reqOff;
        parseResponse();
    }

    private void parseResponse() {
        int iLastIndexOf;
        AbstractC7901qa abstractC7901qa = this.response;
        if (abstractC7901qa == null) {
            return;
        }
        int iMo34993t = abstractC7901qa.mo34993t();
        this.statusCode = iMo34993t;
        if (iMo34993t == 200) {
            this.contentlength = toInt(this.response.mo34995vf(Constants.Protocol.CONTENT_LENGTH));
            return;
        }
        if (iMo34993t == 206) {
            String strMo34995vf = this.response.mo34995vf("Content-Range");
            if (TextUtils.isEmpty(strMo34995vf) || (iLastIndexOf = strMo34995vf.lastIndexOf("/")) < 0 || iLastIndexOf >= strMo34995vf.length() - 1) {
                return;
            }
            this.contentlength = toInt(strMo34995vf.substring(iLastIndexOf + 1), -1);
        }
    }

    @SuppressLint({"CI_DefaultLocale"})
    public int readData(byte[] bArr) {
        if (this.response.mo34997w() == null) {
            return 0;
        }
        try {
            int i = this.response.mo34997w().mo34898t().read(bArr);
            if (i <= 0) {
                return -1;
            }
            String.format("before read off:%d reqoff:%d req size:%d", Long.valueOf(this.readOff), Long.valueOf(this.request.reqOff), Long.valueOf(this.request.size));
            long j = i;
            this.readOff += j;
            AVMDLRequest aVMDLRequest = this.request;
            aVMDLRequest.reqOff += j;
            long j2 = aVMDLRequest.size;
            if (j2 > 0) {
                aVMDLRequest.size = j2 - j;
            }
            String.format("after read,ret:%d off:%d reqoff:%d req size:%d", Integer.valueOf(i), Long.valueOf(this.readOff), Long.valueOf(this.request.reqOff), Long.valueOf(this.request.size));
            return i;
        } catch (IOException e) {
            this.isReadErr = true;
            AVMDLLog.m55274e(TAG, "read data exception:" + e.getLocalizedMessage());
            return -1;
        }
    }

    public void cancel() {
        InterfaceC7889a interfaceC7889a = this.call;
        if (interfaceC7889a != null) {
            interfaceC7889a.mo34892t();
        }
    }

    public void reset() {
        this.response = null;
        this.call = null;
        this.contentlength = -1L;
        this.statusCode = -1;
        this.isReadErr = false;
    }

    public boolean isOpenSuccessful() {
        int i = this.statusCode;
        return i >= 200 && i < 300;
    }

    @SuppressLint({"CI_DefaultLocale"})
    public boolean isFinish() {
        AVMDLRequest aVMDLRequest = this.request;
        long j = aVMDLRequest.size;
        long j2 = j >= 0 ? aVMDLRequest.reqOff + j : this.contentlength;
        long j3 = this.contentlength;
        if (j2 > j3) {
            j2 = j3;
        }
        String.format("check readoff:%d reqoff:%d reqsize:%d contentlen:%d endoff:%d", Long.valueOf(this.readOff), Long.valueOf(this.request.reqOff), Long.valueOf(this.request.size), Long.valueOf(this.contentlength), Long.valueOf(j2));
        return this.readOff >= j2;
    }

    public boolean isReadSuccessful() {
        return !this.isReadErr;
    }

    public static int toInt(String str) {
        return toInt(str, 0);
    }

    public static int toInt(String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return i;
        }
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            return i;
        }
    }
}
