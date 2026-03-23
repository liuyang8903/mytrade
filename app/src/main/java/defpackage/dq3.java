package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class dq3 extends fq3 {
    private final byte[] b;
    private int c;
    private int d;
    private int e;

    /* synthetic */ dq3(byte[] bArr, int i, int i2, boolean z, cq3 cq3Var) {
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
