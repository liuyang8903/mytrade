package defpackage;

import java.util.NoSuchElementException;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class s11 extends o11 {
    private final int m;
    private final int n;
    private boolean o;
    private int p;

    public s11(int i, int i2, int i3) {
        this.m = i3;
        this.n = i2;
        boolean z = false;
        if (i3 <= 0 ? i >= i2 : i <= i2) {
            z = true;
        }
        this.o = z;
        this.p = z ? i : i2;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.o;
    }

    @Override // defpackage.o11
    public int nextInt() {
        int i = this.p;
        if (i != this.n) {
            this.p = this.m + i;
            return i;
        }
        if (!this.o) {
            throw new NoSuchElementException();
        }
        this.o = false;
        return i;
    }
}
