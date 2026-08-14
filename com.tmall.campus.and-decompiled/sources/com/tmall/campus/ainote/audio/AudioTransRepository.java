package com.tmall.campus.ainote.audio;

import com.taobao.android.dinamicx.bindingx.DXBindingXConstant;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: AudioTransRepository.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\u0012J\u001a\u0010\u0013\u001a\u00020\u00122\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0015J\u000e\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0006R\u001a\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\f¨\u0006\u0018"}, m86443d2 = {"Lcom/tmall/campus/ainote/audio/AudioTransRepository;", "", "()V", "_segments", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lcom/tmall/campus/ainote/audio/TranscriptSegment;", "_state", "Lcom/tmall/campus/ainote/audio/AudioTransState;", "segments", "Lkotlinx/coroutines/flow/StateFlow;", "getSegments", "()Lkotlinx/coroutines/flow/StateFlow;", "state", "getState", "isSessionActive", "", DXBindingXConstant.RESET, "", "updateState", "transform", "Lkotlin/Function1;", "upsertSegment", "segment", "biz_ainote_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nAudioTransRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AudioTransRepository.kt\ncom/tmall/campus/ainote/audio/AudioTransRepository\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,48:1\n230#2,3:49\n233#2,2:60\n230#2,5:62\n350#3,7:52\n1#4:59\n*S KotlinDebug\n*F\n+ 1 AudioTransRepository.kt\ncom/tmall/campus/ainote/audio/AudioTransRepository\n*L\n23#1:49,3\n23#1:60,2\n34#1:62,5\n24#1:52,7\n*E\n"})
public final class AudioTransRepository {

    @NotNull
    public static final AudioTransRepository INSTANCE = new AudioTransRepository();

    @NotNull
    public static final MutableStateFlow<List<TranscriptSegment>> _segments;

    @NotNull
    public static final MutableStateFlow<AudioTransState> _state;

    @NotNull
    public static final StateFlow<List<TranscriptSegment>> segments;

    @NotNull
    public static final StateFlow<AudioTransState> state;

    static {
        MutableStateFlow<List<TranscriptSegment>> MutableStateFlow = StateFlowKt.MutableStateFlow(CollectionsKt__CollectionsKt.emptyList());
        _segments = MutableStateFlow;
        segments = FlowKt.asStateFlow(MutableStateFlow);
        MutableStateFlow<AudioTransState> MutableStateFlow2 = StateFlowKt.MutableStateFlow(new AudioTransState(false, false, false, 0L, 0L, null, 0L, null, 255, null));
        _state = MutableStateFlow2;
        state = FlowKt.asStateFlow(MutableStateFlow2);
    }

    @NotNull
    public final StateFlow<List<TranscriptSegment>> getSegments() {
        return segments;
    }

    @NotNull
    public final StateFlow<AudioTransState> getState() {
        return state;
    }

    public final void upsertSegment(@NotNull TranscriptSegment segment) {
        List<TranscriptSegment> value;
        List<TranscriptSegment> listPlus;
        Intrinsics.checkNotNullParameter(segment, "segment");
        MutableStateFlow<List<TranscriptSegment>> mutableStateFlow = _segments;
        do {
            value = mutableStateFlow.getValue();
            List<TranscriptSegment> list = value;
            Iterator<TranscriptSegment> it = list.iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    i = -1;
                    break;
                } else if (Intrinsics.areEqual(it.next().getId(), segment.getId())) {
                    break;
                } else {
                    i++;
                }
            }
            if (i >= 0) {
                listPlus = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
                listPlus.set(i, segment);
            } else {
                listPlus = CollectionsKt___CollectionsKt.plus((Collection<? extends TranscriptSegment>) list, segment);
            }
        } while (!mutableStateFlow.compareAndSet(value, listPlus));
    }

    public final void updateState(@NotNull Function1<? super AudioTransState, AudioTransState> transform) {
        AudioTransState value;
        Intrinsics.checkNotNullParameter(transform, "transform");
        MutableStateFlow<AudioTransState> mutableStateFlow = _state;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, transform.invoke(value)));
    }

    public final void reset() {
        _segments.setValue(CollectionsKt__CollectionsKt.emptyList());
        _state.setValue(new AudioTransState(false, false, false, 0L, 0L, null, 0L, null, 255, null));
    }

    public final boolean isSessionActive() {
        return _state.getValue().getIsRecording();
    }
}
