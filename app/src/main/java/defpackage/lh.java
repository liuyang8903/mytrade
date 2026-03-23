package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class lh {
    private static final bk a = new bk(-1, null, null, 0);
    public static final int b;
    private static final int c;
    public static final qk2 d;
    private static final qk2 e;
    private static final qk2 f;
    private static final qk2 g;
    private static final qk2 h;
    private static final qk2 i;
    private static final qk2 j;
    private static final qk2 k;
    private static final qk2 l;
    private static final qk2 m;
    private static final qk2 n;
    private static final qk2 o;
    private static final qk2 p;
    private static final qk2 q;
    private static final qk2 r;
    private static final qk2 s;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    /* synthetic */ class a extends ms0 implements zr0 {
        public static final a v = new a();

        a() {
            super(2, lh.class, "createSegment", "createSegment(JLkotlinx/coroutines/channels/ChannelSegment;)Lkotlinx/coroutines/channels/ChannelSegment;", 1);
        }

        public final bk k(long j, bk bkVar) {
            return lh.x(j, bkVar);
        }

        @Override // defpackage.zr0
        public /* bridge */ /* synthetic */ Object r(Object obj, Object obj2) {
            return k(((Number) obj).longValue(), (bk) obj2);
        }
    }

    static {
        int e2;
        int e3;
        e2 = im2.e("kotlinx.coroutines.bufferedChannel.segmentSize", 32, 0, 0, 12, null);
        b = e2;
        e3 = im2.e("kotlinx.coroutines.bufferedChannel.expandBufferCompletionWaitIterations", 10000, 0, 0, 12, null);
        c = e3;
        d = new qk2("BUFFERED");
        e = new qk2("SHOULD_BUFFER");
        f = new qk2("S_RESUMING_BY_RCV");
        g = new qk2("RESUMING_BY_EB");
        h = new qk2("POISONED");
        i = new qk2("DONE_RCV");
        j = new qk2("INTERRUPTED_SEND");
        k = new qk2("INTERRUPTED_RCV");
        l = new qk2("CHANNEL_CLOSED");
        m = new qk2("SUSPEND");
        n = new qk2("SUSPEND_NO_WAITER");
        o = new qk2("FAILED");
        p = new qk2("NO_RECEIVE_RESULT");
        q = new qk2("CLOSE_HANDLER_CLOSED");
        r = new qk2("CLOSE_HANDLER_INVOKED");
        s = new qk2("NO_CLOSE_CAUSE");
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
    public static final boolean B(wi wiVar, Object obj, lr0 lr0Var) {
        Object w = wiVar.w(obj, null, lr0Var);
        if (w == null) {
            return false;
        }
        wiVar.A(w);
        return true;
    }

    static /* synthetic */ boolean C(wi wiVar, Object obj, lr0 lr0Var, int i2, Object obj2) {
        if ((i2 & 2) != 0) {
            lr0Var = null;
        }
        return B(wiVar, obj, lr0Var);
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
    public static final bk x(long j2, bk bkVar) {
        return new bk(j2, bkVar, bkVar.u(), 0);
    }

    public static final e41 y() {
        return a.v;
    }

    public static final qk2 z() {
        return l;
    }
}
