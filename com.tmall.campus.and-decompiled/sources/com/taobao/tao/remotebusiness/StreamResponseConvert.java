package com.taobao.tao.remotebusiness;

import com.taobao.tao.stream.MtopStreamErrorEvent;
import com.taobao.tao.stream.MtopStreamFinishEvent;
import com.taobao.tao.stream.MtopStreamResponse;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.util.MtopStatistics;
import mtopsdk.network.StreamModeData;

/* JADX INFO: loaded from: classes6.dex */
public class StreamResponseConvert {
    public static MtopStreamResponse convertStreamResponse(MtopResponse mtopResponse) {
        MtopStreamResponse mtopStreamResponse = new MtopStreamResponse();
        if (mtopResponse == null) {
            return mtopStreamResponse;
        }
        mtopStreamResponse.originFastJsonObject = mtopResponse.getOriginFastJsonObject();
        mtopStreamResponse.api = mtopResponse.getApi();
        mtopStreamResponse.f71314v = mtopResponse.getV();
        mtopStreamResponse.bytedata = mtopResponse.getBytedata();
        mtopStreamResponse.retMsg = mtopResponse.getRetMsg();
        mtopStreamResponse.retCode = mtopResponse.getRetCode();
        mtopStreamResponse.headerFields = mtopResponse.getHeaderFields();
        mtopStreamResponse.ret = mtopResponse.getRet();
        StreamModeData streamModeData = mtopResponse.getStreamModeData();
        if (streamModeData != null) {
            mtopStreamResponse.currentId = streamModeData.currentId;
        }
        MtopStatistics mtopStat = mtopResponse.getMtopStat();
        if (mtopStat != null) {
            mtopStreamResponse.falcoId = mtopStat.falcoId;
        }
        return mtopStreamResponse;
    }

    public static MtopStreamFinishEvent convertStreamFinishEvent(MtopResponse mtopResponse) {
        MtopStreamFinishEvent mtopStreamFinishEvent = new MtopStreamFinishEvent();
        if (mtopResponse == null) {
            return mtopStreamFinishEvent;
        }
        mtopStreamFinishEvent.headerFields = mtopResponse.getHeaderFields();
        mtopStreamFinishEvent.retCode = mtopResponse.getRetCode();
        mtopStreamFinishEvent.retMsg = "SUCCESS";
        mtopStreamFinishEvent.mappingCode = mtopResponse.mappingCode;
        mtopStreamFinishEvent.responseCode = mtopResponse.getResponseCode();
        StreamModeData streamModeData = mtopResponse.getStreamModeData();
        if (streamModeData != null) {
            mtopStreamFinishEvent.receivedDataCounts = streamModeData.validCount;
        }
        MtopStatistics mtopStat = mtopResponse.getMtopStat();
        if (mtopStat != null) {
            mtopStreamFinishEvent.falcoId = mtopStat.falcoId;
        }
        return mtopStreamFinishEvent;
    }

    public static MtopStreamErrorEvent convertStreamErrorEvent(MtopResponse mtopResponse) {
        MtopStreamErrorEvent mtopStreamErrorEvent = new MtopStreamErrorEvent();
        if (mtopResponse == null) {
            return mtopStreamErrorEvent;
        }
        mtopStreamErrorEvent.headerFields = mtopResponse.getHeaderFields();
        mtopStreamErrorEvent.retCode = mtopResponse.getRetCode();
        mtopStreamErrorEvent.retMsg = mtopResponse.getRetMsg();
        mtopStreamErrorEvent.mappingCode = mtopResponse.mappingCode;
        mtopStreamErrorEvent.responseCode = mtopResponse.getResponseCode();
        StreamModeData streamModeData = mtopResponse.getStreamModeData();
        if (streamModeData != null) {
            mtopStreamErrorEvent.receivedDataCounts = streamModeData.validCount;
        }
        MtopStatistics mtopStat = mtopResponse.getMtopStat();
        if (mtopStat != null) {
            mtopStreamErrorEvent.falcoId = mtopStat.falcoId;
        }
        return mtopStreamErrorEvent;
    }
}
