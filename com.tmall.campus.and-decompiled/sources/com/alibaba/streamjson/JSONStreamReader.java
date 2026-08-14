package com.alibaba.streamjson;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONFactory;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.reader.ObjectReader;
import java.nio.ByteBuffer;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public class JSONStreamReader {
    public static JSONReader.Context context;
    public static AtomicBoolean isPreload = new AtomicBoolean(false);

    static {
        JSONReader.Context contextCreateReadContext = JSONFactory.createReadContext();
        context = contextCreateReadContext;
        contextCreateReadContext.setObjectSupplier(new JSONStreamReader$$ExternalSyntheticLambda0());
        context.setArraySupplier(new JSONStreamReader$$ExternalSyntheticLambda1());
    }

    public static void preload() {
        isPreload.compareAndSet(false, true);
    }

    public static StreamChain createParseChain() {
        return new StreamChain().start();
    }

    public static <T> StreamObjectChain createParseObjectChain(Class<T> cls) {
        return new StreamObjectChain(cls).start();
    }

    public static class StreamChain {
        public Future<JSONObject> future;
        public JSONStreamByteReaderUTF8 reader;

        public StreamChain() {
            this.reader = null;
            this.reader = new JSONStreamByteReaderUTF8(JSONStreamReader.context);
        }

        public final StreamChain start() {
            this.future = ThreadExecutor.submit(new Callable<JSONObject>() { // from class: com.alibaba.streamjson.JSONStreamReader.StreamChain.1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // java.util.concurrent.Callable
                public JSONObject call() throws Exception {
                    StreamChain.this.reader.initStatus();
                    if (StreamChain.this.reader.nextIfNull()) {
                        return null;
                    }
                    JSONObject jSONObject = new JSONObject();
                    StreamChain.this.reader.read(jSONObject, 0L);
                    return jSONObject;
                }
            });
            return this;
        }

        public StreamChain append(byte[] bArr, int i, int i2) {
            if (bArr != null && i2 > 0 && bArr.length >= i + i2) {
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i2);
                byteBufferAllocate.put(bArr, i, i2);
                byteBufferAllocate.flip();
                this.reader.append(byteBufferAllocate);
            }
            return this;
        }

        public StreamChain end() {
            JSONStreamByteReaderUTF8 jSONStreamByteReaderUTF8 = this.reader;
            jSONStreamByteReaderUTF8.append(jSONStreamByteReaderUTF8.BYTE_EOI);
            return this;
        }

        public JSONObject get() throws ExecutionException, InterruptedException {
            return this.future.get();
        }
    }

    public static class StreamObjectChain<T> {
        public Class<T> clazz;
        public Future<T> future;
        public JSONStreamByteReaderUTF8 reader;

        public StreamObjectChain(Class<T> cls) {
            this.reader = null;
            this.clazz = cls;
            this.reader = new JSONStreamByteReaderUTF8(JSONStreamReader.context);
        }

        public final StreamObjectChain start() {
            this.future = ThreadExecutor.submit(new Callable<T>() { // from class: com.alibaba.streamjson.JSONStreamReader.StreamObjectChain.1
                /* JADX WARN: Type inference fix 'apply assigned field type' failed
                java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
                	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                 */
                @Override // java.util.concurrent.Callable
                public T call() throws Exception {
                    ObjectReader objectReader = JSONStreamReader.context.provider.getObjectReader(StreamObjectChain.this.clazz, (JSONStreamReader.context.getFeatures() & JSONReader.Feature.FieldBased.mask) != 0);
                    StreamObjectChain.this.reader.initStatus();
                    StreamObjectChain streamObjectChain = StreamObjectChain.this;
                    T t = (T) objectReader.readObject(streamObjectChain.reader, streamObjectChain.clazz, null, 0L);
                    StreamObjectChain.this.reader.handleResolveTasks(t);
                    if (StreamObjectChain.this.reader.isEnd() || (JSONStreamReader.context.getFeatures() & JSONReader.Feature.IgnoreCheckClose.mask) != 0) {
                        return t;
                    }
                    throw new JSONException(StreamObjectChain.this.reader.info("input not end"));
                }
            });
            return this;
        }

        public StreamObjectChain append(byte[] bArr, int i, int i2) {
            if (bArr != null && i2 > 0 && bArr.length >= i + i2) {
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i2);
                byteBufferAllocate.put(bArr, i, i2);
                byteBufferAllocate.flip();
                this.reader.append(byteBufferAllocate);
            }
            return this;
        }

        public StreamObjectChain end() {
            JSONStreamByteReaderUTF8 jSONStreamByteReaderUTF8 = this.reader;
            jSONStreamByteReaderUTF8.append(jSONStreamByteReaderUTF8.BYTE_EOI);
            return this;
        }

        public T get() throws ExecutionException, InterruptedException {
            return this.future.get();
        }
    }
}
