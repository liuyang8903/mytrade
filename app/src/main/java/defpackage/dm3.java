package defpackage;

import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class dm3 extends br3 implements ns3 {
    private static final dm3 zza;
    private gr3 zze = br3.o();
    private gr3 zzf = br3.o();
    private hr3 zzg = br3.q();
    private hr3 zzh = br3.q();

    static {
        dm3 dm3Var = new dm3();
        zza = dm3Var;
        br3.u(dm3.class, dm3Var);
    }

    private dm3() {
    }

    public static cm3 E() {
        return (cm3) zza.v();
    }

    public static dm3 G() {
        return zza;
    }

    static /* synthetic */ void M(dm3 dm3Var, Iterable iterable) {
        gr3 gr3Var = dm3Var.zze;
        if (!gr3Var.c()) {
            dm3Var.zze = br3.p(gr3Var);
        }
        hp3.k(iterable, dm3Var.zze);
    }

    static /* synthetic */ void O(dm3 dm3Var, Iterable iterable) {
        gr3 gr3Var = dm3Var.zzf;
        if (!gr3Var.c()) {
            dm3Var.zzf = br3.p(gr3Var);
        }
        hp3.k(iterable, dm3Var.zzf);
    }

    static /* synthetic */ void Q(dm3 dm3Var, Iterable iterable) {
        dm3Var.W();
        hp3.k(iterable, dm3Var.zzg);
    }

    static /* synthetic */ void S(dm3 dm3Var, int i) {
        dm3Var.W();
        dm3Var.zzg.remove(i);
    }

    static /* synthetic */ void T(dm3 dm3Var, Iterable iterable) {
        dm3Var.X();
        hp3.k(iterable, dm3Var.zzh);
    }

    static /* synthetic */ void V(dm3 dm3Var, int i) {
        dm3Var.X();
        dm3Var.zzh.remove(i);
    }

    private final void W() {
        hr3 hr3Var = this.zzg;
        if (hr3Var.c()) {
            return;
        }
        this.zzg = br3.r(hr3Var);
    }

    private final void X() {
        hr3 hr3Var = this.zzh;
        if (hr3Var.c()) {
            return;
        }
        this.zzh = br3.r(hr3Var);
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

    public final fl3 D(int i) {
        return (fl3) this.zzg.get(i);
    }

    public final fm3 H(int i) {
        return (fm3) this.zzh.get(i);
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

    @Override // defpackage.br3
    protected final Object y(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return br3.t(zza, "\u0001\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0004\u0000\u0001\u0015\u0002\u0015\u0003\u001b\u0004\u001b", new Object[]{"zze", "zzf", "zzg", fl3.class, "zzh", fm3.class});
        }
        if (i2 == 3) {
            return new dm3();
        }
        wk3 wk3Var = null;
        if (i2 == 4) {
            return new cm3(wk3Var);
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
