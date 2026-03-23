package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class o7 implements ws0 {
    private volatile Object m;
    private final Object n = new Object();
    private final l40 o;

    public o7(l40 l40Var) {
        this.o = l40Var;
    }

    @Override // defpackage.ws0
    public Object e() {
        if (this.m == null) {
            synchronized (this.n) {
                try {
                    if (this.m == null) {
                        this.m = this.o.get();
                    }
                } finally {
                }
            }
        }
        return this.m;
    }
}
