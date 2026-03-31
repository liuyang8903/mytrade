package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class l60 implements vg2, no1 {
    private final vg2 m;
    private final no1 n;
    private f90 o;
    private Throwable p;

    public l60(vg2 vg2Var, no1 no1Var) {
        k61.e(vg2Var, "delegate");
        k61.e(no1Var, "lock");
        this.m = vg2Var;
        this.n = no1Var;
    }

    public final void b(StringBuilder sb) {
        k61.e(sb, "builder");
        if (this.o == null && this.p == null) {
            sb.append("\t\tStatus: Free connection");
            sb.append('\n');
            return;
        }
        sb.append("\t\tStatus: Acquired connection");
        sb.append('\n');
        f90 f90Var = this.o;
        if (f90Var != null) {
            sb.append("\t\tCoroutine: " + f90Var);
            sb.append('\n');
        }
        Throwable th = this.p;
        if (th != null) {
            sb.append("\t\tAcquired:");
            sb.append('\n');
            Iterator it = j20.R(vu2.d0(nm0.b(th)), 1).iterator();
            while (it.hasNext()) {
                sb.append("\t\t" + ((String) it.next()));
                sb.append('\n');
            }
        }
    }

    @Override // defpackage.no1
    public boolean c(Object obj) {
        return this.n.c(obj);
    }

    @Override // defpackage.vg2, java.lang.AutoCloseable
    public void close() {
        this.m.close();
    }

    @Override // defpackage.no1
    public void e(Object obj) {
        this.n.e(obj);
    }

    @Override // defpackage.no1
    public Object g(Object obj, s80 s80Var) {
        return this.n.g(obj, s80Var);
    }

    public final l60 j(f90 f90Var) {
        k61.e(f90Var, "context");
        this.o = f90Var;
        this.p = new Throwable();
        return this;
    }

    public final l60 l() {
        this.o = null;
        this.p = null;
        return this;
    }

    @Override // defpackage.vg2
    public ci2 l0(String str) {
        k61.e(str, "sql");
        return this.m.l0(str);
    }

    public String toString() {
        return this.m.toString();
    }

    public /* synthetic */ l60(vg2 vg2Var, no1 no1Var, int i, qc0 qc0Var) {
        this(vg2Var, (i & 2) != 0 ? to1.b(false, 1, null) : no1Var);
    }
}
