package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class yh {
    private static final tk a = new tk(-1, null, null, 0);
    public static final int b;
    private static final int c;
    public static final sw2 d;
    private static final sw2 e;
    private static final sw2 f;
    private static final sw2 g;
    private static final sw2 h;
    private static final sw2 i;
    private static final sw2 j;
    private static final sw2 k;
    private static final sw2 l;
    private static final sw2 m;
    private static final sw2 n;
    private static final sw2 o;
    private static final sw2 p;
    private static final sw2 q;
    private static final sw2 r;
    private static final sw2 s;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    /* synthetic */ class a extends ow0 implements bw0 {
        public static final a v = new a();

        a() {
            super(2, yh.class, "createSegment", "createSegment(JLkotlinx/coroutines/channels/ChannelSegment;)Lkotlinx/coroutines/channels/ChannelSegment;", 1);
        }

        @Override // defpackage.bw0
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return k(((Number) obj).longValue(), (tk) obj2);
        }

        public final tk k(long j, tk tkVar) {
            return yh.x(j, tkVar);
        }
    }

    static {
        int e2;
        int e3;
        e2 = ny2.e("kotlinx.coroutines.bufferedChannel.segmentSize", 32, 0, 0, 12, null);
        b = e2;
        e3 = ny2.e("kotlinx.coroutines.bufferedChannel.expandBufferCompletionWaitIterations", 10000, 0, 0, 12, null);
        c = e3;
        d = new sw2("BUFFERED");
        e = new sw2("SHOULD_BUFFER");
        f = new sw2("S_RESUMING_BY_RCV");
        g = new sw2("RESUMING_BY_EB");
        h = new sw2("POISONED");
        i = new sw2("DONE_RCV");
        j = new sw2("INTERRUPTED_SEND");
        k = new sw2("INTERRUPTED_RCV");
        l = new sw2("CHANNEL_CLOSED");
        m = new sw2("SUSPEND");
        n = new sw2("SUSPEND_NO_WAITER");
        o = new sw2("FAILED");
        p = new sw2("NO_RECEIVE_RESULT");
        q = new sw2("CLOSE_HANDLER_CLOSED");
        r = new sw2("CLOSE_HANDLER_INVOKED");
        s = new sw2("NO_CLOSE_CAUSE");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long A(int i2) {
        if (i2 == 0) {
            return 0L;
        }
        if (i2 != Integer.MAX_VALUE) {
            return i2;
        }
        return Long.MAX_VALUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean B(mj mjVar, Object obj, dw0 dw0Var) {
        Object k2 = mjVar.k(obj, null, dw0Var);
        if (k2 == null) {
            return false;
        }
        mjVar.y(k2);
        return true;
    }

    static /* synthetic */ boolean C(mj mjVar, Object obj, dw0 dw0Var, int i2, Object obj2) {
        if ((i2 & 2) != 0) {
            dw0Var = null;
        }
        return B(mjVar, obj, dw0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long v(long j2, boolean z) {
        return (z ? 4611686018427387904L : 0L) + j2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long w(long j2, int i2) {
        return (i2 << 60) + j2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final tk x(long j2, tk tkVar) {
        return new tk(j2, tkVar, tkVar.y(), 0);
    }

    public static final a91 y() {
        return a.v;
    }

    public static final sw2 z() {
        return l;
    }
}
