package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class z61 implements Iterator, f41 {
    private static final a r = new a(null);
    private final CharSequence m;
    private int n;
    private int o;
    private int p;
    private int q;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static final class a {
        public /* synthetic */ a(sa0 sa0Var) {
            this();
        }

        private a() {
        }
    }

    public z61(CharSequence charSequence) {
        v11.e(charSequence, "string");
        this.m = charSequence;
    }

    @Override // java.util.Iterator
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public String next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.n = 0;
        int i = this.p;
        int i2 = this.o;
        this.o = this.q + i;
        return this.m.subSequence(i2, i).toString();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        int i;
        int i2;
        int i3 = this.n;
        if (i3 != 0) {
            return i3 == 1;
        }
        if (this.q < 0) {
            this.n = 2;
            return false;
        }
        int length = this.m.length();
        int length2 = this.m.length();
        for (int i4 = this.o; i4 < length2; i4++) {
            char charAt = this.m.charAt(i4);
            if (charAt == '\n' || charAt == '\r') {
                i = (charAt == '\r' && (i2 = i4 + 1) < this.m.length() && this.m.charAt(i2) == '\n') ? 2 : 1;
                length = i4;
                this.n = 1;
                this.q = i;
                this.p = length;
                return true;
            }
        }
        i = -1;
        this.n = 1;
        this.q = i;
        this.p = length;
        return true;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
