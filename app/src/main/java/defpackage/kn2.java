package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class kn2 extends an2 {
    public final Runnable o;

    public kn2(Runnable runnable, long j, en2 en2Var) {
        super(j, en2Var);
        this.o = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.o.run();
        } finally {
            this.n.a();
        }
    }

    public String toString() {
        return "Task[" + ma0.a(this.o) + '@' + ma0.b(this.o) + ", " + this.m + ", " + this.n + ']';
    }
}
