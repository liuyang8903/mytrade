package defpackage;

import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class l14 extends e74 implements q84 {
    private static final l14 zza;
    private int zze;
    private k74 zzf = e74.q();
    private String zzg = "";
    private long zzh;
    private long zzi;
    private int zzj;

    static {
        l14 l14Var = new l14();
        zza = l14Var;
        e74.u(l14.class, l14Var);
    }

    private l14() {
    }

    public static k14 D() {
        return (k14) zza.v();
    }

    static /* synthetic */ void I(l14 l14Var, int i, q14 q14Var) {
        q14Var.getClass();
        l14Var.T();
        l14Var.zzf.set(i, q14Var);
    }

    static /* synthetic */ void J(l14 l14Var, q14 q14Var) {
        q14Var.getClass();
        l14Var.T();
        l14Var.zzf.add(q14Var);
    }

    static /* synthetic */ void K(l14 l14Var, Iterable iterable) {
        l14Var.T();
        k54.j(iterable, l14Var.zzf);
    }

    static /* synthetic */ void M(l14 l14Var, int i) {
        l14Var.T();
        l14Var.zzf.remove(i);
    }

    static /* synthetic */ void N(l14 l14Var, String str) {
        str.getClass();
        l14Var.zze |= 1;
        l14Var.zzg = str;
    }

    static /* synthetic */ void O(l14 l14Var, long j) {
        l14Var.zze |= 2;
        l14Var.zzh = j;
    }

    static /* synthetic */ void P(l14 l14Var, long j) {
        l14Var.zze |= 4;
        l14Var.zzi = j;
    }

    private final void T() {
        k74 k74Var = this.zzf;
        if (k74Var.c()) {
            return;
        }
        this.zzf = e74.r(k74Var);
    }

    public final int A() {
        return this.zzf.size();
    }

    public final long B() {
        return this.zzi;
    }

    public final long C() {
        return this.zzh;
    }

    public final q14 F(int i) {
        return (q14) this.zzf.get(i);
    }

    public final String G() {
        return this.zzg;
    }

    public final List H() {
        return this.zzf;
    }

    public final boolean Q() {
        return (this.zze & 8) != 0;
    }

    public final boolean R() {
        return (this.zze & 4) != 0;
    }

    public final boolean S() {
        return (this.zze & 2) != 0;
    }

    @Override // defpackage.e74
    protected final Object y(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return e74.t(zza, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဂ\u0001\u0004ဂ\u0002\u0005င\u0003", new Object[]{"zze", "zzf", q14.class, "zzg", "zzh", "zzi", "zzj"});
        }
        if (i2 == 3) {
            return new l14();
        }
        a14 a14Var = null;
        if (i2 == 4) {
            return new k14(a14Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final int z() {
        return this.zzj;
    }
}
