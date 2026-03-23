package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class gb2 {
    private static final int a;
    private static final qk2 b;
    private static final qk2 c;
    private static final qk2 d;
    private static final qk2 e;
    private static final int f;

    static {
        int e2;
        int e3;
        e2 = im2.e("kotlinx.coroutines.semaphore.maxSpinCycles", 100, 0, 0, 12, null);
        a = e2;
        b = new qk2("PERMIT");
        c = new qk2("TAKEN");
        d = new qk2("BROKEN");
        e = new qk2("CANCELLED");
        e3 = im2.e("kotlinx.coroutines.semaphore.segmentSize", 16, 0, 0, 12, null);
        f = e3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final hb2 h(long j, hb2 hb2Var) {
        return new hb2(j, hb2Var, 0);
    }
}
