package defpackage;

import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class h24 extends e74 implements q84 {
    private static final h24 zza;
    private j74 zze = e74.o();
    private j74 zzf = e74.o();
    private k74 zzg = e74.q();
    private k74 zzh = e74.q();

    static {
        h24 h24Var = new h24();
        zza = h24Var;
        e74.u(h24.class, h24Var);
    }

    private h24() {
    }

    public static g24 E() {
        return (g24) zza.v();
    }

    public static h24 G() {
        return zza;
    }

    static /* synthetic */ void M(h24 h24Var, Iterable iterable) {
        j74 j74Var = h24Var.zze;
        if (!j74Var.c()) {
            h24Var.zze = e74.p(j74Var);
        }
        k54.j(iterable, h24Var.zze);
    }

    static /* synthetic */ void O(h24 h24Var, Iterable iterable) {
        j74 j74Var = h24Var.zzf;
        if (!j74Var.c()) {
            h24Var.zzf = e74.p(j74Var);
        }
        k54.j(iterable, h24Var.zzf);
    }

    static /* synthetic */ void Q(h24 h24Var, Iterable iterable) {
        h24Var.W();
        k54.j(iterable, h24Var.zzg);
    }

    static /* synthetic */ void S(h24 h24Var, int i) {
        h24Var.W();
        h24Var.zzg.remove(i);
    }

    static /* synthetic */ void T(h24 h24Var, Iterable iterable) {
        h24Var.X();
        k54.j(iterable, h24Var.zzh);
    }

    static /* synthetic */ void V(h24 h24Var, int i) {
        h24Var.X();
        h24Var.zzh.remove(i);
    }

    private final void W() {
        k74 k74Var = this.zzg;
        if (k74Var.c()) {
            return;
        }
        this.zzg = e74.r(k74Var);
    }

    private final void X() {
        k74 k74Var = this.zzh;
        if (k74Var.c()) {
            return;
        }
        this.zzh = e74.r(k74Var);
    }

    public final int A() {
        return this.zzf.size();
    }

    public final int B() {
        return this.zzh.size();
    }

    public final int C() {
        return this.zze.size();
    }

    public final j14 D(int i) {
        return (j14) this.zzg.get(i);
    }

    public final j24 H(int i) {
        return (j24) this.zzh.get(i);
    }

    public final List I() {
        return this.zzg;
    }

    public final List J() {
        return this.zzf;
    }

    public final List K() {
        return this.zzh;
    }

    public final List L() {
        return this.zze;
    }

    @Override // defpackage.e74
    protected final Object y(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return e74.t(zza, "\u0001\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0004\u0000\u0001\u0015\u0002\u0015\u0003\u001b\u0004\u001b", new Object[]{"zze", "zzf", "zzg", j14.class, "zzh", j24.class});
        }
        if (i2 == 3) {
            return new h24();
        }
        a14 a14Var = null;
        if (i2 == 4) {
            return new g24(a14Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final int z() {
        return this.zzg.size();
    }
}
