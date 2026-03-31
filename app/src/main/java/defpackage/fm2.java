package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class fm2 {
    private static final int a;
    private static final sw2 b;
    private static final sw2 c;
    private static final sw2 d;
    private static final sw2 e;
    private static final int f;

    static {
        int e2;
        int e3;
        e2 = ny2.e("kotlinx.coroutines.semaphore.maxSpinCycles", 100, 0, 0, 12, null);
        a = e2;
        b = new sw2("PERMIT");
        c = new sw2("TAKEN");
        d = new sw2("BROKEN");
        e = new sw2("CANCELLED");
        e3 = ny2.e("kotlinx.coroutines.semaphore.segmentSize", 16, 0, 0, 12, null);
        f = e3;
    }

    public static final bm2 a(int i, int i2) {
        return new em2(i, i2);
    }

    public static /* synthetic */ bm2 b(int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        return a(i, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final gm2 j(long j, gm2 gm2Var) {
        return new gm2(j, gm2Var, 0);
    }
}
