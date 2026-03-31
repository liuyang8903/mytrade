package defpackage;

import java.util.NoSuchElementException;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class d61 extends z51 {
    private final int m;
    private final int n;
    private boolean o;
    private int p;

    public d61(int i, int i2, int i3) {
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

    @Override // defpackage.z51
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
