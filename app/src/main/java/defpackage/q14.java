package defpackage;

import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class q14 extends e74 implements q84 {
    private static final q14 zza;
    private int zze;
    private long zzh;
    private float zzi;
    private double zzj;
    private String zzf = "";
    private String zzg = "";
    private k74 zzk = e74.q();

    static {
        q14 q14Var = new q14();
        zza = q14Var;
        e74.u(q14.class, q14Var);
    }

    private q14() {
    }

    public static o14 D() {
        return (o14) zza.v();
    }

    static /* synthetic */ void I(q14 q14Var, String str) {
        str.getClass();
        q14Var.zze |= 1;
        q14Var.zzf = str;
    }

    static /* synthetic */ void J(q14 q14Var, String str) {
        str.getClass();
        q14Var.zze |= 2;
        q14Var.zzg = str;
    }

    static /* synthetic */ void K(q14 q14Var) {
        q14Var.zze &= -3;
        q14Var.zzg = zza.zzg;
    }

    static /* synthetic */ void L(q14 q14Var, long j) {
        q14Var.zze |= 4;
        q14Var.zzh = j;
    }

    static /* synthetic */ void M(q14 q14Var) {
        q14Var.zze &= -5;
        q14Var.zzh = 0L;
    }

    static /* synthetic */ void N(q14 q14Var, double d) {
        q14Var.zze |= 16;
        q14Var.zzj = d;
    }

    static /* synthetic */ void O(q14 q14Var) {
        q14Var.zze &= -17;
        q14Var.zzj = 0.0d;
    }

    static /* synthetic */ void P(q14 q14Var, q14 q14Var2) {
        q14Var2.getClass();
        q14Var.X();
        q14Var.zzk.add(q14Var2);
    }

    static /* synthetic */ void Q(q14 q14Var, Iterable iterable) {
        q14Var.X();
        k54.j(iterable, q14Var.zzk);
    }

    private final void X() {
        k74 k74Var = this.zzk;
        if (k74Var.c()) {
            return;
        }
        this.zzk = e74.r(k74Var);
    }

    public final float A() {
        return this.zzi;
    }

    public final int B() {
        return this.zzk.size();
    }

    public final long C() {
        return this.zzh;
    }

    public final String F() {
        return this.zzf;
    }

    public final String G() {
        return this.zzg;
    }

    public final List H() {
        return this.zzk;
    }

    public final boolean S() {
        return (this.zze & 16) != 0;
    }

    public final boolean T() {
        return (this.zze & 8) != 0;
    }

    public final boolean U() {
        return (this.zze & 4) != 0;
    }

    public final boolean V() {
        return (this.zze & 1) != 0;
    }

    public final boolean W() {
        return (this.zze & 2) != 0;
    }

    @Override // defpackage.e74
    protected final Object y(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return e74.t(zza, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဂ\u0002\u0004ခ\u0003\u0005က\u0004\u0006\u001b", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", q14.class});
        }
        if (i2 == 3) {
            return new q14();
        }
        a14 a14Var = null;
        if (i2 == 4) {
            return new o14(a14Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final double z() {
        return this.zzj;
    }
}
