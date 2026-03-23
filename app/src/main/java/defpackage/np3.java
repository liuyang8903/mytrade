package defpackage;

import java.util.NoSuchElementException;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class np3 extends pp3 {
    private int m = 0;
    private final int n;
    final /* synthetic */ bq3 o;

    np3(bq3 bq3Var) {
        this.o = bq3Var;
        this.n = bq3Var.h();
    }

    @Override // defpackage.rp3
    public final byte a() {
        int i = this.m;
        if (i >= this.n) {
            throw new NoSuchElementException();
        }
        this.m = i + 1;
        return this.o.f(i);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.m < this.n;
    }
}
