package com.googlecode.mp4parser.authoring.tracks;

import com.googlecode.mp4parser.boxes.mp4.samplegrouping.GroupEntry;
import java.io.Closeable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class CencEncryptingTrackImpl implements Closeable {

    /* JADX INFO: renamed from: com.googlecode.mp4parser.authoring.tracks.CencEncryptingTrackImpl$1 */
    class C123511 extends HashMap<GroupEntry, long[]> {
        final /* synthetic */ CencEncryptingTrackImpl this$0;

        public C123511(CencEncryptingTrackImpl cencEncryptingTrackImpl, Map map) {
            super(map);
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public long[] put(GroupEntry groupEntry, long[] jArr) {
            return (long[]) super.put(groupEntry, jArr);
        }
    }
}
