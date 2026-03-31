package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class g64 extends i64 {
    private final byte[] b;
    private int c;
    private int d;
    private int e;

    /* synthetic */ g64(byte[] bArr, int i, int i2, boolean z, f64 f64Var) {
        super(null);
        this.e = Integer.MAX_VALUE;
        this.b = bArr;
        this.c = 0;
    }

    public final int c(int i) {
        int i2 = this.e;
        this.e = 0;
        int i3 = this.c + this.d;
        this.c = i3;
        if (i3 <= 0) {
            this.d = 0;
            return i2;
        }
        this.d = i3;
        this.c = 0;
        return i2;
    }
}
